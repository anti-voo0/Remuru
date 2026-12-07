package x2;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import qd.l;

/* JADX INFO: compiled from: ViewModelProviderImpl.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/lifecycle/g2;", "VM", "Landroidx/lifecycle/k2$c;", "factory", "Lkotlin/reflect/KClass;", "modelClass", "Lx2/a;", "extras", "a", "(Landroidx/lifecycle/k2$c;Lkotlin/reflect/KClass;Lx2/a;)Landroidx/lifecycle/g2;", "lifecycle-viewmodel_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k {
    @l
    public static final <VM extends g2> VM a(@l k2.c factory, @l KClass<VM> modelClass, @l a extras) {
        Intrinsics.p(factory, "factory");
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(extras, "extras");
        try {
            try {
                return (VM) factory.create(modelClass, extras);
            } catch (AbstractMethodError unused) {
                return (VM) factory.create(JvmClassMappingKt.e(modelClass));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) factory.create(JvmClassMappingKt.e(modelClass), extras);
        }
    }
}