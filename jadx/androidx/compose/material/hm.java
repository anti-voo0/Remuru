package androidx.compose.material;

import kotlin.Metadata;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/material/hm;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "checkedThumbColor", "checkedTrackColor", "", "checkedTrackAlpha", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "Landroidx/compose/material/gm;", "a", "(JJFJJFJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/gm;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class hm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final hm f17488a = new hm();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f17489b = 0;

    private hm() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14923, key = -1032127534, startOffset = 13105)
    @qd.l
    @androidx.compose.runtime.q
    public final gm a(long j10, long j11, float f10, long j12, long j13, float f11, long j14, long j15, long j16, long j17, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j18;
        long j19;
        long j20;
        long j21;
        float f12;
        long j22;
        long j23;
        long j24;
        int i13;
        long j25;
        long jM = (i12 & 1) != 0 ? sc.f19294a.a(h0Var, 6).m() : j10;
        long j26 = (i12 & 2) != 0 ? jM : j11;
        float f13 = (i12 & 4) != 0 ? 0.54f : f10;
        long jN = (i12 & 8) != 0 ? sc.f19294a.a(h0Var, 6).n() : j12;
        long jI = (i12 & 16) != 0 ? sc.f19294a.a(h0Var, 6).i() : j13;
        float f14 = (i12 & 32) != 0 ? 0.38f : f11;
        if ((i12 & 64) != 0) {
            long j27 = jM;
            long jW = androidx.compose.ui.graphics.h2.w(j27, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j18 = j27;
            j19 = j26;
            j20 = androidx.compose.ui.graphics.j2.j(jW, sc.f19294a.a(h0Var, 6).n());
        } else {
            j18 = jM;
            j19 = j26;
            j20 = j14;
        }
        if ((i12 & 128) != 0) {
            j21 = j19;
            f12 = f13;
            j22 = j20;
            j23 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(j19, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), sc.f19294a.a(h0Var, 6).n());
        } else {
            j21 = j19;
            f12 = f13;
            j22 = j20;
            j23 = j15;
        }
        if ((i12 & 256) != 0) {
            i13 = 6;
            j24 = j23;
            j25 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(jN, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), sc.f19294a.a(h0Var, 6).n());
        } else {
            j24 = j23;
            i13 = 6;
            j25 = j16;
        }
        long j28 = (i12 & 512) != 0 ? androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(jI, a7.f16251a.b(h0Var, i13), 0.0f, 0.0f, 0.0f, 14, null), sc.f19294a.a(h0Var, i13).n()) : j17;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1032127534, i10, i11, "androidx.compose.material.SwitchDefaults.colors (Switch.kt:341)");
        }
        o7 o7Var = new o7(j18, androidx.compose.ui.graphics.h2.w(j21, f12, 0.0f, 0.0f, 0.0f, 14, null), jN, androidx.compose.ui.graphics.h2.w(jI, f14, 0.0f, 0.0f, 0.0f, 14, null), j22, androidx.compose.ui.graphics.h2.w(j24, f12, 0.0f, 0.0f, 0.0f, 14, null), j25, androidx.compose.ui.graphics.h2.w(j28, f14, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return o7Var;
    }
}