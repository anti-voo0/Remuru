package fa;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidCoverageProcessPolicy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lfa/b;", "", "<init>", "()V", "", "isEnabled", "", "packageName", "processName", "a", "(ZLjava/lang/String;Ljava/lang/String;)Z", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f96729a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f96730b = 0;

    private b() {
    }

    public final boolean a(boolean z10, @l String packageName, @l String processName) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(processName, "processName");
        if (z10) {
            return processName.equals(packageName) || processName.equals(packageName.concat(":push"));
        }
        return false;
    }
}