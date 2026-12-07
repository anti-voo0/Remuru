package h3;

import androidx.annotation.c1;
import androidx.paging.q1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LogUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"Landroidx/paging/q1;", "mediatorStates", "Lkotlin/Function0;", "", "log", "a", "(Landroidx/paging/q1;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    @l
    public static final String a(@m q1 q1Var, @l Function0<String> log) {
        Intrinsics.p(log, "log");
        String strInvoke = log.invoke();
        if (q1Var != null) {
            strInvoke = strInvoke + "|   mediatorLoadStates: " + q1Var + '\n';
        }
        return StringsKt.x(strInvoke + "|)", null, 1, null);
    }
}