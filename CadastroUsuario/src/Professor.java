public class Professor extends Usuario {
    private long siape;
    private int cargaHoraria;

    public long getSiape() { return siape; }
    public void setSiape(long siape) { this.siape = siape; }
    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) { this.cargaHoraria = cargaHoraria; }

    @Override
    public void exibir() {
        super.exibir();
        System.out.println("SIAPE: " + siape);
        System.out.println("Carga Horária: " + cargaHoraria + "h");
        System.out.println("---------------------------");
    }
}