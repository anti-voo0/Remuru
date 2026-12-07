package da;

import com.sand.airdroidkids.components.driving.u;
import com.sand.airdroidkids.repository.m1;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: KidLocationEventPolicyResolver_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w
public final class b implements h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<m1> f96432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<u> f96433b;

    private b(t<m1> kidSosRepoProvider, t<u> tripDetectorProvider) {
        this.f96432a = kidSosRepoProvider;
        this.f96433b = tripDetectorProvider;
    }

    public static b a(t<m1> kidSosRepoProvider, t<u> tripDetectorProvider) {
        return new b(kidSosRepoProvider, tripDetectorProvider);
    }

    public static a c(m1 kidSosRepo, u tripDetector) {
        return new a(kidSosRepo, tripDetector);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return new a(this.f96432a.get(), this.f96433b.get());
    }
}