package program;

public class Fabricante {

    private String cnpf;
    private String nomeFantasia;
    private String razaoSocial;

    public Fabricante(String cnpf, String nomeFantasia, String razaoSocial) {
        this.cnpf = cnpf;
        this.nomeFantasia = nomeFantasia;
        this.razaoSocial = razaoSocial;
    }

    public String getCnpf() {
        return cnpf;
    }

    public String getNomeFantasia() {
        return nomeFantasia;
    }

    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    @Override
    public String toString() {
        return nomeFantasia;
    }
}
