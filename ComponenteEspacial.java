public abstract class ComponenteEspacial {
    private String id;
    private String nome;
    private String status;
    private double temperatura;

    public ComponenteEspacial(String id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = "Desligado";
        this.temperatura = 22.0; // Temperatura ambiente padrão
    }

    public void ligar() {
        this.status = "Ligado";
        System.out.println(nome + " (ID: " + id + ") foi LIGADO.");
    }

    public void desligar() {
        this.status = "Desligado";
        System.out.println(nome + " (ID: " + id + ") foi DESLIGADO.");
    }

    // Método abstrato que as subclasses DEVEM implementar
    public abstract void executarAutodiagnostico();

    // Getters e Setters básicos
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }
}