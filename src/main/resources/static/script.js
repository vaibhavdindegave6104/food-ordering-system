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


function login(){

    let email=document.getElementById("email").value;
    let password=document.getElementById("password").value;

    fetch(`http://localhost:8080/users/login/${email}/${password}`)

    .then(response=>response.json())

    .then(data=>{

        if(data.id){

            alert("Login Successful");

            window.location.href="menu.html";

        }else{

            alert("Invalid Email or Password");

        }

    })

}


window.onload = function () {

    fetch("http://localhost:8080/Foods")

        .then(response => response.json())

        .then(data => {

            let table = document.getElementById("foodTable");

            data.forEach(food => {

                table.innerHTML += `
                <tr>
                    <td>${food.id}</td>
                    <td>${food.name}</td>
                    <td>${food.price}</td>
                    <td>${food.category}</td>
                    <td>
                 <button onclick="orderFood('${food.name}', ${food.price})">
                   Order
                 </button>
                     </td>
                </tr>
                `;

            });

        });

}


function orderFood(foodName, price) {

    alert(
        "Order Placed!\n\n" +
        "Food: " + foodName +
        "\nPrice: ₹" + price
    );

}



