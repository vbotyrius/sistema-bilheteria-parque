# 🎢 Sistema de Bilheteria e Acesso - Parque de Diversões

Aplicação de console desenvolvida em **Java** que automatiza a precificação de ingressos e o controle de segurança de um parque temático. O sistema calcula tarifas dinâmicas aplicando regras de desconto não cumulativas, acréscimos por demanda, promoções sazonais e validação de acesso a atrações radicais.

## 🎯 Regras de Negócio Implementadas

A partir de um ingresso base de **R\$ 100,00**, o sistema processa os dados do visitante e da visita seguindo esta ordem de prioridade:

1. **Descontos Base (Não Cumulativos):** Caso o visitante se enquadre em múltiplas categorias, aplica-se exclusivamente o **maior percentual** sobre o valor base:
   * Pessoa com deficiência (PcD): **50%**
   * Crianças (10 anos ou menos): **40%**
   * Estudantes: **35%**
   * Idosos (60 anos ou mais): **35%**

2. **Acréscimos por Demanda (Cumulativos):** Incidem sobre o valor já descontado:
   * Visita em final de semana: **+25%**
   * Visita no período da manhã: **+15%**

3. **Promoção Especial:**
   * Estudantes entre **14 e 17 anos** que visitam o parque em **dias de semana no período da tarde** recebem **7% de desconto adicional** sobre o subtotal.

4. **Controle de Segurança (Brinquedos Radicais):**
   * Acesso liberado apenas para visitantes com **mais de 12 anos** e altura igual ou superior a **1,50m**.

## 💻 Exemplo de Uso

```text
======= EXTRATO DA VENDA =======
Visitante: Maria Oliveira
Categoria do Desconto: Estudante
Valor do Desconto: R\$ 35.00
Valor dos Acréscimos: R\$ 0.00
Valor da Promoção Especial: R\$ 4.55
Valor Final do Ingresso: R\$ 60.45
Brinquedo Radical: Permitida a entrada nos brinquedos radicais!
=================================
```

## 🛠️ Tecnologias e Conceitos
* **Java (JDK 17+)**
* Manipulação de entrada e saída via console (`Scanner` e `printf`)
* Estruturas condicionais complexas e operadores lógicos
* Boas práticas de código limpo (*camelCase*, constantes e organização sequencial)

## 🚀 Como Executar

1. Clone este repositório:
   ```bash
   git clone https://github.com
   ```
2. Acesse a pasta e compile o arquivo:
   ```bash
   javac SistemaBilheteriaParque.java
   ```
3. Execute o programa:
   ```bash
   java SistemaBilheteriaParque
   ```
