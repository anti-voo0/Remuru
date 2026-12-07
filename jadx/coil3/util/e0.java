package coil3.util;

import java.util.List;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ServiceLoaderComponentRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR1\u0010\u0013\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u000e*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00040\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R)\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\t0\t0\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcoil3/util/e0;", "", "<init>", "()V", "Lcoil3/util/l;", "fetcher", "", "h", "(Lcoil3/util/l;)V", "Lcoil3/util/j;", "decoder", "g", "(Lcoil3/util/j;)V", "", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "f", "()Ljava/util/List;", "fetchers", "c", "e", "decoders", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@j4.c
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final e0 f69622a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Lazy f69623b = LazyKt.c(new c0());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Lazy f69624c = LazyKt.c(new d0());

    private e0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c() {
        return e.c(SequencesKt.I3(SequencesKt.j(ServiceLoader.load(j.class, j.class.getClassLoader()).iterator())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d() {
        return e.c(SequencesKt.I3(SequencesKt.j(ServiceLoader.load(l.class, l.class.getClassLoader()).iterator())));
    }

    @qd.l
    public final List<j> e() {
        return (List) f69624c.getValue();
    }

    @qd.l
    public final List<l<?>> f() {
        return (List) f69623b.getValue();
    }

    public final void g(@qd.l j jVar) {
        throw new UnsupportedOperationException();
    }

    public final void h(@qd.l l<?> lVar) {
        throw new UnsupportedOperationException();
    }
}