package androidx.compose.ui.graphics.drawscope;

import androidx.annotation.x;
import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ContentDrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/c;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "d6", "()V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends f {

    /* JADX INFO: compiled from: ContentDrawScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void a(@qd.l c cVar, @qd.l l3 l3Var, long j10, long j11, long j12, long j13, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10, int i11) {
            c.super.Ua(l3Var, j10, j11, j12, j13, f10, iVar, i2Var, i10, i11);
        }

        @Deprecated
        public static long b(@qd.l c cVar) {
            return c.super.d0();
        }

        @Deprecated
        public static long c(@qd.l c cVar) {
            return c.super.e();
        }

        @Deprecated
        public static void d(@qd.l c cVar, @qd.l androidx.compose.ui.graphics.layer.c cVar2, long j10, @qd.l Function1<? super f, Unit> function1) {
            c.super.M4(cVar2, j10, function1);
        }

        @a9
        @Deprecated
        public static int e(@qd.l c cVar, long j10) {
            return c.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int f(@qd.l c cVar, float f10) {
            return c.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float g(@qd.l c cVar, long j10) {
            return c.super.H(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l c cVar, float f10) {
            return f10 / cVar.a();
        }

        @a9
        @Deprecated
        public static float i(@qd.l c cVar, int i10) {
            return c.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long j(@qd.l c cVar, long j10) {
            return c.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float k(@qd.l c cVar, long j10) {
            return c.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float l(@qd.l c cVar, float f10) {
            return cVar.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j m(@qd.l c cVar, @qd.l androidx.compose.ui.unit.l lVar) {
            return c.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long n(@qd.l c cVar, long j10) {
            return c.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long o(@qd.l c cVar, float f10) {
            return c.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long p(@qd.l c cVar, float f10) {
            return c.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long q(@qd.l c cVar, int i10) {
            return c.super.F1(i10);
        }
    }

    static float A3(c cVar, float f10) {
        return cVar.a() * f10;
    }

    static float f6(c cVar, float f10) {
        return f10 / cVar.a();
    }

    void d6();
}