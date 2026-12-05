package com.devdyna.cakesticklib.api.utils;

public class MathUtils {
   
    public static float cut(float v, float p) {
        return Math.round(v * p) / p;
    }


    public static float cut(float v) {
        return cut(v, 100f);
    }
}
