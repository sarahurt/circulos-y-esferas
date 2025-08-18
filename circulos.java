// ANALISIS
/*entrada: el radio (double)que nos da el usuario 
 * salidas: el ares del ciculos daod el radio (double)
 * volumen de la esfera del raidio de usurio (double)
 * ejemplol: radio = 3 area=28,28 volumen=113,097
 */

import java.util.Scanner;
import java.lang.Math.*;

public class circulos {
    
     public static void main(String[] args) {

        Scanner escaner = new Scanner(System.in);
        double radio;
        double area;
        double volumen;

        System.out.println("Ingrese el radio a calcular:");
        radio= escaner.nextDouble();
        volumen = calcularvolumen(radio);
        area = calculararea(radio);
        System.out.println(" el area del curculo es:" + area);
        System.out.println("el volumen de la esfera es:" + volumen);
     }
/* descripicon: estemetodo calcular volumen toma el radio r que es ingresado por el usuario  y aplica la formula 
 * del volumen de la esfera, que es 4/3 * pi *r al 3 
 * @param double r el radio proporcionado por el usuario
 * @return: double el volumen de la esfera ya calculado 
 */
     public static double calcularvolumen (double r){
        return Math.pow(r,3) * Math.PI*(4.0/3.0);
     }
/* descripcion: este metodo (calcular area) toma el radio (r) dado por el usuario y aplica la formula
 * para calcula rle area del circulo osea pi + r al 2 
 * @param double r el radio que nos da el usuario
 * @return double el are del circulo ya calculado 
 */
     public static double calculararea (double r){
      return Math.pow (r,2)* Math.PI;
     }
}