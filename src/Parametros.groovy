// parametros posicionais
class Livro {
    String titulo
    String autor

    Livro(String titulo, String autor) {
        this.titulo = titulo
        this.autor = autor
    }

    String toString() {
        return "titulo: $titulo, autor: $autor"
    }
}

def livro1 = new Livro('1984', 'George Orwell')
def livro2 = new Livro('Dom Casmurro', 'Machado de Assis')
def livro3 = new Livro('O Cortiço', 'Aluísio Azevedo')

println livro1
println livro2
println livro3
println()

// parametros nomeados

class Usuario {
    String nome
    Integer idade
    String email

    String toString(){
        "nome: $nome, idade: $idade, email: $email"
    }
}

// Formas de criar o objeto
def user1 = new Usuario(nome: 'Rodrigo')
def user2 = new Usuario(nome: 'Mariana Welter', idade: 17)
def user3 = new Usuario(email: 'davimateusabreuw@gmail.com', nome: 'Davi Matheus')

println user1
println user2
println user3