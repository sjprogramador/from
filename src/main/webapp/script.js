const $btnSignIn= document.querySelector('.sign-in-btn'),
        $btnSignUp= document.querySelector('.sign-up-btn'),
        $signUp = document.querySelector('.sign-up'),
        $signIn = document.querySelector('.sign-in');

document.addEventListener('click', e =>{
    if(e.target === $btnSignUp || e.target === $btnSignIn){
        $signUp.classList.toggle('active');
        $signIn.classList.toggle('active')
    }
});


// function iniciarSesion(event){
//     event.preventDefault();
//     var username = document.getElementById("hola").value;
//     var password = document.getElementById("hola").value;
//     if (username === "hola" && password === "hola") {
//       Swal.fire({
//         position: 'top-end',
//         icon: 'success',
//         title: 'Your work has been saved',
//         showConfirmButton: false,
//         timer: 1500
//       }).then((result) => {
//         if(result.isConfirmed){
//           window.location.href = "index.html";
//         }
//       })
//       } else {
//           Swal.fire('incorrecto')
//       }
// }

