public class Coffee implements Cloneable {

    private String tipo;
    private String tamano;
    private String leche;

    Coffee(String tipo, String tamano, String leche) {
        this.tipo = tipo;
        this.tamano = tamano;
        this.leche = leche;
    }

    public String getTipo() {
        return tipo;
    }

    public String getTamano() {
        return tamano;
    }

    public String getLeche() {
        return leche;
    }

    @Override
    public Coffee clone() {
        try {
            return (Coffee) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("No se pudo clonar el cafe", e);
        }
    }

    @Override
    public String toString() {
        return tipo + " | Tamano: " + tamano + " | Leche: " + leche;
    }
}
