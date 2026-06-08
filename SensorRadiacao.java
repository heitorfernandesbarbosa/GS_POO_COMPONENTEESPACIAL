public class SensorRadiacao implements Sensor {
    private double limiteMaximo = 50.0; // mSv

    @Override
    public double lerValor() {
        // Simula radiação de 0 a 100 mSv
        return Math.random() * 100.0;
    }

    @Override
    public boolean verificarFuncionamento() {
        return true;
    }

    @Override
    public String retornarTipo() {
        return "Radiação";
    }

    public double getLimiteMaximo() { return limiteMaximo; }
}