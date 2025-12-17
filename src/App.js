import logo from './logo.svg';
import './App.css';
import List from './Components/list';
import Post from './Components/post';
import Update from './Components/update';
import View from './Components/view';
import { Routes,Route} from 'react-router-dom';

function App() {
  return (
     <div>
      <h1>MOBILE SHOP</h1>
      <Routes>
        <Route path='/' element={<List/>}/>
        <Route path='/post' element={<Post/>}/>
        <Route path='/update/:id' element={<Update/>}/>
        <Route path='/view/:id' element={<View/>}/>
      </Routes>
      <h2>THANK YOU</h2>
    </div>
  );
}

export default App;
