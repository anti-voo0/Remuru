package androidx.navigation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavOptionsBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "Landroidx/navigation/c3;", "", "Lkotlin/ExtensionFunctionType;", "optionsBuilder", "Landroidx/navigation/y2;", "a", "(Lkotlin/jvm/functions/Function1;)Landroidx/navigation/y2;", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d3 {
    @qd.l
    public static final y2 a(@qd.l Function1<? super c3, Unit> optionsBuilder) {
        Intrinsics.p(optionsBuilder, "optionsBuilder");
        c3 c3Var = new c3();
        optionsBuilder.invoke(c3Var);
        return c3Var.e();
    }
}