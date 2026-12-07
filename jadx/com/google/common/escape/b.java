package com.google.common.escape;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: ArrayBasedEscaperMap.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[][] f83749b = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[][] f83750a;

    private b(char[][] replacementArray) {
        this.f83750a = replacementArray;
    }

    public static b a(Map<Character, String> replacements) {
        return new b(b(replacements));
    }

    @com.google.common.annotations.e
    static char[][] b(Map<Character, String> map) {
        map.getClass();
        if (map.isEmpty()) {
            return f83749b;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
        for (Character ch : map.keySet()) {
            cArr[ch.charValue()] = map.get(ch).toCharArray();
        }
        return cArr;
    }

    char[][] c() {
        return this.f83750a;
    }
}