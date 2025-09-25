package org.iesvdm.streams;

public class DishBajaCalorias {
    public boolean evaluar(Dish d){
        return d.getCalories() < 400;
    }

}
