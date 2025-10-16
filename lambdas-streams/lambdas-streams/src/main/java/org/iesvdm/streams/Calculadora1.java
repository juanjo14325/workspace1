
package org.streams;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Predicate;

public class Calculadora1 {

private static Map<String, Operacion> mapOperaciones = new HashMap<>();

private static Map<String, OperacionStr> mapOperacionesStr = new HashMap<>();

private void inicializar() {

Operacion suma= ((x, y) -> x + y);
Operacion resta = ((x, y) -> x - y);
Operacion mult = ((x, y) -> x * y);
Operacion div = ((x, y) -> {
    if (y ==0){
        throw new IllegalArgumentException();
    }
});

mapOperaciones.put("+", suma);
mapOperaciones.put("add", suma);

mapOperaciones.put("-", resta);
mapOperaciones.put("sub", resta);

mapOperaciones.put("mul", mult);
mapOperaciones.put("*", mult);

mapOperaciones.put("/", div);
mapOperaciones.put("div", div);

////////////////////////////////////
/// OperacionesStr
///

OperacionStr upper = a -> a.toUpperCase();
mapOperacionesStr.put("upper", upper);

mapOperacionesStr.put("lower", s -> s.toLowerCase());

mapOperacionesStr.put("lower", s -> {
    return s.toLowerCase();
});


}


public static void main(String [] args) {

Scanner sc = new Scanner(System.in);
String input = sc.nextLine();
boolean salir = false;
}

public static boolean validarNum (String[] arr) {
    boolean salida = false;
    if (instruccionArr.length == 1) {

    }
        try {
            Integer.parseInt(instruccionArr[0]);
            salida = true;
        } catch (Exception e) {
            salida = false;
        }
    
    return salida;

while(!salir){

//convertimos el input en un Ararray
String[] instruccionArr = input.trim().split(" ");

//Valido input y hago la operacion correspondiente.
if(validarInput.validarNum(instruccionArr)){

    Predicate<Integer> predicadoEsPar = (num) -> num % 2 == 0;
    Predicate<Integer> predicadoEsPrimo = num -> {
        int cont = 2;
        boolean esPrimo = true;
        while (esPrimo && cont <= Math.sqrt(num)) {
           esPrimo = num % cont != 0;
            cont++;
        }
    };

    if (predicadoEsPrimo.test(Integer.parseInt(instruccionArr[0]))) {
        
        System.out.println("El numero es primo");
        
    }
    if (predicadoEsPar.test(Integer.parseInt(instruccionArr[0]))) {

        System.out.println("El numero es par");

    }

    }else if (validarInput.validarStr(instruccionArr, mapOperacionesStr.keySet())) {



    } else if(validarInput.validar(instruccionArr, mapOperaciones.keySet())) {  

    Operacion.calcular(instruccionArr, mapOperaciones);

    }

    //Pido nuevo input
    input = sc.nextLine();

    //Condicion de salida
    salir = input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("salir");



    }

    sc.close();

    }





}