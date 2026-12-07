package androidx.collection;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SimpleArrayMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0012\u001a\u00028\u0002\"\n\b\u0002\u0010\u0010*\u0004\u0018\u00018\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u0002H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0007J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00028\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b \u0010\u001bJ\u001a\u0010!\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00028\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b#\u0010\u0013J\u0017\u0010%\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00028\u00012\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010&J\u001f\u0010(\u001a\u00028\u00012\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b,\u0010\u0013J'\u0010-\u001a\u00020\u00142\u0016\u0010\b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b-\u0010\tJ!\u0010.\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b.\u0010\u0013J\u0019\u0010/\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b/\u0010\"J\u001f\u0010/\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00028\u00012\u0006\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010&J!\u00102\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b2\u0010\u0013J'\u00102\u001a\u00020\u00192\u0006\u0010\n\u001a\u00028\u00002\u0006\u00103\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u0001H\u0016¢\u0006\u0004\b2\u00105J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\u000fJ\u001a\u00108\u001a\u00020\u00192\b\u00107\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b8\u0010\u001bJ\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u000fJ\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010>R\u001e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010AR\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010C¨\u0006D"}, d2 = {"Landroidx/collection/o3;", "K", "V", "", "", "capacity", "<init>", "(I)V", "map", "(Landroidx/collection/o3;)V", "key", "hash", "d", "(Ljava/lang/Object;I)I", "g", "()I", "T", "defaultValue", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "clear", "()V", "minimumCapacity", "b", "", "containsKey", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)I", "value", "a", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", "index", "h", "(I)Ljava/lang/Object;", "l", "k", "(ILjava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "put", "i", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "j", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "", "[I", "hashes", "", "[Ljava/lang/Object;", "array", "I", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,761:1\n299#1,5:762\n299#1,5:767\n59#2,5:772\n59#2,5:777\n59#2,5:782\n59#2,5:788\n1#3:787\n*S KotlinDebug\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n*L\n278#1:762,5\n294#1:767,5\n315#1:772,5\n330#1:777,5\n346#1:782,5\n512#1:788,5\n*E\n"})
public class o3<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f6130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Object[] f6131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6132c;

    @JvmOverloads
    public o3() {
        this(0, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends V> T c(Object obj, T t10) {
        int iE = e(obj);
        return iE >= 0 ? (T) this.f6131b[(iE << 1) + 1] : t10;
    }

    private final int d(K k10, int i10) {
        int i11 = this.f6132c;
        if (i11 == 0) {
            return -1;
        }
        int iA = r.a.a(this.f6130a, i11, i10);
        if (iA < 0 || Intrinsics.g(k10, this.f6131b[iA << 1])) {
            return iA;
        }
        int i12 = iA + 1;
        while (i12 < i11 && this.f6130a[i12] == i10) {
            if (Intrinsics.g(k10, this.f6131b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iA - 1; i13 >= 0 && this.f6130a[i13] == i10; i13--) {
            if (Intrinsics.g(k10, this.f6131b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    private final int g() {
        int i10 = this.f6132c;
        if (i10 == 0) {
            return -1;
        }
        int iA = r.a.a(this.f6130a, i10, 0);
        if (iA < 0 || this.f6131b[iA << 1] == null) {
            return iA;
        }
        int i11 = iA + 1;
        while (i11 < i10 && this.f6130a[i11] == 0) {
            if (this.f6131b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = iA - 1; i12 >= 0 && this.f6130a[i12] == 0; i12--) {
            if (this.f6131b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    @JvmName(name = "__restricted$indexOfValue")
    public final int a(V v10) {
        int i10 = this.f6132c * 2;
        Object[] objArr = this.f6131b;
        if (v10 == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (v10.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public void b(int i10) {
        int i11 = this.f6132c;
        int[] iArr = this.f6130a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6130a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6131b, i10 * 2);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6131b = objArrCopyOf;
        }
        if (this.f6132c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f6132c > 0) {
            this.f6130a = r.a.f118242a;
            this.f6131b = r.a.f118244c;
            this.f6132c = 0;
        }
        if (this.f6132c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K k10) {
        return e(k10) >= 0;
    }

    public boolean containsValue(V v10) {
        return a(v10) >= 0;
    }

    public int e(K k10) {
        return k10 == null ? g() : d(k10, k10.hashCode());
    }

    public boolean equals(@qd.m Object obj) {
        int i10;
        int i11;
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof o3) {
                if (size() == ((o3) obj).size()) {
                    o3 o3Var = (o3) obj;
                    int i12 = this.f6132c;
                    for (0; i11 < i12; i11 + 1) {
                        K kH = h(i11);
                        V vL = l(i11);
                        Object obj2 = o3Var.get(kH);
                        if (vL == null) {
                            i11 = (obj2 == null && o3Var.containsKey(kH)) ? i11 + 1 : 0;
                        } else if (vL.equals(obj2)) {
                        }
                    }
                    return true;
                }
            } else if ((obj instanceof Map) && size() == ((Map) obj).size()) {
                int i13 = this.f6132c;
                for (0; i10 < i13; i10 + 1) {
                    K kH2 = h(i10);
                    V vL2 = l(i10);
                    Object obj3 = ((Map) obj).get(kH2);
                    if (vL2 == null) {
                        i10 = (obj3 == null && ((Map) obj).containsKey(kH2)) ? i10 + 1 : 0;
                    } else if (vL2.equals(obj3)) {
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @qd.m
    public V get(K k10) {
        int iE = e(k10);
        if (iE >= 0) {
            return (V) this.f6131b[(iE << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(@qd.m Object obj, V v10) {
        int iE = e(obj);
        return iE >= 0 ? (V) this.f6131b[(iE << 1) + 1] : v10;
    }

    public K h(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f6132c) {
            z10 = true;
        }
        if (z10) {
            return (K) this.f6131b[i10 << 1];
        }
        r.f.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public int hashCode() {
        int[] iArr = this.f6130a;
        Object[] objArr = this.f6131b;
        int i10 = this.f6132c;
        int i11 = 1;
        int i12 = 0;
        int iHashCode = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return iHashCode;
    }

    public void i(@qd.l o3<? extends K, ? extends V> map) {
        Intrinsics.p(map, "map");
        int i10 = map.f6132c;
        b(this.f6132c + i10);
        if (this.f6132c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(map.h(i11), map.l(i11));
            }
        } else if (i10 > 0) {
            ArraysKt.z0(map.f6130a, this.f6130a, 0, 0, i10);
            ArraysKt.B0(map.f6131b, this.f6131b, 0, 0, i10 << 1);
            this.f6132c = i10;
        }
    }

    public boolean isEmpty() {
        return this.f6132c <= 0;
    }

    public V j(int i10) {
        if (!(i10 >= 0 && i10 < this.f6132c)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        Object[] objArr = this.f6131b;
        int i11 = i10 << 1;
        V v10 = (V) objArr[i11 + 1];
        int i12 = this.f6132c;
        if (i12 <= 1) {
            clear();
            return v10;
        }
        int i13 = i12 - 1;
        int[] iArr = this.f6130a;
        if (iArr.length <= 8 || i12 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                ArraysKt.z0(iArr, iArr, i10, i14, i12);
                Object[] objArr2 = this.f6131b;
                ArraysKt.B0(objArr2, objArr2, i11, i14 << 1, i12 << 1);
            }
            Object[] objArr3 = this.f6131b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i12 > 8 ? i12 + (i12 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6130a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6131b, i16 << 1);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6131b = objArrCopyOf;
            if (i12 != this.f6132c) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                ArraysKt.z0(iArr, this.f6130a, 0, 0, i10);
                ArraysKt.B0(objArr, this.f6131b, 0, 0, i11);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                ArraysKt.z0(iArr, this.f6130a, i10, i17, i12);
                ArraysKt.B0(objArr, this.f6131b, i11, i17 << 1, i12 << 1);
            }
        }
        if (i12 != this.f6132c) {
            throw new ConcurrentModificationException();
        }
        this.f6132c = i13;
        return v10;
    }

    public V k(int i10, V v10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f6132c) {
            z10 = true;
        }
        if (!z10) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f6131b;
        V v11 = (V) objArr[i11];
        objArr[i11] = v10;
        return v11;
    }

    public V l(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f6132c) {
            z10 = true;
        }
        if (z10) {
            return (V) this.f6131b[(i10 << 1) + 1];
        }
        r.f.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    @qd.m
    public V put(K k10, V v10) {
        int i10 = this.f6132c;
        int iHashCode = k10 != null ? k10.hashCode() : 0;
        int iD = k10 != null ? d(k10, iHashCode) : g();
        if (iD >= 0) {
            int i11 = (iD << 1) + 1;
            Object[] objArr = this.f6131b;
            V v11 = (V) objArr[i11];
            objArr[i11] = v10;
            return v11;
        }
        int i12 = ~iD;
        int[] iArr = this.f6130a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6130a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6131b, i13 << 1);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6131b = objArrCopyOf;
            if (i10 != this.f6132c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f6130a;
            int i14 = i12 + 1;
            ArraysKt.z0(iArr2, iArr2, i14, i12, i10);
            Object[] objArr2 = this.f6131b;
            ArraysKt.B0(objArr2, objArr2, i14 << 1, i12 << 1, this.f6132c << 1);
        }
        int i15 = this.f6132c;
        if (i10 == i15) {
            int[] iArr3 = this.f6130a;
            if (i12 < iArr3.length) {
                iArr3[i12] = iHashCode;
                Object[] objArr3 = this.f6131b;
                int i16 = i12 << 1;
                objArr3[i16] = k10;
                objArr3[i16 + 1] = v10;
                this.f6132c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @qd.m
    public V putIfAbsent(K k10, V v10) {
        V v11 = get(k10);
        return v11 == null ? put(k10, v10) : v11;
    }

    @qd.m
    public V remove(K k10) {
        int iE = e(k10);
        if (iE >= 0) {
            return j(iE);
        }
        return null;
    }

    @qd.m
    public V replace(K k10, V v10) {
        int iE = e(k10);
        if (iE >= 0) {
            return k(iE, v10);
        }
        return null;
    }

    public int size() {
        return this.f6132c;
    }

    @qd.l
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f6132c * 28);
        sb2.append('{');
        int i10 = this.f6132c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            K kH = h(i11);
            if (kH != sb2) {
                sb2.append(kH);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            V vL = l(i11);
            if (vL != sb2) {
                sb2.append(vL);
            } else {
                sb2.append("(this Map)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    @JvmOverloads
    public o3(int i10) {
        this.f6130a = i10 == 0 ? r.a.f118242a : new int[i10];
        this.f6131b = i10 == 0 ? r.a.f118244c : new Object[i10 << 1];
    }

    public boolean remove(K k10, V v10) {
        int iE = e(k10);
        if (iE < 0 || !Intrinsics.g(v10, l(iE))) {
            return false;
        }
        j(iE);
        return true;
    }

    public boolean replace(K k10, V v10, V v11) {
        int iE = e(k10);
        if (iE < 0 || !Intrinsics.g(v10, l(iE))) {
            return false;
        }
        k(iE, v11);
        return true;
    }

    public /* synthetic */ o3(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public o3(@qd.m o3<? extends K, ? extends V> o3Var) {
        this(0, 1, null);
        if (o3Var != null) {
            i(o3Var);
        }
    }
}