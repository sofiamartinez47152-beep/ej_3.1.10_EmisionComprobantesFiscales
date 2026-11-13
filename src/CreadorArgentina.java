public class CreadorArgentina extends CreadorFiscal {
    @Override
    public ComprobanteFiscal crearComprobante(String cuitEmisor, double monto){
        return new ComprobanteArgentina(cuitEmisor, monto); //Fábrica especializada en AFIP
    }
}