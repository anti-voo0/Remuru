package androidx.compose.animation.core;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0012\u000eB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/animation/core/s1;", "T", "Landroidx/compose/animation/core/k0;", "Landroidx/compose/animation/core/s1$b;", "config", "<init>", "(Landroidx/compose/animation/core/s1$b;)V", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/b4;", "converter", "Landroidx/compose/animation/core/f5;", "i", "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/f5;", "a", "Landroidx/compose/animation/core/s1$b;", "h", "()Landroidx/compose/animation/core/s1$b;", "b", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1096:1\n382#2,4:1097\n354#2,6:1101\n364#2,3:1108\n367#2,9:1112\n386#2:1121\n425#2:1122\n425#2:1123\n1399#3:1107\n1270#3:1111\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec\n*L\n667#1:1097,4\n667#1:1101,6\n667#1:1108,3\n667#1:1112,9\n667#1:1121\n677#1:1122\n680#1:1123\n667#1:1107\n667#1:1111\n*E\n"})
public final class s1<T> implements k0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6907b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b<T> f6908a;

    /* JADX INFO: compiled from: AnimationSpec.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/core/s1$a;", "T", "Landroidx/compose/animation/core/q1;", "value", "Landroidx/compose/animation/core/l0;", "easing", "Landroidx/compose/animation/core/a0;", "arcMode", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "I", "e", "f", "(I)V", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a<T> extends q1<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f6909e = 8;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f6910d;

        public /* synthetic */ a(Object obj, l0 l0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, l0Var, i10);
        }

        public final int e() {
            return this.f6910d;
        }

        public boolean equals(@qd.m Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(aVar.b(), b()) && Intrinsics.g(aVar.a(), a()) && aVar.f6910d == this.f6910d;
        }

        public final void f(int i10) {
            this.f6910d = i10;
        }

        public int hashCode() {
            T tB = b();
            return a().hashCode() + r1.a(this.f6910d, (tB != null ? tB.hashCode() : 0) * 31, 31);
        }

        private a(T t10, l0 l0Var, int i10) {
            super(t10, l0Var, null);
            this.f6910d = i10;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Object obj, l0 l0Var, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            l0Var = (i11 & 2) != 0 ? v0.e() : l0Var;
            if ((i11 & 4) != 0) {
                a0.f6396b.getClass();
                i10 = a0.c();
            }
            this(obj, l0Var, i10);
        }
    }

    /* JADX INFO: compiled from: AnimationSpec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00028\u0001H\u0010¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\n\u001a\u00020\tH\u0096\u0004¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0014\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0087\u0004¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0086\u0004¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/s1$b;", "T", "Landroidx/compose/animation/core/t1;", "Landroidx/compose/animation/core/s1$a;", "<init>", "()V", "value", "l", "(Ljava/lang/Object;)Landroidx/compose/animation/core/s1$a;", "", "timeStamp", "j", "(Ljava/lang/Object;I)Landroidx/compose/animation/core/s1$a;", "", "fraction", "k", "(Ljava/lang/Object;F)Landroidx/compose/animation/core/s1$a;", "Landroidx/compose/animation/core/l0;", "easing", "", "n", "(Landroidx/compose/animation/core/s1$a;Landroidx/compose/animation/core/l0;)V", "Landroidx/compose/animation/core/a0;", "arcMode", "m", "(Landroidx/compose/animation/core/s1$a;I)Landroidx/compose/animation/core/s1$a;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1096:1\n1#2:1097\n26#3:1098\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig\n*L\n617#1:1098\n*E\n"})
    public static final class b<T> extends t1<T, a<T>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f6911e = 8;

        public b() {
            super(null);
        }

        @Override // androidx.compose.animation.core.t1
        @qd.l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a<T> a(T t10, @androidx.annotation.g0(from = 0) int i10) {
            a<T> aVar = new a<>(t10, null, 0, 6, null);
            f().j0(i10, aVar);
            return aVar;
        }

        @Override // androidx.compose.animation.core.t1
        @qd.l
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a<T> b(T t10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
            return a(t10, Math.round(e() * f10));
        }

        @Override // androidx.compose.animation.core.t1
        @qd.l
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a<T> c(T t10) {
            return new a<>(t10, null, 0, 6, null);
        }

        @qd.l
        public final a<T> m(@qd.l a<T> aVar, int i10) {
            aVar.f(i10);
            return aVar;
        }

        @Deprecated(message = "Use version that returns an instance of the entity so it can be re-used in other keyframe builders.", replaceWith = @ReplaceWith(expression = "this using easing", imports = {}))
        public final void n(@qd.l a<T> aVar, @qd.l l0 l0Var) {
            aVar.c(l0Var);
        }
    }

    public s1(@qd.l b<T> bVar) {
        this.f6908a = bVar;
    }

    @qd.l
    public final b<T> h() {
        return this.f6908a;
    }

    @Override // androidx.compose.animation.core.k0, androidx.compose.animation.core.z0, androidx.compose.animation.core.n
    @qd.l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public <V extends v> f5<V> a(@qd.l b4<T, V> b4Var) {
        long[] jArr;
        int[] iArr;
        Object obj;
        long[] jArr2;
        int[] iArr2;
        int i10;
        Object obj2;
        Object obj3 = null;
        androidx.collection.y1 y1Var = new androidx.collection.y1(this.f6908a.f().f6159e + 2, null);
        androidx.collection.a2 a2Var = new androidx.collection.a2(this.f6908a.f().f6159e);
        androidx.collection.a2<a<T>> a2VarF = this.f6908a.f();
        int[] iArr3 = a2VarF.f6156b;
        Object[] objArr = a2VarF.f6157c;
        long[] jArr3 = a2VarF.f6155a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr3[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((255 & j10) < 128) {
                            int i15 = (i11 << 3) + i14;
                            int i16 = iArr3[i15];
                            a aVar = (a) objArr[i15];
                            y1Var.b0(i16);
                            i10 = i12;
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            obj2 = null;
                            a2Var.j0(i16, new e5((v) b4Var.a().invoke(aVar.b()), aVar.a(), aVar.e(), null));
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            i10 = i12;
                            obj2 = obj3;
                        }
                        j10 >>= i10;
                        i14++;
                        obj3 = obj2;
                        i12 = i10;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    obj = obj3;
                    if (i13 != i12) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    obj = obj3;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                obj3 = obj;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        }
        if (!this.f6908a.f().e(0)) {
            y1Var.a0(0, 0);
        }
        if (!this.f6908a.f().e(this.f6908a.e())) {
            y1Var.b0(this.f6908a.e());
        }
        y1Var.x0();
        int iE = this.f6908a.e();
        int iD = this.f6908a.d();
        l0 l0VarE = v0.e();
        a0.f6396b.getClass();
        return new f5<>(y1Var, a2Var, iE, iD, l0VarE, a0.c(), null);
    }
}