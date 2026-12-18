package OrangeBrew.Builders;

import OrangeBrew.Data.HopAddition;
import OrangeBrew.Data.Ingredient;
import net.datafaker.Faker;

import java.util.*;

public class HopAdditionBuilder {
    private final HopAddition hopAddition = new HopAddition();

    public HopAdditionBuilder withId(int id) {
        this.hopAddition.id = String.valueOf(id);
        return this;
    }

    public HopAdditionBuilder withName(String name) {
        this.hopAddition.name = name;
        return this;
    }

    public HopAdditionBuilder withAmount(double amount) {
        this.hopAddition.amount = amount;
        return this;
    }

    public HopAdditionBuilder withTime(int time) {
        this.hopAddition.time = time;
        return this;
    }

    public HopAddition build() {

        return hopAddition;
    }

    public static List<Integer> distributeHopAmount(int totalAmount, int additionCount) {
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("totalAmount должен быть больше 0");
        }
        if (additionCount <= 0) {
            throw new IllegalArgumentException("additionCount не может быть меньше 1");
        }
        if (totalAmount - additionCount < 0) {
            throw new IllegalArgumentException("additionCount не может быть больше totalAmount");
        }
        Faker faker = new Faker();
        int remainingAdditionsCount;
        int amount = 0;
        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= additionCount; i++) {
            remainingAdditionsCount = additionCount - i;
            if (remainingAdditionsCount == 0) {
                amount = totalAmount;
            } else {
                amount = faker.random().nextInt(1, totalAmount - remainingAdditionsCount);
                totalAmount -= amount;
            }
            list.add(amount);
        }
        return list;
    }

    public static Set<Integer> generateHopTimes(int boilTime, int additionsCount) {
        if (boilTime < 0) {
            throw new IllegalArgumentException("boilTime не может быть отрицательным");
        }
        if (boilTime < additionsCount - 1) {
            throw new IllegalArgumentException("boilTime не может быть меньше чем additionCount-1");
        }
        if (additionsCount < 1) {
            throw new IllegalArgumentException("additionCount не может быть меньше 1");
        }
        Faker faker = new Faker();
        Set<Integer> hopTimes = new TreeSet<>(Comparator.reverseOrder());
        while (hopTimes.size() < additionsCount) {
            hopTimes.add(faker.random().nextInt(0, boilTime));
        }
        return hopTimes;
    }

    public static Set<Integer> getSortedSet(int size) {
        Set<Integer> set = new TreeSet<>(Comparator.reverseOrder());
        for (int i = size - 1; i >= 0; i--) {
            set.add(i);
        }
        return set;
    }

    public static List<HopAddition> buildHopAdditions(Ingredient ingredient, int boilTime, int additionsCount) {
        List<HopAddition> hopAdditions = new ArrayList<>();
        List<Integer> amounts = distributeHopAmount((int) ingredient.amount, additionsCount);
        Set<Integer> times = generateHopTimes(boilTime, additionsCount);
        Iterator<Integer> iterator = times.iterator();
        int count = 1;
        for (Integer amount : amounts) {
            int time = iterator.next();
            hopAdditions.add(new HopAdditionBuilder().withName(ingredient.name).withAmount(amount).withTime(time).withId(count).build());
            count++;
        }
        return hopAdditions;
    }


}





