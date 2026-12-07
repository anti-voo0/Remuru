package x2;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: InitializerViewModelFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a>\u0010\f\u001a\u00020\u0002\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\b*\u00020\u00012\u0019\b\b\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lkotlin/Function1;", "Lx2/d;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/lifecycle/k2$c;", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/k2$c;", "Landroidx/lifecycle/g2;", "VM", "Lx2/a;", "initializer", "a", "(Lx2/d;Lkotlin/jvm/functions/Function1;)V", "lifecycle-viewmodel_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "InitializerViewModelFactoryKt")
public final class e {
    public static final <VM extends g2> void a(d dVar, Function1<? super a, ? extends VM> initializer) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(initializer, "initializer");
        Intrinsics.P();
        throw null;
    }

    @l
    public static final k2.c b(@l Function1<? super d, Unit> builder) {
        Intrinsics.p(builder, "builder");
        d dVar = new d();
        builder.invoke(dVar);
        return dVar.b();
    }
}