package androidx.media3.datasource.cache;

import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ReusableBufferedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
final class r extends BufferedOutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f50029a;

    public r(OutputStream outputStream) {
        super(outputStream);
    }

    public void a(OutputStream outputStream) {
        j0.g0(this.f50029a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f50029a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f50029a = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th == null) {
            return;
        }
        r1.x2(th);
        throw null;
    }

    public r(OutputStream outputStream, int i10) {
        super(outputStream, i10);
    }
}