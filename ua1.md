# Programação Java e Complexidade de Algoritmos — Guia Integrado de Estudo (Aulas 01 a 05)

> **Tempo estimado de leitura:** ~25 minutos
> **Escopo:** Consolidação sequencial das Apostilas 01 a 05 (Algoritmos, Fundamentos de Java, Orientação a Objetos, Estruturas de Controle, Interfaces, Análise de Complexidade e Tratamento de Exceções).

---

## 01. Algoritmos e a Linguagem de Programação Java

### Pensamento Algorítmico e Cultura Maker

Um **algoritmo** é uma sequência finita e lógica de passos criada para resolver um problema ou atingir um objetivo, envolvendo tomadas de decisão. Todo sistema computacional — dos mais simples aos corporativos — apoia-se em um fluxo básico de três etapas:

```text
[ ENTRADA (Dados) ] ──▶ [ PROCESSAMENTO (Lógica / Algoritmo) ] ──▶ [ SAÍDA (Informação) ]

```

Na prática profissional de ADS, **atingir o resultado não basta**. Em sistemas de grande porte, economizar poucos milissegundos por operação evita horas de espera acumuladas para milhares de usuários. Por isso, o profissional de TI combina lógica de programação (que independe de linguagem; dominando a lógica, você só precisa aprender a sintaxe e a semântica de cada ferramenta) com a **cultura maker** — uma postura proativa, criativa e orientada à resolução contínua de problemas com uso consciente de recursos.

* **Exemplo prático:** Um caixa eletrônico recebe o valor solicitado (entrada), verifica o saldo e calcula a menor combinação de cédulas disponível (processamento) e entrega o dinheiro com comprovante (saída).

### A Linguagem Java e a IDE Eclipse

O **Java** é uma linguagem orientada a objetos originalmente criada pela SUN Microsystems e atualmente mantida pela Oracle. Ela é amplamente adotada em sistemas desktop, web e móveis, destacando-se pela grande comunidade e forte incentivo ao **reaproveitamento de código**. Seus dois pilares iniciais são **classes** e **objetos**.

Uma das ferramentas históricas mais ligadas ao Java é a IDE **Eclipse** (curiosidade: o nome surgiu como trocadilho com a SUN — "Sol" em inglês —, já que um eclipse bloqueia o sol; diversas versões da IDE inclusive receberam nomes de luas). Para configurar o ambiente, baixa-se o Java e o Eclipse (preferencialmente o pacote completo com suporte Web).

**Fluxo de organização de um projeto no Eclipse:**

1. **Criar o projeto:** `File >> New >> Java Project` (ex.: `PrimeiroProjeto`, que gera a pasta `src` e vincula a `JRE System Library`).
2. **Criar um pacote (`package`):** Pacotes agrupam classes e evitam conflitos de nomes, facilitando o reaproveitamento. A convenção profissional usa o domínio da organização invertido (ex.: `br.com.grancursosonline.faculdade`). Nos exemplos didáticos a seguir, usa-se `exemplo`.
3. **Criar a classe (`New Java Class`):** Definir nome (ex.: `Principal`), modificador `public` e marcar a criação automática do método `public static void main(String[] args)`.
4. **Usarei vs code** - botão direito, create a project, no build tools



**Atalhos de produtividade no Eclipse:**

| Atalho | Função |
| --- | --- |
| `Ctrl + Shift + O` | Importa automaticamente todas as bibliotecas necessárias e remove imports não usados |
| `Ctrl + Shift + F` | Formata e indenta o código automaticamente |
| `sysout` + `Ctrl + Espaço` | Autocompleta para `System.out.println();` |

#### Código 1 — Primeira classe em Java (`Principal.java`)

```java
// Define o pacote onde esta classe está organizada
package exemplo;

// Declara a classe pública Principal (deve ter o mesmo nome do arquivo .java)
public class Principal {

    // Método main: ponto de entrada obrigatório para executar a aplicação Java
    public static void main(String[] args) {
        // Imprime uma mensagem de texto no console e salta uma linha
        System.out.println("Algoritmos e Estruturas de Dados");
    }

}

```

**Resposta esperada:**

```text
Algoritmos e Estruturas de Dados

```

#### Código 2 — Entrada, Processamento e Saída: Soma de dois inteiros

```java
package exemplo;

// Importa a classe Scanner, responsável por ler dados digitados no teclado
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        // Declaração de três variáveis primitivas do tipo inteiro
        int a, b, res;

        // Cria um objeto Scanner conectado à entrada padrão do sistema (teclado)
        Scanner in = new Scanner(System.in);

        // Entrada: lê dois números inteiros informados pelo usuário
        a = in.nextInt();
        b = in.nextInt();

        // Processamento: realiza a soma dos dois valores
        res = a + b;

        // Saída: exibe o resultado no console
        System.out.println(res);
    }

}

```

**Resposta esperada (para a entrada `10 20`):**

```text
10 20
30

```

### Tipos Primitivos e Tipos de Referência

Java possui **8 tipos primitivos**, que guardam valores simples diretamente na memória. Para cada um deles existe uma classe equivalente chamada **tipo de referência** (ou classe *wrapper*), que oferece métodos utilitários prontos. Além deles, `String` é um tipo de referência especial voltado para textos.

