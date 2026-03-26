// Funciones js

//Funciones tradicionales
function saludar(){
    console.log("Hola javascript")
}

//Funciones anonimas
function saludar2(nombre){
    console.log("Hola, ", nombre)
}

//Funciones con flechas
function sumar(n1, n2){
    return n1+n2
}

saludar();
saludar2("alan");
let suma = sumar(1,3);
console.log("la suma es = ", suma);

const saludar3= function(){
    console.log("hola desde anonima");
}
const saludar4= function(nombre){
    console.log("hola " + nombre);
}
const sumar2 = function(n1, n2){
    return n1+n2;
}
saludar3();
saludar4("alan");
console.log(sumar2(1,1));

const saludar5=()=>{
    console.log("Hola mundo");

}
const saludar6=(nombre)=>{
    console.log("Hola ", nombre);

}
const sumar3=(n1,n2)=>{
    return n1+n2;
}

saludar5();
saludar6("alan");
console.log(sumar3(1,2));

