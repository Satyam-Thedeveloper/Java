package Lab_6_interface;


interface Playable {
    void play();
    void stop();
}

interface VolumeControl {
    void setVolume(int level);
}

class AudioPlayer implements Playable, VolumeControl {

    public void play() {
        System.out.println("Audio is playing");
    }

    public void stop() {
        System.out.println("Audio stopped");
    }

    public void setVolume(int level) {
        if (level >= 0 && level <= 100) {
            System.out.println("Audio Volume: " + level);
        } else {
            System.out.println("Invalid volume! Enter 0 to 100.");
        }
    }
}

class VideoPlayer implements Playable {

    public void play() {
        System.out.println("Video is playing");
    }

    public void stop() {
        System.out.println("Video stopped");
    }
}

public class Task7 {
    public static void main(String[] args) {

        AudioPlayer audio = new AudioPlayer();

        audio.play();
        audio.setVolume(75);
        audio.stop();

        System.out.println();

        VideoPlayer video = new VideoPlayer();

        video.play();
        video.stop();

        System.out.println();

        audio.setVolume(120);
    }
}

