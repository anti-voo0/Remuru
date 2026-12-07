package da;

import android.content.Context;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.base.w4;
import com.sand.airdroidkid.common.freetrial.g;
import com.sand.airdroidkid.common.freetrial.h;
import com.sand.airdroidkids.base.v0;
import com.sand.airdroidkids.services.CurrentLocationService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;

/* JADX INFO: compiled from: UpdateCurrentLocationUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lda/e;", "", "Landroid/content/Context;", "context", "Lcom/sand/airdroidkids/base/v0;", "locationHelper", "Lcom/sand/airdroidkid/common/freetrial/h;", "userRoleUseCase", "<init>", "(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;Lcom/sand/airdroidkid/common/freetrial/h;)V", "", "tag", "", "a", "(Ljava/lang/String;)V", "Landroid/content/Context;", "b", "Lcom/sand/airdroidkids/base/v0;", "c", "Lcom/sand/airdroidkid/common/freetrial/h;", "Lorg/apache/log4j/Logger;", "d", "Lorg/apache/log4j/Logger;", "logger", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f96440e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f96441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final v0 f96442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final h f96443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Logger f96444d;

    @wb.a
    public e(@l Context context, @l v0 locationHelper, @l h userRoleUseCase) {
        Intrinsics.p(context, "context");
        Intrinsics.p(locationHelper, "locationHelper");
        Intrinsics.p(userRoleUseCase, "userRoleUseCase");
        this.f96441a = context;
        this.f96442b = locationHelper;
        this.f96443c = userRoleUseCase;
        this.f96444d = com.sand.airdroidkid.common.configs.log.e.c.f("UpdateCurrentLocationUseCase");
    }

    public final void a(@l String tag) {
        Intrinsics.p(tag, "tag");
        boolean zL = this.f96442b.l();
        boolean zF = com.sand.airdroidkids.components.permission.l.a.f(this.f96441a);
        boolean zF2 = g.c(this.f96443c, com.sand.airdroidkid.common.freetrial.c.GEOFENCE_AND_LOCATION_TRACK, (String) null, 2, (Object) null).f();
        this.f96444d.info("invoke(), tag: " + tag + ", isGpsOpen: " + zL + ", isHasLocationPermission: " + zF);
        if (zL && zF && zF2) {
            w4.a aVar = w4.a;
            Context context = this.f96441a;
            aVar.c(context, tag, CurrentLocationService.a.b(CurrentLocationService.o, context, false, 2, (Object) null), true);
        }
    }
}