package ea;

import android.app.Activity;
import android.content.Intent;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.base.t1;
import com.sand.airdroidkid.common.components.g2;
import com.sand.airdroidkid.common.configs.log.e;
import com.sand.airdroidkids.services.DataCollectionService;
import com.sand.common.SandDateFormator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.log4j.Logger;
import qd.l;

/* JADX INFO: compiled from: StatHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lea/a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "force", "", "a", "(Landroid/app/Activity;Z)V", "Lorg/apache/log4j/Logger;", "b", "Lorg/apache/log4j/Logger;", "logger", "", "c", "J", "PHONE_OPEN_INTERVAL", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f96561c = 86400000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f96559a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final Logger f96560b = e.c.f("StatHelper");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f96562d = 8;

    private a() {
    }

    public final void a(@l Activity activity, boolean z10) {
        Intrinsics.p(activity, "activity");
        long jH0 = g2.m.H0();
        long todayCurrentTime = SandDateFormator.getTodayCurrentTime();
        f96560b.debug("sendPhoneOpenStatEvent " + z10 + ", update time " + jH0);
        if (z10 || jH0 < 0 || todayCurrentTime - jH0 >= 86400000) {
            try {
                Intent intent = new Intent(activity, (Class<?>) DataCollectionService.class);
                intent.setAction("com.sand.airdroidkids.action.stat.phone_open");
                activity.startService(intent);
            } catch (Exception e10) {
                t1.a("sendPhoneOpenStatEvent ", e10, f96560b);
            }
        }
    }
}