package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FocusRestorer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\bR+\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\u00158\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019R%\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/focus/u0;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/focus/g0;", "Landroidx/compose/ui/focus/p0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/focus/k0;", "fallback", "<init>", "(Landroidx/compose/ui/focus/k0;)V", "Landroidx/compose/ui/focus/c0;", "focusProperties", "", "u9", "(Landroidx/compose/ui/focus/c0;)V", "p", "Landroidx/compose/ui/focus/k0;", "gc", "()Landroidx/compose/ui/focus/k0;", "ic", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/i;", "Lkotlin/ExtensionFunctionType;", "q", "Lkotlin/jvm/functions/Function1;", "hc", "()V", "onExit", "r", "onEnter", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u0 extends g0.d implements androidx.compose.ui.node.h, g0, p0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f32123s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private k0 f32124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Function1<i, Unit> f32125q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Function1<i, Unit> f32126r = new a();

    /* JADX INFO: compiled from: FocusRestorer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<i, Unit> {
        a() {
            super(1);
        }

        public final void d(i iVar) {
            if (q0.e(u0.this)) {
                return;
            }
            k0 k0VarGc = u0.this.gc();
            k0.f32096b.getClass();
            if (Intrinsics.g(k0VarGc, k0.b())) {
                return;
            }
            if (Intrinsics.g(u0.this.gc(), k0.a())) {
                iVar.a();
            } else {
                k0.j(u0.this.gc(), 0, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i iVar) {
            d(iVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: FocusRestorer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<i, Unit> {
        b() {
            super(1);
        }

        public final void d(i iVar) {
            if (androidx.compose.ui.l.f34028e) {
                return;
            }
            q0.f(u0.this);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i iVar) {
            d(iVar);
            return Unit.f107790a;
        }
    }

    public u0(@qd.l k0 k0Var) {
        this.f32124p = k0Var;
    }

    private static /* synthetic */ void hc() {
    }

    @qd.l
    public final k0 gc() {
        return this.f32124p;
    }

    public final void ic(@qd.l k0 k0Var) {
        this.f32124p = k0Var;
    }

    @Override // androidx.compose.ui.focus.g0
    public void u9(@qd.l c0 c0Var) {
        c0Var.X(this.f32126r);
        c0Var.c0(this.f32125q);
    }
}