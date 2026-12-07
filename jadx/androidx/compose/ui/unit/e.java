package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0003*\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0006*\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0002*\u00020\u0006H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\t*\u00020\u0006H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0012\u0010\u0005J\u0013\u0010\u0013\u001a\u00020\t*\u00020\u0003H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001aH\u0017¢\u0006\u0004\b\u001d\u0010\u001cR\u001a\u0010\"\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006#À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/o;", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "", "f8", "(F)I", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "Ha", "(J)I", "I4", "(I)F", "F1", "(I)J", "K4", "I1", "(F)J", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "a", "()F", "getDensity$annotations", "()V", "density", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDensity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,110:1\n27#2:111\n27#2:116\n23#2:127\n53#3,4:112\n128#4:117\n128#4:118\n368#4:119\n33#5:120\n136#5:124\n53#6,3:121\n60#6:126\n70#6:129\n57#7:125\n61#7:128\n*S KotlinDebug\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n*L\n57#1:111\n72#1:116\n105#1:127\n67#1:112,4\n75#1:117\n81#1:118\n95#1:119\n96#1:120\n104#1:124\n96#1:121,3\n105#1:126\n105#1:129\n105#1:125\n105#1:128\n*E\n"})
public interface e extends o {

    /* JADX INFO: compiled from: Density.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        public static /* synthetic */ void a() {
        }

        @a9
        @Deprecated
        public static int b(@qd.l e eVar, long j10) {
            return e.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int c(@qd.l e eVar, float f10) {
            return e.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float d(@qd.l e eVar, long j10) {
            return e.super.H(j10);
        }

        @a9
        @Deprecated
        public static float e(@qd.l e eVar, float f10) {
            return f10 / eVar.a();
        }

        @a9
        @Deprecated
        public static float f(@qd.l e eVar, int i10) {
            return e.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long g(@qd.l e eVar, long j10) {
            return e.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l e eVar, long j10) {
            return e.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float i(@qd.l e eVar, float f10) {
            return eVar.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j j(@qd.l e eVar, @qd.l l lVar) {
            return e.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long k(@qd.l e eVar, long j10) {
            return e.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long l(@qd.l e eVar, float f10) {
            return e.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long m(@qd.l e eVar, float f10) {
            return e.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long n(@qd.l e eVar, int i10) {
            return e.super.F1(i10);
        }
    }

    static float Da(e eVar, float f10) {
        return eVar.a() * f10;
    }

    static float ua(e eVar, float f10) {
        return f10 / eVar.a();
    }

    @a9
    default long E5(long j10) {
        if (j10 == o0.d.f114479d) {
            o0.n.f114514b.getClass();
            return o0.n.f114516d;
        }
        float fVa = va(m.p(j10));
        return (((long) Float.floatToRawIntBits(va(m.m(j10)))) & 4294967295L) | (Float.floatToRawIntBits(fVa) << 32);
    }

    @a9
    default long F1(int i10) {
        return i0(I4(i10));
    }

    @a9
    default int Ha(long j10) {
        return Math.round(s8(j10));
    }

    @a9
    default long I1(float f10) {
        return i0(K4(f10));
    }

    @a9
    default float I4(int i10) {
        return i10 / a();
    }

    @a9
    default float K4(float f10) {
        return f10 / a();
    }

    @a9
    default long O0(long j10) {
        if (j10 != o0.d.f114479d) {
            return j.b(K4(Float.intBitsToFloat((int) (j10 >> 32))), K4(Float.intBitsToFloat((int) (j10 & 4294967295L))));
        }
        m.f37250b.getClass();
        return m.f37252d;
    }

    @a9
    @qd.l
    default o0.j U4(@qd.l l lVar) {
        return new o0.j(va(lVar.i()), va(lVar.m()), va(lVar.k()), va(lVar.g()));
    }

    float a();

    @a9
    default int f8(float f10) {
        float fVa = va(f10);
        if (Float.isInfinite(fVa)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fVa);
    }

    @a9
    default float s8(long j10) {
        if (!androidx.compose.foundation.internal.d.a(c0.f37207b, a0.m(j10))) {
            q.d("Only Sp can convert to Px");
        }
        return va(H(j10));
    }

    @a9
    default float va(float f10) {
        return a() * f10;
    }
}