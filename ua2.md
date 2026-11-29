# Listas, Filas, Pilhas, Busca e Ordenação em Java — Guia Integrado de Estudo (Aulas 01 a 05)

> **Tempo estimado de leitura:** ~28 minutos
> **Escopo:** Consolidação sequencial das Apostilas 01 a 05 (Listas Lineares, `ArrayList` e `LinkedList`, Filas, Filas de Prioridades, Pilhas, Recursividade vs. Iteratividade, Algoritmos de Ordenação e Busca, e Implementações Práticas em Java).

---

## 01. Listas e Coleções em Java

### Listas Lineares e Tipos de Alocação

Uma **lista linear** é uma estrutura de dados que organiza elementos com características semelhantes de forma sequencial lógica, preservando uma ligação entre cada item, seu antecessor e seu sucessor. Ela pode ser ordenada ou não ordenada e armazenar dados homogêneos ou heterogêneos. Suas cinco operações fundamentais são **inserir**, **remover**, **buscar**, **percorrer** e **ordenar**.

Independentemente da estratégia de memória adotada, a lista sempre mantém o vínculo lógico entre seus elementos para viabilizar buscas. Na memória RAM, essa organização ocorre de duas formas principais:

| Critério | Lista Sequencial (`Array` / `ArrayList`) | Lista Encadeada (`LinkedList`) |
| --- | --- | --- |
| **Alocação na memória** | Posições **consecutivas (contínuas)**, reservadas antecipadamente | Posições espalhadas sob demanda, conectadas por **ponteiros (referências)** |
| **Consumo de memória** | Aloca o espaço total antes de preencher; ao lotar, precisa dobrar e copiar tudo | Consome espaço apenas para os elementos efetivamente inseridos (+ ponteiros) |
| **Ponto forte** | **Busca aleatória por índice** — encontra o endereço com uma multiplicação simples | **Inserções dinâmicas** — cresce sem saber a quantidade prévia de elementos |
| **Limitação** | Problemas de performance ou erro quando o volume de dados cresce indefinidamente | Precisa seguir o encadeamento nó a nó para alcançar posições internas |

### Lista Sequencial em Java: `Array` vs. `ArrayList`

Visualmente, uma lista sequencial reserva um bloco contíguo na memória antes de receber os valores:

```text
Memória: [ pos 0 | pos 1 | pos 2 | pos 3 | pos 4 ] [ livre | livre | livre ... ]
          └──────────── Espaço reservado ────────┘

```

* **Exemplo prático:** Uma grade fixa de 10 horários de atendimento em um dia funciona bem em um `Array`, pois o tamanho nunca muda. Já um carrinho de compras dinâmico exige uma estrutura capaz de crescer.

#### Código 1 — `Array` tradicional e erro de limite (`ImplArray.java`)

Em Java, um `Array` tem tamanho fixo (índices de `0` a `tamanho - 1`). Tentar ultrapassar esse limite dispara uma exceção em tempo de execução.

```java
package array;

public class ImplArray {

    public static void main(String[] args) {
        // Reserva um espaço contíguo fixo de 10 posições (índices 0 a 9)
        String[] aStr = new String[10];

        // Preenche todas as 10 posições disponíveis
        aStr[0] = "Diogo";
        aStr[1] = "Igor";
        aStr[2] = "Núbia";
        aStr[3] = "Adriano";
        aStr[4] = "Stella";
        aStr[5] = "Iolanda";
        aStr[6] = "Miguel";
        aStr[7] = "André";
        aStr[8] = "Elaine";
        aStr[9] = "Pellon";

        // Tentativa de inserir o 11º elemento (índice 10): estoura o limite do array
        aStr[10] = "Thiago"; // dispara ArrayIndexOutOfBoundsException
    }

}

```

**Resposta esperada:**

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    at array.ImplArray.main(ImplArray.java:17)

```

#### Código 2 — `ArrayList` e percurso com `Iterator` (`ImplArrayList.java`)

A classe `ArrayList` implementa a interface `List` (oferecendo `add`, `remove` e `iterator`). Quando atinge sua capacidade inicial, ela não quebra o programa: busca na memória um novo espaço contíguo com o dobro do tamanho e realoca todos os itens — o que evita erros, mas gera **perda de performance** em aplicações massivas.

O `Iterator` percorre a coleção usando `hasNext()` (verifica se há próximo elemento) e `next()` (retorna o elemento). Quando usado sem tipo genérico, exige **casting** — como `(String)` — para definir o tipo retornado.

```java
package arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class ImplArrayList {

    public static void main(String[] args) {
        // Cria uma lista sequencial dinâmica com capacidade inicial de 10 elementos
        ArrayList<String> lista = new ArrayList<String>(10);

        // Insere 11 elementos: ao adicionar o 11º ("Iolanda"), o ArrayList realoca a memória internamente
        lista.add("Igor");
        lista.add("Diogo");
        lista.add("André");
        lista.add("Alexandre");
        lista.add("Pellon");
        lista.add("Daniel");
        lista.add("Custódio");
        lista.add("Mirela");
        lista.add("Amanda");
        lista.add("Gabriel");
        lista.add("Iolanda");

        // Obtém um iterador para percorrer a lista sequencialmente
        Iterator it = lista.iterator();

        // Enquanto existir um próximo elemento na coleção
        while (it.hasNext()) {
            // Faz casting do retorno genérico (Object) para String
            String aux = (String) it.next();
            System.out.println(aux);
        }
    }

}

```

**Resposta esperada:**

```text
Igor
Diogo
André
Alexandre
Pellon
Daniel
Custódio
Mirela
Amanda
Gabriel
Iolanda

```

#### Código 3 — Classe modelo `Pessoa` para uso em coleções (`Pessoa.java`)

Listas podem armazenar objetos de qualquer classe criada por você.

```java
package arraylist;

public class Pessoa {
    // Atributos privados encapsulados
    private String nome;
    private int idade;

    // Construtor para inicializar nome e idade
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Formata a exibição legível do objeto quando impresso no console
    public String toString() {
        return "Pessoa [nome=" + nome + ", idade=" + idade + "]";
    }
}

