package com.email_generator.services;

import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.Random;

@Service
public class EmailsGenerator {

    Random rand = new Random();

    String[] names = {
            "Ana", "Bruno", "Carlos", "Daniela", "Eduardo", "Fernanda", "Gabriel", "Helena", "Igor", "Julia",
            "Kevin", "Larissa", "Mateus", "Natália", "Otávio", "Paula", "Ricardo", "Sabrina", "Tiago", "Ursula",
            "Vitor", "Wanessa", "Xavier", "Yago", "Zeca", "André", "Beatriz", "Caio", "Diego", "Elisa",
            "Felipe", "Giovanna", "Henrique", "Isabela", "João", "Karina", "Leonardo", "Marina", "Nicolas", "Olívia",
            "Pedro", "Raquel", "Samuel", "Tatiana", "Uriel", "Vanessa", "William", "Yasmin", "Zilda", "Arthur"
    };
    String[] lastNames = {
            "Silva", "Santos", "Oliveira", "Souza", "Rodrigues", "Ferreira", "Alves", "Pereira", "Lima", "Gomes",
            "Costa", "Ribeiro", "Martins", "Carvalho", "Almeida", "Lopes", "Soares", "Fernandes", "Vieira", "Barbosa",
            "Rocha", "Dias", "Nascimento", "Andrade", "Moreira", "Nunes", "Marques", "Machado", "Mendes", "Freitas",
            "Cardoso", "Ramos", "Santana", "Teixeira", "Araújo", "Melo", "Cavalcanti", "Castro", "Campos", "Bezerra",
            "Farias", "Moraes", "Pontes", "Viana", "Guimarães", "Azevedo", "Moura", "Cavalcante", "Borges", "Pinto"
    };

    public String emailGenerator() {

        String name = removeAccents(names[rand.nextInt(names.length)]).toLowerCase();
        String lastName = removeAccents(lastNames[rand.nextInt(lastNames.length)]).toLowerCase();

        return name + "." + lastName + "@example.com";
    }

    private String removeAccents(String text) {
        return Normalizer
                .normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }
}
