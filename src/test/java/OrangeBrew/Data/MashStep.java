package OrangeBrew.Data;

public class MashStep {
    public String id;
    public String name;
    public int temp;
    public double duration;


    @Override
    public String toString() {
        return "MashStep{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", temp=" + temp +
                ", duration=" + duration +
                '}';
    }
}
