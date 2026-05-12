package dominio;

public class Animal {

    //atributos
    private String nome;
    private Integer idade;

    //metodos
    public void emitirSom(){
        System.out.println("Animal emitindo som");
    }
    public void modificaNome(String nome){
        this.nome = nome;
    }
    public void modificaIdade(Integer idade){
    if (idade > 0){
        this.idade = idade;
    }
    else {
        System.out.println("idade invalida");
    }
}

}
