import { createContext, useContext, useEffect, useState } from "react";
import api from "./api";

const CartContext = createContext();

export function CartProvider({ children }) {
  const [items, setItems] = useState([]);
  const [cartId, setCartId] = useState(localStorage.getItem("cartId"));

  useEffect(() => {
    if (!cartId) {
      api.get("/cart/new").then(res => {
        localStorage.setItem("cartId", res.data);
        setCartId(res.data);
      });
    } else {
      loadCart();
    }
  }, [cartId]);

  const loadCart = async () => {
    if (!cartId) return;
    const res = await api.get("/cart", { params: { cartId } });
    setItems(res.data);
  };

  const add = async (product) => {
    await api.post(`/cart/add?cartId=${cartId}`, {
      productId: product.id,
      productName: product.name,
      unitPrice: product.price,
      imageUrl: product.imageUrl,
      quantity: 1,
    });
    await loadCart();
  };

  const remove = async (productId) => {
    await api.delete(`/cart/${cartId}/remove/${productId}`);
    await loadCart();
  };

  const clear = async () => {
    for (let item of items) {
      await remove(item.productId);
    }
  };

  const checkout = async (customerInfo) => {
    if (!cartId) throw new Error("Cart ID missing");
    const res = await api.post(`/cart/checkout?cartId=${cartId}`, customerInfo);
    setItems([]); // clear local cart after successful checkout
    return res.data;
  };

  const total = items.reduce((sum, i) => sum + i.unitPrice * i.quantity, 0);

  return (
    <CartContext.Provider value={{ items, add, remove, clear, checkout, total, cartId }}>
      {children}
    </CartContext.Provider>
  );
}

export const useCart = () => useContext(CartContext);
