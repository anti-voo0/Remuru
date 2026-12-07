package com.qiniu.android.dns.dns;

import com.qiniu.android.dns.dns.c;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: DohResolver.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends c {

    /* JADX INFO: compiled from: DohResolver.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HttpsURLConnection f93625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DataOutputStream f93626b;

        a(HttpsURLConnection httpsURLConnection, DataOutputStream dataOutputStream) {
            this.f93625a = httpsURLConnection;
            this.f93626b = dataOutputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f93625a.disconnect();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            try {
                this.f93626b.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    public f(String str) {
        super(str);
    }

    @Override // com.qiniu.android.dns.dns.c
    d d(c.C1003c c1003c, String str, String str2, int i10) throws IOException {
        int contentLength;
        b bVar = new b((short) (Math.random() * 65535.0d), i10, str2);
        byte[] bArrG = bVar.g();
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        httpsURLConnection.setConnectTimeout(3000);
        httpsURLConnection.setReadTimeout(this.f93591e * 1000);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setRequestProperty("Content-Type", "application/dns-message");
        httpsURLConnection.setRequestProperty("Accept", "application/dns-message");
        httpsURLConnection.setRequestProperty("Accept-Encoding", "");
        DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
        c1003c.a(new a(httpsURLConnection, dataOutputStream));
        dataOutputStream.write(bArrG);
        dataOutputStream.close();
        if (httpsURLConnection.getResponseCode() != 200 || (contentLength = httpsURLConnection.getContentLength()) <= 0 || contentLength > 1048576) {
            return null;
        }
        InputStream inputStream = httpsURLConnection.getInputStream();
        byte[] bArr = new byte[contentLength];
        int i11 = inputStream.read(bArr);
        inputStream.close();
        if (i11 <= 0) {
            return null;
        }
        return new d(str, 5, bVar, bArr);
    }

    public f(String str, int i10, int i11) {
        super(str, i10, i11);
    }

    public f(String[] strArr, int i10, int i11) {
        super(strArr, i10, i11);
    }

    public f(String[] strArr, int i10, int i11, ExecutorService executorService) {
        super(strArr, i10, i11, executorService);
    }

    public f(String str, int i10) {
        super(str, 1, i10);
    }
}