package teacherThread;

import sharedObject.BlackBoard;

import java.util.Scanner;

public class Teacher extends Thread {
    BlackBoard blackBoard;
    public Teacher(BlackBoard blackBoard) {
        this.blackBoard = blackBoard;
    }
    Scanner sc = new Scanner(System.in);
    String blackBoardNotes;
    public void run() {
        do{
            System.out.print("Teacher, write your notes to the BlackBoard: ");
            blackBoardNotes=sc.nextLine();
            blackBoard.writeOnBlackBoard(blackBoardNotes);
        }
        while(!("end".equalsIgnoreCase(blackBoardNotes)));
    }
}
