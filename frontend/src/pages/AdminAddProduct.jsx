import { useState } from "react";
import api from "../api";

export default function AdminAddProduct() {
  const [p, setP] = useState({ name:"", description:"", price:"", category:"", stock:"", imageUrl:"" });
  const onChange = e => setP({...p, [e.target.name]: e.target.value});

  const submit = async (e) => {
    e.preventDefault();
    // Basic auth header: admin/admin123
    const res = await api.post("/products", p, {
      auth: { username:"admin", password:"admin123" }
    });
    alert("Product created: " + res.data.name);
  };

  return (
    <form onSubmit={submit} style={{padding:16, display:"grid", gap:8, maxWidth:480}}>
      <h2>Admin: Add Product</h2>
      <input name="name" placeholder="Name" onChange={onChange} required />
      <textarea name="description" placeholder="Description" onChange={onChange} required />
      <input name="price" type="number" step="0.01" placeholder="Price" onChange={onChange} required />
      <input name="category" placeholder="Category" onChange={onChange} />
      <input name="stock" type="number" placeholder="Stock" onChange={onChange} />
      <input name="imageUrl" placeholder="Image URL" onChange={onChange} />
      <button type="submit">Add</button>
    </form>
  );
}
