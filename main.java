import java.util.Scanner;
public class main {
    
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("Ingrese la dimension de la matriz: ");
       int n = sc.nextInt();

       metodos m = new metodos();
         Obj[][] matriz = new Obj[n][n];
            m.crearMatriz(matriz);
            m.mostrar(matriz);
    }
}
