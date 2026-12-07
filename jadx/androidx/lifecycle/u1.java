package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.lifecycle.k2;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: SavedStateViewModelFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0003\u0010\tB%\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0003\u0010\fJ/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J-\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\rH\u0017¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/lifecycle/u1;", "Landroidx/lifecycle/k2$e;", "Landroidx/lifecycle/k2$c;", "<init>", "()V", "Landroid/app/Application;", "application", "Landroidx/savedstate/m;", "owner", "(Landroid/app/Application;Landroidx/savedstate/m;)V", "Landroid/os/Bundle;", "defaultArgs", "(Landroid/app/Application;Landroidx/savedstate/m;Landroid/os/Bundle;)V", "Landroidx/lifecycle/g2;", "T", "Lkotlin/reflect/KClass;", "modelClass", "Lx2/a;", "extras", "create", "(Lkotlin/reflect/KClass;Lx2/a;)Landroidx/lifecycle/g2;", "Ljava/lang/Class;", "(Ljava/lang/Class;Lx2/a;)Landroidx/lifecycle/g2;", "", "key", "c", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/g2;", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "viewModel", "", "b", "(Landroidx/lifecycle/g2;)V", "Landroid/app/Application;", "Landroidx/lifecycle/k2$c;", "factory", "d", "Landroid/os/Bundle;", "Landroidx/lifecycle/d0;", "e", "Landroidx/lifecycle/d0;", "lifecycle", "Landroidx/savedstate/j;", "f", "Landroidx/savedstate/j;", "savedStateRegistry", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u1 extends k2.e implements k2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Application f46955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final k2.c f46956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Bundle f46957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private d0 f46958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.savedstate.j f46959f;

    public u1() {
        this.f46956c = new k2.a();
    }

    @Override // androidx.lifecycle.k2.e
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void b(@qd.l g2 viewModel) {
        Intrinsics.p(viewModel, "viewModel");
        if (this.f46958e != null) {
            androidx.savedstate.j jVar = this.f46959f;
            Intrinsics.m(jVar);
            d0 d0Var = this.f46958e;
            Intrinsics.m(d0Var);
            b0.a(viewModel, jVar, d0Var);
        }
    }

    @qd.l
    public final <T extends g2> T c(@qd.l String key, @qd.l Class<T> modelClass) {
        Application application;
        Intrinsics.p(key, "key");
        Intrinsics.p(modelClass, "modelClass");
        d0 d0Var = this.f46958e;
        if (d0Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = b.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || this.f46955b == null) ? v1.c(modelClass, v1.f46990b) : v1.c(modelClass, v1.f46989a);
        if (constructorC == null) {
            return this.f46955b != null ? (T) this.f46956c.create(modelClass) : (T) k2.d.f46858b.a().create(modelClass);
        }
        androidx.savedstate.j jVar = this.f46959f;
        Intrinsics.m(jVar);
        o1 o1VarB = b0.b(jVar, d0Var, key, this.f46957d);
        T t10 = (!zIsAssignableFrom || (application = this.f46955b) == null) ? (T) v1.d(modelClass, constructorC, o1VarB.b()) : (T) v1.d(modelClass, constructorC, application, o1VarB.b());
        t10.addCloseable("androidx.lifecycle.savedstate.vm.tag", o1VarB);
        return t10;
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public <T extends g2> T create(@qd.l KClass<T> modelClass, @qd.l x2.a extras) {
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(extras, "extras");
        return (T) create(JvmClassMappingKt.e(modelClass), extras);
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public <T extends g2> T create(@qd.l Class<T> modelClass, @qd.l x2.a extras) {
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(extras, "extras");
        String str = (String) extras.a(k2.f46850c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(p1.f46894c) == null || extras.a(p1.f46895d) == null) {
            if (this.f46958e != null) {
                return (T) c(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(k2.a.f46854h);
        boolean zIsAssignableFrom = b.class.isAssignableFrom(modelClass);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? v1.c(modelClass, v1.f46990b) : v1.c(modelClass, v1.f46989a);
        return constructorC == null ? (T) this.f46956c.create(modelClass, extras) : (!zIsAssignableFrom || application == null) ? (T) v1.d(modelClass, constructorC, p1.b(extras)) : (T) v1.d(modelClass, constructorC, application, p1.b(extras));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u1(@qd.m Application application, @qd.l androidx.savedstate.m owner) {
        this(application, owner, null);
        Intrinsics.p(owner, "owner");
    }

    @SuppressLint({"LambdaLast"})
    public u1(@qd.m Application application, @qd.l androidx.savedstate.m owner, @qd.m Bundle bundle) {
        k2.a aVar;
        Intrinsics.p(owner, "owner");
        this.f46959f = owner.getSavedStateRegistry();
        this.f46958e = owner.getLifecycle();
        this.f46957d = bundle;
        this.f46955b = application;
        if (application != null) {
            aVar = k2.a.f46852f.a(application);
        } else {
            aVar = new k2.a();
        }
        this.f46956c = aVar;
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public <T extends g2> T create(@qd.l Class<T> modelClass) {
        Intrinsics.p(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) c(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}