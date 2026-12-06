package com.seriousandroid.input;

import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.Assert.*;

public class NetricsaInputStateTest {
    private final NetricsaInputState input = new NetricsaInputState();
    private final List<Integer> actions = new ArrayList<>();
    private static final int PAGE = 34, NEXT = 221;

    @Test public void keyHoldAndRepeatOnlyEmitOnce() {
        input.key(1, PAGE, true, false, 0, actions::add);
        input.key(1, PAGE, true, true, 500, actions::add);
        input.key(1, PAGE, true, false, 600, actions::add);
        input.key(1, PAGE, false, false, 700, actions::add);
        input.key(1, PAGE, true, false, 710, actions::add);
        assertEquals(Arrays.asList(PAGE, PAGE), actions);
    }
    @Test public void overlappingDigitalAndAnalogAreOnePress() {
        input.key(1, PAGE, true, false, 0, actions::add);
        input.motion(Collections.singleton(PAGE), 20, actions::add);
        input.key(1, PAGE, false, false, 500, actions::add);
        input.motion(Collections.singleton(PAGE), 600, actions::add);
        input.motion(Collections.emptySet(), 700, actions::add);
        input.motion(Collections.singleton(PAGE), 900, actions::add);
        assertEquals(Arrays.asList(PAGE, PAGE), actions);
    }
    @Test public void analogFirstDoesNotDuplicateDigital() {
        input.motion(Collections.singleton(NEXT), 0, actions::add);
        input.key(2, NEXT, true, false, 30, actions::add);
        input.motion(Collections.emptySet(), 100, actions::add);
        input.key(2, NEXT, false, false, 110, actions::add);
        assertEquals(Collections.singletonList(NEXT), actions);
    }
    @Test public void shortCrossSourceGapAfterReleaseIsCoalesced() {
        input.key(1, PAGE, true, false, 0, actions::add);
        input.key(1, PAGE, false, false, 500, actions::add);
        input.motion(Collections.singleton(PAGE), 520, actions::add);
        input.motion(Collections.emptySet(), 540, actions::add);
        input.motion(Collections.singleton(PAGE), 700, actions::add);
        assertEquals(Arrays.asList(PAGE, PAGE), actions);
    }
    @Test public void separateActionsDoNotBlockEachOther() {
        input.key(1, PAGE, true, false, 0, actions::add);
        input.motion(Collections.singleton(NEXT), 10, actions::add);
        assertEquals(Arrays.asList(PAGE, NEXT), actions);
    }
    @Test public void analogHysteresisRequiresRelease() {
        assertFalse(NetricsaInputState.pressed(.64f, false));
        assertTrue(NetricsaInputState.pressed(.65f, false));
        assertTrue(NetricsaInputState.pressed(.4f, true));
        assertFalse(NetricsaInputState.pressed(.34f, true));
    }
    @Test public void repeatAfterOpeningComputerDoesNotActivate() {
        input.key(1, PAGE, true, true, 0, actions::add);
        assertTrue(actions.isEmpty());
    }
}
