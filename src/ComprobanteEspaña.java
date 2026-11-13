public class ComprobanteEspaña implements ComprobanteFiscal {
    private String nifEmisor;
    private double monto;

    public ComprobanteEspaña(String nifEmisor, double monto){
        this.nifEmisor = nifEmisor;
        this.monto = monto;
    }
    @Override
    public String generarSelloDigital() {
        return "Factura AEAT (España) | NIF: " +nifEmisor+ " | Firma XML Secure | Monto: €" +monto;
    }
}