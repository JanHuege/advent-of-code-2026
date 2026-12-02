import de.huege.day2.Day02Solver;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class Day2Test {

    @Test
    public void shouldSolvePart1() {
        assertThat(new Day02Solver().solvePart1(true)).isEqualTo(11);
    }

    @Test
    public void shouldSolvePart2() {
        assertThat(new Day02Solver().solvePart2(true)).isEqualTo(31);
    }
}
