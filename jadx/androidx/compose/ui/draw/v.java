package androidx.compose.ui.draw;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/v;", "Landroidx/compose/ui/draw/g0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v extends g0 {

    /* JADX INFO: compiled from: Shadow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        @Deprecated
        public static int a(@qd.l v vVar, long j10) {
            return v.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int b(@qd.l v vVar, float f10) {
            return v.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float c(@qd.l v vVar, long j10) {
            return v.super.H(j10);
        }

        @a9
        @Deprecated
        public static float d(@qd.l v vVar, float f10) {
            return f10 / vVar.a();
        }

        @a9
        @Deprecated
        public static float e(@qd.l v vVar, int i10) {
            return v.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long f(@qd.l v vVar, long j10) {
            return v.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float g(@qd.l v vVar, long j10) {
            return v.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l v vVar, float f10) {
            return vVar.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j i(@qd.l v vVar, @qd.l androidx.compose.ui.unit.l lVar) {
            return v.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long j(@qd.l v vVar, long j10) {
            return v.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long k(@qd.l v vVar, float f10) {
            return v.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long l(@qd.l v vVar, float f10) {
            return v.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long m(@qd.l v vVar, int i10) {
            return v.super.F1(i10);
        }
    }

    static float B7(v vVar, float f10) {
        return f10 / vVar.a();
    }

    static float d2(v vVar, float f10) {
        return vVar.a() * f10;
    }
}