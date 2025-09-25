package org.iesvdm.streams;

import java.util.Map;

public interface Operacion {

    
       public double oper(double x, double y);    

        public static String transformar(String[]instruccion, Map<String, OperacionStr> mapOperacionesStr){
            
            return mapOperacionesStr.get(instruccion[0]).transforma(instruccion[1]);
        }
}
