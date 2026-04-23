package UI;

import javax.sound.sampled.*;
import java.io.File;

public class SoundManager {
    private static Clip clip;
    private static boolean isPlaying = false;

    public static void playMusic(String path) {
        try {
            if (isPlaying) return;

            File file = new File(path);
            AudioInputStream audio = AudioSystem.getAudioInputStream(file);

            clip = AudioSystem.getClip();
            clip.open(audio);

            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

            isPlaying = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopMusic() {
        try {
            if (clip != null) {
                clip.stop();
                clip.close();
                clip = null;
            }
            isPlaying = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}