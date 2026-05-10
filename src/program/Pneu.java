package program;

public class Pneu {

    private int idPneu;
    private String modelo;
    private double indiceDeVida;
    private char estado;
    private int horasDeUso;
    private Fabricante fabricante;

    public Pneu(int idPneu, String modelo, double indiceDeVida, Fabricante fabricante) {
        this.idPneu = idPneu;
        this.modelo = modelo;
        this.indiceDeVida = indiceDeVida;
        this.estado = 'N';
        this.horasDeUso = 0;
        this.fabricante = fabricante;
    }

    public int getIdPneu() {
        return idPneu;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getIndiceDeVida() {
        return indiceDeVida;
    }

    public char getEstado() {
        return estado;
    }

    public int getHorasDeUso() {
        return horasDeUso;
    }

    public boolean desgastar(int horaInicial, int horaFinal){

        if (estado == 'N' || estado == 'U') {
            if (estado == 'N') {
                this.estado = 'U';
            }

            int minuto = (horaFinal - horaInicial) * 60;
            this.indiceDeVida -=  (0.12345 * minuto);

            if (indiceDeVida <= 0) {
                this.estado = 'F';
            }
            this.horasDeUso += horaFinal - horaInicial;


            return true;
        }
        return false;
    }

    public String toString() {
        return " Pneu: "+ idPneu +
                "\n Modelo: " + modelo  +
                "\n Indice De Uso: " + indiceDeVida +
                "\n Estado De Uso: " + estado +
                "\n Horas DeUso: " + horasDeUso +
                "\n Fabricante: " + fabricante;
    }
}
