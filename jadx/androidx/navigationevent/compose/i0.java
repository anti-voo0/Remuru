package androidx.navigationevent.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.y1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RememberNavigationEventState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/navigationevent/g;", "T", "currentInfo", "", "backInfo", "forwardInfo", "Landroidx/navigationevent/compose/d0;", "b", "(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/h0;II)Landroidx/navigationevent/compose/d0;", "navigationevent-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberNavigationEventState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberNavigationEventState.kt\nandroidx/navigationevent/compose/RememberNavigationEventStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,54:1\n1282#2,6:55\n1282#2,6:61\n*S KotlinDebug\n*F\n+ 1 RememberNavigationEventState.kt\nandroidx/navigationevent/compose/RememberNavigationEventStateKt\n*L\n46#1:55,6\n47#1:61,6\n*E\n"})
public final class i0 {
    @qd.l
    @androidx.compose.runtime.q
    public static final <T extends androidx.navigationevent.g> d0<T> b(@qd.l final T t10, @qd.m final List<? extends T> list, @qd.m final List<? extends T> list2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        if ((i11 & 4) != 0) {
            list2 = EmptyList.f107855a;
        }
        if (j0.G()) {
            j0.Q(116613162, i10, -1, "androidx.navigationevent.compose.rememberNavigationEventState (RememberNavigationEventState.kt:44)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new d0(t10, list, list2);
            h0Var.h0(objR0);
        }
        final d0<T> d0Var = (d0) objR0;
        boolean zT0 = ((((i10 & 14) ^ 6) > 4 && h0Var.t0(t10)) || (i10 & 6) == 4) | h0Var.t0(list) | h0Var.t0(list2);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == aVar.a()) {
            objR02 = new Function0() { // from class: androidx.navigationevent.compose.h0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return i0.c(d0Var, t10, list, list2);
                }
            };
            h0Var.h0(objR02);
        }
        y1.m((Function0) objR02, h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(d0 d0Var, androidx.navigationevent.g gVar, List list, List list2) {
        d0Var.g(gVar);
        d0Var.f(list);
        d0Var.h(list2);
        return Unit.f107790a;
    }
}