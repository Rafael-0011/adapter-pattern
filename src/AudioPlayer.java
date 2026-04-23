// Classe AudioPlayer que trabalha com a interface MediaPlayer
public class AudioPlayer {
    private MediaPlayer mediaPlayer;

    public AudioPlayer(MediaPlayer mediaPlayer) {
        this.mediaPlayer = mediaPlayer;
    }

    public void play(String fileName) {
        mediaPlayer.play(fileName);
    }
}

