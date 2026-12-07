package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.common.util.r1;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class AssetDataSource extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AssetManager f49776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f49777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private InputStream f49778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f49779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f49780j;

    public static final class AssetDataSourceException extends DataSourceException {
        @Deprecated
        public AssetDataSourceException(IOException iOException) {
            super(iOException, 2000);
        }

        public AssetDataSourceException(@androidx.annotation.q0 Throwable th, int i10) {
            super(th, i10);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f49776f = context.getAssets();
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws AssetDataSourceException {
        try {
            Uri uri = vVar.f50129a;
            this.f49777g = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            w(vVar);
            InputStream inputStreamOpen = this.f49776f.open(path, 1);
            this.f49778h = inputStreamOpen;
            if (inputStreamOpen.skip(vVar.f50135g) < vVar.f50135g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j10 = vVar.f50136h;
            if (j10 != -1) {
                this.f49779i = j10;
            } else {
                long jAvailable = this.f49778h.available();
                this.f49779i = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f49779i = -1L;
                }
            }
            this.f49780j = true;
            x(vVar);
            return this.f49779i;
        } catch (AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AssetDataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.datasource.o
    public void close() throws AssetDataSourceException {
        this.f49777g = null;
        try {
            try {
                InputStream inputStream = this.f49778h;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        } finally {
            this.f49778h = null;
            if (this.f49780j) {
                this.f49780j = false;
                v();
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f49777g;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws AssetDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f49779i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new AssetDataSourceException(e10, 2000);
            }
        }
        InputStream inputStream = this.f49778h;
        r1.o(inputStream);
        int i12 = inputStream.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f49779i;
        if (j11 != -1) {
            this.f49779i = j11 - ((long) i12);
        }
        u(i12);
        return i12;
    }
}