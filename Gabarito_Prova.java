// Classe fornecida pelo professor
class Pessoa {
    String nome;
    int idade;
    double peso, altura;
}

// ====================================================
// QUESTÃO 1
// ====================================================

public static int buscarPorNome(Pessoa[] v, int qtd, String nome) {
    for (int i = 0; i < qtd; i += 1) {
        if (v[i].nome.equalsIgnoreCase(nome)) {
            return i;
        }
    }
    return -1;
}

public static int cadastrarPessoa(Pessoa[] v, int qtd) {
    if (qtd >= v.length) {
        System.out.println("Vetor cheio!");
        return qtd;
    }

    v[qtd] = new Pessoa();

    String nome;
    do {
        System.out.println("Digite o nome: ");
        nome = input.nextLine();
        if (buscarPorNome(v, qtd, nome) != -1) {
            System.out.println("Nome ja cadastrado! Digite outro nome.");
        }
    } while (buscarPorNome(v, qtd, nome) != -1);

    v[qtd].nome = nome;

    System.out.println("Digite a idade: ");
    v[qtd].idade = input.nextInt();

    System.out.println("Digite o peso: ");
    v[qtd].peso = input.nextDouble();

    System.out.println("Digite a altura: ");
    v[qtd].altura = input.nextDouble();
    input.nextLine();

    return qtd + 1;
}

// ====================================================
// QUESTÃO 2
// ====================================================

public static double calcularIMC(Pessoa p) {
    return p.peso / (p.altura * p.altura);
}

public static void imprimirPessoas(Pessoa[] v, int qtd) {
    for (int i = 0; i < qtd; i += 1) {
        System.out.printf(
            "[%s, %d anos, %.2f kg, %.2f m, imc = %.2f]\n",
            v[i].nome, v[i].idade, v[i].peso, v[i].altura, calcularIMC(v[i])
        );
    }
}

// ====================================================
// QUESTÃO 3
// ====================================================

public static int maisVelhaIMCMagreza(Pessoa[] v, int qtd) {
    int pos = -1;
    for (int i = 0; i < qtd; i += 1) {
        if (calcularIMC(v[i]) < 18.5) {
            if (pos == -1 || v[i].idade > v[pos].idade) {
                pos = i;
            }
        }
    }
    return pos;
}

// ====================================================
// QUESTÃO 4
// ====================================================

public static void insertionSortPorNome(Pessoa[] v, int qtd) {
    for (int i = 1; i <= qtd - 1; i += 1) {
        Pessoa chave = v[i];
        int j = i - 1;
        while (j >= 0 && v[j].nome.compareToIgnoreCase(chave.nome) > 0) {
            v[j + 1] = v[j];
            j -= 1;
        }
        v[j + 1] = chave;
    }
}

// ====================================================
// QUESTÃO 5
// Enunciado: Recebe um vetor de Pessoas e a quantidade
// cadastrada e retorna a media de idade de todas as
// pessoas que possuem IMC acima de 25 (Sobrepeso).
// Retorna -1 se nenhuma pessoa tiver Sobrepeso.
// ====================================================

public static double mediaidadeSobrepeso(Pessoa[] v, int qtd) {
    int soma = 0;
    int cont = 0;
    for (int i = 0; i < qtd; i += 1) {
        if (calcularIMC(v[i]) > 25) {
            soma += v[i].idade;
            cont += 1;
        }
    }
    if (cont == 0) {
        return -1;
    }
    return (double) soma / cont;
}
