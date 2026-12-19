// Contrato de datos compartido entre la interfaz y la API REST.
export interface Producto {
  _id?: string;
  codigo: string;
  nombre: string;
  descripcion: string;
  precio: number;
  cantidad: number;
  categoria: string;
  createdAt?: string;
  updatedAt?: string;
}
