package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TransitionScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J0\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\u00072\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/constraintlayout/compose/j1;", "Landroidx/constraintlayout/compose/g;", "", "Landroidx/constraintlayout/compose/q;", "targets", "<init>", "([Landroidx/constraintlayout/compose/q;)V", "", "frame", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/i1;", "", "Lkotlin/ExtensionFunctionType;", "keyFrameContent", "g", "(ILkotlin/jvm/functions/Function1;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@s0
public final class j1 extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f38094g = 0;

    public j1(@qd.l q... qVarArr) {
        super((q[]) Arrays.copyOf(qVarArr, qVarArr.length), null);
    }

    public final void g(@androidx.annotation.g0(from = 0, to = 100) int i10, @qd.l Function1<? super i1, Unit> function1) {
        i1 i1Var = new i1();
        function1.invoke(i1Var);
        d().Q(new androidx.constraintlayout.core.parser.g(i10));
        i1Var.f(e());
    }
}