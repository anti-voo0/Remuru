package androidx.compose.foundation.gestures;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Landroidx/compose/ui/unit/e;", "", "z9", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l8", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v3 extends androidx.compose.ui.unit.e {

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        @Deprecated
        public static int a(@qd.l v3 v3Var, long j10) {
            return v3.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int b(@qd.l v3 v3Var, float f10) {
            return v3.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float c(@qd.l v3 v3Var, long j10) {
            return v3.super.H(j10);
        }

        @a9
        @Deprecated
        public static float d(@qd.l v3 v3Var, float f10) {
            return f10 / v3Var.a();
        }

        @a9
        @Deprecated
        public static float e(@qd.l v3 v3Var, int i10) {
            return v3.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long f(@qd.l v3 v3Var, long j10) {
            return v3.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float g(@qd.l v3 v3Var, long j10) {
            return v3.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l v3 v3Var, float f10) {
            return v3Var.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j i(@qd.l v3 v3Var, @qd.l androidx.compose.ui.unit.l lVar) {
            return v3.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long j(@qd.l v3 v3Var, long j10) {
            return v3.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long k(@qd.l v3 v3Var, float f10) {
            return v3.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long l(@qd.l v3 v3Var, float f10) {
            return v3.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long m(@qd.l v3 v3Var, int i10) {
            return v3.super.F1(i10);
        }
    }

    static float G3(v3 v3Var, float f10) {
        return v3Var.a() * f10;
    }

    static float x7(v3 v3Var, float f10) {
        return f10 / v3Var.a();
    }

    @qd.m
    Object l8(@qd.l Continuation<? super Boolean> continuation);

    @qd.m
    Object z9(@qd.l Continuation<? super Unit> continuation);
}