package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.g6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.lifecycle.o2;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LocalViewModelStoreOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/viewmodel/compose/b;", "", "<init>", "()V", "Landroidx/lifecycle/o2;", "viewModelStoreOwner", "Landroidx/compose/runtime/h6;", "d", "(Landroidx/lifecycle/o2;)Landroidx/compose/runtime/h6;", "Landroidx/compose/runtime/g6;", "b", "Landroidx/compose/runtime/g6;", "LocalViewModelStoreOwner", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/lifecycle/o2;", "current", "lifecycle-viewmodel-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLocalViewModelStoreOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalViewModelStoreOwner.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,49:1\n75#2:50\n*S KotlinDebug\n*F\n+ 1 LocalViewModelStoreOwner.kt\nandroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner\n*L\n35#1:50\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f46991a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<o2> f46992b = androidx.compose.runtime.y0.l(null, new a(), 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f46993c = 0;

    private b() {
    }

    public static /* synthetic */ o2 a() {
        return null;
    }

    private static final o2 b() {
        return null;
    }

    @qd.m
    @q
    @JvmName(name = "getCurrent")
    public final o2 c(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-584162872, i10, -1, "androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.<get-current> (LocalViewModelStoreOwner.kt:34)");
        }
        o2 o2VarA = (o2) h0Var.f0(f46992b);
        if (o2VarA == null) {
            h0Var.N(1260197609);
            o2VarA = c.a(h0Var, 0);
        } else {
            h0Var.N(1260196493);
        }
        h0Var.J();
        if (j0.G()) {
            j0.P();
        }
        return o2VarA;
    }

    @qd.l
    public final h6<o2> d(@qd.l o2 o2Var) {
        return f46992b.e(o2Var);
    }
}