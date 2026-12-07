package x2;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import qd.l;

/* JADX INFO: compiled from: InitializerViewModelFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lx2/c;", "Landroidx/lifecycle/k2$c;", "", "Lx2/i;", "initializers", "<init>", "([Lx2/i;)V", "Landroidx/lifecycle/g2;", "VM", "Ljava/lang/Class;", "modelClass", "Lx2/a;", "extras", "create", "(Ljava/lang/Class;Lx2/a;)Landroidx/lifecycle/g2;", "b", "[Lx2/i;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements k2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final i<?>[] f119644b;

    public c(@l i<?>... initializers) {
        Intrinsics.p(initializers, "initializers");
        this.f119644b = initializers;
    }

    @Override // androidx.lifecycle.k2.c
    @l
    public <VM extends g2> VM create(@l Class<VM> modelClass, @l a extras) {
        Intrinsics.p(modelClass, "modelClass");
        Intrinsics.p(extras, "extras");
        y2.j jVar = y2.j.f119817a;
        KClass<VM> kClassD = Reflection.d(modelClass);
        i<?>[] iVarArr = this.f119644b;
        return (VM) jVar.c(kClassD, extras, (i[]) Arrays.copyOf(iVarArr, iVarArr.length));
    }
}