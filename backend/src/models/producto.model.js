const mongoose = require('mongoose');

// Esquema que define la estructura y las reglas básicas del producto.
const productoSchema = new mongoose.Schema(
  {
    codigo: {
      type: String,
      required: [true, 'El código es obligatorio.'],
      unique: true,
      trim: true,
      uppercase: true,
      maxlength: 30
    },
    nombre: {
      type: String,
      required: [true, 'El nombre es obligatorio.'],
      trim: true,
      maxlength: 100
    },
    descripcion: {
      type: String,
      trim: true,
      maxlength: 500,
      default: ''
    },
    precio: {
      type: Number,
      required: [true, 'El precio es obligatorio.'],
      min: [0, 'El precio no puede ser negativo.']
    },
    cantidad: {
      type: Number,
      required: [true, 'La cantidad es obligatoria.'],
      min: [0, 'La cantidad no puede ser negativa.'],
      validate: Number.isInteger
    },
    categoria: {
      type: String,
      required: [true, 'La categoría es obligatoria.'],
      trim: true,
      maxlength: 60
    }
  },
  { timestamps: true, versionKey: false }
);

module.exports = mongoose.model('Producto', productoSchema);
