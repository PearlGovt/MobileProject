import axios from "axios";
import { Link, useParams } from "react-router-dom";
import { useEffect, useState } from "react";

export default function Update() {
  const { id } = useParams();
  const [mobile, setMobile] = useState({brand:"",price:0,size:0,color:"",image :""});

 function getMobile(){
    axios.get(`http://localhost:8083/mob/api/get/${id}`)
    .then((res) => setMobile(res.data))
    .catch((err) => console.error(err));
  }

useEffect(getMobile,[id]);
  function UpdateMobile() {
    axios.put(`http://localhost:8083/mob/api/put/${id}`, mobile)
    .then((res) => console.log(res))
    .catch((err) => console.error(err));
    alert("Mobile details updated successfully!");
  }

  return (
    <div style={{ textAlign: "center", marginTop: "30px" }}>
      <h1>Update Mobile Details</h1>

      <label>
        Enter Brand:
        <input
          type="text"
          value={mobile.brand}
          onChange={(e) => setMobile({ ...mobile, brand: e.target.value })}
        />
      </label>
      <br />

      <label>
        Enter Price:
        <input
          type="number"
          value={mobile.price}
          onChange={(e) => setMobile({ ...mobile, price: Number(e.target.value) })}
        />
      </label>
      <br />

      <label>
        Enter Size:
        <input
          type="number"
          value={mobile.size}
          onChange={(e) => setMobile({ ...mobile, size: Number(e.target.value) })}
        />
      </label>
      <br />

      <label>
        Enter Color:
        <input
          type="text"
          value={mobile.color}
          onChange={(e) => setMobile({ ...mobile, color: e.target.value })}
        />
      </label>
      <br />

      <label>
         Upload Image:
        <input
        type="file"
        accept="image/*"
        onChange={(e) => setMobile({ ...mobile, imageFile: e.target.files[0] })}
       />
      </label>

      {mobile.image && (
        <div>
          <img
            src={mobile.image}
            alt="Mobile"
            style={{
              width: "200px",
              height: "auto",
              borderRadius: "10px",
              boxShadow: "0 4px 10px rgba(0,0,0,0.3)",
              marginTop: "10px",
            }}
          />
        </div>
      )}
      <br />

      <button onClick={UpdateMobile}>UPDATE</button>
      <br /><br />

      <Link to="/">Back to List</Link>

    </div>
  );
}


