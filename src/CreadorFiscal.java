public abstract class CreadorFiscal {
    public abstract ComprobanteFiscal crearComprobante(String idFiscal, double monto) throws Exception; //Metodo Fábrica: Las subclases implementan la creación del comprobante específico
    //Valida integridad y datos obligatorios antes de permitir la emisión
    public void procesarEmision(String idFiscal, double monto){
        try{
            System.out.println("Validando datos tributarios obligatorios...");
            //Impide la creación si faltan datos obligatorios
            if(idFiscal == null || idFiscal.trim().isEmpty()){
                throw new IllegalArgumentException("El Identificador Fiscal (CUIT/NIF) es obligatorio.");
            }
            if(monto <= 0){
                throw new IllegalArgumentException("El monto del comprobante debe ser mayor a cero.");
            }
            //Si pasa las validaciones, invoca el metodo fábrica
            ComprobanteFiscal comprobante = crearComprobante(idFiscal, monto);
            String sello = comprobante.generarSelloDigital();
            System.out.println("Comprobante emitido con éxito:\n" +sello);
        }catch (Exception e){
            System.out.println("Emisión rechazada: " +e.getMessage());
        }
    }
}