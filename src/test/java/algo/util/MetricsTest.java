package algo.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MetricsTest {
    @Test
    void enterExitAndMaxDepth() {
        Metrics m = new Metrics();
        m.enter(); m.enter();
        assertEquals(2, m.maxDepth);
        m.exit(); m.exit();
    }
}
