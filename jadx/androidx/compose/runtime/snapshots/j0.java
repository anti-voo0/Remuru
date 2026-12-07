package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotStateList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001aE\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001aE\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005H\u0080\b¢\u0006\u0004\b\t\u0010\b\u001a9\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u000b0\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a@\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\b¢\u0006\u0004\b\u000e\u0010\b\u001aJ\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0003H\u0080\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b\u0014\u0010\u0015\u001aJ\u0010\u0016\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0003H\u0080\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a=\u0010\u001b\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001f\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0000¢\u0006\u0004\b\u001f\u0010 \u001aD\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00012\u0006\u0010!\u001a\u00020\u00182!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020(H\u0002¢\u0006\u0004\b-\u0010*\"\u0018\u00101\u001a\u00060.j\u0002`/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00100\"$\u00104\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00103\"0\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00028@X\u0080\u0004¢\u0006\f\u0012\u0004\b7\u0010\u0015\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"R", "T", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lkotlin/Function1;", "Landroidx/compose/runtime/snapshots/x0;", "Lkotlin/ExtensionFunctionType;", "block", "v", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "u", "", "", "p", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lkotlin/jvm/functions/Function1;)Z", "o", "structural", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "", "r", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;ZLkotlin/jvm/functions/Function1;)V", "g", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)V", "h", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;ZLkotlin/jvm/functions/Function1;)Z", "", "currentModification", "newList", "f", "(Landroidx/compose/runtime/snapshots/x0;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/g;Z)Z", "list", "Landroidx/compose/runtime/snapshots/e1;", "q", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;)Landroidx/compose/runtime/snapshots/e1;", "size", "Lkotlin/ParameterName;", "name", "index", "init", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "n", "()Ljava/lang/Void;", "t", "(II)V", "m", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "sync", "l", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)I", "structure", "j", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;)Landroidx/compose/runtime/snapshots/x0;", "k", "readable", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateListKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,511:1\n121#1,5:522\n126#1:528\n115#1:529\n127#1,9:531\n111#1:540\n137#1,3:549\n115#1:553\n111#1:555\n163#1,6:565\n169#1:572\n115#1:573\n170#1,9:575\n111#1:584\n179#1,6:593\n163#1,7:599\n115#1:606\n170#1,9:608\n111#1:617\n179#1,6:625\n111#1:631\n115#1:642\n111#1:644\n115#1:655\n111#1:657\n115#1:667\n2415#2,2:512\n1941#2:514\n2417#2,4:516\n2529#2:521\n2529#2:530\n2415#2,2:541\n1941#2:543\n2417#2,4:544\n2529#2:554\n2415#2,2:556\n1941#2:558\n2417#2,4:560\n2529#2:574\n2415#2,2:585\n1941#2:587\n2417#2,4:588\n2529#2:607\n2415#2,2:618\n1941#2:620\n2417#2,4:621\n2415#2,2:632\n1941#2:634\n2417#2,2:636\n2420#2:639\n2529#2:643\n2415#2,2:645\n1941#2:647\n2417#2,4:649\n2529#2:656\n2415#2,2:658\n1941#2:660\n2417#2,4:662\n2529#2:668\n33#3:515\n33#3:527\n33#3:552\n33#3:559\n33#3:571\n33#3:635\n33#3:638\n33#3:641\n33#3:648\n33#3:654\n33#3:661\n33#3:666\n26#3,4:669\n1#4:520\n1#4:548\n1#4:564\n1#4:592\n1#4:640\n1#4:653\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SnapshotStateListKt\n*L\n118#1:522,5\n118#1:528\n118#1:529\n118#1:531,9\n118#1:540\n118#1:549,3\n126#1:553\n135#1:555\n146#1:565,6\n146#1:572\n146#1:573\n146#1:575,9\n146#1:584\n146#1:593,6\n146#1:599,7\n146#1:606\n146#1:608,9\n146#1:617\n146#1:625,6\n151#1:631\n169#1:642\n178#1:644\n169#1:655\n178#1:657\n211#1:667\n111#1:512,2\n111#1:514\n111#1:516,4\n115#1:521\n118#1:530\n118#1:541,2\n118#1:543\n118#1:544,4\n126#1:554\n135#1:556,2\n135#1:558\n135#1:560,4\n146#1:574\n146#1:585,2\n146#1:587\n146#1:588,4\n146#1:607\n146#1:618,2\n146#1:620\n146#1:621,4\n151#1:632,2\n151#1:634\n151#1:636,2\n151#1:639\n169#1:643\n178#1:645,2\n178#1:647\n178#1:649,4\n169#1:656\n178#1:658,2\n178#1:660\n178#1:662,4\n211#1:668\n111#1:515\n118#1:527\n125#1:552\n135#1:559\n146#1:571\n151#1:635\n152#1:638\n168#1:641\n178#1:648\n168#1:654\n178#1:661\n192#1:666\n271#1:669,4\n111#1:520\n118#1:548\n135#1:564\n146#1:592\n151#1:640\n178#1:653\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f31242a = new Object();

    @qd.l
    public static final <T> SnapshotStateList<T> a(int i10, @qd.l Function1<? super Integer, ? extends T> function1) {
        if (i10 == 0) {
            return new SnapshotStateList<>();
        }
        g.a aVarBuilder = ((g0.m) g0.o.b()).builder();
        for (int i11 = 0; i11 < i10; i11++) {
            aVarBuilder.add(function1.invoke(Integer.valueOf(i11)));
        }
        return new SnapshotStateList<>(aVarBuilder.build());
    }

    public static final /* synthetic */ Void c() {
        m();
        throw null;
    }

    public static final /* synthetic */ Void d() {
        n();
        throw null;
    }

    public static final <T> boolean f(@qd.l x0<T> x0Var, int i10, @qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> gVar, boolean z10) {
        boolean z11;
        synchronized (f31242a) {
            try {
                if (x0Var.l() == i10) {
                    x0Var.n(gVar);
                    z11 = true;
                    if (z10) {
                        x0Var.p(x0Var.m() + 1);
                    }
                    x0Var.o(x0Var.l() + 1);
                } else {
                    z11 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z11;
    }

    public static final <T> void g(@qd.l SnapshotStateList<T> snapshotStateList) {
        m mVarL;
        e1 e1VarM = snapshotStateList.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        x0 x0Var = (x0) e1VarM;
        synchronized (a0.O()) {
            m.f31262e.getClass();
            mVarL = a0.L();
            x0 x0Var2 = (x0) a0.y0(x0Var, snapshotStateList, mVarL);
            synchronized (f31242a) {
                x0Var2.n(g0.o.b());
                x0Var2.o(x0Var2.l() + 1);
                x0Var2.p(x0Var2.m() + 1);
            }
        }
        a0.a0(mVarL, snapshotStateList);
    }

    public static final <T> boolean h(@qd.l SnapshotStateList<T> snapshotStateList, boolean z10, @qd.l Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T>> function1) {
        int iL;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g<T> gVarK;
        m mVarL;
        boolean zF;
        do {
            synchronized (f31242a) {
                e1 e1VarM = snapshotStateList.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                x0 x0Var = (x0) a0.J((x0) e1VarM);
                iL = x0Var.l();
                gVarK = x0Var.k();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(gVarK);
            androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> gVarInvoke = function1.invoke(gVarK);
            if (Intrinsics.g(gVarInvoke, gVarK)) {
                return false;
            }
            e1 e1VarM2 = snapshotStateList.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            x0 x0Var2 = (x0) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zF = f((x0) a0.y0(x0Var2, snapshotStateList, mVarL), iL, gVarInvoke, z10);
            }
            a0.a0(mVarL, snapshotStateList);
        } while (!zF);
        return true;
    }

    public static boolean i(SnapshotStateList snapshotStateList, boolean z10, Function1 function1, int i10, Object obj) {
        int iL;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVarK;
        m mVarL;
        boolean zF;
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        do {
            synchronized (f31242a) {
                e1 e1VarM = snapshotStateList.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                x0 x0Var = (x0) a0.J((x0) e1VarM);
                iL = x0Var.l();
                gVarK = x0Var.k();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(gVarK);
            androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = (androidx.compose.runtime.external.kotlinx.collections.immutable.g) function1.invoke(gVarK);
            if (Intrinsics.g(gVar, gVarK)) {
                return false;
            }
            e1 e1VarM2 = snapshotStateList.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            x0 x0Var2 = (x0) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zF = f((x0) a0.y0(x0Var2, snapshotStateList, mVarL), iL, gVar, z10);
            }
            a0.a0(mVarL, snapshotStateList);
        } while (!zF);
        return true;
    }

    @qd.l
    public static final <T> x0<T> j(@qd.l SnapshotStateList<T> snapshotStateList) {
        e1 e1VarM = snapshotStateList.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (x0) a0.i0((x0) e1VarM, snapshotStateList);
    }

    public static /* synthetic */ void k(SnapshotStateList snapshotStateList) {
    }

    public static final <T> int l(@qd.l SnapshotStateList<T> snapshotStateList) {
        e1 e1VarM = snapshotStateList.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((x0) a0.J((x0) e1VarM)).m();
    }

    private static final Void m() {
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
    }

    private static final Void n() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public static final <R, T> R o(@qd.l SnapshotStateList<T> snapshotStateList, @qd.l Function1<? super List<T>, ? extends R> function1) {
        int iL;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g<T> gVarK;
        R rInvoke;
        m mVarL;
        boolean zF;
        do {
            synchronized (f31242a) {
                e1 e1VarM = snapshotStateList.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                x0 x0Var = (x0) a0.J((x0) e1VarM);
                iL = x0Var.l();
                gVarK = x0Var.k();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(gVarK);
            g.a<T> aVarBuilder = gVarK.builder();
            rInvoke = function1.invoke(aVarBuilder);
            androidx.compose.runtime.external.kotlinx.collections.immutable.g gVarBuild = ((g0.i) aVarBuilder).build();
            if (Intrinsics.g(gVarBuild, gVarK)) {
                break;
            }
            e1 e1VarM2 = snapshotStateList.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            x0 x0Var2 = (x0) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zF = f((x0) a0.y0(x0Var2, snapshotStateList, mVarL), iL, gVarBuild, true);
            }
            a0.a0(mVarL, snapshotStateList);
        } while (!zF);
        return rInvoke;
    }

    public static final <T> boolean p(@qd.l SnapshotStateList<T> snapshotStateList, @qd.l Function1<? super List<T>, Boolean> function1) {
        int iL;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g<T> gVarK;
        Boolean boolInvoke;
        m mVarL;
        boolean zF;
        do {
            synchronized (f31242a) {
                e1 e1VarM = snapshotStateList.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                x0 x0Var = (x0) a0.J((x0) e1VarM);
                iL = x0Var.l();
                gVarK = x0Var.k();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(gVarK);
            g.a<T> aVarBuilder = gVarK.builder();
            boolInvoke = function1.invoke(aVarBuilder);
            androidx.compose.runtime.external.kotlinx.collections.immutable.g gVarBuild = ((g0.i) aVarBuilder).build();
            if (Intrinsics.g(gVarBuild, gVarK)) {
                break;
            }
            e1 e1VarM2 = snapshotStateList.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            x0 x0Var2 = (x0) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zF = f((x0) a0.y0(x0Var2, snapshotStateList, mVarL), iL, gVarBuild, true);
            }
            a0.a0(mVarL, snapshotStateList);
        } while (!zF);
        return boolInvoke.booleanValue();
    }

    @qd.l
    public static final <T> e1 q(@qd.l SnapshotStateList<T> snapshotStateList, @qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> gVar) {
        m mVarL = a0.L();
        x0 x0Var = new x0(mVarL.p(), gVar);
        if (!(mVarL instanceof c)) {
            x0Var.i(new x0(1, gVar));
        }
        return x0Var;
    }

    public static final <T> void r(@qd.l SnapshotStateList<T> snapshotStateList, boolean z10, @qd.l Function1<? super androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T>, ? extends androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T>> function1) {
        int iL;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g<T> gVarK;
        m mVarL;
        boolean zF;
        do {
            synchronized (f31242a) {
                e1 e1VarM = snapshotStateList.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                x0 x0Var = (x0) a0.J((x0) e1VarM);
                iL = x0Var.l();
                gVarK = x0Var.k();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(gVarK);
            androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> gVarInvoke = function1.invoke(gVarK);
            if (Intrinsics.g(gVarInvoke, gVarK)) {
                return;
            }
            e1 e1VarM2 = snapshotStateList.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            x0 x0Var2 = (x0) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zF = f((x0) a0.y0(x0Var2, snapshotStateList, mVarL), iL, gVarInvoke, z10);
            }
            a0.a0(mVarL, snapshotStateList);
        } while (!zF);
    }

    public static void s(SnapshotStateList snapshotStateList, boolean z10, Function1 function1, int i10, Object obj) {
        int iL;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVarK;
        m mVarL;
        boolean zF;
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        do {
            synchronized (f31242a) {
                e1 e1VarM = snapshotStateList.M();
                Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                x0 x0Var = (x0) a0.J((x0) e1VarM);
                iL = x0Var.l();
                gVarK = x0Var.k();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(gVarK);
            androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = (androidx.compose.runtime.external.kotlinx.collections.immutable.g) function1.invoke(gVarK);
            if (Intrinsics.g(gVar, gVarK)) {
                return;
            }
            e1 e1VarM2 = snapshotStateList.M();
            Intrinsics.n(e1VarM2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            x0 x0Var2 = (x0) e1VarM2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zF = f((x0) a0.y0(x0Var2, snapshotStateList, mVarL), iL, gVar, z10);
            }
            a0.a0(mVarL, snapshotStateList);
        } while (!zF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }

    public static final <R, T> R u(@qd.l SnapshotStateList<T> snapshotStateList, @qd.l Function1<? super x0<T>, ? extends R> function1) {
        e1 e1VarM = snapshotStateList.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return function1.invoke(a0.J((x0) e1VarM));
    }

    public static final <R, T> R v(@qd.l SnapshotStateList<T> snapshotStateList, @qd.l Function1<? super x0<T>, ? extends R> function1) {
        m mVarL;
        R rInvoke;
        e1 e1VarM = snapshotStateList.M();
        Intrinsics.n(e1VarM, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        x0 x0Var = (x0) e1VarM;
        synchronized (a0.O()) {
            m.f31262e.getClass();
            mVarL = a0.L();
            rInvoke = function1.invoke(a0.y0(x0Var, snapshotStateList, mVarL));
        }
        a0.a0(mVarL, snapshotStateList);
        return rInvoke;
    }
}