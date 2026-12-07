package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Indication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/foundation/w3;", "indication", "e", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "d", "()Landroidx/compose/runtime/g6;", "LocalIndication", "", "b", "Ljava/lang/String;", "RememberUpdatedInstanceDeprecationMessage", "c", "IndicationInstanceDeprecationMessage", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,348:1\n110#2:349\n1047#3,6:350\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n182#1:349\n179#1:350,6\n*E\n"})
public final class a4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f7790b = "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f7791c = "IndicationInstance has been deprecated along with the rememberUpdatedInstance that returns it. Indication implementations should instead use Modifier.Node APIs, and should be returned from IndicationNodeFactory#create. For a migration guide and background information, please visit developer.android.com";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<w3> f7789a = androidx.compose.runtime.y0.l(null, new y3(), 1, null);

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n1#1,156:1\n183#2,4:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f7792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3 f7793c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.compose.foundation.interaction.h hVar, w3 w3Var) {
            super(1);
            this.f7792b = hVar;
            this.f7793c = w3Var;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("indication");
            n2Var.b().c("interactionSource", this.f7792b);
            n2Var.b().c("indication", this.f7793c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    public static w3 a() {
        return n2.f12239a;
    }

    private static final w3 c() {
        return n2.f12239a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<w3> d() {
        return f7789a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.m final w3 w3Var) {
        if (w3Var == null) {
            return g0Var;
        }
        if (w3Var instanceof e4) {
            return g0Var.w3(new c4(hVar, (e4) w3Var));
        }
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new a(hVar, w3Var) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.foundation.z3
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return a4.f(w3Var, hVar, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9068, key = -353972293, startOffset = 8869)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 f(w3 w3Var, androidx.compose.foundation.interaction.h hVar, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-353972293);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-353972293, i10, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
        }
        x3 x3VarB = w3Var.b(hVar, h0Var, 0);
        boolean zM = h0Var.M(x3VarB);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new b4(x3VarB);
            h0Var.h0(objR0);
        }
        b4 b4Var = (b4) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return b4Var;
    }
}