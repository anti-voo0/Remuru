package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BÄ\u0001\b\u0000\u0012¸\u0001\u0010\u0015\u001a³\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u00125\u00123\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\u0002\b\u0011¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0012\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00100\u0002¢\u0006\u0002\b\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJp\u0010\u001c\u001a\u00020\u00102\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\u0002\b\u00112\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2*\b\u0002\u0010\u0012\u001a$\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\u0002\b\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001bRÆ\u0001\u0010\u0015\u001a³\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u00125\u00123\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\u0002\b\u0011¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0012\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00100\u0002¢\u0006\u0002\b\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R:\u0010$\u001a(\u0012$\u0012\"\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0002\b\u00110!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/contextmenu/s;", "", "Lkotlin/Function6;", "Landroidx/compose/ui/g0;", "Lkotlin/ParameterName;", "name", "modifier", "", "label", "", "enabled", "Landroidx/compose/foundation/contextmenu/j;", "colors", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/h2;", "iconColor", "", "Landroidx/compose/runtime/q;", "leadingIcon", "Lkotlin/Function0;", "onClick", "itemUi", "<init>", "(Lkotlin/jvm/functions/Function8;)V", "c", "(Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/runtime/h0;I)V", "e", "()V", "f", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "i", "a", "Lkotlin/jvm/functions/Function8;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "b", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "composables", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nContextMenuUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,378:1\n35#2,5:379\n51#3,4:384\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope\n*L\n257#1:379,5\n299#1:384,4\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7937c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function8<androidx.compose.ui.g0, String, Boolean, j, Function3<? super h2, ? super h0, ? super Integer, Unit>, Function0<Unit>, h0, Integer, Unit> f7938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<Function3<j, h0, Integer, Unit>> f7939b = new SnapshotStateList<>();

    /* JADX WARN: Multi-variable type inference failed */
    public s(@qd.l Function8<? super androidx.compose.ui.g0, ? super String, ? super Boolean, ? super j, ? super Function3<? super h2, ? super h0, ? super Integer, Unit>, ? super Function0<Unit>, ? super h0, ? super Integer, Unit> function8) {
        this.f7938a = function8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(s sVar, j jVar, int i10, h0 h0Var, int i11) {
        sVar.c(jVar, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(s sVar, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function3 function3, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0Var2 = g0Var;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            function3 = null;
        }
        sVar.f(function2, g0Var2, z11, function3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 11249, key = -1789283891, startOffset = 11017)
    @androidx.compose.runtime.q
    public static final Unit h(Function2 function2, s sVar, androidx.compose.ui.g0 g0Var, boolean z10, Function3 function3, Function0 function0, j jVar, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.M(jVar) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1789283891, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.kt:297)");
            }
            String str = (String) function2.invoke(h0Var, 0);
            if (StringsKt.O3(str)) {
                androidx.compose.foundation.internal.g.i("Label must not be blank");
            }
            sVar.f7938a.I(g0Var, str, Boolean.valueOf(z10), jVar, function3, function0, h0Var, Integer.valueOf((i11 << 9) & 7168));
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @k0(endOffset = 9287, key = -798501095, startOffset = 9172)
    @androidx.compose.runtime.q
    public final void c(@qd.l final j jVar, @qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-798501095);
        int i11 = (i10 & 6) == 0 ? (h0VarA0.M(jVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(this) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-798501095, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.kt:255)");
            }
            SnapshotStateList<Function3<j, h0, Integer, Unit>> snapshotStateList = this.f7939b;
            int iM = snapshotStateList.m();
            for (int i12 = 0; i12 < iM; i12++) {
                snapshotStateList.get(i12).r(jVar, h0VarA0, Integer.valueOf(i11 & 14));
            }
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s.d(this.f7934a, jVar, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void e() {
        this.f7939b.clear();
    }

    @androidx.compose.runtime.r(scheme = "[0[0][0]]")
    public final void f(@qd.l final Function2<? super h0, ? super Integer, String> function2, @qd.l final androidx.compose.ui.g0 g0Var, final boolean z10, @qd.m final Function3<? super h2, ? super h0, ? super Integer, Unit> function3, @qd.l final Function0<Unit> function0) {
        this.f7939b.add(new androidx.compose.runtime.internal.z(-1789283891, true, new Function3() { // from class: androidx.compose.foundation.contextmenu.q
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return s.h(function2, this, g0Var, z10, function3, function0, (j) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
    }

    public final void i() {
        this.f7939b.add(c.f7876a.c());
    }
}