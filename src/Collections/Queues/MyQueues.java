package Collections.Queues;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class MyQueues {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Queue<String> spotify = new LinkedList<>();
        spotify.add("song a");
        spotify.offer("song b");
        spotify.add("song c");
        spotify.offer("song d");
        spotify.offer("song e");
        spotify.offer("song f");
        spotify.offer("song g");
        spotify.offer("song h");
        spotify.offer("song i");
        spotify.offer("song j");
        String curr_song=sc.nextLine();
        if(curr_song.equals("add")){
            System.out.println("enter song name");
            String song=sc.nextLine();
            spotify.add(song);
            System.out.println("song added");
        }
        else if(curr_song.equals("remove")){
            spotify.remove();
            System.out.println("song removed");
        }
        else {
            System.out.println("invalid entry");
        }
        //System.out.println(q.poll());
        System.out.println("current song is");
        System.out.println(spotify.element());
        //System.out.println(q.remove());
        System.out.println(spotify);
        //q.clear();
       // System.out.println(q.remove());
       // System.out.println(spotify.poll());
        //q.offer(10);
        //q.offer(20);
        System.out.println(spotify.peek());
    }
}
