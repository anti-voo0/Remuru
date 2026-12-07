package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayoutTag.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0017\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\f\u001a\u0004\u0018\u00010\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/ui/g0;", "", "layoutId", "tag", "c", "(Landroidx/compose/ui/g0;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/e1;", "", "b", "(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;", "constraintLayoutTag", "a", "constraintLayoutId", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraintLayoutTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayoutTag.kt\nandroidx/constraintlayout/compose/ConstraintLayoutTagKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,86:1\n135#2:87\n*S KotlinDebug\n*F\n+ 1 ConstraintLayoutTag.kt\nandroidx/constraintlayout/compose/ConstraintLayoutTagKt\n*L\n46#1:87\n*E\n"})
public final class y {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 ConstraintLayoutTag.kt\nandroidx/constraintlayout/compose/ConstraintLayoutTagKt\n*L\n1#1,178:1\n47#2,3:179\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f38505b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f38505b = str;
        }

        public final void d(@qd.l androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("constraintLayoutId");
            n2Var.e(this.f38505b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    @qd.m
    public static final Object a(@qd.l androidx.compose.ui.layout.e1 e1Var) {
        Object objI = e1Var.i();
        z zVar = objI instanceof z ? (z) objI : null;
        if (zVar != null) {
            return zVar.b();
        }
        return null;
    }

    @qd.m
    public static final Object b(@qd.l androidx.compose.ui.layout.e1 e1Var) {
        Object objI = e1Var.i();
        z zVar = objI instanceof z ? (z) objI : null;
        if (zVar != null) {
            return zVar.a();
        }
        return null;
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l String str, @qd.m String str2) {
        if (str2 == null) {
            return androidx.compose.ui.layout.n0.b(g0Var, str);
        }
        return g0Var.w3(new x(str2, str, androidx.compose.ui.platform.l2.e() ? new a(str) : androidx.compose.ui.platform.l2.b()));
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return c(g0Var, str, str2);
    }
}