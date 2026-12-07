package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: UShortArray.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006-"}, d2 = {"Lkotlin/UShortArray;", "", "Lkotlin/UShort;", "", "size", "e", "(I)[S", "", "storage", "i", "([S)[S", "index", "q", "([SI)S", "value", "", "E", "([SIS)V", "", "B", "([S)Ljava/util/Iterator;", "element", "", "l", "([SS)Z", "elements", "m", "([SLjava/util/Collection;)Z", "z", "([S)Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "[S", "w", "()V", "t", "([S)I", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalUnsignedTypes
@JvmInline
@SourceDebugExtension({"SMAP\nUShortArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1740#2,3:83\n*S KotlinDebug\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n*L\n58#1:83,3\n*E\n"})
public final class UShortArray implements Collection<UShort>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final short[] f107787a;

    /* JADX INFO: compiled from: UShortArray.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlin/UShortArray$a;", "", "Lkotlin/UShort;", "", "array", "<init>", "([S)V", "", "hasNext", "()Z", "a", "()S", "[S", "", "b", "I", "index", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a implements Iterator<UShort>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final short[] f107788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f107789b;

        public a(@qd.l short[] array) {
            Intrinsics.p(array, "array");
            this.f107788a = array;
        }

        public short a() {
            int i10 = this.f107789b;
            short[] sArr = this.f107788a;
            if (i10 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f107789b));
            }
            this.f107789b = i10 + 1;
            short s10 = sArr[i10];
            UShort.h(s10);
            return s10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f107789b < this.f107788a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ UShort next() {
            return UShort.b(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    private /* synthetic */ UShortArray(short[] sArr) {
        this.f107787a = sArr;
    }

    @qd.l
    public static Iterator<UShort> B(short[] sArr) {
        return new a(sArr);
    }

    public static final void E(short[] sArr, int i10, short s10) {
        sArr[i10] = s10;
    }

    public static String F(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    public static final /* synthetic */ UShortArray c(short[] sArr) {
        return new UShortArray(sArr);
    }

    @qd.l
    public static short[] e(int i10) {
        return new short[i10];
    }

    @qd.l
    @PublishedApi
    public static short[] i(@qd.l short[] storage) {
        Intrinsics.p(storage, "storage");
        return storage;
    }

    public static boolean l(short[] sArr, short s10) {
        return ArraysKt.C8(sArr, s10);
    }

    public static boolean m(short[] sArr, @qd.l Collection<UShort> elements) {
        Intrinsics.p(elements, "elements");
        Collection<UShort> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof UShort) || !ArraysKt.C8(sArr, ((UShort) obj).h0())) {
                return false;
            }
        }
        return true;
    }

    public static boolean n(short[] sArr, Object obj) {
        return (obj instanceof UShortArray) && Intrinsics.g(sArr, ((UShortArray) obj).f107787a);
    }

    public static final boolean o(short[] sArr, short[] sArr2) {
        return Intrinsics.g(sArr, sArr2);
    }

    public static final short q(short[] sArr, int i10) {
        short s10 = sArr[i10];
        UShort.h(s10);
        return s10;
    }

    public static int t(short[] sArr) {
        return sArr.length;
    }

    @PublishedApi
    public static /* synthetic */ void w() {
    }

    public static int x(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean z(short[] sArr) {
        return sArr.length == 0;
    }

    public final /* synthetic */ short[] G() {
        return this.f107787a;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(UShort uShort) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UShort> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean b(short s10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof UShort)) {
            return false;
        }
        return ArraysKt.C8(this.f107787a, ((UShort) obj).h0());
    }

    @Override // java.util.Collection
    public boolean containsAll(@qd.l Collection<?> elements) {
        Intrinsics.p(elements, "elements");
        return m(this.f107787a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return n(this.f107787a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return Arrays.hashCode(this.f107787a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return z(this.f107787a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<UShort> iterator() {
        return new a(this.f107787a);
    }

    public boolean j(short s10) {
        return ArraysKt.C8(this.f107787a, s10);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int s() {
        return this.f107787a.length;
    }

    @Override // java.util.Collection
    public int size() {
        return this.f107787a.length;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    public String toString() {
        return F(this.f107787a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.p(array, "array");
        return (T[]) CollectionToArray.b(this, array);
    }
}