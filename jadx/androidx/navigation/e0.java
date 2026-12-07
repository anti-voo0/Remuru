package androidx.navigation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NamedNavArgument.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "name", "Lkotlin/Function1;", "Landroidx/navigation/l0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/c0;", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/c0;", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NamedNavArgumentKt")
final /* synthetic */ class e0 {
    @qd.l
    public static final c0 a(@qd.l String name, @qd.l Function1<? super l0, Unit> builder) {
        Intrinsics.p(name, "name");
        Intrinsics.p(builder, "builder");
        l0 l0Var = new l0();
        builder.invoke(l0Var);
        return new c0(name, l0Var.a());
    }
}