package androidx.lifecycle;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0004\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"T", "Landroidx/lifecycle/v0;", "Landroidx/lifecycle/o0;", "owner", "Lkotlin/Function1;", "", "onChanged", "Landroidx/lifecycle/c1;", "a", "(Landroidx/lifecycle/v0;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/c1;", "lifecycle-livedata-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w0 {

    /* JADX INFO: compiled from: LiveData.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a<T> implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Unit> f47008a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super T, Unit> function1) {
            this.f47008a = function1;
        }

        @Override // androidx.lifecycle.c1
        public final void onChanged(T t10) {
            this.f47008a.invoke(t10);
        }
    }

    @Deprecated(message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\"")
    @qd.l
    @androidx.annotation.l0
    public static final <T> c1<T> a(@qd.l v0<T> v0Var, @qd.l o0 owner, @qd.l Function1<? super T, Unit> onChanged) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(owner, "owner");
        Intrinsics.p(onChanged, "onChanged");
        a aVar = new a(onChanged);
        v0Var.k(owner, aVar);
        return aVar;
    }
}