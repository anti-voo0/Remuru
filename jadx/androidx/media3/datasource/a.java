package androidx.media3.datasource;

import androidx.media3.common.util.r1;
import java.io.IOException;

/* JADX INFO: compiled from: AesCipherDataSink.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f49868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f49869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final byte[] f49870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private c f49871d;

    public a(byte[] bArr, n nVar) {
        this(bArr, nVar, null);
    }

    @Override // androidx.media3.datasource.n
    public void a(v vVar) throws IOException {
        this.f49868a.a(vVar);
        this.f49871d = new c(1, this.f49869b, vVar.f50137i, vVar.f50130b + vVar.f50135g);
    }

    @Override // androidx.media3.datasource.n
    public void close() throws IOException {
        this.f49871d = null;
        this.f49868a.close();
    }

    @Override // androidx.media3.datasource.n
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f49870c == null) {
            c cVar = this.f49871d;
            r1.o(cVar);
            cVar.d(bArr, i10, i11, bArr, i10);
            this.f49868a.write(bArr, i10, i11);
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i11 - i12, this.f49870c.length);
            c cVar2 = this.f49871d;
            r1.o(cVar2);
            cVar2.d(bArr, i10 + i12, iMin, this.f49870c, 0);
            this.f49868a.write(this.f49870c, 0, iMin);
            i12 += iMin;
        }
    }

    public a(byte[] bArr, n nVar, @androidx.annotation.q0 byte[] bArr2) {
        this.f49868a = nVar;
        this.f49869b = bArr;
        this.f49870c = bArr2;
    }
}