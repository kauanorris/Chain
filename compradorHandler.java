public class compradorHandler extends absHandler {
    
    @Override
    public void handleRequest(double valor) {
        if (this.canHandle(valor)) {
            System.out.println("CompradorHandler: Procesando " + valor);
        } else {
            nextHandler.handleRequest(valor);
        }
    }

    private boolean canHandle(double valor) {
        return (valor <= 1000);
    }

}
