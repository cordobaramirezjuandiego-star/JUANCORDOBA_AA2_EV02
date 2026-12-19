const mongoose = require('mongoose');
const Producto = require('../models/producto.model');

// Convierte errores de validación y duplicidad en respuestas entendibles.
function responderError(res, error) {
  if (error.code === 11000) {
    return res.status(409).json({ mensaje: 'Ya existe un producto con ese código.' });
  }
  if (error.name === 'ValidationError' || error.name === 'CastError') {
    return res.status(400).json({ mensaje: error.message });
  }
  console.error(error);
  return res.status(500).json({ mensaje: 'Ocurrió un error interno en el servidor.' });
}

const productoController = {
  // GET: devuelve todos los productos ordenados por fecha de creación.
  async listar(req, res) {
    try {
      const productos = await Producto.find().sort({ createdAt: -1 });
      return res.json(productos);
    } catch (error) {
      return responderError(res, error);
    }
  },

  // GET por identificador: consulta un único producto.
  async obtenerPorId(req, res) {
    try {
      if (!mongoose.isValidObjectId(req.params.id)) {
        return res.status(400).json({ mensaje: 'Identificador no válido.' });
      }
      const producto = await Producto.findById(req.params.id);
      if (!producto) return res.status(404).json({ mensaje: 'Producto no encontrado.' });
      return res.json(producto);
    } catch (error) {
      return responderError(res, error);
    }
  },

  // POST: crea un producto a partir del cuerpo JSON.
  async crear(req, res) {
    try {
      const producto = await Producto.create(req.body);
      return res.status(201).json(producto);
    } catch (error) {
      return responderError(res, error);
    }
  },

  // PUT: actualiza los campos permitidos de un producto.
  async actualizar(req, res) {
    try {
      if (!mongoose.isValidObjectId(req.params.id)) {
        return res.status(400).json({ mensaje: 'Identificador no válido.' });
      }
      const camposPermitidos = ['codigo', 'nombre', 'descripcion', 'precio', 'cantidad', 'categoria'];
      const cambios = {};
      camposPermitidos.forEach((campo) => {
        if (req.body[campo] !== undefined) cambios[campo] = req.body[campo];
      });

      const producto = await Producto.findByIdAndUpdate(
        req.params.id,
        cambios,
        { new: true, runValidators: true }
      );
      if (!producto) return res.status(404).json({ mensaje: 'Producto no encontrado.' });
      return res.json(producto);
    } catch (error) {
      return responderError(res, error);
    }
  },

  // DELETE: elimina el registro seleccionado.
  async eliminar(req, res) {
    try {
      if (!mongoose.isValidObjectId(req.params.id)) {
        return res.status(400).json({ mensaje: 'Identificador no válido.' });
      }
      const producto = await Producto.findByIdAndDelete(req.params.id);
      if (!producto) return res.status(404).json({ mensaje: 'Producto no encontrado.' });
      return res.json({ mensaje: 'Producto eliminado correctamente.' });
    } catch (error) {
      return responderError(res, error);
    }
  }
};

module.exports = productoController;
