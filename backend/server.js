const express = require('express');
const cors = require('cors');
const fs = require('fs');
const path = require('path');

const app = express();
const PORT = process.env.PORT || 3000;
const DB_PATH = path.join(__dirname, 'data', 'database.json');

app.use(cors());
app.use(express.json());
app.use(express.static(path.join(__dirname, 'public')));

// Helper function to read the database
function readDatabase() {
    try {
        if (!fs.existsSync(DB_PATH)) {
            return [];
        }
        const data = fs.readFileSync(DB_PATH, 'utf8');
        return JSON.parse(data);
    } catch (error) {
        console.error('Error reading database file:', error);
        return [];
    }
}

// Helper function to write to the database
function writeDatabase(data) {
    try {
        fs.writeFileSync(DB_PATH, JSON.stringify(data, null, 2), 'utf8');
        return true;
    } catch (error) {
        console.error('Error writing to database file:', error);
        return false;
    }
}

// API: Get all items
app.get('/api/items', (req, res) => {
    const items = readDatabase();
    res.json(items);
});

// API: Add a new item
app.post('/api/items', (req, res) => {
    const { stringResourceId, itemCategoryId, itemQuantity, item_price, imageResourceId } = req.body;

    if (!stringResourceId || !itemCategoryId || !itemQuantity || !item_price || !imageResourceId) {
        return res.status(400).json({ error: 'All fields are required' });
    }

    const items = readDatabase();

    // Check if item already exists by name
    if (items.some(item => item.stringResourceId.toLowerCase() === stringResourceId.toLowerCase())) {
        return res.status(400).json({ error: 'A product with this name already exists' });
    }

    const newItem = {
        stringResourceId,
        itemCategoryId,
        itemQuantity,
        item_price: parseInt(item_price, 10),
        imageResourceId
    };

    items.push(newItem);
    if (writeDatabase(items)) {
        res.status(201).json(newItem);
    } else {
        res.status(500).json({ error: 'Failed to write to database' });
    }
});

// API: Delete an item by its name (stringResourceId)
app.delete('/api/items/:name', (req, res) => {
    const itemName = req.params.name;
    const items = readDatabase();

    const filteredItems = items.filter(item => item.stringResourceId !== itemName);

    if (items.length === filteredItems.length) {
        return res.status(404).json({ error: 'Product not found' });
    }

    if (writeDatabase(filteredItems)) {
        res.json({ message: 'Product deleted successfully' });
    } else {
        res.status(500).json({ error: 'Failed to write to database' });
    }
});

app.listen(PORT, () => {
    console.log(`Flash Cart Backend server running on port ${PORT}`);
    console.log(`Admin Dashboard: http://localhost:${PORT}/`);
    console.log(`API Endpoint: http://localhost:${PORT}/api/items`);
});
