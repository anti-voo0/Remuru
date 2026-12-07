package r4;

import androidx.annotation.x0;
import androidx.compose.animation.core.z;
import coil3.l;
import coil3.m;
import coil3.request.f;
import coil3.request.p;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\b\u001a\u0019\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0004\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013\"\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001c\"\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001f\"\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011*\u00020 8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010!\"\u0015\u0010#\u001a\u00020\u0005*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\"\"\u0015\u0010#\u001a\u00020\u0005*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011*\u00020 8F¢\u0006\u0006\u001a\u0004\b&\u0010!\"\u0015\u0010)\u001a\u00020\u000b*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0015\u0010)\u001a\u00020\u000b*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011*\u00020 8F¢\u0006\u0006\u001a\u0004\b,\u0010!\"\u0015\u0010.\u001a\u00020\u0001*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001c\"\u0015\u0010.\u001a\u00020\u0001*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b/\u0010\u001f\"\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011*\u00020 8F¢\u0006\u0006\u001a\u0004\b0\u0010!¨\u00061"}, d2 = {"Lcoil3/request/f$a;", "", "frameIndex", "m", "(Lcoil3/request/f$a;I)Lcoil3/request/f$a;", "", "frameMillis", "o", "(Lcoil3/request/f$a;J)Lcoil3/request/f$a;", "frameMicros", "n", "", "framePercent", "q", "(Lcoil3/request/f$a;D)Lcoil3/request/f$a;", "option", "p", "Lcoil3/l$c;", "a", "Lcoil3/l$c;", "videoFrameIndexKey", "b", "videoFrameMicrosKey", "c", "videoFramePercentKey", "d", "videoFrameOptionKey", "Lcoil3/request/f;", "(Lcoil3/request/f;)I", "videoFrameIndex", "Lcoil3/request/p;", "(Lcoil3/request/p;)I", "Lcoil3/l$c$a;", "(Lcoil3/l$c$a;)Lcoil3/l$c;", "(Lcoil3/request/f;)J", "videoFrameMicros", "e", "(Lcoil3/request/p;)J", "f", "j", "(Lcoil3/request/f;)D", "videoFramePercent", "k", "(Lcoil3/request/p;)D", "l", "g", "videoFrameOption", "h", "i", "coil-video_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nimageRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageRequests.kt\ncoil3/video/ImageRequestsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final l.c<Integer> f118261a = new l.c<>(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<Long> f118262b = new l.c<>(-1L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l.c<Double> f118263c = new l.c<>(Double.valueOf(-1.0d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final l.c<Integer> f118264d = new l.c<>(2);

    @x0(28)
    public static final int a(@qd.l f fVar) {
        return ((Number) m.a(fVar, f118261a)).intValue();
    }

    @x0(28)
    public static final int b(@qd.l p pVar) {
        return ((Number) m.b(pVar, f118261a)).intValue();
    }

    @qd.l
    @x0(28)
    public static final l.c<Integer> c(@qd.l l.c.a aVar) {
        return f118261a;
    }

    public static final long d(@qd.l f fVar) {
        return ((Number) m.a(fVar, f118262b)).longValue();
    }

    public static final long e(@qd.l p pVar) {
        return ((Number) m.b(pVar, f118262b)).longValue();
    }

    @qd.l
    public static final l.c<Long> f(@qd.l l.c.a aVar) {
        return f118262b;
    }

    public static final int g(@qd.l f fVar) {
        return ((Number) m.a(fVar, f118264d)).intValue();
    }

    public static final int h(@qd.l p pVar) {
        return ((Number) m.b(pVar, f118264d)).intValue();
    }

    @qd.l
    public static final l.c<Integer> i(@qd.l l.c.a aVar) {
        return f118264d;
    }

    public static final double j(@qd.l f fVar) {
        return ((Number) m.a(fVar, f118263c)).doubleValue();
    }

    public static final double k(@qd.l p pVar) {
        return ((Number) m.b(pVar, f118263c)).doubleValue();
    }

    @qd.l
    public static final l.c<Double> l(@qd.l l.c.a aVar) {
        return f118263c;
    }

    @qd.l
    @x0(28)
    public static final f.a m(@qd.l f.a aVar, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("frameIndex must be >= 0.");
        }
        aVar.D("coil#videoFrameIndex", String.valueOf(i10));
        aVar.v().b(f118261a, Integer.valueOf(i10));
        return aVar;
    }

    @qd.l
    public static final f.a n(@qd.l f.a aVar, long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("frameMicros must be >= 0.");
        }
        aVar.D("coil#videoFrameMicros", String.valueOf(j10));
        aVar.v().b(f118262b, Long.valueOf(j10));
        return aVar;
    }

    @qd.l
    public static final f.a o(@qd.l f.a aVar, long j10) {
        n(aVar, ((long) 1000) * j10);
        return aVar;
    }

    @qd.l
    public static final f.a p(@qd.l f.a aVar, int i10) {
        if (i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException(z.a("Invalid video frame option: ", i10, '.').toString());
        }
        aVar.D("coil#videoFrameOption", String.valueOf(i10));
        aVar.v().b(f118264d, Integer.valueOf(i10));
        return aVar;
    }

    @qd.l
    public static final f.a q(@qd.l f.a aVar, double d10) {
        if (0.0d > d10 || d10 > 1.0d) {
            throw new IllegalArgumentException("framePercent must be in the range [0.0, 1.0].");
        }
        aVar.D("coil#videoFramePercent", String.valueOf(d10));
        aVar.v().b(f118263c, Double.valueOf(d10));
        return aVar;
    }
}