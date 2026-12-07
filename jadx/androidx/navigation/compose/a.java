package androidx.navigation.compose;

import androidx.lifecycle.g2;
import androidx.lifecycle.m1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavBackStackEntryProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\r\u0010\u000eR(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/navigation/compose/a;", "Landroidx/lifecycle/g2;", "Landroidx/lifecycle/m1;", "handle", "<init>", "(Landroidx/lifecycle/m1;)V", "", "onCleared", "()V", "", "a", "Ljava/lang/String;", "IdKey", "b", "()Ljava/lang/String;", "id", "Le3/c;", "Landroidx/compose/runtime/saveable/n;", "c", "Le3/c;", "()Le3/c;", "d", "(Le3/c;)V", "saveableStateHolderRef", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nNavBackStackEntryProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryProvider.kt\nandroidx/navigation/compose/BackStackEntryIdViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class a extends g2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f58701d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f58702a = "SaveableStateHolder_BackStackEntryKey";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f58703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e3.c<androidx.compose.runtime.saveable.n> f58704c;

    public a(@qd.l m1 m1Var) {
        String strD = (String) m1Var.e("SaveableStateHolder_BackStackEntryKey");
        if (strD == null) {
            strD = e3.b.d();
            m1Var.n("SaveableStateHolder_BackStackEntryKey", strD);
        }
        this.f58703b = strD;
    }

    @qd.l
    public final String b() {
        return this.f58703b;
    }

    @qd.l
    public final e3.c<androidx.compose.runtime.saveable.n> c() {
        e3.c<androidx.compose.runtime.saveable.n> cVar = this.f58704c;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.S("saveableStateHolderRef");
        throw null;
    }

    public final void d(@qd.l e3.c<androidx.compose.runtime.saveable.n> cVar) {
        this.f58704c = cVar;
    }

    @Override // androidx.lifecycle.g2
    protected void onCleared() {
        super.onCleared();
        androidx.compose.runtime.saveable.n nVarB = c().b();
        if (nVarB != null) {
            nVarB.d(this.f58703b);
        }
        c().a();
    }
}