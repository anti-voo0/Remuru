package androidx.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.r1;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class ContentDataSource extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ContentResolver f49781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f49782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private AssetFileDescriptor f49783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private FileInputStream f49784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f49785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f49786k;

    public static class ContentDataSourceException extends DataSourceException {
        @Deprecated
        public ContentDataSourceException(IOException iOException) {
            super(iOException, 2000);
        }

        public ContentDataSourceException(@androidx.annotation.q0 IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f49781f = context.getContentResolver();
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws ContentDataSourceException {
        int i10;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            try {
                Uri uriNormalizeScheme = vVar.f50129a.normalizeScheme();
                this.f49782g = uriNormalizeScheme;
                w(vVar);
                if (Objects.equals(uriNormalizeScheme.getScheme(), "content")) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = this.f49781f.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = this.f49781f.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f49783h = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    i10 = 2000;
                    try {
                        throw new ContentDataSourceException((Throwable) new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
                    } catch (IOException e10) {
                        e = e10;
                        throw new ContentDataSourceException((Throwable) e, e instanceof FileNotFoundException ? 2005 : i10);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f49784i = fileInputStream;
                if (length != -1 && vVar.f50135g > length) {
                    throw new ContentDataSourceException((Throwable) null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long jSkip = fileInputStream.skip(vVar.f50135g + startOffset) - startOffset;
                if (jSkip != vVar.f50135g) {
                    throw new ContentDataSourceException((Throwable) null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f49785j = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f49785j = jPosition;
                        if (jPosition < 0) {
                            throw new ContentDataSourceException((Throwable) null, 2008);
                        }
                    }
                } else {
                    long j10 = length - jSkip;
                    this.f49785j = j10;
                    if (j10 < 0) {
                        throw new ContentDataSourceException((Throwable) null, 2008);
                    }
                }
                long jMin = vVar.f50136h;
                if (jMin != -1) {
                    long j11 = this.f49785j;
                    if (j11 != -1) {
                        jMin = Math.min(j11, jMin);
                    }
                    this.f49785j = jMin;
                }
                this.f49786k = true;
                x(vVar);
                long j12 = vVar.f50136h;
                return j12 != -1 ? j12 : this.f49785j;
            } catch (ContentDataSourceException e11) {
                throw e11;
            }
        } catch (IOException e12) {
            e = e12;
            i10 = 2000;
        }
    }

    @Override // androidx.media3.datasource.o
    public void close() throws ContentDataSourceException {
        this.f49782g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f49784i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f49784i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f49783h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new ContentDataSourceException((Throwable) e10, 2000);
                    }
                } finally {
                    this.f49783h = null;
                    if (this.f49786k) {
                        this.f49786k = false;
                        v();
                    }
                }
            } catch (IOException e11) {
                throw new ContentDataSourceException((Throwable) e11, 2000);
            }
        } catch (Throwable th) {
            this.f49784i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f49783h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f49783h = null;
                    if (this.f49786k) {
                        this.f49786k = false;
                        v();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new ContentDataSourceException((Throwable) e12, 2000);
                }
            } finally {
                this.f49783h = null;
                if (this.f49786k) {
                    this.f49786k = false;
                    v();
                }
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f49782g;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws ContentDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f49785j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new ContentDataSourceException((Throwable) e10, 2000);
            }
        }
        FileInputStream fileInputStream = this.f49784i;
        r1.o(fileInputStream);
        int i12 = fileInputStream.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.f49785j;
        if (j11 != -1) {
            this.f49785j = j11 - ((long) i12);
        }
        u(i12);
        return i12;
    }
}