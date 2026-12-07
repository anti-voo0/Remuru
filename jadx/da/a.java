package da;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.components.location.KidGeoFence;
import com.sand.airdroidkid.common.components.location.KidLocation;
import com.sand.airdroidkids.components.driving.u;
import com.sand.airdroidkids.repository.m1;
import com.sand.airdroidkids.requests.response.SosTriggerHttpData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidLocationEventPolicyResolver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lda/a;", "", "Lcom/sand/airdroidkids/repository/m1;", "kidSosRepo", "Lcom/sand/airdroidkids/components/driving/u;", "tripDetector", "<init>", "(Lcom/sand/airdroidkids/repository/m1;Lcom/sand/airdroidkids/components/driving/u;)V", "Lcom/sand/airdroidkid/common/components/location/KidLocation;", "location", "a", "(Lcom/sand/airdroidkid/common/components/location/KidLocation;)Lcom/sand/airdroidkid/common/components/location/KidLocation;", "Lcom/sand/airdroidkids/repository/m1;", "b", "Lcom/sand/airdroidkids/components/driving/u;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@wb.f
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f96429c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final m1 f96430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final u f96431b;

    @wb.a
    public a(@l m1 kidSosRepo, @l u tripDetector) {
        Intrinsics.p(kidSosRepo, "kidSosRepo");
        Intrinsics.p(tripDetector, "tripDetector");
        this.f96430a = kidSosRepo;
        this.f96431b = tripDetector;
    }

    @l
    public final KidLocation a(@l KidLocation location) {
        Intrinsics.p(location, "location");
        if (this.f96431b.j()) {
            return KidLocation.copy$default(location, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (KidGeoFence) null, (String) null, (String) null, 4, (String) null, (Long) null, (Long) null, 245759, (Object) null);
        }
        SosTriggerHttpData.LocationPolicy locationPolicyE = this.f96430a.E();
        return locationPolicyE != null ? KidLocation.copy$default(location, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, String.valueOf(locationPolicyE.getFrequency()), (KidGeoFence) null, (String) null, (String) null, locationPolicyE.getEventKey(), (String) null, (Long) null, (Long) null, 244735, (Object) null) : location;
    }
}