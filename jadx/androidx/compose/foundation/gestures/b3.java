package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import s0.d;

/* JADX INFO: compiled from: IndirectPointerInputDragCycleDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a1\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0007\u001a'\u0010\u0012\u001a\u00020\u0005*\u00020\u00052\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0014\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0007\u001a?\u0010\u001b\u001a\u00020\u001a*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Ls0/f;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Ls0/d;", "primaryDirectionalMotionAxis", "Lo0/g;", "j", "(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;)J", "k", "", "i", "(Ls0/f;)Z", "g", "h", "ignoreConsumed", "l", "(Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Z)J", "n", "o", "(JLandroidx/compose/foundation/gestures/u3;Ls0/d;)J", "p", "Lt0/h;", "event", "Landroidx/compose/foundation/gestures/e3;", "smoother", "nodeOffset", "", "f", "(Lt0/h;Ls0/f;Landroidx/compose/foundation/gestures/u3;Ls0/d;Landroidx/compose/foundation/gestures/e3;J)V", "", "a", "I", "SmoothingFactor", "b", "PixelSensibility", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndirectPointerInputDragCycleDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetectorKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,779:1\n65#2:780\n69#2:783\n65#2:794\n69#2:797\n65#2:808\n69#2:811\n60#3:781\n70#3:784\n53#3,3:787\n53#3,3:791\n60#3:795\n70#3:798\n53#3,3:801\n53#3,3:805\n60#3:809\n70#3:812\n53#3,3:815\n53#3,3:819\n23#4:782\n23#4:785\n23#4:796\n23#4:799\n23#4:810\n23#4:813\n30#5:786\n30#5:790\n30#5:800\n30#5:804\n30#5:814\n30#5:818\n*S KotlinDebug\n*F\n+ 1 IndirectPointerInputDragCycleDetector.kt\nandroidx/compose/foundation/gestures/IndirectPointerInputDragCycleDetectorKt\n*L\n630#1:780\n631#1:783\n649#1:794\n650#1:797\n668#1:808\n669#1:811\n630#1:781\n631#1:784\n636#1:787,3\n638#1:791,3\n649#1:795\n650#1:798\n655#1:801,3\n657#1:805,3\n668#1:809\n669#1:812\n674#1:815,3\n676#1:819,3\n630#1:782\n631#1:785\n649#1:796\n650#1:799\n668#1:810\n669#1:813\n636#1:786\n638#1:790\n655#1:800\n657#1:804\n674#1:814\n676#1:818\n*E\n"})
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f8350a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f8351b = 2;

    public static final long c(s0.f fVar, u3 u3Var, s0.d dVar) {
        return l(fVar, u3Var, dVar, false);
    }

    public static final long d(s0.f fVar, u3 u3Var, s0.d dVar) {
        return l(fVar, u3Var, dVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(t0.h hVar, s0.f fVar, u3 u3Var, s0.d dVar, e3 e3Var, long j10) {
        hVar.a(fVar.i(), o0.g.w(o(e3Var.c(fVar), u3Var, dVar), j10));
    }

    private static final boolean g(s0.f fVar) {
        return (fVar.j() || fVar.g() || !fVar.d()) ? false : true;
    }

    public static final boolean h(@qd.l s0.f fVar) {
        return !fVar.g() && fVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(s0.f fVar) {
        return fVar.g() && !fVar.d();
    }

    private static final long j(s0.f fVar, u3 u3Var, s0.d dVar) {
        return l(fVar, u3Var, dVar, false);
    }

    private static final long k(s0.f fVar, u3 u3Var, s0.d dVar) {
        return l(fVar, u3Var, dVar, true);
    }

    private static final long l(s0.f fVar, u3 u3Var, s0.d dVar, boolean z10) {
        long jV = o0.g.v(n(fVar, u3Var, dVar), p(fVar, u3Var, dVar));
        if (z10 || !fVar.j()) {
            return jV;
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    static /* synthetic */ long m(s0.f fVar, u3 u3Var, s0.d dVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return l(fVar, u3Var, dVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(s0.f fVar, u3 u3Var, s0.d dVar) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j10;
        if (u3Var == null) {
            return fVar.c();
        }
        d.a aVar = s0.d.f118511b;
        aVar.getClass();
        int i10 = s0.d.f118513d;
        if (dVar != null && dVar.j() == i10) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.c() >> 32));
        } else {
            aVar.getClass();
            int i11 = s0.d.f118514e;
            if (dVar == null || dVar.j() != i11) {
                return fVar.c();
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.c() & 4294967295L));
        }
        if (u3Var == u3.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j10 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j10 = jFloatToRawIntBits3 << 32;
        }
        return j10 | (jFloatToRawIntBits & 4294967295L);
    }

    private static final long o(long j10, u3 u3Var, s0.d dVar) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        if (u3Var == null) {
            return j10;
        }
        d.a aVar = s0.d.f118511b;
        aVar.getClass();
        int i10 = s0.d.f118513d;
        if (dVar != null && dVar.j() == i10) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        } else {
            aVar.getClass();
            int i11 = s0.d.f118514e;
            if (dVar == null || dVar.j() != i11) {
                return j10;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        if (u3Var == u3.Horizontal) {
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32;
            jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }

    private static final long p(s0.f fVar, u3 u3Var, s0.d dVar) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j10;
        if (u3Var == null) {
            return fVar.f();
        }
        d.a aVar = s0.d.f118511b;
        aVar.getClass();
        int i10 = s0.d.f118513d;
        if (dVar != null && dVar.j() == i10) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f() >> 32));
        } else {
            aVar.getClass();
            int i11 = s0.d.f118514e;
            if (dVar == null || dVar.j() != i11) {
                return fVar.f();
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f() & 4294967295L));
        }
        if (u3Var == u3.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j10 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j10 = jFloatToRawIntBits3 << 32;
        }
        return j10 | (jFloatToRawIntBits & 4294967295L);
    }
}