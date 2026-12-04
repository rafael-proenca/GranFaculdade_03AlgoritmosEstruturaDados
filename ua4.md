# Árvore Binária e Árvore AVL — Guia Integrado de Estudo (UA4 — Aulas 01 a 05)

> **Tempo estimado de leitura:** ~27 minutos
> **Escopo:** Consolidação sequencial das Apostilas 01 a 05 da unidade **UA4 - Árvores** (Fundamentos de Árvores, Árvore Binária de Busca, Implementação e Percursos em Java, Árvore AVL e Rotações, e Aplicações Práticas com Coleções e AVL).

---

## 01. Árvores

### O Que É uma Árvore e Sua Relação com Grafos

Uma **árvore** é uma estrutura de dados hierárquica composta por **nós** organizados em níveis a partir de um ponto de origem chamado **nó raiz**. Ela é amplamente adotada em sistemas de busca, indexação e classificação porque, quando bem estruturada, reduz drasticamente o tempo necessário para localizar dados.

Do ponto de vista formal, toda árvore é um tipo especial de grafo que reúne cinco propriedades simultâneas:

* É sempre um grafo **conexo** (existe pelo menos um caminho entre quaisquer dois vértices);
* É sempre **acíclica** (não possui nenhum ciclo);
* O número de vértices ($V$) é igual ao número de arestas ($E$) mais um: **$V = E + 1$**;
* **Toda aresta é uma ponte**, pois a remoção de qualquer ligação desconecta a estrutura;
* A nomenclatura entre nós segue a mesma lógica de uma **árvore genealógica**.
* **Exemplo prático:** O sistema de pastas e arquivos de um computador — a pasta raiz (`/` ou `C:\`) ramifica-se em subpastas sem criar atalhos circulares fechados.

### Classificação pela Quantidade Máxima de Filhos

| Tipo de Árvore | Limite de Filhos por Nó | Organização dos Filhos |
| --- | --- | --- |
| **Árvore Binária** | Até 2 | Filho esquerdo e filho direito |
| **Árvore Ternária** | Até 3 | Filho esquerdo, filho do meio e filho direito |
| **Árvore N-ária** | Até $N$ | Múltiplas ramificações conforme o limite $N$ |

### Classificação dos Nós, Níveis e Altura

Uma árvore sem nenhum nó é chamada de **árvore vazia**. A partir de um único nó, sempre existirá um **nó raiz** (que não possui ancestrais e tem todos os outros nós como descendentes).

```text
Nível 0 ──────────────►          ( A )                 <- Raiz
                                /     \
Nível 1 ──────────────►     ( B )     ( C )
                            /   \     /   \
Nível 2 ──────────────►   (D)   (G) (J)   (M)
                          / \   / \ / \   / \
Nível 3 ──────────────► (E)(F)(H)(I)(L)(K)(N)(O)       <- Nós Folhas

```

Usando a árvore ilustrativa acima como referência:

* **Raiz:** nó `A` (sempre no **nível 0**). Todos os demais nós são seus descendentes.
* **Nós folhas:** `E, F, H, I, L, K, N, O` (nós terminais que não possuem filhos).
* **Irmãos:** `E` e `F` (compartilham o mesmo pai, `D`).
* **Pai, Avô, Ancestrais e Tio:** `M` é pai de `N` e `O`; `B` é avô de `E`; `D` tem como ancestrais `B` e `A`; `J` é tio de `N` e `O` (irmão do pai `M`).
* **Altura da árvore:** corresponde ao **maior nível** existente. A árvore acima possui 4 níveis (0, 1, 2 e 3), logo sua **altura é 3**.

### Classificações de Árvores Binárias

Em uma árvore binária, cada nó possui 0, 1 ou no máximo 2 filhos (subárvore esquerda e subárvore direita). Ela pode ser enquadrada em três categorias clássicas:

| Classificação | Regra Estrutural | Relação entre Categorias |
| --- | --- | --- |
| **Estritamente Binária** | Todo nó possui **0 ou 2 filhos** (nunca apenas 1 filho) | Pode não ser completa nem cheia |
| **Binária Completa** | Todos os níveis estão totalmente preenchidos (2 filhos por nó), exceto possivelmente o penúltimo e o último nível (folhas) | Pode não ser cheia nem estritamente binária |
| **Binária Cheia** | Todos os nós internos possuem 2 filhos e todas as folhas estão concentradas exclusivamente no último nível | **Toda árvore cheia é completa e estritamente binária** |

```text
  Estritamente Binária         Binária Completa              Binária Cheia
          (A)                        (A)                          (A)
         /   \                      /   \                        /   \
       (B)   (C)                  (B)   (C)                    (B)   (C)
      /   \                      /   \  /                     /   \ /   \
    (D)   (E)                  (D) (E)(F)                   (D) (E)(F) (G)

```

### Fórmulas para o Número de Nós em Árvores Binárias

Para uma árvore binária de altura (maior nível) $n$:

| Métrica | Fórmula | Exemplo com Altura $n = 3$ (4 níveis) |
| --- | --- | --- |
| **Máximo de nós no nível $n$** | $2^n$ | Nível 0: $2^0 = 1$; Nível 1: $2^1 = 2$; Nível 2: $2^2 = 4$; Nível 3: $2^3 = 8$ |
| **Número mínimo de nós até o nível $n$** | $n + 1$ | $3 + 1 = 4$ nós (um nó por nível, em cadeia linear) |
| **Número máximo de nós até o nível $n$** | $2^{n+1} - 1$ | $2^{3+1} - 1 = 16 - 1 = 15$ nós (árvore binária cheia) |

---

## 02. Árvore Binária de Busca (ABB / BST)

### Definição e Propriedade Fundamental

Uma **Árvore Binária de Busca (ABB)** — do inglês *Binary Search Tree (BST)* — é uma árvore binária que obedece a uma regra rígida de ordenação para cada nó:

* Todos os nós da **subárvore esquerda** possuem valores **menores** do que o nó raiz/pai;
* Todos os nós da **subárvore direita** possuem valores **maiores** do que o nó raiz/pai.

Essa organização faz com que, na maioria dos cenários práticos, localizar um dado seja significativamente mais rápido do que percorrer uma lista sequencial.

### Operação de Inserção

Toda inserção percorre a árvore a partir da raiz, comparando o novo valor com o nó atual e descendo à esquerda (se menor) ou à direita (se maior) até encontrar uma posição livre.

**Simulação passo a passo (inserindo `10, 20, 5, 100` e depois `2, 4, 6, 8, 50`):**

1. **Árvore vazia → insere `10`:** torna-se a raiz.
2. **Insere `20`:** $20 > 10$ e direita livre → entra à direita de `10`.
3. **Insere `5`:** $5 < 10$ e esquerda livre → entra à esquerda de `10`.
4. **Insere `100`:** $100 > 10$ (ocupado por `20`) → $100 > 20$ (direita livre) → entra à direita de `20`.
5. **Insere `2, 4, 6, 8, 50`:** cada valor segue as mesmas comparações até encontrar seu espaço vazio:

```text
                    ( 10 )
                   /      \
               ( 5 )      ( 20 )
              /     \          \
           ( 2 )   ( 6 )      ( 100 )
              \        \       /
             ( 4 )    ( 8 ) ( 50 )

```

### Operação de Remoção (Os 3 Casos)

Ao remover um nó de uma ABB, a propriedade de ordenação precisa continuar intacta. A estratégia depende da quantidade de filhos do nó removido:

| Caso | Situação do Nó Removido | Estratégia Aplicada | Exemplo na Árvore Acima |
| --- | --- | --- | --- |
| **a)** | **Nó Folha** (0 filhos) | Remove diretamente o nó sem reorganizar outros ponteiros | Remover `50`: basta desconectá-lo da esquerda de `100` |
| **b)** | **Nó com 1 filho** | O único filho sobe e assume o lugar do pai | Remover `20`: o nó `100` sobe para ocupar a direita de `10` |
| **c)** | **Nó com 2 filhos** | Substitui o nó pelo **maior elemento da subárvore esquerda** (antecessor) ou pelo **menor elemento da subárvore direita** (sucessor) | Remover a raiz `10`: o maior nó da esquerda sobe para seu lugar (como `8`, ou `6` caso `8` não esteja presente), mantendo esquerda menor e direita maior |

### Análise de Complexidade da ABB vs. Busca Binária

Um erro muito comum em provas e entrevistas de TI é presumir que a busca em uma ABB sempre custa $O(\log_2 n)$. Veja a diferença real:

* **Busca Binária (em lista ordenada):** elimina exatamente metade dos elementos a cada iteração → complexidade garantida de **$O(\log_2 n)$**. (Se a lista não estiver ordenada, recorre-se à busca sequencial em $O(n)$.)
* **Árvore Binária de Busca (ABB):** no **pior caso**, a complexidade também é **$O(n)$**!

**Por que a ABB pode degradar para $O(n)$?**

Porque ela não se reorganiza automaticamente para garantir altura mínima. Se você inserir dados já ordenados — por exemplo, `1, 2, 3, 4, 5, 6, 7, 8, 9` —, cada valor será maior que o anterior e entrará sempre à direita, transformando a árvore em uma **lista linear**:

```text
  (1) ──▶ (2) ──▶ (3) ──▶ (4) ──▶ (5) ──▶ (6) ──▶ (7) ──▶ (8) ──▶ (9)

```

Nesse cenário degenerado, buscar o elemento `9` obriga o algoritmo a visitar todos os $n$ nós, resultando em desempenho **$O(n)$**.

---

## 03. Programando Árvores Binárias de Busca em Java

> *Nota sobre os códigos das Aulas 03 e 05:* Como os exemplos de código constam originalmente como imagens nos PDFs da pasta, as implementações abaixo foram reconstruídas fielmente seguindo todas as classes, atributos, nomes de métodos, regras de inserção/balanceamento e saídas descritas nas apostilas.

### Estrutura do Nó e da Classe Árvore

Para codificar uma ABB em Java, começamos criando a classe `No` (com valor e referências para `esq` e `dir`) e depois a classe `Arvore` (que guarda a `raiz`, implementa o método recursivo `inserir` e os três percursos clássicos).

#### Código 1 — Classe `No` (`No.java`)

```java
public class No {
    // Valor inteiro armazenado no nó
    int valor;
    // Ponteiros para a subárvore esquerda (valores menores) e direita (valores maiores)
    No esq;
    No dir;

    // Construtor: inicializa o nó atribuindo o valor recebido
    public No(int valor) {
        this.valor = valor;
        this.esq = null;
        this.dir = null;
    }
}

```

**Resposta esperada:**

```text
(Classe estrutural sem método main; instanciada internamente pela classe Arvore.)

```

### Percursos em Árvores Binárias

Percorrer uma árvore significa visitar todos os seus nós de forma sistemática. A diferença entre os três percursos clássicos está **no momento em que a raiz é visitada (impressa)**:

| Percurso | Ordem de Execução | Característica Principal |
| --- | --- | --- |
| **Pré-Ordem** | **1. Raiz** → 2. Esquerda → 3. Direita | Útil para clonar ou salvar a estrutura exata da árvore |
| **Ordem Simétrica (Em-Ordem)** | 1. Esquerda → **2. Raiz** → 3. Direita | Em uma ABB, imprime todos os elementos em **ordem crescente** |
| **Pós-Ordem** | 1. Esquerda → 2. Direita → **3. Raiz** | Visita os filhos antes do pai; útil para desalocar/remover árvores |

#### Código 2 — Classe `Arvore` com inserção recursiva e os 3 percursos (`Arvore.java`)

```java
public class Arvore {
    // Nó raiz: ponto de partida de todas as operações na árvore
    No raiz;

    // Construtor: cria a árvore definindo o primeiro valor como raiz
    public Arvore(int valor) {
        this.raiz = new No(valor);
    }

    // Retorna o valor armazenado no nó raiz
    public int impRaiz() {
        return raiz.valor;
    }

    // Inserção recursiva: busca um espaço vazio respeitando a regra da ABB
    public void inserir(No r, int valor) {
        // Se o valor for menor que o nó atual, tenta inserir na subárvore esquerda
        if (valor < r.valor) {
            if (r.esq != null) {
                // Esquerda ocupada: desce recursivamente para a subárvore esquerda
                inserir(r.esq, valor);
            } else {
                // Espaço vazio encontrado: cria o novo nó à esquerda
                r.esq = new No(valor);
            }
        // Caso o valor seja maior ou igual ao nó atual, tenta inserir na direita
        } else {
            if (r.dir != null) {
                // Direita ocupada: desce recursivamente para a subárvore direita
                inserir(r.dir, valor);
            } else {
                // Espaço vazio encontrado: cria o novo nó à direita
                r.dir = new No(valor);
            }
        }
    }

    // Percurso em Pré-Ordem: Raiz -> Esquerda -> Direita
    public void preOrdem(No r) {
        if (r != null) {
            System.out.print(r.valor + " "); // 1. Visita a raiz
            preOrdem(r.esq);                 // 2. Percorre a esquerda
            preOrdem(r.dir);                 // 3. Percorre a direita
        }
    }

    // Percurso em Ordem Simétrica: Esquerda -> Raiz -> Direita
    public void ordemSimetrica(No r) {
        if (r != null) {
            ordemSimetrica(r.esq);           // 1. Percorre a esquerda
            System.out.print(r.valor + " "); // 2. Visita a raiz
            ordemSimetrica(r.dir);           // 3. Percorre a direita
        }
    }

    // Percurso em Pós-Ordem: Esquerda -> Direita -> Raiz
    public void posOrdem(No r) {
        if (r != null) {
            posOrdem(r.esq);                 // 1. Percorre a esquerda
            posOrdem(r.dir);                 // 2. Percorre a direita
            System.out.print(r.valor + " "); // 3. Visita a raiz
        }
    }
}

```

**Resposta esperada:**

```text
(Classe de estrutura de dados sem método main; testada na classe Principal a seguir.)

```

#### Código 3 — Testando a ABB e os percursos (`Principal.java`)

Inserindo `37` como raiz e em seguida `10, 8, 15, 3, 12, 20`, a árvore montada em memória tem o seguinte formato:

```text
                ( 37 )
                /
            ( 10 )
           /      \
        ( 8 )    ( 15 )
        /        /    \
     ( 3 )    ( 12 ) ( 20 )

```

```java
public class Principal {

    public static void main(String[] args) {
        // Cria a árvore definindo 37 como nó raiz
        Arvore arvore = new Arvore(37);

        // Insere os demais elementos a partir da raiz
        arvore.inserir(arvore.raiz, 10);
        arvore.inserir(arvore.raiz, 8);
        arvore.inserir(arvore.raiz, 15);
        arvore.inserir(arvore.raiz, 3);
        arvore.inserir(arvore.raiz, 12);
        arvore.inserir(arvore.raiz, 20);

        // Exibe a raiz e compara a saída dos três tipos de percurso
        System.out.println("Raiz: " + arvore.impRaiz());

        System.out.print("Pré-Ordem: ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Ordem Simétrica: ");
        arvore.ordemSimetrica(arvore.raiz);
        System.out.println();

        System.out.print("Pós-Ordem: ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();
    }

}

```

**Resposta esperada:**

```text
Raiz: 37
Pré-Ordem: 37 10 8 3 15 12 20 
Ordem Simétrica: 3 8 10 12 15 20 37 
Pós-Ordem: 3 8 12 20 15 10 37 

```

---

## 04. Árvore AVL

### Conceito e Garantia de Complexidade $O(\log_2 n)$

A **Árvore AVL** (batizada com as iniciais de seus criadores, **Adelson-Velsky e Landis**) resolve o ponto fraco da ABB tradicional: ela é uma **árvore binária de busca autobalanceada** que mantém sempre **altura mínima** por meio de **rotações** aplicadas durante inserções e remoções.

Por manter a árvore equilibrada, cada comparação elimina metade dos candidatos restantes:

* 1ª interação (nível 0): restam **50%** dos elementos;
* 2ª interação (nível 1): restam **25%** dos elementos;
* 3ª interação (nível 2): restam **12,5%** dos elementos; e assim sucessivamente.

Como o espaço de busca cai por potências de 2 (redução exponencial), o tempo de busca no **pior caso** passa a ser garantido em **$O(\log_2 n)$**. Por exemplo, ao buscar `7` em uma AVL com raiz `10`, basta percorrer `10 (nível 0) → 5 (nível 1) → 8 (nível 2) → 7 (nível 3)`.

### Critério de Balanceamento e as 4 Situações de Rotação

A AVL exige que, em qualquer nó, a diferença de altura entre a subárvore esquerda e a subárvore direita — chamada de **Fator de Balanceamento (FB)** — seja no máximo **1** ($\vert{}\text{FB}\vert{} \le 1$). Quando a diferença supera 1, aplica-se uma das **4 rotações clássicas**:

| Situação | Padrão de Desbalanceamento | Rotação Aplicada |
| --- | --- | --- |
| **1** | **Esquerda–Esquerda (LL):** cadeia pendendo à esquerda (`A → esq B → esq C`) | **Rotação Simples à Direita** (`B` sobe como raiz) |
| **2** | **Direita–Direita (RR):** cadeia pendendo à direita (`A → dir B → dir C`) | **Rotação Simples à Esquerda** (`B` sobe como raiz) |
| **3** | **Esquerda–Direita (LR):** "joelho" à esquerda (`A → esq B → dir C`) | **Rotação Dupla à Direita** (esquerda em `B`, depois direita em `A`; `C` sobe) |
| **4** | **Direita–Esquerda (RL):** "joelho" à direita (`A → dir B → esq C`) | **Rotação Dupla à Esquerda** (direita em `B`, depois esquerda em `A`; `C` sobe) |

```text
Situação 1 (LL -> Rot. Dir)   Situação 2 (RR -> Rot. Esq)   Situação 3 (LR)      Situação 4 (RL)
      (A)                           (A)                          (A)                  (A)
      /                               \                          /                      \
    (B)       ==>   (B)               (B)      ==>   (B)       (B)    ==>  (C)          (B)   ==>  (C)
    /               / \                 \            / \         \         / \          /          / \
  (C)             (C) (A)               (C)        (A) (C)       (C)     (B) (A)      (C)        (A) (B)

```

### Simulação Passo a Passo na AVL

**Inserções sequenciais (`10, 8, 7, 13, 11, 12, 20, 22, 21, 100`):**

| Passo | Inserção | Reação da Árvore AVL |
| --- | --- | --- |
| **1–2** | `10`, `8` | `10` vira raiz; `8` entra à esquerda. Balanceada. |
| **3** | `7` | Desbalanceia (`10 → 8 → 7`, caso LL) → **rotação simples à direita**: `8` assume a raiz (`7` à esq, `10` à dir). |
| **4** | `13` | Entra à direita de `10`. Continua balanceada. |
| **5** | `11` | Entra à esquerda de `13`. Subárvore de `10` desbalanceia (`10 → 13 → 11`, caso RL) → **rotação dupla**: `11` sobe com `10` e `13` como filhos. |
| **6** | `12` | Entra à esquerda de `13`. Raiz `8` desbalanceia → **rotação altera inclusive a raiz**: `11` vira a nova raiz global! |
| **7–8** | `20`, `22` | Entram à direita de `13` e de `20`. Árvore permanece balanceada. |
| **9** | `21` | Entra à esquerda de `22`. Subárvore de `20` desbalanceia (`20 → 22 → 21`) → **rotação dupla**: `21` sobe com `20` e `22`. |
| **10** | `100` | Entra à direita de `22`. Subárvore de `13` desbalanceia → **rotação simples à esquerda**: `21` sobe como filho direito de `11`. |

Árvore AVL balanceada resultante após o Passo 10 (com a altura `auxCont` indicada entre colchetes):

```text
                       ( 11 )[4]
                     /           \
               ( 8 )[2]         ( 21 )[3]
               /     \          /       \
          ( 7 )[1] (10)[1]  (13)[2]    (22)[2]
                            /     \         \
                        (12)[1] (20)[1]   (100)[1]

```

**Remoções sequenciais na AVL (partindo da árvore acima):**
A remoção segue os mesmos três critérios da ABB, mas verifica o balanceamento após cada exclusão:

1. **Remove `100`:** é folha; sua saída não desbalanceia a árvore.
2. **Remove `22`:** sua saída deixa o nó `21` com subárvore esquerda de altura 2 e direita vazia (diferença 2) → exige **rotação** para rebalancear (`13` sobe com `12` à esq e `21` à dir).
3. **Remove `20`:** é folha; não gera desbalanceamento.
4. **Remove `11` (raiz):** não desbalanceia; como possui dois filhos, o **maior nó da subárvore esquerda (`10`)** sobe para assumir o lugar da raiz.

> **Custo vs. Benefício:** Embora a AVL garanta buscas rápidas em $O(\log_2 n)$, as rotações adicionam custo de processamento nas inserções e remoções. Em sistemas com **muitas buscas e poucas alterações**, a AVL brilha; já em cenários de escrita frenética sem buscas constantes, outras estruturas podem ser mais adequadas.

---

## 05. Aplicações Práticas em Java

### 1. Coleções Ordenadas: `LinkedList` + `Collections.sort`, `TreeSet` e `Comparable`

Escolher a coleção certa impacta diretamente o desempenho:

* **`LinkedList` / `ArrayList` (não ordenada):** permite inserções rápidas em $O(1)$ e ordenação posterior sob demanda com `Collections.sort()`.
* **`TreeSet`:** estrutura de conjunto baseada em árvore que mantém os itens **automaticamente ordenados durante a inserção** (com custo adicional por inserção e sem elementos duplicados).
* **Interface `Comparable`:** o Java sabe ordenar nativamente tipos conhecidos (`String`, `Integer`). Para ordenar objetos de classes personalizadas (como `Pessoa`), é preciso "ensinar" o critério de comparação implementando `Comparable<T>` e o método `compareTo()`, que retorna `1` (maior), `-1` (menor) ou `0` (igual).

#### Código 4 — Inserindo em `LinkedList` e ordenando com `Collections.sort` (`ListaOrdenada.java`)

```java
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class ListaOrdenada {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LinkedList<String> lista = new LinkedList<String>();

        // Lê elementos até que o usuário digite "sair"
        while (true) {
            System.out.println("Digite um elemento (ou 'sair' para finalizar):");
            String item = in.nextLine();
            if (item.equalsIgnoreCase("sair")) {
                break;
            }
            lista.add(item); // inserção rápida em lista não ordenada
        }

        // Ordena todos os elementos coletados em ordem alfabética
        Collections.sort(lista);

        // Imprime a lista já ordenada
        System.out.println("Lista ordenada:");
        for (String elemento : lista) {
            System.out.println(elemento);
        }
        in.close();
    }

}

```

**Resposta esperada (digitando `Miguel`, `Ana`, `Carlos`, `sair`):**

```text
Digite um elemento (ou 'sair' para finalizar):
Miguel
Digite um elemento (ou 'sair' para finalizar):
Ana
Digite um elemento (ou 'sair' para finalizar):
Carlos
Digite um elemento (ou 'sair' para finalizar):
sair
Lista ordenada:
Ana
Carlos
Miguel

```

#### Código 5 — Inserção já ordenada com `TreeSet` (`ExemploTreeSet.java`)

```java
import java.util.Scanner;
import java.util.TreeSet;

public class ExemploTreeSet {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // TreeSet mantém os elementos automaticamente ordenados a cada inserção
        TreeSet<String> conjunto = new TreeSet<String>();

        while (true) {
            System.out.println("Digite um elemento (ou 'sair' para finalizar):");
            String item = in.nextLine();
            if (item.equalsIgnoreCase("sair")) {
                break;
            }
            conjunto.add(item); // já posiciona na ordem correta (com custo logarítmico)
        }

        // Não precisa chamar Collections.sort(): o percurso já sai ordenado
        System.out.println("TreeSet ordenado automaticamente:");
        for (String elemento : conjunto) {
            System.out.println(elemento);
        }
        in.close();
    }

}

