package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.camera2.internal.q2;
import androidx.media3.common.util.q1;
import androidx.media3.exoplayer.audio.t0;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: MultiDexExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
final class c implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f58620l = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f58627s = 16384;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f58628t = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f58630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f58631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f58632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RandomAccessFile f58633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FileChannel f58634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileLock f58635f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f58624p = "dex.number";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f58625q = "dex.crc.";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f58626r = "dex.time.";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f58629u = "MultiDex.lock";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f58615g = "MultiDex";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f58616h = "classes";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f58617i = ".dex";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f58618j = ".classes";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f58619k = ".zip";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f58621m = "multidex.version";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f58622n = "timestamp";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f58623o = "crc";

    /* JADX INFO: compiled from: MultiDexExtractor.java */
    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* JADX INFO: compiled from: MultiDexExtractor.java */
    private static class b extends File {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f58637a;

        public b(File file, String str) {
            super(file, str);
            this.f58637a = -1L;
        }
    }

    c(File file, File file2) throws Throwable {
        file.getPath();
        file2.getPath();
        this.f58630a = file;
        this.f58632c = file2;
        this.f58631b = f(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.f58633d = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.f58634e = channel;
            try {
                file3.getPath();
                this.f58635f = channel.lock();
                file3.getPath();
            } catch (IOException e10) {
                e = e10;
                b(this.f58634e);
                throw e;
            } catch (Error e11) {
                e = e11;
                b(this.f58634e);
                throw e;
            } catch (RuntimeException e12) {
                e = e12;
                b(this.f58634e);
                throw e;
            }
        } catch (IOException e13) {
            e = e13;
            b(this.f58633d);
            throw e;
        } catch (Error e14) {
            e = e14;
            b(this.f58633d);
            throw e;
        } catch (RuntimeException e15) {
            e = e15;
            b(this.f58633d);
            throw e;
        }
    }

    private void a() {
        File[] fileArrListFiles = this.f58632c.listFiles(new a());
        if (fileArrListFiles == null) {
            this.f58632c.getPath();
            return;
        }
        for (File file : fileArrListFiles) {
            file.getPath();
            file.length();
            if (file.delete()) {
                file.getPath();
            } else {
                file.getPath();
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private static void c(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile(q2.a("tmp-", str), ".zip", file.getParentFile());
        fileCreateTempFile.getPath();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i10 = inputStream.read(bArr); i10 != -1; i10 = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i10);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                file.getPath();
                if (fileCreateTempFile.renameTo(file)) {
                    b(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences d(Context context) {
        return context.getSharedPreferences("multidex.version", 4);
    }

    private static long e(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long f(File file) throws IOException {
        long jC = e.c(file);
        return jC == -1 ? jC - 1 : jC;
    }

    private static boolean g(Context context, File file, long j10, String str) {
        SharedPreferences sharedPreferencesD = d(context);
        if (sharedPreferencesD.getLong(str + "timestamp", -1L) != e(file)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("crc");
        return sharedPreferencesD.getLong(sb2.toString(), -1L) != j10;
    }

    private List<b> i(Context context, String str) throws IOException {
        String str2 = this.f58630a.getName() + ".classes";
        SharedPreferences sharedPreferencesD = d(context);
        int i10 = sharedPreferencesD.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i10 + (-1));
        int i11 = 2;
        while (i11 <= i10) {
            b bVar = new b(this.f58632c, str2 + i11 + ".zip");
            if (!bVar.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + bVar.getPath() + "'");
            }
            bVar.f58637a = f(bVar);
            long j10 = sharedPreferencesD.getLong(str + "dex.crc." + i11, -1L);
            long j11 = sharedPreferencesD.getLong(str + "dex.time." + i11, -1L);
            long jLastModified = bVar.lastModified();
            if (j11 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesD;
                if (j10 == bVar.f58637a) {
                    arrayList.add(bVar);
                    i11++;
                    sharedPreferencesD = sharedPreferences;
                    str2 = str3;
                }
            }
            StringBuilder sb2 = new StringBuilder("Invalid extracted dex: ");
            sb2.append(bVar);
            sb2.append(" (key \"");
            sb2.append(str);
            sb2.append("\"), expected modification time: ");
            sb2.append(j11);
            t0.a(sb2, ", modification time: ", jLastModified, ", expected crc: ");
            sb2.append(j10);
            sb2.append(", file crc: ");
            sb2.append(bVar.f58637a);
            throw new IOException(sb2.toString());
        }
        return arrayList;
    }

    private List<b> k() throws IOException {
        String str = this.f58630a.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f58630a);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i10 = 2;
            while (entry != null) {
                b bVar = new b(this.f58632c, str + i10 + ".zip");
                arrayList.add(bVar);
                bVar.toString();
                int i11 = 0;
                boolean z10 = false;
                while (i11 < 3 && !z10) {
                    i11++;
                    c(zipFile, entry, bVar, str);
                    try {
                        bVar.f58637a = f(bVar);
                        z10 = true;
                    } catch (IOException unused) {
                        bVar.getAbsolutePath();
                        z10 = false;
                    }
                    bVar.getAbsolutePath();
                    bVar.length();
                    if (!z10) {
                        bVar.delete();
                        if (bVar.exists()) {
                            bVar.getPath();
                        }
                    }
                }
                if (!z10) {
                    throw new IOException("Could not create zip file " + bVar.getAbsolutePath() + " for secondary dex (" + i10 + ")");
                }
                i10++;
                entry = zipFile.getEntry("classes" + i10 + ".dex");
            }
            return arrayList;
        } finally {
            try {
                zipFile.close();
            } catch (IOException unused2) {
            }
        }
    }

    private static void o(Context context, String str, long j10, long j11, List<b> list) {
        SharedPreferences.Editor editorEdit = d(context).edit();
        editorEdit.putLong(str + "timestamp", j10);
        editorEdit.putLong(android.support.v4.media.c.a(new StringBuilder(), str, "crc"), j11);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        int i10 = 2;
        for (b bVar : list) {
            editorEdit.putLong(str + "dex.crc." + i10, bVar.f58637a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            editorEdit.putLong(q1.a(sb2, "dex.time.", i10), bVar.lastModified());
            i10++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f58635f.release();
        this.f58634e.close();
        this.f58633d.close();
    }

    List<? extends File> h(Context context, String str, boolean z10) throws IOException {
        List<b> listK;
        List<b> listI;
        this.f58630a.getPath();
        if (!this.f58635f.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z10 && !g(context, this.f58630a, this.f58631b, str)) {
            try {
                listI = i(context, str);
            } catch (IOException unused) {
                listK = k();
                o(context, str, e(this.f58630a), this.f58631b, listK);
                listI = listK;
            }
            listI.size();
            return listI;
        }
        listK = k();
        o(context, str, e(this.f58630a), this.f58631b, listK);
        listI = listK;
        listI.size();
        return listI;
    }
}