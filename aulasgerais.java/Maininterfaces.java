/*
Aula: Dominando Interfaces e Lambda em Java - Introdução a Interfaces
REPRODUTOR DE MÍDIA (MUSICPLAYER, VIDEOPLAYER, COMPUTER, SMARTPHONE E MUSICBOX)

Considere:
Parte A - Criar as interfaces MusicPlayer e VideoPlayer definindo contratos de comportamento (playMusic, pauseMusic, stopMusic / playVideo, pauseVideo, stopVideo).
Parte B - Implementar essas interfaces em diferentes dispositivos: Computer e Smartphone implementam ambas (múltiplas interfaces), enquanto MusicBox implementa apenas MusicPlayer.
Parte C - Demonstrar o polimorfismo via Interfaces na classe MainInterfaces, passando diferentes objetos para os métodos runMusic(MusicPlayer) e runVideo(VideoPlayer).

LÓGICA APLICADA:
// Diferente da herança (onde uma classe só pode ter 1 mãe via 'extends'), uma classe pode assinar vários contratos usando 'implements' (ex: Computer implements MusicPlayer, VideoPlayer).
// Os métodos runMusic() e runVideo() não precisam saber qual aparelho está sendo usado; eles apenas exigem que o objeto cumpra o contrato da interface esperada.
*/

interface MusicPlayer {
    void playMusic();
    void pauseMusic();
    void stopMusic();
}

interface VideoPlayer {
    void playVideo();
    void pauseVideo();
    void stopVideo();
}

class Computer implements MusicPlayer, VideoPlayer {
    @Override
    public void playMusic() {
        System.out.println("O computador está tocando a música");
    }

    @Override
    public void pauseMusic() {
        System.out.println("O computador pausou a música");
    }

    @Override
    public void stopMusic() {
        System.out.println("O computador parou a música");
    }

    @Override
    public void playVideo() {
        System.out.println("O computador está reproduzindo o vídeo");
    }

    @Override
    public void pauseVideo() {
        System.out.println("O computador pausou o vídeo");
    }

    @Override
    public void stopVideo() {
        System.out.println("O computador parou o vídeo");
    }
}

class Smartphone implements MusicPlayer, VideoPlayer {
    @Override
    public void playMusic() {
        System.out.println("O smartphone está tocando a música");
    }

    @Override
    public void pauseMusic() {
        System.out.println("O smartphone pausou a música");
    }

    @Override
    public void stopMusic() {
        System.out.println("O smartphone parou a música");
    }

    @Override
    public void playVideo() {
        System.out.println("O smartphone está reproduzindo o vídeo");
    }

    @Override
    public void pauseVideo() {
        System.out.println("O smartphone pausou o vídeo");
    }

    @Override
    public void stopVideo() {
        System.out.println("O smartphone parou o vídeo");
    }
}

class MusicBox implements MusicPlayer {
    @Override
    public void playMusic() {
        System.out.println("A caixa de som está tocando a música");
    }

    @Override
    public void pauseMusic() {
        System.out.println("A caixa de som pausou a música");
    }

    @Override
    public void stopMusic() {
        System.out.println("A caixa de som parou a música");
    }
}

public class Maininterfaces {
    public static void main(String[] args) {
        MusicPlayer musicPlayer = new Computer();
        runMusic(musicPlayer);
        runVideo(new Computer());

        System.out.println("---");

        runMusic(new Smartphone());
        runVideo(new Smartphone());

        System.out.println("---");

        runMusic(new MusicBox());
    }

    public static void runMusic(MusicPlayer musicPlayer) {
        musicPlayer.playMusic();
    }

    public static void runVideo(VideoPlayer videoPlayer) {
        videoPlayer.playVideo();
    }
}