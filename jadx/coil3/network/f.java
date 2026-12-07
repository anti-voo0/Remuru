package coil3.network;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.annotation.x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectivityChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcoil3/network/f;", "Lcoil3/network/ConnectivityChecker;", "Landroid/net/ConnectivityManager;", "connectivityManager", "<init>", "(Landroid/net/ConnectivityManager;)V", "", "a", "()Z", "c", "Landroid/net/ConnectivityManager;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
@x0(23)
final class f implements ConnectivityChecker {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ConnectivityManager f69299c;

    public f(@qd.l ConnectivityManager connectivityManager) {
        this.f69299c = connectivityManager;
    }

    @Override // coil3.network.ConnectivityChecker
    public boolean a() {
        NetworkCapabilities networkCapabilities = this.f69299c.getNetworkCapabilities(this.f69299c.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }
}