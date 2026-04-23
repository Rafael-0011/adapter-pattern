// Classe Main que demonstra o padrão Adapter em ação
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("🎧 ADAPTER PATTERN - Sistema de Reprodução de Áudio");
        System.out.println("========================================\n");

        // Demonstração 1: Usando MP3Player com MP3Adapter
        System.out.println("📝 Exemplo 1: Adaptando MP3Player");
        System.out.println("----------------------------------");
        MP3Player mp3Player = new MP3Player();
        MediaPlayer mp3Adapter = new MP3Adapter(mp3Player);
        AudioPlayer audioPlayer1 = new AudioPlayer(mp3Adapter);
        audioPlayer1.play("musica.mp3");
        System.out.println();

        // Demonstração 2: Usando FLACPlayer com FLACAdapter
        System.out.println("📝 Exemplo 2: Adaptando FLACPlayer");
        System.out.println("----------------------------------");
        FLACPlayer flacPlayer = new FLACPlayer();
        MediaPlayer flacAdapter = new FLACAdapter(flacPlayer);
        AudioPlayer audioPlayer2 = new AudioPlayer(flacAdapter);
        audioPlayer2.play("podcast.flac");
        System.out.println();

        // Demonstração 3: Testando com formato incorreto
        System.out.println("📝 Exemplo 3: Testando com formato incorreto");
        System.out.println("----------------------------------");
        audioPlayer1.play("arquivo.txt");
        System.out.println();

        // Demonstração 4: Polimorfismo em ação
        System.out.println("📝 Exemplo 4: Polimorfismo com diferentes adaptadores");
        System.out.println("----------------------------------");
        MediaPlayer[] players = new MediaPlayer[]{
            new MP3Adapter(new MP3Player()),
            new FLACAdapter(new FLACPlayer())
        };

        String[] arquivos = {"canção.mp3", "sinfonia.flac"};

        for (int i = 0; i < players.length; i++) {
            AudioPlayer player = new AudioPlayer(players[i]);
            player.play(arquivos[i]);
        }

        System.out.println("\n========================================");
        System.out.println("✅ Padrão Adapter funcionando corretamente!");
        System.out.println("========================================");
    }
}

