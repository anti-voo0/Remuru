package com.qiniu.android.collect;

import com.qiniu.android.http.e;
import com.qiniu.android.http.request.g;
import com.qiniu.android.storage.t;
import com.qiniu.android.transaction.a;
import com.qiniu.android.utils.q;
import com.qiniu.android.utils.w;
import com.qiniu.android.utils.z;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadInfoReporter.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93481j = "com.qiniu.uplog";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static c f93482k = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f93488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f93489g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.qiniu.android.collect.a f93483a = com.qiniu.android.collect.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f93484b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f93485c = new File(this.f93483a.f93426e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f93486d = new File(android.support.v4.media.c.a(new StringBuilder(), this.f93483a.f93426e, "/qiniu.log"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f93487e = new File(android.support.v4.media.c.a(new StringBuilder(), this.f93483a.f93426e, "/qiniuTemp.log"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f93490h = new ThreadPoolExecutor(1, 2, 120, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f93491i = false;

    /* JADX INFO: compiled from: UploadInfoReporter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f93492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f93493b;

        a(String str, String str2) {
            this.f93492a = str;
            this.f93493b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            q.k("up log:" + w.k(this.f93492a));
            synchronized (this) {
                c.this.t(this.f93492a);
                c.this.s(this.f93493b);
            }
        }
    }

    /* JADX INFO: compiled from: UploadInfoReporter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f93495a;

        b(String str) {
            this.f93495a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.s(this.f93495a);
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.collect.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UploadInfoReporter.java */
    class C0999c implements g.w {
        C0999c() {
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            Map<String, String> map;
            if (eVar.s()) {
                c.this.f93484b = new Date().getTime();
                if (c.this.f93488f == null && (map = eVar.f93767k) != null && map.get("x-log-client-id") != null) {
                    c.this.f93488f = eVar.f93767k.get("x-log-client-id");
                }
                c.this.l();
            }
            c.this.f93491i = false;
            c.this.n();
        }
    }

    private c() {
    }

    private boolean i() {
        com.qiniu.android.collect.a aVar = this.f93483a;
        if (!aVar.f93422a) {
            return false;
        }
        if (aVar.f93425d > aVar.f93424c) {
            return true;
        }
        q.d("maxRecordFileSize must be larger than uploadThreshold");
        return false;
    }

    private void k() {
        if (this.f93486d.exists()) {
            this.f93486d.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.f93487e.exists()) {
            this.f93487e.delete();
        }
    }

    private synchronized g m(String str) {
        if (this.f93489g != null) {
            return null;
        }
        if (this.f93483a == null) {
            return null;
        }
        t tVarJ = t.j(str);
        if (tVarJ == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f93483a.f93427f);
        g gVar = new g(arrayList, "unknown", tVarJ);
        this.f93489g = gVar;
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n() {
        this.f93489g = null;
    }

    public static c o() {
        return f93482k;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:7|(2:38|8)|(2:40|9)|(4:10|(1:12)(1:42)|34|16)|15|34|16) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] p() throws Throwable {
        RandomAccessFile randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        File file = this.f93487e;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        byteArray = null;
        byteArray = null;
        RandomAccessFile randomAccessFile2 = null;
        byteArray = null;
        if (file != null && file.length() != 0) {
            int length = (int) this.f93487e.length();
            try {
                randomAccessFile = new RandomAccessFile(this.f93487e, "r");
            } catch (FileNotFoundException unused) {
                randomAccessFile = null;
            } catch (IOException unused2) {
                randomAccessFile = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(length);
                bArr = new byte[32768];
            } catch (FileNotFoundException unused3) {
                if (randomAccessFile != null) {
                }
                return byteArray;
            } catch (IOException unused4) {
                if (randomAccessFile != null) {
                }
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
            while (true) {
                int i10 = randomAccessFile.read(bArr);
                if (i10 < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
                randomAccessFile.close();
            }
            byteArray = byteArrayOutputStream.toByteArray();
            randomAccessFile.close();
        }
        return byteArray;
    }

    private void r(String str) {
        byte[] bArrP;
        g gVarM = m(str);
        if (gVarM == null || (bArrP = p()) == null || bArrP.length == 0) {
            return;
        }
        this.f93491i = true;
        gVarM.i(bArrP, this.f93488f, true, new C0999c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void s(String str) {
        a.b bVar;
        long jB = z.b();
        long j10 = (long) (this.f93483a.f93423b * 60.0d);
        if (!this.f93487e.exists()) {
            long j11 = this.f93484b;
            if ((j11 == 0 || jB - j11 >= j10 || this.f93486d.length() > this.f93483a.f93424c) && this.f93486d.renameTo(this.f93487e)) {
            }
        } else if (!this.f93491i) {
            r(str);
            return;
        }
        if (!this.f93486d.exists() || this.f93486d.length() == 0) {
            return;
        }
        ArrayList<a.b> arrayListM = com.qiniu.android.transaction.a.f().m("com.qiniu.uplog");
        if (arrayListM.size() > 1) {
            return;
        }
        if (arrayListM.size() != 1 || (bVar = arrayListM.get(0)) == null || bVar.c()) {
            com.qiniu.android.transaction.a.f().b(new a.b("com.qiniu.uplog", (int) j10, new b(str)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str) throws Throwable {
        if (!this.f93485c.exists() && !this.f93485c.mkdirs()) {
            return;
        }
        if (!this.f93485c.isDirectory()) {
            q.d("recordDirectory is not a directory");
            return;
        }
        if (!this.f93486d.exists()) {
            try {
                if (!this.f93486d.createNewFile()) {
                    return;
                }
            } catch (IOException e10) {
                e10.printStackTrace();
                return;
            }
        }
        if (this.f93486d.length() > this.f93483a.f93425d) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.f93486d, true);
                try {
                    fileOutputStream2.write((str + "\n").getBytes());
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (FileNotFoundException unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream == null) {
                        return;
                    }
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream == null) {
                        return;
                    }
                    fileOutputStream.close();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused4) {
            }
        } catch (FileNotFoundException unused5) {
        } catch (IOException unused6) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void j() {
        k();
        l();
    }

    public synchronized void q(com.qiniu.android.collect.b bVar, String str) {
        if (i() && bVar != null && str != null && str.length() != 0) {
            String strF = bVar.f();
            if (strF == null) {
                return;
            }
            this.f93490h.submit(new a(strF, str));
        }
    }
}