```

**Resposta esperada:**

```text
(Classe modelo sem método main; não gera saída direta até ser usada por ImplArrayListPessoa.)

```

#### Código 4 — `ArrayList` de objetos percorrido com `for-each` (`ImplArrayListPessoa.java`)

```java
package arraylist;

import java.util.ArrayList;

public class ImplArrayListPessoa {

    public static void main(String[] args) {
        // Declara um ArrayList tipado para armazenar instâncias da classe Pessoa
        ArrayList<Pessoa> lista = new ArrayList<Pessoa>(10);

        // Instancia e adiciona quatro objetos Pessoa diretamente na lista
        lista.add(new Pessoa("Igor", 30));
        lista.add(new Pessoa("Diogo", 23));
        lista.add(new Pessoa("André", 34));
        lista.add(new Pessoa("Alexandre", 23));

        // O laço for-each percorre todos os itens com o mesmo efeito do Iterator, sem casting
        for (Pessoa pessoa : lista) {
            System.out.println(pessoa); // invoca automaticamente pessoa.toString()
        }
    }

}

```

**Resposta esperada:**

```text
Pessoa [nome=Igor, idade=30]
Pessoa [nome=Diogo, idade=23]
Pessoa [nome=André, idade=34]
Pessoa [nome=Alexandre, idade=23]

```

### Lista Encadeada: Classificações e `LinkedList`

Na **lista encadeada**, cada item é um **nó** composto pelo dado e por um ou dois ponteiros que indicam os nós vizinhos. Classificações estruturais:

```text
1) Simplesmente Encadeada (ponteiro prox):
[ Miguel | * ] ──prox──▶ [ Maria | * ] ──prox──▶ [ Rita | * ] ──prox──▶ [ João | null ]

2) Simplesmente Encadeada (ponteiro ant):
[ null | Miguel ] ◀──ant── [ * | Maria ] ◀──ant── [ * | Rita ] ◀──ant── [ * | João ]

3) Duplamente Encadeada (ponteiros ant e prox):
[ null | Miguel | * ] ◀──ant / prox──▶ [ * | Maria | * ] ◀──ant / prox──▶ [ * | Rita | * ] ◀──ant / prox──▶ [ * | João | null ]

4) Listas Circulares:
   • Simplesmente Encadeada Circular (prox): o prox do último (João) aponta de volta para o primeiro (Miguel).
   • Simplesmente Encadeada Circular (ant): o ant do primeiro (Miguel) aponta para o último (João).
   • Duplamente Encadeada Circular: prox do último aponta para o primeiro E ant do primeiro aponta para o último.

```

* **Exemplo prático:** Uma playlist de música com botão "avançar", "voltar" e modo "repetir lista" reproduz perfeitamente uma **lista duplamente encadeada circular**.

#### Código 5 — Nó de Lista Simplesmente Encadeada com ponteiro próximo (`No.java`)

```java
public class No {
    // Valor armazenado no nó
    int elemento;
    // Referência (ponteiro) para o nó sucessor na lista
    No prox;
}

```

**Resposta esperada:**

```text
(Estrutura de nó sem método main; serve de bloco construtor para listas simplesmente encadeadas avançando para frente.)

```

#### Código 6 — Nó de Lista Simplesmente Encadeada com ponteiro anterior (`No.java`)

```java
public class No {
    // Valor armazenado no nó
    int elemento;
    // Referência (ponteiro) para o nó antecessor na lista
    No ant;
}

```

**Resposta esperada:**

```text
(Estrutura de nó sem método main; serve de bloco construtor para listas simplesmente encadeadas referenciando o nó anterior.)

```

#### Código 7 — Nó de Lista Duplamente Encadeada (`No.java`)

```java
package lista;

public class No {
    // Valor armazenado no nó
    int elemento;
    // Ponteiro para o próximo nó (sucessor)
    No prox;
    // Ponteiro para o nó anterior (antecessor)
    No ant;
}

```

**Resposta esperada:**

```text
(Estrutura de nó sem método main; permite navegar nos dois sentidos em uma lista duplamente encadeada.)

```

#### Código 8 — Lista Encadeada nativa em Java com `LinkedList` (`ImplLinkedList.java`)

Assim como o `ArrayList`, a classe `LinkedList` implementa a interface `List`, mas opera internamente como lista encadeada.

```java
package linkedlist;

import java.util.Iterator;
import java.util.LinkedList;

public class ImplLinkedList {

    public static void main(String[] args) {
        // Cria uma lista encadeada dinâmica (não precisa definir tamanho inicial)
        LinkedList<String> lista = new LinkedList<String>();

        // Cada chamada add() aloca apenas a memória necessária para o novo nó
        lista.add("Igor");
        lista.add("Diogo");
        lista.add("André");
        lista.add("Alexandre");
        lista.add("Pellon");
        lista.add("Daniel");
        lista.add("Custódio");
        lista.add("Mirela");
        lista.add("Amanda");
        lista.add("Gabriel");
        lista.add("Iolanda");

        // Iterator tipado (<String>): dispensa casting manual no método next()
        Iterator<String> i = lista.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }

}

```

**Resposta esperada:**

```text
Igor
Diogo
André
Alexandre
Pellon
Daniel
Custódio
Mirela
Amanda
Gabriel
Iolanda

```

---

## 02. Filas, Filas de Prioridades e Pilhas

### Filas — Estrutura FIFO / PEPS

A **Fila** segue a política **FIFO** (*First In, First Out*) ou **PEPS** (*Primeiro a Entrar, Primeiro a Sair*). Inserção e remoção acontecem em **extremidades opostas**: entra-se sempre no **fim** e atende-se (remove-se) sempre pelo **início**. Por preservar estritamente a ordem de chegada, **uma fila jamais pode ser ordenada**.

```text
           Saída (Início)                                     Entrada (Fim)
                ▲                                                   ▼
       [ Diogo ] ──▶ [ Igor ] ──▶ [ André ] ──▶ [ Alexandre ]

