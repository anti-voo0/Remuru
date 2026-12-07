package androidx.media3.extractor.ts;

import androidx.media3.common.util.h1;
import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitTargetBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f57712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f57713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f57714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57715e;

    public w(int i10, int i11) {
        this.f57711a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f57714d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i10, int i11) {
        if (this.f57712b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f57714d;
            int length = bArr2.length;
            int i13 = this.f57715e;
            if (length < i13 + i12) {
                this.f57714d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f57714d, this.f57715e, i12);
            this.f57715e += i12;
        }
    }

    public boolean b(int i10) {
        if (!this.f57712b) {
            return false;
        }
        this.f57715e -= i10;
        this.f57712b = false;
        this.f57713c = true;
        return true;
    }

    public boolean c() {
        return this.f57713c;
    }

    public void d() {
        this.f57712b = false;
        this.f57713c = false;
    }

    public void e(int i10) {
        com.google.common.base.j0.g0(!this.f57712b);
        boolean z10 = i10 == this.f57711a;
        this.f57712b = z10;
        if (z10) {
            this.f57715e = 3;
            this.f57713c = false;
        }
    }
}