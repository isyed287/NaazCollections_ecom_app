import { useState } from "react";
import api from "../api";

export default function Orders() {
  const [email, setEmail] = useState("");
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(false);

  const fetchOrders = async () => {
    try {
      setLoading(true);
      const res = await api.get("/orders/by-email", { params: { customerEmail: email } });
      setOrders(res.data);
    } catch (err) {
      alert(err?.response?.data || err.message || "Failed to fetch orders");
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    fetchOrders();
  };

  return (
    <div className="p-6 max-w-4xl mx-auto">
      <form onSubmit={handleSubmit} className="mb-6 flex flex-col sm:flex-row gap-2">
        <input
          type="email"
          placeholder="Enter your email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
          className="border rounded px-4 py-2 flex-1"
        />
        <button
          type="submit"
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          {loading ? "Fetching..." : "Submit"}
        </button>
      </form>

      {orders.length === 0 && !loading && <div>No orders found for {email}</div>}

      <div className="grid gap-4">
        {orders.map((order) => (
          <div key={order.id} className="border rounded shadow-sm p-4 bg-white">
            <div className="flex justify-between mb-2">
              <div>
                <strong>Order ID:</strong> {order.id}<br />
                <strong>Total:</strong> ₹{order.totalAmount.toFixed(2)}
              </div>
              <div>
                <strong>Date:</strong> {new Date(order.createdAt).toLocaleString()}
              </div>
            </div>
            <div>
              <strong>Items:</strong>
              <ul className="list-disc list-inside">
                {order.items.map((item) => (
                  <li key={item.productId}>
                    {item.productName} x {item.quantity} (@ ₹{item.unitPrice})
                  </li>
                ))}
              </ul>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
