package common.time;

import common.logger.Log;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Sleep {

    /**
     * Sleep for specified number of seconds.
     *
     * @param reason
     * @param seconds
     */
    public static void sleep(int seconds, String reason) {
        Log.debug(String.format("Sleeping %d seconds. Reason: %s", seconds, reason));

        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Sleep for 'duration'
     *
     * @param duration
     * @param reason
     */
    public static void sleep(Duration duration, String reason) {
        Log.debug(String.format("Sleeping %d ms. Reason: %s", duration.toMillis(), reason));

        try {
            TimeUnit.MILLISECONDS.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}