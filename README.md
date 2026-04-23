# 🎧 Adapter Pattern - Sistema de Reprodução de Áudio

## 📌 Visão Geral

Este projeto é um **estudo prático do padrão de projeto Adapter** (Structural Design Pattern), utilizando um exemplo realista de um **sistema de reprodução de áudio** que suporta múltiplos formatos.

O Adapter é um padrão de projeto que permite que interfaces incompatíveis trabalhem juntas, convertendo a interface de uma classe em outra esperada pelo cliente.

---

## 🎯 Por que usar o Adapter?

### ✅ **Problema que resolve:**

1. **Incompatibilidade de interfaces** - Classes legadas com métodos diferentes
2. **Reutilização de código** - Usar bibliotecas externas sem modificação
3. **Acoplamento reduzido** - Desacoplar cliente de implementações específicas
4. **Manutenção facilitada** - Mudanças isoladas em adaptadores

### 💡 **Benefícios:**

- 🔄 Integração de sistemas legados com código moderno
- 🛡️ Princípio Open/Closed - aberto para extensão, fechado para modificação
- 📦 Reutilização sem modificar código original
- 🧩 Composição sobre herança
- 🎭 Polimorfismo sem quebra de compatibilidade

---

## 📋 Quando usar o Adapter?

### ✨ **Cenários de uso:**

1. **Sistemas legados**
   - Integrar código antigo sem refatoração
   - Exemplo: APIs antigas com nomenclaturas diferentes

2. **Bibliotecas externas**
   - Adaptar bibliotecas de terceiros à sua interface
   - Exemplo: Diferentes players de áudio

3. **Múltiplas implementações**
   - Suportar vários provedores/formatos
   - Exemplo: MP3, FLAC, WAV, OGG

4. **Evolução de interfaces**
   - Transição gradual entre versões
   - Manter compatibilidade com cliente

5. **Padrões de design**
   - Strategy com múltiplas implementações
   - Decorator que precisa adaptar componentes

### ❌ **Quando NÃO usar:**

- Quando simplesmente estender uma classe é suficiente
- Se há apenas uma implementação
- Quando o design pode ser simplificado

---

## 📁 Estrutura do Projeto

```
untitled/
├── src/
│   ├── Main.java                 # Demonstração do padrão
│   ├── MediaPlayer.java          # Interface alvo
│   ├── AudioPlayer.java          # Cliente que usa MediaPlayer
│   │
│   ├── MP3Player.java            # Classe legada MP3
│   ├── MP3Adapter.java           # Adaptador MP3
│   │
│   ├── FLACPlayer.java           # Classe legada FLAC
│   ├── FLACAdapter.java          # Adaptador FLAC
│   │
│   ├── WavPlayer.java            # Classe legada WAV
│   ├── WavAdapter.java           # Adaptador WAV
│   │
│   ├── OggPlayer.java            # Classe legada OGG
│   └── OggAdapter.java           # Adaptador OGG
└── README.md                      # Este arquivo
```

---

## 🏗️ Componentes do Padrão

### 1️⃣ **Interface Alvo (Target Interface)**
```java
public interface MediaPlayer {
    void play(String audioFileName);
}
```
- Define a interface que o cliente espera
- Padrão único e consistente

### 2️⃣ **Classes Legadas (Adaptee)**
```java
public class MP3Player {
    public void playMP3(String fileName) { ... }
}

public class FLACPlayer {
    public void playFLAC(String fileName) { ... }
}
```
- Código existente com interfaces diferentes
- Não podem ser modificadas (ou não queremos modificar)

### 3️⃣ **Adaptadores (Adapter)**
```java
public class MP3Adapter implements MediaPlayer {
    private MP3Player mp3Player;
    
    public MP3Adapter(MP3Player mp3Player) {
        this.mp3Player = mp3Player;
    }
    
    @Override
    public void play(String audioFileName) {
        if (audioFileName.endsWith(".mp3")) {
            mp3Player.playMP3(audioFileName);
        }
    }
}
```
- Implementa a interface alvo
- Contém instância do adaptado (composição)
- Converte chamadas entre interfaces

