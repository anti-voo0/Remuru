package ha;

import android.content.Context;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkids.base.t0;
import com.sand.airdroidkids.usecase.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidChatPermissionHandleAction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Lha/d;", "Lcom/sand/airdroidkid/common/im/d;", "Lcom/sand/airdroidkids/usecase/u;", "kidChangeLauncherIconVisibleUseCase", "<init>", "(Lcom/sand/airdroidkids/usecase/u;)V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)Z", "", "b", "()V", "Lcom/sand/airdroidkids/usecase/u;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class d implements com.sand.airdroidkid.common.im.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f98385b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final u f98386a;

    public d(@l u kidChangeLauncherIconVisibleUseCase) {
        Intrinsics.p(kidChangeLauncherIconVisibleUseCase, "kidChangeLauncherIconVisibleUseCase");
        this.f98386a = kidChangeLauncherIconVisibleUseCase;
    }

    public boolean a(@l Context context) {
        Intrinsics.p(context, "context");
        return this.f98386a.f() && !com.sand.airdroidkids.components.permission.l.a.w(context);
    }

    public void b() {
        t0.c(t0.a, 0L, 1, (Object) null);
    }
}