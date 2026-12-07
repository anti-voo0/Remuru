package org.apache.commons.io.output;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: DeferredFileOutputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class f extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f116300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OutputStream f116301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f116302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f116303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f116304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final File f116305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f116306j;

    public f(int i10, File file) {
        this(i10, file, null, null, null);
    }

    @Override // org.apache.commons.io.output.q
    protected OutputStream c() throws IOException {
        return this.f116301e;
    }

    @Override // org.apache.commons.io.output.q, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f116306j = true;
    }

    @Override // org.apache.commons.io.output.q
    protected void g() throws IOException {
        String str = this.f116303g;
        if (str != null) {
            this.f116302f = File.createTempFile(str, this.f116304h, this.f116305i);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(this.f116302f);
        this.f116300d.h(fileOutputStream);
        this.f116301e = fileOutputStream;
        this.f116300d = null;
    }

    public byte[] h() {
        b bVar = this.f116300d;
        if (bVar != null) {
            return bVar.e();
        }
        return null;
    }

    public File i() {
        return this.f116302f;
    }

    public boolean k() {
        return !e();
    }

    public void o(OutputStream outputStream) throws IOException {
        if (!this.f116306j) {
            throw new IOException("Stream not closed");
        }
        if (k()) {
            this.f116300d.h(outputStream);
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(this.f116302f);
        try {
            org.apache.commons.io.m.m(fileInputStream, outputStream);
        } finally {
            org.apache.commons.io.m.b(fileInputStream);
        }
    }

    public f(int i10, String str, String str2, File file) {
        this(i10, null, str, str2, file);
        if (str == null) {
            throw new IllegalArgumentException("Temporary file prefix is missing");
        }
    }

    private f(int i10, File file, String str, String str2, File file2) {
        super(i10);
        this.f116306j = false;
        this.f116302f = file;
        b bVar = new b();
        this.f116300d = bVar;
        this.f116301e = bVar;
        this.f116303g = str;
        this.f116304h = str2;
        this.f116305i = file2;
    }
}