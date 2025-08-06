def dividir(a, b) {
    try {
        return a / b
    } catch (ArithmeticException e) {
        println "Erro: divisão por zero"
        return 0
    } finally {
        println "Operação finalizada"
    }
}
def resultado = dividir(10, 0)
println "Resultado: $resultado"
