package androidx.activity.compose;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"I", "O", "Lb/a;", "contract", "Lkotlin/Function1;", "", "onResult", "Landroidx/activity/compose/a0;", "d", "(Lb/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/activity/compose/a0;", "activity-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,157:1\n1282#2,6:158\n1282#2,6:164\n1282#2,6:170\n1282#2,6:176\n66#3,5:182\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n*L\n90#1:158,6\n97#1:164,6\n98#1:170,6\n102#1:176,6\n105#1:182,5\n*E\n"})
public final class f {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ActivityResultRegistry.kt\nandroidx/activity/compose/ActivityResultRegistryKt\n*L\n1#1,69:1\n105#2:70\n*E\n"})
    public static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f1266a;

        public a(b bVar) {
            this.f1266a = bVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f1266a.d();
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <I, O> a0<I, O> d(@qd.l final b.a<I, O> aVar, @qd.l Function1<? super O, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        final androidx.activity.result.m mVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1408504823, i10, -1, "androidx.activity.compose.rememberLauncherForActivityResult (ActivityResultRegistry.kt:82)");
        }
        d9 d9VarW = t8.w(aVar, h0Var, i10 & 14);
        final d9 d9VarW2 = t8.w(function1, h0Var, (i10 >> 3) & 14);
        Object[] objArr = new Object[0];
        Object objR0 = h0Var.r0();
        h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar2.a()) {
            objR0 = new c();
            h0Var.h0(objR0);
        }
        final String str = (String) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR0, h0Var, 48);
        androidx.activity.result.n nVarC = v.f1352a.c(h0Var, 6);
        if (nVarC == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        androidx.activity.result.m activityResultRegistry = nVarC.getActivityResultRegistry();
        Object objR02 = h0Var.r0();
        if (objR02 == aVar2.a()) {
            objR02 = new b();
            h0Var.h0(objR02);
        }
        final b bVar = (b) objR02;
        Object objR03 = h0Var.r0();
        if (objR03 == aVar2.a()) {
            objR03 = new a0(bVar, d9VarW);
            h0Var.h0(objR03);
        }
        a0<I, O> a0Var = (a0) objR03;
        boolean zT0 = h0Var.t0(bVar) | h0Var.t0(activityResultRegistry) | h0Var.M(str) | h0Var.t0(aVar) | h0Var.M(d9VarW2);
        Object objR04 = h0Var.r0();
        if (zT0 || objR04 == aVar2.a()) {
            mVar = activityResultRegistry;
            Object obj = new Function1() { // from class: androidx.activity.compose.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return f.f(bVar, mVar, str, aVar, d9VarW2, (s1) obj2);
                }
            };
            str = str;
            h0Var.h0(obj);
            objR04 = obj;
        } else {
            mVar = activityResultRegistry;
        }
        androidx.activity.result.m mVar2 = mVar;
        y1.b(mVar2, str, aVar, (Function1) objR04, h0Var, (i10 << 6) & 896);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return a0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 f(b bVar, androidx.activity.result.m mVar, String str, b.a aVar, final d9 d9Var, s1 s1Var) {
        bVar.c(mVar.o(str, aVar, new androidx.activity.result.a() { // from class: androidx.activity.compose.e
            @Override // androidx.activity.result.a
            public final void a(Object obj) {
                f.g(d9Var, obj);
            }
        }));
        return new a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(d9 d9Var, Object obj) {
        ((Function1) d9Var.getValue()).invoke(obj);
    }
}