| Categoria | Tipo Primitivo | Tipo de Referência (Classe) | Uso Principal |
| --- | --- | --- | --- |
| Inteiros | `byte`, `short`, `int`, `long` | `Byte`, `Short`, `Integer`, `Long` | Números inteiros de diferentes faixas |
| Ponto flutuante | `float`, `double` | `Float`, `Double` | Números decimais |
| Lógico | `boolean` | `Boolean` | Valores `true` ou `false` |
| Caractere | `char` | `Character` | Um único caractere Unicode |
| Texto (especial) | *(não possui primitivo)* | `String` | Cadeias de caracteres (palavras, frases) |

#### Código 3 — Manipulação de `String` com `split` e `toUpperCase`

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        // Declara uma variável do tipo de referência String
        String nome;

        Scanner in = new Scanner(System.in);

        // Lê a linha inteira digitada pelo usuário (incluindo espaços)
        nome = in.nextLine();

        // O método split(" ") divide o texto nos espaços e guarda cada parte em um array
        // Ex.: "Igor Ries" -> separa[0] = "Igor", separa[1] = "Ries"
        String[] separa = nome.split(" ");

        // Converte o sobrenome (índice 1) para maiúsculas e concatena com o primeiro nome (índice 0)
        System.out.println(separa[1].toUpperCase() + ", " + separa[0]);
    }

}

```

**Resposta esperada (para a entrada `Igor Ries`):**

```text
Igor Ries
RIES, Igor

```

#### Código 4 — Tipo de Referência `Integer` e Métodos Estáticos

Métodos **estáticos** podem ser invocados diretamente pelo nome da classe (ex.: `Integer.toBinaryString(n1)`), sem precisar instanciar um novo objeto com `new`.

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        // Declara variável usando o tipo de referência Integer
        Integer n1;

        Scanner in = new Scanner(System.in);

        // Lê um valor inteiro do usuário
        n1 = in.nextInt();

        // Exibe o número original na base decimal
        System.out.println("Decimal:" + n1);

        // Converte para hexadecimal usando método estático e coloca as letras em maiúsculas
        System.out.println("Hexadecimal:" + Integer.toHexString(n1).toUpperCase());

        // Converte para base octal usando método estático
        System.out.println("Octal:" + Integer.toOctalString(n1));

        // Converte para base binária usando método estático
        System.out.println("Binário:" + Integer.toBinaryString(n1));

        // Fecha o recurso Scanner para liberar memória
        in.close();
    }

}

```

**Resposta esperada (para a entrada `9`):**

```text
9
Decimal:9
Hexadecimal:9
Octal:11
Binário:1001

```

**Resposta esperada (para a entrada `10`):**

```text
10
Decimal:10
Hexadecimal:A
Octal:12
Binário:1010

```

---

## 02. Comandos e Conceitos Básicos da Linguagem Java (POO)

### Anatomia de uma Classe, Construtores e Instanciação

Na Programação Orientada a Objetos (POO), uma **classe** funciona como um molde estruturado em três níveis:

1. **Nome:** identifica o modelo (ex.: `Pessoa`).
2. **Atributos:** características/dados (`<visibilidade> <tipo> <nome_atributo>`).
3. **Métodos:** ações/comportamentos (`<visibilidade> <tipo_de_retorno> <nome>(<assinatura>)`).

Representação UML da classe `Pessoa` (`+` indica `public` e `-` indica `private`):

```text
+--------------------------------------+
|                Pessoa                |
+--------------------------------------+
| + nome: String                       |
| - telefone: String                   |
| - idade: int                         |
+--------------------------------------+
| + estudar(): void                    |
| + estudar(String disciplina): void   |
+--------------------------------------+

```

**Modificadores de Visibilidade em Java:**

| Modificador | Exemplo | Acesso Permitido |
| --- | --- | --- |
| `public` | `public String nome;` | Qualquer classe do projeto |
| `private` | `private String nome;` | Apenas a própria classe (acesso externo via getters/setters) |
| `protected` | `protected String nome;` | Mesma classe, mesmo pacote e subclasses (herança) |
| `default` *(sem palavra-chave)* | `String nome;` | Apenas classes dentro do mesmo pacote |

* **Construtor:** método especial com o **mesmo nome da classe** (e sem tipo de retorno) chamado pelo operador `new` para construir objetos.
* **`this`:** referencia os atributos do próprio objeto que está sendo manipulado (ex.: `this.nome = nome` atribui o parâmetro recebido ao atributo do objeto).
* **`toString()`:** define como o objeto será convertido em texto ao ser impresso. Sem ele, o Java exibe apenas o nome da classe e o endereço de memória em hexadecimal (ex.: `exemplo.Pessoa@1d251891`).

#### Código 5 — Definição completa da classe `Pessoa.java`

```java
package exemplo;

public class Pessoa {
    // Atributo público: pode ser acessado diretamente por outras classes
    public String nome;
    // Atributos privados: protegidos; acessíveis apenas pelos métodos da própria classe
    private String telefone;
    private int idade;

    // Método construtor: inicializa o objeto com os valores recebidos por parâmetro
    public Pessoa(String nome, String telefone, int idade) {
        this.nome = nome;
        this.telefone = telefone;
        this.idade = idade;
    }

    // Método estudar sem parâmetros
    public void estudar() {
        System.out.println("Estudando");
    }

    // Sobrecarga do método estudar: mesmo nome, mas recebe uma String como parâmetro
    public void estudar(String disciplina) {
        System.out.println("Estudando " + disciplina);
    }

    // Getters (retornam valores) e Setters (alteram valores)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Sobrescreve o método toString() de Object para retornar uma representação legível
    public String toString() {
        return "Pessoa [nome=" + nome + ", telefone=" + telefone + ", idade=" + idade + "]";
    }
}

```

