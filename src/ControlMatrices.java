import java.util.Arrays;

public class ControlMatrices {
    public static String[] crearArrayNombrePaises(String[] paises) {
        paises = new String[4];
        paises = new String[] { "España: ", "Rusia: ", "Japón: ", "Australia: " };
        return paises;
    }

    public static int[][] crearyRellenarArrayEstatura(int[][] estaturas) {
        estaturas = new int[4][10];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 10; j++) {
                estaturas[i][j] = (int) (Math.random() * (240 - 140 + 1)) + 140;
            }
        }
        return estaturas;
    }

    public static void mostrarArrayconEstatura(String[] paises, int[][] estaturas) {
        for (int i = 0; i < paises.length; i++) {
            System.out.print(paises[i] + " ");
            System.out.println(Arrays.toString(estaturas[i]));
        }
    }
}
