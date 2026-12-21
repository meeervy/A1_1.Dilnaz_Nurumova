public class Student {
    private String name;
    private int sizeBag;

    public Student(String name, int sizeBag){
        if(name == null || name.trim().equals("")){
            throw new IllegalArgumentException("empty name");
        }
        this.name=name;
        setSizeBag(sizeBag);
    }

    public void setSizeBag(int size){
        if(size <1 || size > 100){
            throw new IllegalArgumentException("nooooo");
        }
        this.sizeBag=size;
    }

    public String getName() {
        return name;
    }

    public int getSizeBag() {
        return sizeBag;
    }
}