```

**Análise de complexidade na Fila:**

* **Remoção:** sempre **$O(1)$**, pois basta remover quem está no início.
* **Inserção:** **$O(1)$** se a fila mantiver referência direta para o **último** elemento; caso contrário (guardando apenas o início), cai para **$O(n)$**, pois exige percorrer toda a fila até o final.

#### Código 9 — Fila básica usando `LinkedList` (`Fila.java`)

```java
import java.util.LinkedList;

public class Fila {

    public static void main(String[] args) {
        // Utiliza LinkedList para simular o comportamento FIFO de uma fila
        LinkedList<String> fila = new LinkedList<String>();

        // Insere elementos sempre no final da fila
        fila.add("Anderson");
        fila.add("José Luiz");
        fila.add("Marcelo");
        fila.add("Beatriz");

        // Armazena o tamanho original antes de começar a remover elementos
        int tam = fila.size();

        // Atende todos os elementos na exata ordem de chegada
        for (int i = 0; i < tam; i++) {
            System.out.println(fila.getFirst()); // consulta quem está no início
            fila.removeFirst();                  // remove quem acabou de ser atendido
        }
    }

}

```

**Resposta esperada:**

```text
Anderson
José Luiz
Marcelo
Beatriz

```

#### Código 10 — Aplicação prática: Fila de pacientes em consultório (`Fila.java`)

Sete pacientes chegam entre 7:00 e 8:00 (Núbia 7:00, Miguel 7:10, Stella 7:20, Igor 7:30, Diogo 7:40, André 7:50 e Alexandre 8:00). O atendimento respeita rigorosamente a ordem FIFO.

```java
import java.util.LinkedList;

public class Fila {

    public static void main(String[] args) {
        LinkedList<String> fila = new LinkedList<String>();

        // Inserção conforme o horário de chegada ao consultório
        fila.add("Núbia");      // 7:00
        fila.add("Miguel");     // 7:10
        fila.add("Stella");     // 7:20
        fila.add("Igor");       // 7:30
        fila.add("Diogo");      // 7:40
        fila.add("André");      // 7:50
        fila.add("Alexandre");  // 8:00

        int tam = fila.size();

        // Retira e exibe cada paciente pelo início da fila
        for (int i = 0; i < tam; i++) {
            System.out.println(fila.getFirst());
            fila.removeFirst();
        }
    }

}

```

**Resposta esperada:**

```text
Núbia
Miguel
Stella
Igor
Diogo
André
Alexandre

```

### Fila de Prioridades

A **Fila de Prioridades** adapta a fila tradicional para cenários em que certos elementos devem passar à frente dos demais — como atendimento preferencial em bancos ou triagem de gravidade em hospitais. Elementos de mesma prioridade mantêm entre si a ordem de chegada.

```text
Chegada: Diogo, Igor, André, Alexandre (P), Amilton (P)
Resultado na Fila: [ Início: Alexandre (P) | Amilton (P) | Diogo | Igor | Fim: André ]

```

**Simulação prática (Banco Alfa):**

| Ordem de Chegada | Cliente | Prioridade? | Ordem Final de Atendimento |
| --- | --- | --- | --- |
| 1º | Núbia | Sim | **1º — Núbia** |
| 2º | Miguel | Não | **5º — Miguel** |
| 3º | Stella | Não | **6º — Stella** |
| 4º | Igor | Não | **7º — Igor** |
| 5º | Diogo | Sim | **2º — Diogo** |
| 6º | André | Sim | **3º — André** |
| 7º | Alexandre | Sim | **4º — Alexandre** |

Em Java, pode ser implementada mantendo duas filas separadas (prioritária e comum) ou acrescentando um atributo `prioridade` diretamente na estrutura do nó.

#### Código 11 — Nó para Fila de Prioridades (`No.java`)

```java
public class No {
    // Dado armazenado no nó
    int elemento;
    // Ponteiro para o próximo nó da fila
    No prox;
    // Indicador numérico do nível de prioridade do elemento
    int prioridade;
}

```

**Resposta esperada:**

```text
(Estrutura de nó sem método main; usada internamente para posicionar elementos conforme sua prioridade.)

```

### Pilha — Estrutura LIFO

A **Pilha** segue a política **LIFO** (*Last In, First Out* — Último a Entrar, Primeiro a Sair). Tanto a inserção (**`push`**) quanto a remoção (**`pop`**) ocorrem em uma **única extremidade chamada topo**. Por operar sempre no topo, tanto `push` quanto `pop` possuem complexidade **$O(1)$**. Assim como a fila, uma pilha **nunca pode ser ordenada**, sob pena de perder sua propriedade LIFO.

* **Exemplo prático:** A pilha de chamadas de funções na recursividade e o histórico do botão "Desfazer" (`Ctrl + Z`) em editores de texto.

```text
      push / pop (Topo)
             │▼▲
        [ Alexandre ]   <- último a entrar, primeiro a sair
        [   André   ]
        [   Igor    ]
        [   Diogo   ]   <- primeiro a entrar, último a sair

```

#### Código 12 — Pilha usando `LinkedList` (`Pilha.java`)

```java
import java.util.LinkedList;

public class Pilha {

    public static void main(String[] args) {
        // Utiliza LinkedList aproveitando os métodos nativos push() e pop()
        LinkedList<String> pilha = new LinkedList<String>();

        // Empilha quatro elementos (Stella fica no topo)
        pilha.push("Amilton");
        pilha.push("Igor");
        pilha.push("Diogo");
        pilha.push("Stella");

        int tam = pilha.size();

        // Desempilha e imprime do topo para a base
        for (int i = 0; i < tam; i++) {
            System.out.println(pilha.pop());
        }
    }

}

```

**Resposta esperada:**

```text
Stella
Diogo
Igor
Amilton

```

#### Código 13 — Aplicação prática: Pilha de itens de um jogo (`Pilha.java`)

Em um jogo onde o jogador é forçado a usar primeiro os itens coletados mais recentemente, empilhar do `Item 1` ao `Item 5` resulta no consumo exato do `Item 5` até o `Item 1`.

```java
import java.util.LinkedList;

