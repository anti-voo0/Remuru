package androidx.compose.animation.core;

import androidx.compose.animation.core.s1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u000fB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\b\b\u0001\u0010\u000b*\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/u1;", "T", "Landroidx/compose/animation/core/k0;", "Landroidx/compose/animation/core/u1$a;", "config", "<init>", "(Landroidx/compose/animation/core/u1$a;)V", "", "periodicBias", "(Landroidx/compose/animation/core/u1$a;F)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/z4;", "a", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;", "Landroidx/compose/animation/core/u1$a;", "h", "()Landroidx/compose/animation/core/u1$a;", "b", "F", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesWithSplineSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1096:1\n382#2,4:1097\n354#2,6:1101\n364#2,3:1108\n367#2,9:1112\n386#2:1121\n425#2:1122\n425#2:1123\n1399#3:1107\n1270#3:1111\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesWithSplineSpec\n*L\n787#1:1097,4\n787#1:1101,6\n787#1:1108,3\n787#1:1112,9\n787#1:1121\n791#1:1122\n794#1:1123\n787#1:1107\n787#1:1111\n*E\n"})
public final class u1<T> implements k0<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6963c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a<T> f6964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6965b;

    /* JADX INFO: compiled from: AnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00028\u0001H\u0010¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/animation/core/u1$a;", "T", "Landroidx/compose/animation/core/t1;", "Landroidx/compose/animation/core/s1$a;", "<init>", "()V", "value", "j", "(Ljava/lang/Object;)Landroidx/compose/animation/core/s1$a;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a<T> extends t1<T, s1.a<T>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f6966e = 8;

        public a() {
            super(null);
        }

        @Override // androidx.compose.animation.core.t1
        @qd.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public s1.a<T> c(T t10) {
            return new s1.a<>(t10, null, 0, 6, null);
        }
    }

    public u1(@qd.l a<T> aVar) {
        this.f6964a = aVar;
        this.f6965b = Float.NaN;
    }

    @qd.l
    public final a<T> h() {
        return this.f6964a;
    }

    @Override // androidx.compose.animation.core.n
    @qd.l
    public <V extends v> z4<V> a(@qd.l b4<T, V> b4Var) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i10;
        androidx.collection.a2<s1.a<T>> a2VarF = this.f6964a.f();
        androidx.collection.y1 y1Var = new androidx.collection.y1(a2VarF.f6159e + 2, null);
        androidx.collection.a2 a2Var = new androidx.collection.a2(a2VarF.f6159e);
        int[] iArr3 = a2VarF.f6156b;
        Object[] objArr3 = a2VarF.f6157c;
        long[] jArr = a2VarF.f6155a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((255 & j10) < 128) {
                            int i15 = (i11 << 3) + i14;
                            int i16 = iArr3[i15];
                            s1.a aVar = (s1.a) objArr3[i15];
                            y1Var.b0(i16);
                            i10 = i12;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            a2Var.j0(i16, new Pair(b4Var.a().invoke(aVar.b()), aVar.a()));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i10 = i12;
                        }
                        j10 >>= i10;
                        i14++;
                        i12 = i10;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i13 != i12) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!a2VarF.e(0)) {
            y1Var.a0(0, 0);
        }
        if (!a2VarF.e(this.f6964a.e())) {
            y1Var.b0(this.f6964a.e());
        }
        y1Var.x0();
        return new g5(y1Var, a2Var, this.f6964a.e(), this.f6964a.d(), this.f6965b);
    }

    public u1(@qd.l a<T> aVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        this(aVar);
        this.f6965b = f10;
    }
}