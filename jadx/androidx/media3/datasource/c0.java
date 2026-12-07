package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.media3.common.util.r1;
import com.google.common.collect.y9;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Set;

/* JADX INFO: compiled from: FileDescriptorDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class c0 extends d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<FileDescriptor> f49880m = y9.p();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FileDescriptor f49881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f49882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f49883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f49884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private FileInputStream f49885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f49886k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f49887l;

    public c0(FileDescriptor fileDescriptor, long j10, long j11) {
        super(false);
        fileDescriptor.getClass();
        this.f49881f = fileDescriptor;
        this.f49882g = j10;
        this.f49883h = j11;
    }

    private static void y(FileDescriptor fileDescriptor, long j10) throws DataSourceException {
        try {
            Os.lseek(fileDescriptor, j10, OsConstants.SEEK_SET);
        } catch (ErrnoException e10) {
            throw new DataSourceException(e10, 2000);
        }
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws DataSourceException {
        try {
            this.f49884i = vVar.f50129a;
            w(vVar);
            if (!f49880m.add(this.f49881f)) {
                throw new DataSourceException(new IllegalStateException("Attempted to re-use an already in-use file descriptor"), -2);
            }
            long j10 = this.f49883h;
            if (j10 != -1 && vVar.f50135g > j10) {
                throw new DataSourceException(2008);
            }
            y(this.f49881f, this.f49882g + vVar.f50135g);
            FileInputStream fileInputStream = new FileInputStream(this.f49881f);
            this.f49885j = fileInputStream;
            long j11 = this.f49883h;
            if (j11 == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f49886k = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f49886k = jPosition;
                    if (jPosition < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            } else {
                long j12 = j11 - vVar.f50135g;
                this.f49886k = j12;
                if (j12 < 0) {
                    throw new DataSourceException(2008);
                }
            }
            long jMin = vVar.f50136h;
            if (jMin != -1) {
                long j13 = this.f49886k;
                if (j13 != -1) {
                    jMin = Math.min(j13, jMin);
                }
                this.f49886k = jMin;
            }
            this.f49887l = true;
            x(vVar);
            long j14 = vVar.f50136h;
            return j14 != -1 ? j14 : this.f49886k;
        } catch (DataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            throw new DataSourceException(e11, e11 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.datasource.o
    public void close() throws DataSourceException {
        this.f49884i = null;
        f49880m.remove(this.f49881f);
        try {
            try {
                FileInputStream fileInputStream = this.f49885j;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (IOException e10) {
                throw new DataSourceException(e10, 2000);
            }
        } finally {
            this.f49885j = null;
            if (this.f49887l) {
                this.f49887l = false;
                v();
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f49884i;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws DataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f49886k;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            i11 = (int) Math.min(j10, i11);
        }
        try {
            FileInputStream fileInputStream = this.f49885j;
            r1.o(fileInputStream);
            int i12 = fileInputStream.read(bArr, i10, i11);
            if (i12 == -1) {
                return -1;
            }
            long j11 = this.f49886k;
            if (j11 != -1) {
                this.f49886k = j11 - ((long) i12);
            }
            u(i12);
            return i12;
        } catch (IOException e10) {
            throw new DataSourceException(e10, 2000);
        }
    }
}