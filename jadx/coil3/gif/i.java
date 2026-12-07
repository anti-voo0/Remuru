package coil3.gif;

import kotlin.Metadata;
import okio.o;

/* JADX INFO: compiled from: decodeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0005\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b\"\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b\"\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b\"\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b\"\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcoil3/decode/j;", "Lokio/n;", "source", "", "c", "(Lcoil3/decode/j;Lokio/n;)Z", "e", "b", "d", "a", "Lokio/o;", "Lokio/o;", "GIF_HEADER_87A", "GIF_HEADER_89A", "WEBP_HEADER_RIFF", "WEBP_HEADER_WEBP", "WEBP_HEADER_VPX8", "f", "HEIF_HEADER_FTYP", "g", "HEIF_HEADER_MSF1", "h", "HEIF_HEADER_HEVC", "i", "HEIF_HEADER_HEVX", "coil-gif_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final okio.o f69072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final okio.o f69073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final okio.o f69074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final okio.o f69075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final okio.o f69076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final okio.o f69077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final okio.o f69078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final okio.o f69079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final okio.o f69080i;

    static {
        o.a aVar = okio.o.f115904d;
        f69072a = aVar.l("GIF87a");
        f69073b = aVar.l("GIF89a");
        f69074c = aVar.l("RIFF");
        f69075d = aVar.l("WEBP");
        f69076e = aVar.l("VP8X");
        f69077f = aVar.l("ftyp");
        f69078g = aVar.l("msf1");
        f69079h = aVar.l("hevc");
        f69080i = aVar.l("hevx");
    }

    public static final boolean a(@qd.l coil3.decode.j jVar, @qd.l okio.n nVar) {
        if (d(jVar, nVar)) {
            return nVar.Y0(8L, f69078g) || nVar.Y0(8L, f69079h) || nVar.Y0(8L, f69080i);
        }
        return false;
    }

    public static final boolean b(@qd.l coil3.decode.j jVar, @qd.l okio.n nVar) {
        return e(jVar, nVar) && nVar.Y0(12L, f69076e) && nVar.request(21L) && ((byte) (nVar.getBuffer().y(20L) & 2)) > 0;
    }

    public static final boolean c(@qd.l coil3.decode.j jVar, @qd.l okio.n nVar) {
        return nVar.Y0(0L, f69073b) || nVar.Y0(0L, f69072a);
    }

    public static final boolean d(@qd.l coil3.decode.j jVar, @qd.l okio.n nVar) {
        return nVar.Y0(4L, f69077f);
    }

    public static final boolean e(@qd.l coil3.decode.j jVar, @qd.l okio.n nVar) {
        return nVar.Y0(0L, f69074c) && nVar.Y0(8L, f69075d);
    }
}