public class Pilha {

    public static void main(String[] args) {
        LinkedList<String> pilha = new LinkedList<String>();

        // Registra os itens coletados na ordem em que foram encontrados
        pilha.push("Item 1");
        pilha.push("Item 2");
        pilha.push("Item 3");
        pilha.push("Item 4");
        pilha.push("Item 5");

        int tam = pilha.size();

        // Remove e utiliza os itens do mais recente (topo) ao mais antigo
        for (int i = 0; i < tam; i++) {
            System.out.println(pilha.pop());
        }
    }

}

```

**Resposta esperada:**

```text
Item 5
Item 4
Item 3
Item 2
Item 1

```

**Quadro comparativo — Fila vs. Pilha:**

| Característica | Fila | Pilha |
| --- | --- | --- |
| **Regra** | FIFO / PEPS | LIFO |
| **Extremidades** | Opostas (entra no fim, sai no início) | Mesma extremidade (topo) |
| **Operações clássicas** | Enfileirar / Desenfileirar | `push` (empilhar) / `pop` (desempilhar) |
| **Complexidade** | Remoção $O(1)$; Inserção $O(1)$ (com ponteiro fim) ou $O(n)$ | Inserção $O(1)$; Remoção $O(1)$ |
| **Pode ordenar?** | Não | Não |

---

## 03. Algoritmos Recursivos e Algoritmos Iterativos

Problemas repetitivos podem ser resolvidos por duas abordagens distintas:

* **Estratégia Iterativa:** sequência linear de passos baseada em estruturas de seleção e repetição (`for`, `while`). Costuma ter mais linhas, mas apresenta desempenho previsível (frequentemente linear $O(n)$).
* **Estratégia Recursiva:** um método chama a si próprio dividindo o problema em **caso base** (solução trivial imediata) e **caso geral** (regra de formação que precisa **convergir** para o caso base a cada chamada; sem convergência, ocorre recursão infinita). Gera códigos mais curtos e elegantes, porém pode disparar em complexidade e uso da pilha de memória.

> **Lembrete sobre `static` em Java:** Métodos declarados com `static` pertencem à classe, dispensando o uso de `new` para serem invocados (ex.: `FatorialIterativo.fat(n)`). Variáveis `static` também são compartilhadas por todas as instâncias da classe.

### Cálculo do Fatorial: $n! = n \times (n-1) \times (n-2) \times \dots \times 1$

#### Código 14 — Classe `Principal` para o Fatorial Iterativo (`Principal.java`)

```java
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Lê o número inteiro cujo fatorial será calculado
        int n = in.nextInt();
        in.close();

        // Invoca o método estático diretamente pela classe, sem instanciar objeto
        System.out.println(FatorialIterativo.fat(n));
    }

}

```

**Resposta esperada (para as entradas `4` e `7`):**

```text
4
24

7
5040

```

#### Código 15 — Implementação do Fatorial Iterativo (`FatorialIterativo.java`)

```java
public class FatorialIterativo {

    // Calcula o fatorial de forma linear utilizando laço for
    public static int fat(int n) {
        int res = n; // inicia o acumulador com o próprio valor de n

        // Multiplica sucessivamente por (n - 1), (n - 2), ..., até 2
        for (int i = n - 1; i > 1; i--) {
            res *= i; // equivalente a res = res * i
        }
        return res;
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; para n = 4 retorna 24 e para n = 7 retorna 5040.)

```

#### Código 16 — Fatorial Recursivo básico (`FatorialRecursivo.java`)

Define o caso base $\text{fat}(1) = 1$ e o caso geral $\text{fat}(n) = n \times \text{fat}(n-1)$.

```java
public class FatorialRecursivo {

    public static int fat(int n) {
        // Caso base: fatorial de 1 é 1 (condição de parada)
        if (n == 1) {
            return 1;
        } else {
            // Caso geral: multiplica n pelo fatorial de (n - 1), convergindo para 1
            return n * fat(n - 1);
        }
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; para n = 5 retorna 120 e para n = 3 retorna 6.)

```

#### Código 17 — Fatorial Recursivo contemplando $0! = 1$ (`FatorialRecursivo.java`)

```java
public class FatorialRecursivo {

    public static int fat(int n) {
        // Caso base ampliado para tratar também o fatorial de zero (0! = 1)
        if (n == 1 || n == 0) {
            return 1;
        } else {
            return n * fat(n - 1);
        }
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; para n = 0 retorna 1, para n = 1 retorna 1 e para n = 5 retorna 120.)

```

#### Código 18 — Fatorial Recursivo otimizado (`FatorialRecursivo.java`)

Como o caso base executa apenas **uma única vez** enquanto o caso geral executa em quase todas as chamadas, colocar o **caso geral no `if**` otimiza o fluxo de avaliação condicional.

```java
public class FatorialRecursivo {

    public static int fat(int n) {
        // Coloca o caso geral (mais frequente) diretamente na condição do if
        if (n != 1) {
            return n * fat(n - 1);
        } else {
            // Caso base no else (executado apenas no fim da recursão)
            return 1;
        }
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; produz os mesmos resultados — ex.: fat(5) = 120 — com avaliação condicional priorizando o caso mais frequente.)

```

#### Código 19 — Classe `Principal` para o Fatorial Recursivo (`Principal.java`)

```java
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Lê o número de entrada do usuário
        int n = in.nextInt();
        in.close();

        // Chama a versão recursiva do fatorial
        System.out.println(FatorialRecursivo.fat(n));
    }

}

```

**Resposta esperada (para as entradas `5` e `3`):**

```text
5
120

3
6

```

### Sequência de Fibonacci e Análise de Complexidade

A **Sequência de Fibonacci** ($1, 1, 2, 3, 5, 8, 13, 21, 34, 55, \dots$) aparece na natureza, arte, música e arquitetura; a razão entre termos consecutivos aproxima o **número de ouro**. Sua definição recursiva tem casos base $\text{Fib}(1) = 1$ e $\text{Fib}(2) = 1$, e regra geral $\text{Fib}(n) = \text{Fib}(n-1) + \text{Fib}(n-2)$.

#### Código 20 — Fibonacci Recursivo básico (`FibonacciRecursivo.java`)

```java
public class FibonacciRecursivo {

