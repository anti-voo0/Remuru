package androidx.compose.animation.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: AnimationVectors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "v1", "Landroidx/compose/animation/core/r;", "a", "(F)Landroidx/compose/animation/core/r;", "v2", "Landroidx/compose/animation/core/s;", "b", "(FF)Landroidx/compose/animation/core/s;", "v3", "Landroidx/compose/animation/core/t;", "c", "(FFF)Landroidx/compose/animation/core/t;", "v4", "Landroidx/compose/animation/core/u;", "d", "(FFFF)Landroidx/compose/animation/core/u;", "Landroidx/compose/animation/core/v;", "T", "g", "(Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "e", "source", "", "f", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w {
    @qd.l
    public static final r a(float f10) {
        return new r(f10);
    }

    @qd.l
    public static final s b(float f10, float f11) {
        return new s(f10, f11);
    }

    @qd.l
    public static final t c(float f10, float f11, float f12) {
        return new t(f10, f11, f12);
    }

    @qd.l
    public static final u d(float f10, float f11, float f12, float f13) {
        return new u(f10, f11, f12, f13);
    }

    @qd.l
    public static final <T extends v> T e(@qd.l T t10) {
        T t11 = (T) t10.c();
        int iB = t11.b();
        for (int i10 = 0; i10 < iB; i10++) {
            t11.e(i10, t10.a(i10));
        }
        return t11;
    }

    public static final <T extends v> void f(@qd.l T t10, @qd.l T t11) {
        int iB = t10.b();
        for (int i10 = 0; i10 < iB; i10++) {
            t10.e(i10, t11.a(i10));
        }
    }

    @qd.l
    public static final <T extends v> T g(@qd.l T t10) {
        return (T) t10.c();
    }
}