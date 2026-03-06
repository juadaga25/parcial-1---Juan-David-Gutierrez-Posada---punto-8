
import java.util.Scanner;

public class metodos {
    int cont = 0;

    Scanner sc = new Scanner(System.in);

    public Obj[][] crearMatriz(Obj[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                Obj o = new Obj();

                System.out.println("Ingresa el nombre del producto: ");
                o.setNombre(sc.next());
                System.out.println("Ingresa el peso del producto: ");
                o.setPeso(sc.nextDouble());
                System.out.println("Ingresa el precio del producto: ");
                o.setPrecio(sc.nextDouble());
                System.out.println("Ingresa la categoria del producto: ");
                System.out.println("1. Lacteos");
                System.out.println("2. Carnes");
                System.out.println("3. Frutas");
                System.out.println("4. Verduras");
                int categoria = 0;
                categoria = sc.nextInt();
                switch (categoria)
                {
                    case 1:
                        o.setCategoria("Lacteos");
                        break;
                    case 2:
                        o.setCategoria("Carnes");
                        break;
                    case 3:
                        o.setCategoria("Frutas");
                        break;
                    case 4:
                        o.setCategoria("Verduras");
                        break;
                    default:
                        System.out.println("Opcion no valida");
                        break;
                }cont++;

                m[i][j] = o;
            }
        }

        return m;
        
    }
    

    public void mostrar (Obj[][]m){
        
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("El nombre del prodcuto ingresado es:" + m[i][j].getNombre());
                System.out.println("El peso del producto ingresado es:" + m[i][j].getPeso());
                System.out.println("El precio del producto ingresado es:" + m[i][j].getPrecio());
                System.out.println("La categoria del prodcuto ingresada es:" + m[i][j].getCategoria());
                System.out.println("-----------------------------");
                
                
            }
            
        }
        System.out.println("la cantidad de productos ingresados fueron: " + cont + " productos");
        System.out.println("la cantidad de productos ingresados fueron: " + cont/2 + " productos por categoria");
        System.out.println("frutas: " + cont/4 + " productos");
        System.out.println("verduras: " + cont/4 + " productos");
        System.out.println("carnes: " + cont/4 + " productos");
        System.out.println("lacteos: " + cont/4 + " productos");

    }
}
