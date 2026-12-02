# Listas de Exercícios - POO em Java

Repositório criado para organizar as resoluções das listas de Programação Orientada a Objetos (UFT).

## Estrutura
* **L1-Encapsulamento:** Exercícios sobre classes, atributos privados, getters/setters e construtores.
* **L2-Heranca:** Exercícios sobre `extends`, `super` e sobrescrita de métodos (`@Override`).
* **L3-Polimorfismo:** Exercícios sobre classes abstratas, sobrecarga e referências polimórficas.

## Guia Rápido de Sintaxe Java (Consulta)

### 1. Manipulação de Strings (`String`)
* **Comparar conteúdo (nunca use `==`):**
  * `s1.equals(s2)` -> retorna `true` se forem exatamente iguais (diferencia maiúsculas/minúsculas).
  * `s1.equalsIgnoreCase(s2)` -> compara ignorando maiúsculas/minúsculas.
* **Tamanho e caracteres:**
  * `s.length()` -> retorna a quantidade de caracteres (com parênteses!).
  * `s.charAt(i)` -> retorna o `char` na posição `i` (útil para percorrer letra por letra ou checar palíndromo).
  * `s.isEmpty()` -> retorna `true` se a string estiver vazia (`""`).
* **Busca e recorte:**
  * `s.contains("texto")` -> retorna `true` se contiver o trecho.
  * `s.startsWith("A")` / `s.endsWith("z")` -> verifica início ou fim.
  * `s.substring(inicio, fim)` -> recorta um pedaço da string.
* **Transformação (lembre-se de salvar o retorno em uma variável):**
  * `s.toUpperCase()` / `s.toLowerCase()` -> tudo maiúsculo / minúsculo.
  * `s.trim()` -> remove espaços extras no início e no fim.
  * `s.replace("velho", "novo")` -> substitui trechos ou caracteres (`s.replace(" ", "")` tira todos os espaços).
  * `s.split(" ")` -> quebra a string em um vetor `String[]` usando o separador.

### 2. Vetores (`Arrays`) e Percorrimento
* **Tamanho do vetor (sem parênteses!):** `vetor.length`
* **Laço tradicional (quando precisa do índice `i`):**
  ```java
  for (int i = 0; i < vetor.length; i++) {
      // acessa vetor[i]
  }

  ### 3. Funções Matemáticas (`Math`) e Conversões
* **Cálculos comuns:**
  * `Math.pow(base, expoente)` -> potência (base elevado ao expoente, retorna `double`).
  * `Math.sqrt(x)` -> raiz quadrada (retorna `double`).
  * `Math.abs(x)` -> valor absoluto (tira o sinal negativo).
  * `Math.max(a, b)` / `Math.min(a, b)` -> maior / menor entre dois números.
  * `Math.round(x)` / `Math.ceil(x)` / `Math.floor(x)` -> arredonda normal / para cima / para baixo.
  * `Math.PI` -> constante Pi (`3.14159...`).
* **Conversão entre String e Números:**
  * `Integer.parseInt("123")` -> `String` para `int`.
  * `Double.parseDouble("12.5")` -> `String` para `double`.
  * `String.valueOf(numero)` -> número para `String`.
* **Formatação de saída (2 casas decimais):**
  * `System.out.printf("Valor: R$ %.2f\n", valor);`
  * `String.format("%.2f", valor)` -> devolve o número formatado como `String`.

### 4. Palíndromo e Inversão (Padrão Clássico)
    String limpo = texto.replace(" ", "").toLowerCase();
    String invertido = "";
    for (int i = limpo.length() - 1; i >= 0; i--) {
        invertido += limpo.charAt(i);
    }
    boolean ehPalindromo = limpo.equals(invertido);

### 5. Lembretes Rápidos de POO (Polimorfismo & Herança)
* **Construtor da filha:** `super(param1, param2);` deve ser sempre a **1ª linha** do construtor.
* **Verificar tipo real na memória + Cast seguro:**

      if (obj instanceof ClasseFilha) {
          ((ClasseFilha) obj).metodoExclusivo();
      }

### 6. Leitura de Dados no Terminal (`Scanner`)
* **Importação no topo do arquivo (antes de `public class`):**
  `import java.util.Scanner;`
* **Instanciação e leitura básica:**

      Scanner sc = new Scanner(System.in);
      String texto = sc.nextLine();      // lê a linha inteira (com espaços)
      String palavra = sc.next();        // lê apenas uma palavra (até o espaço)
      int inteiro = sc.nextInt();        // lê um número inteiro
      double decimal = sc.nextDouble();  // lê um número decimal

* **Pegadinha clássica do `Scanner` (Buffer do Enter):**
  Se você ler um número (`nextInt()` ou `nextDouble()`) e logo depois ler um texto (`nextLine()`), o `nextLine()` engole o "Enter" sobrando e fica vazio. **Solução:** coloque um `sc.nextLine();` vazio entre eles para limpar o buffer.

### 7. Como Pegar o Tamanho no `for` (Não Confunda!)
* **Vetor (`int[]`, `String[]`, `Livro[]`):** `vetor.length` -> **SEM parênteses** (é atributo).
* **Texto (`String`):** `texto.length()` -> **COM parênteses** (é método).
* **Lista Dinâmica (`ArrayList`):** `lista.size()` -> usa **`.size()`** (precisa de `import java.util.ArrayList;`).

### 8. Resumo dos Pilares de POO & Pegadinhas de Prova
* **Modificadores de Acesso (Visibilidade):**
  * `private` -> só a própria classe acessa (protege atributos no Encapsulamento; exige `get` e `set`).
  * `protected` -> a própria classe **e as classes filhas (`extends`)** acessam direto.
  * `public` -> qualquer classe do projeto acessa.
* **Herança (`extends` e `super`):**
  * Subclasse herda atributos e métodos não-privados da superclasse, mas **não herda construtores**.
  * `super(arg1, arg2);` chama o construtor da mãe e **tem que ser a 1ª linha** do construtor da filha.
  * `super.metodo()` chama a versão da mãe (só funciona se o método da mãe **não** for `abstract`).
* **Classes e Métodos Abstratos (`abstract`):**
  * Classe `abstract` **não pode ser instanciada** (`new ClasseAbstrata()` dá erro), mas **pode ser tipo de variável ou vetor** (`ClasseAbstrata[] lista = new ClasseAbstrata[5];`).
  * Método `abstract` não tem corpo `{}` na mãe e **obriga** toda filha concreta a implementar com `@Override`.
* **Polimorfismo (Sobrecarga vs. Sobrescrita):**
  * **Sobrecarga (*Overload*):** mesmo nome de método na mesma classe, mas **parâmetros diferentes** (quantidade ou tipos).
  * **Sobrescrita (*Override*):** filha reescreve um método da mãe com a **mesma assinatura** (nome, retorno e parâmetros idênticos).
  * **Regra de Ouro:** O **tipo da variável** (lado esquerdo) define *quais métodos aparecem* para chamar; o **tipo do objeto criado com `new`** (lado direito) define *qual `@Override` vai rodar* na hora da execução.