**Resposta esperada:**

```text
(Classe modelo sem método main; não gera saída própria até ser instanciada. Quando um objeto Pessoa é impresso com System.out.println(p1), o método toString() retorna:)
Pessoa [nome=João, telefone=2345, idade=37]

```

#### Código 6 — Instanciando um objeto (`Principal.java`)

```java
package exemplo;

public class Principal {

    public static void main(String[] args) {
        // O operador "new" aciona o construtor de Pessoa e cria o objeto p1 na memória
        Pessoa p1 = new Pessoa("João", "2345", 37);
        // A partir de p1., a classe Principal vê diretamente "nome" (public),
        // mas só acessa "telefone" e "idade" (private) via getters e setters.
    }

}

```

**Resposta esperada:**

```text
(Nenhuma saída no console, pois não há comando println. Caso se adicione System.out.println(p1);:
- Sem toString(): exemplo.Pessoa@1d251891
- Com toString(): Pessoa [nome=João, telefone=2345, idade=37])

```

#### Código 7 — Criando múltiplos objetos da mesma classe (`Principal.java`)

```java
package exemplo;

public class Principal {

    public static void main(String[] args) {
        // Uma única classe serve de molde para criar diversas instâncias independentes
        Pessoa p1 = new Pessoa("João", "2345", 37);
        Pessoa p2 = new Pessoa("Maria", "6789", 24);
        Pessoa p3 = new Pessoa("Marta", "91011", 23);
    }

}

```

**Resposta esperada:**

```text
(Nenhuma saída no console; três objetos distintos — p1, p2 e p3 — são alocados em memória com seus respectivos atributos.)

```

### Encapsulamento

**Encapsular** significa esconder e proteger os detalhes internos da classe, declarando atributos como `private` e controlando o acesso por meio de métodos `getters` e `setters`. Isso permite incluir regras de validação antes de alterar um dado.

* **Exemplo prático:** Em uma conta bancária, o atributo `saldo` deve ser privado para que nenhum código externo o altere diretamente; o método `sacar()` valida se há fundos suficientes.

#### Código 8 — Validação no `setter` com Encapsulamento

```java
// Impede que o objeto receba uma idade negativa ou igual a zero
public void setIdade(int idade) {
    // Só atualiza o atributo interno se o valor informado for válido (maior que zero)
    if (idade > 0) {
        this.idade = idade;
    }
}

```

**Resposta esperada:**

```text
(Não imprime nada no console. Se chamado com p1.setIdade(25), o atributo idade passa a ser 25; se chamado com p1.setIdade(-5), a condição falha e o valor anterior de idade permanece protegido.)

```

### Herança e Classes Abstratas

A **Herança** permite que uma classe filha (subclasse) herde atributos e métodos de uma classe mãe (superclasse), promovendo reaproveitamento de código, manutenção centralizada e o conceito de **generalização e especialização**. Em Java, utiliza-se a palavra-chave `extends`.

Quando uma superclasse existe apenas como modelo genérico e **não deve gerar objetos diretamente**, declaramo-la com `abstract`.

* **Exemplo prático:** Em um sistema acadêmico, `Aluno`, `Professor` e `Funcionario` são especializações de `Pessoa`. Tornar `Pessoa` abstrata centraliza atributos comuns (nome, telefone), mas impede que alguém instancie uma "Pessoa genérica" sem papel definido no sistema.

#### Código 9 — Declarando uma Classe Abstrata (`Pessoa.java`)

```java
package exemplo;

// A palavra-chave "abstract" impede que se faça "new Pessoa()",
// restringindo a classe a servir de base para herança
public abstract class Pessoa {

}

```

**Resposta esperada:**

```text
(Classe abstrata compilada sem saída no console. Tentar instanciar "new Pessoa()" gera erro de compilação.)

```

#### Código 10 — Aplicando Herança com `extends` (`Aluno.java`)

```java
package exemplo;

// A classe Aluno herda todos os atributos e métodos acessíveis da classe Pessoa
public class Aluno extends Pessoa {

}

```

**Resposta esperada:**

```text
(Classe compilada sem saída no console. Objetos da classe Aluno passam a possuir os atributos e métodos herdados de Pessoa.)

```

### Sobrecarga vs. Sobrescrita (Reescrita)

| Conceito | Onde Ocorre | Regra Principal | Exemplo Prático |
| --- | --- | --- | --- |
| **Sobrecarga** (*Overload*) | Na mesma classe | Mesmo nome de método, mas **assinaturas diferentes** (quantidade ou tipos de parâmetros distintos) | `estudar()` e `estudar(String disciplina)` na classe `Pessoa` |
| **Sobrescrita** (*Override*) | Entre classes ligadas por **herança** | Mesmo nome e **mesma assinatura**, alterando o comportamento herdado da superclasse | `Aluno` herda `estudar()` de `Pessoa` e reescreve o corpo do método com lógica específica de estudante |

#### Trecho de Sobrecarga (da classe `Pessoa` — Código 5)

