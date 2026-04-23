// O ADAPTADOR: faz adaptar MP3Player para a interface MediaPlayer
public class MP3Adapter implements MediaPlayer {
    private MP3Player mp3Player;

    public MP3Adapter(MP3Player mp3Player) {
        this.mp3Player = mp3Player;
    }

    @Override
    public void play(String audioFileName) {
        // Adapta o método play() para o método playMP3() da classe legada
        if (audioFileName.endsWith(".mp3")) {
            mp3Player.playMP3(audioFileName);
        } else {
            System.out.println("❌ Formato não suportado. Esperado: .mp3");
        }
    }
}

