package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.lifecycle.a0;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.o2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import x2.a;

/* JADX INFO: compiled from: ViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aH\u0010\n\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aM\u0010\u0013\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0019\b\b\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0002\b\u0011H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001aM\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/lifecycle/g2;", "VM", "Landroidx/lifecycle/o2;", "viewModelStoreOwner", "", "key", "Landroidx/lifecycle/k2$c;", "factory", "Lx2/a;", "extras", "c", "(Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;", "Lkotlin/reflect/KClass;", "modelClass", "e", "(Lkotlin/reflect/KClass;Landroidx/lifecycle/o2;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "initializer", "d", "(Landroidx/lifecycle/o2;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/lifecycle/g2;", "a", "(Landroidx/lifecycle/o2;Lkotlin/reflect/KClass;Ljava/lang/String;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/g2;", "lifecycle-viewmodel-compose_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/lifecycle/viewmodel/compose/ViewModelKt")
@SourceDebugExtension({"SMAP\nViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,175:1\n32#2:176\n69#2,2:177\n*S KotlinDebug\n*F\n+ 1 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n*L\n138#1:176\n138#1:177,2\n*E\n"})
final /* synthetic */ class m {
    @qd.l
    public static final <VM extends g2> VM a(@qd.l o2 o2Var, @qd.l KClass<VM> kClass, @qd.m String str, @qd.m k2.c cVar, @qd.l x2.a aVar) {
        k2 k2VarA = cVar != null ? k2.f46849b.a(o2Var.getViewModelStore(), cVar, aVar) : o2Var instanceof a0 ? k2.f46849b.a(o2Var.getViewModelStore(), ((a0) o2Var).getDefaultViewModelProviderFactory(), aVar) : k2.b.d(k2.f46849b, o2Var, null, null, 6, null);
        return str != null ? (VM) k2VarA.e(str, kClass) : (VM) k2VarA.f(kClass);
    }

    public static g2 b(o2 o2Var, KClass kClass, String str, k2.c cVar, x2.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            cVar = null;
        }
        if ((i10 & 8) != 0) {
            aVar = o2Var instanceof a0 ? ((a0) o2Var).getDefaultViewModelCreationExtras() : a.b.f119643c;
        }
        return a(o2Var, kClass, str, cVar, aVar);
    }

    @q
    public static final <VM extends g2> VM c(o2 o2Var, String str, k2.c cVar, x2.a aVar, h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0 && (o2Var = b.f46991a.c(h0Var, 6)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        if ((i11 & 8) != 0) {
            if (o2Var instanceof a0) {
                ((a0) o2Var).getDefaultViewModelCreationExtras();
            } else {
                a.b bVar = a.b.f119643c;
            }
        }
        Intrinsics.P();
        throw null;
    }

    @q
    public static final <VM extends g2> VM d(o2 o2Var, String str, Function1<? super x2.a, ? extends VM> function1, h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0 && b.f46991a.c(h0Var, 6) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @q
    public static final <VM extends g2> VM e(@qd.l KClass<VM> kClass, @qd.m o2 o2Var, @qd.m String str, @qd.m k2.c cVar, @qd.m x2.a aVar, @qd.m h0 h0Var, int i10, int i11) {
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
            j0.Q(1673618944, i10, -1, "androidx.lifecycle.viewmodel.compose.viewModel (ViewModel.kt:105)");
        }
        VM vm = (VM) a(o2Var, kClass, str, cVar, aVar);
        if (j0.G()) {
            j0.P();
        }
        return vm;
    }
}