package coil3.gif.internal;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.c1;
import okio.o;
import okio.y;
import qd.l;

/* JADX INFO: compiled from: FrameDelayRewritingSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcoil3/gif/internal/a;", "Lokio/y;", "Lokio/c1;", "delegate", "<init>", "(Lokio/c1;)V", "Lokio/o;", "bytes", "", "J0", "(Lokio/o;)J", "Lokio/l;", "sink", "byteCount", "c", "(Lokio/l;J)J", "", "request", "(J)Z", "D4", "b", "Lokio/l;", "buffer", "a", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final C0693a f69081c = new C0693a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final o f69082d = o.f115904d.i("0021F904");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f69083e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f69084f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f69085g = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final okio.l f69086b;

    /* JADX INFO: renamed from: coil3.gif.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrameDelayRewritingSource.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcoil3/gif/internal/a$a;", "", "<init>", "()V", "Lokio/o;", "FRAME_DELAY_START_MARKER", "Lokio/o;", "", "FRAME_DELAY_START_MARKER_SIZE_BYTES", "I", "MINIMUM_FRAME_DELAY", "DEFAULT_FRAME_DELAY", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class C0693a {
        private C0693a() {
        }

        public C0693a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@l c1 c1Var) {
        super(c1Var);
        this.f69086b = new okio.l();
    }

    private final long J0(o oVar) {
        long jU2 = -1;
        while (true) {
            jU2 = this.f69086b.U2(oVar.G(0), 1 + jU2, Long.MAX_VALUE);
            if (jU2 == -1 || (request(oVar.s()) && this.f69086b.Y0(jU2, oVar))) {
                break;
            }
        }
        return jU2;
    }

    private final long c(okio.l lVar, long j10) {
        long jD4 = this.f69086b.D4(lVar, j10);
        if (jD4 < 0) {
            return 0L;
        }
        return jD4;
    }

    private final boolean request(long j10) {
        if (this.f69086b.size() >= j10) {
            return true;
        }
        long size = j10 - this.f69086b.size();
        return super.D4(this.f69086b, size) == size;
    }

    @Override // okio.y, okio.c1
    public long D4(@l okio.l lVar, long j10) throws EOFException {
        request(j10);
        if (this.f69086b.size() == 0) {
            return j10 == 0 ? 0L : -1L;
        }
        long jC = 0;
        while (true) {
            long jJ0 = J0(f69082d);
            if (jJ0 == -1) {
                break;
            }
            jC += c(lVar, jJ0 + ((long) 4));
            if (request(5L) && this.f69086b.y(4L) == 0) {
                byte bY = this.f69086b.y(2L);
                UByte.h(bY);
                if ((((bY & 255) << 8) | (this.f69086b.y(1L) & 255)) < 2) {
                    lVar.p0(this.f69086b.y(0L));
                    lVar.p0(10);
                    lVar.p0(0);
                    this.f69086b.skip(3L);
                }
            }
        }
        if (jC < j10) {
            jC += c(lVar, j10 - jC);
        }
        if (jC == 0) {
            return -1L;
        }
        return jC;
    }
}