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
Com o JDK 21 instalado, a partir da raiz do repositório:

```sh
cd sistemas-de-vendas
javac -encoding UTF-8 -d out src/sistemaDeVendas/sistemasDeVendas.java
java -cp out sistemaDeVendas.sistemasDeVendas
```

## Estrutura
- `sistemas-de-vendas/src/sistemaDeVendas/`: interface principal.
- `sistemas-de-vendas/src/teste/`: código de experimentação preservado.
- `sistemas-de-vendas/tests/`: teste automatizado de regressão da interface.
- `.github/workflows/ci.yml`: compilação e verificações automatizadas.

## Testes
Na pasta `sistemas-de-vendas`, compile e execute:

```sh
javac -encoding UTF-8 -Xlint:all -d out src/sistemaDeVendas/sistemasDeVendas.java tests/sistemaDeVendas/MenuSmokeTest.java
java -Djava.awt.headless=true -cp out sistemaDeVendas.MenuSmokeTest
```

Em ambiente com interface gráfica, execute `java -cp out sistemaDeVendas.MenuSmokeTest`. No Linux sem monitor, use `xvfb-run -a java -cp out sistemaDeVendas.MenuSmokeTest` com Xvfb instalado.

O teste verifica os seis menus, seus 13 itens, títulos, ordem e contagens. Com display, também verifica abertura e propriedades da janela. A versão proposta foi validada localmente com OpenJDK 21: 26 verificações sem display e 32 com display virtual (as 26 de menu estão incluídas nas 32). Esses resultados não abrangem regras de negócio, banco de dados nem homologação comercial.

## Organização da interface
A inicialização da janela usa a Event Dispatch Thread do Swing. A criação da janela e dos menus está separada em métodos testáveis; a estrutura visual foi preservada. Os itens de menu ainda não possuem ações comerciais.

## Artefatos compilados
Compile a partir do fonte em `out/`. Os `.class` históricos em `bin/` continuam no repositório para preservar os arquivos existentes; não são referência para a versão proposta. Não versione novas saídas de compilação.

## Roadmap
- Implementar ações dos menus e regras de negócio.
- Adicionar persistência, validação e testes de regras de negócio.

**Estado:** protótipo de portfólio, não um PDV homologado.

**Autor:** Diogo Alessandro de Paula.
