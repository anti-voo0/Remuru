package androidx.camera.core.imagecapture;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.u1;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: JpegBytes2Disk.java */
/* JADX INFO: loaded from: classes.dex */
class b0 implements androidx.camera.core.processing.a0<a, u1.m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4261a = "CameraX";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4262b = ".tmp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f4263c = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f4264d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f4265e = 0;

    /* JADX INFO: compiled from: JpegBytes2Disk.java */
    @r5.c
    static abstract class a {
        a() {
        }

        @androidx.annotation.o0
        static a c(@androidx.annotation.o0 androidx.camera.core.processing.b0<byte[]> b0Var, @androidx.annotation.o0 u1.l lVar) {
            return new d(b0Var, lVar);
        }

        @androidx.annotation.o0
        abstract u1.l a();

        @androidx.annotation.o0
        abstract androidx.camera.core.processing.b0<byte[]> b();
    }

    b0() {
    }

    private static Uri b(@androidx.annotation.o0 File file, @androidx.annotation.o0 File file2) throws ImageCaptureException {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new ImageCaptureException(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    private static Uri c(@androidx.annotation.o0 File file, @androidx.annotation.o0 u1.l lVar) throws Throwable {
        Uri uriInsert;
        ContentResolver contentResolverA = lVar.a();
        Objects.requireNonNull(contentResolverA);
        ContentValues contentValues = lVar.b() != null ? new ContentValues(lVar.b()) : new ContentValues();
        l(contentValues, 1);
        Uri uri = null;
        try {
            try {
                uriInsert = contentResolverA.insert(lVar.f(), contentValues);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e10) {
            e = e10;
        } catch (SecurityException e11) {
            e = e11;
        }
        try {
            if (uriInsert == null) {
                throw new ImageCaptureException(1, "Failed to insert a MediaStore URI.", null);
            }
            e(file, uriInsert, contentResolverA);
            n(uriInsert, contentResolverA, 0);
            return uriInsert;
        } catch (IOException e12) {
            e = e12;
            uri = uriInsert;
            throw new ImageCaptureException(1, "Failed to write to MediaStore URI: " + uri, e);
        } catch (SecurityException e13) {
            e = e13;
            uri = uriInsert;
            throw new ImageCaptureException(1, "Failed to write to MediaStore URI: " + uri, e);
        } catch (Throwable th2) {
            th = th2;
            uri = uriInsert;
            if (uri != null) {
                n(uri, contentResolverA, 0);
            }
            throw th;
        }
    }

    private static void d(@androidx.annotation.o0 File file, @androidx.annotation.o0 OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void e(@androidx.annotation.o0 File file, @androidx.annotation.o0 Uri uri, @androidx.annotation.o0 ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                d(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @androidx.annotation.o0
    private static File f(@androidx.annotation.o0 u1.l lVar) throws ImageCaptureException {
        try {
            File fileC = lVar.c();
            if (fileC == null) {
                return File.createTempFile("CameraX", ".tmp");
            }
            return new File(fileC.getParent(), "CameraX" + UUID.randomUUID().toString() + g(fileC));
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to create temp file.", e10);
        }
    }

    private static String g(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "";
    }

    private static boolean h(u1.l lVar) {
        return lVar.c() != null;
    }

    private static boolean i(u1.l lVar) {
        return (lVar.f() == null || lVar.a() == null || lVar.b() == null) ? false : true;
    }

    private static boolean j(u1.l lVar) {
        return lVar.e() != null;
    }

    @androidx.annotation.q0
    static Uri k(@androidx.annotation.o0 File file, @androidx.annotation.o0 u1.l lVar) throws ImageCaptureException {
        Uri uriB = null;
        try {
            try {
                if (i(lVar)) {
                    uriB = c(file, lVar);
                } else {
                    if (lVar.e() != null) {
                        OutputStream outputStreamE = lVar.e();
                        Objects.requireNonNull(outputStreamE);
                        d(file, outputStreamE);
                    } else {
                        if (lVar.c() != null) {
                            File fileC = lVar.c();
                            Objects.requireNonNull(fileC);
                            uriB = b(file, fileC);
                        }
                    }
                }
                file.delete();
                return uriB;
            } catch (IOException unused) {
                throw new ImageCaptureException(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
    }

    private static void l(@androidx.annotation.o0 ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    private static void m(@androidx.annotation.o0 File file, @androidx.annotation.o0 androidx.camera.core.impl.utils.j jVar, @androidx.annotation.o0 u1.l lVar, int i10) throws ImageCaptureException {
        try {
            androidx.camera.core.impl.utils.j jVarI = androidx.camera.core.impl.utils.j.i(file);
            jVar.h(jVarI);
            if (jVarI.w() == 0 && i10 != 0) {
                jVarI.F(i10);
            }
            u1.i iVarD = lVar.d();
            if (iVarD.b()) {
                jVarI.m();
            }
            if (iVarD.d()) {
                jVarI.n();
            }
            if (iVarD.a() != null) {
                jVarI.b(iVarD.a());
            }
            jVarI.G();
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to update Exif data", e10);
        }
    }

    private static void n(@androidx.annotation.o0 Uri uri, @androidx.annotation.o0 ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            l(contentValues, i10);
            contentResolver.update(uri, contentValues, null, null);
        }
    }

    private static void o(@androidx.annotation.o0 File file, @androidx.annotation.o0 byte[] bArr) throws ImageCaptureException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr, 0, new androidx.camera.core.internal.compat.workaround.c().b(bArr));
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to write to temp file", e10);
        }
    }

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public u1.m apply(@androidx.annotation.o0 a aVar) throws ImageCaptureException {
        androidx.camera.core.processing.b0<byte[]> b0VarB = aVar.b();
        u1.l lVarA = aVar.a();
        File fileF = f(lVarA);
        o(fileF, b0VarB.c());
        androidx.camera.core.impl.utils.j jVarD = b0VarB.d();
        Objects.requireNonNull(jVarD);
        m(fileF, jVarD, lVarA, b0VarB.f());
        return new u1.m(k(fileF, lVarA));
    }
}