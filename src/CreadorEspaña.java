public class CreadorEspaña extends CreadorFiscal {
    @Override
    public ComprobanteFiscal crearComprobante(String nifEmisor, double monto){
        return new ComprobanteEspaña(nifEmisor, monto); //Fábrica especializada en AEAT
    }
}