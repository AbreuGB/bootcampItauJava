# Encapsulamento, `final` e `record` em Java

## Encapsulamento

É a prática de **proteger os dados** de uma classe para que ninguém de fora altere seus atributos de qualquer jeito.

- **`private`:** esconde o atributo dentro da própria classe (ninguém de fora acessa direto com `objeto.nome`).
- **`public`:** permite acesso de fora da classe (usado nos métodos de controle).
- **Construtor:** método especial executado na hora do `new` para inicializar o objeto com valores válidos.
    - **O que é o argumento do construtor?** São os valores de entrada que você passa entre parênteses ao criar o objeto (ex: em `new Pet("Rex")`, `"Rex"` é o argumento enviado para o parâmetro `name`).
- **Getters e Setters:** métodos públicos para **ler** (`get`) e **alterar** (`set`) atributos privados com segurança (podendo validar regras antes de salvar).

```java
public class Pet {
    private String name; // Protegido

    // Construtor: recebe o argumento 'name' na criação
    public Pet(String name) {
        this.name = name;
    }

    // Getter: permite ler o valor
    public String getName() {
        return name;
    }

    // Setter: permite alterar o valor com controle
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }
}
```

---

## Keyword `final`

Torna uma variável ou propriedade **imutável** (não pode receber outro valor depois de definida):

- **Em variáveis:** recebe um valor uma única vez e não pode mudar.
```java
final String teste = "teste";
teste = ""; // Erro de compilação! 'teste' está travada com o valor "teste"
```
- **Em propriedades de uma classe:** só pode ser definida na declaração ou via **construtor**, mantendo esse valor durante todo o ciclo de vida do objeto.

---

## `record` (Java 16/17+)

Tipo especial de classe feito para guardar **dados imutáveis** (como se todos os atributos fossem `final`). Muito usado na **Arquitetura Hexagonal** para representar dados que trafegam entre camadas.

```java
public record Pessoa(String nome, int idade) {
    public static final String PAIS = "Brasil"; // Só permite propriedades static dentro do corpo
}
```

**Principais regras do `record`:**
- **É imutável:** os valores não mudam depois de criados.
- **Construtor obrigatório:** exige que os valores sejam passados na criação (não permite construtor sem argumentos por padrão).
- **Só permite propriedades estáticas (`static`)** dentro do corpo `{ }`.
- **`toString()` pronto:** ao imprimir com `System.out.println(pessoa)`, os atributos já aparecem formatados no console (ex: `Pessoa[nome=Ana, idade=25]`) em vez do endereço de memória.
