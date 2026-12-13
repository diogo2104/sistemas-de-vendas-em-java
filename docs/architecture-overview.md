# Arquitetura e escopo técnico

## Organização do código

sistemas-de-vendas/src/sistemaDeVendas/sistemasDeVendas.java: janela Swing e menus; src/teste: experimentos.

## Fluxo de execução

```text
JDK --> JFrame --> JMenuBar --> JMenuItem
```

## Estado da implementação

Protótipo de interface; os menus não implementam regras de venda ou persistência. PR #3 propõe refatoração e testes.

A descrição considera a branch principal e identifica separadamente propostas em revisão. Um pull request não comprova que uma alteração foi integrada ou testada.

## Validação para entrega

Na pasta sistemas-de-vendas, javac -encoding UTF-8 -d out src/sistemaDeVendas/sistemasDeVendas.java; executar java -cp out sistemaDeVendas.sistemasDeVendas em ambiente gráfico. Não usar bin histórico como fonte de verdade.

## Decisões de manutenção

Preservar compatibilidade e arquivos de usuários, revisar alterações por pull request quando houver impacto funcional e registrar somente resultados de testes efetivamente executados. Não incluir credenciais, dados de clientes ou artefatos de produção no repositório.
