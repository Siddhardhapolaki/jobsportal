import { useState } from 'react'
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './jobsportal/views/nav';
import Home from './jobsportal/pages/home'
import Login from './jobsportal/pages/login';
import SignIn from './jobsportal/pages/signin';
import Jobs from './jobsportal/pages/jobs';
import Companies from './jobsportal/pages/companies';
import './App.css'


function App() {
  const [count, setCount] = useState(0)

  return (
    <>
       <Router>
      <Navbar />
      <div style={{ padding: '20px' }}>
        <Routes>
          <Route path="/" element={<Home/>} />
          <Route path="/login" element={<Login/>} />
          <Route path="/signin" element={<SignIn />} />
          <Route path="/jobs" element={<Jobs/>} />
          <Route path="/companies" element={<Companies/>}/>
          
        </Routes>
      </div>
    </Router>
    </>
  )
}

export default App
