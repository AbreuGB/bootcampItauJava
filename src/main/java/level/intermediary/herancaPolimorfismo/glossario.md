# Herança e Polimorfismo em Java

## Herança (`extends`)

Com `extends`, uma classe herda atributos e métodos de outra classe (exceto o que for `private`, que só pode ser acessado via getters/setters).

**Exemplo:** 3 classes (`PetShopMain`, `Funcionario` e `Gerente`).

```java
public class Gerente extends Funcionario {
    // Gerente herda atributos e métodos public/protected de Funcionario
}
```

Todos os atributos e métodos `public` ou `protected` de `Funcionario` podem ser acessados diretamente a partir de um objeto `Gerente` (ou dentro da própria classe `Gerente`).

---

## Polimorfismo

**Polimorfismo** é quando objetos de classes diferentes respondem ao **mesmo método** de jeitos diferentes.

1. Na classe `Funcionario`, definimos o método padrão:
```java
public double calcularBonus() {
    return 100.0;
}
```

2. Na classe `Gerente` (`extends Funcionario`), sobrescrevemos (`@Override`) esse método com a regra própria dele:
```java
@Override
public double calcularBonus() {
    return 500.0;
}
```

3. No `PetShopMain`, tratamos um `Gerente` como `Funcionario`, e o Java executa a versão do `Gerente`:
```java
Funcionario f = new Gerente();
System.out.println(f.calcularBonus()); // Imprime 500.0
```

---

## Variável, Tipo e Objeto

Na linha `Funcionario f = new Gerente();`:
- **Esquerda do `=` (`Funcionario f`):** declara a **variável** `f` com o tipo `Funcionario` (guarda apenas a referência do objeto).
- **Direita do `=` (`new Gerente()`):** **instancia** (cria) o **objeto** da classe `Gerente` na memória.

> *"Ser um objeto da classe `Gerente`"* e *"ser instanciado de `Gerente`"* significam a mesma coisa.

### Por que usar o tipo `Funcionario`?
Para tratar vários cargos diferentes de forma igual. Ex.: em uma `List<Funcionario>` com `Gerente`, `Vendedor` e `Estagiario`, um único `for` consegue chamar `f.calcularBonus()` para todos.

### Influência do tipo da variável
O tipo da variável define o que o compilador permite chamar:
- Com `Funcionario f = new Gerente();`: só acessa o que existe em `Funcionario` (não chama métodos exclusivos de `Gerente`, como `aprovarFerias()`).
- Com `Gerente f = new Gerente();`: acessa tudo de `Funcionario` **e** os métodos exclusivos de `Gerente`.

### Múltiplos objetos da mesma classe
```java
Funcionario g1 = new Gerente("Ana");     // Objeto 1 (Ana)
Funcionario g2 = new Gerente("Carlos");  // Objeto 2 (Carlos)
```
Cada `new Gerente(...)` cria um novo objeto da classe `Gerente`.

## Classe Abstrata (`abstract`)

```java
public abstract class Funcionario {
    // Atributos e métodos base para as classes filhas
}
```

- **Não pode ser instanciada:** `new Funcionario()` dá erro de compilação. Ela existe apenas como **molde base** para outras classes herdarem (`extends`).
- **Pode ser usada como tipo de variável:** isso não impede o polimorfismo. Você continua podendo fazer `Funcionario f = new Manager();`.

---

## Classes Seladas (`sealed` e `non-sealed`)

Disponível a partir do **Java 17**, serve para controlar **quem tem permissão para herdar** de uma classe.

```java
public sealed abstract class Funcionario permits Manager, Salesman {
    // Apenas Manager e Salesman podem dar extends em Funcionario
}
```

- **`sealed`:** tranca a herança. Só as classes listadas depois de `permits` podem herdar dela.

Toda classe que herda de uma classe `sealed` é obrigada a escolher um destes 3 caminhos:
1. **`final`:** fecha a árvore — ninguém mais pode herdar dela.
2. **`sealed`:** continua restringindo com um novo `permits`.
3. **`non-sealed`:** **destranca a herança** novamente, permitindo que qualquer outra classe herde dela normalmente.

