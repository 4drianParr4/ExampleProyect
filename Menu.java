import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        int n = 0;
        System.out.println("Ingrese la dimension de la matriz: ");
        n = sc.nextInt();

        Metodos m = new Metodos();
        int[][] ME = new int[n][n];
        ObjMatriz[][] MO = new ObjMatriz[n][n];

        while (continuar) {
            System.out.println("Que desea realizar  1: Llenar matriz de enteros, 2: Mostrar matriz enteros, 3: Llenar matriz objetal, 4: Mostrar matriz objetual");
            int opt = sc.nextInt();
            switch (opt) {
                case 1:
                    ME = m.LlenarMatrizEntera(ME);
                    break;
                case 2:
                    m.MostrarMatrizEntera(ME);
                    break;
                case 3:
                    MO = m.LlenarMatrizObjetual(MO);
                    break;
                case 4:
                    m.MostrarMatrizObjetual(MO);
                    break;
                case 5:
                    System.out.println("Hasta luego");
                    continuar = false;
                    break;
            
                default:
                    System.out.println("Esa opcion no es valida, por favor validar");
                    break;
            }
        }

    }
}
