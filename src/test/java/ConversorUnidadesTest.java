import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

class ConversorUnidadesTest {

//Método metrosACentimetros(double metros)
//Método metrosAMilimetros(double metros)
//Método centimetrosAMilimetros(double centimetros)
//Método milimetrosAMetros(double milimetros)
    
// clase para poder implentear las pruebas 

    @Test
    void metrosACentimetros(){
        assertEquals(100,new ConversorUnidades().metrosACentimetros(1));}
         // Primer test basado en que si me a 1 metro debe devoclerbe 100 centimetro para el debido metodo
         // immplentadmos esa idea para los demas metodos basados en la conversion debida

    @Test
    void metrosAMilimetros(){
        assertEquals(1000,new ConversorUnidades().metrosAMilimetros(1));}

    @Test
    void centimetrosAMilimetros(){
        assertEquals(10,new ConversorUnidades().centimetrosAMilimetros(1));}

      @Test
    void milimetrosAMetros(){
        assertEquals(1,new ConversorUnidades().milimetrosAMetros(1000));}




}
