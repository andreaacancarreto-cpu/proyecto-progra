public class Equipo {
   private int idEquipo;
   private String nombre;
   private String grupo;

   private int victorias;
   private int empates;
   private int derrotas;
   private int puntos;
   private int golesFavor;
   private int golesContra;

   // Constructor
   public Equipo(int idEquipo, String nombre, String grupo) {
      this.idEquipo = idEquipo;
      this.nombre = nombre;
      this.grupo = grupo;
      this.victorias = 0;
      this.empates = 0;
      this.derrotas = 0;
      this.puntos = 0;
      this.golesFavor = 0;
      this.golesContra = 0;
    }
    public int getIdEquipo(){ return idEquipo; }
   public void setIdEquipo(int idEquipo) {this.idEquipo = idEquipo;}

   public String getNombre() { return nombre; }
   public void setNombre(String nombre) { this.nombre = nombre; }

   public String getGrupo() { return grupo; }
   public void setGrupo(String grupo) { this.grupo = grupo; }

   public int getVictorias() { return victorias; }
   public void setVictorias(int victorias) { this.victorias = victorias; }

   public int getEmpates(){ return empates; }
   public void setEmpates(int empates) {this.empates = empates; }

   public int getDerrotas(){ return derrotas;}
   public void setDerrotas(int derrotas) {this.derrotas = derrotas;}

   public int getPuntos() {return puntos;}
   public void setPuntos(int puntos) {this.puntos = puntos;}

   public int getGolesFavor() {return golesFavor;}
   public void setGolesFavor(int golesFavor) {this.golesFavor = golesFavor;}

   public int getGolesContra() {return golesContra;}
   public void setGolesContra(int golesContra) {this.golesContra = golesContra;}
}
