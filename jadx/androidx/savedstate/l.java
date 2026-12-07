package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.l0;
import androidx.savedstate.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateRegistryController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00062\n\u0010\u000e\u001a\u00060\tj\u0002`\nH\u0007¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/savedstate/l;", "", "Landroidx/savedstate/internal/d;", "impl", "<init>", "(Landroidx/savedstate/internal/d;)V", "", "c", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "d", "(Landroid/os/Bundle;)V", "outBundle", "e", "a", "Landroidx/savedstate/internal/d;", "Landroidx/savedstate/j;", "b", "Landroidx/savedstate/j;", "()Landroidx/savedstate/j;", "savedStateRegistry", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f63059c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.internal.d f63060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final j f63061b;

    /* JADX INFO: compiled from: SavedStateRegistryController.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/savedstate/l$a;", "", "<init>", "()V", "Landroidx/savedstate/m;", "owner", "Landroidx/savedstate/l;", "b", "(Landroidx/savedstate/m;)Landroidx/savedstate/l;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(m mVar) {
            mVar.getLifecycle().c(new b(mVar));
            return Unit.f107790a;
        }

        @JvmStatic
        @qd.l
        public final l b(@qd.l final m owner) {
            Intrinsics.p(owner, "owner");
            return new l(new androidx.savedstate.internal.d(owner, new Function0() { // from class: androidx.savedstate.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return l.a.c(owner);
                }
            }), null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ l(androidx.savedstate.internal.d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }

    @JvmStatic
    @qd.l
    public static final l a(@qd.l m mVar) {
        return f63059c.b(mVar);
    }

    @qd.l
    public final j b() {
        return this.f63061b;
    }

    @l0
    public final void c() {
        this.f63060a.j();
    }

    @l0
    public final void d(@qd.m Bundle bundle) {
        this.f63060a.l(bundle);
    }

    @l0
    public final void e(@qd.l Bundle outBundle) {
        Intrinsics.p(outBundle, "outBundle");
        this.f63060a.m(outBundle);
    }

    private l(androidx.savedstate.internal.d dVar) {
        this.f63060a = dVar;
        this.f63061b = new j(dVar);
    }
}