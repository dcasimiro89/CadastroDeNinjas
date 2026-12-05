package dev.java10x.CadastroDeNinjas.Ninjas;

import dev.java10x.CadastroDeNinjas.Missoes.MissoesModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Entity: transforma a classe em entidade (ou seja, entidade com o BD)
// JPA: Java Persistence API
@Entity
@Data // cria os Getters e os Setters
@NoArgsConstructor // cria construtor sem argumentos (vazio)
@AllArgsConstructor // cria construtor(es) com argumentos
@Table(name = "tb_cadastro")
public class NinjaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true) // não pode ter email repetido
    private String email;

    private int idade;

    // Muitos ninjas tem uma unica missao
    @ManyToOne
    @JoinColumn(name = "missoes_id") // foreign key ou chave estrangeira
    private MissoesModel missoes;


}
