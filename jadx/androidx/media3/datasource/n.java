package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: compiled from: DataSink.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface n {

    /* JADX INFO: compiled from: DataSink.java */
    public interface a {
        n a();
    }

    void a(v vVar) throws IOException;

    void close() throws IOException;

    void write(byte[] bArr, int i10, int i11) throws IOException;
}