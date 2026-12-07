package androidx.navigation;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavGraphBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aD\u0010\f\u001a\u00020\u0006*\u00020\u00052\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Landroidx/navigation/u3;", "", "id", "startDestination", "Lkotlin/Function1;", "Landroidx/navigation/i2;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/g2;", "a", "(Landroidx/navigation/u3;IILkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "b", "(Landroidx/navigation/i2;IILkotlin/jvm/functions/Function1;)V", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavGraphBuilderKt")
final /* synthetic */ class l2 {
    @Deprecated(message = "Use routes to build your NavGraph instead", replaceWith = @ReplaceWith(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    @qd.l
    public static final g2 a(@qd.l u3 u3Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, i10, i11);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    @Deprecated(message = "Use routes to build your nested NavGraph instead", replaceWith = @ReplaceWith(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void b(@qd.l i2 i2Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(builder, "builder");
        i2 i2Var2 = new i2(i2Var.v(), i10, i11);
        builder.invoke(i2Var2);
        i2Var.u(i2Var2);
    }

    public static /* synthetic */ g2 c(u3 u3Var, int i10, int i11, Function1 builder, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, i10, i11);
        builder.invoke(i2Var);
        return i2Var.d();
    }
}