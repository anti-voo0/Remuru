package da;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroid.a2;
import com.sand.airdroidkid.common.base.w4;
import com.sand.airdroidkids.base.v0;
import com.sand.airdroidkids.services.KidFusedProviderLocationService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;

/* JADX INFO: compiled from: StartLocationFusedProviderUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lda/c;", "", "Landroid/content/Context;", "context", "Lcom/sand/airdroidkids/base/v0;", "locationHelper", "<init>", "(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;)V", "", "a", "()V", "Landroid/content/Context;", "b", "Lcom/sand/airdroidkids/base/v0;", "Lorg/apache/log4j/Logger;", "c", "Lorg/apache/log4j/Logger;", "logger", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f96434d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f96435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final v0 f96436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Logger f96437c;

    @wb.a
    public c(@l Context context, @l v0 locationHelper) {
        Intrinsics.p(context, "context");
        Intrinsics.p(locationHelper, "locationHelper");
        this.f96435a = context;
        this.f96436b = locationHelper;
        this.f96437c = com.sand.airdroidkid.common.configs.log.e.c.f("StartLocationFusedProviderUseCase");
    }

    public final void a() {
        boolean zF = com.sand.airdroidkid.common.ui.base.a.d.f(this.f96435a, KidFusedProviderLocationService.class);
        boolean zL = this.f96436b.l();
        boolean zF2 = com.sand.airdroidkids.components.permission.l.a.f(this.f96435a);
        com.sand.airdroid.audio.c.a(a2.a("invoke(), isFusedProviderServiceRunning: ", zF, ", isGpsOpen: ", zL, ", isHasLocationPermission: "), zF2, this.f96437c);
        if (!zF && zL && zF2) {
            w4.a.c(this.f96435a, "StartLocationFusedProviderUseCase", new Intent(this.f96435a, (Class<?>) KidFusedProviderLocationService.class), true);
        }
    }
}