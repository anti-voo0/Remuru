package androidx.navigation;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavHostController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/navigation/t2;", "Landroidx/navigation/y0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/o0;", "owner", "", "Z0", "(Landroidx/lifecycle/o0;)V", "Landroidx/activity/j1;", "dispatcher", "b1", "(Landroidx/activity/j1;)V", "", "enabled", "t", "(Z)V", "Landroidx/lifecycle/n2;", "viewModelStore", "c1", "(Landroidx/lifecycle/n2;)V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class t2 extends y0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(@qd.l Context context) {
        super(context);
        Intrinsics.p(context, "context");
    }

    @Override // androidx.navigation.y0
    public final void Z0(@qd.l androidx.lifecycle.o0 owner) {
        Intrinsics.p(owner, "owner");
        super.Z0(owner);
    }

    @Override // androidx.navigation.y0
    public final void b1(@qd.l androidx.activity.j1 dispatcher) throws Exception {
        Intrinsics.p(dispatcher, "dispatcher");
        super.b1(dispatcher);
    }

    @Override // androidx.navigation.y0
    public final void c1(@qd.l androidx.lifecycle.n2 viewModelStore) {
        Intrinsics.p(viewModelStore, "viewModelStore");
        super.c1(viewModelStore);
    }

    @Override // androidx.navigation.y0
    public final void t(boolean z10) {
        super.t(z10);
    }
}