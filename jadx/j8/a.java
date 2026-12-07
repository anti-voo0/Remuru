package j8;

import android.os.Build;
import android.support.v4.media.c;
import java.util.Random;

/* JADX INFO: compiled from: Conf.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f103992a = "6.0.5";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f103993b = "https://up-z0.qiniup.com";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f103994c = "http://up.qiniu.com";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f103995d = a();

    private static String a() {
        return System.currentTimeMillis() + "" + new Random().nextInt(999);
    }

    public static String b() {
        StringBuilder sb2 = new StringBuilder("Airdroid/6.0.5 (");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append("; ");
        sb2.append(Build.MODEL);
        sb2.append("; ");
        return c.a(sb2, f103995d, ")");
    }
}