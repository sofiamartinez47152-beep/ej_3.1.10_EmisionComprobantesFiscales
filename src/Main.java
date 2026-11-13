public class Main {
    public static void main(String[] args) {
        System.out.println("\nPrueba 1: Emisión exitosa en Argentina (AFIP):");
        CreadorFiscal emisorAR = new CreadorArgentina();
        emisorAR.procesarEmision("20-33445566-9", 150000.0);

        System.out.println("\nPrueba 2: Error por falta de CUIT (Datos obligatorios faltantes):");
        emisorAR.procesarEmision("", 50000.0); // Debería rechazar la emisión

        System.out.println("\nPrueba 3: Emisión exitosa en España (AEAT):");
        CreadorFiscal emisorES = new CreadorEspaña();
        emisorES.procesarEmision("B12345678", 2500.0);
    }
}