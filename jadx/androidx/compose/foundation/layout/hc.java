package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\u0004\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/layout/qa;", "insets", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;", "j", "l", "i", "Landroidx/compose/foundation/layout/ic;", "a", "Landroidx/compose/foundation/layout/ic;", "startCalc", "b", "endCalc", "Landroidx/compose/foundation/layout/va;", "c", "Landroidx/compose/foundation/layout/va;", "topCalc", "d", "bottomCalc", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,292:1\n110#2:293\n110#2:294\n110#2:295\n110#2:296\n*S KotlinDebug\n*F\n+ 1 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n52#1:293\n86#1:294\n114#1:295\n140#1:296\n*E\n"})
public final class hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final ic f10037a = new dc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final ic f10038b = new ec();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final va f10039c = new fc();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final va f10040d = new gc();

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,156:1\n141#2,3:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ qa f10041b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(qa qaVar) {
            super(1);
            this.f10041b = qaVar;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("insetsBottomHeight");
            n2Var.b().c("insets", this.f10041b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,156:1\n87#2,3:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ qa f10042b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(qa qaVar) {
            super(1);
            this.f10042b = qaVar;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("insetsEndWidth");
            n2Var.b().c("insets", this.f10042b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,156:1\n53#2,3:157\n*E\n"})
    public static final class c extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ qa f10043b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(qa qaVar) {
            super(1);
            this.f10043b = qaVar;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("insetsStartWidth");
            n2Var.b().c("insets", this.f10043b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,156:1\n115#2,3:157\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ qa f10044b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(qa qaVar) {
            super(1);
            this.f10044b = qaVar;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("insetsTopHeight");
            n2Var.b().c("insets", this.f10044b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    public static int a(qa qaVar, androidx.compose.ui.unit.e eVar) {
        return qaVar.c(eVar);
    }

    public static int b(qa qaVar, androidx.compose.ui.unit.e eVar) {
        return qaVar.a(eVar);
    }

    private static final int e(qa qaVar, androidx.compose.ui.unit.e eVar) {
        return qaVar.c(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(qa qaVar, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
        return xVar == androidx.compose.ui.unit.x.Rtl ? qaVar.d(eVar, xVar) : qaVar.b(eVar, xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(qa qaVar, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? qaVar.d(eVar, xVar) : qaVar.b(eVar, xVar);
    }

    private static final int h(qa qaVar, androidx.compose.ui.unit.e eVar) {
        return qaVar.a(eVar);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, @qd.l qa qaVar) {
        return g0Var.w3(new b2(qaVar, androidx.compose.ui.platform.l2.e() ? new a(qaVar) : androidx.compose.ui.platform.l2.b(), f10040d));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l qa qaVar) {
        return g0Var.w3(new f2(qaVar, androidx.compose.ui.platform.l2.e() ? new b(qaVar) : androidx.compose.ui.platform.l2.b(), f10038b));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, @qd.l qa qaVar) {
        return g0Var.w3(new f2(qaVar, androidx.compose.ui.platform.l2.e() ? new c(qaVar) : androidx.compose.ui.platform.l2.b(), f10037a));
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, @qd.l qa qaVar) {
        return g0Var.w3(new b2(qaVar, androidx.compose.ui.platform.l2.e() ? new d(qaVar) : androidx.compose.ui.platform.l2.b(), f10039c));
    }
}