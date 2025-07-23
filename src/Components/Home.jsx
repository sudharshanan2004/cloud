import { useState } from "react";

const Home=()=>{
    const [data,setData]=useState([]);
    const [input,setInput]=useState("");
    const setinp=(event)=>{
        setInput(prev=>event.target.value);
    }

    const addTask=()=>{
        console.log(input);
        setData([...data,input]);
    }

    const deleteTask=(index)=>{
        setData(data.filter((c,i)=>i!==index))
    }
    return(
        <>
            <label htmlFor="">Enter your Task:</label>
            <input type="text" onChange={setinp} />
            <br />
            <button onClick={addTask}>Add Task</button>
            {data.map((c,i)=><li key={i} onClick={()=>deleteTask(i)}>{c}</li>)}
        </>
    )
}

export default Home;