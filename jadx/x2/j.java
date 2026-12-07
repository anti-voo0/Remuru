package x2;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import qd.l;

/* JADX INFO: compiled from: ViewModelProviderImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"Lx2/j;", "", "Landroidx/lifecycle/n2;", "store", "Landroidx/lifecycle/k2$c;", "factory", "Lx2/a;", "defaultExtras", "<init>", "(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)V", "Landroidx/lifecycle/g2;", "T", "Lkotlin/reflect/KClass;", "modelClass", "", "key", "d", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Landroidx/lifecycle/g2;", "a", "Landroidx/lifecycle/n2;", "b", "Landroidx/lifecycle/k2$c;", "c", "Lx2/a;", "Ly2/f;", "Ly2/f;", "lock", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/ViewModelProviderImpl\n+ 2 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n*L\n1#1,85:1\n38#2:86\n23#3:87\n*S KotlinDebug\n*F\n+ 1 ViewModelProviderImpl.kt\nandroidx/lifecycle/viewmodel/ViewModelProviderImpl\n*L\n48#1:86\n48#1:87\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final n2 f119649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final k2.c f119650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final a f119651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final y2.f f119652d;

    public j(@l n2 store, @l k2.c factory, @l a defaultExtras) {
        Intrinsics.p(store, "store");
        Intrinsics.p(factory, "factory");
        Intrinsics.p(defaultExtras, "defaultExtras");
        this.f119649a = store;
        this.f119650b = factory;
        this.f119651c = defaultExtras;
        this.f119652d = new y2.f();
    }

    public static /* synthetic */ g2 e(j jVar, KClass kClass, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = y2.j.f119817a.f(kClass);
        }
        return jVar.d(kClass, str);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @l
    public final <T extends g2> T d(@l KClass<T> modelClass, @l String key) {
        T t10;
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(key, "key");
        synchronized (this.f119652d) {
            try {
                t10 = (T) this.f119649a.b(key);
                if (modelClass.M(t10)) {
                    Object obj = this.f119650b;
                    if (obj instanceof k2.e) {
                        Intrinsics.m(t10);
                        ((k2.e) obj).b(t10);
                    }
                    Intrinsics.n(t10, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    f fVar = new f(this.f119651c);
                    fVar.c(k2.f46850c, key);
                    t10 = (T) k.a(this.f119650b, modelClass, fVar);
                    this.f119649a.d(key, t10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }
}