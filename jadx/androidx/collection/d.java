package androidx.collection;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: compiled from: ArraySet.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001<B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tB\u0019\b\u0016\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bB\u001b\b\u0016\u0012\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\f¢\u0006\u0004\b\u0006\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0007J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u0017J\u001d\u0010\"\u001a\u00020\u000f2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000¢\u0006\u0004\b\"\u0010\tJ\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010\u0017J\u0015\u0010$\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u001eJ\u001d\u0010%\u001a\u00020\u00152\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\f¢\u0006\u0004\b'\u0010(J'\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\u0004\b\u0001\u0010)2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b'\u0010*J\u001a\u0010,\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b,\u0010\u0017J\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0096\u0002¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00020\u00152\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\u00152\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b8\u00107J\u001d\u00109\u001a\u00020\u00152\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b9\u00107J\u001d\u0010:\u001a\u00020\u00152\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b:\u00107R\"\u0010B\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010C\u001a\u0004\bD\u0010(\"\u0004\bE\u0010\u000eR\"\u0010I\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010F\u001a\u0004\bG\u0010.\"\u0004\bH\u0010\u0007R\u0014\u0010K\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010.¨\u0006L"}, d2 = {"Landroidx/collection/d;", "E", "", "", "", "capacity", "<init>", "(I)V", "set", "(Landroidx/collection/d;)V", "", "(Ljava/util/Collection;)V", "", "array", "([Ljava/lang/Object;)V", "", "clear", "()V", "minimumCapacity", "c", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "key", "indexOf", "(Ljava/lang/Object;)I", "index", "t", "(I)Ljava/lang/Object;", "isEmpty", "()Z", "add", "b", "remove", "n", "m", "(Landroidx/collection/d;)Z", "toArray", "()[Ljava/lang/Object;", "T", "([Ljava/lang/Object;)[Ljava/lang/Object;", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "iterator", "()Ljava/util/Iterator;", "elements", "containsAll", "(Ljava/util/Collection;)Z", "addAll", "removeAll", "retainAll", "", "a", "[I", "i", "()[I", "q", "([I)V", "hashes", "[Ljava/lang/Object;", "e", "o", "I", "l", "s", "_size", "j", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArraySet.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArraySet.jvm.kt\nandroidx/collection/ArraySet\n+ 2 ArraySet.kt\nandroidx/collection/ArraySetKt\n*L\n1#1,283:1\n288#2,10:284\n301#2,14:294\n318#2:308\n323#2:309\n328#2:310\n333#2:311\n338#2,61:312\n403#2,17:373\n423#2,6:390\n433#2,60:396\n501#2,9:456\n514#2,22:465\n540#2,7:487\n551#2,19:494\n574#2,6:513\n584#2,6:519\n594#2,5:525\n603#2,8:530\n*S KotlinDebug\n*F\n+ 1 ArraySet.jvm.kt\nandroidx/collection/ArraySet\n*L\n89#1:284,10\n98#1:294,14\n108#1:308\n118#1:309\n128#1:310\n133#1:311\n145#1:312,61\n155#1:373,17\n165#1:390,6\n176#1:396,60\n185#1:456,9\n210#1:465,22\n215#1:487,7\n223#1:494,19\n250#1:513,6\n259#1:519,6\n269#1:525,5\n280#1:530,8\n*E\n"})
public final class d<E> implements Collection<E>, Set<E>, KMutableCollection, KMutableSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f5937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Object[] f5938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5939c;

    /* JADX INFO: compiled from: ArraySet.jvm.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/collection/d$a;", "Landroidx/collection/e0;", "<init>", "(Landroidx/collection/d;)V", "", "index", "a", "(I)Ljava/lang/Object;", "", "b", "(I)V", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private final class a extends e0<E> {
        public a() {
            super(d.this.l());
        }

        @Override // androidx.collection.e0
        protected E a(int i10) {
            return d.this.t(i10);
        }

        @Override // androidx.collection.e0
        protected void b(int i10) {
            d.this.n(i10);
        }
    }

    @JvmOverloads
    public d() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e10) {
        int i10;
        int iN;
        int i11 = this.f5939c;
        if (e10 == null) {
            iN = f.p(this);
            i10 = 0;
        } else {
            int iHashCode = e10.hashCode();
            i10 = iHashCode;
            iN = f.n(this, e10, iHashCode);
        }
        if (iN >= 0) {
            return false;
        }
        int i12 = ~iN;
        int[] iArr = this.f5937a;
        if (i11 >= iArr.length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f5938b;
            f.d(this, i13);
            if (i11 != this.f5939c) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f5937a;
            if (!(iArr2.length == 0)) {
                ArraysKt.I0(iArr, iArr2, 0, 0, iArr.length, 6, null);
                ArraysKt.K0(objArr, this.f5938b, 0, 0, objArr.length, 6, null);
            }
        }
        if (i12 < i11) {
            int[] iArr3 = this.f5937a;
            int i14 = i12 + 1;
            ArraysKt.z0(iArr3, iArr3, i14, i12, i11);
            Object[] objArr2 = this.f5938b;
            ArraysKt.B0(objArr2, objArr2, i14, i12, i11);
        }
        int i15 = this.f5939c;
        if (i11 == i15) {
            int[] iArr4 = this.f5937a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i10;
                this.f5938b[i12] = e10;
                this.f5939c = i15 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        c(elements.size() + this.f5939c);
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@qd.l d<? extends E> array) {
        Intrinsics.p(array, "array");
        int i10 = array.f5939c;
        c(this.f5939c + i10);
        if (this.f5939c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                add(array.f5938b[i11]);
            }
            return;
        }
        if (i10 > 0) {
            ArraysKt.I0(array.f5937a, this.f5937a, 0, 0, i10, 6, null);
            ArraysKt.K0(array.f5938b, this.f5938b, 0, 0, i10, 6, null);
            if (this.f5939c != 0) {
                throw new ConcurrentModificationException();
            }
            this.f5939c = i10;
        }
    }

    public final void c(int i10) {
        int i11 = this.f5939c;
        int[] iArr = this.f5937a;
        if (iArr.length < i10) {
            Object[] objArr = this.f5938b;
            f.d(this, i10);
            int i12 = this.f5939c;
            if (i12 > 0) {
                ArraysKt.I0(iArr, this.f5937a, 0, 0, i12, 6, null);
                ArraysKt.K0(objArr, this.f5938b, 0, 0, this.f5939c, 6, null);
            }
        }
        if (this.f5939c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (this.f5939c != 0) {
            q(r.a.f118242a);
            o(r.a.f118244c);
            this.f5939c = 0;
        }
        if (this.f5939c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @qd.l
    public final Object[] e() {
        return this.f5938b;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f5939c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i10 = this.f5939c;
            for (int i11 = 0; i11 < i10; i11++) {
                if (!((Set) obj).contains(this.f5938b[i11])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f5937a;
        int i10 = this.f5939c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @qd.l
    public final int[] i() {
        return this.f5937a;
    }

    public final int indexOf(@qd.m Object obj) {
        return obj == null ? f.p(this) : f.n(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f5939c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    @qd.l
    public Iterator<E> iterator() {
        return new a();
    }

    public int j() {
        return this.f5939c;
    }

    public final int l() {
        return this.f5939c;
    }

    public final boolean m(@qd.l d<? extends E> array) {
        Intrinsics.p(array, "array");
        int i10 = array.f5939c;
        int i11 = this.f5939c;
        for (int i12 = 0; i12 < i10; i12++) {
            remove(array.f5938b[i12]);
        }
        return i11 != this.f5939c;
    }

    public final E n(int i10) {
        int[] iArr;
        Object[] objArr;
        int i11 = this.f5939c;
        Object[] objArr2 = this.f5938b;
        E e10 = (E) objArr2[i10];
        if (i11 <= 1) {
            clear();
            return e10;
        }
        int i12 = i11 - 1;
        int[] iArr2 = this.f5937a;
        if (iArr2.length <= 8 || i11 >= iArr2.length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                ArraysKt.z0(iArr2, iArr2, i10, i13, i11);
                Object[] objArr3 = this.f5938b;
                ArraysKt.B0(objArr3, objArr3, i10, i13, i11);
            }
            this.f5938b[i12] = null;
        } else {
            f.d(this, i11 > 8 ? i11 + (i11 >> 1) : 8);
            if (i10 > 0) {
                ArraysKt.I0(iArr2, this.f5937a, 0, 0, i10, 6, null);
                iArr = iArr2;
                objArr = objArr2;
                ArraysKt.K0(objArr, this.f5938b, 0, 0, i10, 6, null);
            } else {
                iArr = iArr2;
                objArr = objArr2;
            }
            if (i10 < i12) {
                int i14 = i10 + 1;
                ArraysKt.z0(iArr, this.f5937a, i10, i14, i11);
                ArraysKt.B0(objArr, this.f5938b, i10, i14, i11);
            }
        }
        if (i11 != this.f5939c) {
            throw new ConcurrentModificationException();
        }
        this.f5939c = i12;
        return e10;
    }

    public final void o(@qd.l Object[] objArr) {
        Intrinsics.p(objArr, "<set-?>");
        this.f5938b = objArr;
    }

    public final void q(@qd.l int[] iArr) {
        Intrinsics.p(iArr, "<set-?>");
        this.f5937a = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        n(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        boolean z10 = false;
        for (int i10 = this.f5939c - 1; -1 < i10; i10--) {
            if (!CollectionsKt.a2(elements, this.f5938b[i10])) {
                n(i10);
                z10 = true;
            }
        }
        return z10;
    }

    public final void s(int i10) {
        this.f5939c = i10;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f5939c;
    }

    public final E t(int i10) {
        return (E) this.f5938b[i10];
    }

    @Override // java.util.Collection, java.util.Set
    @qd.l
    public final Object[] toArray() {
        return ArraysKt.l1(this.f5938b, 0, this.f5939c);
    }

    @qd.l
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f5939c * 14);
        sb2.append('{');
        int i10 = this.f5939c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = this.f5938b[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    @JvmOverloads
    public d(int i10) {
        this.f5937a = r.a.f118242a;
        this.f5938b = r.a.f118244c;
        if (i10 > 0) {
            f.d(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    @qd.l
    public final <T> T[] toArray(@qd.l T[] array) {
        Intrinsics.p(array, "array");
        T[] tArr = (T[]) e.a(array, this.f5939c);
        ArraysKt.B0(this.f5938b, tArr, 0, 0, this.f5939c);
        return tArr;
    }

    public /* synthetic */ d(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    public d(@qd.m d<? extends E> dVar) {
        this(0);
        if (dVar != null) {
            b(dVar);
        }
    }

    public d(@qd.m Collection<? extends E> collection) {
        this(0);
        if (collection != null) {
            addAll(collection);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@qd.m E[] eArr) {
        this(0);
        if (eArr != null) {
            Iterator itA = ArrayIteratorKt.a(eArr);
            while (itA.hasNext()) {
                add(itA.next());
            }
        }
    }
}