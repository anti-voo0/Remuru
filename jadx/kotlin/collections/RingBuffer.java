package kotlin.collections;

import androidx.camera.camera2.internal.o3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlidingWindow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rJ\u001c\u0010\u000f\u001a\u00020\b*\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0001\u0010\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0014¢\u0006\u0004\b\u001b\u0010\u001dJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u001fJ\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b$\u0010\rR\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R$\u0010.\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b%\u0010-¨\u0006/"}, d2 = {"Lkotlin/collections/RingBuffer;", "T", "Lkotlin/collections/AbstractList;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "", "buffer", "", "filledSize", "<init>", "([Ljava/lang/Object;I)V", "capacity", "(I)V", "n", "o", "(II)I", "index", "get", "(I)Ljava/lang/Object;", "", "p3", "()Z", "", "iterator", "()Ljava/util/Iterator;", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "maxCapacity", "(I)Lkotlin/collections/RingBuffer;", "element", "", "m", "(Ljava/lang/Object;)V", "q", "c", "[Ljava/lang/Object;", "d", "I", "e", "startIndex", "value", "f", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n204#1:208\n204#1:209\n204#1:210\n1#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n106#1:208\n175#1:209\n188#1:210\n*E\n"})
final class RingBuffer<T> extends AbstractList<T> implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object[] f107873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f107874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f107875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f107876f;

    public RingBuffer(@qd.l Object[] buffer, int i10) {
        Intrinsics.p(buffer, "buffer");
        this.f107873c = buffer;
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("ring buffer filled size should not be negative but it is ", i10).toString());
        }
        if (i10 <= buffer.length) {
            this.f107874d = buffer.length;
            this.f107876f = i10;
        } else {
            StringBuilder sbA = o3.a("ring buffer filled size: ", i10, " cannot be larger than the buffer size: ");
            sbA.append(buffer.length);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
    }

    private final int o(int i10, int i11) {
        return (i10 + i11) % this.f107874d;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f107876f;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public T get(int i10) {
        AbstractList.f107797a.b(i10, c());
        return (T) this.f107873c[(this.f107875e + i10) % this.f107874d];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @qd.l
    public Iterator<T> iterator() {
        return new AbstractIterator<T>(this) { // from class: kotlin.collections.RingBuffer.iterator.1

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f107877c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f107878d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ RingBuffer<T> f107879e;

            {
                this.f107879e = this;
                this.f107877c = this.c();
                this.f107878d = ((RingBuffer) this).f107875e;
            }

            @Override // kotlin.collections.AbstractIterator
            protected void a() {
                if (this.f107877c == 0) {
                    b();
                    return;
                }
                c(((RingBuffer) this.f107879e).f107873c[this.f107878d]);
                this.f107878d = (this.f107878d + 1) % ((RingBuffer) this.f107879e).f107874d;
                this.f107877c--;
            }
        };
    }

    public final void m(T t10) {
        if (p3()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.f107873c[(this.f107875e + c()) % this.f107874d] = t10;
        this.f107876f = c() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final RingBuffer<T> n(int i10) {
        Object[] array;
        int i11 = this.f107874d;
        int i12 = i11 + (i11 >> 1) + 1;
        if (i12 <= i10) {
            i10 = i12;
        }
        if (this.f107875e == 0) {
            array = Arrays.copyOf(this.f107873c, i10);
            Intrinsics.o(array, "copyOf(...)");
        } else {
            array = toArray(new Object[i10]);
        }
        return new RingBuffer<>(array, c());
    }

    public final boolean p3() {
        return c() == this.f107874d;
    }

    public final void q(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("n shouldn't be negative but it is ", i10).toString());
        }
        if (i10 > c()) {
            StringBuilder sbA = o3.a("n shouldn't be greater than the buffer size: n = ", i10, ", size = ");
            sbA.append(c());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        if (i10 > 0) {
            int i11 = this.f107875e;
            int i12 = this.f107874d;
            int i13 = (i11 + i10) % i12;
            if (i11 > i13) {
                ArraysKt___ArraysJvmKt.M1(this.f107873c, null, i11, i12);
                ArraysKt___ArraysJvmKt.M1(this.f107873c, null, 0, i13);
            } else {
                ArraysKt___ArraysJvmKt.M1(this.f107873c, null, i11, i13);
            }
            this.f107875e = i13;
            this.f107876f = c() - i10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    @qd.l
    public Object[] toArray() {
        return toArray(new Object[c()]);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    @qd.l
    public <T> T[] toArray(@qd.l T[] array) {
        Intrinsics.p(array, "array");
        if (array.length < c()) {
            array = (T[]) Arrays.copyOf(array, c());
            Intrinsics.o(array, "copyOf(...)");
        }
        int iC = c();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = this.f107875e; i11 < iC && i12 < this.f107874d; i12++) {
            array[i11] = this.f107873c[i12];
            i11++;
        }
        while (i11 < iC) {
            array[i11] = this.f107873c[i10];
            i11++;
            i10++;
        }
        s.o(iC, array);
        return array;
    }

    public RingBuffer(int i10) {
        this(new Object[i10], 0);
    }
}