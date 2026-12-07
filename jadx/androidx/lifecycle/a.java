package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.c1;
import androidx.lifecycle.k2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractSavedStateViewModelFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use `viewModelFactory` or implement `ViewModelProvider.Factory`, combined with `CreationExtras.createSavedStateHandle()`.")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0003\u0010\tJ/\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0016J7\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%¨\u0006&"}, d2 = {"Landroidx/lifecycle/a;", "Landroidx/lifecycle/k2$e;", "Landroidx/lifecycle/k2$c;", "<init>", "()V", "Landroidx/savedstate/m;", "owner", "Landroid/os/Bundle;", "defaultArgs", "(Landroidx/savedstate/m;Landroid/os/Bundle;)V", "Landroidx/lifecycle/g2;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "c", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/g2;", "Lx2/a;", "extras", "create", "(Ljava/lang/Class;Lx2/a;)Landroidx/lifecycle/g2;", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "Landroidx/lifecycle/m1;", "handle", "d", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/m1;)Landroidx/lifecycle/g2;", "viewModel", "", "b", "(Landroidx/lifecycle/g2;)V", "Landroidx/savedstate/j;", "Landroidx/savedstate/j;", "savedStateRegistry", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/d0;", "lifecycle", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a extends k2.e implements k2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.savedstate.j f46585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private d0 f46586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Bundle f46587d;

    public a() {
    }

    private final <T extends g2> T c(String str, Class<T> cls) {
        androidx.savedstate.j jVar = this.f46585b;
        Intrinsics.m(jVar);
        d0 d0Var = this.f46586c;
        Intrinsics.m(d0Var);
        o1 o1VarB = b0.b(jVar, d0Var, str, this.f46587d);
        T t10 = (T) d(str, cls, o1VarB.b());
        t10.addCloseable("androidx.lifecycle.savedstate.vm.tag", o1VarB);
        return t10;
    }

    @Override // androidx.lifecycle.k2.e
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void b(@qd.l g2 viewModel) {
        Intrinsics.p(viewModel, "viewModel");
        androidx.savedstate.j jVar = this.f46585b;
        if (jVar != null) {
            Intrinsics.m(jVar);
            d0 d0Var = this.f46586c;
            Intrinsics.m(d0Var);
            b0.a(viewModel, jVar, d0Var);
        }
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public <T extends g2> T create(@qd.l Class<T> modelClass, @qd.l x2.a extras) {
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(extras, "extras");
        String str = (String) extras.a(k2.d.f46860d);
        if (str != null) {
            return this.f46585b != null ? (T) c(str, modelClass) : (T) d(str, modelClass, p1.b(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @qd.l
    protected abstract <T extends g2> T d(@qd.l String str, @qd.l Class<T> cls, @qd.l m1 m1Var);

    public a(@qd.l androidx.savedstate.m owner, @qd.m Bundle bundle) {
        Intrinsics.p(owner, "owner");
        this.f46585b = owner.getSavedStateRegistry();
        this.f46586c = owner.getLifecycle();
        this.f46587d = bundle;
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public <T extends g2> T create(@qd.l Class<T> modelClass) {
        Intrinsics.p(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            if (this.f46586c != null) {
                return (T) c(canonicalName, modelClass);
            }
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}