package androidx.media3.common.util;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongArrayQueue.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48879f = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f48881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f48883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f48884e;

    public e0() {
        this(16);
    }

    private void d() {
        long[] jArr = this.f48883d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i10 = this.f48880a;
        int i11 = length2 - i10;
        System.arraycopy(jArr, i10, jArr2, 0, i11);
        System.arraycopy(this.f48883d, 0, jArr2, i11, i10);
        this.f48880a = 0;
        this.f48881b = this.f48882c - 1;
        this.f48883d = jArr2;
        this.f48884e = jArr2.length - 1;
    }

    public void a(long j10) {
        if (this.f48882c == this.f48883d.length) {
            d();
        }
        int i10 = (this.f48881b + 1) & this.f48884e;
        this.f48881b = i10;
        this.f48883d[i10] = j10;
        this.f48882c++;
    }

    @androidx.annotation.m1
    int b() {
        return this.f48883d.length;
    }

    public void c() {
        this.f48880a = 0;
        this.f48881b = -1;
        this.f48882c = 0;
    }

    public long e() {
        if (this.f48882c != 0) {
            return this.f48883d[this.f48880a];
        }
        throw new NoSuchElementException();
    }

    public boolean f() {
        return this.f48882c == 0;
    }

    public long g() {
        int i10 = this.f48882c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f48883d;
        int i11 = this.f48880a;
        long j10 = jArr[i11];
        this.f48880a = this.f48884e & (i11 + 1);
        this.f48882c = i10 - 1;
        return j10;
    }

    public int h() {
        return this.f48882c;
    }

    public e0(int i10) {
        com.google.common.base.j0.d(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f48880a = 0;
        this.f48881b = -1;
        this.f48882c = 0;
        long[] jArr = new long[i10];
        this.f48883d = jArr;
        this.f48884e = jArr.length - 1;
    }
}