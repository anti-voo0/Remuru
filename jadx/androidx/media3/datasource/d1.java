package androidx.media3.datasource;

import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: MediaDataSourceAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class d1 extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MediaDataSource f50056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f50057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f50058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f50059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f50060j;

    public d1(MediaDataSource mediaDataSource, boolean z10) {
        super(z10);
        this.f50056f = mediaDataSource;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        this.f50057g = vVar.f50129a;
        this.f50058h = vVar.f50135g;
        w(vVar);
        if (this.f50056f.getSize() != -1 && this.f50058h > this.f50056f.getSize()) {
            throw new DataSourceException(2008);
        }
        if (this.f50056f.getSize() == -1) {
            this.f50059i = -1L;
        } else {
            this.f50059i = this.f50056f.getSize() - this.f50058h;
        }
        long jMin = vVar.f50136h;
        if (jMin != -1) {
            long j10 = this.f50059i;
            if (j10 != -1) {
                jMin = Math.min(j10, jMin);
            }
            this.f50059i = jMin;
        }
        this.f50060j = true;
        x(vVar);
        long j11 = vVar.f50136h;
        return j11 != -1 ? j11 : this.f50059i;
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        this.f50057g = null;
        if (this.f50060j) {
            this.f50060j = false;
            v();
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f50057g;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws DataSourceException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f50059i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            i11 = (int) Math.min(j10, i11);
        }
        try {
            int at = this.f50056f.readAt(this.f50058h, bArr, i10, i11);
            if (at == -1) {
                return -1;
            }
            long j11 = at;
            this.f50058h += j11;
            long j12 = this.f50059i;
            if (j12 != -1) {
                this.f50059i = j12 - j11;
            }
            u(at);
            return at;
        } catch (IOException e10) {
            throw new DataSourceException(e10, 2000);
        }
    }
}