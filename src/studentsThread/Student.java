package studentsThread;

import sharedObject.BlackBoard;

public class Student extends Thread {
    BlackBoard blackBoard;
    String name;
    public Student(String name,BlackBoard blackBoard) {
        this.blackBoard = blackBoard;
        this.name=name;
    }
    public void run() {
            blackBoard.attendence();
            String blackBoardData;
            do{
                blackBoardData=blackBoard.readFromBlackBoard();
                System.out.println("Blackboard Data is read by '"+name+"' : "+blackBoardData);
            }
            while (!("end".equalsIgnoreCase(blackBoardData)));
    }
}
