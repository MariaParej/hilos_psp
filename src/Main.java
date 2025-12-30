public class Main {
  public static void main(String[] args) {
    CentroCopias c = new CentroCopias(2); //creamos 2 impresoras
    Estudiante [] listaEstudiantes = new Estudiante[5];
    for(int i = 0; i < 5; i++){
      listaEstudiantes[i] = new Estudiante(c, i + 1); //creamos 5 estudiantes
      Thread hilo = new Thread(listaEstudiantes[i]); //creamos los hilos

      hilo.start(); //ejecutamos los hilos
    }

    try {
      Thread.sleep(20000); //duración de la ejecución: 20 segundos
    } catch (InterruptedException e1) {
      e1.printStackTrace();
    }

    for (int i = 0; i < listaEstudiantes.length; i++) {
      listaEstudiantes[i].noContinuar(); //paramos el proceso
    }
  }
}
