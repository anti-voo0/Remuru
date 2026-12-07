package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.k9;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.b0;
import androidx.compose.ui.node.q2;
import androidx.compose.ui.node.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StylusHandwriting.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r\"\u001a\u0010\u0014\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\n\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/g0;", "", "enabled", "showHoverIcon", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "d", "(Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "a", "F", "c", "()F", "HandwritingBoundsVerticalOffset", "b", "HandwritingBoundsHorizontalOffset", "Landroidx/compose/ui/node/s;", "Landroidx/compose/ui/node/s;", "()Landroidx/compose/ui/node/s;", "HandwritingBoundsExpansion", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,226:1\n118#2:227\n118#2:228\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n*L\n217#1:227\n218#1:228\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final s f13678c;

    static {
        float f10 = 40;
        f13676a = f10;
        float f11 = 10;
        f13677b = f11;
        f13678c = q2.a(f11, f10, f11, f10);
    }

    @qd.l
    public static final s a() {
        return f13678c;
    }

    public static final float b() {
        return f13677b;
    }

    public static final float c() {
        return f13676a;
    }

    @qd.l
    public static final g0 d(@qd.l g0 g0Var, boolean z10, boolean z11, @qd.l Function0<Unit> function0) {
        if (!z10 || !m.a()) {
            return g0Var;
        }
        if (z11) {
            g0Var = b0.c(g0Var, k9.a(), false, f13678c);
        }
        return g0Var.w3(new j(function0));
    }
}