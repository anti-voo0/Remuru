package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B;\b\u0016\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fBE\b\u0000\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u000b\u0010\u0014J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010%J/\u0010(\u001a\u00028\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010)J/\u0010*\u001a\u00028\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b*\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\t\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b+\u00101R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b3\u00101R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u0016\u00109\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010>R\u0018\u0010D\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010>R\u0016\u0010F\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010<R\u0016\u0010G\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010<R\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010I¨\u0006K"}, d2 = {"Landroidx/compose/animation/core/f5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/z4;", "", "", "Lkotlin/Pair;", "Landroidx/compose/animation/core/l0;", "keyframes", "durationMillis", "delayMillis", "<init>", "(Ljava/util/Map;II)V", "Landroidx/collection/m0;", "timestamps", "Landroidx/collection/q0;", "Landroidx/compose/animation/core/e5;", "defaultEasing", "Landroidx/compose/animation/core/a0;", "initialArcMode", "(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "initialValue", "targetValue", "initialVelocity", "", "q", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V", "timeMillis", "", "o", "(I)F", "index", "", "asFraction", "p", "(IIZ)F", "n", "(I)I", "", "playTimeNanos", "i", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "g", "a", "Landroidx/collection/m0;", "b", "Landroidx/collection/q0;", "c", "I", "()I", "d", "k", "e", "Landroidx/compose/animation/core/l0;", "f", "", "[I", "modes", "", "h", "[F", "times", "Landroidx/compose/animation/core/v;", "valueVector", "j", "velocityVector", "lastInitialValue", "l", "lastTargetValue", "m", "posArray", "slopeArray", "Landroidx/compose/animation/core/b0;", "Landroidx/compose/animation/core/b0;", "arcSpline", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n*L\n1#1,1038:1\n216#2,2:1039\n216#2,2:1041\n65#3:1043\n65#3:1044\n65#3:1045\n70#3:1047\n71#4:1046\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedKeyframesSpec\n*L\n246#1:1039,2\n259#1:1041,2\n301#1:1043\n304#1:1044\n335#1:1045\n469#1:1047\n418#1:1046\n*E\n"})
public final class f5<V extends v> implements z4<V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f6590p = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.m0 f6591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.q0<e5<V>> f6592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final l0 f6595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private int[] f6597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private float[] f6598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private V f6599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private V f6600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private V f6601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private V f6602l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private float[] f6603m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private float[] f6604n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private b0 f6605o;

    public /* synthetic */ f5(androidx.collection.m0 m0Var, androidx.collection.q0 q0Var, int i10, int i11, l0 l0Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0Var, q0Var, i10, i11, l0Var, i12);
    }

    private final int n(int i10) {
        int iF = androidx.collection.m0.f(this.f6591a, i10, 0, 0, 6, null);
        return iF < -1 ? -(iF + 2) : iF;
    }

    private final float o(int i10) {
        return p(n(i10), i10, false);
    }

    private final float p(int i10, int i11, boolean z10) {
        l0 l0VarG;
        float f10;
        androidx.collection.m0 m0Var = this.f6591a;
        if (i10 >= m0Var.f6066b - 1) {
            f10 = i11;
        } else {
            int iW = m0Var.w(i10);
            int iW2 = this.f6591a.w(i10 + 1);
            if (i11 == iW) {
                f10 = iW;
            } else {
                int i12 = iW2 - iW;
                e5 e5Var = (e5) this.f6592b.n(iW);
                if (e5Var == null || (l0VarG = e5Var.g()) == null) {
                    l0VarG = this.f6595e;
                }
                float f11 = i12;
                float fA = l0VarG.a((i11 - iW) / f11);
                if (z10) {
                    return fA;
                }
                f10 = (f11 * fA) + iW;
            }
        }
        return f10 / 1000;
    }

    private final void q(V v10, V v11, V v12) {
        float[] fArr;
        boolean z10 = this.f6605o != x4.f7014c;
        if (this.f6599i == null) {
            this.f6599i = (V) v10.c();
            this.f6600j = (V) v12.c();
            int i10 = this.f6591a.f6066b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = this.f6591a.w(i11) / 1000;
            }
            this.f6598h = fArr2;
            int i12 = this.f6591a.f6066b;
            int[] iArr = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                e5 e5Var = (e5) this.f6592b.n(this.f6591a.w(i13));
                int iF = e5Var != null ? e5Var.f() : this.f6596f;
                a0.f6396b.getClass();
                if (iF != a0.c()) {
                    z10 = true;
                }
                iArr[i13] = iF;
            }
            this.f6597g = iArr;
        }
        if (z10) {
            if (this.f6605o != x4.f7014c && Intrinsics.g(this.f6601k, v10) && Intrinsics.g(this.f6602l, v11)) {
                return;
            }
            this.f6601k = v10;
            this.f6602l = v11;
            int iB = v10.b() + (v10.b() % 2);
            this.f6603m = new float[iB];
            this.f6604n = new float[iB];
            int i14 = this.f6591a.f6066b;
            float[][] fArr3 = new float[i14][];
            for (int i15 = 0; i15 < i14; i15++) {
                int iW = this.f6591a.w(i15);
                e5 e5Var2 = (e5) this.f6592b.n(iW);
                if (iW == 0 && e5Var2 == null) {
                    fArr = new float[iB];
                    for (int i16 = 0; i16 < iB; i16++) {
                        fArr[i16] = v10.a(i16);
                    }
                } else if (iW == this.f6593c && e5Var2 == null) {
                    fArr = new float[iB];
                    for (int i17 = 0; i17 < iB; i17++) {
                        fArr[i17] = v11.a(i17);
                    }
                } else {
                    Intrinsics.m(e5Var2);
                    v vVarH = e5Var2.h();
                    float[] fArr4 = new float[iB];
                    for (int i18 = 0; i18 < iB; i18++) {
                        fArr4[i18] = vVarH.a(i18);
                    }
                    fArr = fArr4;
                }
                fArr3[i15] = fArr;
            }
            this.f6605o = new b0(this.f6597g, this.f6598h, fArr3);
        }
    }

    @Override // androidx.compose.animation.core.z4
    public int a() {
        return this.f6593c;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        long jE = x4.e(this, j10 / 1000000);
        if (jE < 0) {
            return v12;
        }
        q(v10, v11, v12);
        V v13 = this.f6600j;
        Intrinsics.m(v13);
        int i10 = 0;
        if (this.f6605o != x4.f7014c) {
            float fO = o((int) jE);
            float[] fArr = this.f6604n;
            this.f6605o.b(fO, fArr);
            int length = fArr.length;
            while (i10 < length) {
                v13.e(i10, fArr[i10]);
                i10++;
            }
        } else {
            v vVarI = i((jE - 1) * 1000000, v10, v11, v12);
            v vVarI2 = i(jE * 1000000, v10, v11, v12);
            int iB = vVarI.b();
            while (i10 < iB) {
                v13.e(i10, (vVarI.a(i10) - vVarI2.a(i10)) * 1000.0f);
                i10++;
            }
        }
        return v13;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        v vVarH;
        v vVarH2;
        int iE = (int) x4.e(this, j10 / 1000000);
        e5 e5Var = (e5) this.f6592b.n(iE);
        if (e5Var != null) {
            return (V) e5Var.h();
        }
        if (iE >= this.f6593c) {
            return v11;
        }
        if (iE <= 0) {
            return v10;
        }
        q(v10, v11, v12);
        V v13 = this.f6599i;
        Intrinsics.m(v13);
        int i10 = 0;
        if (this.f6605o != x4.f7014c) {
            float fO = o(iE);
            float[] fArr = this.f6603m;
            this.f6605o.a(fO, fArr);
            int length = fArr.length;
            while (i10 < length) {
                v13.e(i10, fArr[i10]);
                i10++;
            }
        } else {
            int iN = n(iE);
            float fP = p(iN, iE, true);
            e5 e5Var2 = (e5) this.f6592b.n(this.f6591a.w(iN));
            if (e5Var2 != null && (vVarH2 = e5Var2.h()) != null) {
                v10 = (V) vVarH2;
            }
            e5 e5Var3 = (e5) this.f6592b.n(this.f6591a.w(iN + 1));
            if (e5Var3 != null && (vVarH = e5Var3.h()) != null) {
                v11 = (V) vVarH;
            }
            int iB = v13.b();
            while (i10 < iB) {
                v13.e(i10, (v11.a(i10) * fP) + ((1 - fP) * v10.a(i10)));
                i10++;
            }
        }
        return v13;
    }

    @Override // androidx.compose.animation.core.z4
    public int k() {
        return this.f6594d;
    }

    private f5(androidx.collection.m0 m0Var, androidx.collection.q0<e5<V>> q0Var, int i10, int i11, l0 l0Var, int i12) {
        this.f6591a = m0Var;
        this.f6592b = q0Var;
        this.f6593c = i10;
        this.f6594d = i11;
        this.f6595e = l0Var;
        this.f6596f = i12;
        this.f6597g = x4.f7012a;
        this.f6598h = x4.f7013b;
        this.f6603m = x4.f7013b;
        this.f6604n = x4.f7013b;
        this.f6605o = x4.f7014c;
    }

    public /* synthetic */ f5(Map map, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, i10, (i12 & 4) != 0 ? 0 : i11);
    }

    public f5(@qd.l Map<Integer, ? extends Pair<? extends V, ? extends l0>> map, int i10, int i11) {
        androidx.collection.y1 y1Var = new androidx.collection.y1(map.size() + 2, null);
        Iterator<Map.Entry<Integer, ? extends Pair<? extends V, ? extends l0>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            y1Var.b0(it.next().getKey().intValue());
        }
        if (!map.containsKey(0)) {
            y1Var.a0(0, 0);
        }
        if (!map.containsKey(Integer.valueOf(i10))) {
            y1Var.b0(i10);
        }
        y1Var.x0();
        androidx.collection.a2 a2Var = new androidx.collection.a2(0, 1, null);
        for (Map.Entry<Integer, ? extends Pair<? extends V, ? extends l0>> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Pair<? extends V, ? extends l0> value = entry.getValue();
            V vE = value.e();
            l0 l0VarF = value.f();
            a0.f6396b.getClass();
            a2Var.j0(iIntValue, new e5(vE, l0VarF, a0.c(), null));
        }
        l0 l0VarE = v0.e();
        a0.f6396b.getClass();
        this(y1Var, a2Var, i10, i11, l0VarE, a0.c());
    }
}