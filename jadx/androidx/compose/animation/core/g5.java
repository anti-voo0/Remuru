package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorizedMonoSplineKeyframesSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R&\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u001a\u0010\f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00100R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00108R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00100R\u0018\u0010@\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00100¨\u0006A"}, d2 = {"Landroidx/compose/animation/core/g5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/z4;", "Landroidx/collection/m0;", "timestamps", "Landroidx/collection/q0;", "Lkotlin/Pair;", "Landroidx/compose/animation/core/l0;", "keyframes", "", "durationMillis", "delayMillis", "", "periodicBias", "<init>", "(Landroidx/collection/m0;Landroidx/collection/q0;IIF)V", "initialValue", "targetValue", "initialVelocity", "", "q", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V", "index", "p", "(I)Landroidx/compose/animation/core/l0;", "timeMillis", "o", "(II)F", "n", "(I)I", "", "playTimeNanos", "i", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "g", "a", "Landroidx/collection/m0;", "b", "Landroidx/collection/q0;", "c", "I", "()I", "d", "k", "e", "F", "f", "Landroidx/compose/animation/core/v;", "valueVector", "velocityVector", "", "h", "[F", "times", "Landroidx/compose/animation/core/v1;", "Landroidx/compose/animation/core/v1;", "monoSpline", "", "j", "[[F", "values", "lastInitialValue", "l", "lastTargetValue", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVectorizedMonoSplineKeyframesSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,190:1\n65#2:191\n65#2:192\n70#2:195\n425#3:193\n425#3:194\n*S KotlinDebug\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n*L\n50#1:191\n67#1:192\n161#1:195\n82#1:193\n86#1:194\n*E\n"})
public final class g5<V extends v> implements z4<V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f6609m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.m0 f6610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.q0<Pair<V, l0>> f6611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f6614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private V f6615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private V f6616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f6617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private v1 f6618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private float[][] f6619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private V f6620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private V f6621l;

    public g5(@qd.l androidx.collection.m0 m0Var, @qd.l androidx.collection.q0<Pair<V, l0>> q0Var, int i10, int i11, float f10) {
        this.f6610a = m0Var;
        this.f6611b = q0Var;
        this.f6612c = i10;
        this.f6613d = i11;
        this.f6614e = f10;
    }

    private final int n(int i10) {
        int iF = androidx.collection.m0.f(this.f6610a, i10, 0, 0, 6, null);
        return iF < -1 ? -(iF + 2) : iF;
    }

    private final float o(int i10, int i11) {
        float fA;
        androidx.collection.m0 m0Var = this.f6610a;
        if (i10 >= m0Var.f6066b - 1) {
            fA = i11;
        } else {
            int iW = m0Var.w(i10);
            int iW2 = this.f6610a.w(i10 + 1);
            if (i11 == iW) {
                fA = iW;
            } else {
                float f10 = iW2 - iW;
                fA = (p(i10).a((i11 - iW) / f10) * f10) + iW;
            }
        }
        return fA / 1000;
    }

    private final l0 p(int i10) {
        l0 l0Var;
        Pair pair = (Pair) this.f6611b.n(this.f6610a.w(i10));
        return (pair == null || (l0Var = (l0) pair.f()) == null) ? v0.e() : l0Var;
    }

    private final void q(V v10, V v11, V v12) {
        float[] fArr;
        if (this.f6615f == null) {
            this.f6615f = (V) v10.c();
            this.f6616g = (V) v12.c();
            int i10 = this.f6610a.f6066b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = this.f6610a.w(i11) / 1000;
            }
            this.f6617h = fArr2;
        }
        if (this.f6618i != null && Intrinsics.g(this.f6620k, v10) && Intrinsics.g(this.f6621l, v11)) {
            return;
        }
        boolean zG = Intrinsics.g(this.f6620k, v10);
        boolean zG2 = Intrinsics.g(this.f6621l, v11);
        this.f6620k = v10;
        this.f6621l = v11;
        int iB = v10.b();
        float[][] fArr3 = this.f6619j;
        if (fArr3 == null) {
            int i12 = this.f6610a.f6066b;
            fArr3 = new float[i12][];
            for (int i13 = 0; i13 < i12; i13++) {
                int iW = this.f6610a.w(i13);
                Pair pair = (Pair) this.f6611b.n(iW);
                if (iW == 0 && pair == null) {
                    fArr = new float[iB];
                    for (int i14 = 0; i14 < iB; i14++) {
                        fArr[i14] = v10.a(i14);
                    }
                } else if (iW == this.f6612c && pair == null) {
                    fArr = new float[iB];
                    for (int i15 = 0; i15 < iB; i15++) {
                        fArr[i15] = v11.a(i15);
                    }
                } else {
                    Intrinsics.m(pair);
                    v vVar = (v) pair.e();
                    float[] fArr4 = new float[iB];
                    for (int i16 = 0; i16 < iB; i16++) {
                        fArr4[i16] = vVar.a(i16);
                    }
                    fArr = fArr4;
                }
                fArr3[i13] = fArr;
            }
            this.f6619j = fArr3;
        } else {
            if (!zG && !this.f6611b.e(0)) {
                int iF = androidx.collection.m0.f(this.f6610a, 0, 0, 0, 6, null);
                float[] fArr5 = new float[iB];
                for (int i17 = 0; i17 < iB; i17++) {
                    fArr5[i17] = v10.a(i17);
                }
                fArr3[iF] = fArr5;
            }
            if (!zG2 && !this.f6611b.e(this.f6612c)) {
                int iF2 = androidx.collection.m0.f(this.f6610a, this.f6612c, 0, 0, 6, null);
                float[] fArr6 = new float[iB];
                for (int i18 = 0; i18 < iB; i18++) {
                    fArr6[i18] = v11.a(i18);
                }
                fArr3[iF2] = fArr6;
            }
        }
        float[] fArr7 = this.f6617h;
        if (fArr7 == null) {
            Intrinsics.S("times");
            throw null;
        }
        this.f6618i = new v1(fArr7, fArr3, this.f6614e);
    }

    @Override // androidx.compose.animation.core.z4
    public int a() {
        return this.f6612c;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        int iE = (int) x4.e(this, j10 / 1000000);
        q(v10, v11, v12);
        int iN = n(iE);
        V v13 = this.f6616g;
        Intrinsics.m(v13);
        v1 v1Var = this.f6618i;
        Intrinsics.m(v1Var);
        v1Var.e(o(iN, iE), v13, iN);
        return v13;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        int iE = (int) x4.e(this, j10 / 1000000);
        Pair pair = (Pair) this.f6611b.n(iE);
        if (pair != null) {
            return (V) pair.e();
        }
        if (iE >= this.f6612c) {
            return v11;
        }
        if (iE <= 0) {
            return v10;
        }
        q(v10, v11, v12);
        int iN = n(iE);
        V v13 = this.f6615f;
        Intrinsics.m(v13);
        v1 v1Var = this.f6618i;
        Intrinsics.m(v1Var);
        v1Var.b(o(iN, iE), v13, iN);
        return v13;
    }

    @Override // androidx.compose.animation.core.z4
    public int k() {
        return this.f6613d;
    }
}