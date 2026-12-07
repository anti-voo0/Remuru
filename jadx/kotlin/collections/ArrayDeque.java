package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.4")
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 c*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001dB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0018\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0083\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0083\b¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J%\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001f\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0\u001cH\u0082\b¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010$J\u001f\u0010(\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002¢\u0006\u0004\b(\u0010$J\u000f\u0010\u0001\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0001\u0010\u0007J\u000f\u0010)\u001a\u00020\u001dH\u0016¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00028\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b/\u0010,J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00028\u0000¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\f2\u0006\u00100\u001a\u00028\u0000¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00028\u0000¢\u0006\u0004\b4\u0010,J\u000f\u00105\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b5\u0010,J\r\u00106\u001a\u00028\u0000¢\u0006\u0004\b6\u0010,J\u000f\u00107\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b7\u0010,J\u0017\u00108\u001a\u00020\u001d2\u0006\u00100\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u00109J\u001f\u00108\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u00100\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u0010:J\u001d\u0010;\u001a\u00020\u001d2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b;\u0010<J%\u0010;\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b;\u0010=J\u0018\u0010>\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b>\u0010\u0012J \u0010?\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u00100\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b?\u0010@J\u0018\u0010A\u001a\u00020\u001d2\u0006\u00100\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bA\u00109J\u0017\u0010B\u001a\u00020\u00032\u0006\u00100\u001a\u00028\u0000H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00032\u0006\u00100\u001a\u00028\u0000H\u0016¢\u0006\u0004\bD\u0010CJ\u0017\u0010E\u001a\u00020\u001d2\u0006\u00100\u001a\u00028\u0000H\u0016¢\u0006\u0004\bE\u00109J\u0017\u0010F\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\bF\u0010\u0012J\u001d\u0010G\u001a\u00020\u001d2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\bG\u0010<J\u001d\u0010H\u001a\u00020\u001d2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\bH\u0010<J\u000f\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bI\u0010\u0007J)\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00010K\"\u0004\b\u0001\u0010J2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0KH\u0016¢\u0006\u0004\bM\u0010PJ\u001f\u0010Q\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0014¢\u0006\u0004\bQ\u0010$J)\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00010K\"\u0004\b\u0001\u0010J2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00010KH\u0000¢\u0006\u0004\bR\u0010NJ\u0017\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0KH\u0000¢\u0006\u0004\bS\u0010PJ\u001f\u0010T\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0000¢\u0006\u0004\bT\u0010$JO\u0010Z\u001a\u00020\f2>\u0010Y\u001a:\u0012\u0013\u0012\u00110\u0003¢\u0006\f\bV\u0012\b\bW\u0012\u0004\b\b(X\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010O0K¢\u0006\f\bV\u0012\b\bW\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\f0UH\u0000¢\u0006\u0004\bZ\u0010[R\u0016\u0010X\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010#R\u001e\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R$\u0010b\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bF\u0010#\u001a\u0004\b]\u0010a¨\u0006e"}, d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "", "initialCapacity", "<init>", "(I)V", "()V", "", "elements", "(Ljava/util/Collection;)V", "minCapacity", "", "l", "newCapacity", "i", "internalIndex", "q", "(I)Ljava/lang/Object;", "index", "B", "(I)I", "x", "s", "o", "j", "e", "(ILjava/util/Collection;)V", "Lkotlin/Function1;", "", "predicate", "m", "(Lkotlin/jvm/functions/Function1;)Z", "fromIndex", "toIndex", "I", "(II)V", "J", "internalFromIndex", "internalToIndex", "z", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "n", "last", "w", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "F", "removeLast", "G", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "c", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "Q", "O", "M", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "head", "structure", "t", "(Lkotlin/jvm/functions/Function2;)V", "a", "b", "[Ljava/lang/Object;", "elementData", "value", "()I", "size", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,660:1\n476#1,53:663\n476#1,53:716\n37#2,2:661\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n471#1:663,53\n473#1:716,53\n46#1:661,2\n*E\n"})
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final Companion f107813d = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final Object[] f107814e = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f107815f = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f107816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Object[] f107817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f107818c;

    /* JADX INFO: compiled from: ArrayDeque.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lkotlin/collections/ArrayDeque$Companion;", "", "<init>", "()V", "emptyElementData", "", "[Ljava/lang/Object;", "defaultMinCapacity", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ArrayDeque(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f107814e;
        } else {
            if (i10 <= 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Illegal Capacity: ", i10));
            }
            objArr = new Object[i10];
        }
        this.f107817b = objArr;
    }

    private final int B(int i10) {
        Object[] objArr = this.f107817b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    private final void E() {
        ((java.util.AbstractList) this).modCount++;
    }

    private final void I(int i10, int i11) {
        int iB = B(this.f107816a + (i10 - 1));
        int iB2 = B(this.f107816a + (i11 - 1));
        while (i10 > 0) {
            int i12 = iB + 1;
            int iMin = Math.min(i10, Math.min(i12, iB2 + 1));
            Object[] objArr = this.f107817b;
            int i13 = iB2 - iMin;
            int i14 = iB - iMin;
            ArraysKt___ArraysJvmKt.B0(objArr, objArr, i13 + 1, i14 + 1, i12);
            iB = x(i14);
            iB2 = x(i13);
            i10 -= iMin;
        }
    }

    private final void J(int i10, int i11) {
        int iB = B(this.f107816a + i11);
        int iB2 = B(this.f107816a + i10);
        int iB3 = b();
        while (true) {
            iB3 -= i11;
            if (iB3 <= 0) {
                return;
            }
            Object[] objArr = this.f107817b;
            i11 = Math.min(iB3, Math.min(objArr.length - iB, objArr.length - iB2));
            Object[] objArr2 = this.f107817b;
            int i12 = iB + i11;
            ArraysKt___ArraysJvmKt.B0(objArr2, objArr2, iB2, iB, i12);
            iB = B(i12);
            iB2 = B(iB2 + i11);
        }
    }

    private final void e(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.f107817b.length;
        while (i10 < length && it.hasNext()) {
            this.f107817b[i10] = it.next();
            i10++;
        }
        int i11 = this.f107816a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f107817b[i12] = it.next();
        }
        this.f107818c = collection.size() + b();
    }

    private final void i(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f107817b;
        ArraysKt___ArraysJvmKt.B0(objArr2, objArr, 0, this.f107816a, objArr2.length);
        Object[] objArr3 = this.f107817b;
        int length = objArr3.length;
        int i11 = this.f107816a;
        ArraysKt___ArraysJvmKt.B0(objArr3, objArr, length - i11, 0, i11);
        this.f107816a = 0;
        this.f107817b = objArr;
    }

    private final int j(int i10) {
        return i10 == 0 ? ArraysKt___ArraysKt.Oe(this.f107817b) : i10 - 1;
    }

    private final void l(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f107817b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr != f107814e) {
            i(AbstractList.f107797a.e(objArr.length, i10));
            return;
        }
        if (i10 < 10) {
            i10 = 10;
        }
        this.f107817b = new Object[i10];
    }

    private final boolean m(Function1<? super E, Boolean> function1) {
        int iB;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f107817b.length != 0) {
            int iB2 = B(b() + this.f107816a);
            int i10 = this.f107816a;
            if (i10 < iB2) {
                iB = i10;
                while (i10 < iB2) {
                    Object obj = this.f107817b[i10];
                    if (function1.invoke(obj).booleanValue()) {
                        this.f107817b[iB] = obj;
                        iB++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                ArraysKt___ArraysJvmKt.M1(this.f107817b, null, iB, iB2);
            } else {
                int length = this.f107817b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f107817b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (function1.invoke(obj2).booleanValue()) {
                        this.f107817b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iB = B(i11);
                for (int i12 = 0; i12 < iB2; i12++) {
                    Object[] objArr2 = this.f107817b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (function1.invoke(obj3).booleanValue()) {
                        this.f107817b[iB] = obj3;
                        iB = o(iB);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                E();
                this.f107818c = x(iB - this.f107816a);
            }
        }
        return z10;
    }

    private final int o(int i10) {
        if (i10 == ArraysKt___ArraysKt.Oe(this.f107817b)) {
            return 0;
        }
        return i10 + 1;
    }

    @InlineOnly
    private final E q(int i10) {
        return (E) this.f107817b[i10];
    }

    @InlineOnly
    private final int s(int i10) {
        return B(this.f107816a + i10);
    }

    private final int x(int i10) {
        return i10 < 0 ? i10 + this.f107817b.length : i10;
    }

    private final void z(int i10, int i11) {
        if (i10 < i11) {
            ArraysKt___ArraysJvmKt.M1(this.f107817b, null, i10, i11);
            return;
        }
        Object[] objArr = this.f107817b;
        ArraysKt___ArraysJvmKt.M1(objArr, null, i10, objArr.length);
        ArraysKt___ArraysJvmKt.M1(this.f107817b, null, 0, i11);
    }

    @qd.m
    public final E F() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @qd.m
    public final E G() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    public final void M(int i10, int i11) {
        removeRange(i10, i11);
    }

    @qd.l
    public final Object[] O() {
        return toArray();
    }

    @qd.l
    public final <T> T[] Q(@qd.l T[] array) {
        Intrinsics.p(array, "array");
        return (T[]) toArray(array);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        E();
        l(elements.size() + b());
        e(B(b() + this.f107816a), elements);
        return true;
    }

    public final void addFirst(E e10) {
        E();
        l(b() + 1);
        int iJ = j(this.f107816a);
        this.f107816a = iJ;
        this.f107817b[iJ] = e10;
        this.f107818c = b() + 1;
    }

    public final void addLast(E e10) {
        E();
        l(b() + 1);
        this.f107817b[B(b() + this.f107816a)] = e10;
        this.f107818c = b() + 1;
    }

    @Override // kotlin.collections.AbstractMutableList
    public int b() {
        return this.f107818c;
    }

    @Override // kotlin.collections.AbstractMutableList
    public E c(int i10) {
        AbstractList.f107797a.b(i10, b());
        if (i10 == CollectionsKt__CollectionsKt.L(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        E();
        int iB = B(this.f107816a + i10);
        E e10 = (E) this.f107817b[iB];
        if (i10 < (b() >> 1)) {
            int i11 = this.f107816a;
            if (iB >= i11) {
                Object[] objArr = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr, objArr, i11 + 1, i11, iB);
            } else {
                Object[] objArr2 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr2, objArr2, 1, 0, iB);
                Object[] objArr3 = this.f107817b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f107816a;
                ArraysKt___ArraysJvmKt.B0(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f107817b;
            int i13 = this.f107816a;
            objArr4[i13] = null;
            this.f107816a = o(i13);
        } else {
            int iB2 = B(this.f107816a + CollectionsKt__CollectionsKt.L(this));
            if (iB <= iB2) {
                Object[] objArr5 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr5, objArr5, iB, iB + 1, iB2 + 1);
            } else {
                Object[] objArr6 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr6, objArr6, iB, iB + 1, objArr6.length);
                Object[] objArr7 = this.f107817b;
                objArr7[objArr7.length - 1] = objArr7[0];
                ArraysKt___ArraysJvmKt.B0(objArr7, objArr7, 0, 1, iB2 + 1);
            }
            this.f107817b[iB2] = null;
        }
        this.f107818c = b() - 1;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            E();
            z(this.f107816a, B(b() + this.f107816a));
        }
        this.f107816a = 0;
        this.f107818c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f107817b[this.f107816a];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        AbstractList.f107797a.b(i10, b());
        return (E) this.f107817b[B(this.f107816a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int iB = B(b() + this.f107816a);
        int length = this.f107816a;
        if (length < iB) {
            while (length < iB) {
                if (Intrinsics.g(obj, this.f107817b[length])) {
                    i10 = this.f107816a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iB) {
            return -1;
        }
        int length2 = this.f107817b.length;
        while (true) {
            if (length >= length2) {
                for (int i11 = 0; i11 < iB; i11++) {
                    if (Intrinsics.g(obj, this.f107817b[i11])) {
                        length = i11 + this.f107817b.length;
                        i10 = this.f107816a;
                    }
                }
                return -1;
            }
            if (Intrinsics.g(obj, this.f107817b[length])) {
                i10 = this.f107816a;
                break;
            }
            length++;
        }
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return b() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.f107817b[B(this.f107816a + CollectionsKt__CollectionsKt.L(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iOe;
        int i10;
        int iB = B(b() + this.f107816a);
        int i11 = this.f107816a;
        if (i11 < iB) {
            iOe = iB - 1;
            if (i11 <= iOe) {
                while (!Intrinsics.g(obj, this.f107817b[iOe])) {
                    if (iOe != i11) {
                        iOe--;
                    }
                }
                i10 = this.f107816a;
                return iOe - i10;
            }
            return -1;
        }
        if (i11 > iB) {
            int i12 = iB - 1;
            while (true) {
                if (-1 >= i12) {
                    iOe = ArraysKt___ArraysKt.Oe(this.f107817b);
                    int i13 = this.f107816a;
                    if (i13 <= iOe) {
                        while (!Intrinsics.g(obj, this.f107817b[iOe])) {
                            if (iOe != i13) {
                                iOe--;
                            }
                        }
                        i10 = this.f107816a;
                    }
                } else {
                    if (Intrinsics.g(obj, this.f107817b[i12])) {
                        iOe = i12 + this.f107817b.length;
                        i10 = this.f107816a;
                        break;
                    }
                    i12--;
                }
            }
        }
        return -1;
    }

    @qd.m
    public final E n() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f107817b[this.f107816a];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@qd.l Collection<?> elements) {
        int iB;
        Intrinsics.p(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f107817b.length != 0) {
            int iB2 = B(b() + this.f107816a);
            int i10 = this.f107816a;
            if (i10 < iB2) {
                iB = i10;
                while (i10 < iB2) {
                    Object obj = this.f107817b[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f107817b[iB] = obj;
                        iB++;
                    }
                    i10++;
                }
                ArraysKt___ArraysJvmKt.M1(this.f107817b, null, iB, iB2);
            } else {
                int length = this.f107817b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f107817b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f107817b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iB = B(i11);
                for (int i12 = 0; i12 < iB2; i12++) {
                    Object[] objArr2 = this.f107817b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f107817b[iB] = obj3;
                        iB = o(iB);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                E();
                this.f107818c = x(iB - this.f107816a);
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        E();
        Object[] objArr = this.f107817b;
        int i10 = this.f107816a;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.f107816a = o(i10);
        this.f107818c = b() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        E();
        int iB = B(this.f107816a + CollectionsKt__CollectionsKt.L(this));
        Object[] objArr = this.f107817b;
        E e10 = (E) objArr[iB];
        objArr[iB] = null;
        this.f107818c = b() - 1;
        return e10;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        AbstractList.f107797a.d(i10, i11, b());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == b()) {
            clear();
            return;
        }
        if (i12 == 1) {
            c(i10);
            return;
        }
        E();
        if (i10 < b() - i11) {
            I(i10, i11);
            int iB = B(this.f107816a + i12);
            z(this.f107816a, iB);
            this.f107816a = iB;
        } else {
            J(i10, i11);
            int iB2 = B(b() + this.f107816a);
            z(x(iB2 - i12), iB2);
        }
        this.f107818c = b() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@qd.l Collection<?> elements) {
        int iB;
        Intrinsics.p(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f107817b.length != 0) {
            int iB2 = B(b() + this.f107816a);
            int i10 = this.f107816a;
            if (i10 < iB2) {
                iB = i10;
                while (i10 < iB2) {
                    Object obj = this.f107817b[i10];
                    if (elements.contains(obj)) {
                        this.f107817b[iB] = obj;
                        iB++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                ArraysKt___ArraysJvmKt.M1(this.f107817b, null, iB, iB2);
            } else {
                int length = this.f107817b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f107817b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f107817b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iB = B(i11);
                for (int i12 = 0; i12 < iB2; i12++) {
                    Object[] objArr2 = this.f107817b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f107817b[iB] = obj3;
                        iB = o(iB);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                E();
                this.f107818c = x(iB - this.f107816a);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        AbstractList.f107797a.b(i10, b());
        int iB = B(this.f107816a + i10);
        Object[] objArr = this.f107817b;
        E e11 = (E) objArr[iB];
        objArr[iB] = e10;
        return e11;
    }

    public final void t(@qd.l Function2<? super Integer, ? super Object[], Unit> structure) {
        int i10;
        Intrinsics.p(structure, "structure");
        structure.invoke(Integer.valueOf((isEmpty() || (i10 = this.f107816a) < B(b() + this.f107816a)) ? this.f107816a : i10 - this.f107817b.length), toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @qd.l
    public Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @qd.m
    public final E w() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.f107817b[B(this.f107816a + CollectionsKt__CollectionsKt.L(this))];
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        AbstractList.f107797a.c(i10, b());
        if (i10 == b()) {
            addLast(e10);
            return;
        }
        if (i10 == 0) {
            addFirst(e10);
            return;
        }
        E();
        l(b() + 1);
        int iB = B(this.f107816a + i10);
        if (i10 < ((b() + 1) >> 1)) {
            int iJ = j(iB);
            int iJ2 = j(this.f107816a);
            int i11 = this.f107816a;
            if (iJ >= i11) {
                Object[] objArr = this.f107817b;
                objArr[iJ2] = objArr[i11];
                ArraysKt___ArraysJvmKt.B0(objArr, objArr, i11, i11 + 1, iJ + 1);
            } else {
                Object[] objArr2 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.f107817b;
                objArr3[objArr3.length - 1] = objArr3[0];
                ArraysKt___ArraysJvmKt.B0(objArr3, objArr3, 0, 1, iJ + 1);
            }
            this.f107817b[iJ] = e10;
            this.f107816a = iJ2;
        } else {
            int iB2 = B(b() + this.f107816a);
            if (iB < iB2) {
                Object[] objArr4 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr4, objArr4, iB + 1, iB, iB2);
            } else {
                Object[] objArr5 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr5, objArr5, 1, 0, iB2);
                Object[] objArr6 = this.f107817b;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt___ArraysJvmKt.B0(objArr6, objArr6, iB + 1, iB, objArr6.length - 1);
            }
            this.f107817b[iB] = e10;
        }
        this.f107818c = b() + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @qd.l
    public <T> T[] toArray(@qd.l T[] array) {
        Intrinsics.p(array, "array");
        if (array.length < b()) {
            array = (T[]) d.a(array, b());
        }
        T[] tArr = array;
        int iB = B(b() + this.f107816a);
        int i10 = this.f107816a;
        if (i10 < iB) {
            ArraysKt___ArraysJvmKt.K0(this.f107817b, tArr, 0, i10, iB, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f107817b;
            ArraysKt___ArraysJvmKt.B0(objArr, tArr, 0, this.f107816a, objArr.length);
            Object[] objArr2 = this.f107817b;
            ArraysKt___ArraysJvmKt.B0(objArr2, tArr, objArr2.length - this.f107816a, 0, iB);
        }
        s.o(b(), tArr);
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, @qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        AbstractList.f107797a.c(i10, b());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == b()) {
            return addAll(elements);
        }
        E();
        l(elements.size() + b());
        int iB = B(b() + this.f107816a);
        int iB2 = B(this.f107816a + i10);
        int size = elements.size();
        if (i10 < ((b() + 1) >> 1)) {
            int i11 = this.f107816a;
            int length = i11 - size;
            if (iB2 < i11) {
                Object[] objArr = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr, objArr, length, i11, objArr.length);
                if (size >= iB2) {
                    Object[] objArr2 = this.f107817b;
                    ArraysKt___ArraysJvmKt.B0(objArr2, objArr2, objArr2.length - size, 0, iB2);
                } else {
                    Object[] objArr3 = this.f107817b;
                    ArraysKt___ArraysJvmKt.B0(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f107817b;
                    ArraysKt___ArraysJvmKt.B0(objArr4, objArr4, 0, size, iB2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr5, objArr5, length, i11, iB2);
            } else {
                Object[] objArr6 = this.f107817b;
                length += objArr6.length;
                int i12 = iB2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    ArraysKt___ArraysJvmKt.B0(objArr6, objArr6, length, i11, iB2);
                } else {
                    ArraysKt___ArraysJvmKt.B0(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.f107817b;
                    ArraysKt___ArraysJvmKt.B0(objArr7, objArr7, 0, this.f107816a + length2, iB2);
                }
            }
            this.f107816a = length;
            e(x(iB2 - size), elements);
        } else {
            int i13 = iB2 + size;
            if (iB2 < iB) {
                int i14 = size + iB;
                Object[] objArr8 = this.f107817b;
                if (i14 <= objArr8.length) {
                    ArraysKt___ArraysJvmKt.B0(objArr8, objArr8, i13, iB2, iB);
                } else if (i13 >= objArr8.length) {
                    ArraysKt___ArraysJvmKt.B0(objArr8, objArr8, i13 - objArr8.length, iB2, iB);
                } else {
                    int length3 = iB - (i14 - objArr8.length);
                    ArraysKt___ArraysJvmKt.B0(objArr8, objArr8, 0, length3, iB);
                    Object[] objArr9 = this.f107817b;
                    ArraysKt___ArraysJvmKt.B0(objArr9, objArr9, i13, iB2, length3);
                }
            } else {
                Object[] objArr10 = this.f107817b;
                ArraysKt___ArraysJvmKt.B0(objArr10, objArr10, size, 0, iB);
                Object[] objArr11 = this.f107817b;
                if (i13 >= objArr11.length) {
                    ArraysKt___ArraysJvmKt.B0(objArr11, objArr11, i13 - objArr11.length, iB2, objArr11.length);
                } else {
                    ArraysKt___ArraysJvmKt.B0(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f107817b;
                    ArraysKt___ArraysJvmKt.B0(objArr12, objArr12, i13, iB2, objArr12.length - size);
                }
            }
            e(iB2, elements);
        }
        return true;
    }

    public ArrayDeque() {
        this.f107817b = f107814e;
    }

    public ArrayDeque(@qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.f107817b = array;
        this.f107818c = array.length;
        if (array.length == 0) {
            this.f107817b = f107814e;
        }
    }
}