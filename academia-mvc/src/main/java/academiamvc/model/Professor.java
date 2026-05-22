package academiamvc.model;

import java.time.LocalDate;
import java.util.Objects;

public class Professor {

    private final int id;
    private String nome;
    private String cpf;
    private String email;
    private String fone;
    private LocalDate dataNascimento;

    public Professor(int id, String nome, String cpf, String email,
                       String fone, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.fone = fone;
        this.dataNascimento = dataNascimento;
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

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {
        return "Professor [id=" + id +
                ", nome=" + nome +
                ", cpf=" + cpf +
                ", email=" + email +
                ", fone=" + fone +
                ", dataNascimento=" + dataNascimento + "]";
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

        Professor other = (Professor) obj;
        return id == other.id;
    }
	
}
