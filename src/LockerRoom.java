public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int n){
        if(n <1){
            throw new IllegalArgumentException("bad number");
        }
        lockers=new Locker[n];
        count=0;
    }

    public void addLocker(int size){
        if(count == lockers.length){
            throw new IllegalArgumentException("no place");
        }
        lockers[count]=new Locker(count+1, size);
        count++;
    }

    public Locker find(String name){
        for(int i=0; i<count; i++){
            if(!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)){
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student){
        if(student == null){
            throw new IllegalArgumentException("no student");
        }
        if(find(student.getName()) != null){
            throw new IllegalArgumentException(student.getName()+" already has a locker");
        }
        Locker best=null;
        for(int i=0; i<count; i++){
            Locker now=lockers[i];
            if(now.isFree() && now.getSize() >= student.getSizeBag()){
                if(best == null || now.getSize() < best.getSize()){
                    best=now;
                }
            }
        }
        if(best == null){
            throw new IllegalArgumentException("no free locker for "+student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name){
        Locker locker=find(name);
        if(locker == null){
            throw new IllegalArgumentException(name+" has no locker");
        }
        locker.take();
        return locker;
    }

    public String getAllText(boolean report){
        String text="";
        for(int i=0; i<count; i++){
            if(report){
                text=text+lockers[i].toReportLine();
            } else {
                text=text+lockers[i].toString();
            }
            if(i < count-1){
                text=text+"\n";
            }
        }
        return text;
    }

    public String getReport(){
        int busy=0;
        int freeL=0;
        int busyL=0;
        int bagsL=0;
        for(int i=0; i<count; i++){
            if(lockers[i].isFree()){
                freeL=freeL+lockers[i].getSize();
            } else {
                busy++;
                busyL=busyL+lockers[i].getSize();
                bagsL=bagsL+lockers[i].getOwner().getSizeBag();
            }
        }
        String text=getAllText(true)+"\n";
        text=text+"Occupied lockers: "+busy+" of "+count+"\n";
        text=text+"Free volume: "+freeL+" l\n";
        text=text+"Occupied volume: "+busyL+" l (bags "+bagsL+" l, empty "+(busyL-bagsL)+" l)";
        return text;
    }
}



