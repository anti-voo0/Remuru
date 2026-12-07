package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.impl.utils.s;
import androidx.work.impl.utils.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStateTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0013\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/work/impl/constraints/trackers/i;", "Landroidx/work/impl/constraints/trackers/g;", "Landroidx/work/impl/constraints/e;", "Landroid/content/Context;", "context", "Landroidx/work/impl/utils/taskexecutor/b;", "taskExecutor", "<init>", "(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/b;)V", "l", "()Landroidx/work/impl/constraints/e;", "", "i", "()V", "j", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "connectivityManager", "androidx/work/impl/constraints/trackers/i$a", "g", "Landroidx/work/impl/constraints/trackers/i$a;", "networkCallback", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(24)
public final class i extends g<androidx.work.impl.constraints.e> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ConnectivityManager f65295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final a f65296g;

    /* JADX INFO: compiled from: NetworkStateTracker.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/work/impl/constraints/trackers/i$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", "", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            Intrinsics.p(network, "network");
            Intrinsics.p(capabilities, "capabilities");
            d0 d0VarE = d0.e();
            String unused = j.f65298a;
            capabilities.toString();
            d0VarE.getClass();
            i iVar = i.this;
            iVar.h(Build.VERSION.SDK_INT >= 28 ? j.d(capabilities) : j.c(iVar.f65295f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.p(network, "network");
            d0 d0VarE = d0.e();
            String unused = j.f65298a;
            d0VarE.getClass();
            i iVar = i.this;
            iVar.h(j.c(iVar.f65295f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f65295f = (ConnectivityManager) systemService;
        this.f65296g = new a();
    }

    @Override // androidx.work.impl.constraints.trackers.g
    public androidx.work.impl.constraints.e f() {
        return j.c(this.f65295f);
    }

    @Override // androidx.work.impl.constraints.trackers.g
    public void i() {
        try {
            d0 d0VarE = d0.e();
            String unused = j.f65298a;
            d0VarE.getClass();
            u.a(this.f65295f, this.f65296g);
        } catch (IllegalArgumentException unused2) {
            d0 d0VarE2 = d0.e();
            String unused3 = j.f65298a;
            d0VarE2.getClass();
        } catch (SecurityException unused4) {
            d0 d0VarE3 = d0.e();
            String unused5 = j.f65298a;
            d0VarE3.getClass();
        }
    }

    @Override // androidx.work.impl.constraints.trackers.g
    public void j() {
        try {
            d0 d0VarE = d0.e();
            String unused = j.f65298a;
            d0VarE.getClass();
            s.c(this.f65295f, this.f65296g);
        } catch (IllegalArgumentException unused2) {
            d0 d0VarE2 = d0.e();
            String unused3 = j.f65298a;
            d0VarE2.getClass();
        } catch (SecurityException unused4) {
            d0 d0VarE3 = d0.e();
            String unused5 = j.f65298a;
            d0VarE3.getClass();
        }
    }

    @qd.l
    public androidx.work.impl.constraints.e l() {
        return j.c(this.f65295f);
    }
}