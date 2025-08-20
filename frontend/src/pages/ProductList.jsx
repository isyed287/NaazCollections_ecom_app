import { useEffect, useState } from "react";
import api from "../api";
import { useCart } from "../CartContext";

export default function ProductList() {
  const [products, setProducts] = useState([]);
  const { add } = useCart();

  useEffect(() => { api.get("/products").then(r => setProducts(r.data)); }, []);

  return (
    <div style={{padding:16, display:"grid", gridTemplateColumns:"repeat(4,1fr)", gap:16}}>
      {products.map(p => (
        <div key={p.id} style={{border:"1px solid #ddd", borderRadius:12, padding:12}}>
          <img src={p.imageUrl} alt={p.name} style={{width:"100%", height:200, objectFit:"cover", borderRadius:8}} />
          <h3>{p.name}</h3>
          <p style={{minHeight:48}}>{p.description}</p>
          <strong>₹{p.price}</strong>
          <div style={{marginTop:8}}>
            <button onClick={() => add(p)}>Add to Cart</button>
          </div>
        </div>
      ))}
    </div>
  );
}
