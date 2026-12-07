package coil3;

import coil3.l;
import coil3.t;
import coil3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: imageLoaders.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n\"\u0018\u0010\u0010\u001a\u00020\u0001*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0013\u001a\u00020\u0005*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcoil3/t$a;", "", "maxParallelism", "b", "(Lcoil3/t$a;I)Lcoil3/t$a;", "Lcoil3/decode/q;", "strategy", "a", "(Lcoil3/t$a;Lcoil3/decode/q;)Lcoil3/t$a;", "Lcoil3/l$c;", "Lcoil3/l$c;", "bitmapFactoryMaxParallelismKey", "bitmapFactoryExifOrientationStrategyKey", "Lcoil3/z$a;", "d", "(Lcoil3/z$a;)I", "bitmapFactoryMaxParallelism", "c", "(Lcoil3/z$a;)Lcoil3/decode/q;", "bitmapFactoryExifOrientationStrategy", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nimageLoaders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageLoaders.android.kt\ncoil3/ImageLoaders_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l.c<Integer> f69672a = new l.c<>(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<coil3.decode.q> f69673b = new l.c<>(coil3.decode.q.f68929c);

    @qd.l
    public static final t.a a(@qd.l t.a aVar, @qd.l coil3.decode.q qVar) {
        aVar.B().b(f69673b, qVar);
        return aVar;
    }

    @qd.l
    public static final t.a b(@qd.l t.a aVar, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxParallelism must be > 0.");
        }
        aVar.B().b(f69672a, Integer.valueOf(i10));
        return aVar;
    }

    @qd.l
    public static final coil3.decode.q c(@qd.l z.a aVar) {
        return (coil3.decode.q) m.c(aVar.l().f(), f69673b);
    }

    public static final int d(@qd.l z.a aVar) {
        return ((Number) m.c(aVar.l().f(), f69672a)).intValue();
    }
}