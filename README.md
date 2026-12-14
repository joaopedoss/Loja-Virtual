# Loja-Virtual

Projeto de treino montando uma loja virtual num modelo simplificado

## Como rodar
```
- javac -encoding UTF-8 *.java
- java Main
```
## Estrutura

- `Main` arquivo de testes
- `Categoria` arquivo de enum que guarda valores de categoria
- `ListaP` lista de produtos que tambem calcula desconto

##Regras Implementadas

- produto não pode ser salvo com mesmo codigo

##Decisões 

- Usei HashMap para verificar duplicatas e armazenar lista de pedidos
- O cod Normalizar é para deixar todos os códigos no mesmo padrão
- Erros são lançados com IllegalArgumentException tratados no main sem interromper o processo