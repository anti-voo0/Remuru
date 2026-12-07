package com.qiniu.android.storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Date;

/* JADX INFO: compiled from: FileRecorder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f94105a;

    public e(String str) throws IOException {
        this.f94105a = str;
        File file = new File(str);
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("does not mkdir");
            }
        } else if (!file.mkdirs()) {
            throw new IOException("mkdir failed");
        }
    }

    private void d(File file) {
        if (file.exists()) {
            if (!file.isDirectory()) {
                file.delete();
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    d(file2);
                }
            }
            file.delete();
        }
    }

    private static String e(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(str.getBytes());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
            return stringBuffer.toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private boolean f(File file) {
        return file.lastModified() + 172800000 < new Date().getTime();
    }

    @Override // com.qiniu.android.storage.n
    public void a(String str) {
        new File(this.f94105a, e(str)).delete();
    }

    @Override // com.qiniu.android.storage.n
    public void b(String str, byte[] bArr) {
        FileOutputStream fileOutputStream;
        IOException e10;
        if (str == null) {
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(new File(this.f94105a, e(str)));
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

    public void c() {
        try {
            d(new File(this.f94105a));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.qiniu.android.storage.n
    public byte[] get(String str) {
        byte[] bArr;
        FileInputStream fileInputStream;
        int i10;
        File file = new File(this.f94105a, e(str));
        try {
        } catch (IOException e10) {
            e = e10;
            bArr = null;
            fileInputStream = null;
        }
        if (f(file)) {
            file.delete();
            return null;
        }
        bArr = new byte[(int) file.length()];
        try {
            fileInputStream = new FileInputStream(file);
        } catch (IOException e11) {
            e = e11;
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
        return null;
    }
}