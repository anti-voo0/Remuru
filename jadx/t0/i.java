package t0;

import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.q;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: VelocityTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u0012\u001a\u00020\u0003*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0018\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0082\b¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\u00020\u0010*\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0014\u0010'\u001a\u00020\u0010*\u00020\u0014H\u0082\b¢\u0006\u0004\b'\u0010(\u001a*\u0010$\u001a\f\u0012\b\u0012\u00060\u0014j\u0002`+0\n2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\fH\u0082\b¢\u0006\u0004\b$\u0010,\u001a.\u00100\u001a\u00020\u0010*\f\u0012\u0004\u0012\u00020\u00140\nj\u0002`-2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\fH\u0082\n¢\u0006\u0004\b0\u00101\u001a6\u00103\u001a\u00020\u0003*\f\u0012\u0004\u0012\u00020\u00140\nj\u0002`-2\u0006\u0010.\u001a\u00020\f2\u0006\u0010/\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0010H\u0082\n¢\u0006\u0004\b3\u00104\"\u0014\u00106\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u00105\"\u0014\u00108\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00105\"\u0014\u0010:\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00105\"\u0014\u0010<\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010;\"(\u0010D\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\b\u0010=\u0012\u0004\bB\u0010C\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A*\f\b\u0002\u0010E\"\u00020\u00142\u00020\u0014*\u0018\b\u0002\u0010F\"\b\u0012\u0004\u0012\u00020\u00140\n2\b\u0012\u0004\u0012\u00020\u00140\n¨\u0006G"}, d2 = {"Lt0/h;", "Landroidx/compose/ui/input/pointer/f0;", "event", "", "d", "(Lt0/h;Landroidx/compose/ui/input/pointer/f0;)V", "Lo0/g;", "offset", "e", "(Lt0/h;Landroidx/compose/ui/input/pointer/f0;J)V", "", "Lt0/a;", "", "index", "", "time", "", "dataPoint", "o", "([Lt0/a;IJF)V", "", "x", "y", "sampleCount", "degree", "coefficients", "m", "([F[FII[F)[F", "dataPoints", "", "isDataDifferential", "f", "([F[FIZ)F", "kineticEnergy", "k", "(F)F", "a", "g", "([F[F)F", "l", "([F)F", "rows", "cols", "Landroidx/compose/ui/input/pointer/util/Vector;", "(II)[[F", "Landroidx/compose/ui/input/pointer/util/Matrix;", "row", "col", "h", "([[FII)F", "value", "p", "([[FIIF)V", "I", "AssumePointerMoveStoppedMilliseconds", "b", "HistorySize", "c", "HorizonMilliseconds", "F", "DefaultWeight", "Z", "i", "()Z", "q", "(Z)V", "j", "()V", "VelocityTrackerAddPointsFix", "Vector", "Matrix", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTrackerKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,621:1\n593#1:622\n600#1,2:623\n596#1,6:625\n593#1:631\n593#1:632\n588#1:633\n575#1:635\n575#1:636\n69#2:634\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTrackerKt\n*L\n412#1:622\n414#1:623,2\n416#1:625,6\n423#1:631\n425#1:632\n438#1:633\n560#1:635\n566#1:636\n438#1:634\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f118602a = 40;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f118603b = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f118604c = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f118605d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f118606e = true;

    private static final float[][] a(int i10, int i11) {
        float[][] fArr = new float[i10][];
        for (int i12 = 0; i12 < i10; i12++) {
            fArr[i12] = new float[i11];
        }
        return fArr;
    }

    public static final void d(@l h hVar, @l f0 f0Var) {
        o0.g.f114490b.getClass();
        e(hVar, f0Var, o0.g.c());
    }

    public static final void e(@l h hVar, @l f0 f0Var, long j10) {
        hVar.d().c(f0Var, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(float[] fArr, float[] fArr2, int i10, boolean z10) {
        int i11 = i10 - 1;
        float f10 = fArr2[i11];
        float f11 = 0.0f;
        int i12 = i11;
        while (i12 > 0) {
            int i13 = i12 - 1;
            float f12 = fArr2[i13];
            if (f10 != f12) {
                float f13 = (z10 ? -fArr[i13] : fArr[i12] - fArr[i13]) / (f10 - f12);
                float fAbs = (Math.abs(f13) * (f13 - (Math.signum(f11) * ((float) Math.sqrt(Math.abs(f11) * 2))))) + f11;
                if (i12 == i11) {
                    fAbs *= 0.5f;
                }
                f11 = fAbs;
            }
            i12--;
            f10 = f12;
        }
        return Math.signum(f11) * ((float) Math.sqrt(Math.abs(f11) * 2));
    }

    private static final float g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            f10 += fArr[i10] * fArr2[i10];
        }
        return f10;
    }

    private static final float h(float[][] fArr, int i10, int i11) {
        return fArr[i10][i11];
    }

    public static final boolean i() {
        return f118606e;
    }

    @q
    public static /* synthetic */ void j() {
    }

    private static final float k(float f10) {
        return Math.signum(f10) * ((float) Math.sqrt(Math.abs(f10) * 2));
    }

    private static final float l(float[] fArr) {
        return (float) Math.sqrt(g(fArr, fArr));
    }

    @l
    public static final float[] m(@l float[] fArr, @l float[] fArr2, int i10, int i11, @l float[] fArr3) {
        int i12 = i11;
        if (i12 < 1) {
            u0.a.g("The degree must be at positive integer");
        }
        if (i10 == 0) {
            u0.a.g("At least one point must be provided");
        }
        if (i12 >= i10) {
            i12 = i10 - 1;
        }
        int i13 = i12 + 1;
        float[][] fArr4 = new float[i13][];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr4[i14] = new float[i10];
        }
        for (int i15 = 0; i15 < i10; i15++) {
            fArr4[0][i15] = 1.0f;
            for (int i16 = 1; i16 < i13; i16++) {
                fArr4[i16][i15] = fArr4[i16 - 1][i15] * fArr[i15];
            }
        }
        float[][] fArr5 = new float[i13][];
        for (int i17 = 0; i17 < i13; i17++) {
            fArr5[i17] = new float[i10];
        }
        float[][] fArr6 = new float[i13][];
        for (int i18 = 0; i18 < i13; i18++) {
            fArr6[i18] = new float[i13];
        }
        int i19 = 0;
        while (i19 < i13) {
            float[] fArr7 = fArr5[i19];
            ArraysKt.y0(fArr4[i19], fArr7, 0, 0, i10);
            for (int i20 = 0; i20 < i19; i20++) {
                float[] fArr8 = fArr5[i20];
                float fG = g(fArr7, fArr8);
                for (int i21 = 0; i21 < i10; i21++) {
                    fArr7[i21] = fArr7[i21] - (fArr8[i21] * fG);
                }
            }
            float fSqrt = (float) Math.sqrt(g(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f10 = 1.0f / fSqrt;
            for (int i22 = 0; i22 < i10; i22++) {
                fArr7[i22] = fArr7[i22] * f10;
            }
            float[] fArr9 = fArr6[i19];
            int i23 = 0;
            while (i23 < i13) {
                fArr9[i23] = i23 < i19 ? 0.0f : g(fArr7, fArr4[i23]);
                i23++;
            }
            i19++;
        }
        for (int i24 = i12; -1 < i24; i24--) {
            float fG2 = g(fArr5[i24], fArr2);
            float[] fArr10 = fArr6[i24];
            int i25 = i24 + 1;
            if (i25 <= i12) {
                int i26 = i12;
                while (true) {
                    fG2 -= fArr10[i26] * fArr3[i26];
                    if (i26 != i25) {
                        i26--;
                    }
                }
            }
            fArr3[i24] = fG2 / fArr10[i24];
        }
        return fArr3;
    }

    public static float[] n(float[] fArr, float[] fArr2, int i10, int i11, float[] fArr3, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            int i13 = i11 + 1;
            if (i13 < 0) {
                i13 = 0;
            }
            fArr3 = new float[i13];
        }
        m(fArr, fArr2, i10, i11, fArr3);
        return fArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(a[] aVarArr, int i10, long j10, float f10) {
        a aVar = aVarArr[i10];
        if (aVar == null) {
            aVarArr[i10] = new a(j10, f10);
        } else {
            aVar.h(j10);
            aVar.g(f10);
        }
    }

    private static final void p(float[][] fArr, int i10, int i11, float f10) {
        fArr[i10][i11] = f10;
    }

    public static final void q(boolean z10) {
        f118606e = z10;
    }
}