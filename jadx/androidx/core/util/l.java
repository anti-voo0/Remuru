package androidx.core.util;

import androidx.annotation.c1;
import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Deprecated
public class l extends Writer implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f43650b = new StringBuilder(128);

    public l(String str) {
        this.f43649a = str;
    }

    private void a() {
        if (this.f43650b.length() > 0) {
            this.f43650b.toString();
            StringBuilder sb2 = this.f43650b;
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
                this.f43650b.append(c10);
            }
        }
    }
}