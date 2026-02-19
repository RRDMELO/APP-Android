# 🚗 Planejador de Viagens

[![Android](https://img.shields.io/badge/Android-24%2B-green.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.3.10-blue.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-2026.02.00-brightgreen.svg)](https://developer.android.com/jetpack/compose)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Um aplicativo Android moderno para calcular o custo estimado de viagens com base na distância, consumo do veículo e preço do combustível.

## 📱 Sobre o Projeto

O **Planejador de Viagens** é um aplicativo intuitivo que ajuda você a estimar o custo de combustível para suas viagens. Com uma interface limpa e moderna, o app guia o usuário através de um processo passo a passo para inserir as informações necessárias e calcular o custo total da viagem.

### ✨ Funcionalidades

- 📏 **Cálculo de Distância**: Insira a distância total da sua viagem
- ⛽ **Consumo do Veículo**: Informe o consumo médio do seu carro (km/L)
- 💰 **Preço do Combustível**: Atualize com o preço atual do combustível
- 🧮 **Cálculo Automático**: Resultado instantâneo do custo estimado
- 🎨 **Interface Moderna**: Design clean com Jetpack Compose
- 🔄 **Navegação Fluida**: Experiência de usuário otimizada com Navigation Component
- 📊 **Resultado Detalhado**: Visualização clara dos cálculos e valores

## 🏗️ Arquitetura

O projeto segue as melhores práticas de desenvolvimento Android moderno:

- **MVVM (Model-View-ViewModel)**: Separação clara de responsabilidades
- **Jetpack Compose**: UI declarativa e moderna
- **StateFlow**: Gerenciamento de estado reativo
- **Navigation Component**: Navegação type-safe entre telas
- **Material Design 3**: Seguindo as diretrizes de design do Google

### 📂 Estrutura do Projeto

```
app/src/main/java/com/dev/RRDMELO/planejadordeviagens/
├── model/
│   └── TripData.kt              # Modelo de dados da viagem
├── viewmodel/
│   └── TripPlannerViewModel.kt  # Lógica de negócio e gerenciamento de estado
├── ui/
│   ├── screens/
│   │   ├── WelcomeScreen.kt     # Tela de boas-vindas
│   │   ├── Step1DistanceScreen.kt    # Entrada de distância
│   │   ├── Step2ConsumptionScreen.kt # Entrada de consumo
│   │   ├── Step3FuelPriceScreen.kt   # Entrada de preço
│   │   └── ResultScreen.kt      # Exibição do resultado
│   ├── components/
│   │   ├── Buttons.kt           # Componentes de botões reutilizáveis
│   │   └── InputField.kt        # Componentes de entrada reutilizáveis
│   └── theme/
│       ├── Color.kt             # Paleta de cores
│       ├── Theme.kt             # Tema do aplicativo
│       └── Type.kt              # Tipografia
├── navigation/
│   ├── Screen.kt                # Definição de rotas
│   └── TripPlannerNavGraph.kt   # Configuração de navegação
└── MainActivity.kt              # Activity principal
```

## 🛠️ Tecnologias Utilizadas

### Core
- **Kotlin** 2.3.10
- **Android SDK** 24-36
- **Gradle** 9.0.1

### Jetpack
- **Compose BOM** 2026.02.00
- **Activity Compose** 1.12.4
- **Lifecycle Runtime KTX** 2.10.0
- **Lifecycle ViewModel Compose** 2.10.0
- **Navigation Compose** 2.9.7
- **Material3** (Compose)
- **Material Icons Extended**

### Testing
- **JUnit** 4.13.2
- **Espresso Core** 3.7.0
- **Compose UI Test** (JUnit4)

## 🚀 Como Executar

### Pré-requisitos

- Android Studio Ladybug (2024.2.1) ou superior
- JDK 11 ou superior
- Android SDK 24 ou superior
- Gradle 9.0.1 ou superior

### Passos

1. **Clone o repositório**
   ```bash
   git clone https://github.com/RRDMELO/planejador-de-viagens.git
   cd planejador-de-viagens
   ```

2. **Abra o projeto no Android Studio**
   - File > Open
   - Selecione a pasta do projeto
   - Aguarde a sincronização do Gradle

3. **Execute o aplicativo**
   - Conecte um dispositivo Android ou inicie um emulador
   - Clique em "Run" (▶️) ou pressione `Shift + F10`

### Build via Terminal

```bash
# Windows
.\gradlew assembleDebug

# Linux/Mac
./gradlew assembleDebug
```

O APK será gerado em: `app/build/outputs/apk/debug/`

## 🧪 Testes

### Executar Testes Unitários

```bash
.\gradlew test
```

### Executar Testes de Instrumentação

```bash
.\gradlew connectedAndroidTest
```

## 📋 Roadmap

- [ ] Adicionar suporte para múltiplas moedas
- [ ] Histórico de viagens calculadas
- [ ] Compartilhamento de resultados
- [ ] Modo escuro/claro
- [ ] Suporte para múltiplos idiomas
- [ ] Integração com mapas para cálculo automático de distância
- [ ] Comparação entre diferentes tipos de combustível
- [ ] Widget para tela inicial

## 🤝 Contribuindo

Contribuições são sempre bem-vindas! Sinta-se à vontade para:

1. Fazer um Fork do projeto
2. Criar uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abrir um Pull Request

Por favor, leia [BOAS_PRATICAS.md](BOAS_PRATICAS.md) para detalhes sobre nosso código de conduta e processo de submissão de pull requests.

## 📄 Documentação Adicional

- [Boas Práticas](BOAS_PRATICAS.md) - Guia de boas práticas do projeto
- [Checklist](CHECKLIST.md) - Checklist de desenvolvimento
- [Quick Start](QUICK_START.md) - Guia rápido de início
- [Summary](SUMMARY.md) - Resumo do projeto

## 👨‍💻 Autor

**RRDMELO**
- GitHub: [@RRDMELO](https://github.com/RRDMELO)

## 📝 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 🙏 Agradecimentos

- [Android Developers](https://developer.android.com/) - Documentação oficial
- [Jetpack Compose](https://developer.android.com/jetpack/compose) - Framework de UI
- [Material Design 3](https://m3.material.io/) - Sistema de design

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

**Desenvolvido com ❤️ usando Kotlin e Jetpack Compose**



