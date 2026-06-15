document.addEventListener('DOMContentLoaded', () => {
    const productsGrid = document.getElementById('products-grid');
    const addForm = document.getElementById('add-product-form');
    const formMessage = document.getElementById('form-message');
    const totalCountVal = document.getElementById('total-count');
    const filterButtons = document.querySelectorAll('.filter-btn');

    let allProducts = [];
    let activeCategory = 'all';

    // Fetch and display products
    async function fetchProducts() {
        showLoading();
        try {
            const response = await fetch('/api/items');
            if (!response.ok) throw new Error('Failed to fetch catalog data');

            allProducts = await response.json();
            updateStats();
            renderProducts();
        } catch (error) {
            console.error('Fetch error:', error);
            productsGrid.innerHTML = `
                <div class="loading-state">
                    <span style="font-size: 3rem">⚠️</span>
                    <p style="color: var(--danger)">Error loading products catalog. Please check server logs.</p>
                    <button class="btn btn-secondary" onclick="window.location.reload()">Retry</button>
                </div>
            `;
        }
    }

    // Render products based on active filter
    function renderProducts() {
        const filtered = activeCategory === 'all'
            ? allProducts
            : allProducts.filter(p => p.itemCategoryId.toLowerCase() === activeCategory.toLowerCase());

        if (filtered.length === 0) {
            productsGrid.innerHTML = `
                <div class="loading-state">
                    <span style="font-size: 3rem">🍽️</span>
                    <p>No products found in this category.</p>
                </div>
            `;
            return;
        }

        productsGrid.innerHTML = filtered.map(product => `
            <article class="product-card">
                <div class="product-img-wrapper">
                    <img src="${product.imageResourceId}" alt="${product.stringResourceId}" class="product-img" onerror="this.src='https://images.unsplash.com/photo-1542838132-92c53300491e?auto=format&fit=crop&q=80&w=600'">
                    <span class="category-tag">${product.itemCategoryId}</span>
                </div>
                <div class="product-info">
                    <h4 class="product-name">${product.stringResourceId}</h4>
                    <div class="product-meta">
                        <div class="product-price">
                            <span class="price-lbl">Price</span>
                            <span class="price-val">Rs. ${product.item_price}</span>
                        </div>
                        <span class="qty-val">${product.itemQuantity}</span>
                    </div>
                    <div class="card-actions">
                        <button class="btn btn-danger delete-btn" data-name="${product.stringResourceId}">Remove</button>
                    </div>
                </div>
            </article>
        `).join('');

        // Attach delete handlers
        document.querySelectorAll('.delete-btn').forEach(btn => {
            btn.addEventListener('click', async (e) => {
                const name = e.target.getAttribute('data-name');
                if (confirm(`Are you sure you want to remove "${name}"?`)) {
                    await deleteProduct(name);
                }
            });
        });
    }

    // Delete a product
    async function deleteProduct(name) {
        try {
            const response = await fetch(`/api/items/${encodeURIComponent(name)}`, {
                method: 'DELETE'
            });

            const result = await response.json();
            if (!response.ok) throw new Error(result.error || 'Failed to delete product');

            showMessage('success', `Product "${name}" deleted successfully`);
            fetchProducts();
        } catch (error) {
            showMessage('error', error.message);
        }
    }

    // Add a new product
    addForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const stringResourceId = document.getElementById('stringResourceId').value.trim();
        const itemCategoryId = document.getElementById('itemCategoryId').value;
        const itemQuantity = document.getElementById('itemQuantity').value.trim();
        const item_price = document.getElementById('item_price').value;
        const imageResourceId = document.getElementById('imageResourceId').value.trim();

        const payload = {
            stringResourceId,
            itemCategoryId,
            itemQuantity,
            item_price,
            imageResourceId
        };

        try {
            const response = await fetch('/api/items', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });

            const result = await response.json();
            if (!response.ok) throw new Error(result.error || 'Failed to create product');

            showMessage('success', `Added "${stringResourceId}" to catalog`);
            addForm.reset();
            fetchProducts();
        } catch (error) {
            showMessage('error', error.message);
        }
    });

    // Helper: Show action message banners
    function showMessage(type, text) {
        formMessage.className = `message-banner ${type}`;
        formMessage.textContent = text;

        // Auto scroll to message
        formMessage.scrollIntoView({ behavior: 'smooth', block: 'nearest' });

        setTimeout(() => {
            formMessage.style.display = 'none';
        }, 5000);
    }

    // Helper: Display UI stats
    function updateStats() {
        totalCountVal.textContent = allProducts.length;
    }

    // Helper: Show loading spinner
    function showLoading() {
        productsGrid.innerHTML = `
            <div class="loading-state">
                <div class="spinner"></div>
                <p>Loading products...</p>
            </div>
        `;
    }

    // Filter categories click handlers
    filterButtons.forEach(btn => {
        btn.addEventListener('click', (e) => {
            filterButtons.forEach(b => b.classList.remove('active'));
            btn.classList.add('active');
            activeCategory = btn.getAttribute('data-category');
            renderProducts();
        });
    });

    // Initial load
    fetchProducts();
});