```

**Resposta esperada (digitando `Miguel`, `Ana`, `Carlos`, `sair`):**

```text
Digite um elemento (ou 'sair' para finalizar):
Miguel
Digite um elemento (ou 'sair' para finalizar):
Ana
Digite um elemento (ou 'sair' para finalizar):
Carlos
Digite um elemento (ou 'sair' para finalizar):
sair
TreeSet ordenado automaticamente:
Ana
Carlos
Miguel

```

#### Código 6 — Ensinando o Java a ordenar objetos com `Comparable` (`Pessoa.java`)

```java
// Implementa Comparable<Pessoa> para definir o critério natural de ordenação da classe
public class Pessoa implements Comparable<Pessoa> {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    // Define que objetos Pessoa serão ordenados pela idade (crescente)
    @Override
    public int compareTo(Pessoa outra) {
        if (this.idade > outra.idade) {
            return 1;  // este objeto é maior
        } else if (this.idade < outra.idade) {
            return -1; // este objeto é menor
        } else {
            return 0;  // idades iguais
        }
    }

    @Override
    public String toString() {
        return "Pessoa [nome=" + nome + ", idade=" + idade + "]";
    }
}

```

**Resposta esperada:**

```text
(Classe modelo sem método main; testada na classe PrincipalPessoaComparable abaixo.)

