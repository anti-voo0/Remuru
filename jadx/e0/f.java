package e0;

import androidx.compose.runtime.c0;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import qd.l;

/* JADX INFO: compiled from: RememberManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Le0/f;", "Le0/e;", "<init>", "()V", "", "i", "Landroidx/compose/runtime/g7;", "instance", "e", "(Landroidx/compose/runtime/g7;)V", "d", "Lkotlin/Function0;", "effect", "a", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/c0;", "b", "(Landroidx/compose/runtime/c0;)V", "f", "Landroidx/compose/runtime/m6;", "scope", "g", "(Landroidx/compose/runtime/m6;)V", "c", "h", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final f f96527a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f96528b = 0;

    private f() {
    }

    private final void i() {
        j0.d("ChangeList cannot call the RememberManager when executing pending changes outside of the applier phase.");
    }

    @Override // e0.e
    public void a(@l Function0<Unit> function0) {
        i();
    }

    @Override // e0.e
    public void b(@l c0 c0Var) {
        i();
    }

    @Override // e0.e
    public void c(@l m6 m6Var) {
        i();
    }

    @Override // e0.e
    public void d(@l g7 g7Var) {
        i();
    }

    @Override // e0.e
    public void e(@l g7 g7Var) {
        i();
    }

    @Override // e0.e
    public void f(@l c0 c0Var) {
        i();
    }

    @Override // e0.e
    public void g(@l m6 m6Var) {
        i();
    }

    @Override // e0.e
    public void h(@l m6 m6Var) {
        i();
    }
}