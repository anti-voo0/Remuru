package androidx.documentfile.provider;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.q0;
import androidx.camera.core.impl.utils.i;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: RawDocumentFile.java */
/* JADX INFO: loaded from: classes2.dex */
class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f45310c;

    c(@q0 a aVar, File file) {
        super(aVar);
        this.f45310c = file;
    }

    private static boolean w(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zW = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zW &= w(file2);
                }
                if (!file2.delete()) {
                    file2.toString();
                    zW = false;
                }
            }
        }
        return zW;
    }

    private static String x(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(iLastIndexOf + 1).toLowerCase());
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // androidx.documentfile.provider.a
    public boolean a() {
        return this.f45310c.canRead();
    }

    @Override // androidx.documentfile.provider.a
    public boolean b() {
        return this.f45310c.canWrite();
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public a c(String str) {
        File file = new File(this.f45310c, str);
        if (file.isDirectory() || file.mkdir()) {
            return new c(this, file);
        }
        return null;
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public a d(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = i.a(str2, ".", extensionFromMimeType);
        }
        File file = new File(this.f45310c, str2);
        try {
            file.createNewFile();
            return new c(this, file);
        } catch (IOException e10) {
            e10.toString();
            return null;
        }
    }

    @Override // androidx.documentfile.provider.a
    public boolean e() {
        w(this.f45310c);
        return this.f45310c.delete();
    }

    @Override // androidx.documentfile.provider.a
    public boolean f() {
        return this.f45310c.exists();
    }

    @Override // androidx.documentfile.provider.a
    public String k() {
        return this.f45310c.getName();
    }

    @Override // androidx.documentfile.provider.a
    @q0
    public String m() {
        if (this.f45310c.isDirectory()) {
            return null;
        }
        return x(this.f45310c.getName());
    }

    @Override // androidx.documentfile.provider.a
    public Uri n() {
        return Uri.fromFile(this.f45310c);
    }

    @Override // androidx.documentfile.provider.a
    public boolean o() {
        return this.f45310c.isDirectory();
    }

    @Override // androidx.documentfile.provider.a
    public boolean q() {
        return this.f45310c.isFile();
    }

    @Override // androidx.documentfile.provider.a
    public boolean r() {
        return false;
    }

    @Override // androidx.documentfile.provider.a
    public long s() {
        return this.f45310c.lastModified();
    }

    @Override // androidx.documentfile.provider.a
    public long t() {
        return this.f45310c.length();
    }

    @Override // androidx.documentfile.provider.a
    public a[] u() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = this.f45310c.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                arrayList.add(new c(this, file));
            }
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    @Override // androidx.documentfile.provider.a
    public boolean v(String str) {
        File file = new File(this.f45310c.getParentFile(), str);
        if (!this.f45310c.renameTo(file)) {
            return false;
        }
        this.f45310c = file;
        return true;
    }
}