package androidx.compose.ui;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MediaQuery.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a(\u0010\u0005\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a.\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\u00020\u0002*\u00020\n2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000e\u001a\u00020\u0002*\u00020\r2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\"&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019²\u0006\u001d\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/o0;", "", "Lkotlin/ExtensionFunctionType;", "query", "h", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Z", "Landroidx/compose/runtime/d9;", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "Landroidx/compose/runtime/s0;", "f", "(Landroidx/compose/runtime/s0;Lkotlin/jvm/functions/Function1;)Z", "Landroidx/compose/ui/node/h;", "g", "(Landroidx/compose/ui/node/h;Lkotlin/jvm/functions/Function1;)Z", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "d", "()Landroidx/compose/runtime/g6;", "e", "()V", "LocalUiMediaScope", "currentQuery", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.kt\nandroidx/compose/ui/MediaQueryKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,294:1\n75#2:295\n75#2:296\n1047#3,6:297\n85#4:303\n*S KotlinDebug\n*F\n+ 1 MediaQuery.kt\nandroidx/compose/ui/MediaQueryKt\n*L\n233#1:295\n253#1:296\n256#1:297,6\n254#1:303\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<o0> f32021a = y0.p(a.f32022b);

    /* JADX INFO: compiled from: MediaQuery.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/o0;", "d", "()Landroidx/compose/ui/o0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<o0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f32022b = new a(0);

        a() {
            super(0);
        }

        public final o0 d() {
            throw new IllegalStateException("CompositionLocal LocalUiMediaScope not present");
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ o0 invoke() {
            d();
            throw null;
        }
    }

    /* JADX INFO: compiled from: MediaQuery.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f32023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<Function1<o0, Boolean>> f32024c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(o0 o0Var, d9<? extends Function1<? super o0, Boolean>> d9Var) {
            super(0);
            this.f32023b = o0Var;
            this.f32024c = d9Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return (Boolean) f0.a(this.f32024c).invoke(this.f32023b);
        }
    }

    public static final Function1 a(d9 d9Var) {
        return (Function1) d9Var.getValue();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10373, key = -287752256, startOffset = 10116)
    @qd.l
    @s
    @androidx.compose.runtime.q
    public static final d9<Boolean> b(@qd.l Function1<? super o0, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-287752256, i10, -1, "androidx.compose.ui.derivedMediaQuery (MediaQuery.kt:251)");
        }
        o0 o0Var = (o0) h0Var.f0(f32021a);
        d9 d9VarW = t8.w(function1, h0Var, i10 & 14);
        boolean zM = h0Var.M(o0Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = t8.e(new b(o0Var, d9VarW));
            h0Var.h0(objR0);
        }
        d9<Boolean> d9Var = (d9) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9Var;
    }

    private static final Function1<o0, Boolean> c(d9<? extends Function1<? super o0, Boolean>> d9Var) {
        return (Function1) d9Var.getValue();
    }

    @qd.l
    public static final g6<o0> d() {
        return f32021a;
    }

    @s
    public static /* synthetic */ void e() {
    }

    @s
    public static final boolean f(@qd.l s0 s0Var, @qd.l Function1<? super o0, Boolean> function1) {
        return function1.invoke(s0Var.T(f32021a)).booleanValue();
    }

    @s
    public static final boolean g(@qd.l androidx.compose.ui.node.h hVar, @qd.l Function1<? super o0, Boolean> function1) {
        return function1.invoke(androidx.compose.ui.node.i.a(hVar, f32021a)).booleanValue();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9291, key = 1936917258, startOffset = 9197)
    @j6
    @s
    @androidx.compose.runtime.q
    public static final boolean h(@qd.l Function1<? super o0, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1936917258, i10, -1, "androidx.compose.ui.mediaQuery (MediaQuery.kt:232)");
        }
        boolean zBooleanValue = function1.invoke(h0Var.f0(f32021a)).booleanValue();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zBooleanValue;
    }
}