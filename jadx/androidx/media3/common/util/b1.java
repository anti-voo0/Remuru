package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: compiled from: TimedValueQueue.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b1<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f48837e = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f48838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f48839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f48841d;

    public b1() {
        this(10);
    }

    private void b(long j10, V v10) {
        int i10 = this.f48840c;
        int i11 = this.f48841d;
        V[] vArr = this.f48839b;
        int length = (i10 + i11) % vArr.length;
        this.f48838a[length] = j10;
        vArr[length] = v10;
        this.f48841d = i11 + 1;
    }

    private void d(long j10) {
        if (this.f48841d > 0) {
            if (j10 <= this.f48838a[((this.f48840c + r0) - 1) % this.f48839b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f48839b.length;
        if (this.f48841d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) new Object[i10];
        int i11 = this.f48840c;
        int i12 = length - i11;
        System.arraycopy(this.f48838a, i11, jArr, 0, i12);
        System.arraycopy(this.f48839b, this.f48840c, vArr, 0, i12);
        int i13 = this.f48840c;
        if (i13 > 0) {
            System.arraycopy(this.f48838a, 0, jArr, i12, i13);
            System.arraycopy(this.f48839b, 0, vArr, i12, this.f48840c);
        }
        this.f48838a = jArr;
        this.f48839b = vArr;
        this.f48840c = 0;
    }

    private static <V> V[] f(int i10) {
        return (V[]) new Object[i10];
    }

    @androidx.annotation.q0
    private V h(long j10, boolean z10) {
        V vK = null;
        long j11 = Long.MAX_VALUE;
        while (this.f48841d > 0) {
            long j12 = j10 - this.f48838a[this.f48840c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vK = k();
            j11 = j12;
        }
        return vK;
    }

    @androidx.annotation.q0
    private V k() {
        com.google.common.base.j0.g0(this.f48841d > 0);
        V[] vArr = this.f48839b;
        int i10 = this.f48840c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f48840c = (i10 + 1) % vArr.length;
        this.f48841d--;
        return v10;
    }

    public synchronized void a(long j10, V v10) {
        d(j10);
        e();
        b(j10, v10);
    }

    public synchronized void c() {
        this.f48840c = 0;
        this.f48841d = 0;
        Arrays.fill(this.f48839b, (Object) null);
    }

    @androidx.annotation.q0
    public synchronized V g(long j10) {
        return h(j10, false);
    }

    @androidx.annotation.q0
    public synchronized V i() {
        return this.f48841d == 0 ? null : k();
    }

    @androidx.annotation.q0
    public synchronized V j(long j10) {
        return h(j10, true);
    }

    public synchronized int l() {
        return this.f48841d;
    }

    public b1(int i10) {
        this.f48838a = new long[i10];
        this.f48839b = (V[]) new Object[i10];
    }
}