    public static int fib(int n) {
        // Casos base: os dois primeiros termos da sequência valem 1
        if (n == 1 || n == 2)
            return 1;
        else
            // Caso geral: soma dos dois termos imediatamente anteriores
            return fib(n - 1) + fib(n - 2);
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; para n = 5 retorna 5 e para n = 10 retorna 55.)

```

#### Código 21 — Fibonacci Recursivo otimizado (`FibonacciRecursivo.java`)

```java
public class FibonacciRecursivo {

    public static int fib(int n) {
        // Prioriza o caso geral (mais frequente) no bloco if
        if (n != 1 && n != 2)
            return fib(n - 1) + fib(n - 2);
        else
            return 1;
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; retorna a mesma sequência de Fibonacci, priorizando o desvio do caso geral.)

```

#### Código 22 — Classe `Principal` para Fibonacci Recursivo (`Principal.java`)

```java
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Lê quantos termos da sequência serão exibidos
        int n = in.nextInt();
        in.close();

        // Calcula e exibe de Fibonacci(1) até Fibonacci(n)
        for (int i = 1; i <= n; i++) {
            System.out.println("Fibonacci (" + i + ") = " + FibonacciRecursivo.fib(i));
        }
    }

}

```

**Resposta esperada (para as entradas `5` e `10`):**

```text
5
Fibonacci (1) = 1
Fibonacci (2) = 1
Fibonacci (3) = 2
Fibonacci (4) = 3
Fibonacci (5) = 5

10
Fibonacci (1) = 1
Fibonacci (2) = 1
Fibonacci (3) = 2
Fibonacci (4) = 3
Fibonacci (5) = 5
Fibonacci (6) = 8
Fibonacci (7) = 13
Fibonacci (8) = 21
Fibonacci (9) = 34
Fibonacci (10) = 55

```

#### Código 23 — Fibonacci Iterativo (`FibonacciIterativo.java`)

```java
public class FibonacciIterativo {

    // Calcula o termo de Fibonacci com um único laço -> Complexidade O(n)
    public static int fib(int n) {
        int i = 1; // armazena termo anterior
        int j = 0; // armazena termo atual
        int t;     // variável temporária para a soma

        // Atualiza os valores iterativamente sem recalcular subproblemas
        for (int k = 1; k < n; k++) {
            t = i + j;
            i = j;
            j = t;
        }
        return j;
    }

}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; com k < n, a sequência inicia em 0: fib(1)=0, fib(2)=1, fib(3)=1, fib(4)=2, fib(5)=3. Ajustando a condição para k <= n, inicia em 1: 1, 1, 2, 3, 5.)

```

#### Código 24 — Classe `Principal` para Fibonacci Iterativo (`Principal.java`)

```java
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.close();

        // Imprime os n primeiros termos usando a abordagem iterativa
        for (int i = 1; i <= n; i++) {
            System.out.println("Fibonacci (" + i + ") = " + FibonacciIterativo.fib(i));
        }
    }

}

```

**Resposta esperada (para a entrada `5` com `k < n`):**

```text
5
Fibonacci (1) = 0
Fibonacci (2) = 1
Fibonacci (3) = 1
Fibonacci (4) = 2
Fibonacci (5) = 3

```

**Por que o Fibonacci recursivo tem complexidade exponencial?**

Porque cada chamada se ramifica em duas novas chamadas, **recalculando os mesmos valores repetidamente**. Observe quantas vezes `Fib(3)`, `Fib(2)` e `Fib(1)` são computados só para calcular `Fib(5)`:

```text
                      Fibonacci(5)
                     /            \
            Fibonacci(4)        Fibonacci(3)
            /          \        /          \
      Fibonacci(3)  Fib(2)   Fib(2)      Fib(1)
      /          \
   Fib(2)      Fib(1)

```

| Abordagem | Legibilidade / Tamanho | Complexidade (Fibonacci) | Recomendação Prática |
| --- | --- | --- | --- |
| **Recursiva** | Código curto e direto | Exponencial — $O(2^n)$ | Ótima para problemas divididos naturalmente, mas perigosa sem memorização quando há recálculo repetido |
| **Iterativa** | Código um pouco mais verboso | Linear — $O(n)$ | Preferível quando o desempenho e economia de memória são prioridade |

---

## 04. Algoritmos de Busca e Ordenação

### Algoritmos de Ordenação

Ordenar uma lista facilita consultas posteriores, mas **nem sempre é vantajoso**, pois todo algoritmo de ordenação possui custo computacional. Em muitos sistemas, manter os dados sem ordenação — ou já inseri-los ordenados — sai mais barato.

> **Regra fundamental:** **Listas** podem ser ordenadas; **Filas e Pilhas jamais podem ser ordenadas**, pois isso destrói suas propriedades FIFO e LIFO.

#### 1. Bubble Sort (Método da Bolha) — $O(n^2)$

Compara elementos adjacentes dois a dois (`j` e `j + 1`) e os troca sempre que estiverem fora de ordem. Por usar dois laços `for` aninhados, sua complexidade é **$O(n^2)$**.

**Simulação crescente para `[8, 2, 5, 10, 300]`:**

| Estado da Lista | Comparação | Troca? |
| --- | --- | --- |
| `8 - 2 - 5 - 10 - 300` | $8 > 2$ | Sim |
| `2 - 8 - 5 - 10 - 300` | $8 > 5$ | Sim |
| `2 - 5 - 8 - 10 - 300` | $8 < 10$ | Não |
| `2 - 5 - 8 - 10 - 300` | $10 < 300$ | Não |
| `2 - 5 - 8 - 10 - 300` | *(Lista Ordenada)* | — |

#### Código 25 — Bubble Sort Crescente

```java
public static void bubbleSortCrescente(int lista[]) {
    int tmp; // variável auxiliar para efetuar a troca de valores

    // Laço externo: controla as passagens pela lista (custo n)
    for (int i = 0; i < lista.length; i++) {
        // Laço interno: compara pares adjacentes até a penúltima posição (custo n)
        for (int j = 0; j < lista.length - 1; j++) {
            // Se o elemento atual for maior que o próximo, troca ambos de lugar
            if (lista[j] > lista[j + 1]) {
                tmp = lista[j];
                lista[j] = lista[j + 1];
                lista[j + 1] = tmp;
            }
        }
    }
}

