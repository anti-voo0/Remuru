package fa;

import android.app.Application;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.coverage.a0;
import com.sand.airdroidkid.common.coverage.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidCoverageBootstrap.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lfa/a;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "processName", "", "b", "(Landroid/app/Application;Ljava/lang/String;)V", "Lcom/sand/airdroidkid/common/coverage/i;", "a", "(Landroid/app/Application;)Lcom/sand/airdroidkid/common/coverage/i;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f96727a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f96728b = 0;

    private a() {
    }

    @l
    public final i a(@l Application application) {
        Intrinsics.p(application, "application");
        return a0.a;
    }

    public final void b(@l Application application, @l String processName) {
        Intrinsics.p(application, "application");
        Intrinsics.p(processName, "processName");
    }
}