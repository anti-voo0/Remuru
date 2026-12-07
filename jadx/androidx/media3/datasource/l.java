package androidx.media3.datasource;

import android.net.http.UploadDataProvider;
import android.net.http.UploadDataSink;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteArrayUploadDataProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.y0(extension = 31, version = 7)
final class l extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f50089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f50090b;

    public l(byte[] bArr) {
        this.f50089a = bArr;
    }

    public long getLength() {
        return this.f50089a.length;
    }

    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int iMin = Math.min(byteBuffer.remaining(), this.f50089a.length - this.f50090b);
        byteBuffer.put(this.f50089a, this.f50090b, iMin);
        this.f50090b += iMin;
        uploadDataSink.onReadSucceeded(false);
    }

    public void rewind(UploadDataSink uploadDataSink) throws IOException {
        this.f50090b = 0;
        uploadDataSink.onRewindSucceeded();
    }
}