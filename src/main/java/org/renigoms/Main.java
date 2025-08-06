package org.renigoms;

import org.renigoms.dominio.Bootcamp;
import org.renigoms.dominio.Curso;
import org.renigoms.dominio.Dev;
import org.renigoms.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso();
        curso.setTitulo("Curso Java");
        curso.setDescricao("Descrição curso Java");
        curso.setCargaHoraria(9);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso JS");
        curso2.setDescricao("Descrição curso JS");
        curso2.setCargaHoraria(4);



        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria Java");
        mentoria.setDescricao("Descrição mentoria Java");
        mentoria.setData(LocalDate.now());

//        System.out.println(curso);
//        System.out.println(curso2);
//        System.out.println(mentoria);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setTitulo("Bootcamp Java");
        bootcamp.setDescricao("Descrição  bootcamp Java");
        bootcamp.getConteudos().add(curso);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev dev = new Dev();
        dev.setNome("Renan");
        dev.inscreverBootCamp(bootcamp);
        dev.progredir();
        System.out.printf("Conteúdos inscritos %s\n", dev.getConteudosInscritos());
        System.out.printf("Conteúdos concluidos %s\n", dev.getConteudosConcluidos());
        System.out.println("XP: %s".formatted(dev.calcularTotalXP()));

        Dev dev2 = new Dev();
        dev2.setNome("João");
        dev2.inscreverBootCamp(bootcamp);
        dev2.progredir();
        dev2.progredir();
        System.out.printf("Conteúdos inscritos %s\n", dev2.getConteudosInscritos());
        System.out.printf("Conteúdos concluidos %s\n", dev2.getConteudosConcluidos());
        System.out.println("XP: %s".formatted(dev2.calcularTotalXP()));



    }
}