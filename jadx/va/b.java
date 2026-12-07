package va;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import m8.b;

/* JADX INFO: compiled from: FileKitKat.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f119278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f119279b = MediaStore.Files.getContentUri("external");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f119280c = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f119281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f119282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f119274f = ".nomedia";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f119275g = "content://media/external/audio/albumart";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f119277i = "FileOperKitkat_Log";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f119276h = {"_id", "album_id", "media_type"};

    public b(Context context) {
        this.f119281d = context;
        this.f119282e = context.getContentResolver();
    }

    private File d(Context context) {
        try {
            return (File) Context.class.getMethod("getExternalFilesDir", String.class).invoke(context, null);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return null;
        }
    }

    private int f() throws Throwable {
        boolean z10;
        try {
            File fileH = h();
            String[] strArr = {fileH.getAbsolutePath()};
            ContentResolver contentResolver = this.f119282e;
            Uri uri = this.f119279b;
            String[] strArr2 = f119276h;
            Cursor cursorQuery = contentResolver.query(uri, strArr2, "_data=?", strArr, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (cursorQuery != null) {
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("_data", fileH.getAbsolutePath());
                contentValues.put("title", "{MediaWrite Workaround}");
                contentValues.put("_size", Long.valueOf(fileH.length()));
                contentValues.put("mime_type", "audio/mpeg");
                contentValues.put("is_music", Boolean.TRUE);
                this.f119282e.insert(this.f119279b, contentValues);
            }
            cursorQuery = this.f119282e.query(this.f119279b, strArr2, "_data=?", strArr, null);
            if (cursorQuery == null) {
                return 0;
            }
            if (!cursorQuery.moveToFirst()) {
                return 0;
            }
            int i10 = cursorQuery.getInt(0);
            int i11 = cursorQuery.getInt(1);
            int i12 = cursorQuery.getInt(2);
            cursorQuery.close();
            ContentValues contentValues2 = new ContentValues();
            if (i11 == 0) {
                contentValues2.put("album_id", (Integer) 13371337);
                z10 = true;
            } else {
                z10 = false;
            }
            if (i12 != 2) {
                contentValues2.put("media_type", (Integer) 2);
                z10 = true;
            }
            if (z10) {
                this.f119282e.update(this.f119279b, contentValues2, android.support.v4.media.a.a("_id=", i10), null);
            }
            cursorQuery = this.f119282e.query(this.f119279b, strArr2, "_data=?", strArr, null);
            if (cursorQuery == null) {
                return 0;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getInt(1);
                }
                return 0;
            } finally {
                cursorQuery.close();
            }
        } catch (IOException unused) {
            return 0;
        }
    }

    private File h() throws Throwable {
        InputStream inputStreamOpenRawResource;
        FileOutputStream fileOutputStream;
        File fileD = d(this.f119281d);
        if (fileD == null) {
            return null;
        }
        File file = new File(fileD, ".sdcardtmp");
        if (file.exists()) {
            return file;
        }
        try {
            inputStreamOpenRawResource = this.f119281d.getResources().openRawResource(b.m.f111793i);
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = inputStreamOpenRawResource.read(bArr);
                if (i10 == -1) {
                    try {
                        inputStreamOpenRawResource.close();
                        fileOutputStream.close();
                        return file;
                    } catch (IOException unused) {
                        return null;
                    }
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th3) {
            th = th3;
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused2) {
                    return null;
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                    return null;
                }
            }
            throw th;
        }
    }

    public boolean a(File file, a aVar) throws Throwable {
        a aVar2;
        try {
            FileInputStream fileInputStream = new FileInputStream(this.f119278a);
            File file2 = this.f119278a;
            this.f119278a = file;
            long length = file2.length();
            if (aVar != null && !aVar.f119272a) {
                aVar.d(file2.getName(), length);
            }
            if (!file.getParentFile().exists()) {
                i();
            }
            OutputStream outputStreamJ = j();
            byte[] bArr = new byte[602000];
            int i10 = 0;
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                outputStreamJ.write(bArr, 0, i11);
                int i12 = i10 + i11;
                if (aVar != null) {
                    aVar2 = aVar;
                    aVar2.a(file2.getName(), i12, length);
                    if (aVar2.f119272a) {
                        break;
                    }
                } else {
                    aVar2 = aVar;
                }
                aVar = aVar2;
                i10 = i12;
            }
            outputStreamJ.close();
            fileInputStream.close();
            return file2.length() == this.f119278a.length();
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
            return false;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean b() throws IOException {
        File file = this.f119278a;
        if (file == null) {
            return false;
        }
        file.getAbsolutePath();
        InputStream inputStreamOpenRawResource = this.f119281d.getResources().openRawResource(b.m.f111794j);
        OutputStream outputStreamJ = j();
        byte[] bArr = new byte[4096];
        while (true) {
            int i10 = inputStreamOpenRawResource.read(bArr);
            if (i10 == -1) {
                outputStreamJ.close();
                return this.f119278a.exists();
            }
            outputStreamJ.write(bArr, 0, i10);
        }
    }

    public boolean c() throws IOException {
        String[] list;
        if (this.f119279b == null) {
            throw new IOException("FileKitkatOper not supported by device");
        }
        if (!this.f119278a.exists()) {
            return true;
        }
        if (this.f119278a.isDirectory() && (list = this.f119278a.list()) != null && list.length > 0) {
            return false;
        }
        String[] strArr = {this.f119278a.getAbsolutePath()};
        this.f119282e.delete(this.f119279b, "_data=?", strArr);
        if (this.f119278a.exists()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", this.f119278a.getAbsolutePath());
            this.f119282e.insert(this.f119280c, contentValues);
            this.f119282e.delete(this.f119279b, "_data=?", strArr);
        }
        return !this.f119278a.exists();
    }

    public File e() {
        return this.f119278a;
    }

    public b g(File file) {
        this.f119278a = file;
        return this;
    }

    public boolean i() throws Throwable {
        if (this.f119278a.exists()) {
            return this.f119278a.isDirectory();
        }
        File file = new File(this.f119278a, ".AirdroidWriteTemp");
        int iF = f();
        if (iF == 0) {
            throw new IOException("Failed");
        }
        Uri uri = Uri.parse("content://media/external/audio/albumart/" + iF);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", file.getAbsolutePath());
        if (this.f119282e.update(uri, contentValues, null, null) == 0) {
            contentValues.put("album_id", Integer.valueOf(iF));
            this.f119282e.insert(Uri.parse("content://media/external/audio/albumart"), contentValues);
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f119282e.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            g(file).c();
            return this.f119278a.exists();
        } catch (Throwable th) {
            g(file).c();
            throw th;
        }
    }

    public OutputStream j() throws IOException {
        if (this.f119279b == null) {
            throw new IOException("FileOperKitkat not supported by device");
        }
        if (".nomedia".equals(this.f119278a.getName().trim())) {
            throw new IOException("FileOperKitkat can't create .nomedia file");
        }
        if (this.f119278a.exists() && this.f119278a.isDirectory()) {
            throw new IOException("File exists and is a directory.");
        }
        this.f119282e.delete(this.f119279b, "_data=?", new String[]{this.f119278a.getAbsolutePath()});
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.f119278a.getAbsolutePath());
        Uri uriInsert = this.f119282e.insert(this.f119279b, contentValues);
        if (uriInsert != null) {
            return this.f119282e.openOutputStream(uriInsert);
        }
        throw new IOException("Internal error.");
    }
}