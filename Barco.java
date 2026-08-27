public class Barco extends Vehiculo {

        private String tipoCasco;
            private int numTripulantes;

                public Barco(String marca, String modelo, int anio,
                                 double velocidadMax, String tipoCasco,
                                                  int numTripulantes) {

                                                          super(marca, modelo, anio, velocidadMax);

                                                                  this.tipoCasco = tipoCasco;
                                                                          this.numTripulantes = numTripulantes;
                                                                              }

                                                                                  public String getTipoCasco() {
                                                                                          return tipoCasco;
                                                                                              }

                                                                                                  public int getNumTripulantes() {
                                                                                                          return numTripulantes;
                                                                                                              }

                                                                                                                  public void setTipoCasco(String tipoCasco) {
                                                                                                                          this.tipoCasco = tipoCasco;
                                                                                                                              }

                                                                                                                                  public void setNumTripulantes(int numTripulantes) {
                                                                                                                                          if (numTripulantes > 0) {
                                                                                                                                                      this.numTripulantes = numTripulantes;
                                                                                                                                                              } else {
                                                                                                                                                                          System.out.println("Error: número de tripulantes no válido.");
                                                                                                                                                                                  }
                                                                                                                                                                                      }

                                                                                                                                                                                          @Override
                                                                                                                                                                                              public String toString() {
                                                                                                                                                                                                      return super.toString() +
                                                                                                                                                                                                                      "\nTipo de casco: " + tipoCasco +
                                                                                                                                                                                                                                      " | Tripulantes: " + numTripulantes;
                                                                                                                                                                                                                                          }
                                                                                                                                                                                                                                          }
