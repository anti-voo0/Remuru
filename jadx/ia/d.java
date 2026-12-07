package ia;

import android.location.Location;
import androidx.annotation.n1;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.base.t;
import com.sand.airdroidkid.common.components.location.filter.g;
import com.sand.airdroidkid.common.components.location.filter.h;
import com.sand.airdroidkid.common.components.location.filter.i;
import com.sand.airdroidkid.common.components.location.filter.j;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: KidLocationFilterCoordinator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,¨\u0006-"}, d2 = {"Lia/d;", "", "Lcom/sand/airdroidkid/common/components/location/filter/c;", "locationFilterPipeline", "Lcom/sand/airdroidkid/common/components/location/filter/j;", "locationHistoryCache", "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;", "wifiBssidProvider", "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;", "wifiLocationHistory", "<init>", "(Lcom/sand/airdroidkid/common/components/location/filter/c;Lcom/sand/airdroidkid/common/components/location/filter/j;Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;)V", "", "c", "()Ljava/lang/String;", "Lcom/sand/airdroidkid/common/components/location/filter/g;", "d", "()Lcom/sand/airdroidkid/common/components/location/filter/g;", "Landroid/location/Location;", "location", "Lcom/sand/airdroidkid/common/base/t$b;", "coordType", "Lcom/sand/airdroidkid/common/components/location/accuracy/l;", "providerType", "", "locationTimestampMillis", "bssid", "Lcom/sand/airdroidkid/common/components/location/filter/e;", "a", "(Landroid/location/Location;Lcom/sand/airdroidkid/common/base/t$b;Lcom/sand/airdroidkid/common/components/location/accuracy/l;JLjava/lang/String;)Lcom/sand/airdroidkid/common/components/location/filter/e;", "point", "Lcom/sand/airdroidkid/common/components/location/filter/i;", "scenario", "reference", "lastUploadedLocationTimeMillis", "Lcom/sand/airdroidkid/common/components/location/filter/h;", "b", "(Lcom/sand/airdroidkid/common/components/location/filter/e;Lcom/sand/airdroidkid/common/components/location/filter/i;Lcom/sand/airdroidkid/common/components/location/filter/g;J)Lcom/sand/airdroidkid/common/components/location/filter/h;", "", "e", "(Lcom/sand/airdroidkid/common/components/location/filter/e;)V", "Lcom/sand/airdroidkid/common/components/location/filter/c;", "Lcom/sand/airdroidkid/common/components/location/filter/j;", "Lcom/sand/airdroidkid/common/components/location/filter/wifi/c;", "Lcom/sand/airdroidkid/common/components/location/filter/wifi/d;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@wb.f
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f98571e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final com.sand.airdroidkid.common.components.location.filter.c f98572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final j f98573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final com.sand.airdroidkid.common.components.location.filter.wifi.c f98574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final com.sand.airdroidkid.common.components.location.filter.wifi.d f98575d;

    @wb.a
    public d(@l com.sand.airdroidkid.common.components.location.filter.c locationFilterPipeline, @l j locationHistoryCache, @l com.sand.airdroidkid.common.components.location.filter.wifi.c wifiBssidProvider, @l com.sand.airdroidkid.common.components.location.filter.wifi.d wifiLocationHistory) {
        Intrinsics.p(locationFilterPipeline, "locationFilterPipeline");
        Intrinsics.p(locationHistoryCache, "locationHistoryCache");
        Intrinsics.p(wifiBssidProvider, "wifiBssidProvider");
        Intrinsics.p(wifiLocationHistory, "wifiLocationHistory");
        this.f98572a = locationFilterPipeline;
        this.f98573b = locationHistoryCache;
        this.f98574c = wifiBssidProvider;
        this.f98575d = wifiLocationHistory;
    }

    @l
    public final com.sand.airdroidkid.common.components.location.filter.e a(@l Location location, @l t.b coordType, @l com.sand.airdroidkid.common.components.location.accuracy.l providerType, long j10, @m String str) {
        Intrinsics.p(location, "location");
        Intrinsics.p(coordType, "coordType");
        Intrinsics.p(providerType, "providerType");
        return new com.sand.airdroidkid.common.components.location.filter.e(location.getLatitude(), location.getLongitude(), location.getAccuracy(), location.getSpeed(), j10, location.hasSpeed(), coordType, providerType, str);
    }

    @l
    public final h b(@l com.sand.airdroidkid.common.components.location.filter.e point, @l i scenario, @m g gVar, long j10) {
        Intrinsics.p(point, "point");
        Intrinsics.p(scenario, "scenario");
        return this.f98572a.a(point, scenario, gVar, j10);
    }

    @n1
    @m
    public final String c() {
        return this.f98574c.a();
    }

    @m
    public final g d() {
        return this.f98573b.d();
    }

    public final void e(@l com.sand.airdroidkid.common.components.location.filter.e point) {
        Intrinsics.p(point, "point");
        this.f98573b.a(point);
        String strL = point.l();
        if (strL != null) {
            Pair<Double, Double> pairA = t8.b.f118783a.a(point.o(), point.q(), point.m());
            this.f98575d.f(strL, pairA.a().doubleValue(), pairA.b().doubleValue());
        }
    }
}