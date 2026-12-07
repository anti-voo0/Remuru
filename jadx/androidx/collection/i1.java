package androidx.collection;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongSparseArray.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J!\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ'\u0010\u001d\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00102\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b9\u0010 J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020\u00158\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b9\u0010=R\u0016\u0010A\u001a\u00020?8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b7\u0010@R\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0B8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0016\u0010G\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b3\u0010F¨\u0006H"}, d2 = {"Landroidx/collection/i1;", "E", "", "", "initialCapacity", "<init>", "(I)V", "c", "()Landroidx/collection/i1;", "", "key", "g", "(J)Ljava/lang/Object;", "defaultValue", "h", "(JLjava/lang/Object;)Ljava/lang/Object;", "", "f", "(J)V", "p", "value", "", "q", "(JLjava/lang/Object;)Z", "index", "r", "s", "oldValue", "newValue", "t", "(JLjava/lang/Object;Ljava/lang/Object;)Z", "m", "(JLjava/lang/Object;)V", "other", "n", "(Landroidx/collection/i1;)V", "o", "v", "()I", "k", "()Z", "l", "(I)J", "w", "(I)Ljava/lang/Object;", "u", "(ILjava/lang/Object;)V", "i", "(J)I", "j", "(Ljava/lang/Object;)I", "d", "(J)Z", "e", "(Ljava/lang/Object;)Z", "b", "()V", "a", "", "toString", "()Ljava/lang/String;", "Z", "garbage", "", "[J", "keys", "", "", "[Ljava/lang/Object;", "values", "I", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongSparseArray.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n+ 2 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n*L\n1#1,243:1\n218#2:244\n229#2,5:245\n223#2,11:250\n239#2,8:261\n239#2,8:269\n250#2,9:277\n263#2,5:286\n271#2,7:291\n286#2,9:298\n320#2,12:307\n299#2,18:319\n334#2,21:337\n358#2,2:358\n360#2:361\n364#2,5:362\n373#2,2:367\n299#2,18:369\n376#2:387\n380#2:388\n384#2:389\n385#2:393\n388#2,2:395\n299#2,18:397\n391#2:415\n396#2:416\n397#2:420\n400#2,2:422\n299#2,18:424\n404#2:442\n409#2:443\n410#2:447\n413#2,2:449\n299#2,18:451\n416#2,2:469\n421#2,2:471\n299#2,18:473\n424#2:491\n429#2,2:492\n299#2,18:494\n432#2,6:512\n442#2:518\n447#2:519\n452#2,8:520\n463#2,6:528\n299#2,18:534\n470#2,10:552\n483#2,21:562\n1#3:360\n59#4,3:390\n63#4:394\n59#4,3:417\n63#4:421\n59#4,3:444\n63#4:448\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n*L\n92#1:244\n92#1:245,5\n99#1:250,11\n103#1:261,8\n106#1:269,8\n115#1:277,9\n118#1:286,5\n127#1:291,7\n138#1:298,9\n144#1:307,12\n144#1:319,18\n144#1:337,21\n150#1:358,2\n150#1:361\n161#1:362,5\n164#1:367,2\n164#1:369,18\n164#1:387\n171#1:388\n183#1:389\n183#1:393\n183#1:395,2\n183#1:397,18\n183#1:415\n195#1:416\n195#1:420\n195#1:422,2\n195#1:424,18\n195#1:442\n203#1:443\n203#1:447\n203#1:449,2\n203#1:451,18\n203#1:469,2\n209#1:471,2\n209#1:473,18\n209#1:491\n218#1:492,2\n218#1:494,18\n218#1:512,6\n221#1:518\n224#1:519\n227#1:520,8\n233#1:528,6\n233#1:534,18\n233#1:552,10\n241#1:562,21\n150#1:360\n183#1:390,3\n183#1:394\n195#1:417,3\n195#1:421\n203#1:444,3\n203#1:448\n*E\n"})
public class i1<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public /* synthetic */ boolean f6007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public /* synthetic */ long[] f6008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public /* synthetic */ Object[] f6009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public /* synthetic */ int f6010d;

    @JvmOverloads
    public i1() {
        this(0, 1, null);
    }

    public void a(long j10, E e10) {
        int i10 = this.f6010d;
        if (i10 != 0 && j10 <= this.f6008b[i10 - 1]) {
            m(j10, e10);
            return;
        }
        if (this.f6007a) {
            long[] jArr = this.f6008b;
            if (i10 >= jArr.length) {
                Object[] objArr = this.f6009c;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj = objArr[i12];
                    if (obj != j1.f6024a) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                this.f6007a = false;
                this.f6010d = i11;
            }
        }
        int i13 = this.f6010d;
        if (i13 >= this.f6008b.length) {
            int iF = r.a.f(i13 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f6008b, iF);
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            this.f6008b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6009c, iF);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6009c = objArrCopyOf;
        }
        this.f6008b[i13] = j10;
        this.f6009c[i13] = e10;
        this.f6010d = i13 + 1;
    }

    public void b() {
        int i10 = this.f6010d;
        Object[] objArr = this.f6009c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f6010d = 0;
        this.f6007a = false;
    }

    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i1<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.n(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        i1<E> i1Var = (i1) objClone;
        i1Var.f6008b = (long[]) this.f6008b.clone();
        i1Var.f6009c = (Object[]) this.f6009c.clone();
        return i1Var;
    }

    public boolean d(long j10) {
        return i(j10) >= 0;
    }

    public boolean e(E e10) {
        return j(e10) >= 0;
    }

    @Deprecated(message = "Alias for `remove(key)`.", replaceWith = @ReplaceWith(expression = "remove(key)", imports = {}))
    public void f(long j10) {
        int iB = r.a.b(this.f6008b, this.f6010d, j10);
        if (iB < 0 || this.f6009c[iB] == j1.f6024a) {
            return;
        }
        this.f6009c[iB] = j1.f6024a;
        this.f6007a = true;
    }

    @qd.m
    public E g(long j10) {
        int iB = r.a.b(this.f6008b, this.f6010d, j10);
        if (iB < 0 || this.f6009c[iB] == j1.f6024a) {
            return null;
        }
        return (E) this.f6009c[iB];
    }

    public E h(long j10, E e10) {
        int iB = r.a.b(this.f6008b, this.f6010d, j10);
        return (iB < 0 || this.f6009c[iB] == j1.f6024a) ? e10 : (E) this.f6009c[iB];
    }

    public int i(long j10) {
        if (this.f6007a) {
            int i10 = this.f6010d;
            long[] jArr = this.f6008b;
            Object[] objArr = this.f6009c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != j1.f6024a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f6007a = false;
            this.f6010d = i11;
        }
        return r.a.b(this.f6008b, this.f6010d, j10);
    }

    public int j(E e10) {
        if (this.f6007a) {
            int i10 = this.f6010d;
            long[] jArr = this.f6008b;
            Object[] objArr = this.f6009c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != j1.f6024a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f6007a = false;
            this.f6010d = i11;
        }
        int i13 = this.f6010d;
        for (int i14 = 0; i14 < i13; i14++) {
            if (this.f6009c[i14] == e10) {
                return i14;
            }
        }
        return -1;
    }

    public boolean k() {
        return v() == 0;
    }

    public long l(int i10) {
        if (!(i10 >= 0 && i10 < this.f6010d)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f6007a) {
            int i11 = this.f6010d;
            long[] jArr = this.f6008b;
            Object[] objArr = this.f6009c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != j1.f6024a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f6007a = false;
            this.f6010d = i12;
        }
        return this.f6008b[i10];
    }

    public void m(long j10, E e10) {
        int iB = r.a.b(this.f6008b, this.f6010d, j10);
        if (iB >= 0) {
            this.f6009c[iB] = e10;
            return;
        }
        int i10 = ~iB;
        if (i10 < this.f6010d && this.f6009c[i10] == j1.f6024a) {
            this.f6008b[i10] = j10;
            this.f6009c[i10] = e10;
            return;
        }
        if (this.f6007a) {
            int i11 = this.f6010d;
            long[] jArr = this.f6008b;
            if (i11 >= jArr.length) {
                Object[] objArr = this.f6009c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != j1.f6024a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f6007a = false;
                this.f6010d = i12;
                i10 = ~r.a.b(this.f6008b, i12, j10);
            }
        }
        int i14 = this.f6010d;
        if (i14 >= this.f6008b.length) {
            int iF = r.a.f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f6008b, iF);
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            this.f6008b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f6009c, iF);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6009c = objArrCopyOf;
        }
        int i15 = this.f6010d;
        if (i15 - i10 != 0) {
            long[] jArr2 = this.f6008b;
            int i16 = i10 + 1;
            ArraysKt.A0(jArr2, jArr2, i16, i10, i15);
            Object[] objArr2 = this.f6009c;
            ArraysKt.B0(objArr2, objArr2, i16, i10, this.f6010d);
        }
        this.f6008b[i10] = j10;
        this.f6009c[i10] = e10;
        this.f6010d++;
    }

    public void n(@qd.l i1<? extends E> other) {
        Intrinsics.p(other, "other");
        int iV = other.v();
        for (int i10 = 0; i10 < iV; i10++) {
            m(other.l(i10), other.w(i10));
        }
    }

    @qd.m
    public E o(long j10, E e10) {
        E eG = g(j10);
        if (eG == null) {
            m(j10, e10);
        }
        return eG;
    }

    public void p(long j10) {
        int iB = r.a.b(this.f6008b, this.f6010d, j10);
        if (iB < 0 || this.f6009c[iB] == j1.f6024a) {
            return;
        }
        this.f6009c[iB] = j1.f6024a;
        this.f6007a = true;
    }

    public boolean q(long j10, E e10) {
        int i10 = i(j10);
        if (i10 < 0 || !Intrinsics.g(e10, w(i10))) {
            return false;
        }
        r(i10);
        return true;
    }

    public void r(int i10) {
        if (this.f6009c[i10] != j1.f6024a) {
            this.f6009c[i10] = j1.f6024a;
            this.f6007a = true;
        }
    }

    @qd.m
    public E s(long j10, E e10) {
        int i10 = i(j10);
        if (i10 < 0) {
            return null;
        }
        Object[] objArr = this.f6009c;
        E e11 = (E) objArr[i10];
        objArr[i10] = e10;
        return e11;
    }

    public boolean t(long j10, E e10, E e11) {
        int i10 = i(j10);
        if (i10 < 0 || !Intrinsics.g(this.f6009c[i10], e10)) {
            return false;
        }
        this.f6009c[i10] = e11;
        return true;
    }

    @qd.l
    public String toString() {
        if (v() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f6010d * 28);
        sb2.append('{');
        int i10 = this.f6010d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(l(i11));
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            E eW = w(i11);
            if (eW != sb2) {
                sb2.append(eW);
            } else {
                sb2.append("(this Map)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    public void u(int i10, E e10) {
        if (!(i10 >= 0 && i10 < this.f6010d)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f6007a) {
            int i11 = this.f6010d;
            long[] jArr = this.f6008b;
            Object[] objArr = this.f6009c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != j1.f6024a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f6007a = false;
            this.f6010d = i12;
        }
        this.f6009c[i10] = e10;
    }

    public int v() {
        if (this.f6007a) {
            int i10 = this.f6010d;
            long[] jArr = this.f6008b;
            Object[] objArr = this.f6009c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != j1.f6024a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f6007a = false;
            this.f6010d = i11;
        }
        return this.f6010d;
    }

    public E w(int i10) {
        if (!(i10 >= 0 && i10 < this.f6010d)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f6007a) {
            int i11 = this.f6010d;
            long[] jArr = this.f6008b;
            Object[] objArr = this.f6009c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != j1.f6024a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f6007a = false;
            this.f6010d = i12;
        }
        return (E) this.f6009c[i10];
    }

    @JvmOverloads
    public i1(int i10) {
        if (i10 == 0) {
            this.f6008b = r.a.f118243b;
            this.f6009c = r.a.f118244c;
        } else {
            int iF = r.a.f(i10);
            this.f6008b = new long[iF];
            this.f6009c = new Object[iF];
        }
    }

    public /* synthetic */ i1(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}