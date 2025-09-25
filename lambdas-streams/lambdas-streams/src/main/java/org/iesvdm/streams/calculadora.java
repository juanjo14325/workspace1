package org.iesvdm.streams;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;  
public class calculadora {

    private static Map<String, Operacion> mapOperaciones = new HashMap<>();

    // validar
    // operar
    private static Map<String, OperacionStr> mapOperacionesStr = new HashMap<>();

    private void inicializar (){
        Operacion operacionSuma = (x,y) -> x+y;
        mapOperaciones.put("+",(x,y) -> x+y);
        mapOperaciones.put("add",(x,y) -> x+y);

        mapOperaciones.put("-",(x,y) -> x-y);
        mapOperaciones.put("sub",(x,y) -> x-y);
        
        mapOperaciones.put("*",(x,y) -> x*y);
        mapOperaciones.put("mul",(x,y) -> x*y);

        mapOperaciones.put("/",(x,y) -> x/y);
        mapOperaciones.put("div",(x,y) -> x/y);

        OperacionStr upper = a -> a.toUpperCase();
        mapOperacionesStr.put("upper",  upper);

        mapOperacionesStr.put("lower",  s -> s.toLowerCase());


    }
    public static void main(String[] args) {
;
        
    
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        while (true){

            input = scanner.nextLine();

            if(input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("salir")){
                return;
            }

            String [] instruccion = input.trim().split(" ");

            if (instruccion.length != 3 ){
                System.out.println("Formato de entrada " + input + " incorrecto");
            }else {

                if (mapOperaciones.keySet().contains(instruccion[0])){

                    Double oper1 = parseo(instruccion[1]);   
                    Double oper2 = parseo(instruccion[2]);   

                    if(oper1 != null && oper2 != null){

                        Operacion op = mapOperaciones.get(instruccion[0]);
                        Double resultado = op.oper(oper1, oper2);
                        System.out.println("Resultado: " + resultado);

                }else{
                    System.out.println("Operacion " + instruccion[0] + " no contemplada");
                }
            }
        }
        input = scanner.nextLine();
        
        }
    }

    private static Double parseo(String s){
        try{
            return Double.parseDouble(s);
        }catch(NumberFormatException e){
            System.out.println("Error en el formato del numero " + s);
            return null;
        }
    }
}
