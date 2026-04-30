
interface MediaPlayer {
    void play(String audioType, String fileName);
}

class AdvancedMediaPlayer implements MediaPlayer {
    public void play(String audioType, String fileName) {
        System.out.println("Playing " + audioType + " file: " + fileName);
    }
}

class MediaAdapter implements MediaPlayer {
    AdvancedMediaPlayer advancedPlayer = new AdvancedMediaPlayer();

    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("mp3")) {
            advancedPlayer.play("mp3", fileName);
        } else if (audioType.equalsIgnoreCase("vlc")) {
            advancedPlayer.play("vlc", fileName);
        }
    }
}

public class AdapterExample {
    public static void main(String[] args) {
        MediaPlayer player = new MediaAdapter();
        player.play("mp3", "song.mp3");
        player.play("vlc", "movie.vlc");
    }
}