```

#### Código 7 — Ordenando lista de `Pessoa` por idade (`PrincipalPessoaComparable.java`)

```java
import java.util.Collections;
import java.util.LinkedList;

public class PrincipalPessoaComparable {

    public static void main(String[] args) {
        LinkedList<Pessoa> lista = new LinkedList<Pessoa>();

        // Insere pessoas fora de ordem de idade
        lista.add(new Pessoa("Igor", 30));
        lista.add(new Pessoa("Diogo", 23));
        lista.add(new Pessoa("André", 34));
        lista.add(new Pessoa("Alexandre", 25));

        // Agora Collections.sort sabe ordenar usando o método compareTo() de Pessoa
        Collections.sort(lista);

        for (Pessoa p : lista) {
            System.out.println(p);
        }
    }

}

```

**Resposta esperada:**

```text
Pessoa [nome=Diogo, idade=23]
Pessoa [nome=Alexandre, idade=25]
Pessoa [nome=Igor, idade=30]
Pessoa [nome=André, idade=34]

```

### 2. Percursos para Ordenação e Impressão Exclusiva de Nós Folhas

Usando a árvore binária de busca da Aula 03 (`No` e `Arvore`), podemos aproveitar o percurso em **ordem simétrica** para exibir todos os dados ordenados e criar uma variação específica para filtrar apenas os **nós folhas** (aqueles em que `esq == null` e `dir == null`).

#### Código 8 — Método `imprimeFolhas` e classe de teste (`PrincipalFolhas.java`)

```java
public class PrincipalFolhas {

