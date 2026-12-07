package ia;

import com.sand.airdroidkid.common.components.location.filter.j;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: KidLocationFilterCoordinator_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w
public final class e implements h<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.components.location.filter.c> f98576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<j> f98577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.components.location.filter.wifi.c> f98578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.components.location.filter.wifi.d> f98579d;

    private e(t<com.sand.airdroidkid.common.components.location.filter.c> locationFilterPipelineProvider, t<j> locationHistoryCacheProvider, t<com.sand.airdroidkid.common.components.location.filter.wifi.c> wifiBssidProvider, t<com.sand.airdroidkid.common.components.location.filter.wifi.d> wifiLocationHistoryProvider) {
        this.f98576a = locationFilterPipelineProvider;
        this.f98577b = locationHistoryCacheProvider;
        this.f98578c = wifiBssidProvider;
        this.f98579d = wifiLocationHistoryProvider;
    }

    public static e a(t<com.sand.airdroidkid.common.components.location.filter.c> locationFilterPipelineProvider, t<j> locationHistoryCacheProvider, t<com.sand.airdroidkid.common.components.location.filter.wifi.c> wifiBssidProvider, t<com.sand.airdroidkid.common.components.location.filter.wifi.d> wifiLocationHistoryProvider) {
        return new e(locationFilterPipelineProvider, locationHistoryCacheProvider, wifiBssidProvider, wifiLocationHistoryProvider);
    }

    public static d c(com.sand.airdroidkid.common.components.location.filter.c locationFilterPipeline, j locationHistoryCache, com.sand.airdroidkid.common.components.location.filter.wifi.c wifiBssidProvider, com.sand.airdroidkid.common.components.location.filter.wifi.d wifiLocationHistory) {
        return new d(locationFilterPipeline, locationHistoryCache, wifiBssidProvider, wifiLocationHistory);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return new d(this.f98576a.get(), this.f98577b.get(), this.f98578c.get(), this.f98579d.get());
    }
}