```java
// Exemplo: Salesman libera a herança para outras classes (ex: JuniorSalesman)
public non-sealed class Salesman extends Funcionario {
}
```

## `instanceof`

Serve para **perguntar em tempo de execução** qual é a classe real do objeto. É boa prática usar **antes** de fazer um cast, evitando erros.

```java
Funcionario f = new Salesman();

if (f instanceof Salesman) {
    // O objeto guardado em 'f' é mesmo um Salesman
}
```

**Jeito moderno (Java 16+):** já cria a variável junto no `if`, sem precisar do cast manual:
```java
if (f instanceof Salesman s) {
    s.registrarVenda();
}
```

---

## Cast (Conversão de Tipo)

Quando uma variável tem o tipo pai (`Funcionario`), o compilador só libera métodos de `Funcionario`. O **cast** cria uma variável com a etiqueta da classe filha para liberar os métodos exclusivos dela.

> Lembrete: o `=` **atribui** (guarda na variável), não compara.

**Exemplo 1 (com `Manager`):**
```java
Funcionario f = new Manager();

if (f instanceof Manager) {
    Manager m = (Manager) f; // Guarda o mesmo objeto em 'm', agora com etiqueta Manager
    m.aprovarFerias();       // Método exclusivo de Manager liberado!
}
```

**Exemplo 2 (com `Salesman`):**
```java
Funcionario f = new Salesman();

if (f instanceof Salesman) {
    Salesman s = (Salesman) f; // Guarda o mesmo objeto em 's', agora com etiqueta Salesman
    s.registrarVenda();        // Método exclusivo de Salesman liberado!
}
```

---

## `record`

Classe enxuta feita para **guardar dados imutáveis** (Java 16+).

```java
public record Endereco(String rua, int numero) {
    // Campos extras no corpo do record só podem ser static
    public static final String PAIS = "Brasil";
}
```

- **Imutável:** os valores passados no `new Endereco("Av. Brasil", 100)` **não podem ser alterados** depois (não existem `setters`, apenas getters como `endereco.rua()`).
- **Sem `extends`:** um `record` **nunca** pode herdar de outra classe (mas pode usar `implements` com interfaces).
- **Propriedades no corpo:** não pode ter atributos de instância extras dentro do `{ }`; apenas atributos **`static`** são permitidos.

---

## `interface`

Uma `interface` é um **contrato** que define **apenas os métodos** que uma classe é obrigada a implementar.

- **Não pode ser instanciada** (`new MinhaInterface()` não existe).
- **Não guarda atributos de objeto** (qualquer variável declarada dentro dela vira automaticamente uma constante `public static final`).

```java
public interface Autenticavel {
    boolean autenticar(String senha);
}

public class Manager extends Funcionario implements Autenticavel {
    @Override
    public boolean autenticar(String senha) {
        return senha.equals("1234");
    }
}
```

---

## Keyword `super`

Permite que a classe filha acesse **construtores, métodos ou atributos da classe pai**.

1. **Chamando o construtor da classe pai (`super(...)`):**
```java
public class Salesman extends Funcionario {
    private double comissao;

    public Salesman(String nome, double comissao) {
        super(nome); // Chama o construtor de Funcionario
        this.comissao = comissao;
    }
}
```

No exemplo acima, `Salesman` recebe os parâmetros `nome` e `comissao`. A instrução `super(nome)` chama o construtor da classe pai e envia o valor recebido no parâmetro `nome`.

```java
public class HalfPriceTicket extends Ticket {
    public HalfPriceTicket(String nameMovie, String languageType, double ticketPrice) {
        super(nameMovie, languageType, ticketPrice);
    }
}
```

Neste exemplo:

- `nameMovie`, `languageType` e `ticketPrice` são os parâmetros do construtor da classe filha `HalfPriceTicket`.
- `super(...)` chama o construtor da classe pai `Ticket`.
- Os valores recebidos pela classe filha são enviados ao construtor da classe pai.
- O construtor pai inicializa os atributos herdados.

Exemplo completo de criação do objeto:

