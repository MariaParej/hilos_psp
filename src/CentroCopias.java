public class CentroCopias {
  
  private boolean[] impresoras; //true = ocupada, false = libre

  public CentroCopias(int numeroImpresoras) { //escalable por si en el futuro se quieren añadir más impresoras
    this.impresoras = new boolean[numeroImpresoras];
  }

  public int buscarImpresora(){ //función para buscar impresoras libres
    for(int i = 0; i < impresoras.length; i++) {
      if(!impresoras[i]) {
        return i; //ha encontrado una impresora libre, devolvemos su índice
      }
    }
    return -1; //no hay impresoras libres
  }

  public synchronized int solicitarImpresora(int idEstudiante) {
    int indice;
    while((indice = buscarImpresora()) == -1) { //mientras no haya impresoras libres 
      try {
        wait(); //hacemos que el hilo (estudiante) espere
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
    System.out.println("El estudiante " + idEstudiante + " solicita impresora");
    impresoras[indice] = true; //asignamos la impresora al estudiante (la marcamos como ocupada)
    System.out.println("El estudiante " + idEstudiante + " usa la impresora.");
    return indice;
  }

    public synchronized void dejarImpresora(int idEstudiante, int impresora) {
    impresoras[impresora] = false; //se libera la impresora
    System.out.println("El estudiante " + idEstudiante + " ha dejado de utilizar la impresora " + (impresora + 1));
    notifyAll(); //notificamos a los hilos (estudiantes) que estén esperando
    }
}
