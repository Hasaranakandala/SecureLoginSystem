package scanner;

import java.util.Scanner;

public class Input {
    private Scanner sc;

    public Input(){


         this.sc= new Scanner(System.in);


    }
    protected String readString(){
        return this.sc.nextLine();

    }




}
