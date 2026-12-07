package n5;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.core.graphics.h;
import com.google.android.material.color.u;
import com.google.android.material.internal.g0;
import k5.a;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f112295f = 4.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f112296g = 2.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f112297h = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f112298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f112299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f112300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f112301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f112302e;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(@o0 Context context) {
        boolean zC = com.google.android.material.resources.b.c(context, a.c.X3, false);
        Integer numF = u.f(context, a.c.W3);
        int iIntValue = numF != null ? numF.intValue() : 0;
        Integer numF2 = u.f(context, a.c.V3);
        int iIntValue2 = numF2 != null ? numF2.intValue() : 0;
        Integer numF3 = u.f(context, a.c.f104679s2);
        this(zC, iIntValue, iIntValue2, numF3 != null ? numF3.intValue() : 0, context.getResources().getDisplayMetrics().density);
    }

    private boolean m(@l int i10) {
        return h.D(i10, 255) == this.f112301d;
    }

    public int a(float f10) {
        return Math.round(b(f10) * 255.0f);
    }

    public float b(float f10) {
        if (this.f112302e <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / r0)) * f112295f) + 2.0f) / 100.0f, 1.0f);
    }

    @l
    public int c(@l int i10, float f10) {
        int i11;
        float fB = b(f10);
        int iAlpha = Color.alpha(i10);
        int iT = u.t(h.D(i10, 255), this.f112299b, fB);
        if (fB > 0.0f && (i11 = this.f112300c) != 0) {
            iT = h.v(h.D(i11, f112297h), iT);
        }
        return h.D(iT, iAlpha);
    }

    @l
    public int d(@l int i10, float f10, @o0 View view) {
        return c(i10, i(view) + f10);
    }

    @l
    public int e(@l int i10, float f10) {
        return (this.f112298a && m(i10)) ? c(i10, f10) : i10;
    }

    @l
    public int f(@l int i10, float f10, @o0 View view) {
        return e(i10, i(view) + f10);
    }

    @l
    public int g(float f10) {
        return e(this.f112301d, f10);
    }

    @l
    public int h(float f10, @o0 View view) {
        return g(i(view) + f10);
    }

    public float i(@o0 View view) {
        return g0.p(view);
    }

    @l
    public int j() {
        return this.f112299b;
    }

    @l
    public int k() {
        return this.f112301d;
    }

    public boolean l() {
        return this.f112298a;
    }

    public a(boolean z10, @l int i10, @l int i11, @l int i12, float f10) {
        this.f112298a = z10;
        this.f112299b = i10;
        this.f112300c = i11;
        this.f112301d = i12;
        this.f112302e = f10;
    }
}