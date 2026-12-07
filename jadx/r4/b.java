package r4;

import android.media.MediaDataSource;
import androidx.annotation.x0;
import coil3.decode.h;
import coil3.decode.u;
import coil3.decode.x;
import coil3.fetch.i;
import coil3.fetch.j;
import coil3.fetch.o;
import coil3.request.p;
import coil3.t;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okio.c1;
import okio.f1;
import okio.m0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MediaDataSourceFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003\t\f\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lr4/b;", "Lcoil3/fetch/j;", "Landroid/media/MediaDataSource;", "data", "Lcoil3/request/p;", "options", "<init>", "(Landroid/media/MediaDataSource;Lcoil3/request/p;)V", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/media/MediaDataSource;", "b", "Lcoil3/request/p;", "c", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(23)
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final MediaDataSource f118265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final p f118266b;

    /* JADX INFO: compiled from: MediaDataSourceFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lr4/b$a;", "Lcoil3/fetch/j$a;", "Landroid/media/MediaDataSource;", "<init>", "()V", "data", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Landroid/media/MediaDataSource;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<MediaDataSource> {
        @Override // coil3.fetch.j.a
        public j a(MediaDataSource mediaDataSource, p pVar, t tVar) {
            return new b(mediaDataSource, pVar);
        }

        @l
        public j b(@l MediaDataSource mediaDataSource, @l p pVar, @l t tVar) {
            return new b(mediaDataSource, pVar);
        }
    }

    /* JADX INFO: renamed from: r4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaDataSourceFetcher.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lr4/b$b;", "Lokio/c1;", "Landroid/media/MediaDataSource;", "mediaDataSource", "<init>", "(Landroid/media/MediaDataSource;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "", "close", "()V", "a", "Landroid/media/MediaDataSource;", "b", "J", "size", "c", "position", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C1303b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final MediaDataSource f118267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f118268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f118269c;

        public C1303b(@l MediaDataSource mediaDataSource) {
            this.f118267a = mediaDataSource;
            this.f118268b = mediaDataSource.getSize();
        }

        @Override // okio.c1
        public long D4(@l okio.l lVar, long j10) throws IOException {
            long j11 = this.f118269c;
            long j12 = this.f118268b;
            if (j11 >= j12) {
                return -1L;
            }
            int iMin = (int) Math.min(j10, j12 - j11);
            byte[] bArr = new byte[iMin];
            int at = this.f118267a.readAt(this.f118269c, bArr, 0, iMin);
            long j13 = at;
            this.f118269c += j13;
            lVar.o0(bArr, 0, at);
            return j13;
        }

        @Override // okio.c1
        @l
        public f1 I() {
            return f1.f115747f;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f118267a.close();
        }
    }

    /* JADX INFO: compiled from: MediaDataSourceFetcher.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lr4/b$c;", "Lcoil3/decode/u$a;", "Landroid/media/MediaDataSource;", "mediaDataSource", "<init>", "(Landroid/media/MediaDataSource;)V", "a", "Landroid/media/MediaDataSource;", "()Landroid/media/MediaDataSource;", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @x0(23)
    public static final class c extends u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final MediaDataSource f118270a;

        public c(@l MediaDataSource mediaDataSource) {
            this.f118270a = mediaDataSource;
        }

        @l
        public final MediaDataSource a() {
            return this.f118270a;
        }
    }

    public b(@l MediaDataSource mediaDataSource, @l p pVar) {
        this.f118265a = mediaDataSource;
        this.f118266b = pVar;
    }

    @Override // coil3.fetch.j
    @m
    public Object a(@l Continuation<? super i> continuation) {
        return new o(new x(m0.e(new C1303b(this.f118265a)), this.f118266b.g(), new c(this.f118265a)), null, h.DISK);
    }
}