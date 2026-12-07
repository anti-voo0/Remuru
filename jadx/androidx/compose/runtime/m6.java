package androidx.compose.runtime;

import androidx.compose.runtime.m1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecomposeScopeImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b1\b\u0001\u0018\u0000 w2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001$B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\r\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\b2\u0018\u0010\u000b\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\fH\u0082\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0007J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u001fJ)\u0010$\u001a\u00020\u00142\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\"H\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0014¢\u0006\u0004\b)\u0010\u001fJ\u0015\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\n¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\u00142\n\u0010*\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b0\u0010,J\r\u00101\u001a\u00020\u0014¢\u0006\u0004\b1\u0010\u001fJ#\u00104\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0014\u0018\u0001022\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b4\u00105R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u0007R\u0016\u0010<\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010D\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010ER\u0016\u0010F\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010;R\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010HR*\u0010K\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010JR\u001c\u0010N\u001a\u0004\u0018\u00010\n8VX\u0097\u0004¢\u0006\f\u0012\u0004\bM\u0010\u001f\u001a\u0004\b:\u0010LR$\u0010S\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010V\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8@@BX\u0080\u000e¢\u0006\f\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR\u0011\u0010X\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bW\u0010PR\u0011\u0010Z\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bY\u0010PR$\u0010]\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010P\"\u0004\b\\\u0010RR$\u0010`\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010P\"\u0004\b_\u0010RR$\u0010c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010P\"\u0004\bb\u0010RR$\u0010f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010P\"\u0004\be\u0010RR$\u0010i\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010P\"\u0004\bh\u0010RR$\u0010k\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010P\"\u0004\b;\u0010RR$\u0010n\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010P\"\u0004\bm\u0010RR$\u0010q\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010P\"\u0004\bp\u0010RR$\u0010t\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010P\"\u0004\bs\u0010RR\u0011\u0010v\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bu\u0010P¨\u0006x"}, d2 = {"Landroidx/compose/runtime/m6;", "Landroidx/compose/runtime/o7;", "Landroidx/compose/runtime/k6;", "Landroidx/compose/runtime/tooling/w;", "Landroidx/compose/runtime/o6;", "owner", "<init>", "(Landroidx/compose/runtime/o6;)V", "Landroidx/compose/runtime/n1;", "Landroidx/collection/r2;", "", "dependencies", "", "e", "(Landroidx/compose/runtime/n1;Landroidx/collection/r2;)Z", "", "flag", "m", "(I)Z", "value", "", "K", "(IZ)V", "Landroidx/compose/runtime/h0;", "composer", "f", "(Landroidx/compose/runtime/h0;)V", "Landroidx/compose/runtime/g3;", "z", "(Ljava/lang/Object;)Landroidx/compose/runtime/g3;", "E", "()V", "d", "invalidate", "Lkotlin/Function2;", "block", "a", "(Lkotlin/jvm/functions/Function2;)V", "token", "V", "(I)V", "G", "instance", "D", "(Ljava/lang/Object;)Z", "C", "(Landroidx/compose/runtime/n1;Ljava/lang/Object;)V", "instances", "B", "F", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "g", "(I)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/o6;", "p", "()Landroidx/compose/runtime/o6;", "M", "b", "I", "flags", "Landroidx/compose/runtime/g;", "c", "Landroidx/compose/runtime/g;", "i", "()Landroidx/compose/runtime/g;", "H", "(Landroidx/compose/runtime/g;)V", "anchor", "Lkotlin/jvm/functions/Function2;", "currentToken", "Landroidx/collection/m2;", "Landroidx/collection/m2;", "trackedInstances", "Landroidx/collection/r2;", "trackedDependencies", "()Ljava/lang/Object;", "o", "identity", "s", "()Z", "P", "(Z)V", "rereading", "w", "T", "skipped", "y", "valid", "j", "canRecompose", "x", "U", "used", "v", "S", "reusing", "t", "Q", "resetReusing", "q", "N", "paused", "u", "R", "resuming", "k", "defaultsInScope", "l", "J", "defaultsInvalid", "r", "O", "requiresRecompose", "n", "L", "forcedRecompose", "A", "isConditional", "h", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 6 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n*L\n1#1,450:1\n413#1:451\n417#1,8:452\n413#1:460\n417#1,8:461\n413#1:469\n417#1,8:470\n413#1:478\n417#1,8:479\n413#1:487\n417#1,8:488\n413#1:496\n417#1,8:497\n413#1:505\n417#1,8:506\n413#1:514\n417#1,8:515\n413#1:523\n417#1,8:524\n413#1:532\n417#1,8:533\n413#1:541\n417#1,8:542\n1#2:550\n256#3,2:551\n231#3,3:553\n200#3,7:556\n211#3,3:564\n214#3,9:568\n234#3:577\n258#3:578\n1399#4:563\n1270#4:567\n1399#4:589\n1270#4:593\n1399#4:615\n1270#4:619\n1399#4:638\n1270#4:642\n395#5,4:579\n367#5,6:583\n377#5,3:590\n380#5,9:594\n399#5:603\n423#5:604\n395#5,4:605\n367#5,6:609\n377#5,3:616\n380#5,9:620\n399#5:629\n424#5:630\n367#5,6:632\n377#5,3:639\n380#5,2:643\n383#5,6:649\n775#6:631\n777#6,4:645\n781#6:655\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl\n*L\n122#1:451\n124#1:452,8\n132#1:460\n134#1:461,8\n142#1:469\n144#1:470,8\n149#1:478\n151#1:479,8\n156#1:487\n158#1:488,8\n168#1:496\n170#1:497,8\n178#1:505\n180#1:506,8\n189#1:514\n191#1:515,8\n256#1:523\n258#1:524,8\n267#1:532\n269#1:533,8\n274#1:541\n276#1:542,8\n347#1:551,2\n347#1:553,3\n347#1:556,7\n347#1:564,3\n347#1:568,9\n347#1:577\n347#1:578\n347#1:563\n347#1:567\n369#1:589\n369#1:593\n389#1:615\n389#1:619\n396#1:638\n396#1:642\n369#1:579,4\n369#1:583,6\n369#1:590,3\n369#1:594,9\n369#1:603\n389#1:604\n389#1:605,4\n389#1:609,6\n389#1:616,3\n389#1:620,9\n389#1:629\n389#1:630\n396#1:632,6\n396#1:639,3\n396#1:643,2\n396#1:649,6\n396#1:631\n396#1:645,4\n396#1:655\n*E\n"})
public final class m6 implements o7, k6, androidx.compose.runtime.tooling.w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f30916h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30917i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private o6 f30918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private g f30920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Function2<? super h0, ? super Integer, Unit> f30921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.collection.m2<Object> f30923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.collection.r2<n1<?>, Object> f30924g;

    /* JADX INFO: compiled from: RecomposeScopeImpl.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/m6$a;", "", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchors", "Landroidx/compose/runtime/o6;", "newOwner", "", "a", "(Landroidx/compose/runtime/composer/gapbuffer/q;Ljava/util/List;Landroidx/compose/runtime/o6;)V", "Landroidx/compose/runtime/composer/gapbuffer/n;", "", "b", "(Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,450:1\n35#2,5:451\n106#2:456\n35#2,5:457\n107#2:462\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n*L\n433#1:451,5\n444#1:456\n444#1:457,5\n444#1:462\n*E\n"})
    public static final class a {
        private a() {
        }

        public final void a(@qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l List<androidx.compose.runtime.composer.gapbuffer.e> list, @qd.l o6 o6Var) {
            List<androidx.compose.runtime.composer.gapbuffer.e> list2 = list;
            if (list2.isEmpty()) {
                return;
            }
            int size = list2.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object objY1 = qVar.y1(list.get(i10), 0);
                m6 m6Var = objY1 instanceof m6 ? (m6) objY1 : null;
                if (m6Var != null) {
                    m6Var.d(o6Var);
                }
            }
        }

        public final boolean b(@qd.l androidx.compose.runtime.composer.gapbuffer.n nVar, @qd.l List<androidx.compose.runtime.composer.gapbuffer.e> list) {
            List<androidx.compose.runtime.composer.gapbuffer.e> list2 = list;
            if (!list2.isEmpty()) {
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.compose.runtime.composer.gapbuffer.e eVar = list.get(i10);
                    if (nVar.F0(eVar) && (nVar.P0(nVar.a0(eVar), 0) instanceof m6)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public m6(@qd.m o6 o6Var) {
        this.f30918a = o6Var;
    }

    private final void K(int i10, boolean z10) {
        int i11 = this.f30919b;
        this.f30919b = z10 ? i10 | i11 : (~i10) & i11;
    }

    private final void P(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 32 : i10 & (-33);
    }

    private final void T(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 16 : i10 & (-17);
    }

    private final boolean e(n1<?> n1Var, androidx.collection.r2<n1<?>, Object> r2Var) {
        Intrinsics.n(n1Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        r8<?> r8VarG = n1Var.g();
        if (r8VarG == null) {
            r8VarG = x8.c();
        }
        return !r8VarG.b(((m1.a) n1Var.W()).d(), r2Var.p(n1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit h(m6 m6Var, int i10, androidx.collection.m2 m2Var, l0 l0Var) {
        int i11;
        if (m6Var.f30922e == i10 && Intrinsics.g(m2Var, m6Var.f30923f) && (l0Var instanceof p0)) {
            long[] jArr = m2Var.f6281a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j10 = jArr[i12];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((255 & j10) < 128) {
                                int i16 = (i12 << 3) + i15;
                                Object obj = m2Var.f6282b[i16];
                                boolean z10 = m2Var.f6283c[i16] != i10;
                                if (z10) {
                                    p0 p0Var = (p0) l0Var;
                                    p0Var.b0(obj, m6Var);
                                    i11 = i13;
                                    if (obj instanceof n1) {
                                        p0Var.a0((n1) obj);
                                        androidx.collection.r2<n1<?>, Object> r2Var = m6Var.f30924g;
                                        if (r2Var != null) {
                                            r2Var.l0((n1<?>) obj);
                                        }
                                    }
                                } else {
                                    i11 = i13;
                                }
                                if (z10) {
                                    m2Var.j0(i16);
                                }
                            } else {
                                i11 = i13;
                            }
                            j10 >>= i11;
                            i15++;
                            i13 = i11;
                        }
                        if (i14 != i13) {
                            break;
                        }
                        if (i12 == length) {
                            break;
                        }
                        i12++;
                    }
                }
            }
        }
        return Unit.f107790a;
    }

    private final boolean m(int i10) {
        return (i10 & this.f30919b) != 0;
    }

    @androidx.compose.runtime.tooling.g
    public static /* synthetic */ void o() {
    }

    private final boolean s() {
        return (this.f30919b & 32) != 0;
    }

    public final boolean A() {
        return this.f30924g != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(@qd.m Object obj) {
        androidx.collection.r2<n1<?>, Object> r2Var;
        if (obj == null || (r2Var = this.f30924g) == null) {
            return true;
        }
        if (obj instanceof n1) {
            return e((n1) obj, r2Var);
        }
        if (!(obj instanceof androidx.collection.j3)) {
            return true;
        }
        androidx.collection.j3 j3Var = (androidx.collection.j3) obj;
        if (j3Var.s()) {
            Object[] objArr = j3Var.f6033b;
            long[] jArr = j3Var.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj2 = objArr[(i10 << 3) + i12];
                                if (!(obj2 instanceof n1) || e((n1) obj2, r2Var)) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return false;
    }

    public final void C(@qd.l n1<?> n1Var, @qd.m Object obj) {
        androidx.collection.r2<n1<?>, Object> r2Var = this.f30924g;
        if (r2Var == null) {
            r2Var = new androidx.collection.r2<>(0, 1, null);
            this.f30924g = r2Var;
        }
        r2Var.q0(n1Var, obj);
    }

    public final boolean D(@qd.l Object obj) {
        int i10 = 0;
        if (s()) {
            return false;
        }
        androidx.collection.m2<Object> m2Var = this.f30923f;
        int i11 = 1;
        if (m2Var == null) {
            m2Var = new androidx.collection.m2<>(i10, i11, null);
            this.f30923f = m2Var;
        }
        return m2Var.d0(obj, this.f30922e, -1) == this.f30922e;
    }

    public final void E() {
        o6 o6Var = this.f30918a;
        if (o6Var != null) {
            o6Var.d(this);
        }
        this.f30918a = null;
        this.f30923f = null;
        this.f30924g = null;
        this.f30921d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F() {
        androidx.collection.m2<Object> m2Var;
        o6 o6Var = this.f30918a;
        if (o6Var == null || (m2Var = this.f30923f) == null) {
            return;
        }
        P(true);
        try {
            Object[] objArr = m2Var.f6282b;
            int[] iArr = m2Var.f6283c;
            long[] jArr = m2Var.f6281a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr[i13];
                                int i14 = iArr[i13];
                                o6Var.a(obj);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 == length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } finally {
            P(false);
        }
    }

    public final void G() {
        if (v()) {
            return;
        }
        T(true);
    }

    public final void H(@qd.m g gVar) {
        this.f30920c = gVar;
    }

    public final void I(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 2 : i10 & (-3);
    }

    public final void J(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 4 : i10 & (-5);
    }

    public final void L(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 64 : i10 & (-65);
    }

    public final void M(@qd.m o6 o6Var) {
        this.f30918a = o6Var;
    }

    public final void N(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 256 : i10 & (-257);
    }

    public final void O(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 8 : i10 & (-9);
    }

    public final void Q(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 1024 : i10 & (-1025);
    }

    public final void R(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 512 : i10 & (-513);
    }

    public final void S(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 128 : i10 & (-129);
    }

    public final void U(boolean z10) {
        int i10 = this.f30919b;
        this.f30919b = z10 ? i10 | 1 : i10 & (-2);
    }

    public final void V(int i10) {
        this.f30922e = i10;
        T(false);
    }

    @Override // androidx.compose.runtime.o7
    public void a(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        this.f30921d = function2;
    }

    @Override // androidx.compose.runtime.tooling.w
    @qd.m
    public Object b() {
        return this.f30920c;
    }

    public final void d(@qd.l o6 o6Var) {
        this.f30918a = o6Var;
    }

    public final void f(@qd.l h0 h0Var) {
        Function2<? super h0, ? super Integer, Unit> function2 = this.f30921d;
        if (function2 == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
        function2.invoke(h0Var, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Function1<l0, Unit> g(final int i10) {
        final androidx.collection.m2<Object> m2Var = this.f30923f;
        if (m2Var != null && !w()) {
            Object[] objArr = m2Var.f6282b;
            int[] iArr = m2Var.f6283c;
            long[] jArr = m2Var.f6281a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = objArr[i14];
                                if (iArr[i14] != i10) {
                                    return new Function1() { // from class: androidx.compose.runtime.l6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return m6.h(this.f30851a, i10, m2Var, (l0) obj2);
                                        }
                                    };
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        return null;
    }

    @qd.m
    public final g i() {
        return this.f30920c;
    }

    @Override // androidx.compose.runtime.k6
    public void invalidate() {
        o6 o6Var = this.f30918a;
        if (o6Var != null) {
            o6Var.h(this, null);
        }
    }

    public final boolean j() {
        return this.f30921d != null;
    }

    public final boolean k() {
        return (this.f30919b & 2) != 0;
    }

    public final boolean l() {
        return (this.f30919b & 4) != 0;
    }

    public final boolean n() {
        return (this.f30919b & 64) != 0;
    }

    @qd.m
    public final o6 p() {
        return this.f30918a;
    }

    public final boolean q() {
        return (this.f30919b & 256) != 0;
    }

    public final boolean r() {
        return (this.f30919b & 8) != 0;
    }

    public final boolean t() {
        return (this.f30919b & 1024) != 0;
    }

    public final boolean u() {
        return (this.f30919b & 512) != 0;
    }

    public final boolean v() {
        return (this.f30919b & 128) != 0;
    }

    public final boolean w() {
        return (this.f30919b & 16) != 0;
    }

    public final boolean x() {
        return (this.f30919b & 1) != 0;
    }

    public final boolean y() {
        if (this.f30918a != null) {
            g gVar = this.f30920c;
            if (gVar != null ? gVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final g3 z(@qd.m Object obj) {
        g3 g3VarH;
        o6 o6Var = this.f30918a;
        return (o6Var == null || (g3VarH = o6Var.h(this, obj)) == null) ? g3.IGNORED : g3VarH;
    }
}