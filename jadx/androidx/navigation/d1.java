package androidx.navigation;

import android.content.Intent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, d2 = {"Landroidx/navigation/y0;", "", "id", "startDestination", "Lkotlin/Function1;", "Landroidx/navigation/i2;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/g2;", "b", "(Landroidx/navigation/y0;IILkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "Landroid/content/Intent;", "intent", "Landroidx/navigation/y1;", "a", "(Landroid/content/Intent;)Landroidx/navigation/y1;", "navigation-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavControllerKt")
@SourceDebugExtension({"SMAP\nNavController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavController.android.kt\nandroidx/navigation/NavControllerKt__NavController_androidKt\n+ 2 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilderKt__NavGraphBuilder_androidKt\n*L\n1#1,1206:1\n48#2:1207\n*S KotlinDebug\n*F\n+ 1 NavController.android.kt\nandroidx/navigation/NavControllerKt__NavController_androidKt\n*L\n1202#1:1207\n*E\n"})
final /* synthetic */ class d1 {
    @qd.l
    public static final y1 a(@qd.l Intent intent) {
        Intrinsics.p(intent, "intent");
        return new y1(intent.getData(), intent.getAction(), intent.getType());
    }

    @Deprecated(message = "Use routes to create your NavGraph instead", replaceWith = @ReplaceWith(expression = "createGraph(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    @qd.l
    public static final g2 b(@qd.l y0 y0Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), i10, i11);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static /* synthetic */ g2 c(y0 y0Var, int i10, int i11, Function1 builder, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), i10, i11);
        builder.invoke(i2Var);
        return i2Var.d();
    }
}