```java
HalfPriceTicket ingresso =
    new HalfPriceTicket("Matrix", "Legendado", 30.0);
```

A sequência ocorre assim:

1. `"Matrix"`, `"Legendado"` e `30.0` são os argumentos passados no `new`.
2. Eles são recebidos pelos parâmetros do construtor `HalfPriceTicket`.
3. `super(...)` envia esses valores ao construtor de `Ticket` como argumentos.
4. `Ticket` inicializa seus atributos e `HalfPriceTicket` continua sua própria inicialização.

`super(...)` não cria outro objeto. Ele é uma chamada ao construtor da superclasse durante a criação do mesmo objeto filho.

`super(...)` não deve ser confundido com `super.metodo()`:

- `super(...)` chama o **construtor** da superclasse.
- `super.metodo()` chama um **método** herdado da superclasse.
- `super(...)` normalmente deve ser a primeira instrução do construtor da classe filha.

### Parâmetros e argumentos em `super(...)`

Na declaração do construtor da classe filha, os nomes dentro dos parênteses são os **parâmetros**:

```java
public HalfPriceTicket(String nameMovie, String languageType, double ticketPrice) {
//                     ↑
//                     parâmetros do construtor da classe filha
}
```

- `String nameMovie` é um parâmetro do tipo `String`.
- `String languageType` é um parâmetro do tipo `String`.
- `double ticketPrice` é um parâmetro do tipo `double`.
- Os parâmetros são variáveis declaradas para receber valores durante a chamada do construtor.

Na chamada de `super(...)`, os valores enviados são os **argumentos**:

```java
super(nameMovie, languageType, ticketPrice);
//    ↑          ↑             ↑
//    argumentos enviados ao construtor da classe pai
```

- `nameMovie` envia o valor recebido pelo parâmetro `nameMovie` da classe filha.
- `languageType` envia o valor recebido pelo parâmetro `languageType` da classe filha.
- `ticketPrice` envia o valor recebido pelo parâmetro `ticketPrice` da classe filha.

Na criação do objeto, os valores literais também são argumentos:

```java
new HalfPriceTicket("Matrix", "Legendado", 30.0);
//                   ↑        ↑           ↑
//                   argumentos passados ao construtor da classe filha
```

Resumo visual:

```text
public HalfPriceTicket(String nameMovie, String languageType, double ticketPrice)
//                     ↓ parâmetros declarados na definição do construtor

super(nameMovie, languageType, ticketPrice)
//    ↓ argumentos enviados na chamada do construtor da classe pai
```

A diferença depende da posição:

- **Na declaração:** `nameMovie` é um parâmetro que recebe um valor.
- **Na chamada de `super(...)`:** `nameMovie` é usado como argumento, enviando seu valor atual.
- **Na chamada de `new`:** `"Matrix"` é um argumento enviado ao construtor da classe filha.

2. **Chamando um método da classe pai (`super.metodo()`):**

```java
@Override
public double calcularBonus() {
    return super.calcularBonus() + 50.0;
}
```

---

# Dúvidas Gerais de Java (POO)

## O que é o argumento do construtor?

São os **valores de entrada** que você passa entre parênteses na hora de criar um objeto com `new`, para inicializar os dados dele.

### Para que serve o construtor?

O construtor serve para preparar o objeto no momento da sua criação e inicializar seus atributos com os valores necessários. Ver comentários da classe Ingresso pra complemento.

Ele permite que objetos da mesma classe sejam criados com dados diferentes:

```java
Ingresso ingressoA = new Ingresso("Avatar", "Legendado", 30.0);
Ingresso ingressoB = new Ingresso("Matrix", "Dublado", 35.0);
```

Nesse exemplo:

- `ingressoA` começa com os dados do filme `"Avatar"`;
- `ingressoB` começa com os dados do filme `"Matrix"`;
- cada objeto possui seus próprios valores nos atributos.

```java
public Ingresso(String nameMovie, String languageType, double ticketPrice) {
    this.nameMovie = nameMovie;
    this.languageType = languageType;
    this.ticketPrice = ticketPrice;
}
```

