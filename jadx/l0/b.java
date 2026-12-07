package l0;

import androidx.collection.a3;
import androidx.collection.n2;
import androidx.collection.r2;
import androidx.collection.z2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SafeMultiValueMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0081@\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u00012\u00020\u0001:\u0001\u000bB\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\"\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002!\u0010!\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u001eH\u0086\b¢\u0006\u0004\b\"\u0010#J3\u0010$\u001a\u00020\n2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u001eH\u0086\b¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u0001*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b&\u0010\u0016J\u0016\u0010'\u001a\u00028\u0001*\u0004\u0018\u00010\u0001H\u0080\b¢\u0006\u0004\b'\u0010\u0016J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u00062"}, d2 = {"Ll0/b;", "", "K", "V", "Landroidx/collection/r2;", "map", "d", "(Landroidx/collection/r2;)Landroidx/collection/r2;", "key", "value", "", "a", "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V", "c", "(Landroidx/collection/r2;)V", "", "f", "(Landroidx/collection/r2;Ljava/lang/Object;)Z", "l", "(Landroidx/collection/r2;)Z", "m", "o", "(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;", "defaultIfAbsent", "p", "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "n", "Landroidx/collection/z2;", "u", "(Landroidx/collection/r2;)Landroidx/collection/z2;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "block", "i", "(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "j", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V", "q", "t", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/collection/r2;", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSafeMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,169:1\n160#1,6:175\n160#1,6:189\n160#1,6:195\n160#1,6:201\n160#1,6:238\n694#2,5:170\n701#2,8:181\n1516#3:207\n372#4,3:208\n329#4,6:211\n339#4,3:218\n342#4,9:222\n375#4:231\n372#4,3:244\n329#4,6:247\n339#4,3:254\n342#4,2:258\n345#4,6:266\n375#4:272\n1399#5:217\n1270#5:221\n1399#5:253\n1270#5:257\n287#6,6:232\n287#6,6:260\n*S KotlinDebug\n*F\n+ 1 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n*L\n50#1:175,6\n75#1:189,6\n93#1:195,6\n110#1:201,6\n133#1:238,6\n42#1:170,5\n42#1:181,8\n117#1:207\n118#1:208,3\n118#1:211,6\n118#1:218,3\n118#1:222,9\n118#1:231\n139#1:244,3\n139#1:247,6\n139#1:254,3\n139#1:258,2\n139#1:266,6\n139#1:272\n118#1:217\n118#1:221\n139#1:253\n139#1:257\n131#1:232,6\n142#1:260,6\n*E\n"})
public final class b<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final r2<Object, Object> f111161a;

    /* JADX INFO: compiled from: SafeMultiValueMap.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\b"}, d2 = {"Ll0/b$a;", "", "value", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f111162b = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Object f111163a;

        public a(@l Object obj) {
            this.f111163a = obj;
        }

        @l
        public final Object a() {
            return this.f111163a;
        }
    }

    private /* synthetic */ b(r2 r2Var) {
        this.f111161a = r2Var;
    }

    public static final void a(r2<Object, Object> r2Var, K k10, V v10) {
        Object objI;
        if (k10 == null) {
            k10 = (K) c.f111164a;
        }
        int iO = r2Var.O(k10);
        boolean z10 = iO < 0;
        Object objA = null;
        Object obj = z10 ? null : r2Var.f6002c[iO];
        if (obj == null) {
            objI = q(r2Var, v10);
        } else if (obj instanceof n2) {
            n2 n2Var = (n2) obj;
            n2Var.a0(v10);
            objI = n2Var;
        } else {
            if (obj instanceof a) {
                objA = ((a) obj).a();
            } else if (obj != c.f111164a) {
                objA = obj;
            }
            objI = a3.i(objA, v10);
        }
        if (!z10) {
            r2Var.f6002c[iO] = objI;
            return;
        }
        int i10 = ~iO;
        r2Var.f6001b[i10] = k10;
        r2Var.f6002c[i10] = objI;
    }

    public static final /* synthetic */ b b(r2 r2Var) {
        return new b(r2Var);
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

    public static final boolean f(r2<Object, Object> r2Var, K k10) {
        if (k10 == null) {
            k10 = (K) c.f111164a;
        }
        return r2Var.f(k10);
    }

    public static boolean g(r2<Object, Object> r2Var, Object obj) {
        return (obj instanceof b) && Intrinsics.g(r2Var, ((b) obj).f111161a);
    }

    public static final boolean h(r2<Object, Object> r2Var, r2<Object, Object> r2Var2) {
        return Intrinsics.g(r2Var, r2Var2);
    }

    public static final void i(r2<Object, Object> r2Var, K k10, @l Function1<? super V, Unit> function1) {
        if (k10 == null) {
            k10 = (K) c.f111164a;
        }
        Object objP = r2Var.p(k10);
        if (objP != null) {
            if (!(objP instanceof n2)) {
                if (objP instanceof a) {
                    objP = ((a) objP).a();
                } else if (objP == c.f111164a) {
                    objP = null;
                }
                function1.invoke(objP);
                return;
            }
            n2 n2Var = (n2) objP;
            Object[] objArr = n2Var.f6297a;
            int i10 = n2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                function1.invoke(objArr[i11]);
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
                            Intrinsics.n(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>");
                            n2 n2Var = (n2) obj;
                            Object[] objArr2 = n2Var.f6297a;
                            int i13 = n2Var.f6298b;
                            for (int i14 = 0; i14 < i13; i14++) {
                                function1.invoke(objArr2[i14]);
                            }
                        } else {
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

    public static int k(r2<Object, Object> r2Var) {
        return r2Var.hashCode();
    }

    public static final boolean l(r2<Object, Object> r2Var) {
        return r2Var.x();
    }

    public static final boolean m(r2<Object, Object> r2Var) {
        return r2Var.y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m
    public static final V n(r2<Object, Object> r2Var, K k10, V v10) {
        if (k10 == null) {
            k10 = (K) c.f111164a;
        }
        Object objP = r2Var.p(k10);
        if (objP == null) {
            return v10;
        }
        if (!(objP instanceof n2)) {
            V v11 = (V) r2Var.l0(k10);
            if (v11 instanceof a) {
                return (V) ((a) v11).a();
            }
            if (v11 == c.f111164a) {
                return null;
            }
            return v11;
        }
        n2 n2Var = (n2) objP;
        V v12 = (V) n2Var.J0(0);
        if (n2Var.H()) {
            r2Var.l0(k10);
        }
        if (n2Var.f6298b == 1) {
            r2Var.q0(k10, q(r2Var, n2Var.m()));
        }
        return v12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m
    public static final V o(r2<Object, Object> r2Var, K k10) {
        if (k10 == null) {
            k10 = (K) c.f111164a;
        }
        V v10 = (V) r2Var.p(k10);
        if (v10 == 0) {
            return null;
        }
        if (v10 instanceof n2) {
            n2 n2Var = (n2) v10;
            V v11 = (V) n2Var.J0(n2Var.f6298b - 1);
            if (n2Var.f6298b == 1) {
                r2Var.q0(k10, q(r2Var, n2Var.m()));
            }
            return v11;
        }
        r2Var.l0(k10);
        if (v10 instanceof a) {
            return (V) ((a) v10).a();
        }
        if (v10 == c.f111164a) {
            return null;
        }
        return v10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m
    public static final V p(r2<Object, Object> r2Var, K k10, V v10) {
        if (k10 == null) {
            k10 = (K) c.f111164a;
        }
        V v11 = (V) r2Var.p(k10);
        if (v11 == 0) {
            return v10;
        }
        if (!(v11 instanceof n2)) {
            r2Var.l0(k10);
            if (v11 instanceof a) {
                return (V) ((a) v11).a();
            }
            if (v11 == c.f111164a) {
                return null;
            }
            return v11;
        }
        n2 n2Var = (n2) v11;
        V v12 = (V) n2Var.J0(n2Var.f6298b - 1);
        if (n2Var.H()) {
            r2Var.l0(k10);
        }
        if (n2Var.f6298b == 1) {
            r2Var.q0(k10, q(r2Var, n2Var.m()));
        }
        return v12;
    }

    @l
    public static final Object q(r2<Object, Object> r2Var, @m Object obj) {
        return obj instanceof n2 ? new a(obj) : obj == null ? c.f111164a : obj;
    }

    public static String r(r2<Object, Object> r2Var) {
        return "SafeMultiValueMap(map=" + r2Var + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final V t(r2<Object, Object> r2Var, @m Object obj) {
        if (obj instanceof a) {
            return (V) ((a) obj).a();
        }
        if (obj == c.f111164a) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    @l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final z2<V> u(r2<Object, Object> r2Var) {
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
                                Intrinsics.n(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>");
                                n2Var.e0((n2) obj);
                            } else {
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
        return g(this.f111161a, obj);
    }

    public int hashCode() {
        return this.f111161a.hashCode();
    }

    public final /* synthetic */ r2 s() {
        return this.f111161a;
    }

    public String toString() {
        return r(this.f111161a);
    }
}