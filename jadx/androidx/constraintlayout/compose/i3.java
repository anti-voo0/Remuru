package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "from", "to", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/h3;", "", "Lkotlin/ExtensionFunctionType;", "content", "Landroidx/constraintlayout/compose/d3;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/d3;", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class i3 {
    @s0
    @qd.l
    public static final d3 a(@qd.l String str, @qd.l String str2, @qd.l Function1<? super h3, Unit> function1) {
        h3 h3Var = new h3(str, str2);
        function1.invoke(h3Var);
        return new f3(h3Var.g());
    }

    public static /* synthetic */ d3 b(String str, String str2, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "start";
        }
        if ((i10 & 2) != 0) {
            str2 = "end";
        }
        return a(str, str2, function1);
    }
}