- `nameMovie`, `languageType` e `ticketPrice` são os **parâmetros** declarados pelo construtor.
- `String` e `double` indicam os tipos dos valores que esses parâmetros podem receber.
- `this.nameMovie` representa o atributo do objeto que está sendo criado.
- `nameMovie`, sem `this`, representa o parâmetro recebido pelo construtor.
- `this.nameMovie = nameMovie` atribui o valor recebido ao atributo correspondente do novo objeto.

O construtor é chamado junto com `new`:

```java
// "Rex" é o argumento passado para o parâmetro 'name' do construtor
Pet pet = new Pet("Rex");
```

## Parâmetro, Argumento e Setter

Em Java, um **parâmetro** é a variável declarada na assinatura de um método para receber um valor. Na hora da chamada, o valor enviado é chamado de **argumento**.

```java
public void setNameMovie(String nameMovie) {
    this.nameMovie = nameMovie;
}
```

- `String nameMovie` é o parâmetro do método.
- `nameMovie`, sem `this`, representa o parâmetro recebido.
- `this.nameMovie` representa o atributo da instância atual.
- `String` informa que o parâmetro deve receber um texto.

O setter não cria o argumento. O valor já existe na chamada do método e é usado para alterar o objeto relacionado à chamada:

```java
Ingresso ingressoA = new Ingresso("Avatar", "Legendado", 30.0);
Ingresso ingressoB = new Ingresso("Matrix", "Dublado", 35.0);

ingressoA.setNameMovie("Titanic");

System.out.println(ingressoA.getNameMovie()); // Titanic
System.out.println(ingressoB.getNameMovie()); // Matrix
```

Nesse caso, cada objeto possui sua própria cópia do atributo `nameMovie`. Alterar `ingressoA` não altera `ingressoB`.

A tradução de `this.nameMovie = nameMovie` é:

> O atributo `nameMovie` deste objeto recebe o valor passado no parâmetro `nameMovie`.

---

## Keyword `final` no Java

Torna uma variável ou atributo **imutável** (não pode receber outro valor depois de definido):
- **Em variáveis:** recebe um valor uma única vez e não pode ser alterado.
- **Em atributos de uma classe:** só pode ser definido na declaração ou via **construtor**, mantendo esse valor durante todo o ciclo de vida do objeto.

---

## Propriedade e Atributo são a mesma coisa? Qual a relação com Objetos?

- **Na prática, sim:** em Java, "atributo", "propriedade" e "campo" (*field*) são usados para falar das **variáveis declaradas dentro da classe** (ex: `private String nome;`).
- **Relação com objetos:** a classe define *quais* atributos existem (o molde), e cada **objeto** criado com `new` ganha sua **própria cópia** desses atributos com valores individuais (ex: objeto 1 tem `nome = "Ana"`, objeto 2 tem `nome = "Carlos"`).

---

## Modificador `protected`

O `protected` libera o acesso ao atributo ou método para:
1. **Qualquer classe do mesmo pacote** (`package`), mesmo que não seja filha.
2. **Classes filhas (`extends`)**, mesmo que estejam em **outros pacotes**.

*(Já classes de outros pacotes que **não** herdam dela não conseguem acessar.)*

---

## Sobrescrita (`@Override`) vs Sobrecarga (*Overload*)

### 1. Sobrescrita (`@Override`)
Acontece na **herança**. A classe filha reescreve um método da classe pai com o **mesmo nome e mesmos parâmetros**, mudando apenas o comportamento.

```java
public class Funcionario {
    public double calcularBonus() { return 100.0; }
}

public class Gerente extends Funcionario {
    @Override
    public double calcularBonus() { return 500.0; } // Mesmo nome e parâmetros
}
```

### 2. Sobrecarga (*Overload*)
Acontece na **mesma classe**. Você cria dois ou mais métodos (ou construtores) com o **mesmo nome**, mas com **parâmetros diferentes** (quantidade ou tipo).

```java
public class Pet {
    public Pet(String name) { ... }                 // 1 parâmetro
    public Pet(String name, boolean clean) { ... }  // 2 parâmetros
}
```
