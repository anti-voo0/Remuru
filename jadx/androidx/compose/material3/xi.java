package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/g0;", "j", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/u;", "a", "Landroidx/compose/ui/layout/u;", "i", "()Landroidx/compose/ui/layout/u;", "MinimumInteractiveTopAlignmentLine", "Landroidx/compose/ui/layout/t3;", "b", "Landroidx/compose/ui/layout/t3;", "h", "()Landroidx/compose/ui/layout/t3;", "MinimumInteractiveLeftAlignmentLine", "Landroidx/compose/runtime/g6;", "", "c", "Landroidx/compose/runtime/g6;", "e", "()Landroidx/compose/runtime/g6;", "f", "()V", "LocalMinimumInteractiveComponentEnforcement", "Landroidx/compose/ui/unit/i;", "d", "g", "LocalMinimumInteractiveComponentSize", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInteractiveComponentSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/InteractiveComponentSizeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,200:1\n113#2:201\n*S KotlinDebug\n*F\n+ 1 InteractiveComponentSize.kt\nandroidx/compose/material3/InteractiveComponentSizeKt\n*L\n198#1:201\n*E\n"})
public final class xi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.u f28906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.t3 f28907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<Boolean> f28908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.unit.i> f28909d;

    /* JADX INFO: compiled from: InteractiveComponentSize.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28910a = new a();

        a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer i(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return i(num.intValue(), num2.intValue());
        }
    }

    /* JADX INFO: compiled from: InteractiveComponentSize.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28911a = new b();

        b() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer i(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return i(num.intValue(), num2.intValue());
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f28906a = new androidx.compose.ui.layout.u(b.f28911a, defaultConstructorMarker);
        f28907b = new androidx.compose.ui.layout.t3(a.f28910a, defaultConstructorMarker);
        f28908c = new androidx.compose.runtime.e9(new vi(), defaultConstructorMarker);
        f28909d = new androidx.compose.runtime.e9(new wi(), defaultConstructorMarker);
    }

    public static /* synthetic */ boolean b() {
        return true;
    }

    private static final boolean c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.i d() {
        return androidx.compose.ui.unit.i.d(48);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<Boolean> e() {
        return f28908c;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use LocalMinimumInteractiveComponentSize with 0.dp to turn off enforcement instead.", replaceWith = @ReplaceWith(expression = "LocalMinimumInteractiveComponentSize", imports = {}))
    @af
    public static /* synthetic */ void f() {
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.unit.i> g() {
        return f28909d;
    }

    @qd.l
    public static final androidx.compose.ui.layout.t3 h() {
        return f28907b;
    }

    @qd.l
    public static final androidx.compose.ui.layout.u i() {
        return f28906a;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var) {
        return g0Var.w3(dk.f21437c);
    }
}