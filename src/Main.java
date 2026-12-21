import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        LockerRoom room=null;
        try{
            int n=readNumber(sc.nextLine().trim());
            room=new LockerRoom(n);
        } catch(Exception e){
            System.out.println("Error: "+e.getMessage());
            return;
        }

        if(!sc.hasNextLine()){
            System.out.println("Error: no sizes");
            return;
        }
        String[] sizes=sc.nextLine().trim().split("\\s+");
        for(int i=0; i<sizes.length; i++){
            try{
                room.addLocker(readNumber(sizes[i]));
            } catch(Exception e){
                System.out.println("Error: "+e.getMessage());
            }
        }
        System.out.println(room.getAllText(false));

        while(sc.hasNextLine()){
            String line=sc.nextLine().trim();
            if(line.equals("")){
                continue;
            }
            if(line.equals("exit")){
                break;
            }
            doCommand(room, line);
        }
    }

    public static void doCommand(LockerRoom room, String line){
        String[] words=line.split("\\s+");
        try{
            String command=words[0];
            if(command.equals("put")){
                checkWords(words, 3);
                Student student=new Student(words[1], readNumber(words[2]));
                Locker locker=room.put(student);
                System.out.println(student.getName()+" -> locker "+locker.getNumb()+" ("+locker.getSize()+" l)");
            } else if(command.equals("take")){
                checkWords(words, 2);
                Locker locker=room.take(words[1]);
                System.out.println(words[1]+" took the bag from locker "+locker.getNumb());
            } else if(command.equals("where")){
                checkWords(words, 2);
                Locker locker=room.find(words[1]);
                if(locker == null){
                    throw new IllegalArgumentException(words[1]+" has no locker");
                }
                System.out.println(words[1]+": locker "+locker.getNumb());
            } else if(command.equals("status")){
                System.out.println(room.getAllText(false));
            } else if(command.equals("report")){
                System.out.println(room.getReport());
            } else if(command.equals("day")){
                checkWords(words, 2);
                runDay(words[1]);
            } else {
                throw new IllegalArgumentException("bad command");
            }
        } catch(Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void runDay(String code){
        if(code.length() != 6){
            throw new IllegalArgumentException("need 6 digits");
        }
        for(int i=0; i<6; i++){
            char ch=code.charAt(i);
            if(ch <'0' || ch > '9'){
                throw new IllegalArgumentException("need only digits");
            }
        }
        LockerRoom room=new LockerRoom(6);
        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        for(int i=0; i<6; i++){
            int digit=code.charAt(i)-'0';
            int bag=(digit+1)*5;
            doCommand(room, "put S"+(i+1)+" "+bag);
        }
        doCommand(room, "take S2");
        doCommand(room, "take S5");
        doCommand(room, "put S7 40");
        doCommand(room, "put S8 15");
        doCommand(room, "report");
    }

    public static void checkWords(String[] words, int need){
        if(words.length != need){
            throw new IllegalArgumentException("bad command");
        }
    }

    public static int readNumber(String text){
        try{
            return Integer.parseInt(text);
        } catch(NumberFormatException e){
            throw new IllegalArgumentException(text+" is not a number");
        }
    }
}