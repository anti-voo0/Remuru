package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: classes2.dex */
final class e1 extends Writer implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f46223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f46224b = new StringBuilder(128);

    e1(String str) {
        this.f46223a = str;
    }

    private void a() {
        if (this.f46224b.length() > 0) {
            this.f46224b.toString();
            StringBuilder sb2 = this.f46224b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f46224b.append(c10);
            }
        }
    }
}