```

**Resposta esperada (ao passar `{8, 2, 5, 10, 300}` e imprimir o vetor):**

```text
2 5 8 10 300

```

#### Código 26 — Bubble Sort Decrescente

```java
public static void bubbleSortDecrescente(int lista[]) {
    int tmp;

    for (int i = 0; i < lista.length; i++) {
        for (int j = 0; j < lista.length - 1; j++) {
            // Inverte o operador para "<": empurra os menores valores para o fim
            if (lista[j] < lista[j + 1]) {
                tmp = lista[j];
                lista[j] = lista[j + 1];
                lista[j + 1] = tmp;
            }
        }
    }
}

```

**Resposta esperada (ao passar `{8, 2, 5, 10, 300}` e imprimir o vetor):**

```text
300 10 8 5 2

```

#### 2. Selection Sort — $O(n^2)$

A cada rodada, seleciona o **menor** elemento (ordem crescente) ou o **maior** (ordem decrescente) da porção ainda não ordenada e coloca-o na posição inicial daquele trecho. Complexidade: **$O(n^2)$**.

| Estado da Lista | Sublista Analisada | Menor Encontrado | Ação |
| --- | --- | --- | --- |
| `8 - 2 - 5 - 10 - 300` | `8 - 2 - 5 - 10 - 300` | `2` | Troca `8` por `2` |
| `2 - 8 - 5 - 10 - 300` | `8 - 5 - 10 - 300` | `5` | Troca `8` por `5` |
| `2 - 5 - 8 - 10 - 300` | `8 - 10 - 300` | `8` | Não troca |
| `2 - 5 - 8 - 10 - 300` | `10 - 300` | `10` | Não troca |
| `2 - 5 - 8 - 10 - 300` | *(Lista Ordenada)* | — | — |

#### 3. Insertion Sort — $O(n^2)$

Funciona como **ordenar cartas de baralho na mão**, da esquerda para a direita. Elege-se uma **chave** a partir do segundo elemento e compara-a com os itens anteriores, deslocando-os até encaixar a chave na posição correta. Complexidade: **$O(n^2)$**.

| Estado da Lista | Chave | Comparações | Ação |
| --- | --- | --- | --- |
| `8 - 2 - 5 - 10 - 300` | `2` | $8 > 2$ | Troca |
| `2 - 8 - 5 - 10 - 300` | `5` | $5 > 2$ e $5 < 8$ | Troca |
| `2 - 5 - 8 - 10 - 300` | `10` | $10 > 2$, $10 > 5$, $10 > 8$ | Não troca |
| `2 - 5 - 8 - 10 - 300` | `300` | $300 > 2, 5, 8, 10$ | Não troca |
| `2 - 5 - 8 - 10 - 300` | — | *(Lista Ordenada)* | — |

#### 4. Quick Sort e Merge Sort (Divisão e Conquista)

Ambos aplicam **divisão e conquista** de modo **recursivo**: quebram a lista em subproblemas menores, ordenam as partes e reagrupam o resultado.

* **Quick Sort:** concentra o esforço na etapa de **divisão**, escolhendo um **pivô** para separar elementos menores e maiores. Uma escolha ruim de pivô degrada o desempenho.
* **Merge Sort:** concentra o esforço na etapa de **combinação** (*merge*), intercalando ordenadamente as sublistas já resolvidas.

### Algoritmos de Busca: Sequencial vs. Binária

| Característica | Busca Sequencial (Linear) | Busca Binária |
| --- | --- | --- |
| **Pré-requisito** | Funciona em listas **ordenadas ou não ordenadas** | Exige **obrigatoriamente lista ordenada** |
| **Estratégia** | Percorre elemento por elemento até achar ou encerrar | Compara com o meio e **descarta metade** da lista a cada passo (50% → 25% → 12,5%...) |
| **Otimização extra** | Em lista crescente, pode parar ao achar um número maior que o buscado (ex.: procurando `9` e achando `10`) | Redução exponencial do espaço de busca |
| **Complexidade (Pior Caso)** | **$O(n)$** | **$O(\log_2 n)$** |

**Rastreamento visual da Busca Binária procurando o valor `10`:**

```text
Lista: [ 1, 3, 5, 7, 8, 9, 10, 11, 12, 13, 15, 17, 19, 21, 22 ]
                                ▲ (meio = 11) -> 10 < 11, descarta [12..22]

Restante: [ 1, 3, 5, 7, 8, 9, 10 ]
                     ▲ (meio = 7)  -> 10 > 7, descarta [1..5]

Restante: [ 8, 9, 10 ]
               ▲ (meio = 9)        -> 10 > 9, descarta [8]

Restante: [ 10 ] -> ENCONTRADO em apenas 4 comparações!

```

---

## 05. Aplicações Práticas: Fila Encadeada, Ordenação e Busca Binária

### 1. Fila Manual com Lista Simplesmente Encadeada

Manter dois ponteiros (`primeiro` e `ultimo`) garante inserção e atendimento em tempo constante **$O(1)$**. Sem `ultimo`, cada nova inserção exigiria percorrer a lista inteira até o fim, custando $O(n)$.

#### Código 27 — Nó da Fila Encadeada (`No.java`)

```java
public class No {
    // Conteúdo armazenado no nó (nome da pessoa na fila)
    public String elemento;
    // Ponteiro que aponta para o próximo nó da fila
    public No prox;
}

