public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Media de los habitantes de distintos paises: ");
        String[] paises = ControlMatrices.crearArrayNombrePaises(null);
        int[][] estaturas = ControlMatrices.crearyRellenarArrayEstatura(null);
        ControlMatrices.mostrarArrayconEstatura(paises, estaturas);
    }
}
