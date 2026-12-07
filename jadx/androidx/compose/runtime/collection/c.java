package androidx.compose.runtime.collection;

import androidx.collection.a3;
import androidx.collection.n2;
import androidx.collection.r2;
import androidx.collection.z2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MultiValueMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0081@\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ;\u0010!\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u001dH\u0086\b¢\u0006\u0004\b!\u0010\"J3\u0010#\u001a\u00020\n2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u001dH\u0086\b¢\u0006\u0004\b#\u0010$J8\u0010&\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002!\u0010%\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u000f0\u001d¢\u0006\u0004\b&\u0010\"J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u00061"}, d2 = {"Landroidx/compose/runtime/collection/c;", "", "K", "V", "Landroidx/collection/r2;", "map", "d", "(Landroidx/collection/r2;)Landroidx/collection/r2;", "key", "value", "", "a", "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V", "c", "(Landroidx/collection/r2;)V", "", "f", "(Landroidx/collection/r2;Ljava/lang/Object;)Z", "Landroidx/collection/z2;", "k", "(Landroidx/collection/r2;Ljava/lang/Object;)Landroidx/collection/z2;", "m", "(Landroidx/collection/r2;)Z", "n", "p", "(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;", "o", "t", "(Landroidx/collection/r2;)Landroidx/collection/z2;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "block", "i", "(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "j", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V", "condition", "q", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/collection/r2;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n+ 8 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,152:1\n694#2,5:153\n701#2,8:162\n1409#3,4:158\n1516#4:170\n372#5,3:171\n329#5,6:174\n339#5,3:181\n342#5,9:185\n375#5:194\n372#5,3:201\n329#5,6:204\n339#5,3:211\n342#5,2:215\n345#5,6:223\n375#5:229\n1399#6:180\n1270#6:184\n1399#6:210\n1270#6:214\n287#7,6:195\n287#7,6:217\n84#7:234\n943#8,4:230\n947#8,8:235\n*S KotlinDebug\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n*L\n44#1:153,5\n44#1:162,8\n45#1:158,4\n107#1:170\n108#1:171,3\n108#1:174,6\n108#1:181,3\n108#1:185,9\n108#1:194\n129#1:201,3\n129#1:204,6\n129#1:211,3\n129#1:215,2\n129#1:223,6\n129#1:229\n108#1:180\n108#1:184\n129#1:210\n129#1:214\n121#1:195,6\n132#1:217,6\n143#1:234\n143#1:230,4\n143#1:235,8\n*E\n"})
public final class c<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final r2<Object, Object> f29585a;

    private /* synthetic */ c(r2 r2Var) {
        this.f29585a = r2Var;
    }

    public static final void a(r2<Object, Object> r2Var, @l K k10, @l V v10) {
        int iO = r2Var.O(k10);
        boolean z10 = iO < 0;
        Object obj = z10 ? null : r2Var.f6002c[iO];
        TypeIntrinsics.F(obj);
        if (obj != null) {
            if (obj instanceof n2) {
                n2 n2Var = (n2) obj;
                n2Var.a0(v10);
                v10 = (V) n2Var;
            } else {
                v10 = (V) a3.i(obj, v10);
            }
        }
        if (!z10) {
            r2Var.f6002c[iO] = v10;
            return;
        }
        int i10 = ~iO;
        r2Var.f6001b[i10] = k10;
        r2Var.f6002c[i10] = v10;
    }

    public static final /* synthetic */ c b(r2 r2Var) {
        return new c(r2Var);
    }

    public static final void c(r2<Object, Object> r2Var) {
        r2Var.K();
    }

    @l
    public static <K, V> r2<Object, Object> d(@l r2<Object, Object> r2Var) {
        return r2Var;
    }

    public static r2 e(r2 r2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        return (i10 & 1) != 0 ? new r2(0, 1, null) : r2Var;
    }

    public static final boolean f(r2<Object, Object> r2Var, @l K k10) {
        return r2Var.f(k10);
    }

    public static boolean g(r2<Object, Object> r2Var, Object obj) {
        return (obj instanceof c) && Intrinsics.g(r2Var, ((c) obj).f29585a);
    }

    public static final boolean h(r2<Object, Object> r2Var, r2<Object, Object> r2Var2) {
        return Intrinsics.g(r2Var, r2Var2);
    }

    public static final void i(r2<Object, Object> r2Var, @l K k10, @l Function1<? super V, Unit> function1) {
        z2 z2Var = (Object) r2Var.p(k10);
        if (z2Var != null) {
            if (!(z2Var instanceof n2)) {
                function1.invoke(z2Var);
                return;
            }
            z2 z2Var2 = z2Var;
            Object[] objArr = z2Var2.f6297a;
            int i10 = z2Var2.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                Intrinsics.n(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                function1.invoke(obj);
            }
        }
    }

    public static final void j(r2<Object, Object> r2Var, @l Function1<? super V, Unit> function1) {
        Object[] objArr = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        Object obj = objArr[(i10 << 3) + i12];
                        if (obj instanceof n2) {
                            z2 z2Var = (z2) obj;
                            Object[] objArr2 = z2Var.f6297a;
                            int i13 = z2Var.f6298b;
                            for (int i14 = 0; i14 < i13; i14++) {
                                Object obj2 = objArr2[i14];
                                Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                function1.invoke(obj2);
                            }
                        } else {
                            Intrinsics.n(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                            function1.invoke(obj);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    @l
    public static final z2<V> k(r2<Object, Object> r2Var, @l K k10) {
        Object objP = r2Var.p(k10);
        return objP == null ? a3.f() : objP instanceof n2 ? (z2) objP : a3.m(objP);
    }

    public static int l(r2<Object, Object> r2Var) {
        return r2Var.hashCode();
    }

    public static final boolean m(r2<Object, Object> r2Var) {
        return r2Var.x();
    }

    public static final boolean n(r2<Object, Object> r2Var) {
        return r2Var.y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m
    public static final V o(r2<Object, Object> r2Var, @l K k10) {
        V v10 = (V) r2Var.p(k10);
        if (v10 == 0) {
            return null;
        }
        if (!(v10 instanceof n2)) {
            r2Var.l0(k10);
            return v10;
        }
        n2 n2Var = (n2) v10;
        V v11 = (V) n2Var.J0(0);
        if (n2Var.H()) {
            r2Var.l0(k10);
        }
        if (n2Var.f6298b == 1) {
            r2Var.q0(k10, n2Var.m());
        }
        return v11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m
    public static final V p(r2<Object, Object> r2Var, @l K k10) {
        V v10 = (V) r2Var.p(k10);
        if (v10 == 0) {
            return null;
        }
        if (!(v10 instanceof n2)) {
            r2Var.l0(k10);
            return v10;
        }
        n2 n2Var = (n2) v10;
        V v11 = (V) b.e(n2Var);
        Intrinsics.n(v11, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (n2Var.H()) {
            r2Var.l0(k10);
        }
        if (n2Var.f6298b == 1) {
            r2Var.q0(k10, n2Var.m());
        }
        return v11;
    }

    public static final void q(r2<Object, Object> r2Var, @l K k10, @l Function1<? super V, Boolean> function1) {
        n2 n2Var = (Object) r2Var.p(k10);
        if (n2Var != null) {
            if (!(n2Var instanceof n2)) {
                if (function1.invoke(n2Var).booleanValue()) {
                    r2Var.l0(k10);
                    return;
                }
                return;
            }
            n2 n2Var2 = n2Var;
            int i10 = n2Var2.f6298b;
            Object[] objArr = n2Var2.f6297a;
            int i11 = 0;
            IntRange intRangeW1 = RangesKt.W1(0, i10);
            int iJ = intRangeW1.j();
            int iL = intRangeW1.l();
            if (iJ <= iL) {
                while (true) {
                    objArr[iJ - i11] = objArr[iJ];
                    if (function1.invoke(objArr[iJ]).booleanValue()) {
                        i11++;
                    }
                    if (iJ == iL) {
                        break;
                    } else {
                        iJ++;
                    }
                }
            }
            ArraysKt.M1(objArr, null, i10 - i11, i10);
            n2Var2.f6298b -= i11;
            if (n2Var2.H()) {
                r2Var.l0(k10);
            }
            if (n2Var2.f6298b == 1) {
                r2Var.q0(k10, n2Var2.m());
            }
        }
    }

    public static String r(r2<Object, Object> r2Var) {
        return "MultiValueMap(map=" + r2Var + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    @l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final z2<V> t(r2<Object, Object> r2Var) {
        if (r2Var.x()) {
            return a3.f();
        }
        n2 n2Var = new n2(0, 1, null);
        Object[] objArr = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof n2) {
                                Intrinsics.n(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                n2Var.e0((n2) obj);
                            } else {
                                Intrinsics.n(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                n2Var.a0(obj);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return n2Var;
    }

    public boolean equals(Object obj) {
        return g(this.f29585a, obj);
    }

    public int hashCode() {
        return this.f29585a.hashCode();
    }

    public final /* synthetic */ r2 s() {
        return this.f29585a;
    }

    public String toString() {
        return r(this.f29585a);
    }
}