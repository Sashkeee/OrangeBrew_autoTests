package OrangeBrew.Data;

import java.util.List;

public class HopAddition {
    public String id;
    public String name;
    public double amount;
    public int time;

    @Override
    public String toString() {
        return "HopAddition{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", amount=" + amount +
                ", time=" + time +
                '}';
    }
}
