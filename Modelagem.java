public class  Modelagem extends UnidadeCurricular{

    @Override
    public void exibirCargaHoraria() {
    setCargaHoraria(280);
    System.out.println("Unidae curricular: " + getNome());
    System.out.println("Dia: " + getDia());
    System.out.println("Horário; " + getHorario());
    System.out.println("Sala: " + getSala());
    System.out.println("Carga horária: " + getCargaHoraria() + "horas");
    }
}