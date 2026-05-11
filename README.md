# Autor: Guilherme Vieira Lima

# Sistema de Avaliação Universitária

Projeto desenvolvido em Java para simular o sistema de avaliação de duas universidades com regras de negócio distintas: UCB e Fafifo. O objetivo é aplicar os conceitos de orientação a objetos — herança, polimorfismo, classes abstratas e composição — de forma que cada universidade tenha sua própria lógica de cálculo de média, aprovação e prova final, sem que essas regras se misturem.

## Estrutura do projeto

```
universidade/
└── src/
    ├── universidade/
    │   └── prova/
    │       ├── ProvaUniversidade.java
    │       ├── ProvaUCB.java
    │       ├── ProvaFafifo.java
    │       ├── ProvaFinalUniversidade.java
    │       ├── ProvaAV3UCB.java
    │       └── ProvaFinalFafifo.java
    └── University/
        └── prova/
            └── teste/
                └── Main.java
```

Todo o código-fonte está dentro da pasta `src`. As classes que representam as regras de negócio ficam no pacote `universidade.prova`, e o ponto de entrada da aplicação fica no pacote `University.prova.teste`.

## Pacote universidade.prova

É aqui que está toda a lógica do sistema. As classes foram organizadas em dois grupos: as que representam a prova regular e as que representam a prova final.

### ProvaUniversidade

Superclasse abstrata que serve de base para todas as universidades. Define os atributos comuns — notas AV1, AV2 e AV3, os pesos de cada avaliação, a média mínima para aprovação e o indicador de prova final realizada.

Os métodos `calcularMedia()` e `getProvaFinalUniversidade()` são abstratos, ou seja, cada universidade é obrigada a implementar sua própria versão. O método `aprovado()` é concreto e compara o resultado de `calcularMedia()` com a média mínima definida por cada subclasse.

### ProvaUCB

Implementa as regras da UCB. Os pesos AV1, AV2 e AV3 são todos iguais a 1, e a média mínima para aprovação é 7.0. O cálculo de média considera apenas AV1 e AV2 na prova regular. O método `getProvaFinalUniversidade()` retorna um objeto `ProvaAV3UCB`.

### ProvaFafifo

Implementa as regras da Fafifo. Os pesos são AV1=1, AV2=1 e AV3=3, com média mínima de 6.0. O método `getProvaFinalUniversidade()` retorna um objeto `ProvaFinalFafifo`.

### ProvaFinalUniversidade

Classe abstrata que representa a prova final de qualquer universidade. Utiliza composição — ela guarda uma referência para o objeto `ProvaUniversidade` correspondente para acessar as notas e pesos da prova regular sem duplicar atributos.

Define dois métodos abstratos: `habilitadoRealizarProva()`, que cada universidade implementa com sua própria regra de habilitação, e `calcularMedia()`, que recalcula a média considerando a nota da prova final.

### ProvaAV3UCB

Prova final da UCB. O aluno pode realizar a AV3 independentemente de estar aprovado ou não — `habilitadoRealizarProva()` sempre retorna `true`. A nota da AV3 substitui a menor nota entre AV1 e AV2, e a média é recalculada com as duas notas resultantes.

### ProvaFinalFafifo

Prova final da Fafifo. O aluno só pode realizar a AV3 se ainda não atingiu a média mínima — `habilitadoRealizarProva()` retorna `!prova.aprovado()`. A nota da AV3 entra no cálculo com peso 3, somada às demais avaliações.

## Pacote University.prova.teste

### Main

Ponto de entrada da aplicação. Cria um objeto `ProvaUCB` e um objeto `ProvaFafifo`, exibe as notas e pesos de cada avaliação, calcula a média regular, verifica a situação do aluno e, caso habilitado, processa a prova final com a nova média e situação final.

## Regras de negócio resumidas

| Regra | UCB | Fafifo |
|---|---|---|
| Pesos | AV1=1, AV2=1, AV3=1 | AV1=1, AV2=1, AV3=3 |
| Média mínima | 7.0 | 6.0 |
| Pode fazer prova final | Sempre | Somente se reprovado |
| Como a AV3 é aplicada | Substitui a menor entre AV1 e AV2 | Somada às demais com peso 3 |

## Tecnologias

- Java 21
- IntelliJ IDEA