```java
// Versão 1: sem parâmetros
public void estudar() {
    System.out.println("Estudando");
}

// Versão 2: sobrecarregada recebendo a disciplina como parâmetro
public void estudar(String disciplina) {
    System.out.println("Estudando " + disciplina);
}

```

**Resposta esperada (chamando `p1.estudar()` e depois `p1.estudar("Java")`):**

```text
Estudando
Estudando Java

```

---

## 03. Criando Soluções com a Linguagem Java

### Comandos de Seleção (Estruturas de Decisão)

Permitem desviar o fluxo de execução conforme condições lógicas.

* **`if / else`:** avalia uma condição booleana e escolhe entre dois caminhos.
* **`if / else if / else`:** avalia múltiplas condições mutuamente exclusivas. Usar `else if` em vez de vários `if` isolados evita **classificações duplicadas** e **economiza processamento**, pois ao satisfazer a primeira condição verdadeira o programa ignora as verificações seguintes.
* **`switch`:** ideal para comparar uma variável discreta contra opções fixas (`case`), usando `break` para encerrar cada caso e `default` para tratar entradas inválidas.

#### Código 14 — Decisão simples com `if-else` (Aprovação de aluno)

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        // Declara variáveis decimais para duas notas e a média
        float n1, n2, media;
        Scanner in = new Scanner(System.in);

        // Lê as duas notas digitadas pelo usuário
        n1 = in.nextFloat();
        n2 = in.nextFloat();

        // Calcula a média aritmética
        media = (n1 + n2) / 2;

        // Verifica se a média atingiu o critério mínimo de aprovação
        if (media >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Prova Final");
        }
    }

}

```

**Resposta esperada (entradas `10 9` e `8 4`):**

```text
10 9
Aprovado

8 4
Prova Final

```

#### Código 15 — Classificação encadeada com `if / else if / else`

Regras de negócio: **Categoria A** (menos de 100 unidades e preço ≥ 500), **Categoria B** (não está na A e preço ≥ 1000) e **Categoria C** (demais casos).

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        float preco;
        int quant;
        Scanner in = new Scanner(System.in);

        // Solicita e lê preço e quantidade do produto
        System.out.println("Digite o Preço:");
        preco = in.nextFloat();

        System.out.println("Digite a Quantidade");
        quant = in.nextInt();

        // Testa primeiro a Categoria A (ambas as condições precisam ser verdadeiras: &&)
        if (preco >= 500 && quant < 100) {
            System.out.println("Categoria A");
        // Só testa a Categoria B se o produto NÃO entrou na Categoria A
        } else if (preco >= 1000) {
            System.out.println("Categoria B");
        // Qualquer outro caso cai na Categoria C
        } else {
            System.out.println("Categoria C");
        }

        in.close();
    }

}

```

> **Atenção lógica:** Se fossem usados dois `if` separados no lugar de `else if`, um produto com preço `1500` e quantidade `30` imprimiria incorretamente `Categoria A` **e** `Categoria B` ao mesmo tempo.

**Resposta esperada (três execuções de teste):**

```text
Digite o Preço:
1000
Digite a Quantidade
20
Categoria A

Digite o Preço:
1500
Digite a Quantidade
200
Categoria B

Digite o Preço:
20
Digite a Quantidade
100000
Categoria C

```

#### Código 16 — Seleção múltipla com `switch`

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        int op;
        String opcao = "";
        Scanner in = new Scanner(System.in);

        // Lê o número da opção escolhida
        op = in.nextInt();

        // Avalia o valor exato de "op"
        switch (op) {
            case 1:
                opcao = "Opção 1";
                break; // Interrompe o switch para não executar os casos seguintes
            case 2:
                opcao = "Opção 2";
                break;
            default:
                // Executado quando nenhum case corresponde ao valor informado
                System.out.println("Opção Invalida!");
        }

        // Imprime o conteúdo armazenado em opcao
        System.out.println(opcao);
    }

}

```

**Resposta esperada (para as entradas `1`, `2` e `3`):**

```text
1
Opção 1

2
Opção 2

3
Opção Invalida!

```

### Comandos de Repetição (Laços / Loops)

Permitem repetir blocos de código enquanto uma condição for satisfeita.

| Estrutura | Quando Usar | Garantia Mínima |
| --- | --- | --- |
| `for` | Quando o número de repetições ou o intervalo é bem definido (inicialização, condição e incremento juntos) | 0 execuções (testa no início) |
| `while` | Quando a repetição depende de uma condição dinâmica controlada manualmente | 0 execuções (testa no início) |
| `do-while` | Quando o bloco precisa rodar **pelo menos uma vez** antes de testar a condição (ex.: menus interativos) | **1 execução garantida** (testa no fim) |

#### Código 17 — Laço `for` (Imprimindo números pares)

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Lê o limite máximo (exclusivo) informado pelo usuário
        int max = in.nextInt();

        // Inicia i em 0, repete enquanto i < max e incrementa i de 1 em 1
        for (int i = 0; i < max; i++) {
            // Verifica se o resto da divisão por 2 é zero (número par)
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        in.close();
    }

}

```

**Resposta esperada (para a entrada `10`):**

```text
10
0
2
4
6
8

```

