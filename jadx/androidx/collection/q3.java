package androidx.collection;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SparseArrayCompat.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u000eJ'\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u000f2\u000e\u0010#\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0014H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b-\u0010\u000bJ\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b.\u0010\"J\u0017\u0010/\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u0010\"J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020\u00148\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b8\u0010<R\u0016\u0010@\u001a\u00020>8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b6\u0010?R\u001e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120A8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010BR\u0016\u0010\u0019\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b2\u0010DR\u0011\u0010F\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\bE\u0010*¨\u0006G"}, d2 = {"Landroidx/collection/q3;", "E", "", "", "initialCapacity", "<init>", "(I)V", "c", "()Landroidx/collection/q3;", "key", "g", "(I)Ljava/lang/Object;", "defaultValue", "h", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "f", "q", "", "value", "", "r", "(ILjava/lang/Object;)Z", "index", "s", "size", "t", "(II)V", "u", "oldValue", "newValue", "v", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "n", "(ILjava/lang/Object;)V", "other", "o", "(Landroidx/collection/q3;)V", "p", "x", "()I", "l", "()Z", "m", "(I)I", "y", "w", "j", "k", "(Ljava/lang/Object;)I", "d", "(I)Z", "e", "(Ljava/lang/Object;)Z", "b", "()V", "a", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[I", "keys", "", "[Ljava/lang/Object;", "values", "I", "i", "isEmpty", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSparseArrayCompat.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n+ 2 SparseArrayCompat.kt\nandroidx/collection/SparseArrayCompatKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,263:1\n250#2,9:264\n263#2,5:273\n271#2,5:278\n279#2,7:283\n294#2,9:290\n327#2,30:299\n360#2,2:329\n327#2,37:331\n367#2,3:368\n327#2,30:371\n371#2:401\n376#2,4:402\n383#2:406\n387#2,4:407\n395#2,5:411\n401#2:417\n406#2,5:418\n414#2,4:423\n422#2,9:427\n435#2:436\n440#2:437\n422#2,9:438\n445#2,8:447\n456#2,17:455\n476#2,21:472\n24#3:416\n*S KotlinDebug\n*F\n+ 1 SparseArrayCompat.jvm.kt\nandroidx/collection/SparseArrayCompat\n*L\n123#1:264,9\n126#1:273,5\n135#1:278,5\n144#1:283,7\n155#1:290,9\n161#1:299,30\n168#1:329,2\n168#1:331,37\n179#1:368,3\n179#1:371,30\n179#1:401\n182#1:402,4\n198#1:406\n204#1:407,4\n210#1:411,5\n210#1:417\n216#1:418,5\n226#1:423,4\n238#1:427,9\n241#1:436\n244#1:437\n244#1:438,9\n247#1:447,8\n253#1:455,17\n261#1:472,21\n210#1:416\n*E\n"})
public class q3<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public /* synthetic */ boolean f6173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public /* synthetic */ int[] f6174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public /* synthetic */ Object[] f6175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public /* synthetic */ int f6176d;

    @JvmOverloads
    public q3() {
        this(0, 1, null);
    }

    public void a(int i10, E e10) {
        int i11 = this.f6176d;
        if (i11 != 0 && i10 <= this.f6174b[i11 - 1]) {
            n(i10, e10);
            return;
        }
        if (this.f6173a && i11 >= this.f6174b.length) {
            r3.z(this);
        }
        int i12 = this.f6176d;
        if (i12 >= this.f6174b.length) {
            int iE = r.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f6174b, iE);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6174b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6175c, iE);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6175c = objArrCopyOf;
        }
        this.f6174b[i12] = i10;
        this.f6175c[i12] = e10;
        this.f6176d = i12 + 1;
    }

    public void b() {
        int i10 = this.f6176d;
        Object[] objArr = this.f6175c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f6176d = 0;
        this.f6173a = false;
    }

    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public q3<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.n(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        q3<E> q3Var = (q3) objClone;
        q3Var.f6174b = (int[]) this.f6174b.clone();
        q3Var.f6175c = (Object[]) this.f6175c.clone();
        return q3Var;
    }

    public boolean d(int i10) {
        return j(i10) >= 0;
    }

    public boolean e(E e10) {
        if (this.f6173a) {
            r3.z(this);
        }
        int i10 = this.f6176d;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                i11 = -1;
                break;
            }
            if (this.f6175c[i11] == e10) {
                break;
            }
            i11++;
        }
        return i11 >= 0;
    }

    @Deprecated(message = "Alias for remove(int).", replaceWith = @ReplaceWith(expression = "remove(key)", imports = {}))
    public void f(int i10) {
        q(i10);
    }

    @qd.m
    public E g(int i10) {
        return (E) r3.g(this, i10);
    }

    public E h(int i10, E e10) {
        return (E) r3.h(this, i10, e10);
    }

    @JvmName(name = "getIsEmpty")
    public final boolean i() {
        return l();
    }

    public int j(int i10) {
        if (this.f6173a) {
            r3.z(this);
        }
        return r.a.a(this.f6174b, this.f6176d, i10);
    }

    public int k(E e10) {
        if (this.f6173a) {
            r3.z(this);
        }
        int i10 = this.f6176d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f6175c[i11] == e10) {
                return i11;
            }
        }
        return -1;
    }

    public boolean l() {
        return x() == 0;
    }

    public int m(int i10) {
        if (this.f6173a) {
            r3.z(this);
        }
        return this.f6174b[i10];
    }

    public void n(int i10, E e10) {
        int iA = r.a.a(this.f6174b, this.f6176d, i10);
        if (iA >= 0) {
            this.f6175c[iA] = e10;
            return;
        }
        int i11 = ~iA;
        if (i11 < this.f6176d && this.f6175c[i11] == r3.f6185a) {
            this.f6174b[i11] = i10;
            this.f6175c[i11] = e10;
            return;
        }
        if (this.f6173a && this.f6176d >= this.f6174b.length) {
            r3.z(this);
            i11 = ~r.a.a(this.f6174b, this.f6176d, i10);
        }
        int i12 = this.f6176d;
        if (i12 >= this.f6174b.length) {
            int iE = r.a.e(i12 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f6174b, iE);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f6174b = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6175c, iE);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6175c = objArrCopyOf;
        }
        int i13 = this.f6176d;
        if (i13 - i11 != 0) {
            int[] iArr = this.f6174b;
            int i14 = i11 + 1;
            ArraysKt.z0(iArr, iArr, i14, i11, i13);
            Object[] objArr = this.f6175c;
            ArraysKt.B0(objArr, objArr, i14, i11, this.f6176d);
        }
        this.f6174b[i11] = i10;
        this.f6175c[i11] = e10;
        this.f6176d++;
    }

    public void o(@qd.l q3<? extends E> other) {
        Intrinsics.p(other, "other");
        int iX = other.x();
        for (int i10 = 0; i10 < iX; i10++) {
            int iM = other.m(i10);
            E eY = other.y(i10);
            int iA = r.a.a(this.f6174b, this.f6176d, iM);
            if (iA >= 0) {
                this.f6175c[iA] = eY;
            } else {
                int i11 = ~iA;
                if (i11 >= this.f6176d || this.f6175c[i11] != r3.f6185a) {
                    if (this.f6173a && this.f6176d >= this.f6174b.length) {
                        r3.z(this);
                        i11 = ~r.a.a(this.f6174b, this.f6176d, iM);
                    }
                    int i12 = this.f6176d;
                    if (i12 >= this.f6174b.length) {
                        int iE = r.a.e(i12 + 1);
                        int[] iArrCopyOf = Arrays.copyOf(this.f6174b, iE);
                        Intrinsics.o(iArrCopyOf, "copyOf(...)");
                        this.f6174b = iArrCopyOf;
                        Object[] objArrCopyOf = Arrays.copyOf(this.f6175c, iE);
                        Intrinsics.o(objArrCopyOf, "copyOf(...)");
                        this.f6175c = objArrCopyOf;
                    }
                    int i13 = this.f6176d;
                    if (i13 - i11 != 0) {
                        int[] iArr = this.f6174b;
                        int i14 = i11 + 1;
                        ArraysKt.z0(iArr, iArr, i14, i11, i13);
                        Object[] objArr = this.f6175c;
                        ArraysKt.B0(objArr, objArr, i14, i11, this.f6176d);
                    }
                    this.f6174b[i11] = iM;
                    this.f6175c[i11] = eY;
                    this.f6176d++;
                } else {
                    this.f6174b[i11] = iM;
                    this.f6175c[i11] = eY;
                }
            }
        }
    }

    @qd.m
    public E p(int i10, E e10) {
        E e11 = (E) r3.g(this, i10);
        if (e11 == null) {
            int iA = r.a.a(this.f6174b, this.f6176d, i10);
            if (iA >= 0) {
                this.f6175c[iA] = e10;
                return e11;
            }
            int i11 = ~iA;
            if (i11 < this.f6176d && this.f6175c[i11] == r3.f6185a) {
                this.f6174b[i11] = i10;
                this.f6175c[i11] = e10;
                return e11;
            }
            if (this.f6173a && this.f6176d >= this.f6174b.length) {
                r3.z(this);
                i11 = ~r.a.a(this.f6174b, this.f6176d, i10);
            }
            int i12 = this.f6176d;
            if (i12 >= this.f6174b.length) {
                int iE = r.a.e(i12 + 1);
                int[] iArrCopyOf = Arrays.copyOf(this.f6174b, iE);
                Intrinsics.o(iArrCopyOf, "copyOf(...)");
                this.f6174b = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f6175c, iE);
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
                this.f6175c = objArrCopyOf;
            }
            int i13 = this.f6176d;
            if (i13 - i11 != 0) {
                int[] iArr = this.f6174b;
                int i14 = i11 + 1;
                ArraysKt.z0(iArr, iArr, i14, i11, i13);
                Object[] objArr = this.f6175c;
                ArraysKt.B0(objArr, objArr, i14, i11, this.f6176d);
            }
            this.f6174b[i11] = i10;
            this.f6175c[i11] = e10;
            this.f6176d++;
        }
        return e11;
    }

    public void q(int i10) {
        r3.p(this, i10);
    }

    public boolean r(int i10, @qd.m Object obj) {
        int iJ = j(i10);
        if (iJ < 0 || !Intrinsics.g(obj, y(iJ))) {
            return false;
        }
        s(iJ);
        return true;
    }

    public void s(int i10) {
        if (this.f6175c[i10] != r3.f6185a) {
            this.f6175c[i10] = r3.f6185a;
            this.f6173a = true;
        }
    }

    public void t(int i10, int i11) {
        int iMin = Math.min(i11, i10 + i11);
        while (i10 < iMin) {
            s(i10);
            i10++;
        }
    }

    @qd.l
    public String toString() {
        if (x() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f6176d * 28);
        sb2.append('{');
        int i10 = this.f6176d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(m(i11));
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            E eY = y(i11);
            if (eY != this) {
                sb2.append(eY);
            } else {
                sb2.append("(this Map)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    @qd.m
    public E u(int i10, E e10) {
        int iJ = j(i10);
        if (iJ < 0) {
            return null;
        }
        Object[] objArr = this.f6175c;
        E e11 = (E) objArr[iJ];
        objArr[iJ] = e10;
        return e11;
    }

    public boolean v(int i10, E e10, E e11) {
        int iJ = j(i10);
        if (iJ < 0 || !Intrinsics.g(this.f6175c[iJ], e10)) {
            return false;
        }
        this.f6175c[iJ] = e11;
        return true;
    }

    public void w(int i10, E e10) {
        if (this.f6173a) {
            r3.z(this);
        }
        this.f6175c[i10] = e10;
    }

    public int x() {
        if (this.f6173a) {
            r3.z(this);
        }
        return this.f6176d;
    }

    public E y(int i10) {
        if (this.f6173a) {
            r3.z(this);
        }
        Object[] objArr = this.f6175c;
        if (i10 < objArr.length) {
            return (E) objArr[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    @JvmOverloads
    public q3(int i10) {
        if (i10 == 0) {
            this.f6174b = r.a.f118242a;
            this.f6175c = r.a.f118244c;
        } else {
            int iE = r.a.e(i10);
            this.f6174b = new int[iE];
            this.f6175c = new Object[iE];
        }
    }

    public /* synthetic */ q3(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}