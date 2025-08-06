// herança simples
trait Identificavel {
    String codigo
}

trait Funcionario extends Identificavel {
    String mostrarInfo() {
        "Funcionário código: $codigo"
    }
}

class Vendedor implements Funcionario {}

def vendedor = new Vendedor(codigo: 'V001')
println vendedor.mostrarInfo()
println()

// herança multipla
trait ComCpf {
    String cpf
}

trait ComEmail {
    String email
}

trait Cliente implements ComCpf, ComEmail {
    String dadosCompletos() {
        "CPF: $cpf, Email: $email"
    }
}

class PessoaF implements Cliente {}

def cliente = new PessoaF(cpf: '123.456.789-00', email: 'joao@email.com')
println cliente.dadosCompletos()