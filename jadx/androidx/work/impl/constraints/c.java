package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.impl.constraints.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import qd.l;

/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0011B!\b\u0002\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/work/impl/constraints/c;", "Landroid/net/ConnectivityManager$NetworkCallback;", "Lkotlin/Function1;", "Landroidx/work/impl/constraints/b;", "", "Landroidx/work/impl/constraints/OnConstraintState;", "onConstraintState", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", "a", "Lkotlin/jvm/functions/Function1;", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(28)
final class c extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f65220b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Function1<b, Unit> f65221a;

    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/work/impl/constraints/c$a;", "", "<init>", "()V", "Landroid/net/ConnectivityManager;", "connManager", "Landroid/net/NetworkRequest;", "networkRequest", "Lkotlin/Function1;", "Landroidx/work/impl/constraints/b;", "", "Landroidx/work/impl/constraints/OnConstraintState;", "onConstraintState", "Lkotlin/Function0;", "a", "(Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.work.impl.constraints.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class C0647a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.BooleanRef f65222b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ConnectivityManager f65223c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f65224d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0647a(Ref.BooleanRef booleanRef, ConnectivityManager connectivityManager, c cVar) {
                super(0);
                this.f65222b = booleanRef;
                this.f65223c = connectivityManager;
                this.f65224d = cVar;
            }

            public final void d() {
                if (this.f65222b.f108329a) {
                    d0 d0VarE = d0.e();
                    String unused = j.f65273a;
                    d0VarE.getClass();
                    this.f65223c.unregisterNetworkCallback(this.f65224d);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        private a() {
        }

        @l
        public final Function0<Unit> a(@l ConnectivityManager connManager, @l NetworkRequest networkRequest, @l Function1<? super b, Unit> onConstraintState) {
            Intrinsics.p(connManager, "connManager");
            Intrinsics.p(networkRequest, "networkRequest");
            Intrinsics.p(onConstraintState, "onConstraintState");
            c cVar = new c(onConstraintState, null);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            try {
                d0 d0VarE = d0.e();
                String unused = j.f65273a;
                d0VarE.getClass();
                connManager.registerNetworkCallback(networkRequest, cVar);
                booleanRef.f108329a = true;
            } catch (RuntimeException e10) {
                if (!StringsKt.b2(e10.getClass().getName(), "TooManyRequestsException", false, 2, null)) {
                    throw e10;
                }
                d0 d0VarE2 = d0.e();
                String unused2 = j.f65273a;
                d0VarE2.getClass();
                onConstraintState.invoke(new b.C0646b(7));
            }
            return new C0647a(booleanRef, connManager, cVar);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ c(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(@l Network network, @l NetworkCapabilities networkCapabilities) {
        Intrinsics.p(network, "network");
        Intrinsics.p(networkCapabilities, "networkCapabilities");
        d0 d0VarE = d0.e();
        String unused = j.f65273a;
        d0VarE.getClass();
        this.f65221a.invoke(b.a.f65218a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(@l Network network) {
        Intrinsics.p(network, "network");
        d0 d0VarE = d0.e();
        String unused = j.f65273a;
        d0VarE.getClass();
        this.f65221a.invoke(new b.C0646b(7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private c(Function1<? super b, Unit> function1) {
        this.f65221a = function1;
    }
}