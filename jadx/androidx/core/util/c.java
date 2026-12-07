package androidx.core.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: AtomicFile.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f43617d = "AtomicFile";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f43618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f43619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f43620c;

    public c(File file) {
        this.f43618a = file;
        this.f43619b = new File(file.getPath() + ".new");
        this.f43620c = new File(file.getPath() + ".bak");
    }

    private static void g(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            file2.toString();
        }
        if (file.renameTo(file2)) {
            return;
        }
        file.toString();
        file2.toString();
    }

    private static boolean i(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void a() {
        this.f43618a.delete();
        this.f43619b.delete();
        this.f43620c.delete();
    }

    public void b(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        i(fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (IOException unused) {
        }
        if (this.f43619b.delete()) {
            return;
        }
        Objects.toString(this.f43619b);
    }

    public void c(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        i(fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (IOException unused) {
        }
        g(this.f43619b, this.f43618a);
    }

    public File d() {
        return this.f43618a;
    }

    public FileInputStream e() throws FileNotFoundException {
        if (this.f43620c.exists()) {
            g(this.f43620c, this.f43618a);
        }
        if (this.f43619b.exists() && this.f43618a.exists() && !this.f43619b.delete()) {
            Objects.toString(this.f43619b);
        }
        return new FileInputStream(this.f43618a);
    }

    public byte[] f() throws IOException {
        FileInputStream fileInputStreamE = e();
        try {
            byte[] bArr = new byte[fileInputStreamE.available()];
            int i10 = 0;
            while (true) {
                int i11 = fileInputStreamE.read(bArr, i10, bArr.length - i10);
                if (i11 <= 0) {
                    return bArr;
                }
                i10 += i11;
                int iAvailable = fileInputStreamE.available();
                if (iAvailable > bArr.length - i10) {
                    byte[] bArr2 = new byte[iAvailable + i10];
                    System.arraycopy(bArr, 0, bArr2, 0, i10);
                    bArr = bArr2;
                }
            }
        } finally {
            fileInputStreamE.close();
        }
    }

    public FileOutputStream h() throws IOException {
        if (this.f43620c.exists()) {
            g(this.f43620c, this.f43618a);
        }
        try {
            return new FileOutputStream(this.f43619b);
        } catch (FileNotFoundException unused) {
            if (!this.f43619b.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.f43619b);
            }
            try {
                return new FileOutputStream(this.f43619b);
            } catch (FileNotFoundException e10) {
                throw new IOException("Failed to create new file " + this.f43619b, e10);
            }
        }
    }
}