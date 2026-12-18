# Sistema de Vendas em Java
 
**Resumo técnico:** Protótipo desktop Java Swing para estudo de interfaces comerciais.

**Para revisão de código:** [Arquitetura](docs/architecture-overview.md) · [Segurança](SECURITY.md) · [Revisão em andamento](https://github.com/diogo2104/sistemas-de-vendas-em-java/pull/3) · [CI](https://github.com/diogo2104/sistemas-de-vendas-em-java/actions)

**Validação (17/12/2026):** A revisão possui evidência anterior de compilação e testes Swing; revalidação do head e persistência comercial pendentes. As alterações do PR não equivalem a uma versão homologada.

Protótipo desktop de interface para gerenciamento comercial, criado para praticar Java e Swing.

## O que está implementado
- Janela principal e barra de menus.
- Menus para produtos, clientes, vendas, relatórios, configurações e ajuda.

Os itens de menu representam a estrutura planejada; cadastro persistente, processamento de vendas e relatórios operacionais ainda não estão implementados na classe principal.

## Tecnologias
Java, Swing e AWT.

## Executar
Com um JDK instalado, a partir da raiz do repositório:

```sh
cd sistemas-de-vendas
javac -d out src/sistemaDeVendas/sistemasDeVendas.java
java -cp out sistemaDeVendas.sistemasDeVendas
```

## Estrutura
- `sistemas-de-vendas/src/sistemaDeVendas/`: interface principal.
- `sistemas-de-vendas/src/teste/`: código de experimentação.

## Roadmap
- Implementar ações dos menus e regras de negócio.
- Adicionar persistência, validação e testes.

**Estado:** protótipo de portfólio, não um PDV homologado.

**Autor:** Diogo Alessandro de Paula.
