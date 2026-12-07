package androidx.compose.runtime.internal;

import android.os.Trace;
import androidx.collection.i3;
import androidx.collection.j3;
import androidx.collection.k3;
import androidx.collection.r2;
import androidx.collection.s2;
import androidx.compose.runtime.c9;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.m6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RememberEventDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0018\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001c\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\b\u001bH\u0086\b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010 J\u001d\u0010#\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010,J\r\u0010/\u001a\u00020\u0007¢\u0006\u0004\b/\u0010\u0003J\u0015\u00100\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020%¢\u0006\u0004\b0\u0010'J\u001b\u00103\u001a\u00020\u00072\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000501¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000101¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\u0003J\r\u00108\u001a\u00020\u0007¢\u0006\u0004\b8\u0010\u0003R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00109R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010;R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010>R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010;R \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010;R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010>R$\u0010G\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010FR$\u0010J\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010IR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010K¨\u0006M"}, d2 = {"Landroidx/compose/runtime/internal/v0;", "Le0/e;", "<init>", "()V", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/g7;", "list", "", "l", "(Landroidx/compose/runtime/collection/d;)V", "", "instance", "s", "(Ljava/lang/Object;)V", "T", "Lkotlin/Function0;", "block", "u", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "Landroidx/compose/runtime/f7;", "abandoning", "Landroidx/compose/runtime/tooling/l;", "traceContext", "r", "(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "t", "(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;Lkotlin/jvm/functions/Function1;)V", "i", "e", "(Landroidx/compose/runtime/g7;)V", "d", "effect", "a", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/c0;", "b", "(Landroidx/compose/runtime/c0;)V", "f", "Landroidx/compose/runtime/m6;", "scope", "g", "(Landroidx/compose/runtime/m6;)V", "c", "h", "m", "k", "Landroidx/collection/j3;", "ignoreSet", "q", "(Landroidx/collection/j3;)V", "o", "()Landroidx/collection/j3;", "n", "j", "Ljava/util/Set;", "Landroidx/compose/runtime/tooling/l;", "Landroidx/compose/runtime/collection/d;", "remembering", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "rememberSet", "currentRememberingList", "leaving", "sideEffects", "releasing", "Landroidx/collection/r2;", "Landroidx/compose/runtime/internal/r0;", "Landroidx/collection/r2;", "pausedPlaceholders", "Landroidx/compose/runtime/c9;", "Ljava/util/ArrayList;", "nestedRemembersLists", "Landroidx/collection/j3;", "ignoreLeavingSet", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,308:1\n302#1,4:330\n306#1:335\n302#1,4:348\n306#1:353\n1107#2:309\n1085#2,2:310\n1107#2:312\n1085#2,2:313\n1107#2:315\n1085#2,2:316\n1409#3,4:318\n643#4,2:322\n519#4:325\n472#4:329\n519#4:337\n424#4,5:343\n429#4,3:354\n519#4:357\n424#4,8:361\n424#4,8:375\n1#5:324\n1#5:334\n1#5:352\n45#6,3:326\n49#6:336\n45#6,5:338\n45#6,3:358\n49#6:369\n45#6,5:370\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n*L\n219#1:330,4\n219#1:335\n268#1:348,4\n268#1:353\n69#1:309\n69#1:310,2\n72#1:312\n72#1:313,2\n73#1:315\n73#1:316,2\n136#1:318,4\n152#1:322,2\n214#1:325\n218#1:329\n239#1:337\n265#1:343,5\n265#1:354,3\n273#1:357\n275#1:361,8\n125#1:375,8\n219#1:334\n268#1:352\n215#1:326,3\n215#1:336\n240#1:338,5\n274#1:358,3\n274#1:369\n284#1:370,5\n*E\n"})
public final class v0 implements e0.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f30735l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Set<f7> f30736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.tooling.l f30737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<g7> f30738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private s2<g7> f30739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.collection.d<g7> f30740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<Object> f30741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<Function0<Unit>> f30742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private s2<androidx.compose.runtime.c0> f30743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private r2<m6, r0> f30744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private ArrayList<androidx.compose.runtime.collection.d<g7>> f30745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private j3<g7> f30746k;

    public v0() {
        androidx.compose.runtime.collection.d<g7> dVar = new androidx.compose.runtime.collection.d<>(new g7[16], 0);
        this.f30738c = dVar;
        this.f30739d = k3.b();
        this.f30740e = dVar;
        this.f30741f = new androidx.compose.runtime.collection.d<>(new Object[16], 0);
        this.f30742g = new androidx.compose.runtime.collection.d<>(new Function0[16], 0);
    }

    private final void l(androidx.compose.runtime.collection.d<g7> dVar) {
        Set<f7> set = this.f30736a;
        if (set == null) {
            return;
        }
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            g7 g7Var = (g7) objArr[i10];
            f7 f7VarA = g7Var.a();
            set.remove(f7VarA);
            try {
                f7VarA.j();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                androidx.compose.runtime.tooling.l lVar = this.f30737b;
                if (lVar != null) {
                    lVar.j(th, g7Var);
                }
                throw th;
            }
        }
    }

    private static final boolean p(g7 g7Var, androidx.compose.runtime.collection.d<g7> dVar) {
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            f7 f7VarA = ((g7) objArr[i10]).a();
            if (f7VarA instanceof r0) {
                androidx.compose.runtime.collection.d<g7> dVarA = ((r0) f7VarA).a();
                if (dVarA.remove(g7Var) || p(g7Var, dVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void s(Object obj) {
        this.f30741f.add(obj);
    }

    private final <T> T u(Object obj, Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (Throwable th) {
            androidx.compose.runtime.tooling.l lVar = this.f30737b;
            if (lVar != null) {
                lVar.j(th, obj);
            }
            throw th;
        }
    }

    @Override // e0.e
    public void a(@qd.l Function0<Unit> function0) {
        this.f30742g.add(function0);
    }

    @Override // e0.e
    public void b(@qd.l androidx.compose.runtime.c0 c0Var) {
        s(c0Var);
    }

    @Override // e0.e
    public void c(@qd.l m6 m6Var) {
        r2<m6, r0> r2Var = this.f30744i;
        r0 r0Var = r2Var != null ? (r0) r2Var.p(m6Var) : null;
        if (r0Var != null) {
            ArrayList<androidx.compose.runtime.collection.d<g7>> arrayListD = this.f30745j;
            if (arrayListD == null) {
                arrayListD = c9.d(null, 1, null);
                this.f30745j = arrayListD;
            }
            arrayListD.add(this.f30740e);
            this.f30740e = r0Var.a();
        }
    }

    @Override // e0.e
    public void d(@qd.l g7 g7Var) {
        if (!this.f30739d.e(g7Var)) {
            j3<g7> j3Var = this.f30746k;
            if (j3Var == null || !j3Var.e(g7Var)) {
                s(g7Var);
                return;
            }
            return;
        }
        this.f30739d.g0(g7Var);
        if (!this.f30740e.remove(g7Var) && !this.f30738c.remove(g7Var)) {
            p(g7Var, this.f30738c);
        }
        Set<f7> set = this.f30736a;
        if (set == null) {
            return;
        }
        set.add(g7Var.a());
    }

    @Override // e0.e
    public void e(@qd.l g7 g7Var) {
        this.f30740e.add(g7Var);
        this.f30739d.C(g7Var);
    }

    @Override // e0.e
    public void f(@qd.l androidx.compose.runtime.c0 c0Var) {
        s2<androidx.compose.runtime.c0> s2VarB = this.f30743h;
        if (s2VarB == null) {
            s2VarB = k3.b();
            this.f30743h = s2VarB;
        }
        s2VarB.d0(c0Var);
        s(c0Var);
    }

    @Override // e0.e
    public void g(@qd.l m6 m6Var) {
        Set<f7> set = this.f30736a;
        if (set == null) {
            return;
        }
        r0 r0Var = new r0(set);
        r2<m6, r0> r2VarU = this.f30744i;
        if (r2VarU == null) {
            r2VarU = i3.u();
            this.f30744i = r2VarU;
        }
        r2VarU.q0(m6Var, r0Var);
        this.f30740e.add(new androidx.compose.runtime.s2(r0Var, -1));
    }

    @Override // e0.e
    public void h(@qd.l m6 m6Var) {
        androidx.compose.runtime.collection.d<g7> dVarRemove;
        r2<m6, r0> r2Var = this.f30744i;
        if (r2Var == null || ((r0) r2Var.p(m6Var)) == null) {
            return;
        }
        ArrayList<androidx.compose.runtime.collection.d<g7>> arrayList = this.f30745j;
        if (arrayList != null && (dVarRemove = arrayList.remove(arrayList.size() - 1)) != null) {
            this.f30740e = dVarRemove;
        }
        r2Var.l0(m6Var);
    }

    public final void i() {
        this.f30736a = null;
        this.f30737b = null;
        this.f30738c.clear();
        this.f30739d.L();
        this.f30740e = this.f30738c;
        this.f30741f.clear();
        this.f30742g.clear();
        this.f30743h = null;
        this.f30744i = null;
        this.f30745j = null;
    }

    public final void j() {
        Set<f7> set = this.f30736a;
        if (set == null || set.isEmpty()) {
            return;
        }
        d1.f30517a.getClass();
        Trace.beginSection("Compose:abandons");
        try {
            Iterator<f7> it = set.iterator();
            while (it.hasNext()) {
                f7 next = it.next();
                it.remove();
                next.q();
            }
            Unit unit = Unit.f107790a;
            d1.f30517a.getClass();
            Trace.endSection();
        } catch (Throwable th) {
            d1.f30517a.getClass();
            Trace.endSection();
            throw th;
        }
    }

    public final void k(@qd.l androidx.compose.runtime.c0 c0Var) {
        if (this.f30741f.remove(c0Var)) {
            c0Var.i();
        }
    }

    public final void m() {
        Set<f7> set = this.f30736a;
        if (set == null) {
            return;
        }
        this.f30746k = null;
        if (this.f30741f.J() != 0) {
            d1.f30517a.getClass();
            Trace.beginSection("Compose:onForgotten");
            try {
                s2<androidx.compose.runtime.c0> s2Var = this.f30743h;
                int iJ = this.f30741f.J();
                while (true) {
                    iJ--;
                    if (-1 >= iJ) {
                        break;
                    }
                    Object obj = this.f30741f.f29587a[iJ];
                    try {
                        if (obj instanceof g7) {
                            f7 f7VarA = ((g7) obj).a();
                            set.remove(f7VarA);
                            f7VarA.w();
                        }
                        if (obj instanceof androidx.compose.runtime.c0) {
                            if (s2Var == null || !s2Var.e(obj)) {
                                ((androidx.compose.runtime.c0) obj).i();
                            } else {
                                ((androidx.compose.runtime.c0) obj).e();
                            }
                        }
                        Unit unit = Unit.f107790a;
                    } catch (Throwable th) {
                        androidx.compose.runtime.tooling.l lVar = this.f30737b;
                        if (lVar != null) {
                            lVar.j(th, obj);
                        }
                        throw th;
                    }
                }
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f30738c.J() != 0) {
            d1.f30517a.getClass();
            Trace.beginSection("Compose:onRemembered");
            try {
                l(this.f30738c);
                Unit unit3 = Unit.f107790a;
                Trace.endSection();
            } finally {
                d1.f30517a.getClass();
                Trace.endSection();
            }
        }
    }

    public final void n() {
        if (this.f30742g.J() != 0) {
            d1.f30517a.getClass();
            Trace.beginSection("Compose:sideeffects");
            try {
                androidx.compose.runtime.collection.d<Function0<Unit>> dVar = this.f30742g;
                Object[] objArr = dVar.f29587a;
                int iJ = dVar.J();
                for (int i10 = 0; i10 < iJ; i10++) {
                    ((Function0) objArr[i10]).invoke();
                }
                this.f30742g.clear();
                Unit unit = Unit.f107790a;
                d1.f30517a.getClass();
                Trace.endSection();
            } catch (Throwable th) {
                d1.f30517a.getClass();
                Trace.endSection();
                throw th;
            }
        }
    }

    @qd.m
    public final j3<g7> o() {
        if (!this.f30739d.s()) {
            return null;
        }
        s2<g7> s2Var = this.f30739d;
        this.f30739d = k3.b();
        this.f30738c.clear();
        return s2Var;
    }

    public final void q(@qd.l j3<g7> j3Var) {
        this.f30746k = j3Var;
    }

    public final void r(@qd.l Set<f7> set, @qd.m androidx.compose.runtime.tooling.l lVar) {
        i();
        this.f30736a = set;
        this.f30737b = lVar;
    }

    public final void t(@qd.l Set<f7> set, @qd.m androidx.compose.runtime.tooling.l lVar, @qd.l Function1<? super v0, Unit> function1) {
        try {
            r(set, lVar);
            function1.invoke(this);
        } finally {
            i();
        }
    }
}