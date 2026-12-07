package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.lifecycle.a0;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.o2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import x2.a;

/* JADX INFO: compiled from: ViewModel.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001aI\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/g2;", "VM", "Landroidx/lifecycle/o2;", "viewModelStoreOwner", "", "key", "Landroidx/lifecycle/k2$c;", "factory", "a", "(Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;", "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/Class;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;", "Lx2/a;", "extras", "c", "(Ljava/lang/Class;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;", "lifecycle-viewmodel-compose_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt")
final /* synthetic */ class n {
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by viewModel that takes CreationExtras")
    @q
    public static final <VM extends g2> VM a(o2 o2Var, String str, k2.c cVar, h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0 && b.f46991a.c(h0Var, 6) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        Intrinsics.P();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by viewModel that takes CreationExtras")
    @q
    public static final /* synthetic */ g2 b(Class cls, o2 o2Var, String str, k2.c cVar, h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0 && (o2Var = b.f46991a.c(h0Var, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        o2 o2Var2 = o2Var;
        String str2 = (i11 & 4) != 0 ? null : str;
        k2.c cVar2 = (i11 & 8) != 0 ? null : cVar;
        if (j0.G()) {
            j0.Q(-1252471378, i10, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.android.kt:80)");
        }
        g2 g2VarB = m.b(o2Var2, JvmClassMappingKt.i(cls), str2, cVar2, null, 8, null);
        if (j0.G()) {
            j0.P();
        }
        return g2VarB;
    }

    @qd.l
    @q
    public static final <VM extends g2> VM c(@qd.l Class<VM> cls, @qd.m o2 o2Var, @qd.m String str, @qd.m k2.c cVar, @qd.m x2.a aVar, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0 && (o2Var = b.f46991a.c(h0Var, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            cVar = null;
        }
        if ((i11 & 16) != 0) {
            aVar = o2Var instanceof a0 ? ((a0) o2Var).getDefaultViewModelCreationExtras() : a.b.f119643c;
        }
        if (j0.G()) {
            j0.Q(-1566358618, i10, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.android.kt:118)");
        }
        VM vm = (VM) m.a(o2Var, JvmClassMappingKt.i(cls), str, cVar, aVar);
        if (j0.G()) {
            j0.P();
        }
        return vm;
    }
}