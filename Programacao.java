public class Programacao extends UnidadeCurricular {

    public void exibirDetalhes() {
        System.out.println("Detalhes da Programação: ");
        System.out.println("Nome: " + getNome());
        System.out.println("Dia: " + getDia());
        System.out.println("Horário: " + getHorario());
        System.out.println("Sala: " + getSala());
        System.out.println("Carga Horária: " + getCargaHoraria() + "Horas");
    }
}