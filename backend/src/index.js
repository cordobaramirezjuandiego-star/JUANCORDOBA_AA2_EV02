require('dotenv').config();
const express = require('express');
const cors = require('cors');
const conectarBaseDatos = require('./config/database');
const productoRoutes = require('./routes/producto.routes');

const app = express();
const puerto = process.env.PORT || 3000;

// Middlewares para JSON y comunicación entre el cliente y la API.
app.use(cors({ origin: process.env.CLIENT_ORIGIN || 'http://localhost:4200' }));
app.use(express.json({ limit: '1mb' }));

app.get('/api/health', (req, res) => {
  res.json({ estado: 'activo', servicio: 'Gestión de Productos API' });
});
app.use('/api/productos', productoRoutes);

// Ruta de respaldo para endpoints inexistentes.
app.use((req, res) => res.status(404).json({ mensaje: 'Ruta no encontrada.' }));

async function iniciarServidor() {
  try {
    await conectarBaseDatos();
    app.listen(puerto, () => console.log(`API disponible en http://localhost:${puerto}`));
  } catch (error) {
    console.error('No fue posible iniciar la aplicación:', error.message);
    process.exit(1);
  }
}

iniciarServidor();
