package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import androidx.annotation.m1;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.common.k;
import com.google.firebase.crashlytics.internal.j;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FileStore.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f89203h = ".com.google.firebase.crashlytics.files.v1";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89204i = ".com.google.firebase.crashlytics.files.v2";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f89205j = ".crashlytics.v3";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f89206k = "open-sessions";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f89207l = "native";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f89208m = "reports";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f89209n = "priority-reports";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f89210o = "native-reports";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f89211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f89212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f89213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f89214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f89215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f89216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f89217g;

    public g(Context context) {
        String str;
        String strD = j.f88669a.g(context).d();
        this.f89211a = strD;
        File filesDir = context.getFilesDir();
        this.f89212b = filesDir;
        if (y()) {
            str = ".crashlytics.v3" + File.separator + x(strD);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(filesDir, str);
        t(file);
        this.f89213c = file;
        File file2 = new File(file, "open-sessions");
        t(file2);
        this.f89214d = file2;
        File file3 = new File(file, "reports");
        t(file3);
        this.f89215e = file3;
        File file4 = new File(file, "priority-reports");
        t(file4);
        this.f89216f = file4;
        File file5 = new File(file, "native-reports");
        t(file5);
        this.f89217g = file5;
    }

    private void b(String str) {
        File file = new File(this.f89212b, str);
        if (file.exists() && v(file)) {
            com.google.firebase.crashlytics.internal.g.f().b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private void c(final String str) {
        String[] list;
        if (!this.f89212b.exists() || (list = this.f89212b.list(new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.persistence.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            b(str2);
        }
    }

    private File q(String str) {
        File file = new File(this.f89214d, str);
        file.mkdirs();
        return file;
    }

    private static synchronized File t(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                com.google.firebase.crashlytics.internal.g.f().b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                com.google.firebase.crashlytics.internal.g.f().d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static File u(File file) {
        file.mkdirs();
        return file;
    }

    static boolean v(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                v(file2);
            }
        }
        return file.delete();
    }

    private static <T> List<T> w(@q0 T[] tArr) {
        return tArr == null ? Collections.EMPTY_LIST : Arrays.asList(tArr);
    }

    @m1
    static String x(String str) {
        return str.length() > 40 ? k.C(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    private boolean y() {
        return !this.f89211a.isEmpty();
    }

    public void d() {
        b(".com.google.firebase.crashlytics");
        b(".com.google.firebase.crashlytics-ndk");
        if (y()) {
            b(".com.google.firebase.crashlytics.files.v1");
            c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    @m1
    public void e() {
        v(this.f89213c);
    }

    public boolean f(String str) {
        return v(new File(this.f89214d, str));
    }

    public List<String> g() {
        return w(this.f89214d.list());
    }

    public File h(String str) {
        return new File(this.f89213c, str);
    }

    public List<File> i(FilenameFilter filenameFilter) {
        return w(this.f89213c.listFiles(filenameFilter));
    }

    public File j(String str) {
        return new File(this.f89217g, str);
    }

    public List<File> k() {
        return w(this.f89217g.listFiles());
    }

    public File l(String str) {
        File file = new File(q(str), "native");
        file.mkdirs();
        return file;
    }

    public File m(String str) {
        return new File(this.f89216f, str);
    }

    public List<File> n() {
        return w(this.f89216f.listFiles());
    }

    public File o(String str) {
        return new File(this.f89215e, str);
    }

    public List<File> p() {
        return w(this.f89215e.listFiles());
    }

    public File r(String str, String str2) {
        return new File(q(str), str2);
    }

    public List<File> s(String str, FilenameFilter filenameFilter) {
        return w(q(str).listFiles(filenameFilter));
    }
}