    // Percorre a árvore e imprime exclusivamente os nós que não possuem filhos (folhas)
    public static void imprimeFolhas(No r) {
        if (r != null) {
            // Verifica se ambos os ponteiros são nulos (condição de nó folha)
            if (r.esq == null && r.dir == null) {
                System.out.println(r.valor);
            }
            // Continua verificando nas subárvores esquerda e direita
            imprimeFolhas(r.esq);
            imprimeFolhas(r.dir);
        }
    }

    public static void main(String[] args) {
        // Monta a mesma ABB da Aula 03 (raiz 37 e nós 10, 8, 15, 3, 12, 20)
        Arvore arvore = new Arvore(37);
        arvore.inserir(arvore.raiz, 10);
        arvore.inserir(arvore.raiz, 8);
        arvore.inserir(arvore.raiz, 15);
        arvore.inserir(arvore.raiz, 3);
        arvore.inserir(arvore.raiz, 12);
        arvore.inserir(arvore.raiz, 20);

        System.out.println("Ordem Simétrica (elementos ordenados):");
        arvore.ordemSimetrica(arvore.raiz);
        System.out.println();

        System.out.println("Apenas os nós folhas:");
        imprimeFolhas(arvore.raiz);
    }

}

```

**Resposta esperada:**

```text
Ordem Simétrica (elementos ordenados):
3 8 10 12 15 20 37 
Apenas os nós folhas:
3
12
20

