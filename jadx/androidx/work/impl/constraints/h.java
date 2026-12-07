package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.annotation.b0;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.impl.constraints.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0011j\u0002`\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR0\u0010\u001e\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u0011j\u0002`\u0013\u0012\u0004\u0012\u00020\u000f0\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/work/impl/constraints/h;", "Landroid/net/ConnectivityManager$NetworkCallback;", "<init>", "()V", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", "Landroid/net/ConnectivityManager;", "connManager", "Landroid/net/NetworkRequest;", "networkRequest", "Lkotlin/Function1;", "Landroidx/work/impl/constraints/b;", "Landroidx/work/impl/constraints/OnConstraintState;", "onConstraintState", "Lkotlin/Function0;", "c", "(Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", "", "b", "Ljava/lang/Object;", "requestsLock", "", "Ljava/util/Map;", "requests", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(30)
@SourceDebugExtension({"SMAP\nWorkConstraintsTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkConstraintsTracker.kt\nandroidx/work/impl/constraints/SharedNetworkCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,315:1\n1#2:316\n1855#3,2:317\n1855#3,2:319\n*S KotlinDebug\n*F\n+ 1 WorkConstraintsTracker.kt\nandroidx/work/impl/constraints/SharedNetworkCallback\n*L\n272#1:317,2\n286#1:319,2\n*E\n"})
final class h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final h f65260a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final Object f65261b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    @b0("requestsLock")
    private static final Map<Function1<b, Unit>, NetworkRequest> f65262c = new LinkedHashMap();

    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<b, Unit> f65263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ConnectivityManager f65264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h f65265d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super b, Unit> function1, ConnectivityManager connectivityManager, h hVar) {
            super(0);
            this.f65263b = function1;
            this.f65264c = connectivityManager;
            this.f65265d = hVar;
        }

        public final void d() {
            Object obj = h.f65261b;
            Function1<b, Unit> function1 = this.f65263b;
            ConnectivityManager connectivityManager = this.f65264c;
            h hVar = this.f65265d;
            synchronized (obj) {
                try {
                    h.f65262c.remove(function1);
                    if (h.f65262c.isEmpty()) {
                        d0 d0VarE = d0.e();
                        String unused = j.f65273a;
                        d0VarE.getClass();
                        connectivityManager.unregisterNetworkCallback(hVar);
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    private h() {
    }

    @l
    public final Function0<Unit> c(@l ConnectivityManager connManager, @l NetworkRequest networkRequest, @l Function1<? super b, Unit> onConstraintState) {
        Intrinsics.p(connManager, "connManager");
        Intrinsics.p(networkRequest, "networkRequest");
        Intrinsics.p(onConstraintState, "onConstraintState");
        synchronized (f65261b) {
            try {
                Map<Function1<b, Unit>, NetworkRequest> map = f65262c;
                boolean zIsEmpty = map.isEmpty();
                map.put(onConstraintState, networkRequest);
                if (zIsEmpty) {
                    d0 d0VarE = d0.e();
                    String unused = j.f65273a;
                    d0VarE.getClass();
                    connManager.registerDefaultNetworkCallback(this);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new a(onConstraintState, connManager, this);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(@l Network network, @l NetworkCapabilities networkCapabilities) {
        List<Map.Entry> listA6;
        Intrinsics.p(network, "network");
        Intrinsics.p(networkCapabilities, "networkCapabilities");
        d0 d0VarE = d0.e();
        String unused = j.f65273a;
        d0VarE.getClass();
        synchronized (f65261b) {
            listA6 = CollectionsKt.a6(f65262c.entrySet());
        }
        for (Map.Entry entry : listA6) {
            ((Function1) entry.getKey()).invoke(((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities) ? b.a.f65218a : new b.C0646b(7));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(@l Network network) {
        List listA6;
        Intrinsics.p(network, "network");
        d0 d0VarE = d0.e();
        String unused = j.f65273a;
        d0VarE.getClass();
        synchronized (f65261b) {
            listA6 = CollectionsKt.a6(f65262c.keySet());
        }
        Iterator it = listA6.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(new b.C0646b(7));
        }
    }
}