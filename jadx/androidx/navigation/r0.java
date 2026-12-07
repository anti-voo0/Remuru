package androidx.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavBackStackEntryState.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0015\b\u0016\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u0004\u0010\tJ\u0011\u0010\n\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u0016\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0019\u0010\u0016\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000bR\u0015\u0010&\u001a\u00060\u0006j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b%\u0010\u000b¨\u0006'"}, d2 = {"Landroidx/navigation/r0;", "", "Landroidx/navigation/p0;", "entry", "<init>", "(Landroidx/navigation/p0;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "state", "(Landroid/os/Bundle;)V", "g", "()Landroid/os/Bundle;", "Landroidx/navigation/internal/h;", "context", "Landroidx/navigation/a2;", "destination", "Landroidx/lifecycle/d0$b;", "hostLifecycleState", "Landroidx/navigation/e1;", "viewModel", "e", "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroidx/lifecycle/d0$b;Landroidx/navigation/e1;)Landroidx/navigation/p0;", "args", "f", "(Landroid/os/Bundle;Landroidx/navigation/internal/h;)Landroid/os/Bundle;", "Landroidx/navigation/internal/g;", "a", "Landroidx/navigation/internal/g;", "impl", "", "c", "()Ljava/lang/String;", "id", "", "b", "()I", "destinationId", "d", "savedState", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryState.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryState.android.kt\nandroidx/navigation/NavBackStackEntryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.g f59284a;

    public r0(@qd.l p0 entry) {
        Intrinsics.p(entry, "entry");
        this.f59284a = new androidx.navigation.internal.g(entry, entry.f().E());
    }

    @qd.m
    public final Bundle a() {
        return this.f59284a.a();
    }

    public final int b() {
        return this.f59284a.b();
    }

    @qd.l
    public final String c() {
        return this.f59284a.c();
    }

    @qd.l
    public final Bundle d() {
        return this.f59284a.d();
    }

    @qd.l
    public final p0 e(@qd.l androidx.navigation.internal.h context, @qd.l a2 destination, @qd.l d0.b hostLifecycleState, @qd.m e1 e1Var) {
        Intrinsics.p(context, "context");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(hostLifecycleState, "hostLifecycleState");
        Bundle bundleA = this.f59284a.a();
        if (bundleA != null) {
            f(bundleA, context);
        } else {
            bundleA = null;
        }
        return this.f59284a.e(context, destination, bundleA, hostLifecycleState, e1Var);
    }

    @qd.m
    public final Bundle f(@qd.l Bundle args, @qd.l androidx.navigation.internal.h context) {
        Intrinsics.p(args, "args");
        Intrinsics.p(context, "context");
        Context contextB = context.b();
        args.setClassLoader(contextB != null ? contextB.getClassLoader() : null);
        return args;
    }

    @qd.l
    public final Bundle g() {
        return this.f59284a.f();
    }

    public r0(@qd.l Bundle state) {
        Intrinsics.p(state, "state");
        state.setClassLoader(r0.class.getClassLoader());
        this.f59284a = new androidx.navigation.internal.g(state);
    }
}