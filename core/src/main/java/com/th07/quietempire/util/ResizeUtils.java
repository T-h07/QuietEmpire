package com.th07.quietempire.util;

public final class ResizeUtils {
    private ResizeUtils() {
    }

    public static boolean isValidSize(int width, int height) {
        return width > 0 && height > 0;
    }
}
