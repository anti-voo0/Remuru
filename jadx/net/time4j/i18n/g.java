package net.time4j.i18n;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.io.Reader;

/* JADX INFO: compiled from: UTF8ResourceReader.java */
/* JADX INFO: loaded from: classes7.dex */
class g extends Reader implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PushbackInputStream f114030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BufferedReader f114031b = null;

    g(InputStream inputStream) {
        this.f114030a = new PushbackInputStream(inputStream, 3);
    }

    private void a() throws IOException {
        if (this.f114031b != null) {
            return;
        }
        byte[] bArr = new byte[3];
        int i10 = this.f114030a.read(bArr, 0, 3);
        if ((i10 != 3 || bArr[0] != -17 || bArr[1] != -69 || bArr[2] != -65) && i10 > 0) {
            this.f114030a.unread(bArr, 0, i10);
        }
        this.f114031b = new BufferedReader(new InputStreamReader(this.f114030a, "UTF-8"));
    }

    public String b() throws IOException {
        a();
        return this.f114031b.readLine();
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        BufferedReader bufferedReader = this.f114031b;
        if (bufferedReader == null) {
            this.f114030a.close();
        } else {
            bufferedReader.close();
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        a();
        return this.f114031b.read(cArr, i10, i11);
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        a();
        return this.f114031b.ready();
    }
}