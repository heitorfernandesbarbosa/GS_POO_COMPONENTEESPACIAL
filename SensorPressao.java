public class SensorPressao implements Sensor {
    private double limiteMaximo = 101.3; // kPa

    @Override
    public double lerValor() {
        // Simula pressão de 80 a 120 kPa
        return 80.0 + (Math.random() * 40.0);
    }

    @Override
    public boolean verificarFuncionamento() {
        return true;
    }

    @Override
    public String retornarTipo() {
        return "Pressão";
    }

    public double getLimiteMaximo() { return limiteMaximo; }
}