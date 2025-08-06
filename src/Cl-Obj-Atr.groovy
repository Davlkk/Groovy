// Definição da classe Pessoa com atributos públicos
class Pessoa{
  String nome
  String sobrenome
  int idade

  void apresentar(){
    println "Olá, meu nome é $nome $sobrenome e tenho $idade anos!"
  }
}

// Criação de um objeto utilizando "inicialização por propriedades nomeadas"
def pessoa1 = new Pessoa(nome: "Davi", sobrenome: "Matheus", idade: 18)

pessoa1.apresentar()

// Alterando os atributos diretamente
pessoa1.nome = "Mariana"
pessoa1.sobrenome = "Welter"
pessoa1.idade = 17
// Em Groovy, os atributos são públicos por padrão,
// e também gera automaticamente os métodos getters e setters.
// Por isso, podemos acessar e modificar os atributos com essa sintaxe simples.
pessoa1.apresentar()

println "Nome: $pessoa1.nome, Idade: $pessoa1.idade"



