package com.qiniu.android.http.dns;

import com.qiniu.android.storage.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: DnsCacheFile.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f93701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f93702b;

    public c(String str) throws IOException {
        if (str == null) {
            throw new IOException("directory invalid");
        }
        this.f93701a = str;
        File file = new File(str);
        this.f93702b = file;
        if (!file.exists() && !this.f93702b.mkdirs()) {
            throw new IOException("mkdir failed");
        }
        if (!this.f93702b.isDirectory()) {
            throw new IOException("does not mkdir");
        }
    }

    @Override // com.qiniu.android.storage.n
    public synchronized void a(String str) {
        if (str != null) {
            new File(this.f93701a, str).delete();
        }
    }

    @Override // com.qiniu.android.storage.n
    public synchronized void b(String str, byte[] bArr) {
        FileOutputStream fileOutputStream;
        IOException e10;
        File file = new File(this.f93701a, str);
        if (file.exists()) {
            file.delete();
        }
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (IOException e11) {
            fileOutputStream = null;
            e10 = e11;
        }
        try {
            fileOutputStream.write(bArr);
        } catch (IOException e12) {
            e10 = e12;
            e10.printStackTrace();
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    synchronized void c() throws IOException {
        File file = this.f93702b;
        if (file == null) {
            throw new IOException("directory invalid");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    @Override // com.qiniu.android.storage.n
    public synchronized byte[] get(String str) {
        byte[] bArr;
        FileInputStream fileInputStream;
        int i10;
        File file = new File(this.f93701a, str);
        if (!file.exists()) {
            return null;
        }
        try {
            bArr = new byte[(int) file.length()];
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException e10) {
                e = e10;
                fileInputStream = null;
            }
        } catch (IOException e11) {
            e = e11;
            bArr = null;
            fileInputStream = null;
        }
        try {
            i10 = fileInputStream.read(bArr);
        } catch (IOException e12) {
            e = e12;
            e.printStackTrace();
            i10 = 0;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
        if (i10 == 0) {
            return null;
        }
        return bArr;
    }

    @Override // com.qiniu.android.storage.n
    public String m0() {
        return "dnsCache";
    }
}