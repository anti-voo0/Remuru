package androidx.core.app;

import android.app.GrammaticalInflectionManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.s0;
import androidx.annotation.x0;
import androidx.core.os.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: GrammaticalInflectionManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f42343a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f42344b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f42345c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f42346d = 3;

    /* JADX INFO: compiled from: GrammaticalInflectionManagerCompat.java */
    @x0(34)
    static class a {
        private a() {
        }

        static int a(Context context) {
            return b(context).getApplicationGrammaticalGender();
        }

        private static GrammaticalInflectionManager b(Context context) {
            return (GrammaticalInflectionManager) context.getSystemService(GrammaticalInflectionManager.class);
        }

        static void c(Context context, int i10) {
            b(context).setRequestedApplicationGrammaticalGender(i10);
        }
    }

    /* JADX INFO: compiled from: GrammaticalInflectionManagerCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private q() {
    }

    @androidx.annotation.d
    @s0(markerClass = {b.InterfaceC0348b.class})
    public static int a(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.a(context);
        }
        return 0;
    }

    @androidx.annotation.d
    @s0(markerClass = {b.InterfaceC0348b.class})
    public static void b(Context context, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            a.c(context, i10);
        }
    }
}