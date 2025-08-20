import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import { CartProvider } from "./CartContext";
import ProductList from "./pages/ProductList";
import Cart from "./pages/Cart";
import Checkout from "./pages/Checkout";
import AdminAddProduct from "./pages/AdminAddProduct";
import Orders from "./pages/Orders";

export default function App() {
  return (
    <CartProvider>
      <BrowserRouter>
        <header style={{display:"flex", gap:12, padding:12, borderBottom:"1px solid #eee"}}>
          <Link to="/"><strong>Naaz Collections</strong></Link>
          <Link to="/cart">Cart</Link>
          <Link to="/admin/add">Admin</Link>
        </header>
        <Routes>
          <Route path="/" element={<ProductList />} />
          <Route path="/cart" element={<Cart />} />
          <Route path="/checkout" element={<Checkout />} />
          <Route path="/admin/add" element={<AdminAddProduct />} />
          <Route path="/orders" element={<Orders />} />
        </Routes>
      </BrowserRouter>
    </CartProvider>
  );
}