#### Código 18 — Laço `while` (Imprimindo números ímpares)

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int max = in.nextInt();

        // Variável de controle declarada antes do laço
        int i = 0;

        // Repete enquanto i for menor que max
        while (i < max) {
            // Verifica se o resto da divisão por 2 é igual a 1 (número ímpar)
            if (i % 2 == 1) {
                System.out.println(i);
            }
            // Incrementa o contador manualmente para evitar laço infinito
            i++;
        }

        in.close();
    }

}

```

**Resposta esperada (para a entrada `10`):**

```text
10
1
3
5
7
9

```

#### Código 19 — Laço `do-while` (Menu de opções)

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int opcao;

        // Executa o menu ao menos uma vez antes de checar a condição de saída
        do {
            System.out.println("1 - Começar");
            System.out.println("2 - Sair");
            System.out.println("Opção: ");
            opcao = in.nextInt();
        } while (opcao != 2); // Continua repetindo enquanto o usuário não digitar 2

        in.close();
    }

}

```

**Resposta esperada (digitando `1` e depois `2`):**

```text
1 - Começar
2 - Sair
Opção: 
1
1 - Começar
2 - Sair
Opção: 
2

```

### Interfaces vs. Classes Abstratas

Uma **interface** funciona como um **contrato** que as classes assinam (usando a palavra-chave `implements`), comprometendo-se a implementar um conjunto padronizado de métodos. Ela contém apenas as assinaturas dos métodos, garantindo compatibilidade entre diferentes implementações — por exemplo, se dois desenvolvedores implementam uma estrutura de lista a partir da mesma interface, os nomes dos métodos serão idênticos.

* **Exemplo prático:** Uma interface `Limpador` define o método `limpar()`. Aspirador de pó, lava-louças e máquina de lavar assinam esse contrato, mas cada um implementa o ato de limpar à sua maneira.

**Diferença prática no sistema acadêmico:**

| Recurso | Palavra-chave | Papel no Sistema Acadêmico |
| --- | --- | --- |
| **Classe Abstrata** | `abstract` + `extends` | **Generalização (o que a classe É):** `Pessoa` concentra atributos comuns para `Aluno`, `Professor` e `Funcionario`, sem permitir criar objetos de `Pessoa`. |
| **Interface** | `interface` + `implements` | **Contrato de capacidade (o que a classe FAZ):** `Estudante` exige o método `estudar()`; apenas `Aluno` e `Professor` a implementam (enquanto `Funcionario` não precisa). |

#### Código 11 — Criando a Interface `Voador.java`

```java
package exemplo;

// Define o contrato "Voador" apenas com as assinaturas dos métodos (sem corpo)
public interface Voador {
    public void voar();
    public void pousar();
    public void decolar();
}

```

**Resposta esperada:**

```text
(Interface compilada sem saída no console; define os métodos obrigatórios para qualquer classe que a implementar.)

```

#### Código 13 — Implementação na classe `Helicoptero.java`

```java
package exemplo;

// A classe Helicoptero assina o contrato Voador e obriga-se a implementar os 3 métodos
public class Helicoptero implements Voador {

    public void voar() {
        System.out.println("Voando Helicóptero");
    }

    public void pousar() {
        System.out.println("Pousando Helicóptero");
    }

    public void decolar() {
        System.out.println("Decolando Helicóptero");
    }
}

```

**Resposta esperada (ao instanciar `Helicoptero` e chamar `decolar()`, `voar()` e `pousar()`):**

```text
Decolando Helicóptero
Voando Helicóptero
Pousando Helicóptero

```

#### Código 12 — Implementação na classe `Aviao.java`

```java
package exemplo;

// A classe Aviao assina o mesmo contrato Voador, mas com comportamento próprio
public class Aviao implements Voador {

    public void voar() {
        System.out.println("Voando Avião");
    }

    public void pousar() {
        System.out.println("Pousando Avião");
    }

    public void decolar() {
        System.out.println("Decolando Avião");
    }
}

```

**Resposta esperada (ao instanciar `Aviao` e chamar `decolar()`, `voar()` e `pousar()`):**

```text
Decolando Avião
Voando Avião
Pousando Avião

```

---

## 04. Complexidade de Algoritmos: Pior Caso, Melhor Caso e Caso Médio

### Eficácia vs. Eficiência

Em um mundo de dados em crescimento exponencial e hardware finito, precisamos distinguir dois conceitos:

* **Eficácia:** fazer o algoritmo produzir o resultado correto (ex.: o sistema da Receita conseguir receber uma declaração).
* **Eficiência:** alcançar esse resultado consumindo o mínimo possível de tempo, memória e processamento (ex.: receber milhões de declarações sem travar).

Para comparar dois algoritmos que resolvem o mesmo problema, modelamos o número de operações como uma função do tamanho da entrada $n$ (em geral, observando gráficos de **Quantidade de Elementos × Tempo**):

| Cenário Gráfico | Comportamento Observado | Decisão de Escolha |
| --- | --- | --- |
| **Gráfico 1 (Dominância total)** | Para $n \in [50, 250]$, Algoritmo A varia de 300 a 700 ms; Algoritmo B varia de 425 a 925 ms | **Algoritmo A** é sempre mais rápido para qualquer entrada (considerando apenas tempo). |
| **Gráfico 2 (Ponto de cruzamento)** | Até $n = 100$ (700 ms), B é mais rápido (parte de 0 ms); acima de $n = 100$, A cresce mais devagar (1000 ms em $n=250$) enquanto B dispara (1300 ms) | **B** para entradas pequenas ($n < 100$); **A** para grandes volumes ($n > 100$). |
| **Gráfico 3 (Funcionalidade G)** | $A: f(n) = 3n + 100$ vs. $B: f(n) = n + 1000$. Cruzam em $n = 450$ ($1450$ operações) | **A** vence até $n < 450$; **B** passa a ser superior para $n > 450$. |

