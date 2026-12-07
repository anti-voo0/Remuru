package org.apache.commons.io.output;

import androidx.camera.camera2.internal.y4;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ClosedOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f116298a = new d();

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        throw new IOException(y4.a("write(", i10, ") failed: stream is closed"));
    }
}