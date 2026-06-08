public class ModuloSuporteVida extends ComponenteEspacial {
    
    public ModuloSuporteVida(String id, String nome) {
        super(id, nome);
    }

    @Override
    public void executarAutodiagnostico() {
        System.out.println("Verificando níveis de Oxigênio e Pressão interna do " + getNome() + "...");
        if (getTemperatura() > 40.0) {
            setStatus("ALERTA: Superaquecimento");
        } else {
            setStatus("Operacional");
        }
        System.out.println("Status atual: " + getStatus());
    }
}