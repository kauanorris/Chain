// Classe que encapsula toda a cadeia usando um construtor
class CadeiaDeAprovacao {
    private AbsHandler inicioDaCadeia;

    public CadeiaDeAprovacao() {
        AbsHandler comprador = new CompradorHandler();
        AbsHandler gerente = new GerenteHandler();
        AbsHandler diretor = new DiretorHandler();

        comprador.setNextHandler(gerente);
        gerente.setNextHandler(diretor);

        this.inicioDaCadeia = comprador;
    }

    public void processarRequisicao(double valor) {
        inicioDaCadeia.handleRequest(valor);
    }
}
