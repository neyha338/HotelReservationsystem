import java.io.*;
import java.util.*;

class Room {
    int no; boolean booked=false;
    Room(int n){no=n;}
}

public class HotelSystem {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        Room[] r={new Room(1),new Room(2),new Room(3)};

        while(true){
            System.out.println("1 Book 2 View 3 Exit");
            int ch=sc.nextInt();

            if(ch==1){
                int n=sc.nextInt();
                if(!r[n-1].booked){
                    r[n-1].booked=true;
                    FileWriter fw=new FileWriter("booking.txt",true);
                    fw.write("Room "+n+" booked\n");
                    fw.close();
                }
            }
            else if(ch==2){
                for(Room x:r)
                    System.out.println(x.no+" "+(x.booked?"Booked":"Free"));
            }
            else break;
        }
    }
}