### 4️⃣ **Cliente (Client)**
```java
public class AudioPlayer {
    private MediaPlayer mediaPlayer;
    
    public AudioPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;
    }
    
    public void play(String fileName) {
        mediaPlayer.play(fileName);
    }
}
```
- Trabalha apenas com a interface alvo
- Desacoplado de implementações específicas

---

## 🎮 Como Usar

### Compilar o projeto:
```bash
cd src
javac *.java
```

### Executar:
```bash
java Main
```

### Saída esperada:
```
========================================
🎧 ADAPTER PATTERN - Sistema de Reprodução de Áudio
========================================

📝 Exemplo 1: Adaptando MP3Player
----------------------------------
🎵 Tocando arquivo MP3: musica.mp3

📝 Exemplo 2: Adaptando FLACPlayer
----------------------------------
🎼 Tocando arquivo FLAC: podcast.flac

📝 Exemplo 3: Testando com formato incorreto
----------------------------------
❌ Formato não suportado. Esperado: .mp3

📝 Exemplo 4: Adaptando WavPlayer (NOVO FORMATO)
----------------------------------
🔊 Tocando arquivo WAV: som.wav

📝 Exemplo 5: Adaptando OggPlayer (NOVO FORMATO)
----------------------------------
🎵 Tocando arquivo OGG: voz.ogg

📝 Exemplo 6: Polimorfismo com múltiplos adaptadores
----------------------------------
🎯 Reproduzindo playlist de 4 formatos diferentes:

🎵 Tocando arquivo MP3: musica.mp3
🎼 Tocando arquivo FLAC: album.flac
🔊 Tocando arquivo WAV: efeito.wav
🎵 Tocando arquivo OGG: podcast.ogg

📊 RESUMO DO PADRÃO ADAPTER:
----------------------------------
✅ 4 formatos diferentes adaptados sem alterar o cliente!
✅ Fácil adicionar novos formatos criando:
   • Uma classe Player legada (ex: MP4Player)
   • Um Adapter correspondente (ex: MP4Adapter)
   • Nenhuma alteração necessária no AudioPlayer ou Main!

========================================
✅ Padrão Adapter funcionando corretamente!
========================================
```

---

## 🔄 Fluxo de Execução

```
Main.java
    └── AudioPlayer (cliente)
            └── MediaPlayer (interface alvo)
                    ├── MP3Adapter ─→ MP3Player (legado)
                    ├── FLACAdapter ─→ FLACPlayer (legado)
                    ├── WavAdapter ─→ WavPlayer (legado)
                    └── OggAdapter ─→ OggPlayer (legado)
```

**Como funciona:**

1. Cliente cria um `AudioPlayer` com um adaptador
2. `AudioPlayer` chama `mediaPlayer.play(fileName)`
3. O adaptador converte para o método legado específico
4. Classe legada executa sua lógica original

---

## 📊 Exemplo Prático - Adicionando Novo Formato

Para adicionar suporte a um novo formato **MP4**:

### Passo 1: Criar a classe legada
```java
public class MP4Player {
    public void playMP4(String fileName) {
        System.out.println("🎬 Tocando arquivo MP4: " + fileName);
    }
}
```

### Passo 2: Criar o adaptador
```java
public class MP4Adapter implements MediaPlayer {
    private MP4Player mp4Player;
    
    public MP4Adapter(MP4Player mp4Player) {
        this.mp4Player = mp4Player;
    }
    
    @Override
    public void play(String audioFileName) {
        if (audioFileName.endsWith(".mp4")) {
            mp4Player.playMP4(audioFileName);
        } else {
            System.out.println("❌ Formato não suportado. Esperado: .mp4");
        }
    }
}
```

