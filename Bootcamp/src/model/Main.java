package model;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Criar cursos
        Curso curso1 = new Curso();
        curso1.setTitulo("Java POO");
        curso1.setDescricao("Dominando Orientação a Objetos");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Spring Boot");
        curso2.setDescricao("Criando APIs RESTful");
        curso2.setCargaHoraria(12);

        // Criar mentoria
        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria de Carreira");
        mentoria.setDescricao("Dicas para se tornar um dev júnior");
        mentoria.setData(LocalDate.now());

        // Criar bootcamp
        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição do Bootcamp");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        // Criar devs
        Dev dev1 = new Dev();
        dev1.setNome("Camila");
        dev1.inscreverBootcamp(bootcamp);

        Dev dev2 = new Dev();
        dev2.setNome("João");
        dev2.inscreverBootcamp(bootcamp);

        // Simular progresso
        dev1.progredir();
        dev1.progredir();
        dev2.progredir();

        // Exibir resultados
        System.out.println("XP " + dev1.getNome() + ": " + dev1.calcularTotalXp());
        System.out.println("XP " + dev2.getNome() + ": " + dev2.calcularTotalXp());
    }
}