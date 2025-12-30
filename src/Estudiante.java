public class Estudiante implements Runnable {
    private int contador;
    private boolean continuar = true; //el proceso esta en marcha
    private CentroCopias centro;
    private int idEstudiante; //estudiante 1, 2, 3, 4 y 5

    public void noContinuar(){
      this.continuar = false;
    }

    public Estudiante(CentroCopias c, int idEstudiante) {
        this.centro = c;
        this.idEstudiante = idEstudiante;
    }

    private void estudiando() {
      System.out.println("El estudiante " + idEstudiante + " está estudiando.");
      try {
        Thread.sleep((int) (Math.random() * 4000)); //estudia entre 0 y 4 segundos
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }

    private void caminando(){
      System.out.println("El estudiante " + idEstudiante + " va al centro de copias.");
      try {
        Thread.sleep((int) (Math.random() * 4000)); //camina entre 0 y 4 segundos
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }

    @Override
    public void run() {
      while(continuar) {
        estudiando();
        caminando();
        int impresoraActual = centro.solicitarImpresora(idEstudiante);
        try {
          System.out.println("Estudiante " + idEstudiante + " impriemiendo en la impresora " + (impresoraActual + 1));
          Thread.sleep(5000); //dormimos el hilo para que de tiempo a utilizar a los otros hilos la otra impresora
        } catch (InterruptedException e) {
          e.printStackTrace();
        }
        centro.dejarImpresora(idEstudiante, impresoraActual);
        contador++;
        System.out.println("El estudiante " + idEstudiante + " hizo " + contador + " copias."); //muestra el número de veces que ha utilizado la impresora
        estudiando();
      }
    }
} 