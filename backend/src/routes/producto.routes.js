const express = require('express');
const productoController = require('../controllers/producto.controller');

const router = express.Router();

// Cada verbo HTTP se asocia con la operación CRUD correspondiente.
router.get('/', productoController.listar);
router.get('/:id', productoController.obtenerPorId);
router.post('/', productoController.crear);
router.put('/:id', productoController.actualizar);
router.delete('/:id', productoController.eliminar);

module.exports = router;
