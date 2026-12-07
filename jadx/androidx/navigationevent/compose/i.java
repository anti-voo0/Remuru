package androidx.navigationevent.compose;

import androidx.compose.runtime.g6;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocalNavigationEventDispatcherOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/navigationevent/compose/i;", "", "<init>", "()V", "Landroidx/navigationevent/d;", "navigationEventDispatcherOwner", "Landroidx/compose/runtime/h6;", "d", "(Landroidx/navigationevent/d;)Landroidx/compose/runtime/h6;", "Landroidx/compose/runtime/g6;", "b", "Landroidx/compose/runtime/g6;", "LocalNavigationEventDispatcherOwner", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/navigationevent/d;", "current", "navigationevent-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLocalNavigationEventDispatcherOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,55:1\n75#2:56\n*S KotlinDebug\n*F\n+ 1 LocalNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner\n*L\n39#1:56\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i f59493a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.navigationevent.d> f59494b = androidx.compose.runtime.y0.l(null, new h(), 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f59495c = 0;

    private i() {
    }

    public static /* synthetic */ androidx.navigationevent.d a() {
        return null;
    }

    private static final androidx.navigationevent.d b() {
        return null;
    }

    @qd.m
    @androidx.compose.runtime.q
    @JvmName(name = "getCurrent")
    public final androidx.navigationevent.d c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-942026292, i10, -1, "androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner.<get-current> (LocalNavigationEventDispatcherOwner.kt:38)");
        }
        androidx.navigationevent.d dVarA = (androidx.navigationevent.d) h0Var.f0(f59494b);
        if (dVarA == null) {
            h0Var.N(950836184);
            dVarA = j.a(h0Var, 0);
            h0Var.J();
        } else {
            h0Var.N(950834231);
            h0Var.J();
        }
        if (j0.G()) {
            j0.P();
        }
        return dVarA;
    }

    @qd.l
    public final h6<androidx.navigationevent.d> d(@qd.l androidx.navigationevent.d dVar) {
        return f59494b.e(dVar);
    }
}