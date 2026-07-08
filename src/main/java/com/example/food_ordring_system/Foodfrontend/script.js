function registerUser(){

    let user = {

        id: document.getElementById("id").value,

        name: document.getElementById("name").value,

        email: document.getElementById("email").value,

        password: document.getElementById("password").value,

        mobile: document.getElementById("mobile").value,

        address: document.getElementById("address").value

    };

    fetch("http://localhost:8080/users",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify(user)

    })

    .then(response=>response.json())

    .then(data=>{

        alert("Registration Successful");

        window.location.href="login.html";

    })

    .catch(error=>{

        alert("Error");

        console.log(error);

    });

}