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