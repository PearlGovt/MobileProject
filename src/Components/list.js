import axios from 'axios'
import { useEffect, useState } from 'react'
import { useNavigate} from "react-router-dom"

export default function List(){
    const[mobiles,setMobiles]=useState([]);
    const[brand, setBrand] = useState('');
    const navigate=useNavigate();

    function getMobiles(){
        axios.get('http://localhost:8083/mob/api/gets')
        .then((res)=>setMobiles(res.data))
        .catch((err)=>console.error(err))
    }
    
    function navigatePost(){
    navigate('/post')
    }

    function navigateUpdate(id){
        navigate(`/update/${id}`)
    }

    function delMobiles(id){
        axios.delete(`http://localhost:8083/mob/api/del/${id}`)
        .then((res)=>getMobiles())
        .catch((err)=>console.error(err))
    }
    
    function getMobilesByBrand() {
        axios.get(`http://localhost:8083/mob/api/searchByBrand/${brand}`)
        .then((res)=>setMobiles(res.data))
        .catch((err)=>console.error(err));
    }

    useEffect(getMobiles,[]);

    return(
       <div>
        <div>
        <label>SEARCH:
          <input type="text" value={brand} onChange={(e)=>setBrand(e.target.value)}/>
          <button onClick={getMobilesByBrand}>SEARCH</button>
          <button onClick={getMobiles}>RESET</button>
        </label>
      </div>

        <button onClick={navigatePost}>Post</button>
        <table>
            <thead>
                <tr>
                    <th>Id</th>
                    <th>Image</th>
                    <th>Brand</th>
                    <th>Price</th>
                    <th>Size</th>
                    <th>Color</th>
                    <th>Buttons</th>
                   
                </tr>
            </thead>
            <tbody>
                {
                    mobiles.map(x=>
                    <tr key={x.id}>
                    <td>{x.id}</td>
                    <td><img src={`data:image/png;base64,${x.image}`} alt={x.brand} width={50} /></td>
                    <td>{x.brand}</td>
                    <td>{x.price}</td>
                    <td>{x.size}</td>
                    <td>{x.color}</td>
                    <td>
                        <button onClick={()=>navigate(`/view/${x.id}`)}>View</button>
                        <button onClick={()=>navigate(`/update/${x.id}`)}>Update</button>
                        <button onClick={()=>delMobiles(x.id)}>Delete</button>
                    </td>
                    </tr>
                    )
                }
            </tbody>
        </table>
        </div>

    );
}
