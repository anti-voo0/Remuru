package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObservableScopeInvalidator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081@\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014\u0088\u0001\u0004\u0092\u0001\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/lazy/layout/a3;", "", "Landroidx/compose/runtime/e5;", "", "state", "c", "(Landroidx/compose/runtime/e5;)Landroidx/compose/runtime/e5;", "a", "(Landroidx/compose/runtime/e5;)V", "h", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/runtime/e5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11333a;

    private /* synthetic */ a3(e5 e5Var) {
        this.f11333a = e5Var;
    }

    public static final void a(e5<Unit> e5Var) {
        e5Var.getValue();
    }

    public static final /* synthetic */ a3 b(e5 e5Var) {
        return new a3(e5Var);
    }

    @qd.l
    public static e5<Unit> c(@qd.l e5<Unit> e5Var) {
        return e5Var;
    }

    public static e5 d(e5 e5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        return (i10 & 1) != 0 ? t8.k(Unit.f107790a, t8.o()) : e5Var;
    }

    public static boolean e(e5<Unit> e5Var, Object obj) {
        return (obj instanceof a3) && Intrinsics.g(e5Var, ((a3) obj).f11333a);
    }

    public static final boolean f(e5<Unit> e5Var, e5<Unit> e5Var2) {
        return Intrinsics.g(e5Var, e5Var2);
    }

    public static int g(e5<Unit> e5Var) {
        return e5Var.hashCode();
    }

    public static final void h(e5<Unit> e5Var) {
        e5Var.setValue(Unit.f107790a);
    }

    public static String i(e5<Unit> e5Var) {
        return "ObservableScopeInvalidator(state=" + e5Var + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f11333a, obj);
    }

    public int hashCode() {
        return this.f11333a.hashCode();
    }

    public final /* synthetic */ e5 j() {
        return this.f11333a;
    }

    public String toString() {
        return i(this.f11333a);
    }
}