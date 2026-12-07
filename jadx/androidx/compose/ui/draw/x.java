package androidx.compose.ui.draw;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/x;", "Landroidx/compose/ui/draw/g0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x extends g0 {

    /* JADX INFO: compiled from: Shadow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        @Deprecated
        public static int a(@qd.l x xVar, long j10) {
            return x.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int b(@qd.l x xVar, float f10) {
            return x.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float c(@qd.l x xVar, long j10) {
            return x.super.H(j10);
        }

        @a9
        @Deprecated
        public static float d(@qd.l x xVar, float f10) {
            return f10 / xVar.a();
        }

        @a9
        @Deprecated
        public static float e(@qd.l x xVar, int i10) {
            return x.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long f(@qd.l x xVar, long j10) {
            return x.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float g(@qd.l x xVar, long j10) {
            return x.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l x xVar, float f10) {
            return xVar.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j i(@qd.l x xVar, @qd.l androidx.compose.ui.unit.l lVar) {
            return x.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long j(@qd.l x xVar, long j10) {
            return x.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long k(@qd.l x xVar, float f10) {
            return x.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long l(@qd.l x xVar, float f10) {
            return x.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long m(@qd.l x xVar, int i10) {
            return x.super.F1(i10);
        }
    }

    static float e1(x xVar, float f10) {
        return f10 / xVar.a();
    }

    static float z4(x xVar, float f10) {
        return xVar.a() * f10;
    }
}