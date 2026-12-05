# Proffy Mobile — Tela Home (Trabalho 4)

Entrega do **Trabalho 4** do aplicativo Android **Proffy**, contendo a implementação da tela inicial (**Tela Home**) e a integração de navegação para a tela de listagem de professores já existente (`TeacherListActivity`), preservando integralmente a implementação original da listagem.

## Demonstração da navegação

<video src="docs/navegacao.mp4" controls width="320"></video>

[Assistir demonstração da navegação](docs/navegacao.mp4)

## O que foi implementado

- **Layout `activity_home.xml`:** construído com `ConstraintLayout`, organizado em cabeçalho roxo com cantos inferiores arredondados (`CircleImageView` para a foto de perfil, nome do usuário, botão de logout e ilustração centralizada), corpo com saudação e dois `MaterialCardView` lado a lado (`layout_weight="1"`) para as ações **"Estudar"** e **"Dar aulas"**, além do rodapé com o contador de conexões realizadas.
- **Lógica em `HomeActivity.kt`:** uso de `ViewBinding` (`ActivityHomeBinding`), configuração de `EdgeToEdge` com tratamento de `WindowInsets`, navegação via `Intent` explícita para `TeacherListActivity` ao tocar em **"Estudar"** (mantendo o retorno à Home pelo botão Voltar do sistema) e exibição de feedback via `Toast` nos botões **"Dar aulas"** e **logout**.
- **Configuração no `AndroidManifest.xml`:** registro da `HomeActivity` como tela inicial (`MAIN` / `LAUNCHER`) do aplicativo, removendo o filtro de launcher duplicado das demais activities.

## Arquivos criados e alterados

- `app/src/main/java/com/rafael/proffy/ui/home/HomeActivity.kt` *(criado)*
- `app/src/main/res/layout/activity_home.xml` *(criado)*
- `app/src/main/res/drawable/bg_header_home.xml` *(criado)*
- `app/src/main/res/drawable/bg_logout_button.xml` *(criado)*
- `app/src/main/res/drawable/ic_power.xml` *(criado)*
- `app/src/main/res/drawable/ic_heart.xml` *(criado)*
- `app/src/main/AndroidManifest.xml` *(alterado)*
