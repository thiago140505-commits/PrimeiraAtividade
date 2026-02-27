import java.util.Scanner

fun main(){
    val data = null


// Classe para representar um produto
            data class Produto(val nome: String, val preco: Double)

    fun main() {
        val scanner = Scanner(System.`in`)

        val estoque = mutableListOf<Produto>() // Lista de produtos no estoque
        var financeiro = 100.0 // Caixa inicial

        var opcao: Int

        do {
            println("\n===== MENU =====")
            println("1 - Compra")
            println("2 - Venda")
            println("3 - Estoque")
            println("4 - Financeiro")
            println("0 - Sair")
            print("Escolha uma opção: ")


            if (!scanner.hasNextInt()) {
                println("Opção inválida! Digite um número.")
                scanner.nextLine()
                continue
            }

            opcao = scanner.nextInt()
            scanner.nextLine()

            when (opcao) {
                1 -> { //COMPRA
                    print("Digite o nome do produto: ")
                    val nome = scanner.nextLine()

                    print("Digite o preço do produto: ")
                    if (!scanner.hasNextDouble()) {
                        println("Preço inválido!")
                        scanner.nextLine()
                        continue
                    }
                    val preco = scanner.nextDouble()
                    scanner.nextLine()

                    if (preco <= 0) {
                        println("Preço deve ser maior que zero.")
                        continue
                    }

                    if (financeiro >= preco) {
                        estoque.add(Produto(nome, preco))
                        financeiro -= preco
                        println("Produto '$nome' comprado por R$ %.2f".format(preco))
                    } else {
                        println("Saldo insuficiente no caixa!")
                    }
                }

                2 -> { // VENDA
                    if (estoque.isEmpty()) {
                        println("Estoque vazio! Não é possível vender.")
                        continue
                    }

                    println("Produtos disponíveis para venda:")
                    for ((index, produto) in estoque.withIndex()) {
                        println("${index + 1} - ${produto.nome} (R$ %.2f)".format(produto.preco))
                    }

                    print("Digite o número do produto que deseja vender: ")
                    if (!scanner.hasNextInt()) {
                        println("Entrada inválida!")
                        scanner.nextLine()
                        continue
                    }
                    val indice = scanner.nextInt() - 1
                    scanner.nextLine()

                    if (indice !in estoque.indices) {
                        println("Produto inexistente!")
                        continue
                    }

                    print("Digite a quantidade a vender: ")
                    if (!scanner.hasNextInt()) {
                        println("Quantidade inválida!")
                        scanner.nextLine()
                        continue
                    }
                    val quantidade = scanner.nextInt()
                    scanner.nextLine()

                    if (quantidade <= 0) {
                        println("Quantidade deve ser maior que zero.")
                        continue
                    }

                    // Verifica se há quantidade suficiente
                    val produtoSelecionado = estoque[indice]
                    val produtosMesmoNome = estoque.filter { it.nome == produtoSelecionado.nome }

                    if (quantidade > produtosMesmoNome.size) {
                        println("Quantidade insuficiente no estoque!")
                        continue
                    }

                    // Remove produtos vendidos
                    var vendidos = 0
                    val iterator = estoque.iterator()
                    while (iterator.hasNext() && vendidos < quantidade) {
                        if (iterator.next().nome == produtoSelecionado.nome) {
                            iterator.remove()
                            vendidos++
                        }
                    }

                    // Calcula valor com 5% de lucro por unidade
                    val valorVenda = produtoSelecionado.preco * 1.05 * quantidade
                    financeiro += valorVenda

                    println("Venda realizada! Lucro de R$ %.2f".format(valorVenda))
                }

                3 -> { // ESTOQUE
                    if (estoque.isEmpty()) {
                        println("Estoque vazio.")
                    } else {
                        println("Produtos no estoque:")
                        estoque.groupBy { it.nome }.forEach { (nome, lista) ->
                            println("$nome - Quantidade: ${lista.size} - Preço unitário: R$ %.2f".format(lista[0].preco))
                        }
                    }
                }

                4 -> { // FINANCEIRO
                    println("Valor em caixa: R$ %.2f".format(financeiro))
                }

                0 -> println("Saindo do programa...")

                else -> println("Opção inválida!")
            }

        } while (opcao != 0)
    }













}