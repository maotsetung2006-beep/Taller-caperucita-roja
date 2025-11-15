public class Bote {
    public Boolean Sentido;
    public int Capacidad;

    public Bote(Boolean sentido, int capacidad) {
      this.Sentido = sentido;
      this.Capacidad = capacidad;
    }
    public void moverBote() {
        if (Sentido == true) {
            Sentido = false;
        } else {
            Sentido = true;
        }
    }
}
