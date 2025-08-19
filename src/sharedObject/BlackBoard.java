package sharedObject;

public class BlackBoard {
    private String blackBoardNote;
    private Integer attendence=0;
    private Integer counter=0;

    public synchronized void writeOnBlackBoard(String blackBoardNote) {
        while(counter!=0)
            try{wait();}catch (InterruptedException e){};
        this.blackBoardNote=blackBoardNote;
        counter=attendence;
        notifyAll();
    }

    public synchronized String readFromBlackBoard() {
        while (counter==0)
            try {wait();}catch (InterruptedException e){};
        String temp=blackBoardNote;
        counter--;
        if(counter==0)
            notify();
        return temp;
    }

    public void attendence() {
        attendence++;
    }
}
