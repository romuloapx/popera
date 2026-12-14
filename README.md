# Popera

Aplicativo Android de **Party Game** local com temática de cultura pop — **música, filmes, séries/televisão e videogames** — pensado para reunir amigos em partidas presenciais.

> **Estado atual:** Em desenvolvimento inicial (esqueleto arquitetural e navegação funcional com dados demonstrativos). As mecânicas definitivas dos jogos, banco completo de perguntas e recursos online ainda não fazem parte deste estágio.

---

## Objetivo do projeto

Construir uma fundação técnica sólida, modular e extensível para o **Popera**, permitindo adicionar novas categorias, modalidades de jogo e conteúdos sem reescrever a arquitetura principal.

## Tecnologias utilizadas

- **Kotlin**
- **Jetpack Compose** + **Material 3** (com `WindowSizeClass` para adaptação em smartphones e tablets)
- **Navigation Compose**
- **DataStore Preferences** (persistência local de configurações)
- **Gradle com Kotlin DSL** (`libs.versions.toml`)
- **Java 17** | `minSdk 26` | `compileSdk 35` | `targetSdk 35`

## Funcionalidades já implementadas

- **Navegação adaptativa** entre as 5 áreas principais (`NavigationBar` em celulares, `NavigationRail` em telas médias/grandes):
  - **Início**: apresentação do Popera, atalho para partida e destaques demonstrativos.
  - **Categorias**: Música, Filmes, Séries e TV, Videogames e espaço reservado para futuras categorias.
  - **Jogos**: catálogo demonstrativo com filtro por categoria, detalhes do jogo e status (`Disponível`, `Em desenvolvimento`, `Futuro lançamento`).
  - **Partida**: cadastro/remoção local de participantes, seleção de jogo disponível, criação de sessão local e área reservada para execução via contrato extensível (`GameModeContract`).
  - **Perfil e configurações**: persistência local do nome do jogador, categoria favorita, tema escuro, efeitos sonoros e retorno tátil.

## Estrutura do projeto

```text
app/src/main/java/com/popera/app/
├── PoperaApplication.kt          # Container leve de dependências
├── MainActivity.kt               # Ponto de entrada Compose
├── core/
│   ├── model/                    # Modelos de domínio e GameModeContract
│   └── data/                     # Catálogo demo, SessionRepository e PreferencesRepository
├── ui/
│   ├── theme/                    # Identidade visual Popera (cores, tipografia, formas)
│   ├── components/               # Componentes reutilizáveis
│   └── navigation/               # PoperaAppScaffold e rotas principais
└── feature/
    ├── home/                     # Tela Início
    ├── categories/               # Tela Categorias
    ├── games/                    # Tela Jogos
    ├── match/                    # Tela Partida + MatchViewModel
    └── profile/                  # Tela Perfil e configurações + ProfileViewModel
```

## Como abrir e compilar

1. Clone o repositório e abra a pasta raiz no **Android Studio** (versão recente compatível com AGP 8.7 / Kotlin 2.0).
2. Aguarde a sincronização do Gradle.
3. Para compilar e rodar testes via terminal:

```bash
./gradlew test
./gradlew assembleDebug
```

## Roadmap inicial

- [x] Esqueleto inicial, identidade visual, navegação adaptativa e persistência local
- [ ] Implementação das primeiras mecânicas completas de jogo sobre `GameModeContract`
- [ ] Banco local estruturado de desafios e perguntas por categoria
- [ ] Histórico local de partidas e placar avançado
- [ ] Expansão de categorias e modos de grupo

## Licença

Distribuído sob a licença **MIT**. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.
