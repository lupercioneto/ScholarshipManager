import bolsas.manage.SistemaBolsas;

public class Main {
    public static void main(String[] args) {
        SistemaBolsas sistema = new SistemaBolsas();
        sistema.inicializarDados();
        sistema.menuPrincipal();
    }
}
