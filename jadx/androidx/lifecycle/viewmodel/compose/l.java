package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.q;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.o2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/lifecycle/viewmodel/compose/m", "androidx/lifecycle/viewmodel/compose/n"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class l {
    @qd.l
    public static final <VM extends g2> VM a(@qd.l o2 o2Var, @qd.l KClass<VM> kClass, @qd.m String str, @qd.m k2.c cVar, @qd.l x2.a aVar) {
        return (VM) m.a(o2Var, kClass, str, cVar, aVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by viewModel that takes CreationExtras")
    @q
    public static final /* synthetic */ <VM extends g2> VM c(o2 o2Var, String str, k2.c cVar, h0 h0Var, int i10, int i11) {
        n.a(o2Var, str, cVar, h0Var, i10, i11);
        throw null;
    }

    @q
    public static final /* synthetic */ <VM extends g2> VM d(o2 o2Var, String str, k2.c cVar, x2.a aVar, h0 h0Var, int i10, int i11) {
        m.c(o2Var, str, cVar, aVar, h0Var, i10, i11);
        throw null;
    }

    @q
    public static final /* synthetic */ <VM extends g2> VM e(o2 o2Var, String str, Function1<? super x2.a, ? extends VM> function1, h0 h0Var, int i10, int i11) {
        m.d(o2Var, str, function1, h0Var, i10, i11);
        throw null;
    }

    @qd.l
    @q
    public static final <VM extends g2> VM g(@qd.l Class<VM> cls, @qd.m o2 o2Var, @qd.m String str, @qd.m k2.c cVar, @qd.m x2.a aVar, @qd.m h0 h0Var, int i10, int i11) {
        return (VM) n.c(cls, o2Var, str, cVar, aVar, h0Var, i10, i11);
    }

    @qd.l
    @q
    public static final <VM extends g2> VM h(@qd.l KClass<VM> kClass, @qd.m o2 o2Var, @qd.m String str, @qd.m k2.c cVar, @qd.m x2.a aVar, @qd.m h0 h0Var, int i10, int i11) {
        return (VM) m.e(kClass, o2Var, str, cVar, aVar, h0Var, i10, i11);
    }
}