package actividad1imc;

public class Paciente {

    private double peso;
    private double estatura;
    private double imc;
    private String clasificacion;

    public Paciente(double nuevoPeso, double nuevaEstatura) {
        this.peso = nuevoPeso;
        this.estatura = nuevaEstatura;
        calcularIMC();
    }

    private void calcularIMC() {
        if (estatura > 0) {
            imc = peso / (estatura * estatura);
            clasificar();
        } else {
            imc = 0;
            clasificacion = "Estatura inválida";
        }
    }

    private void clasificar() {
        if (imc < 18.5) {
            clasificacion = "Bajo peso";
        } else if (imc < 25) {
            clasificacion = "Peso normal";
        } else if (imc < 30) {
            clasificacion = "Sobrepeso";
        } else if (imc < 35) {
            clasificacion = "Obesidad grado I";
        } else if (imc < 40) {
            clasificacion = "Obesidad grado II";
        } else {
            clasificacion = "Obesidad grado III";
        }
    }

    public double getPeso() { return peso; }
    public double getEstatura() { return estatura; }
    public double getImc() { return imc; }
    public String getClasificacion() { return clasificacion; }

    public void setPeso(double nuevoPeso) {
        this.peso = nuevoPeso;
        calcularIMC();
    }

    public void setEstatura(double nuevaEstatura) {
        this.estatura = nuevaEstatura;
        calcularIMC();
    }
}
