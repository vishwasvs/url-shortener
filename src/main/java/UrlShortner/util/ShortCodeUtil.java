package UrlShortner.util;
import org.sqids.Sqids;

import java.util.List;

public class ShortCodeUtil {

    private static final Sqids sqids =
            Sqids.builder()
                    .minLength(6)
                    .build();

    public static String encode(Long id) {
        return sqids.encode(List.of(id));
    }

    public static Long decode(String shortCode) {
        return sqids.decode(shortCode).get(0);
    }
}