package org.example.qaassignment.utils;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

import static org.awaitility.Awaitility.await;

public class AwaitUtils {

    private AwaitUtils() {

    }
    // Re-usable awaitility method for readability in Step Def's
    public static void awaitUntil(Callable<Boolean> condition) {
        await()
                .atMost(5, TimeUnit.SECONDS)
                .pollInterval(500, TimeUnit.MILLISECONDS)
                .until(condition);
    }
}
