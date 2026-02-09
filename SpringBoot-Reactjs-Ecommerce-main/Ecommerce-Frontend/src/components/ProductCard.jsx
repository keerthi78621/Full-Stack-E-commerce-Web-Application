function ProductCard({ product }) {
  return (
    <div className="card">
      <img
        src={`http://localhost:8080/api/product/${product.id}/image`}
        alt={product.name}
      />

      <h5>{product.name}</h5>
      <p>₹{product.price}</p>

      {/* 🔴 OUT OF STOCK LABEL */}
      {!product.productAvailable && (
        <span className="badge bg-danger">Out of Stock</span>
      )}

      {/* 🔴 DISABLE BUTTON */}
      <button
        disabled={!product.productAvailable}
        className="btn btn-primary"
      >
        Add to Cart
      </button>
    </div>
  );
}