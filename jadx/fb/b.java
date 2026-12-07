package fb;

import com.sand.Utils.j;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f96732a = com.sand.Utils.a.e;

    private b() {
    }

    public static void a() {
        f96732a = true;
    }

    public static void b(Object obj) {
        String string;
        if (obj == null) {
            string = "<null>";
        } else {
            if (obj instanceof Exception) {
                j.m((Exception) obj);
                return;
            }
            string = obj.toString();
        }
        if (f96732a) {
            j.c(string);
        }
    }
}