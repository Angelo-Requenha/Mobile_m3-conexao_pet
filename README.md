# Conexão PET – aplicativo de apoio ao programa de extensão da Univali

Protótipo de aplicativo móvel feito em React Native para o **Conexão PET**, programa institucional
de extensão da Univali voltado ao bem-estar animal, à adoção responsável e ao atendimento de
animais em situação de risco.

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
| React Native | 0.88 |
| Expo SDK | 58 |
| Expo Router | navegação por arquivos (`src/app/`) com abas e pilha |
| React Context + `useState` | estado global em memória |
| Linguagem | JavaScript |

O protótipo **não tem back-end**. Todos os dados ficam em memória e voltam ao estado inicial
quando o app é fechado. Os animais, ocorrências, lares e parceiros são fictícios, apenas para
demonstração.

## Como executar

Pré-requisitos: [Node.js](https://nodejs.org/) (versão LTS) e o app **Expo Go** no celular
(Android ou iOS).

```bash
git clone https://github.com/Angelo-Requenha/Mobile_m3-conexao_pet.git
cd Mobile_m3-conexao_pet/conexao-pet
npm install
npx expo start
```

- **No celular:** leia o QR Code que aparece no terminal com o Expo Go. O celular e o computador
  precisam estar na mesma rede Wi-Fi.
- **No navegador:** `npx expo start --web`.
- **No emulador Android:** com o emulador do Android Studio aberto, pressione `a` no terminal do
  `npx expo start`.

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

- `conexao-pet/` – código-fonte do aplicativo (projeto Expo)
- `relatorio/` – relatório do trabalho em PDF e capturas das telas

Dentro de `conexao-pet/`:

```text
src/
├── app/                      # telas (cada arquivo é uma rota do Expo Router)
│   ├── _layout.js            # pilha principal + provedor de estado
│   ├── (tabs)/               # abas: index (Início), adocao, resgate, rede
│   ├── animal/[id].js        # ficha do animal
│   ├── adotar/[id].js        # formulário de adoção
│   ├── cadastrar-animal.js
│   ├── solicitacoes.js
│   ├── nova-ocorrencia.js
│   ├── ocorrencia/[id].js
│   └── cadastrar-lar.js
├── components/ui.js          # componentes reutilizáveis (Card, Botao, Campo, Selo…)
├── context/AppContext.js     # estado global em memória e regras de negócio
├── data/dadosIniciais.js     # dados fictícios de demonstração
└── theme.js                  # cores e estilos compartilhados
```

## Sobre o Conexão PET

Programa institucional de extensão da Univali criado em 2024 e lançado oficialmente em
26/06/2025, no Campus Itajaí. Promove ações de sensibilização sobre bem-estar animal, atendimento
emergencial, adoção responsável e uma rede de apoio a tutores e protetores, em parceria com os
setores público e privado (ODS 12).

- Portal de extensão: https://portal.univali.br/extensao
- Contato: conexaopet@univali.br
- Instagram: [@conexaopetunivali](https://www.instagram.com/conexaopetunivali/)