```

### 3. Implementação Completa da Árvore AVL em Java

Na implementação da AVL, cada nó carrega um contador auxiliar (`auxCont`) que representa sua altura na árvore (`1` para folhas; maior número para a raiz). Os sete métodos essenciais da classe `ArvoreAVL` orquestram o balanceamento automático:

| Método | Responsabilidade |
| --- | --- |
| `getAuxCont` | Obtém o contador auxiliar (altura) de um nó (`0` se for nulo) |
| `getFatorBalanceamento` | Calcula a diferença entre as subárvores esquerda e direita; se $\vert{}FB\vert{} > 1$, dispara rotações |
| `atualizarauxCont` | Recalcula a altura do nó com base na maior altura entre seus dois filhos |
| `rotacaodir` | Executa a rotação para a direita |
| `rotacaoesq` | Executa a rotação para a esquerda |
| `inserir` | Insere recursivamente e aciona as rotações simples ou duplas necessárias |
| `imprime` | Imprime os valores e respectivos contadores auxiliares em ordem simétrica |

#### Código 9 — Estrutura do nó AVL (`NoAVL.java`)

```java
public class NoAVL {
    int valor;      // valor armazenado
    NoAVL esq;      // ponteiro para subárvore esquerda
    NoAVL dir;      // ponteiro para subárvore direita
    int auxCont;    // contador auxiliar (altura do nó) usado no cálculo de balanceamento