### Passo 3: Usar no Main
```java
MP4Player mp4Player = new MP4Player();
MediaPlayer mp4Adapter = new MP4Adapter(mp4Player);
AudioPlayer audioPlayer = new AudioPlayer(mp4Adapter);
audioPlayer.play("video.mp4");
```

**Resultado:** ✅ Novo formato adicionado **sem modificar nenhuma classe existente**!

---

## 🎓 Conceitos Aprendidos

### ✅ SOLID Principles Aplicados:

1. **Single Responsibility** - Cada adaptador só conversa com um player
2. **Open/Closed** - Aberto para novos adaptadores, fechado para modificação
3. **Liskov Substitution** - Qualquer adaptador pode substituir outro
4. **Interface Segregation** - Interface MediaPlayer é simples e específica
5. **Dependency Inversion** - AudioPlayer depende de abstração, não de implementações

### 💻 Técnicas de Programação:

- **Composição** - Adaptador contém instância do adaptado
- **Polimorfismo** - Diferentes implementações da mesma interface
- **Encapsulamento** - Detalhes legados escondidos
- **Method Chaining** - Criação fluida de adaptadores

---

## 🔍 Comparação: Com e Sem Adapter

### ❌ SEM Adapter (Acoplamento alto)
```java
// Cliente precisa conhecer todos os tipos
if (file.endsWith(".mp3")) {
    MP3Player mp3 = new MP3Player();
    mp3.playMP3(file);
} else if (file.endsWith(".flac")) {
    FLACPlayer flac = new FLACPlayer();
    flac.playFLAC(file);
}
// ... mais 50 else-ifs
```

### ✅ COM Adapter (Desacoplamento)
```java
// Cliente trabalha com abstração
MediaPlayer player = getAdapter(file);
AudioPlayer audioPlayer = new AudioPlayer(player);
audioPlayer.play(file);

// Fácil adicionar novos formatos sem tocar aqui!
```

---

## 📚 Relacionados

### Padrões Similares:

- **Decorator** - Adiciona responsabilidades (vs Adapter que adapta interfaces)
- **Proxy** - Controla acesso (vs Adapter que adapta interfaces)
- **Bridge** - Separa abstração de implementação
- **Facade** - Simplifica interface complexa

### Quando usar cada um:

| Padrão | Propósito | Uso |
|--------|-----------|-----|
| **Adapter** | Compatibilizar interfaces | Integrar código legado |
| **Decorator** | Adicionar funcionalidades | Estender comportamento |
| **Proxy** | Controlar acesso | Cache, lazy loading |
| **Facade** | Simplificar complexidade | API simples para subsistema |

---

## 🚀 Extensões Possíveis

Para aprofundar o conhecimento:

1. **Adapter com Factory** - Criar adaptadores dinamicamente
2. **Adapter com Strategy** - Selecionar estratégia em tempo de execução
3. **Adapter com Decorator** - Adaptar + adicionar funcionalidades
4. **Adapter genérico** - Usar Generics para adaptadores reutilizáveis
5. **Reflection Adapter** - Adaptar dinamicamente via reflection

---

## 📖 Resumo

| Aspecto | Detalhes |
|--------|----------|
| **Padrão** | Adapter (Structural) |
| **Problema** | Interfaces incompatíveis |
| **Solução** | Criar adaptador que implementa interface alvo |
| **Vantagem** | Flexibilidade, reuso, desacoplamento |
| **Desvantagem** | Código extra, possível complexidade |
| **Quando usar** | Integrar sistemas legados, bibliotecas externas |
| **Exemplo** | Múltiplos players de áudio (MP3, FLAC, WAV, OGG) |

---

## ✨ Conclusão

O padrão **Adapter** é essencial para trabalhar com código legado e integrar bibliotecas externas. Permite que você mantenha uma interface consistente para o cliente enquanto adapta implementações específicas por baixo.

**Chave:** Adapte interfaces, não o código existente! 🎯
