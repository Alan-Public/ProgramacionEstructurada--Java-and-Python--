console.log("Hola mundo, JavaScript")


const numeroSolicitado=()=>{
    return prompt("Introduce un valor para la tabla");

}

const validarNumero = ()=>{

    let numero;
    let sentinel = true;

    do {
        let valor = numeroSolicitado();
        numero = Number(valor);
        if(!isNaN(numero) && Number.isInteger(numero) && numero>0){
            sentinel = false;
        }else{
            alert("Numero entero no valido");
        }
    } while (sentinel);
    
    return numero;
}

const tabla = numero =>{
    let tabla = `Tabla del ${numero}\n`;
    for(let i = 1; i<=10; i++){
        tabla += `${i} x ${numero} = ${numero*i}\n`;
    }
    return tabla;
}

const numero = tabla(validarNumero());

console.log(numero);