```

**Resposta esperada:**

```text
(Estrutura de nó sem main; utilizada pela classe Fila no Código 28.)

```

#### Código 28 — Classe `Fila` com `inserir`, `atender` e `listar` (`Fila.java`)

```java
public class Fila {
    // Ponteiro para o início da fila -> permite atender() em O(1)
    private No primeiro;
    // Ponteiro para o fim da fila -> permite inserir() em O(1)
    private No ultimo;

    // Insere um novo elemento no final da fila
    public void inserir(String elemento) {
        No novo = new No();
        novo.elemento = elemento;

        if (primeiro != null) {
            // Se a fila já tem elementos, encadeia o novo após o último atual
            ultimo.prox = novo;
            ultimo = novo;
        } else {
            // Se a fila está vazia, o novo nó é simultaneamente o primeiro e o último
            primeiro = novo;
            ultimo = novo;
        }
    }

    // Remove e retorna o primeiro elemento da fila (FIFO)
    public String atender() {
        if (primeiro != null) {
            String elemento = primeiro.elemento;
            primeiro = primeiro.prox; // o segundo elemento passa a ser o primeiro
            return elemento;
        } else {
            return null; // retorna null se a fila estiver vazia
        }
    }

    // Percorre e imprime todos os elementos da fila do início até null -> O(n)
    public void listar() {
        No aux = primeiro;
        while (aux != null) {
            System.out.println(aux.elemento);
            aux = aux.prox; // avança para o próximo nó
        }
    }
}

```

**Resposta esperada:**

```text
(Classe de estrutura de dados sem main; testada nos Códigos 29 e 30.)

```

#### Código 29 — Testando a `Fila` manual (`Principal.java`)

```java
public class Principal {

    public static void main(String[] args) {
        Fila fila = new Fila();

        // Insere quatro pessoas no fim da fila
        fila.inserir("Diogo");
        fila.inserir("Alexandre");
        fila.inserir("André");
        fila.inserir("Igor");

        // Atende quem chegou primeiro (Diogo) e lista os restantes
        System.out.println("Elemento Atendido: " + fila.atender());
        System.out.println("Pessoa na Fila: ");
        fila.listar();
    }

}

```

**Resposta esperada:**

```text
Elemento Atendido: Diogo
Pessoa na Fila: 
Alexandre
André
Igor

```

#### Código 30 — `Fila` com menu interativo no console (`Principal.java`)

```java
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Fila fila = new Fila();
        Scanner in = new Scanner(System.in);

        // Laço infinito controlado pela opção de saída (break)
        while (true) {
            System.out.println("Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair");
            String op = in.nextLine();

            if (op.equals("I")) {
                System.out.println("Digite o Nome da Pessoa");
                String nome = in.nextLine();
                fila.inserir(nome);
            } else if (op.equals("A")) {
                System.out.println("Próxima da Fila: " + fila.atender());
            } else if (op.equals("L")) {
                fila.listar();
            } else {
                // Encerra o laço para qualquer comando diferente de I, A ou L
                break;
            }
        }
        in.close();
    }

}

```

**Resposta esperada (inserindo Miguel, Andressa, João, atendendo dois, listando e saindo com `E`):**

```text
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
I
Digite o Nome da Pessoa
Miguel
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
I
Digite o Nome da Pessoa
Andressa
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
I
Digite o Nome da Pessoa
João
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
A
Próxima da Fila: Miguel
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
A
Próxima da Fila: Andressa
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
L
João
Digite: I Inserir, A Atender, L Listar Fila e Qualquer Outra Letra Sair
E

```

### 2. Implementações Completas de Ordenação ($O(n^2)$)

Todos os três algoritmos abaixo utilizam **dois laços de repetição aninhados** (um dentro do outro), resultando em complexidade **$O(n^2)$** no pior caso.

#### Código 31 — Classe `BubbleSort` (`BubbleSort.java`)

```java
package ordenacao;

public class BubbleSort {

    // Ordenação crescente comparando pares adjacentes
    public static void bubbleSortCrescente(int lista[]) {
        int tmp;
        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista.length - 1; j++) {
                if (lista[j] > lista[j + 1]) {
                    tmp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = tmp;
                }
            }
        }
    }

    // Ordenação decrescente comparando pares adjacentes
    public static void bubbleSortDecrescente(int lista[]) {
        int tmp;
        for (int i = 0; i < lista.length; i++) {
            for (int j = 0; j < lista.length - 1; j++) {
                if (lista[j] < lista[j + 1]) {
                    tmp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = tmp;
                }
            }
        }
    }
}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; executada no Código 34.)

```

#### Código 32 — Classe `InsertionSort` (`InsertionSort.java`)

```java
package ordenacao;

public class InsertionSort {

    // Ordenação crescente elegendo uma chave e deslocando maiores para a direita
    public static void insertionSortCrescente(int[] lista) {
        int i, j, chave;
        // Começa do índice 1 (segundo elemento)
        for (i = 1; i < lista.length; i++) {
            chave = lista[i];
            // Desloca à direita enquanto houver elementos maiores que a chave
            for (j = i - 1; (j >= 0) && (lista[j] > chave); j--) {
                lista[j + 1] = lista[j];
            }
            // Encaixa a chave na posição correta
            lista[j + 1] = chave;
        }
    }

    // Ordenação decrescente deslocando elementos menores para a direita
    public static void insertionSortDecrescente(int[] lista) {
        int i, j, chave;
        for (i = 1; i < lista.length; i++) {
            chave = lista[i];
            for (j = i - 1; (j >= 0) && (lista[j] < chave); j--) {
                lista[j + 1] = lista[j];
            }
            lista[j + 1] = chave;
        }
    }
}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; executada no Código 34.)

```

#### Código 33 — Classe `SelectionSort` (`SelectionSort.java`)

```java
package ordenacao;

public class SelectionSort {