### Análise de Melhor Caso, Caso Médio e Pior Caso

Considere a lista não ordenada de nomes: `[Miguel, Thais, Adriano, Nathália, Stella, Núbia, Elaine]`.

* **Melhor Caso — Notação $\Omega$ (Ômega):** menor número de operações com a entrada mais favorável. Buscar `"Miguel"` (1ª posição) exige apenas 1 comparação → $\Omega(1)$.
* **Pior Caso — Notação $O$ (Big-O):** maior número de operações com a entrada mais desfavorável. Buscar `"Elaine"` (última posição) ou `"Lila"` (não está na lista) exige percorrer todos os $n$ elementos → $O(n)$. **É a métrica mais usada na prática**, pois garante um teto de desempenho.
* **Caso Médio — Notação $\Theta$ (Teta):** média de operações considerando todas as entradas possíveis (em buscas lineares, percorre-se metade da lista). É mais trabalhoso de calcular por depender de estimativas estatísticas dos dados.

### Análise Assintótica ($n \to \infty$)

Na análise assintótica, avaliamos o comportamento do algoritmo quando o volume de dados tende ao infinito ($n \to \infty$). Nesse limite, **constantes aditivas e multiplicativas perdem relevância** (pois $500 + \infty = \infty$), restando apenas o termo dominante:

| Algoritmo | Função de Operações | Complexidade no Pior Caso (Notação $O$) |
| --- | --- | --- |
| 1 | $f(n) = n + 500$ | $O(n)$ |
| 2 | $f(n) = n^2 + 10$ | $O(n^2)$ |
| 3 | $f(n) = n^3 + 20$ | $O(n^3)$ |

**Efeito da ordenação dos dados:**

* **Lista ordenada** `[2, 4, 8, 10, 12, 14, 16, 18, 20]`: para encontrar o **menor número**, ele sempre estará na primeira posição. Logo, melhor e pior caso são constantes: $\Omega(1)$ e $O(1)$.
* **Lista não ordenada** `[Lila, Miguel, Antônio, Clara, Andressa, João, Ariane]`: buscar `"Lila"` é $\Omega(1)$; buscar `"Ariane"` ou um nome ausente exige $n$ comparações → $O(n)$.

### Contando Unidades de Tempo no Código

Regra prática para analisar códigos imperativos em Java:

* **Comandos simples** (`if-else`, leitura, escrita, atribuição): custam **$1$ unidade de tempo**.
* **Comandos de repetição** (`for`, `while`, `do-while`): custam **$n$ unidades de tempo**.
* **Estruturas aninhadas** (uma dentro da outra): **multiplicam-se** os custos.

#### Código 20 — Análise de Complexidade Linear $O(n)$

```java
package exemplo;

public class Principal {

    public static void main(String[] args) {
        // Laço for: executa n vezes -> custo n
        for (int n = 0; n < 100; n++) {
            // Comando de seleção if dentro do for -> custo 1
            if (n % 2 == 0) {
                // Comando de escrita dentro do if -> custo 1
                System.out.println(n);
            }
        }
        // Complexidade total no pior caso: n * 1 * 1 = O(n)
    }

}

```

**Resposta esperada:**

```text
0
2
4
...
96
98

```

#### Código 21 — Análise de Complexidade Quadrática $O(n^2)$ (`Matriz.java`)

```java
package exemplo;

import java.util.Scanner;

public class Matriz {
    // Matriz bidimensional de inteiros e sua dimensão (ordem n x n)
    public int[][] mat;
    public int ordem;

    // Construtor: aloca uma matriz quadrada de tamanho ordem x ordem
    public Matriz(int ordem) {
        this.ordem = ordem;
        mat = new int[ordem][ordem];
    }

    // Imprime todos os elementos da matriz
    // Complexidade: for externo (n) * for interno (n) * println (1) = O(n²)
    public void impMatriz() {
        for (int i = 0; i < ordem; i++) {          // custo: n
            for (int j = 0; j < ordem; j++) {      // custo: n
                System.out.println(mat[i][j]);     // custo: 1
            }
        }
    }

    // Lê todos os elementos da matriz via teclado
    // Complexidade: 1 + (n * n * 1) + 1 -> descartando constantes = O(n²)
    public void leMatriz() {
        Scanner in = new Scanner(System.in);       // custo: 1
        for (int i = 0; i < ordem; i++) {          // custo: n
            for (int j = 0; j < ordem; j++) {      // custo: n
                mat[i][j] = in.nextInt();          // custo: 1
            }
        }
        in.close();                                // custo: 1
    }
}

```

**Resposta esperada:**

```text
(Classe utilitária sem método main; executada através da classe Principal no Código 22.)

```

#### Código 22 — Executando a classe `Matriz` (`Principal.java`)

```java
package exemplo;

public class Principal {

    public static void main(String[] args) {
        // Cria uma matriz quadrada 2x2 (4 elementos ao todo)
        Matriz m = new Matriz(2);

        // Lê os 4 inteiros digitados pelo usuário
        m.leMatriz();

        // Imprime os 4 inteiros armazenados, um por linha
        m.impMatriz();
    }

}

```

