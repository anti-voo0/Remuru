package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.input.internal.c0;
import androidx.compose.foundation.text.input.internal.u;
import androidx.compose.ui.input.pointer.s;
import androidx.compose.ui.node.f2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: HandwritingDetector.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/foundation/text/handwriting/d;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f2;", "Lkotlin/Function0;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "()V", "s", "Lkotlin/jvm/functions/Function0;", "uc", "()Lkotlin/jvm/functions/Function0;", "yc", "Landroidx/compose/foundation/text/input/internal/u;", "t", "Lkotlin/Lazy;", "vc", "()Landroidx/compose/foundation/text/input/internal/u;", "composeImm", "Landroidx/compose/foundation/text/handwriting/l;", "u", "Landroidx/compose/foundation/text/handwriting/l;", "wc", "()Landroidx/compose/foundation/text/handwriting/l;", "pointerInputNode", "Landroidx/compose/ui/node/p2;", "u3", "()J", "touchBoundsExpansion", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d extends androidx.compose.ui.node.m implements f2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f13667s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final Lazy f13668t = LazyKt.b(LazyThreadSafetyMode.NONE, new Function0() { // from class: androidx.compose.foundation.text.handwriting.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return d.tc(this.f13665a);
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final l f13669u;

    public d(@qd.l Function0<Unit> function0) {
        this.f13667s = function0;
        l lVar = new l(new Function0() { // from class: androidx.compose.foundation.text.handwriting.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return d.xc(this.f13666a);
            }
        });
        gc(lVar);
        this.f13669u = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u tc(d dVar) {
        return c0.b(androidx.compose.ui.node.l.a(dVar));
    }

    private final u vc() {
        return (u) this.f13668t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xc(d dVar) {
        dVar.f13667s.invoke();
        dVar.vc().i();
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        this.f13669u.f7(sVar, uVar, j10);
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        this.f13669u.s4();
    }

    @Override // androidx.compose.ui.node.f2
    public long u3() {
        return this.f13669u.u3();
    }

    @qd.l
    public final Function0<Unit> uc() {
        return this.f13667s;
    }

    @qd.l
    public final l wc() {
        return this.f13669u;
    }

    public final void yc(@qd.l Function0<Unit> function0) {
        this.f13667s = function0;
    }
}