const express = require('express');
const cors = require('cors');
const bodyParser = require('body-parser');

const app = express();
const PORT = 3000;

app.use(cors());
app.use(bodyParser.json());

// Base de datos en memoria
let notas = [];
let nextId = 1;

// GET - Todas las notas
app.get('/api/notas', (req, res) => {
    console.log('GET /api/notas - Enviando', notas.length, 'notas');
    res.json(notas);
});

// GET - Una nota
app.get('/api/notas/:id', (req, res) => {
    const nota = notas.find(n => n.id === parseInt(req.params.id));
    if (!nota) {
        console.log('Nota no encontrada:', req.params.id);
        return res.status(404).json({ error: 'Nota no encontrada' });
    }
    console.log('GET /api/notas/:id - Enviando nota:', nota.id);
    res.json(nota);
});

// POST - Crear nota
app.post('/api/notas', (req, res) => {
    const nuevaNota = {
        id: nextId++,
        title: req.body.title || 'Sin título',
        content: req.body.content || '',
        imageUri: req.body.imageUri || null,
        timestamp: Date.now()
    };
    notas.push(nuevaNota);
    console.log('POST /api/notas - Nota creada:', nuevaNota.id);
    res.status(201).json(nuevaNota);
});

// DELETE - Eliminar nota
app.delete('/api/notas/:id', (req, res) => {
    const index = notas.findIndex(n => n.id === parseInt(req.params.id));
    if (index === -1) {
        console.log('DELETE - Nota no encontrada:', req.params.id);
        return res.status(404).json({ error: 'Nota no encontrada' });
    }
    
    const notaEliminada = notas.splice(index, 1)[0];
    console.log('DELETE /api/notas/:id - Nota eliminada:', notaEliminada.id);
    res.json({ mensaje: 'Nota eliminada', nota: notaEliminada });
});

// Endpoint de prueba
app.get('/', (req, res) => {
    res.json({ mensaje: 'Backend funcionando correctamente' });
});

app.listen(PORT, () => {
    console.log(` Backend corriendo en http://localhost:${PORT}`);
});