    public NoAVL(int valor) {
        this.valor = valor;
        this.auxCont = 1; // todo nó recém-inserido nasce como folha (altura 1)
    }
}

```

**Resposta esperada:**

```text
(Classe estrutural sem método main; usada pela classe ArvoreAVL.)

```

#### Código 10 — Classe `ArvoreAVL` com balanceamento automático (`ArvoreAVL.java`)

```java
public class ArvoreAVL {
    NoAVL raiz;

    // Retorna o contador auxiliar (altura) do nó, ou 0 se o nó for nulo
    public int getAuxCont(NoAVL no) {
        if (no == null) {
            return 0;
        }
        return no.auxCont;
    }

    // Calcula o fator de balanceamento: altura da esquerda menos altura da direita
    public int getFatorBalanceamento(NoAVL no) {
        if (no == null) {
            return 0;
        }
        return getAuxCont(no.esq) - getAuxCont(no.dir);
    }

    // Atualiza o auxCont do nó para 1 + a maior altura entre seus filhos
    public void atualizarauxCont(NoAVL no) {
        no.auxCont = 1 + Math.max(getAuxCont(no.esq), getAuxCont(no.dir));
    }

    // Rotação simples à direita
    public NoAVL rotacaodir(NoAVL y) {
        NoAVL x = y.esq;
        NoAVL t2 = x.dir;

        // Realiza a rotação
        x.dir = y;
        y.esq = t2;

        // Atualiza as alturas na ordem correta (primeiro o nó que desceu, depois o que subiu)
        atualizarauxCont(y);
        atualizarauxCont(x);

        return x; // nova raiz da subárvore
    }

