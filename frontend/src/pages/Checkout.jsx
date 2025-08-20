import { useState } from "react";
import { useCart } from "../CartContext";

export default function Checkout() {
  const { items, total, checkout } = useCart();
  const [form, setForm] = useState({ name: "", email: "", phone: "", address: "" });
  const [loading, setLoading] = useState(false);

  const onChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const placeOrder = async (e) => {
    e.preventDefault();
    if (items.length === 0) {
      alert("Cart is empty!");
      return;
    }

    const customerInfo = {
      customerName: form.name,
      customerEmail: form.email,
      customerPhone: form.phone,
      shippingAddress: form.address,
    };

    try {
      setLoading(true);
      const order = await checkout(customerInfo);
      alert("Order placed! Order ID: " + order.id);

      // Reset form after success
      setForm({ name: "", email: "", phone: "", address: "" });
    } catch (err) {
      // Backend errors now come as JSON with { error: "message" }
      const msg =
        err?.response?.data?.error || err?.response?.data || err.message || "Checkout failed";
      alert(msg);
    } finally {
      setLoading(false);
    }
  };

  if (items.length === 0) return <div style={{ padding: 16 }}>Cart is empty.</div>;

  return (
    <form
      onSubmit={placeOrder}
      style={{ padding: 16, display: "grid", gap: 8, maxWidth: 480 }}
    >
      <h2>Checkout</h2>
      <input
        name="name"
        placeholder="Full Name"
        required
        value={form.name}
        onChange={onChange}
      />
      <input
        name="email"
        type="email"
        placeholder="Email"
        required
        value={form.email}
        onChange={onChange}
      />
      <input
        name="phone"
        placeholder="Phone"
        required
        value={form.phone}
        onChange={onChange}
      />
      <textarea
        name="address"
        placeholder="Shipping Address"
        required
        value={form.address}
        onChange={onChange}
      />
      <div>
        <strong>Total: ₹{total.toFixed(2)}</strong>
      </div>
      <button type="submit" disabled={loading}>
        {loading ? "Placing Order..." : "Place Order"}
      </button>
    </form>
  );
}
