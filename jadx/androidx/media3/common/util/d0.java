package androidx.media3.common.util;

import androidx.camera.camera2.internal.o3;
import java.util.Arrays;

/* JADX INFO: compiled from: LongArray.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f48874c = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f48876b;

    public d0() {
        this(32);
    }

    public void a(long j10) {
        int i10 = this.f48875a;
        long[] jArr = this.f48876b;
        if (i10 == jArr.length) {
            this.f48876b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f48876b;
        int i11 = this.f48875a;
        this.f48875a = i11 + 1;
        jArr2[i11] = j10;
    }

    public void b(long[] jArr) {
        int length = this.f48875a + jArr.length;
        long[] jArr2 = this.f48876b;
        if (length > jArr2.length) {
            this.f48876b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f48876b, this.f48875a, jArr.length);
        this.f48875a = length;
    }

    public long c(int i10) {
        if (i10 >= 0 && i10 < this.f48875a) {
            return this.f48876b[i10];
        }
        StringBuilder sbA = o3.a("Invalid index ", i10, ", size is ");
        sbA.append(this.f48875a);
        throw new IndexOutOfBoundsException(sbA.toString());
    }

    public int d() {
        return this.f48875a;
    }

    public long[] e() {
        return Arrays.copyOf(this.f48876b, this.f48875a);
    }

    public d0(int i10) {
        this.f48876b = new long[i10];
    }
}