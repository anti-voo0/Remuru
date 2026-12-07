package y2;

import androidx.lifecycle.a0;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.o2;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import qd.l;
import x2.a;

/* JADX INFO: compiled from: ViewModelProviders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0015\u001a\u00020\u00112\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u0014\"\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010\u001f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u001e\u001a\u00020\u001b2\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u0014\"\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010!¨\u0006#"}, d2 = {"Ly2/j;", "", "<init>", "()V", "Landroidx/lifecycle/g2;", "T", "Lkotlin/reflect/KClass;", "modelClass", "", "f", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "VM", "g", "()Landroidx/lifecycle/g2;", "", "Lx2/i;", "initializers", "Landroidx/lifecycle/k2$c;", "a", "(Ljava/util/Collection;)Landroidx/lifecycle/k2$c;", "", "b", "([Lx2/i;)Landroidx/lifecycle/k2$c;", "Landroidx/lifecycle/o2;", "owner", "e", "(Landroidx/lifecycle/o2;)Landroidx/lifecycle/k2$c;", "Lx2/a;", "d", "(Landroidx/lifecycle/o2;)Lx2/a;", "extras", "c", "(Lkotlin/reflect/KClass;Lx2/a;[Lx2/i;)Landroidx/lifecycle/g2;", "Ljava/lang/String;", "VIEW_MODEL_PROVIDER_DEFAULT_KEY", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelProviders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviders.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviders\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,91:1\n37#2,2:92\n1310#3,2:94\n*S KotlinDebug\n*F\n+ 1 ViewModelProviders.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelProviders\n*L\n58#1:92,2\n85#1:94,2\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f119818b = "androidx.lifecycle.ViewModelProvider.DefaultKey";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final j f119817a = new j();

    private j() {
    }

    @l
    public final k2.c a(@l Collection<? extends x2.i<?>> initializers) {
        Intrinsics.p(initializers, "initializers");
        x2.i[] iVarArr = (x2.i[]) initializers.toArray(new x2.i[0]);
        return new x2.c((x2.i[]) Arrays.copyOf(iVarArr, iVarArr.length));
    }

    @l
    public final k2.c b(@l x2.i<?>... initializers) {
        Intrinsics.p(initializers, "initializers");
        return new x2.c((x2.i[]) Arrays.copyOf(initializers, initializers.length));
    }

    @l
    public final <VM extends g2> VM c(@l KClass<VM> modelClass, @l x2.a extras, @l x2.i<?>... initializers) {
        VM vm;
        x2.i<?> iVar;
        Function1<x2.a, T> function1B;
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(extras, "extras");
        Intrinsics.p(initializers, "initializers");
        int length = initializers.length;
        int i10 = 0;
        while (true) {
            vm = null;
            if (i10 >= length) {
                iVar = null;
                break;
            }
            iVar = initializers[i10];
            if (Intrinsics.g(iVar.a(), modelClass)) {
                break;
            }
            i10++;
        }
        if (iVar != null && (function1B = iVar.b()) != 0) {
            vm = (VM) function1B.invoke(extras);
        }
        if (vm != null) {
            return vm;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + modelClass.l()).toString());
    }

    @l
    public final x2.a d(@l o2 owner) {
        Intrinsics.p(owner, "owner");
        return owner instanceof a0 ? ((a0) owner).getDefaultViewModelCreationExtras() : a.b.f119643c;
    }

    @l
    public final k2.c e(@l o2 owner) {
        Intrinsics.p(owner, "owner");
        return owner instanceof a0 ? ((a0) owner).getDefaultViewModelProviderFactory() : d.f119811b;
    }

    @l
    public final <T extends g2> String f(@l KClass<T> modelClass) {
        Intrinsics.p(modelClass, "modelClass");
        String strL = modelClass.l();
        if (strL != null) {
            return "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strL);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @l
    public final <VM extends g2> VM g() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}