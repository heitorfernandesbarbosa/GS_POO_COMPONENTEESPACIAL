public class SensorTemperatura implements Sensor {
    private double limiteMaximo = 80.0;

    @Override
    public double lerValor() {
        // Simula temperatura entre 15°C e 100°C
        return 15.0 + (Math.random() * 85.0);
    }

    @Override
    public boolean verificarFuncionamento() {
        return true; // Simula que está funcionando perfeitamente
    }

    @Override
    public String retornarTipo() {
        return "Temperatura";
    }

    public double getLimiteMaximo() { return limiteMaximo; }
}