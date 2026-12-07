package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\"&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u0012\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\b\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/g0;", "h", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/g6;", "", "a", "Landroidx/compose/runtime/g6;", "d", "()Landroidx/compose/runtime/g6;", "e", "()V", "LocalMinimumInteractiveComponentEnforcement", "b", "f", "g", "LocalMinimumTouchTargetEnforcement", "Landroidx/compose/ui/unit/m;", "c", "J", "minimumInteractiveComponentSize", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material/InteractiveComponentSizeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,172:1\n113#2:173\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material/InteractiveComponentSizeKt\n*L\n171#1:173\n*E\n"})
public final class ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<Boolean> f16848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<Boolean> f16849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f16850c;

    static {
        androidx.compose.runtime.e9 e9Var = new androidx.compose.runtime.e9(new dc(), null);
        f16848a = e9Var;
        f16849b = e9Var;
        float f10 = 48;
        f16850c = androidx.compose.ui.unit.j.b(f10, f10);
    }

    public static /* synthetic */ boolean a() {
        return true;
    }

    private static final boolean b() {
        return true;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<Boolean> d() {
        return f16848a;
    }

    @ga
    public static /* synthetic */ void e() {
    }

    @qd.l
    public static final androidx.compose.runtime.g6<Boolean> f() {
        return f16849b;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use LocalMinimumInteractiveComponentEnforcement instead.", replaceWith = @ReplaceWith(expression = "LocalMinimumInteractiveComponentEnforcement", imports = {}))
    @ga
    public static /* synthetic */ void g() {
    }

    @qd.l
    public static final androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var) {
        return g0Var.w3(ld.f18052c);
    }
}