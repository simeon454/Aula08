package aula08;

import aula3.Pessoa;

public class ConstrutorPessoa {
    public static void main(String[] args) {
        Pessoa jogador2 = new Pessoa();

        System.out.println(jogador2.getNome());
        System.out.println(jogador2.getIdade());
    }
}