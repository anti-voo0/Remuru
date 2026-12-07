package androidx.compose.runtime;

import androidx.compose.runtime.m6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\b\u0005H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010#\u001a\u00020\f*\u00020 2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$\u001a>\u0010)\u001a\u00020\f\"\u0004\b\u0000\u0010\u0016*\u00020 2\b\u0010&\u001a\u0004\u0018\u00010%2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000'H\u0080\b¢\u0006\u0004\b)\u0010*\u001a1\u0010-\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b-\u0010.\u001a&\u0010/\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0080\b¢\u0006\u0004\b/\u0010.\u001a\u0018\u00100\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b0\u00101\u001a\u0018\u00102\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b2\u00101\u001a\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\nH\u0000¢\u0006\u0004\b5\u00106\u001a\u0017\u00107\u001a\u00020\f2\u0006\u00103\u001a\u00020\nH\u0000¢\u0006\u0004\b7\u00108\u001a5\u0010A\u001a\u00020@2\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020 2\f\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010>H\u0000¢\u0006\u0004\bA\u0010B\"\u001e\u0010G\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bD\u0010E\u0012\u0004\bF\u0010\u001d\"\"\u0010O\u001a\u00020H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N\"\u0014\u0010P\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010J\"\u001a\u0010R\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\b7\u0010J\u0012\u0004\bQ\u0010\u001d\" \u0010X\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b5\u0010T\u0012\u0004\bW\u0010\u001d\u001a\u0004\bU\u0010V\"\u001a\u0010Z\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\b0\u0010J\u0012\u0004\bY\u0010\u001d\" \u0010]\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b/\u0010T\u0012\u0004\b\\\u0010\u001d\u001a\u0004\b[\u0010V\"\u001a\u0010_\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\bA\u0010J\u0012\u0004\b^\u0010\u001d\" \u0010b\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bK\u0010T\u0012\u0004\ba\u0010\u001d\u001a\u0004\b`\u0010V\"\u001a\u0010d\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\b`\u0010J\u0012\u0004\bc\u0010\u001d\" \u0010g\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\ba\u0010T\u0012\u0004\bf\u0010\u001d\u001a\u0004\be\u0010V\"\u001a\u0010i\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\b^\u0010J\u0012\u0004\bh\u0010\u001d\" \u0010l\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bF\u0010T\u0012\u0004\bk\u0010\u001d\u001a\u0004\bj\u0010V\"\u001a\u0010n\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\bU\u0010J\u0012\u0004\bm\u0010\u001d\" \u0010<\u001a\u00020S8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bW\u0010T\u0012\u0004\bp\u0010\u001d\u001a\u0004\bo\u0010V\"\u001a\u0010r\u001a\u00020\u000f8\u0000X\u0081T¢\u0006\f\n\u0004\bQ\u0010J\u0012\u0004\bq\u0010\u001d\"\u0014\u0010t\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\bs\u0010J\"\u0014\u0010v\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b[\u0010u\"\u0018\u0010x\u001a\u00020\u000f*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010w\"\u0018\u0010{\u001a\u00020\u0002*\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\by\u0010z\"\u0018\u0010{\u001a\u00020\u0002*\u00020|8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u007f"}, d2 = {"T", "Landroidx/compose/runtime/h0;", "", "invalid", "Lkotlin/Function0;", "Landroidx/compose/runtime/p1;", "block", "c", "(Landroidx/compose/runtime/h0;ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "composer", "", "sourceInformation", "", "M", "(Landroidx/compose/runtime/h0;Ljava/lang/String;)V", "", "key", "O", "(Landroidx/compose/runtime/h0;ILjava/lang/String;)V", "G", "()Z", "info", "R", "(ILjava/lang/String;)V", "dirty1", "dirty2", "Q", "(IIILjava/lang/String;)V", "P", "()V", "N", "(Landroidx/compose/runtime/h0;)V", "Landroidx/compose/runtime/composer/gapbuffer/q;", "Le0/e;", "rememberManager", "H", "(Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;)V", "Landroidx/compose/runtime/g;", "anchor", "Lkotlin/Function2;", "cb", "S", "(Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/g;Lkotlin/jvm/functions/Function2;)V", "value", "lazyMessage", "K", "(ZLkotlin/jvm/functions/Function0;)V", "g", "f", "(Z)V", "J", "message", "", "e", "(Ljava/lang/String;)Ljava/lang/Void;", "d", "(Ljava/lang/String;)V", "Landroidx/compose/runtime/j1;", "composition", "Landroidx/compose/runtime/v4;", "reference", "slots", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/u4;", "h", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/gapbuffer/q;Landroidx/compose/runtime/h;)Landroidx/compose/runtime/u4;", "Landroidx/compose/runtime/f1;", "a", "Landroidx/compose/runtime/f1;", "m", "compositionTracer", "Landroidx/compose/runtime/tooling/f;", "b", "I", "i", "()I", "L", "(I)V", "composeStackTraceMode", "defaultsKey", "p", "invocationKey", "", "Ljava/lang/Object;", "n", "()Ljava/lang/Object;", "o", "invocation", "t", "providerKey", "r", "s", "provider", "l", "compositionLocalMapKey", "j", "k", "compositionLocalMap", "z", "providerValuesKey", "x", "y", "providerValues", "w", "providerMapsKey", "u", "v", "providerMaps", "C", "referenceKey", "A", "B", "D", "reuseKey", "q", "invalidGroupLocation", "Z", "EnableDebugRuntimeChecks", "(Landroidx/compose/runtime/composer/gapbuffer/q;)I", "nextGroup", "F", "(Landroidx/compose/runtime/composer/gapbuffer/q;)Z", "isAfterFirstChild", "Landroidx/compose/runtime/composer/gapbuffer/l;", "E", "(Landroidx/compose/runtime/composer/gapbuffer/l;)Z", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n+ 4 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 5 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 8 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 9 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 10 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,1584:1\n1409#1,4:1586\n1395#1,4:1590\n1#2:1585\n1#2:1680\n1#2:1688\n1028#3,3:1594\n1031#3,10:1637\n1042#3,2:1674\n190#4:1597\n191#4,5:1613\n196#4,6:1657\n203#4:1673\n842#5:1598\n844#5:1612\n845#5,3:1663\n848#5:1672\n329#6,6:1599\n339#6,3:1606\n342#6,2:1610\n345#6,6:1666\n1399#7:1605\n1270#7:1609\n809#8,2:1618\n812#8:1636\n813#8,3:1647\n816#8:1656\n200#9,16:1620\n217#9,6:1650\n207#10,4:1676\n212#10,3:1681\n207#10,4:1684\n212#10,3:1689\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1414#1:1586,4\n1416#1:1590,4\n1514#1:1680\n1574#1:1688\n1503#1:1594,3\n1503#1:1637,10\n1503#1:1674,2\n1503#1:1597\n1503#1:1613,5\n1503#1:1657,6\n1503#1:1673\n1503#1:1598\n1503#1:1612\n1503#1:1663,3\n1503#1:1672\n1503#1:1599,6\n1503#1:1606,3\n1503#1:1610,2\n1503#1:1666,6\n1503#1:1605\n1503#1:1609\n1503#1:1618,2\n1503#1:1636\n1503#1:1647,3\n1503#1:1656\n1503#1:1620,16\n1503#1:1650,6\n1514#1:1676,4\n1514#1:1681,3\n1574#1:1684,4\n1574#1:1689,3\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private static f1 f30783a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f30784b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30785c = -127;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30786d = 200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final Object f30787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30788f = 201;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final Object f30789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f30790h = 202;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final Object f30791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30792j = 203;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final Object f30793k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f30794l = 204;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final Object f30795m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f30796n = 206;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final Object f30797o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f30798p = 207;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f30799q = -2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final boolean f30800r = false;

    /* JADX INFO: compiled from: Composer.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/runtime/j0$a", "Landroidx/compose/runtime/o6;", "Landroidx/compose/runtime/m6;", "scope", "", "instance", "Landroidx/compose/runtime/g3;", "h", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Landroidx/compose/runtime/g3;", "", "d", "(Landroidx/compose/runtime/m6;)V", "value", "a", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements o6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j1 f30801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v4 f30802b;

        a(j1 j1Var, v4 v4Var) {
            this.f30801a = j1Var;
            this.f30802b = v4Var;
        }

        @Override // androidx.compose.runtime.o6
        public void a(Object obj) {
        }

        @Override // androidx.compose.runtime.o6
        public void d(m6 m6Var) {
        }

        @Override // androidx.compose.runtime.o6
        public g3 h(m6 m6Var, Object obj) {
            g3 g3VarH;
            j1 j1Var = this.f30801a;
            o6 o6Var = j1Var instanceof o6 ? (o6) j1Var : null;
            if (o6Var == null || (g3VarH = o6Var.h(m6Var, obj)) == null) {
                g3VarH = g3.IGNORED;
            }
            if (g3VarH != g3.IGNORED) {
                return g3VarH;
            }
            v4 v4Var = this.f30802b;
            v4Var.i(CollectionsKt.J4(v4Var.d(), new Pair(m6Var, obj)));
            return g3.SCHEDULED;
        }
    }

    static {
        androidx.compose.runtime.tooling.f.f31390b.getClass();
        f30784b = androidx.compose.runtime.tooling.f.f31391c;
        f30787e = new r5("provider");
        f30789g = new r5("provider");
        f30791i = new r5("compositionLocalMap");
        f30793k = new r5("providerValues");
        f30795m = new r5("providers");
        f30797o = new r5("reference");
    }

    @qd.l
    public static final Object A() {
        return f30797o;
    }

    @PublishedApi
    public static /* synthetic */ void B() {
    }

    @PublishedApi
    public static /* synthetic */ void C() {
    }

    @PublishedApi
    public static /* synthetic */ void D() {
    }

    public static final boolean E(@qd.l androidx.compose.runtime.composer.gapbuffer.l lVar) {
        return lVar.m() > lVar.z() + 1;
    }

    public static final boolean F(@qd.l androidx.compose.runtime.composer.gapbuffer.q qVar) {
        return qVar.i0() > qVar.l0() + 1;
    }

    @b0
    public static final boolean G() {
        f1 f1Var = f30783a;
        return f1Var != null && f1Var.a();
    }

    public static final void H(@qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.l final e0.e eVar) {
        qVar.c0(qVar.i0(), new Function2() { // from class: androidx.compose.runtime.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return j0.I(eVar, ((Integer) obj).intValue(), obj2);
            }
        });
        qVar.k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(e0.e eVar, int i10, Object obj) {
        if (obj instanceof c0) {
            eVar.f((c0) obj);
        }
        if (obj instanceof g7) {
            eVar.d((g7) obj);
        }
        if (obj instanceof m6) {
            ((m6) obj).E();
        }
        return Unit.f107790a;
    }

    public static final void J(boolean z10) {
        if (z10) {
            return;
        }
        d("Check failed");
    }

    public static final void K(boolean z10, @qd.l Function0<String> function0) {
        if (z10) {
            return;
        }
        d(function0.invoke());
    }

    public static final void L(int i10) {
        f30784b = i10;
    }

    @b0
    public static final void M(@qd.l h0 h0Var, @qd.l String str) {
        h0Var.D(str);
    }

    @b0
    public static final void N(@qd.l h0 h0Var) {
        h0Var.L();
    }

    @b0
    public static final void O(@qd.l h0 h0Var, int i10, @qd.l String str) {
        h0Var.G(i10, str);
    }

    @b0
    public static final void P() {
        f1 f1Var = f30783a;
        if (f1Var != null) {
            f1Var.c();
        }
    }

    @b0
    public static final void Q(int i10, int i11, int i12, @qd.l String str) {
        f1 f1Var = f30783a;
        if (f1Var != null) {
            f1Var.b(i10, i11, i12, str);
        }
    }

    public static final <R> void S(@qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.m g gVar, @qd.l Function2<? super Integer, ? super Integer, ? extends R> function2) {
        int iE;
        int iN0;
        if (gVar == null || !gVar.a()) {
            iE = -1;
            iN0 = -1;
        } else {
            iE = qVar.E(androidx.compose.runtime.composer.gapbuffer.f.a(gVar));
            iN0 = qVar.n0() - qVar.B1(iE);
        }
        function2.invoke(Integer.valueOf(iE), Integer.valueOf(iN0));
    }

    @b0
    public static final <T> T c(@qd.l h0 h0Var, boolean z10, @qd.l Function0<? extends T> function0) {
        T t10 = (T) h0Var.r0();
        if (!z10 && t10 != h0.f30440a.a()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        h0Var.h0(tInvoke);
        return tInvoke;
    }

    public static final void d(@qd.l String str) {
        throw new ComposeRuntimeError(android.support.v4.media.d.a("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    @qd.l
    public static final Void e(@qd.l String str) {
        throw new ComposeRuntimeError(android.support.v4.media.d.a("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void f(boolean z10) {
    }

    public static final void g(boolean z10, @qd.l Function0<String> function0) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    @qd.l
    public static final u4 h(@qd.l j1 j1Var, @qd.l v4 v4Var, @qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.m h<?> hVar) {
        v4 v4Var2;
        androidx.compose.runtime.composer.gapbuffer.n nVar;
        ?? arrayList;
        g gVar;
        long[] jArr;
        g gVar2;
        androidx.compose.runtime.composer.gapbuffer.n nVar2;
        int i10;
        long[] jArr2;
        long j10;
        int i11;
        boolean zR;
        Object obj;
        int i12;
        androidx.compose.runtime.composer.gapbuffer.n nVar3;
        long j11;
        Object obj2;
        androidx.compose.runtime.composer.gapbuffer.n nVar4 = new androidx.compose.runtime.composer.gapbuffer.n();
        if (qVar.h0()) {
            nVar4.w();
        }
        if (qVar.g0()) {
            nVar4.t();
        }
        int iI0 = qVar.i0();
        if (hVar != null && qVar.X0(iI0) > 0) {
            int iL0 = qVar.l0();
            while (iL0 > 0 && !qVar.I0(iL0)) {
                iL0 = qVar.Z0(iL0);
            }
            if (iL0 >= 0 && qVar.I0(iL0)) {
                Object objV0 = qVar.V0(iL0);
                int i13 = iL0 + 1;
                int iU0 = qVar.u0(iL0) + iL0;
                int iX0 = 0;
                while (i13 < iU0) {
                    int iU02 = qVar.u0(i13) + i13;
                    if (iU02 > iI0) {
                        break;
                    }
                    iX0 += qVar.I0(i13) ? 1 : qVar.X0(i13);
                    i13 = iU02;
                }
                int iX02 = qVar.I0(iI0) ? 1 : qVar.X0(iI0);
                hVar.n(objV0);
                hVar.b(iX0, iX02);
                hVar.o();
            }
        }
        g gVarA = v4Var.a();
        if (gVarA.a()) {
            Intrinsics.n(j1Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            p0 p0Var = (p0) j1Var;
            if (p0Var.f30980n.f6004e > 0) {
                arrayList = new ArrayList();
                androidx.collection.r2 r2Var = p0Var.f30980n;
                long[] jArr3 = r2Var.f6000a;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j12 = jArr3[i14];
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8;
                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & 255) < 128) {
                                    int i18 = (i14 << 3) + i17;
                                    int i19 = i15;
                                    Object obj3 = r2Var.f6001b[i18];
                                    gVar2 = gVarA;
                                    Object obj4 = r2Var.f6002c[i18];
                                    i10 = i17;
                                    Intrinsics.n(obj3, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                                    if (obj4 instanceof androidx.collection.s2) {
                                        Intrinsics.n(obj4, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        androidx.collection.s2 s2Var = (androidx.collection.s2) obj4;
                                        Object[] objArr = s2Var.f6033b;
                                        long[] jArr4 = s2Var.f6032a;
                                        jArr2 = jArr3;
                                        int length2 = jArr4.length - 2;
                                        if (length2 >= 0) {
                                            j10 = j12;
                                            int i20 = 0;
                                            while (true) {
                                                long j13 = jArr4[i20];
                                                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                                    int i22 = 0;
                                                    while (i22 < i21) {
                                                        if ((j13 & 255) < 128) {
                                                            i12 = i22;
                                                            int i23 = (i20 << 3) + i12;
                                                            j11 = j13;
                                                            Object obj5 = objArr[i23];
                                                            m6 m6Var = (m6) obj3;
                                                            g gVarI = m6Var.i();
                                                            if (gVarI != null) {
                                                                obj2 = obj3;
                                                                nVar3 = nVar4;
                                                                if (qVar.z0(androidx.compose.runtime.composer.gapbuffer.f.a(gVar2), androidx.compose.runtime.composer.gapbuffer.f.a(gVarI))) {
                                                                    arrayList.add(new Pair(m6Var, obj5));
                                                                    s2Var.n0(i23);
                                                                }
                                                                j13 = j11 >> i19;
                                                                i22 = i12 + 1;
                                                                obj3 = obj2;
                                                                nVar4 = nVar3;
                                                            } else {
                                                                nVar3 = nVar4;
                                                            }
                                                        } else {
                                                            i12 = i22;
                                                            nVar3 = nVar4;
                                                            j11 = j13;
                                                        }
                                                        obj2 = obj3;
                                                        j13 = j11 >> i19;
                                                        i22 = i12 + 1;
                                                        obj3 = obj2;
                                                        nVar4 = nVar3;
                                                    }
                                                    nVar2 = nVar4;
                                                    obj = obj3;
                                                    if (i21 != i19) {
                                                        break;
                                                    }
                                                } else {
                                                    nVar2 = nVar4;
                                                    obj = obj3;
                                                }
                                                if (i20 == length2) {
                                                    break;
                                                }
                                                i20++;
                                                obj3 = obj;
                                                nVar4 = nVar2;
                                                i19 = 8;
                                            }
                                        } else {
                                            nVar2 = nVar4;
                                            j10 = j12;
                                        }
                                        zR = s2Var.r();
                                    } else {
                                        nVar2 = nVar4;
                                        jArr2 = jArr3;
                                        j10 = j12;
                                        Intrinsics.n(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        m6 m6Var2 = (m6) obj3;
                                        g gVarI2 = m6Var2.i();
                                        if (gVarI2 == null || !qVar.z0(androidx.compose.runtime.composer.gapbuffer.f.a(gVar2), androidx.compose.runtime.composer.gapbuffer.f.a(gVarI2))) {
                                            zR = false;
                                        } else {
                                            arrayList.add(new Pair(m6Var2, obj4));
                                            zR = true;
                                        }
                                    }
                                    if (zR) {
                                        r2Var.o0(i18);
                                    }
                                    i11 = 8;
                                } else {
                                    gVar2 = gVarA;
                                    nVar2 = nVar4;
                                    i10 = i17;
                                    jArr2 = jArr3;
                                    j10 = j12;
                                    i11 = i15;
                                }
                                j12 = j10 >> i11;
                                i17 = i10 + 1;
                                i15 = i11;
                                gVarA = gVar2;
                                jArr3 = jArr2;
                                nVar4 = nVar2;
                            }
                            gVar = gVarA;
                            nVar = nVar4;
                            jArr = jArr3;
                            if (i16 != i15) {
                                break;
                            }
                        } else {
                            gVar = gVarA;
                            nVar = nVar4;
                            jArr = jArr3;
                        }
                        if (i14 == length) {
                            break;
                        }
                        i14++;
                        gVarA = gVar;
                        jArr3 = jArr;
                        nVar4 = nVar;
                    }
                } else {
                    nVar = nVar4;
                }
            } else {
                nVar = nVar4;
                arrayList = EmptyList.f107855a;
            }
            v4Var2 = v4Var;
            v4Var2.i(CollectionsKt.I4(v4Var.d(), (Iterable) arrayList));
        } else {
            v4Var2 = v4Var;
            nVar = nVar4;
        }
        androidx.compose.runtime.composer.gapbuffer.q qVarE0 = nVar.E0();
        try {
            qVarE0.I();
            qVarE0.J1(t4.f31363a, v4Var2.c());
            androidx.compose.runtime.composer.gapbuffer.q.M0(qVarE0, 0, 1, null);
            qVarE0.R1(v4Var2.g());
            List<androidx.compose.runtime.composer.gapbuffer.e> listU0 = qVar.U0(androidx.compose.runtime.composer.gapbuffer.f.a(v4Var2.a()), 1, qVarE0);
            qVarE0.v1();
            qVarE0.W();
            qVarE0.X();
            qVarE0.N(true);
            androidx.compose.runtime.composer.gapbuffer.n nVar5 = nVar;
            u4 u4Var = new u4(nVar5);
            m6.a aVar = m6.f30916h;
            if (!aVar.b(nVar5, listU0)) {
                return u4Var;
            }
            a aVar2 = new a(j1Var, v4Var2);
            qVarE0 = nVar5.E0();
            try {
                aVar.a(qVarE0, listU0, aVar2);
                Unit unit = Unit.f107790a;
                qVarE0.N(true);
                return u4Var;
            } finally {
            }
        } finally {
        }
    }

    public static final int i() {
        return f30784b;
    }

    @qd.l
    public static final Object j() {
        return f30791i;
    }

    @PublishedApi
    public static /* synthetic */ void k() {
    }

    @PublishedApi
    public static /* synthetic */ void l() {
    }

    private static /* synthetic */ void m() {
    }

    @qd.l
    public static final Object n() {
        return f30787e;
    }

    @PublishedApi
    public static /* synthetic */ void o() {
    }

    @PublishedApi
    public static /* synthetic */ void p() {
    }

    private static final int q(androidx.compose.runtime.composer.gapbuffer.q qVar) {
        return qVar.u0(qVar.i0()) + qVar.i0();
    }

    @qd.l
    public static final Object r() {
        return f30789g;
    }

    @PublishedApi
    public static /* synthetic */ void s() {
    }

    @PublishedApi
    public static /* synthetic */ void t() {
    }

    @qd.l
    public static final Object u() {
        return f30795m;
    }

    @PublishedApi
    public static /* synthetic */ void v() {
    }

    @PublishedApi
    public static /* synthetic */ void w() {
    }

    @qd.l
    public static final Object x() {
        return f30793k;
    }

    @PublishedApi
    public static /* synthetic */ void y() {
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }
}