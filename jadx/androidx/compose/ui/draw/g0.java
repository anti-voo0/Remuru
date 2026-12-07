package androidx.compose.ui.draw;

import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0004\"\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/g0;", "Landroidx/compose/ui/unit/e;", "", "getRadius", "()F", "M2", "(F)V", "radius", "H7", "B4", "spread", "Landroidx/compose/ui/graphics/h2;", "l", "()J", "R", "(J)V", "color", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "g9", "(Landroidx/compose/ui/graphics/x1;)V", "brush", "getAlpha", "setAlpha", "alpha", "Landroidx/compose/ui/graphics/n1;", "h", "()I", "f", "(I)V", "blendMode", "Lo0/g;", "V4", "R9", "offset", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface g0 extends androidx.compose.ui.unit.e {

    /* JADX INFO: compiled from: Shadow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        @Deprecated
        public static int a(@qd.l g0 g0Var, long j10) {
            return g0.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int b(@qd.l g0 g0Var, float f10) {
            return g0.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float c(@qd.l g0 g0Var, long j10) {
            return g0.super.H(j10);
        }

        @a9
        @Deprecated
        public static float d(@qd.l g0 g0Var, float f10) {
            return f10 / g0Var.a();
        }

        @a9
        @Deprecated
        public static float e(@qd.l g0 g0Var, int i10) {
            return g0.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long f(@qd.l g0 g0Var, long j10) {
            return g0.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float g(@qd.l g0 g0Var, long j10) {
            return g0.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l g0 g0Var, float f10) {
            return g0Var.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j i(@qd.l g0 g0Var, @qd.l androidx.compose.ui.unit.l lVar) {
            return g0.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long j(@qd.l g0 g0Var, long j10) {
            return g0.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long k(@qd.l g0 g0Var, float f10) {
            return g0.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long l(@qd.l g0 g0Var, float f10) {
            return g0.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long m(@qd.l g0 g0Var, int i10) {
            return g0.super.F1(i10);
        }
    }

    static float N9(g0 g0Var, float f10) {
        return g0Var.a() * f10;
    }

    static float O1(g0 g0Var, float f10) {
        return f10 / g0Var.a();
    }

    void B4(float f10);

    float H7();

    void M2(float f10);

    void R(long j10);

    void R9(long j10);

    long V4();

    void f(int i10);

    void g9(@qd.m x1 x1Var);

    float getAlpha();

    float getRadius();

    int h();

    long l();

    void setAlpha(float f10);

    @qd.m
    x1 u0();
}