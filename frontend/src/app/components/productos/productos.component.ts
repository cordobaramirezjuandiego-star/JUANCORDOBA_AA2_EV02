import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { Producto } from '../../models/producto';
import { ProductoService } from '../../services/producto.service';

@Component({
  selector: 'app-productos',
  templateUrl: './productos.component.html'
})
export class ProductosComponent implements OnInit {
  productos: Producto[] = [];
  productoEnEdicion: string | null = null;
  mensaje = '';
  error = '';
  cargando = false;

  // Formulario reactivo con validaciones de entrada.
  formulario = this.formBuilder.group({
    codigo: ['', [Validators.required, Validators.maxLength(30)]],
    nombre: ['', [Validators.required, Validators.maxLength(100)]],
    descripcion: ['', [Validators.maxLength(500)]],
    precio: [0, [Validators.required, Validators.min(0)]],
    cantidad: [0, [Validators.required, Validators.min(0)]],
    categoria: ['', [Validators.required, Validators.maxLength(60)]]
  });

  constructor(
    private readonly formBuilder: FormBuilder,
    private readonly productoService: ProductoService
  ) {}

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.cargando = true;
    this.productoService.listar().subscribe({
      next: (datos) => {
        this.productos = datos;
        this.cargando = false;
      },
      error: (err: HttpErrorResponse) => {
        this.mostrarError(err);
        this.cargando = false;
      }
    });
  }

  guardarProducto(): void {
    this.mensaje = '';
    this.error = '';
    if (this.formulario.invalid) {
      this.formulario.markAllAsTouched();
      this.error = 'Revise los campos obligatorios y sus valores.';
      return;
    }

    const datos = this.formulario.getRawValue() as Producto;
    const solicitud = this.productoEnEdicion
      ? this.productoService.actualizar(this.productoEnEdicion, datos)
      : this.productoService.crear(datos);

    solicitud.subscribe({
      next: () => {
        this.mensaje = this.productoEnEdicion
          ? 'Producto actualizado correctamente.'
          : 'Producto registrado correctamente.';
        this.limpiarFormulario();
        this.cargarProductos();
      },
      error: (err: HttpErrorResponse) => this.mostrarError(err)
    });
  }

  editarProducto(producto: Producto): void {
    if (!producto._id) return;
    this.productoEnEdicion = producto._id;
    this.formulario.patchValue({
      codigo: producto.codigo,
      nombre: producto.nombre,
      descripcion: producto.descripcion,
      precio: producto.precio,
      cantidad: producto.cantidad,
      categoria: producto.categoria
    });
    this.mensaje = 'Edite los datos y seleccione Actualizar.';
    this.error = '';
  }

  eliminarProducto(producto: Producto): void {
    if (!producto._id || !window.confirm(`¿Desea eliminar "${producto.nombre}"?`)) return;
    this.productoService.eliminar(producto._id).subscribe({
      next: (respuesta) => {
        this.mensaje = respuesta.mensaje;
        this.cargarProductos();
        if (this.productoEnEdicion === producto._id) this.limpiarFormulario();
      },
      error: (err: HttpErrorResponse) => this.mostrarError(err)
    });
  }

  limpiarFormulario(): void {
    this.productoEnEdicion = null;
    this.formulario.reset({
      codigo: '', nombre: '', descripcion: '', precio: 0, cantidad: 0, categoria: ''
    });
  }

  private mostrarError(error: HttpErrorResponse): void {
    this.error = error.error?.mensaje || 'No fue posible completar la operación.';
  }
}
