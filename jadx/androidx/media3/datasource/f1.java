package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.o;
import java.io.IOException;

/* JADX INFO: compiled from: PlaceholderDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class f1 implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f1 f50061b = new f1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o.a f50062c = new e1();

    private f1() {
    }

    public static f1 u() {
        return new f1();
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // androidx.media3.datasource.o
    public void close() {
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return null;
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }
}