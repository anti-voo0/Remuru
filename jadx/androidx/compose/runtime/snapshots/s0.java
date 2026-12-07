package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.i;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotStateSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aE\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005H\u0080\b¢\u0006\u0004\b\t\u0010\b\u001a9\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u000b0\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a@\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\b¢\u0006\u0004\b\u000e\u0010\b\u001a@\u0010\u0010\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u0003H\u0080\b¢\u0006\u0004\b\u0010\u0010\r\u001a \u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0017\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"\u0018\u0010!\u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"$\u0010$\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"0\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004¢\u0006\f\u0012\u0004\b'\u0010\u0013\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"R", "T", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "Lkotlin/Function1;", "Landroidx/compose/runtime/snapshots/g1;", "Lkotlin/ExtensionFunctionType;", "block", "l", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "k", "", "", "i", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Lkotlin/jvm/functions/Function1;)Z", "h", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;", "d", "", "c", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)V", "", "currentModification", "newSet", "b", "(Landroidx/compose/runtime/snapshots/g1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Z", "set", "Landroidx/compose/runtime/snapshots/e1;", "j", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;)Landroidx/compose/runtime/snapshots/e1;", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "a", "Ljava/lang/Object;", "sync", "e", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)I", "modification", "f", "(Landroidx/compose/runtime/snapshots/SnapshotStateSet;)Landroidx/compose/runtime/snapshots/g1;", "g", "readable", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n114#1:256\n120#1,5:268\n125#1:274\n114#1:275\n126#1,7:277\n110#1:284\n134#1:293\n114#1:295\n110#1:297\n114#1:308\n110#1:310\n110#1:320\n2529#2:257\n2415#2,2:258\n1941#2:260\n2417#2,4:262\n2529#2:267\n2529#2:276\n2415#2,2:285\n1941#2:287\n2417#2,4:288\n2529#2:296\n2415#2,2:298\n1941#2:300\n2417#2,4:302\n2529#2:309\n2415#2,2:311\n1941#2:313\n2417#2,4:315\n2415#2,2:321\n1941#2:323\n2417#2,2:325\n2420#2:328\n33#3:261\n33#3:273\n33#3:294\n33#3:301\n33#3:307\n33#3:314\n33#3:324\n33#3:327\n33#3:330\n26#3,4:331\n1#4:266\n1#4:292\n1#4:306\n1#4:319\n1#4:329\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n*L\n103#1:256\n117#1:268,5\n117#1:274\n117#1:275\n117#1:277,7\n117#1:284\n117#1:293\n125#1:295\n132#1:297\n145#1:308\n154#1:310\n164#1:320\n103#1:257\n110#1:258,2\n110#1:260\n110#1:262,4\n114#1:267\n117#1:276\n117#1:285,2\n117#1:287\n117#1:288,4\n125#1:296\n132#1:298,2\n132#1:300\n132#1:302,4\n145#1:309\n154#1:311,2\n154#1:313\n154#1:315,4\n164#1:321,2\n164#1:323\n164#1:325,2\n164#1:328\n110#1:261\n117#1:273\n124#1:294\n132#1:301\n144#1:307\n154#1:314\n164#1:324\n165#1:327\n177#1:330\n206#1:331,4\n110#1:266\n117#1:292\n132#1:306\n154#1:319\n164#1:329\n*E\n"})
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f31314a = new Object();

    public static final <T> boolean b(@qd.l g1<T> g1Var, int i10, @qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.i<? extends T> iVar) {
        boolean z10;
        synchronized (f31314a) {
            if (g1Var.k() == i10) {
                g1Var.n(iVar);
                z10 = true;
                g1Var.m(g1Var.k() + 1);
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public static final <T> void c(@qd.l SnapshotStateSet<T> snapshotStateSet) {
        m mVarL;
        e1 e1VarM = snapshotStateSet.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
        g1 g1Var = (g1) e1VarM;
        synchronized (a0.O()) {
            m.f31262e.getClass();
            mVarL = a0.L();
            g1 g1Var2 = (g1) a0.y0(g1Var, snapshotStateSet, mVarL);
            synchronized (f31314a) {
                g1Var2.n(androidx.compose.runtime.external.kotlinx.collections.immutable.a.K());
                g1Var2.m(g1Var2.k() + 1);
            }
        }
        a0.a0(mVarL, snapshotStateSet);
    }

    public static final <T> boolean d(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.i<? extends T>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.i<? extends T>> function1) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        m mVarL;
        boolean zB;
        do {
            synchronized (f31314a) {
                e1 e1VarM = snapshotStateSet.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1VarM);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(iVarL);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i<? extends T> iVarInvoke = function1.invoke(iVarL);
            if (Intrinsics.g(iVarInvoke, iVarL)) {
                return false;
            }
            e1 e1VarM2 = snapshotStateSet.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = b((g1) a0.y0(g1Var2, snapshotStateSet, mVarL), iK, iVarInvoke);
            }
            a0.a0(mVarL, snapshotStateSet);
        } while (!zB);
        return true;
    }

    public static final <T> int e(@qd.l SnapshotStateSet<T> snapshotStateSet) {
        e1 e1VarM = snapshotStateSet.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
        return ((g1) a0.J((g1) e1VarM)).k();
    }

    @qd.l
    public static final <T> g1<T> f(@qd.l SnapshotStateSet<T> snapshotStateSet) {
        e1 e1VarM = snapshotStateSet.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.<get-readable>>");
        return (g1) a0.i0((g1) e1VarM, snapshotStateSet);
    }

    public static /* synthetic */ void g(SnapshotStateSet snapshotStateSet) {
    }

    public static final <R, T> R h(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l Function1<? super Set<T>, ? extends R> function1) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        R rInvoke;
        m mVarL;
        boolean zB;
        do {
            synchronized (f31314a) {
                e1 e1VarM = snapshotStateSet.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1VarM);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            if (iVarL == null) {
                throw new IllegalStateException("No set to mutate");
            }
            i.a aVarBuilder = iVarL.builder();
            rInvoke = function1.invoke(aVarBuilder);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarBuild = aVarBuilder.build();
            if (Intrinsics.g(iVarBuild, iVarL)) {
                break;
            }
            e1 e1VarM2 = snapshotStateSet.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = b((g1) a0.y0(g1Var2, snapshotStateSet, mVarL), iK, iVarBuild);
            }
            a0.a0(mVarL, snapshotStateSet);
        } while (!zB);
        return rInvoke;
    }

    public static final <T> boolean i(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l Function1<? super Set<T>, Boolean> function1) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        Boolean boolInvoke;
        m mVarL;
        boolean zB;
        do {
            synchronized (f31314a) {
                e1 e1VarM = snapshotStateSet.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1VarM);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            if (iVarL == null) {
                throw new IllegalStateException("No set to mutate");
            }
            i.a aVarBuilder = iVarL.builder();
            boolInvoke = function1.invoke(aVarBuilder);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarBuild = aVarBuilder.build();
            if (Intrinsics.g(iVarBuild, iVarL)) {
                break;
            }
            e1 e1VarM2 = snapshotStateSet.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = b((g1) a0.y0(g1Var2, snapshotStateSet, mVarL), iK, iVarBuild);
            }
            a0.a0(mVarL, snapshotStateSet);
        } while (!zB);
        return boolInvoke.booleanValue();
    }

    @qd.l
    public static final <T> e1 j(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.i<? extends T> iVar) {
        g1 g1Var = new g1(a0.L().p(), iVar);
        if (m.f31262e.l()) {
            g1Var.i(new g1(1, iVar));
        }
        return g1Var;
    }

    public static final <R, T> R k(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l Function1<? super g1<T>, ? extends R> function1) {
        e1 e1VarM = snapshotStateSet.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
        return function1.invoke(a0.J((g1) e1VarM));
    }

    public static final <R, T> R l(@qd.l SnapshotStateSet<T> snapshotStateSet, @qd.l Function1<? super g1<T>, ? extends R> function1) {
        m mVarL;
        R rInvoke;
        e1 e1VarM = snapshotStateSet.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
        g1 g1Var = (g1) e1VarM;
        synchronized (a0.O()) {
            m.f31262e.getClass();
            mVarL = a0.L();
            rInvoke = function1.invoke(a0.y0(g1Var, snapshotStateSet, mVarL));
        }
        a0.a0(mVarL, snapshotStateSet);
        return rInvoke;
    }
}