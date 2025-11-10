package org.example.bisiesto;

public class BisiestoModel {
    public boolean comprobarBisiesto(int anyo){
        if((anyo % 4 == 0 && anyo % 100 != 0)){
            return true;
        }
        else {
            return false;
        }
    }
}
