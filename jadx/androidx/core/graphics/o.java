package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.x0;
import androidx.core.graphics.e;

/* JADX INFO: compiled from: PaintCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43024a = "\udfffd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f43025b = "m";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<androidx.core.util.p<Rect, Rect>> f43026c = new ThreadLocal<>();

    /* JADX INFO: compiled from: PaintCompat.java */
    @x0(23)
    static class a {
        private a() {
        }

        static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* JADX INFO: compiled from: PaintCompat.java */
    @x0(29)
    static class b {
        private b() {
        }

        static void a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    private o() {
    }

    public static boolean a(Paint paint, String str) {
        return paint.hasGlyph(str);
    }

    private static androidx.core.util.p<Rect, Rect> b() {
        ThreadLocal<androidx.core.util.p<Rect, Rect>> threadLocal = f43026c;
        androidx.core.util.p<Rect, Rect> pVar = threadLocal.get();
        if (pVar == null) {
            androidx.core.util.p<Rect, Rect> pVar2 = new androidx.core.util.p<>(new Rect(), new Rect());
            threadLocal.set(pVar2);
            return pVar2;
        }
        pVar.f43661a.setEmpty();
        pVar.f43662b.setEmpty();
        return pVar;
    }

    public static boolean c(Paint paint, d dVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.a(paint, dVar != null ? e.b.a(dVar) : null);
            return true;
        }
        if (dVar == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeA = e.a(dVar);
        paint.setXfermode(modeA != null ? new PorterDuffXfermode(modeA) : null);
        return modeA != null;
    }
}