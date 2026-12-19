const mongoose = require('mongoose');

/**
 * Abre la conexión con MongoDB usando la URI definida en el entorno.
 * Mantener las credenciales fuera del repositorio.
 */
async function conectarBaseDatos() {
  const uri = process.env.MONGODB_URI;
  if (!uri) {
    throw new Error('Falta configurar la variable MONGODB_URI.');
  }

  await mongoose.connect(uri);
  console.log('Conexión con MongoDB establecida.');
}

module.exports = conectarBaseDatos;