**Resposta esperada (para a entrada `10 20 30 40`):**

```text
10 20 30 40
10
20
30
40

```

---

## 05. Imersão Java: Busca, Exercícios de Complexidade e Exceções

### Busca Linear, `for-each`, `.equals()` e Operador Ternário

Para consolidar a análise de casos, implementamos uma busca linear em um vetor não ordenado de 7 nomes. Dois recursos úteis do Java entram em cena:

* **Laço `for-each`:** percorre coleções/arrays de forma limpa sem manipular índices manualmente: `for (Tipo elementoAuxiliar : lista) { ... }`.
* **Método `.equals()`:** em Java, comparações de conteúdo entre `String` devem usar `.equals()` (e não `==`, que compara referências de memória).
* **Operador Ternário:** forma compacta de `if-else` em uma linha: `<condição> ? <valor_se_verdadeiro> : <valor_se_falso>`.

#### Código 23 — Classe `Lista.java` com busca linear em $O(n)$

```java
package exemplo;

public class Lista {
    // Array fixo com 7 nomes não ordenados
    String[] lista = {"Lila", "Antonio", "Clara", "Miguel", "João", "Ariane", "Ana"};

    // Retorna true se encontrar o nome na lista ou false caso contrário
    // Pior caso: O(n), pois pode precisar percorrer todos os elementos
    public boolean buscar(String nome) {
        // Laço for-each: a cada iteração, "aux" recebe o próximo nome do array "lista"
        for (String aux : lista) {
            // Compara o conteúdo das Strings usando o método equals()
            if (aux.equals(nome)) {
                return true; // Encerra imediatamente ao encontrar
            }
        }
        // Se terminou o laço sem achar, o nome não existe na lista
        return false;
    }
}

```

**Resposta esperada:**

```text
(Classe modelo sem método main; testada na classe Principal do Código 24.)

```

#### Código 24 — Testando a busca com Operador Ternário (`Principal.java`)

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Solicita e lê o nome que será procurado
        System.out.println("Digite o nome que deseja encontrar:");
        String nome = in.nextLine();

        // Instancia a lista
        Lista l = new Lista();

        // Operador ternário: se l.buscar(nome) for true imprime "Achou", senão "Não Achou"
        System.out.println(l.buscar(nome) ? "Achou" : "Não Achou");

        in.close();
    }

}

```

**Resposta esperada (Melhor Caso e Piores Casos):**

```text
# Teste 1 — Melhor Caso (1 comparação -> Ω(1)):
Digite o nome que deseja encontrar:
Lila
Achou

# Teste 3a — Pior Caso (última posição, 7 comparações -> O(n)):
Digite o nome que deseja encontrar:
Ana
Achou

# Teste 3b — Pior Caso (ausente na lista, 7 comparações -> O(n)):
Digite o nome que deseja encontrar:
Pedro
Não Achou

```

**Cálculo do Caso Médio (Teste 2 — todos os 7 nomes existentes):**

| Nome Buscado | Posição na Lista | Comparações Realizadas |
| --- | --- | --- |
| Lila | 1ª | 1 |
| Antonio | 2ª | 2 |
| Clara | 3ª | 3 |
| Miguel | 4ª | 4 |
| João | 5ª | 5 |
| Ariane | 6ª | 6 |
| Ana | 7ª | 7 |
| **Total / Média** | **7 buscas** | **Total = 28 → Média = 28 / 7 = 4 comparações** |

### Exercícios Resolvidos de Complexidade

**1. Hierarquia de Eficiência (Pior Caso):**

Comparando quatro algoritmos com complexidades $A: O(\log n)$, $B: O(n)$, $C: O(n^3)$ e $D: O(n^2)$, uma ótima tática de prova é substituir $n$ por um valor concreto (ex.: $n = 100$):

```text
Mais eficiente ──────────────────────────────────────────▶ Menos eficiente
   O(log n)          O(n)            O(n²)             O(n³)
  (Alg. A)         (Alg. B)        (Alg. D)          (Alg. C)
  ~2 a 7 ops*      100 ops        10.000 ops      1.000.000 ops

```

*(Nota didática: $\log_{10}(100) = 2$ e $\log_2(100) \approx 6{,}64$; em qualquer base logarítmica, o crescimento é drasticamente menor que o linear $n = 100$. Logo, **A é o mais eficiente** e **C é o menos eficiente**.)*

**2. Regra de Ouro para Laços Aninhados vs. Sequenciais:**

* **Laço dentro de laço (aninhados):** **multiplica-se** ($n \times n = n^2$).
* **Laços no mesmo nível (sequenciais):** **soma-se** ($n + n = 2n$).
* **Ao final ($n \to \infty$):** mantém-se apenas o **maior expoente** e descartam-se constantes multiplicativas ($3n \to O(n)$; $n^2 + n \to O(n^2)$).

#### Código 25 — Comparando três métodos (`Codigo.java`)

```java
package exemplo;

public class Codigo {

