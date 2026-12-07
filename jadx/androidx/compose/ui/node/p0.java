package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0015"}, d2 = {"T", "Landroidx/compose/ui/node/l0;", "layoutNode", "Lkotlin/Function0;", "block", "d", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/ui/node/z1;", "c", "(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;", "child", "", "b", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)V", "", "a", "Z", "DebugChanges", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/e;", "DefaultDensity", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1611:1\n78#2,5:1612\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n*L\n1600#1:1612,5\n*E\n"})
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f34747a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.unit.e f34748b = androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null);

    public static final void b(@qd.l l0 l0Var, @qd.l l0 l0Var2) throws Throwable {
        l0Var.Z0(l0Var.W().size(), l0Var2);
    }

    @qd.l
    public static final z1 c(@qd.l l0 l0Var) {
        z1 z1VarK0 = l0Var.K0();
        if (z1VarK0 != null) {
            return z1VarK0;
        }
        throw androidx.compose.ui.autofill.a.a("LayoutNode should be attached to an owner");
    }

    public static final <T> T d(@qd.l l0 l0Var, @qd.l Function0<? extends T> function0) throws Throwable {
        try {
            return function0.invoke();
        } catch (Throwable th) {
            l0Var.d2(th);
            throw null;
        }
    }
}