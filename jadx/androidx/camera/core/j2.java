package androidx.camera.core;

import android.util.Log;
import androidx.annotation.c1;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f5092a = 23;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f5093b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f5094c = 3;

    private j2() {
    }

    public static void a(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2) {
        k(str, 3);
    }

    public static void b(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.o0 Throwable th) {
        k(str, 3);
    }

    public static void c(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2) {
        k(str, 6);
    }

    public static void d(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.o0 Throwable th) {
        k(str, 6);
    }

    static int e() {
        return f5094c;
    }

    public static void f(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2) {
        k(str, 4);
    }

    public static void g(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.o0 Throwable th) {
        k(str, 4);
    }

    public static boolean h(@androidx.annotation.o0 String str) {
        return k(str, 3);
    }

    public static boolean i(@androidx.annotation.o0 String str) {
        return k(str, 6);
    }

    public static boolean j(@androidx.annotation.o0 String str) {
        return k(str, 4);
    }

    private static boolean k(@androidx.annotation.o0 String str, int i10) {
        return f5094c <= i10 || Log.isLoggable(str, i10);
    }

    public static boolean l(@androidx.annotation.o0 String str) {
        return k(str, 2);
    }

    public static boolean m(@androidx.annotation.o0 String str) {
        return k(str, 5);
    }

    static void n() {
        f5094c = 3;
    }

    static void o(@androidx.annotation.g0(from = 3, to = 6) int i10) {
        f5094c = i10;
    }

    @androidx.annotation.o0
    private static String p(@androidx.annotation.o0 String str) {
        return str;
    }

    public static void q(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2) {
        k(str, 5);
    }

    public static void r(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, @androidx.annotation.o0 Throwable th) {
        k(str, 5);
    }
}