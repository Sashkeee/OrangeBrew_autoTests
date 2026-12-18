package OrangeBrew.Tests.BuildersTests;

import OrangeBrew.Data.MashStep;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;

import static OrangeBrew.Builders.MashStepBuilder.buildMashSteps;

public class MashStepBuilderTest {
    @Test
    void buildMashStepsThrowException(){
        Exception exception = Assertions.assertThrows (IllegalArgumentException.class, () -> {buildMashSteps(45);});
        Assertions.assertEquals("Количество пауз должно быть больше нуля и меньше 45", exception.getMessage());
    }
    @ParameterizedTest
    @ValueSource (ints = {1,2,20,43,44})
    void buildMashStepsCountTest (int count) {
        Set<MashStep> testMashSteps = buildMashSteps(count);
        Assertions.assertEquals(count, testMashSteps.size());
    }
    @ParameterizedTest
    @ValueSource (ints = {-1,0,45})
    void buildMashStepsUnavailableCountTest(int count) {
        Assertions.assertThrows (IllegalArgumentException.class, () -> buildMashSteps(count));
    }

}