    // Rotação simples à esquerda
    public NoAVL rotacaoesq(NoAVL x) {
        NoAVL y = x.dir;
        NoAVL t2 = y.esq;

        // Realiza a rotação
        y.esq = x;
        x.dir = t2;

        // Atualiza as alturas
        atualizarauxCont(x);
        atualizarauxCont(y);

        return y; // nova raiz da subárvore
    }

    // Insere um valor mantendo a árvore AVL sempre balanceada
    public NoAVL inserir(NoAVL no, int valor) {
        // 1. Inserção padrão de Árvore Binária de Busca
        if (no == null) {
            return new NoAVL(valor);
        }
        if (valor < no.valor) {
            no.esq = inserir(no.esq, valor);
        } else if (valor > no.valor) {
            no.dir = inserir(no.dir, valor);
        } else {
            return no; // evita valores duplicados
        }

        // 2. Atualiza a altura do nó ancestral
        atualizarauxCont(no);

        // 3. Verifica o fator de balanceamento para decidir se há necessidade de rotação
        int fb = getFatorBalanceamento(no);

        // Caso Esquerda-Esquerda (LL): rotação simples à direita
        if (fb > 1 && valor < no.esq.valor) {
            return rotacaodir(no);
        }
        // Caso Direita-Direita (RR): rotação simples à esquerda
        if (fb < -1 && valor > no.dir.valor) {
            return rotacaoesq(no);
        }
        // Caso Esquerda-Direita (LR): rotação dupla à direita
        if (fb > 1 && valor > no.esq.valor) {
            no.esq = rotacaoesq(no.esq);
            return rotacaodir(no);
        }
        // Caso Direita-Esquerda (RL): rotação dupla à esquerda
        if (fb < -1 && valor < no.dir.valor) {
            no.dir = rotacaodir(no.dir);
            return rotacaoesq(no);
        }

        return no; // retorna o nó já balanceado
    }

