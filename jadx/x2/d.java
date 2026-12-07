package x2;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import qd.l;

/* JADX INFO: compiled from: InitializerViewModelFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\b\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0015\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014¨\u0006\u0016"}, d2 = {"Lx2/d;", "", "<init>", "()V", "Landroidx/lifecycle/g2;", "T", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function1;", "Lx2/a;", "Lkotlin/ExtensionFunctionType;", "initializer", "", "a", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Landroidx/lifecycle/k2$c;", "b", "()Landroidx/lifecycle/k2$c;", "", "Lx2/i;", "Ljava/util/Map;", "initializers", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@h
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Map<KClass<?>, i<?>> f119645a = new LinkedHashMap();

    public final <T extends g2> void a(@l KClass<T> clazz, @l Function1<? super a, ? extends T> initializer) {
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(initializer, "initializer");
        if (!this.f119645a.containsKey(clazz)) {
            this.f119645a.put(clazz, new i<>(clazz, initializer));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + clazz.l() + '.').toString());
    }

    @l
    public final k2.c b() {
        return y2.j.f119817a.a(this.f119645a.values());
    }
}