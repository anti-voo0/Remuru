package androidx.media3.datasource;

import androidx.media3.common.util.r1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: ByteArrayDataSink.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteArrayOutputStream f50063a;

    @Override // androidx.media3.datasource.n
    public void a(v vVar) {
        long j10 = vVar.f50136h;
        if (j10 == -1) {
            this.f50063a = new ByteArrayOutputStream();
        } else {
            com.google.common.base.j0.d(j10 <= 2147483647L);
            this.f50063a = new ByteArrayOutputStream((int) vVar.f50136h);
        }
    }

    @androidx.annotation.q0
    public byte[] b() {
        ByteArrayOutputStream byteArrayOutputStream = this.f50063a;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // androidx.media3.datasource.n
    public void close() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.f50063a;
        r1.o(byteArrayOutputStream);
        byteArrayOutputStream.close();
    }

    @Override // androidx.media3.datasource.n
    public void write(byte[] bArr, int i10, int i11) {
        ByteArrayOutputStream byteArrayOutputStream = this.f50063a;
        r1.o(byteArrayOutputStream);
        byteArrayOutputStream.write(bArr, i10, i11);
    }
}