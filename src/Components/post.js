import axios from "axios";
import { useState } from "react";

export default function Post() {

  const [mobile, setMobile] = useState({brand: "",price: 0,size: 0,color: "",image:""});

  function PostMobile() {
    axios.post("http://localhost:8083/mob/api/post", mobile, {headers:
      {"Content-Type":"multipart/form-data"}
    })
    .then((res) => {console.log(res.data);
    alert("Mobile data saved successfully!");
    setMobile({ brand: "", price: 0, size: 0, color: "", image:""}) })
    .catch((err) => console.error(err));
  }

  return (
    <div>
      <h2>Enter Mobile Details</h2>
     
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
          onChange={(e) => setMobile({ ...mobile, price: e.target.value })}
        />
      </label>
      <br />

      <label>
        Enter Size:
        <input
          type="number"
          value={mobile.size}
          onChange={(e) => setMobile({ ...mobile, size: e.target.value })}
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
        Enter Image:
        <input
          type="file"
          onChange={(e) => setMobile({ ...mobile, image: e.target.files[0] })}
        />
      </label>
      <br />

      <button onClick={PostMobile}>SAVE</button>
     
    </div>
  );
}
