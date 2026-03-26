# Excepciones en java

## 1. Que es una Excepcion?
>Una excepcion es un error que ocurre durante la ejecucion del programa e interrumpe el flujo normal de este

**Ejemplos comunes**

- Dividir entre 0
- Convertir "Hola" a numero
- Acceder a una posicion inexistente de un arreglo

## La estructura basica de una excepcion

```java
try{
    // Codigo que puede generar error
}catch(tipoDeExcepcion e){
    // Codigo que maneja el error
}finally{
    // Opcinal, siempre se ejecuta
}
```
## Tipos de Excepciones

- Checked (Obligatorias)
Java obliga a manejarlas. Ejemplo: 
    1. IOException
    2. SQLException

- Unchecked (RuntimeException)
Java no obliga a manejarlas. Pero si es necesario Ejemplo:
    1. ArithmeticException
    2. NullPointerException
    3. NumberFormatException

## Ejemplo 1: Division entre 0
```java
package excepciones;

public class DivisionCeroException {
    public static void main(String[] args) {
        int n1, n2, r;

        try {
            n1 = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Ingrese el primer número: "));
            n2 = Integer.parseInt(javax.swing.JOptionPane.showInputDialog("Ingrese el segundo número: "));

            r = n1/n2;

            javax.swing.JOptionPane.showMessageDialog(null, "El resultado de la división es: "+r);
        } catch (ArithmeticException e) {
            javax.swing.JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
}
```