    // Imprime os elementos e seus contadores auxiliares em ordem simétrica
    public void imprime(NoAVL no) {
        if (no != null) {
            imprime(no.esq);
            System.out.println("Valor: " + no.valor + " | auxCont: " + no.auxCont);
            imprime(no.dir);
        }
    }
}

```

**Resposta esperada:**

```text
(Classe de estrutura de dados sem método main; executada em PrincipalAVL abaixo.)

```

#### Código 11 — Testando a `ArvoreAVL` com a sequência do simulador (`PrincipalAVL.java`)

```java
public class PrincipalAVL {

    public static void main(String[] args) {
        ArvoreAVL avl = new ArvoreAVL();

        // Insere exatamente a mesma sequência de 10 valores simulados na Aula 04
        int[] valores = {10, 8, 7, 13, 11, 12, 20, 22, 21, 100};
        for (int v : valores) {
            avl.raiz = avl.inserir(avl.raiz, v);
        }

        // Imprime em ordem simétrica mostrando o valor e o contador auxiliar (altura)
        // Folhas aparecem com auxCont = 1; a raiz (11) aparece com o maior contador (4)
        avl.imprime(avl.raiz);
    }

}

```

**Resposta esperada:**

```text
Valor: 7 | auxCont: 1
Valor: 8 | auxCont: 2
Valor: 10 | auxCont: 1
Valor: 11 | auxCont: 4
Valor: 12 | auxCont: 1
Valor: 13 | auxCont: 2
Valor: 20 | auxCont: 1
Valor: 21 | auxCont: 3
Valor: 22 | auxCont: 2
Valor: 100 | auxCont: 1

```

---

Dominar árvores — desde as propriedades matemáticas que as ligam aos grafos, passando pela elegância dos percursos recursivos na ABB, até o autobalanceamento da AVL e o uso consciente de coleções Java como `LinkedList`, `TreeSet` e `Comparable` — permite escolher estruturas que equilibram velocidade de busca e custo de manutenção, entregando soluções eficientes e bem pensadas para problemas reais em ADS.