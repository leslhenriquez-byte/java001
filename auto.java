public class auto {
    //atributos
    private String patente;
    private int año;
    private String marca;
    private String modelo;
    //constructor

    public auto() {
    }
    // accesadores y mutadores

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        if (año >= 2018 && año <= 2026) {
            this.año = año;
        } else {
            System.out.println("error en ingreso de año");
        }
    }
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}