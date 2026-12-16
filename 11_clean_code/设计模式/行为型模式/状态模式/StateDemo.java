interface PlayerState {
    void pressPlay(Player player);
}

class PlayingState implements PlayerState {
    public void pressPlay(Player player) {
        System.out.println("暂停播放");
        player.setState(new PausedState());
    }
}

class PausedState implements PlayerState {
    public void pressPlay(Player player) {
        System.out.println("继续播放");
        player.setState(new PlayingState());
    }
}

class Player {
    private PlayerState state = new PausedState();

    void setState(PlayerState state) { this.state = state; }
    void pressPlay() { state.pressPlay(this); }
}

public class StateDemo {
    public static void main(String[] args) {
        Player player = new Player();
        player.pressPlay();
        player.pressPlay();
    }
}