    // Três laços "for" aninhados: n * n * n = n³ -> Complexidade: O(n³)
    public void metodoA() {
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 100; j++) {
                for (int m = 0; m < 100; m++) {
                    // código
                }
            }
        }
    }

    // Dois laços aninhados (n * n = n²) + um laço no mesmo nível (+ n)
    // Expressão: n² + n -> prevalece o maior expoente -> Complexidade: O(n²)
    public void metodoB() {
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 100; j++) {
                // código
            }
        }
        for (int m = 0; m < 100; m++) {
            // código
        }
    }

    // Três laços no mesmo nível (sequenciais): n + n + n = 3n
    // Ignora-se o multiplicador constante 3 -> Complexidade: O(n) [Mais eficiente]
    public void metodoC() {
        for (int i = 0; i < 100; i++) {
            // código
        }
        for (int m = 0; m < 100; m++) {
            // código
        }
        for (int j = 0; j < 100; j++) {
            // código
        }
    }
}

```

**Resposta esperada:**

```text
(Classe para análise estática de complexidade, sem saída no console.
Resultado da análise: metodoA = O(n³), metodoB = O(n²), metodoC = O(n) — sendo o metodoC o de menor complexidade.)

```

### Tratamento de Exceções em Java

Exceções são o mecanismo oficial do Java para controlar erros e falhas inesperadas sem derrubar a aplicação abruptamente. Elas se dividem em duas categorias:

| Tipo de Exceção | Obrigatoriedade pelo Compilador | Origem Comum | Exemplo |
| --- | --- | --- | --- |
| **Checked** *(Checada)* | **Sim** — exige `try-catch` ou declaração `throws` | Fatores externos fora do controle direto do código (arquivos, rede, banco) | `IOException` |
| **Unchecked** *(Não checada)* | **Não** — tratamento opcional | Erros de lógica do programador que poderiam ser prevenidos | `ArithmeticException` (divisão por zero) |

**Estrutura de tratamento (`try / catch / finally`):**

* **`try`:** o "mundo perfeito", onde fica o código normal sujeito a falhas.
* **`catch`:** captura a exceção lançada e executa o tratamento (ex.: mensagem via `System.err.println`, que direciona para o fluxo de erro, e `e.printStackTrace()` para exibir o rastreamento da falha).
* **`finally`:** bloco que **sempre é executado**, tenha ocorrido erro ou não (ideal para liberar recursos).
* **Cuidado com `throws`:** repassar a exceção para cima ("jogar a batata quente" para quem chamou o método) sem estratégia pode comprometer a estabilidade do sistema e a experiência do usuário.

#### Código 26 — Exceção Unchecked (`ArithmeticException`) com `try-catch-finally`

```java
package exemplo;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        // Bloco try: tenta executar a leitura e a divisão normalmente
        try {
            Scanner in = new Scanner(System.in);
            int n1 = in.nextInt();
            int n2 = in.nextInt();

            // Se n2 for 0, lança ArithmeticException (exceção unchecked)
            int res = n1 / n2;

            System.out.println(res);
            in.close();
        // Bloco catch: captura qualquer Exception disparada dentro do try
        } catch (Exception e) {
            // System.err imprime na saída padrão de erros (geralmente em vermelho na IDE)
            System.err.println("Exceção");
            // Exibe o rastreamento completo da pilha do erro para depuração
            e.printStackTrace();
        // Bloco finally: executa obrigatoriamente, com ou sem erro
        } finally {
            System.out.println("Irá Rodar");
        }
    }

}

```

**Resposta esperada (entradas `10 5` e `10 0`):**

```text
# Execução sem erro (entrada: 10 5):
10 5
2
Irá Rodar

# Execução com divisão por zero (entrada: 10 0):
10 0
Exceção
java.lang.ArithmeticException: / by zero
    at exemplo.Principal.main(Principal.java:12)
Irá Rodar

```

#### Código 27 — Exceção Checked (`IOException`) na escrita de arquivos

```java
package exemplo;

// Importações necessárias para escrita em arquivos e tratamento de I/O
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Principal {

    public static void main(String[] args) {
        FileWriter fw;

        // O compilador OBRIGA o bloco try-catch (ou throws) porque FileWriter lança IOException (checked)
        try {
            // Abre (ou cria) o arquivo de texto no caminho especificado
            fw = new FileWriter("c:/teste/log.txt");

            // Envolve o FileWriter em um BufferedWriter para escrita mais eficiente
            BufferedWriter bw = new BufferedWriter(fw);

            // Escreve a palavra "Faculdade" e adiciona uma quebra de linha
            bw.write("Faculdade");
            bw.newLine();

            // Fecha os fluxos de escrita para gravar os dados no disco e liberar recursos
            bw.close();
            fw.close();
        } catch (IOException e) {
            // Caso o diretório não exista ou falte permissão, exibe o detalhe do erro
            e.printStackTrace();
        }
    }

}

```

**Resposta esperada:**

```text
(Se o diretório "c:/teste/" existir e houver permissão de escrita: nenhuma saída no console, e o arquivo "c:/teste/log.txt" é criado contendo a palavra "Faculdade" seguida de uma quebra de linha.
Se o diretório não existir: imprime o stack trace de java.io.FileNotFoundException / IOException no console.)

```

---

Dominando essa trilha — do raciocínio lógico de entrada-processamento-saída à modelagem orientada a objetos, passando pela análise assintótica de desempenho e pelo tratamento seguro de exceções — você constrói a base completa para projetar sistemas Java limpos, escaláveis e resilientes no dia a dia de ADS.