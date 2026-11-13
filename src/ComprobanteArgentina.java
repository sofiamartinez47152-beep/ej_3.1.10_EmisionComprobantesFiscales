public class ComprobanteArgentina implements ComprobanteFiscal {
    private String cuitEmisor;
    private double monto;
    public ComprobanteArgentina(String cuitEmisor, double monto){
        this.cuitEmisor = cuitEmisor;
        this.monto = monto;
    }
    @Override
    public String generarSelloDigital(){
        return "Factura AFIP (Argentina) | CUIT: " +cuitEmisor+ " | CAE Autorizado | Monto: $" +monto;
    }
}