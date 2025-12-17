import axios from "axios";
import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";

export default function View() {
  const { id } = useParams();
  const [mobile, setMobile] = useState({brand: "",price: 0,size: 0,color: "",image: ""});

  useEffect(() => {
    axios.get(`http://localhost:8083/mob/api/get/${id}`)
      .then((res) => setMobile(res.data))
      .catch((err) => console.error(err));
  }, [id]);

  return (
    <div style={{ textAlign: "center", marginTop: "30px", color: "#0077cc" }}>
      <h2>MOBILE DETAILS</h2>
      <h3>BRAND: {mobile.brand}</h3>
      <h3>PRICE: ₹{mobile.price}</h3>
      <h3>SIZE: {mobile.size} inches</h3>
      <h3>COLOR: {mobile.color}</h3>

      {mobile.image && (
        <div style={{ marginTop: "20px" }}>
          <img
            src={
              mobile.image.startsWith("data:")
                ? mobile.image
                : `data:image/jpeg;base64,${mobile.image}`
            }
            alt={mobile.brand}
            style={{
              width: "250px",
              height: "auto",
              borderRadius: "10px",
              boxShadow: "0 4px 10px rgba(0,0,0,0.3)"
            }}
          />
        </div>
      )}
     <br />
      <Link to="/" style={{ color: "purple" }}>
        Back to List
      </Link> 
    </div>
  );
}
