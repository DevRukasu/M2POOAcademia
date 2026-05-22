package academiamvc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Cliente {

	private final int id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String fone;
    private String diaDePagamento;
    private String profissao;

    public Cliente(int id, String nome, String cpf, LocalDate dataNascimento,
                 String email, String fone, String diaDePagamento, String profissao) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.fone = fone;
        this.diaDePagamento = diaDePagamento;
        this.profissao = profissao;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFone() {
        return fone;
    }

    public void setFone(String fone) {
        this.fone = fone;
    }
    
    public String getDiaDePagamento() {
        return diaDePagamento;
    }

    public void setDiaDePagamento(String diaDePagamento) {
        this.diaDePagamento = diaDePagamento;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    @Override
    public String toString() {
        return "Cliente [id=" + id +
                ", nome=" + nome +
                ", cpf=" + cpf +
                ", dataNascimento=" + dataNascimento +
                ", email=" + email +
                ", fone=" + fone +
                ", diaDePagamento=" + diaDePagamento +
                ", profissao=" + profissao + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(Integer.valueOf(id));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        Cliente other = (Cliente) obj;
        return id == other.id;
    }
}
