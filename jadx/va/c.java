package va;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: FileKitKatOper.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f119283c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f119284d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f119285e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f119286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f119287b;

    public c(Context context) {
        this.f119286a = context;
        this.f119287b = new b(context);
    }

    private void e(File file, File file2, int i10, a aVar) {
        File[] fileArrListFiles;
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            if (file2.exists()) {
                if (file3.isFile()) {
                    if (!this.f119287b.g(file3).a(new File(file2, file3.getName()), aVar)) {
                        c(file2);
                    } else if (i10 != 1) {
                        c(file3);
                    }
                }
                if (file3.isDirectory()) {
                    File file4 = new File(file2, file3.getName());
                    if (d(file4)) {
                        e(file3, file4, i10, aVar);
                    }
                }
            }
        }
    }

    public boolean a(File file) {
        try {
            return this.f119287b.g(file).b();
        } catch (IOException e10) {
            e10.printStackTrace();
            return false;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public boolean b(File file, File file2, int i10, a aVar) throws Throwable {
        long length = file.length();
        File file3 = new File(file2, file.getName());
        if (i10 != 0 || !file.getAbsolutePath().equals(file3.getAbsolutePath())) {
            File fileB = new com.sand.file.a(file3.getAbsolutePath()).b();
            if (!file.isDirectory()) {
                boolean zA = this.f119287b.g(file).a(fileB, aVar);
                if (!zA) {
                    c(fileB);
                    return zA;
                }
                if (i10 != 1) {
                    c(file);
                }
                return zA;
            }
            if (!fileB.exists()) {
                d(fileB);
            }
            e(file, fileB, i10, aVar);
            if (fileB.length() == length) {
                if (i10 != 0 && i10 != 2) {
                    return true;
                }
                c(file);
                return true;
            }
            if (fileB.length() < length) {
                c(fileB);
            }
        }
        return false;
    }

    public boolean c(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    c(file2);
                }
            }
            try {
                this.f119287b.g(file).c();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } else {
            try {
                this.f119287b.g(file).c();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return !file.exists();
    }

    public boolean d(File file) {
        try {
            try {
                try {
                    this.f119287b.g(file).i();
                    return file.exists();
                } catch (IOException e10) {
                    e10.printStackTrace();
                    file.exists();
                    return file.exists();
                }
            } catch (SecurityException unused) {
                file.exists();
                return file.exists();
            }
        } catch (Throwable unused2) {
            return file.exists();
        }
    }
}