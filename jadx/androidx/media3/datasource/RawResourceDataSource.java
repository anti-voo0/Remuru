package androidx.media3.datasource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.o1;
import androidx.media3.common.util.r1;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class RawResourceDataSource extends d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public static final String f49849l = "rawresource";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f49850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private v f49851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private AssetFileDescriptor f49852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private InputStream f49853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f49854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f49855k;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        @Deprecated
        public RawResourceDataSourceException(Throwable th) {
            super(th, 2000);
        }

        public RawResourceDataSourceException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, int i10) {
            super(str, th, i10);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f49850f = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    private static AssetFileDescriptor y(Context context, v vVar) throws RawResourceDataSourceException {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = vVar.f50129a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new RawResourceDataSourceException("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = z(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e10, 2005);
                }
            }
            if (path.matches("\\d+")) {
                identifier = z(path);
            } else {
                identifier = resourcesForApplication.getIdentifier(androidx.camera.core.impl.utils.i.a(packageName, ":", path), "raw", null);
                if (identifier == 0) {
                    throw new RawResourceDataSourceException("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new RawResourceDataSourceException(o1.a("Resource is compressed: ", uriNormalizeScheme), null, 2000);
        } catch (Resources.NotFoundException e11) {
            throw new RawResourceDataSourceException(null, e11, 2005);
        }
    }

    private static int z(String str) throws RawResourceDataSourceException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws RawResourceDataSourceException {
        this.f49851g = vVar;
        w(vVar);
        AssetFileDescriptor assetFileDescriptorY = y(this.f49850f, vVar);
        this.f49852h = assetFileDescriptorY;
        long length = assetFileDescriptorY.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f49852h.getFileDescriptor());
        this.f49853i = fileInputStream;
        if (length != -1) {
            try {
                if (vVar.f50135g > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, 2000);
            }
        }
        long startOffset = this.f49852h.getStartOffset();
        long jSkip = fileInputStream.skip(vVar.f50135g + startOffset) - startOffset;
        if (jSkip != vVar.f50135g) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f49854j = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f49854j = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j10 = length - jSkip;
            this.f49854j = j10;
            if (j10 < 0) {
                throw new DataSourceException(2008);
            }
        }
        long jMin = vVar.f50136h;
        if (jMin != -1) {
            long j11 = this.f49854j;
            if (j11 != -1) {
                jMin = Math.min(j11, jMin);
            }
            this.f49854j = jMin;
        }
        this.f49855k = true;
        x(vVar);
        long j12 = vVar.f50136h;
        return j12 != -1 ? j12 : this.f49854j;
    }

    @Override // androidx.media3.datasource.o
    public void close() throws RawResourceDataSourceException {
        this.f49851g = null;
        try {
            try {
                InputStream inputStream = this.f49853i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f49853i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f49852h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new RawResourceDataSourceException(null, e10, 2000);
                    }
                } finally {
                    this.f49852h = null;
                    if (this.f49855k) {
                        this.f49855k = false;
                        v();
                    }
                }
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(null, e11, 2000);
            }
        } catch (Throwable th) {
            this.f49853i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f49852h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f49852h = null;
                    if (this.f49855k) {
                        this.f49855k = false;
                        v();
                    }
                    throw th;
                } catch (IOException e12) {
                    throw new RawResourceDataSourceException(null, e12, 2000);
                }
            } finally {
                this.f49852h = null;
                if (this.f49855k) {
                    this.f49855k = false;
                    v();
                }
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        v vVar = this.f49851g;
        if (vVar != null) {
            return vVar.f50129a;
        }
        return null;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws RawResourceDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f49854j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new RawResourceDataSourceException(null, e10, 2000);
            }
        }
        InputStream inputStream = this.f49853i;
        r1.o(inputStream);
        int i12 = inputStream.read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.f49854j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.f49854j;
        if (j11 != -1) {
            this.f49854j = j11 - ((long) i12);
        }
        u(i12);
        return i12;
    }
}