    // Ordenação crescente buscando o índice do menor elemento a cada iteração
    public static void selectionSortCrescente(int[] lista) {
        int i, j, menor;
        for (i = 0; i < lista.length - 1; i++) {
            menor = i; // assume inicialmente que a posição atual tem o menor valor
            for (j = menor + 1; j < lista.length; j++) {
                if (lista[j] < lista[menor]) {
                    menor = j; // atualiza o índice do menor encontrado
                }
            }
            // Só realiza a troca se encontrou um elemento menor que o atual
            if (menor != i) {
                int tmp = lista[i];
                lista[i] = lista[menor];
                lista[menor] = tmp;
            }
        }
    }

    // Ordenação decrescente buscando o índice do maior elemento a cada iteração
    public static void selectionSortDecrescente(int[] lista) {
        int i, j, maior;
        for (i = 0; i < lista.length - 1; i++) {
            maior = i;
            for (j = maior + 1; j < lista.length; j++) {
                if (lista[j] > lista[maior]) {
                    maior = j;
                }
            }
            if (maior != i) {
                int tmp = lista[i];
                lista[i] = lista[maior];
                lista[maior] = tmp;
            }
        }
    }
}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; executada no Código 34.)

```

#### Código 34 — Testando os algoritmos com `for-each`, `for` e `while` (`Principal.java`)

```java
package ordenacao;

public class Principal {

    public static void main(String[] args) {
        int lista[] = {8, 2, 5, 10, 300};

        // Teste Bubble Sort (impresso com for-each)
        System.out.println("Bubble Sort Crescente");
        BubbleSort.bubbleSortCrescente(lista);
        for (int elemento : lista)
            System.out.print(elemento + " ");
        System.out.println();

        System.out.println("Bubble Sort Decrescente");
        BubbleSort.bubbleSortDecrescente(lista);
        for (int elemento : lista)
            System.out.print(elemento + " ");
        System.out.println();

        // Teste Insertion Sort (impresso com for tradicional)
        System.out.println("Insertion Sort Crescente");
        InsertionSort.insertionSortCrescente(lista);
        for (int i = 0; i < lista.length; i++)
            System.out.print(lista[i] + " ");
        System.out.println();

        System.out.println("Insertion Sort Decrescente");
        InsertionSort.insertionSortDecrescente(lista);
        for (int i = 0; i < lista.length; i++)
            System.out.print(lista[i] + " ");
        System.out.println();

        // Teste Selection Sort (impresso com while)
        System.out.println("Selection Sort Crescente");
        int i = 0;
        SelectionSort.selectionSortCrescente(lista);
        while (i < lista.length) {
            System.out.print(lista[i] + " ");
            i++;
        }
        System.out.println();

        System.out.println("Selection Sort Decrescente");
        SelectionSort.selectionSortDecrescente(lista);
        i = 0;
        while (i < lista.length) {
            System.out.print(lista[i] + " ");
            i++;
        }
    }

}

```

**Resposta esperada:**

```text
Bubble Sort Crescente
2 5 8 10 300 
Bubble Sort Decrescente
300 10 8 5 2 
Insertion Sort Crescente
2 5 8 10 300 
Insertion Sort Decrescente
300 10 8 5 2 
Selection Sort Crescente
2 5 8 10 300 
Selection Sort Decrescente
300 10 8 5 2 

```

### 3. Implementação Recursiva da Busca Binária

A busca binária recursiva retorna o **índice** onde o elemento está armazenado na lista ordenada ou **`-1`** caso ele não exista.

#### Código 35 — Classe `BuscaBinaria` (`BuscaBinaria.java`)

```java
package exemplo;

public class BuscaBinaria {

    // Método auxiliar que inicia a busca cobrindo toda a extensão do vetor (0 até length - 1)
    public static int preparabuscaBinaria(int[] lista, int elemento) {
        return buscaBinaria(lista, 0, lista.length - 1, elemento);
    }

    // Executa a busca binária recursivamente -> Complexidade O(log2 n)
    public static int buscaBinaria(int[] lista, int menor, int maior, int elemento) {
        // Calcula o índice central da sublista atual
        int indexMetade = (maior + menor) / 2;
        int elementoComp = lista[indexMetade];

        // Caso base 1: os limites se cruzaram -> elemento não existe na lista
        if (menor > maior)
            return -1;
        // Caso base 2: encontrou exatamente o elemento procurado
        else if (elementoComp == elemento)
            return indexMetade;
        // Caso geral 1: o meio é menor que o alvo -> busca somente na metade direita
        else if (elementoComp < elemento)
            return buscaBinaria(lista, indexMetade + 1, maior, elemento);
        // Caso geral 2: o meio é maior que o alvo -> busca somente na metade esquerda
        else
            return buscaBinaria(lista, menor, indexMetade - 1, elemento);
    }
}

```

**Resposta esperada:**

```text
(Classe utilitária sem main; executada no Código 36.)

```

#### Código 36 — Ordenando com `Arrays.sort` e executando a Busca Binária (`Principal.java`)

```java
package exemplo;

import java.util.Arrays;

public class Principal {

    public static void main(String[] args) {
        // Vetor inicial fora de ordem com 22 inteiros
        int[] lista = {1000, 10, 21, 50, 22, 23, 80, 45, 54, 67, 2,
                       3, 4, 79, 84, 91, 8, 105, 113, 125, 131, 141};

        // Pré-requisito obrigatório: ordena o vetor em ordem crescente antes da busca binária
        Arrays.sort(lista);

        // Exibe os índices encontrados para os valores 91 e 125 no vetor já ordenado
        System.out.println(BuscaBinaria.preparabuscaBinaria(lista, 91));
        System.out.println(BuscaBinaria.preparabuscaBinaria(lista, 125));
    }

}

```

**Resposta esperada:**

```text
15
18

```

---

Escolher entre `ArrayList` e `LinkedList`, decidir se um problema pede Fila, Pilha ou Lista, avaliar o custo de ordenar antes de buscar e pesar a elegância da recursão contra a eficiência da iteração são habilidades decisivas em ADS — pois programar bem não é apenas fazer o código rodar, mas selecionar a estrutura certa para cada cenário com o menor consumo de tempo e memória.