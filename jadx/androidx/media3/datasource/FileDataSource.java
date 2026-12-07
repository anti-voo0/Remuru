package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.o;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class FileDataSource extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private RandomAccessFile f49789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f49790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f49791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f49792i;

    public static class FileDataSourceException extends DataSourceException {
        @Deprecated
        public FileDataSourceException(Exception exc) {
            super(exc, 2000);
        }

        @Deprecated
        public FileDataSourceException(String str, IOException iOException) {
            super(str, iOException, 2000);
        }

        public FileDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }

        public FileDataSourceException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public static final class a implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private m1 f49793a;

        @Override // androidx.media3.datasource.o.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileDataSource a() {
            FileDataSource fileDataSource = new FileDataSource(false);
            m1 m1Var = this.f49793a;
            if (m1Var != null) {
                fileDataSource.k(m1Var);
            }
            return fileDataSource;
        }

        @y5.a
        public a d(@androidx.annotation.q0 m1 m1Var) {
            this.f49793a = m1Var;
            return this;
        }
    }

    public FileDataSource() {
        super(false);
    }

    private static RandomAccessFile y(Uri uri) throws FileDataSourceException {
        try {
            String path = uri.getPath();
            path.getClass();
            return new RandomAccessFile(path, "r");
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e10, ((e10.getCause() instanceof ErrnoException) && ((ErrnoException) e10.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
        } catch (SecurityException e11) {
            throw new FileDataSourceException(e11, 2006);
        } catch (RuntimeException e12) {
            throw new FileDataSourceException(e12, 2000);
        }
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws FileDataSourceException {
        Uri uri = vVar.f50129a;
        this.f49790g = uri;
        w(vVar);
        RandomAccessFile randomAccessFileY = y(uri);
        this.f49789f = randomAccessFileY;
        try {
            randomAccessFileY.seek(vVar.f50135g);
            long length = vVar.f50136h;
            if (length == -1) {
                length = this.f49789f.length() - vVar.f50135g;
            }
            this.f49791h = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f49792i = true;
            x(vVar);
            return this.f49791h;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }

    @Override // androidx.media3.datasource.o
    public void close() throws FileDataSourceException {
        this.f49790g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f49789f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new FileDataSourceException(e10, 2000);
            }
        } finally {
            this.f49789f = null;
            if (this.f49792i) {
                this.f49792i = false;
                v();
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f49790g;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws FileDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f49791h == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f49789f;
            r1.o(randomAccessFile);
            int i12 = randomAccessFile.read(bArr, i10, (int) Math.min(this.f49791h, i11));
            if (i12 > 0) {
                this.f49791h -= (long) i12;
                u(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new FileDataSourceException(e10, 2000);
        }
    }
}