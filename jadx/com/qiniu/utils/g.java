package com.qiniu.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.message.BasicHeader;

/* JADX INFO: compiled from: MultipartEntity.java */
/* JADX INFO: loaded from: classes5.dex */
public class g extends AbstractHttpEntity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f94597e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f94595c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f94596d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private StringBuffer f94598f = new StringBuffer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<b> f94599g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f94600h = "--%s\r\nContent-Disposition: form-data;name=\"%s\";filename=\"%s\"\r\nContent-Type: %s\r\n\r\n";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f94601i = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f94594a = i(32);

    /* JADX INFO: compiled from: MultipartEntity.java */
    class a implements Callable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ OutputStream f94602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f94603b;

        a(OutputStream outputStream, byte[] bArr) {
            this.f94602a = outputStream;
            this.f94603b = bArr;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            this.f94602a.write(this.f94603b);
            return null;
        }
    }

    /* JADX INFO: compiled from: MultipartEntity.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f94605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f94606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f94607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public f f94608d;

        public b(String str, String str2, String str3, f fVar) {
            this.f94605a = str;
            this.f94606b = str2;
            this.f94607c = str3;
            this.f94608d = fVar;
            if (str2 == null || str2.length() == 0) {
                this.f94606b = "application/octet-stream";
            }
        }

        public long a() {
            return this.f94608d.h() + ((long) (g.this.f94594a.length() + (g.this.f94600h.length() - 8))) + 2 + ((long) this.f94605a.getBytes().length) + ((long) this.f94606b.length()) + ((long) this.f94607c.getBytes().length);
        }

        public void b(OutputStream outputStream) throws IOException {
            outputStream.write(String.format(g.this.f94600h, g.this.f94594a, this.f94605a, this.f94607c, this.f94606b).getBytes());
            outputStream.flush();
            g.d(g.this, r0.length);
            if (g.this.f94597e != null) {
                g.this.f94597e.a(g.this.f94596d, g.this.getContentLength());
            }
            int contentLength = (int) (g.this.getContentLength() / 100);
            if (contentLength > 262144) {
                contentLength = 262144;
            }
            if (contentLength < 32768) {
                contentLength = 32768;
            }
            long jH = this.f94608d.h();
            long j10 = 0;
            while (j10 < jH) {
                long j11 = contentLength;
                int iMin = (int) StrictMath.min(j11, this.f94608d.h() - j10);
                try {
                    g.this.k(iMin * 2, outputStream, this.f94608d.k(j10, iMin));
                    j10 += j11;
                    outputStream.flush();
                    g.d(g.this, iMin);
                    if (g.this.f94597e != null) {
                        g.this.f94597e.a(g.this.f94596d, g.this.getContentLength());
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    g.this.f94597e.b(QiniuException.a("multipart", e10));
                    return;
                }
            }
            outputStream.write("\r\n".getBytes());
            outputStream.flush();
            g.d(g.this, 2L);
            if (g.this.f94597e != null) {
                g.this.f94597e.a(g.this.f94596d, g.this.getContentLength());
            }
        }
    }

    public g() {
        this.contentType = new BasicHeader("Content-Type", "multipart/form-data; boundary=" + this.f94594a);
    }

    static /* synthetic */ long d(g gVar, long j10) {
        long j11 = gVar.f94596d + j10;
        gVar.f94596d = j11;
        return j11;
    }

    private static String i(int i10) {
        Random random = new Random();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(36)));
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i10, OutputStream outputStream, byte[] bArr) throws ExecutionException, InterruptedException, TimeoutException {
        this.f94601i.submit(new a(outputStream, bArr)).get(i10, TimeUnit.MILLISECONDS);
    }

    public void g(String str, String str2) {
        this.f94598f.append(String.format("--%s\r\nContent-Disposition: form-data; name=\"%s\"\r\n\r\n%s\r\n", this.f94594a, str, str2));
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IllegalStateException, IOException {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        long j10 = this.f94595c;
        if (j10 > 0) {
            return j10;
        }
        long length = this.f94598f.toString().getBytes().length;
        ArrayList<b> arrayList = this.f94599g;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            b bVar = arrayList.get(i10);
            i10++;
            length += bVar.a();
        }
        long length2 = length + ((long) (this.f94594a.length() + 6));
        this.f94595c = length2;
        return length2;
    }

    public void h(String str, String str2, String str3, f fVar) {
        this.f94599g.add(new b(str, str2, str3, fVar));
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return false;
    }

    public void j(e eVar) {
        this.f94597e = eVar;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f94596d = 0L;
        outputStream.write(this.f94598f.toString().getBytes());
        outputStream.flush();
        long length = this.f94596d + ((long) this.f94598f.toString().getBytes().length);
        this.f94596d = length;
        e eVar = this.f94597e;
        if (eVar != null) {
            eVar.a(length, getContentLength());
        }
        ArrayList<b> arrayList = this.f94599g;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            b bVar = arrayList.get(i10);
            i10++;
            bVar.b(outputStream);
        }
        byte[] bytes = ("--" + this.f94594a + "--\r\n").getBytes();
        outputStream.write(bytes);
        outputStream.flush();
        long length2 = this.f94596d + ((long) bytes.length);
        this.f94596d = length2;
        e eVar2 = this.f94597e;
        if (eVar2 != null) {
            eVar2.a(length2, getContentLength());
        }
        outputStream.close();
    }
}