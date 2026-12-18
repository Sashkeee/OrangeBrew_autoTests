package OrangeBrew.Builders;

import OrangeBrew.Data.MashStep;
import net.datafaker.Faker;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Member;
import java.util.*;
import java.util.stream.Stream;

public class MashStepBuilder {
    private final MashStep mashStep = new MashStep();
    private final Faker faker = new Faker();
    private static final List<String> PAUSE_NAMES = List.of("Белковая", "Мальтозная", "Декстриновая", "Лютеиновая");

    public static Set<MashStep> buildMashSteps(int countOfSteps) {
        int count = countOfSteps;
        if (count < 1 || count > 44) {
            throw new IllegalArgumentException("Количество пауз должно быть больше нуля и меньше 45");
        }
        Set<MashStep> setOfMashSteps = new TreeSet<>(Comparator.comparingInt(step -> step.temp));
        while (setOfMashSteps.size() < count) {
            setOfMashSteps.add(new MashStepBuilder().withRandomTemp(35, 78).build());
        }
        return setOfMashSteps;
    }

    public MashStepBuilder() {
        mashStep.id = faker.idNumber().valid();
        mashStep.name = faker.selection().oneOf(PAUSE_NAMES);
        mashStep.temp = faker.number().numberBetween(35, 43);
        mashStep.duration = faker.number().numberBetween(5, 60);
    }

    public MashStepBuilder withName(String name) {
        mashStep.name = name;
        return this;
    }

    public MashStepBuilder withId(String id) {
        mashStep.id = id;
        return this;
    }

    public MashStepBuilder withTemp(int temp) {
        mashStep.temp = temp;
        return this;
    }

    public MashStepBuilder withDuration(double duration) {
        mashStep.duration = duration;
        return this;
    }

    public MashStepBuilder withRandomTemp(int min, int max) {
        mashStep.temp = faker.number().numberBetween(min, max + 1);
        return this;
    }

    public MashStep build() {
        return mashStep;
    }

}
