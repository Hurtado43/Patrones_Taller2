public class CoffeeBuilder {

    private String tipo = "Espresso";
    private String tamano = "Mediano";
    private String leche = "Entera";

    public CoffeeBuilder setTipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    public CoffeeBuilder setTamano(String tamano) {
        this.tamano = tamano;
        return this;
    }

    public CoffeeBuilder setLeche(String leche) {
        this.leche = leche;
        return this;
    }

    public Coffee build() {
        return new Coffee(tipo, tamano, leche);
    }
}
