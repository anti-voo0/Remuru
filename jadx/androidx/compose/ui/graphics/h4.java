package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.j4;
import androidx.compose.ui.graphics.o4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathHitTester.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/h4;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/d4;", "path", "", "tolerance", "", "b", "(Landroidx/compose/ui/graphics/d4;F)V", "Lo0/g;", "position", "", "a", "(J)Z", "Landroidx/compose/ui/graphics/d4;", "F", "Lo0/j;", "c", "Lo0/j;", "bounds", "Landroidx/compose/ui/graphics/r3;", "Landroidx/compose/ui/graphics/o4;", "d", "Landroidx/compose/ui/graphics/r3;", "intervals", "", "e", "[F", "curves", "f", "roots", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPathHitTester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathHitTester.kt\nandroidx/compose/ui/graphics/PathHitTester\n+ 2 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 3 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n1#1,163:1\n67#2:164\n81#2:166\n22#3:165\n71#4:167\n65#4:168\n73#4:171\n69#4:172\n60#5:169\n70#5:173\n23#6:170\n152#7,17:174\n*S KotlinDebug\n*F\n+ 1 PathHitTester.kt\nandroidx/compose/ui/graphics/PathHitTester\n*L\n100#1:164\n100#1:166\n100#1:165\n125#1:167\n125#1:168\n125#1:171\n125#1:172\n125#1:169\n125#1:173\n125#1:170\n131#1:174,17\n*E\n"})
public final class h4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f32528g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private d4 f32529a = i4.f32546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f32530b = 0.5f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private o0.j f32531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final r3<o4> f32532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final float[] f32533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final float[] f32534f;

    /* JADX INFO: compiled from: PathHitTester.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32535a;

        static {
            int[] iArr = new int[o4.a.values().length];
            try {
                iArr[o4.a.Line.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o4.a.Quadratic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o4.a.Cubic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o4.a.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32535a = iArr;
        }
    }

    public h4() {
        o0.j.f114495e.getClass();
        this.f32531c = o0.j.f114497g;
        this.f32532d = new r3<>();
        this.f32533e = new float[20];
        this.f32534f = new float[2];
    }

    public static /* synthetic */ void c(h4 h4Var, d4 d4Var, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.5f;
        }
        h4Var.b(d4Var, f10);
    }

    public final boolean a(long j10) {
        int i10;
        int I;
        if (!this.f32529a.isEmpty() && this.f32531c.f(j10)) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            float[] fArr = this.f32533e;
            float[] fArr2 = this.f32534f;
            r3<o4> r3Var = this.f32532d;
            r3<o4>.a aVar = r3Var.f32875b;
            if (aVar != r3Var.f32874a) {
                ArrayList<r3<o4>.a> arrayList = r3Var.f32876c;
                arrayList.add(aVar);
                i10 = 0;
                while (arrayList.size() > 0) {
                    r3<o4>.a aVarRemove = arrayList.remove(arrayList.size() - 1);
                    if (aVarRemove.e(fIntBitsToFloat2, fIntBitsToFloat2)) {
                        o4 o4VarB = aVarRemove.b();
                        Intrinsics.m(o4VarB);
                        o4 o4Var = o4VarB;
                        float[] fArrA = o4Var.a();
                        int i11 = a.f32535a[o4Var.b().ordinal()];
                        if (i11 == 1) {
                            I = m1.I(fArrA, fIntBitsToFloat, fIntBitsToFloat2);
                        } else if (i11 == 2) {
                            I = m1.M(fArrA, fIntBitsToFloat, fIntBitsToFloat2, fArr, fArr2);
                        } else if (i11 == 3) {
                            I = m1.m(fArrA, fIntBitsToFloat, fIntBitsToFloat2, fArr, fArr2);
                        }
                        i10 += I;
                    }
                    if (aVarRemove.h() != r3Var.f32874a && aVarRemove.h().i() >= fIntBitsToFloat2) {
                        arrayList.add(aVarRemove.h());
                    }
                    if (aVarRemove.l() != r3Var.f32874a && aVarRemove.l().j() <= fIntBitsToFloat2) {
                        arrayList.add(aVarRemove.l());
                    }
                }
                arrayList.clear();
            } else {
                i10 = 0;
            }
            int iY = this.f32529a.y();
            f4.f32474b.getClass();
            if (iY == f4.a()) {
                i10 &= 1;
            }
            if (i10 != 0) {
                return true;
            }
        }
        return false;
    }

    public final void b(@qd.l d4 d4Var, @androidx.annotation.x(from = 0.0d) float f10) {
        this.f32529a = d4Var;
        this.f32530b = f10;
        this.f32531c = d4Var.getBounds();
        r3<o4> r3Var = this.f32532d;
        r3Var.f32875b = (r3<T>.a) r3Var.f32874a;
        j4 j4VarM = d4Var.M(j4.a.AsQuadratics, f10);
        while (true) {
            y0 y0Var = (y0) j4VarM;
            if (!y0Var.hasNext()) {
                return;
            }
            o4 next = y0Var.next();
            int i10 = a.f32535a[next.b().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                long j10 = m1.j(next, this.f32533e, 0, 4, null);
                this.f32532d.a(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), next);
            } else if (i10 == 4) {
                return;
            }
        }
    }
}