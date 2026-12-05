package dev.java10x.CadastroDeNinjas.Missoes;

import dev.java10x.CadastroDeNinjas.Ninjas.NinjaModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data // cria os Getters e os Setters
@NoArgsConstructor // cria construtor sem argumentos (vazio)
@AllArgsConstructor // cria construtor(es) com argumentos
@Table(name = "tb_missoes")
public class MissoesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private RankMissoes dificuldade;

    // @OneToMany: Uma missao pode ter varios ninjas
    @OneToMany(mappedBy = "missoes")
    private List<NinjaModel> ninjas;


    public MissoesModel(String nome, RankMissoes dificuldade) {
        this.nome = nome;
        this.dificuldade = dificuldade;
    }


}
