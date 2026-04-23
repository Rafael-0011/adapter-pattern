// O ADAPTADOR: faz adaptar FLACPlayer para a interface MediaPlayer
public class FLACAdapter implements MediaPlayer {
    private FLACPlayer flacPlayer;

    public FLACAdapter(FLACPlayer flacPlayer) {
        this.flacPlayer = flacPlayer;
    }

    @Override
    public void play(String audioFileName) {
        // Adapta o método play() para o método playFLAC() da classe legada
        if (audioFileName.endsWith(".flac")) {
            flacPlayer.playFLAC(audioFileName);
        } else {
            System.out.println("❌ Formato não suportado. Esperado: .flac");
        }
    }
}

