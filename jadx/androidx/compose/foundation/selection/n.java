package androidx.compose.foundation.selection;

import androidx.compose.foundation.b2;
import androidx.compose.foundation.e4;
import androidx.compose.ui.autofill.b0;
import androidx.compose.ui.autofill.c0;
import androidx.compose.ui.autofill.x;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.semantics.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/selection/n;", "Landroidx/compose/foundation/b2;", "", "value", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "useLocalIndication", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function1;", "", "onValueChange", "<init>", "(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "yd", "(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/semantics/k0;", "Dc", "(Landroidx/compose/ui/semantics/k0;)V", "x2", "Z", "y2", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "z2", "Lkotlin/jvm/functions/Function0;", "xd", "()Lkotlin/jvm/functions/Function0;", "_onClick", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,658:1\n1#2:659\n*E\n"})
final class n extends b2 {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f12837x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.l
    private Function1<? super Boolean, Unit> f12838y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f12839z2;

    public /* synthetic */ n(boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, androidx.compose.ui.semantics.n nVar, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, jVar, e4Var, z11, z12, nVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ud(Function1 function1, boolean z10) {
        function1.invoke(Boolean.valueOf(!z10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit vd(n nVar) {
        nVar.f12838y2.invoke(Boolean.valueOf(!nVar.f12837x2));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wd(k0 k0Var, b0 b0Var) {
        Boolean boolB = b0Var.b();
        if (boolB == null) {
            return false;
        }
        h0.l2(k0Var, x0.b.a(boolB.booleanValue()));
        return true;
    }

    @Override // androidx.compose.foundation.d
    public void Dc(@qd.l final k0 k0Var) {
        h0.l2(k0Var, x0.b.a(this.f12837x2));
        h0.C1(k0Var, x.f31752a.e());
        h0.I1(k0Var, c0.b(b0.f31705a, this.f12837x2));
        h0.Y0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.selection.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n.wd(k0Var, (b0) obj));
            }
        }, 1, null);
    }

    @qd.l
    public final Function0<Unit> xd() {
        return this.f12839z2;
    }

    public final void yd(boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m e4 e4Var, boolean z11, boolean z12, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function1<? super Boolean, Unit> function1) throws Throwable {
        if (this.f12837x2 != z10) {
            this.f12837x2 = z10;
            androidx.compose.ui.node.k.z(this).i1();
        }
        this.f12838y2 = function1;
        qd(jVar, e4Var, z11, z12, null, nVar, this.f12839z2);
    }

    private n(final boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, androidx.compose.ui.semantics.n nVar, final Function1<? super Boolean, Unit> function1) {
        super(jVar, e4Var, z11, z12, null, nVar, new Function0() { // from class: androidx.compose.foundation.selection.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n.ud(function1, z10);
            }
        }, null);
        this.f12837x2 = z10;
        this.f12838y2 = function1;
        this.f12839z2 = new Function0() { // from class: androidx.compose.foundation.selection.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n.vd(this.f12836a);
            }
        };
    }
}