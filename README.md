# Conexão PET – aplicativo de apoio ao programa de extensão da Univali

Protótipo de aplicativo móvel feito em **Kotlin Multiplatform com Compose Multiplatform** para o
**Conexão PET**, programa institucional de extensão da Univali voltado ao bem-estar animal, à adoção
responsável e ao atendimento de animais em situação de risco.

O mesmo código Kotlin gera o app para **Android** e **iOS** (desenvolvimento híbrido), e também
roda no computador.

Trabalho 3 da disciplina **Programação para Dispositivos Móveis** (Prof. Fernando Concatto),
Universidade do Vale do Itajaí – Univali, 2026.

Repositório: https://github.com/Angelo-Requenha/Mobile_m3-conexao_pet

## Integrantes

- Angelo Miguel Requenha
- Gabriel Paranaguá
- Bruno de Queiróz
- Marlon Ranguet Zucchetti
- Davi Barros

## Tecnologias

| Item | Versão / uso |
|---|---|
| Kotlin | 2.4.10 (Kotlin Multiplatform) |
| Compose Multiplatform | 1.11.1 – interface declarativa compartilhada entre Android, iOS e desktop |
| Material 3 | barra superior e caixas de diálogo |
| Estado | classe `EstadoApp` com `mutableStateOf`, compartilhada por `CompositionLocal` |
| Android | minSdk 26, targetSdk 37, Android Gradle Plugin 9.1.1 |
| Gradle | 9.6.1 (wrapper incluído) |

O protótipo **não tem back-end**. Todos os dados ficam em memória e voltam ao estado inicial
quando o app é fechado. Os animais, ocorrências, lares e parceiros são fictícios, apenas para
demonstração.

## Como executar

### Android (Android Studio)

1. Instale o [Android Studio](https://developer.android.com/studio) (versão recente) e o plugin
   **Kotlin Multiplatform**, se o Android Studio pedir.
2. Clone o repositório e abra a pasta `conexao-pet` no Android Studio (**File → Open**).
3. Espere o Gradle sincronizar (na primeira vez ele baixa as dependências).
4. Escolha a configuração **androidApp**, selecione um emulador ou celular com depuração USB e
   clique em **Run ▶**.

```bash
git clone https://github.com/Angelo-Requenha/Mobile_m3-conexao_pet.git
```

Pela linha de comando, dentro de `conexao-pet/`:

```bash
./gradlew :androidApp:assembleDebug   # gera androidApp/build/outputs/apk/debug/androidApp-debug.apk
./gradlew :androidApp:installDebug    # instala no celular/emulador conectado
```

### iOS (precisa de um Mac com Xcode)

Abra `conexao-pet/iosApp/iosApp.xcodeproj` no Xcode e clique em **Run**. O Xcode chama o Gradle
para compilar o código Kotlin como o framework `Shared`.

### Computador (Windows, macOS ou Linux)

```bash
./gradlew :desktopApp:run
```

Abre o app em uma janela do tamanho de um celular. É a forma mais rápida de testar sem emulador.

### Testes

```bash
./gradlew :shared:jvmTest
```

Roda 13 testes: 8 das regras de negócio (adoção, resgates, lares e doações) e 5 de interface,
que abrem o app e clicam nas telas como um usuário faria.

> **Aviso para Windows:** se o caminho da pasta tiver caracteres especiais (por exemplo, um nome
> de usuário com símbolos), o `gradlew` do terminal e as tarefas `run`/`jvmTest` podem falhar ao
> iniciar o Java. Nesse caso, use o Android Studio ou copie o projeto para uma pasta simples,
> como `C:\projetos\conexao-pet`.

## Funcionalidades

O app tem 4 abas e 13 telas.

### Início
- Indicadores do programa: animais disponíveis, resgates ativos e vagas em lares temporários.
- Atalhos para reportar um resgate, ver animais, oferecer um lar e doar.
- Próximas campanhas e contato do programa (e-mail e Instagram).

### Adoção
- Catálogo de animais com busca por nome e filtros por espécie e porte.
- Ficha de cada animal: espécie, sexo, idade, porte, castração, vacinação, temperamento e histórico.
- Formulário "Quero adotar" com validação e termo de guarda responsável.
- Cadastro de novos animais pela equipe.
- Avaliação das solicitações: ao aprovar, o animal passa para "Adotado" e os outros pedidos
  pendentes para ele são recusados.

### Resgate
- Registro de animal em risco com espécie, local, descrição e nível de urgência.
- Lista de ocorrências ordenada por urgência, com filtro Ativas / Resolvidas / Todas.
- Um voluntário assume o atendimento e depois marca o caso como resolvido.

### Rede de apoio
- **Lares temporários:** cadastro de lares e controle de vagas ocupadas.
- **Doações:** itens necessários com meta, quantidade arrecadada e registro de doações.
- **Parceiros:** clínica veterinária, poder público, setor privado e comunidade acadêmica.

## Estrutura do repositório

- `conexao-pet/` – código-fonte do aplicativo (projeto Kotlin Multiplatform)
- `relatorio/` – relatório do trabalho em PDF e capturas das telas

Dentro de `conexao-pet/`:

```text
shared/                          # código comum (Android, iOS e desktop)
└── src/
    ├── commonMain/kotlin/br/univali/conexaopet/
    │   ├── App.kt               # raiz do app: tema, barras superior e de abas, diálogos
    │   ├── Plataforma.kt        # funções que cada plataforma implementa (expect)
    │   ├── navegacao/           # destinos (telas), abas e pilha de navegação
    │   ├── estado/EstadoApp.kt  # estado global em memória e regras de negócio
    │   ├── dados/               # modelos (data classes) e dados fictícios
    │   ├── tema/Cores.kt        # cores do app
    │   ├── ui/Componentes.kt    # componentes reutilizáveis (Card, Botao, Campo, Selo…)
    │   └── telas/               # as 11 telas (Inicio, Adocao, DetalheAnimal, Rede…)
    ├── androidMain/             # implementação Android (data, botão voltar)
    ├── iosMain/                 # implementação iOS e MainViewController
    ├── jvmMain/                 # implementação desktop
    ├── commonTest/              # testes das regras de negócio
    └── jvmTest/                 # testes de interface
androidApp/                      # app Android (MainActivity, ícone, manifesto)
iosApp/                          # projeto Xcode do app iOS
desktopApp/                      # janela desktop e gerador das capturas de tela
```

## Sobre o Conexão PET

Programa institucional de extensão da Univali criado em 2024 e lançado oficialmente em
26/06/2025, no Campus Itajaí. Promove ações de sensibilização sobre bem-estar animal, atendimento
emergencial, adoção responsável e uma rede de apoio a tutores e protetores, em parceria com os
setores público e privado (ODS 12).

- Portal de extensão: https://portal.univali.br/extensao
- Contato: conexaopet@univali.br
- Instagram: [@conexaopetunivali](https://www.instagram.com/conexaopetunivali/)
