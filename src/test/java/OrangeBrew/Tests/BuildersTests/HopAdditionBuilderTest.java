package OrangeBrew.Tests.BuildersTests;

import OrangeBrew.Builders.HopIngredientBuilder;
import OrangeBrew.Data.HopAddition;
import OrangeBrew.Data.Ingredient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.function.Executable;

import java.util.*;

import static OrangeBrew.Builders.HopAdditionBuilder.*;

public class HopAdditionBuilderTest {

    @ParameterizedTest
    @CsvSource({"100,101", "50,51", "1,2"})
    public void checkValidSorting(int boilTime, int additionsCount) {
        Set<Integer> set = Assertions.assertDoesNotThrow(() -> generateHopTimes(boilTime, additionsCount));
        Assertions.assertEquals(additionsCount, set.size());
        Assertions.assertIterableEquals(getSortedSet(additionsCount), set);
    }

    @ParameterizedTest
    @CsvSource({"-1, 10, boilTime не может быть отрицательным",
            "5, 7, boilTime не может быть меньше чем additionCount-1",
            "1, -1, additionCount не может быть меньше 1",
            "50, 0, additionCount не может быть меньше 1"})
    public void generateInvalidHopTimes(int boilTime, int additionsCount, String exceptionMessage) {
        Exception exception = Assertions.assertThrows
                (IllegalArgumentException.class, () -> generateHopTimes(boilTime, additionsCount));
        Assertions.assertEquals(exceptionMessage, exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"1,1", "100,1", "100,100", "100,5"})
    public void validDistributeHopAmountTest(int totalAmount, int counts) {
        List<Integer> list = distributeHopAmount(totalAmount, counts);
        Assertions.assertEquals(totalAmount, list.stream().mapToInt(Integer::intValue).sum());
        Assertions.assertEquals(counts, list.size());
        Assertions.assertFalse(list.contains(0));
    }

    @ParameterizedTest
    @CsvSource({"0,1, totalAmount должен быть больше 0",
            "100, 0, additionCount не может быть меньше 1",
            "100, 101, additionCount не может быть больше totalAmount"})
    public void invalidDistributeHopAmountTest(int totalAmount, int additionCount, String exceptionMessage) {
        Exception exception = Assertions.assertThrows
                (IllegalArgumentException.class, () -> distributeHopAmount(totalAmount, additionCount));
        Assertions.assertEquals(exceptionMessage, exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({"0,1", "60,61", "100,50"})
    public void generateValidHopTimes(int boilTime, int additionsCount) {
        Set<Integer> set = Assertions.assertDoesNotThrow(() -> generateHopTimes(boilTime, additionsCount));
        Assertions.assertEquals(additionsCount, set.size());
    }

    @Test
    public void hopAdditionBuilderTest() {
        Ingredient ingredient = new HopIngredientBuilder().withAmount(3).withName("Cascade").build();
        List<HopAddition> list = buildHopAdditions(ingredient, 2, 3);
        Assertions.assertEquals(3, list.size());
        Assertions.assertAll ("Проверка трёх внесений хмеля Cascade",
                ()-> Assertions.assertEquals(1, list.get(0).amount),
                ()-> Assertions.assertEquals("Cascade", list.get(0).name),
                ()-> Assertions.assertEquals("1", list.get(0).id),
                ()-> Assertions.assertEquals(2 ,list.get(0).time),

                ()-> Assertions.assertEquals(1, list.get(1).amount),
                ()-> Assertions.assertEquals("Cascade", list.get(1).name),
                ()-> Assertions.assertEquals("2", list.get(1).id),
                ()-> Assertions.assertEquals(1 ,list.get(1).time),

                ()-> Assertions.assertEquals(1, list.get(2).amount),
                ()-> Assertions.assertEquals("Cascade", list.get(2).name),
                ()-> Assertions.assertEquals("3", list.get(2).id),
                ()-> Assertions.assertEquals(0 ,list.get(2).time));

    }

    @ParameterizedTest
    @CsvSource({"50, Cascade, 60, 5", "5, Citra, 4, 5", "100, Golden, 20, 2"})
    public void hopAdditionBuilderTestImprove(int amount, String hopName, int boilTime, int additionsCount) {
        Ingredient ingredient = new HopIngredientBuilder().withAmount(amount).withName(hopName).build();
        List<HopAddition> list = buildHopAdditions(ingredient, boilTime, additionsCount);
        List<Executable> checks = new ArrayList<>();
        int count = 1;
        for (HopAddition hopAddition : list) {
            int finalCount = count;
            checks.add (()->Assertions.assertEquals(hopName, hopAddition.name,
                    ()-> String.format ("Проверка имени добавленного хмеля%n Должен быть %s%n Добавляется %s", hopName, hopAddition.name)));
            checks.add (()->Assertions.assertTrue(hopAddition.amount >0,
                    ()->String.format("Добавление №%d %n Масса хмеля %s должна быть больше 0%n Фактическая масса: %.1f г", finalCount, hopAddition.name, hopAddition.amount)));
            checks.add (()->Assertions.assertEquals(String.valueOf(finalCount), hopAddition.id,
                    ()->String.format ("Проверка номера добавления%n Ожидается: %s%n Текущий: %s", finalCount, hopAddition.id)));
            checks.add (()->Assertions.assertTrue(hopAddition.time >= 0 && hopAddition.time<=boilTime,
                    ()-> String.format("Проверка времени внесения%n Время %d не должно быть меньше 0 и больше %s",hopAddition.time, boilTime)));
            if (finalCount != list.size()) {
                checks.add(() -> Assertions.assertTrue(list.get(finalCount - 1).time > list.get(finalCount).time,
                        ()-> String.format("Проверка времени внесения на порядок по убыванию%n Время %d должно быть больше, чем %s", list.get(finalCount - 1).time, list.get(finalCount).time)));
            }
            count++;
        }
        checks.add (()->Assertions.assertEquals(additionsCount, list.size(),
                ()->String.format("Количество внесений хмеля должно совпадать с заданным%n Заданное: %d%nФактическое: %s", additionsCount, list.size())));
        checks.add (()-> Assertions.assertEquals(amount, list.stream().mapToDouble(step -> step.amount).sum(),
                ()-> String.format("Сумма всех внесений хмеля должна быть %d%nФактическое значение суммы: %.1f", amount, list.stream().mapToDouble(step -> step.amount).sum())));
        Assertions.assertAll(checks);


    }
}
