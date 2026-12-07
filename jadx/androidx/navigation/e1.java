package androidx.navigation;

import androidx.lifecycle.k2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: NavControllerViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0000\u0018\u0000 \b2\u00020\u00012\u00020\u0002:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/navigation/e1;", "Landroidx/lifecycle/g2;", "Landroidx/navigation/l3;", "<init>", "()V", "", "backStackEntryId", "", "b", "(Ljava/lang/String;)V", "onCleared", "Landroidx/lifecycle/n2;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/n2;", "toString", "()Ljava/lang/String;", "", "Ljava/util/Map;", "viewModelStores", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e1 extends androidx.lifecycle.g2 implements l3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f58966b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<String, androidx.lifecycle.n2> f58967a = new LinkedHashMap();

    /* JADX INFO: compiled from: NavControllerViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/navigation/e1$a;", "", "<init>", "()V", "Landroidx/lifecycle/n2;", "viewModelStore", "Landroidx/navigation/e1;", "a", "(Landroidx/lifecycle/n2;)Landroidx/navigation/e1;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavControllerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModel$Companion\n+ 2 ViewModelProviderGet.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n*L\n1#1,81:1\n29#2:82\n*S KotlinDebug\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModel$Companion\n*L\n73#1:82\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.l
        public final e1 a(@qd.l androidx.lifecycle.n2 viewModelStore) {
            Intrinsics.p(viewModelStore, "viewModelStore");
            return (e1) k2.b.c(androidx.lifecycle.k2.f46849b, viewModelStore, g1.f59066a, null, 4, null).f(Reflection.d(e1.class));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Override // androidx.navigation.l3
    @qd.l
    public androidx.lifecycle.n2 a(@qd.l String backStackEntryId) {
        Intrinsics.p(backStackEntryId, "backStackEntryId");
        androidx.lifecycle.n2 n2Var = this.f58967a.get(backStackEntryId);
        if (n2Var != null) {
            return n2Var;
        }
        androidx.lifecycle.n2 n2Var2 = new androidx.lifecycle.n2();
        this.f58967a.put(backStackEntryId, n2Var2);
        return n2Var2;
    }

    public final void b(@qd.l String backStackEntryId) {
        Intrinsics.p(backStackEntryId, "backStackEntryId");
        androidx.lifecycle.n2 n2VarRemove = this.f58967a.remove(backStackEntryId);
        if (n2VarRemove != null) {
            n2VarRemove.a();
        }
    }

    @Override // androidx.lifecycle.g2
    protected void onCleared() {
        Iterator<androidx.lifecycle.n2> it = this.f58967a.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f58967a.clear();
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        int iIdentityHashCode = System.identityHashCode(this);
        UInt.h(iIdentityHashCode);
        sb2.append(UStringsKt.c(iIdentityHashCode, 16));
        sb2.append("} ViewModelStores (");
        Iterator<String> it = this.f58967a.keySet().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        return androidx.collection.c.a(sb2, ')', "toString(...)");
    }
}