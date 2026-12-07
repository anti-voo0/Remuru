package s4;

import android.media.MediaDataSource;
import androidx.annotation.x0;
import java.io.IOException;
import kotlin.Metadata;
import okio.t;
import qd.l;

/* JADX INFO: compiled from: FileHandleMediaDataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ls4/a;", "Landroid/media/MediaDataSource;", "Lokio/t;", "handle", "<init>", "(Lokio/t;)V", "", "position", "", "buffer", "", "offset", "size", "readAt", "(J[BII)I", "getSize", "()J", "", "close", "()V", "a", "Lokio/t;", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(23)
public final class a extends MediaDataSource implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final t f118532a;

    public a(@l t tVar) {
        this.f118532a = tVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f118532a.close();
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.f118532a.size();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j10, @l byte[] bArr, int i10, int i11) {
        return this.f118532a.x(j10, bArr, i10, i11);
    }
}