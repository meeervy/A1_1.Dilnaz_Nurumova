public class Locker {
    private int numb;
    private int size;
    private Student owner;

    public Locker(int numb, int size){
        if(numb < 1){
            throw new IllegalArgumentException("bad number");
        }
        if(size <1 || size > 100){
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.numb=numb;
        this.size=size;
        this.owner=null;
    }
    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student){
        if(student == null){
            throw new IllegalArgumentException("no student");
        }
        if(owner != null){
            throw new IllegalArgumentException("locker "+numb+" is busy");
        }
        if(student.getSizeBag() > size){
            throw new IllegalArgumentException("bag is too big");
        }
        owner=student;
    }

    public void take(){
        if(owner == null){
            throw new IllegalArgumentException("locker "+numb+" is empty");
        }
        owner=null;
    }
    public int getEmptySpace() {
        if (owner == null) {
            return size;
        }
        return size - owner.getSizeBag();
    }

    public int getNumb() {
        return numb;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    @Override
    public String toString(){
        if(isFree()){
            return "Locker "+numb+" ("+size+" l): free";
        }
        return "Locker "+numb+" ("+size+" l): "+owner.getName()+", bag "+owner.getSizeBag()+" l";
    }

    public String toReportLine(){
        if(isFree()){
            return toString();
        }
        return toString()+", empty "+getEmptySpace()+" l";
    }
}