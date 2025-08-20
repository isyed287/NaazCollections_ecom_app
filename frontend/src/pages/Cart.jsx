import { useCart } from "../CartContext";
import { Link } from "react-router-dom";

export default function Cart() {
  const { items, remove, total } = useCart();
  return (
    <div style={{padding:16}}>
      <h2>Your Cart</h2>
      {items.length===0 && <p>Cart is empty.</p>}
      {/* {items.map(i => (
        <div key={i.id} style={{display:"flex", gap:12, alignItems:"center", borderBottom:"1px solid #eee", padding:"8px 0"}}>
          <img src={i.imageUrl} alt={i.name} style={{width:80, height:80, objectFit:"cover", borderRadius:8}}/>
          <div style={{flex:1}}>
            <div>{i.name}</div>
            <div>Qty: {i.qty}</div>
            <div>₹{i.price} each</div>
          </div>
          <button onClick={() => remove(i.id)}>Remove</button>
        </div>
      ))}
      <h3 style={{marginTop:16}}>Total: ₹{total.toFixed(2)}</h3> */}
      {items.map(i => (
  <div key={i.id}>
    <img src={i.imageUrl} alt={i.productName}/>
    <div>{i.productName}</div>
    <div>Qty: {i.quantity}</div>
    <div>₹{i.unitPrice} each</div>
    <button onClick={() => remove(i.productId)}>Remove</button>
  </div>
))}
<h3>Total: ₹{total.toFixed(2)}</h3>

      {items.length>0 && <Link to="/checkout"><button>Go to Checkout</button></Link>}
    </div>
  );
}
