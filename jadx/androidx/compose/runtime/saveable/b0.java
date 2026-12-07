package androidx.compose.runtime.saveable;

import android.os.Bundle;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.saveable.w;
import androidx.lifecycle.q0;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SaveableStateRegistryWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ$\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001e0\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0014\u0010'\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\bR\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/runtime/saveable/b0;", "Landroidx/compose/runtime/saveable/w;", "Landroidx/savedstate/m;", "base", "<init>", "(Landroidx/compose/runtime/saveable/w;)V", "Landroidx/lifecycle/q0;", "i", "()Landroidx/lifecycle/q0;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "Landroidx/savedstate/l;", "h", "(Landroid/os/Bundle;)Landroidx/savedstate/l;", "", "key", "", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Landroidx/compose/runtime/saveable/w$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "", "", "c", "()Ljava/util/Map;", "Landroidx/lifecycle/q0;", "_lifecycle", "Landroidx/savedstate/l;", "_controller", "g", "()Landroidx/savedstate/l;", "controller", "getLifecycle", "lifecycle", "Landroidx/savedstate/j;", "getSavedStateRegistry", "()Landroidx/savedstate/j;", "savedStateRegistry", "runtime-saveable"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSaveableStateRegistryWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,109:1\n1#2:110\n1#2:130\n27#3:111\n46#3:112\n32#3,4:113\n31#3,7:123\n126#4:117\n153#4,3:118\n37#5,2:121\n106#6:131\n90#6:133\n46#7:132\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistryWrapper.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryWrapper\n*L\n96#1:130\n96#1:111\n96#1:112\n96#1:113,4\n96#1:123,7\n96#1:117\n96#1:118,3\n96#1:121,2\n96#1:131\n98#1:133\n96#1:132\n*E\n"})
public final class b0 implements w, androidx.savedstate.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31109d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ w f31110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private q0 f31111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.savedstate.l f31112c;

    public b0(@qd.l w wVar) {
        this.f31110a = wVar;
        Object objF = wVar.f("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objF instanceof Bundle ? (Bundle) objF : null;
        if (bundle != null) {
            h(bundle);
        }
        b("androidx.savedstate.SavedStateRegistry", new Function0() { // from class: androidx.compose.runtime.saveable.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return b0.e(this.f31108a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(b0 b0Var) {
        androidx.savedstate.l lVar = b0Var.f31112c;
        if (lVar == null) {
            return null;
        }
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        lVar.e(bundleB);
        if (bundleB.isEmpty()) {
            return null;
        }
        return bundleB;
    }

    private final androidx.savedstate.l g() {
        return h(null);
    }

    private final androidx.savedstate.l h(Bundle bundle) {
        androidx.savedstate.l lVar = this.f31112c;
        if (lVar != null) {
            return lVar;
        }
        androidx.savedstate.l lVarB = androidx.savedstate.l.f63059c.b(this);
        this.f31112c = lVarB;
        lVarB.d(bundle);
        return lVarB;
    }

    private final q0 i() {
        q0 q0Var = this.f31111b;
        if (q0Var != null) {
            return q0Var;
        }
        q0 q0VarA = q0.f46900k.a(this);
        this.f31111b = q0VarA;
        return q0VarA;
    }

    @Override // androidx.compose.runtime.saveable.w
    public boolean a(@qd.l Object obj) {
        return this.f31110a.a(obj);
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    public w.a b(@qd.l String str, @qd.l Function0<? extends Object> function0) {
        return this.f31110a.b(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    public Map<String, List<Object>> c() {
        return this.f31110a.c();
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.m
    public Object f(@qd.l String str) {
        return this.f31110a.f(str);
    }

    @Override // androidx.lifecycle.o0
    public androidx.lifecycle.d0 getLifecycle() {
        return i();
    }

    @Override // androidx.savedstate.m
    @qd.l
    public androidx.savedstate.j getSavedStateRegistry() {
        return h(null).b();
    }

    @Override // androidx.lifecycle.o0
    @qd.l
    public q0 getLifecycle() {
        return i();
    }
}