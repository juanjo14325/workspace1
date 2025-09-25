package org.iesvdm.streams;

public class validarImpput {

    public static boolean validarNum(String [] instruccion, java.util.Set<String> setOperacionesStr){

        if (instruccion.length != 2 ){
            System.out.println("Formato de entrada " + String.join(" ", instruccion) + " incorrecto");
            return false;
        }else {

            if (setOperacionesStr.contains(instruccion[0])){

                return true;

            }else{
                System.out.println("Operacion " + instruccion[0] + " no contemplada");
                return false;
            }
        }

    }

    public static boolean validarStr(String [] instruccion, java.util.Set<String> setOperaciones){

        if (instruccion.length != 3 ){
            System.out.println("Formato de entrada " + String.join(" ", instruccion) + " incorrecto");
            return false;
        }else {

            if (setOperaciones.contains(instruccion[0])){

                return true;

            }else{
                System.out.println("Operacion " + instruccion[0] + " no contemplada");
                return false;
            }
        }

    }
    
    
}
