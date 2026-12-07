package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.h6;
import androidx.compose.foundation.text.i6;
import androidx.compose.foundation.text.selection.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000e\n\u0002\b\u0004\b!\u0018\u0000 W*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0001-B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0082\u0010¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u0017*\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J=\u0010-\u001a\u00028\u0000\"\u0004\b\u0001\u0010'*\u00028\u00012\b\b\u0002\u0010(\u001a\u00020\u00142\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020*0)¢\u0006\u0002\b+H\u0084\b¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020*2\u0006\u0010$\u001a\u00020\u0017H\u0004¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020*2\u0006\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0017H\u0004¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00028\u0000¢\u0006\u0004\b5\u0010\u0010J\r\u00106\u001a\u00028\u0000¢\u0006\u0004\b6\u0010\u0010J\r\u00107\u001a\u00028\u0000¢\u0006\u0004\b7\u0010\u0010J\r\u00108\u001a\u00028\u0000¢\u0006\u0004\b8\u0010\u0010J&\u0010:\u001a\u00028\u00002\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020*0)¢\u0006\u0002\b+¢\u0006\u0004\b:\u0010;J&\u0010<\u001a\u00028\u00002\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020*0)¢\u0006\u0002\b+¢\u0006\u0004\b<\u0010;J\r\u0010=\u001a\u00020\u0017¢\u0006\u0004\b=\u0010!J\r\u0010>\u001a\u00020\u0017¢\u0006\u0004\b>\u0010!J\r\u0010?\u001a\u00020\u0017¢\u0006\u0004\b?\u0010!J\r\u0010@\u001a\u00028\u0000¢\u0006\u0004\b@\u0010\u0010J\r\u0010A\u001a\u00028\u0000¢\u0006\u0004\bA\u0010\u0010J\r\u0010B\u001a\u00028\u0000¢\u0006\u0004\bB\u0010\u0010J\r\u0010C\u001a\u00028\u0000¢\u0006\u0004\bC\u0010\u0010J\u000f\u0010D\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bF\u0010EJ\r\u0010G\u001a\u00028\u0000¢\u0006\u0004\bG\u0010\u0010J\r\u0010H\u001a\u00028\u0000¢\u0006\u0004\bH\u0010\u0010J\r\u0010I\u001a\u00028\u0000¢\u0006\u0004\bI\u0010\u0010J\r\u0010J\u001a\u00028\u0000¢\u0006\u0004\bJ\u0010\u0010J\u000f\u0010K\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bK\u0010EJ\r\u0010L\u001a\u00028\u0000¢\u0006\u0004\bL\u0010\u0010J\u000f\u0010M\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bM\u0010EJ\r\u0010N\u001a\u00028\u0000¢\u0006\u0004\bN\u0010\u0010J\r\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0001\u0010\u0010J\r\u0010'\u001a\u00028\u0000¢\u0006\u0004\b'\u0010\u0010J\r\u0010O\u001a\u00028\u0000¢\u0006\u0004\bO\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bS\u0010H\u001a\u0004\bT\u0010UR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b:\u0010Y\u001a\u0004\bZ\u0010[R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b<\u0010\\\u001a\u0004\b]\u0010^R\"\u0010b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010H\u001a\u0004\b_\u0010U\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010P\u001a\u0004\bc\u0010R\"\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Landroidx/compose/foundation/text/selection/m;", "T", "", "Landroidx/compose/ui/text/f;", "originalText", "Landroidx/compose/ui/text/t4;", "originalSelection", "Landroidx/compose/ui/text/m4;", "layoutResult", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/selection/u5;", "state", "<init>", "(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "L", "()Landroidx/compose/foundation/text/selection/m;", "I", "K", "N", "", "D", "()Z", "", "currentOffset", "q", "(Landroidx/compose/ui/text/m4;I)I", "x", "m", "j", "linesAmount", "E", "d0", "()I", "f0", "e0", "offset", "c", "(I)I", "U", "resetCachedX", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Ljava/lang/Object;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/selection/m;", "a0", "(I)V", "start", "end", "b0", "(II)V", "X", "f", "G", "O", "or", "d", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/selection/m;", "e", "w", "v", "o", "R", "Q", "H", "P", "p", "()Ljava/lang/Integer;", "z", "M", "J", "W", "F", "l", "V", "i", "S", "Y", "Landroidx/compose/ui/text/f;", "u", "()Landroidx/compose/ui/text/f;", "b", "t", "()J", "Landroidx/compose/ui/text/m4;", "h", "()Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/input/m0;", "s", "()Landroidx/compose/ui/text/input/m0;", "Landroidx/compose/foundation/text/selection/u5;", "B", "()Landroidx/compose/foundation/text/selection/u5;", "A", "c0", "(J)V", "selection", "g", "Z", "(Landroidx/compose/ui/text/f;)V", "annotatedString", "", "C", "()Ljava/lang/String;", "text", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,413:1\n74#1,8:414\n74#1,8:422\n74#1,8:430\n74#1,8:438\n74#1,8:446\n74#1,8:454\n74#1,8:462\n74#1,8:470\n74#1,8:478\n74#1,8:486\n74#1,8:494\n74#1,8:502\n74#1,6:510\n81#1:517\n74#1,8:518\n74#1,8:526\n74#1,8:534\n75#1,7:542\n75#1,7:549\n74#1,8:556\n74#1,8:564\n74#1,8:572\n74#1,8:580\n75#1,7:588\n1#2:516\n30#3:595\n53#4,3:596\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n*L\n92#1:414,8\n94#1:422,8\n96#1:430,8\n104#1:438,8\n113#1:446,8\n126#1:454,8\n158#1:462,8\n163#1:470,8\n168#1:478,8\n170#1:486,8\n172#1:494,8\n180#1:502,8\n190#1:510,6\n190#1:517\n194#1:518,8\n196#1:526,8\n204#1:534,8\n213#1:542,7\n216#1:549,7\n220#1:556,8\n224#1:564,8\n226#1:572,8\n234#1:580,8\n244#1:588,7\n322#1:595\n322#1:596,3\n*E\n"})
public abstract class m<T extends m<T>> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f15529h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f15530i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f15531j = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.f f15532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.m4 f15534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.m0 f15535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u5 f15536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.f f15538g;

    /* JADX INFO: compiled from: TextPreparedSelection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/selection/m$a;", "", "<init>", "()V", "", "NoCharacterFound", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ m(androidx.compose.ui.text.f fVar, long j10, androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.text.input.m0 m0Var, u5 u5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, j10, m4Var, m0Var, u5Var);
    }

    private final boolean D() {
        androidx.compose.ui.text.m4 m4Var = this.f15534c;
        return (m4Var != null ? m4Var.z(d0()) : null) != androidx.compose.ui.text.style.k.Rtl;
    }

    private final int E(androidx.compose.ui.text.m4 m4Var, int i10) {
        int iD0 = d0();
        if (this.f15536e.a() == null) {
            this.f15536e.c(Float.valueOf(m4Var.e(iD0).t()));
        }
        int iR = m4Var.r(iD0) + i10;
        if (iR < 0) {
            return 0;
        }
        if (iR >= m4Var.o()) {
            return this.f15538g.m().length();
        }
        float fN = m4Var.n(iR) - 1;
        Float fA = this.f15536e.a();
        Intrinsics.m(fA);
        float fFloatValue = fA.floatValue();
        if ((D() && fFloatValue >= m4Var.u(iR)) || (!D() && fFloatValue <= m4Var.t(iR))) {
            return m4Var.p(iR, true);
        }
        return this.f15535d.a(m4Var.y((((long) Float.floatToRawIntBits(fA.floatValue())) << 32) | (((long) Float.floatToRawIntBits(fN)) & 4294967295L)));
    }

    private final T I() {
        int iO;
        this.f15536e.b();
        if (this.f15538g.m().length() > 0 && (iO = o()) != -1) {
            b0(iO, iO);
        }
        return this;
    }

    private final T K() {
        Integer numP;
        this.f15536e.b();
        if (this.f15538g.m().length() > 0 && (numP = p()) != null) {
            int iIntValue = numP.intValue();
            b0(iIntValue, iIntValue);
        }
        return this;
    }

    private final T L() {
        int iV;
        this.f15536e.b();
        if (this.f15538g.m().length() > 0 && (iV = v()) != -1) {
            b0(iV, iV);
        }
        return this;
    }

    private final T N() {
        Integer numZ;
        this.f15536e.b();
        if (this.f15538g.m().length() > 0 && (numZ = z()) != null) {
            int iIntValue = numZ.intValue();
            b0(iIntValue, iIntValue);
        }
        return this;
    }

    public static m b(m mVar, Object obj, boolean z10, Function1 function1, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if (z10) {
            mVar.f15536e.b();
        }
        if (mVar.f15538g.m().length() > 0) {
            function1.invoke(obj);
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return (m) obj;
    }

    private final int c(int i10) {
        int length = this.f15538g.m().length() - 1;
        return i10 > length ? length : i10;
    }

    private final int d0() {
        return this.f15535d.b(androidx.compose.ui.text.t4.i(this.f15537f));
    }

    private final int e0() {
        return this.f15535d.b(androidx.compose.ui.text.t4.k(this.f15537f));
    }

    private final int f0() {
        return this.f15535d.b(androidx.compose.ui.text.t4.l(this.f15537f));
    }

    private final int j(androidx.compose.ui.text.m4 m4Var, int i10) {
        return this.f15535d.a(m4Var.p(m4Var.r(i10), true));
    }

    static /* synthetic */ int k(m mVar, androidx.compose.ui.text.m4 m4Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = mVar.e0();
        }
        return mVar.j(m4Var, i10);
    }

    private final int m(androidx.compose.ui.text.m4 m4Var, int i10) {
        return this.f15535d.a(m4Var.v(m4Var.r(i10)));
    }

    static /* synthetic */ int n(m mVar, androidx.compose.ui.text.m4 m4Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = mVar.f0();
        }
        return mVar.m(m4Var, i10);
    }

    private final int q(androidx.compose.ui.text.m4 m4Var, int i10) {
        while (i10 < this.f15532a.length()) {
            long jD = m4Var.D(c(i10));
            if (androidx.compose.ui.text.t4.i(jD) > i10) {
                return this.f15535d.a((int) (jD & 4294967295L));
            }
            i10++;
        }
        return this.f15532a.length();
    }

    static /* synthetic */ int r(m mVar, androidx.compose.ui.text.m4 m4Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i11 & 1) != 0) {
            i10 = mVar.d0();
        }
        return mVar.q(m4Var, i10);
    }

    private final int x(androidx.compose.ui.text.m4 m4Var, int i10) {
        while (i10 > 0) {
            long jD = m4Var.D(c(i10));
            if (androidx.compose.ui.text.t4.n(jD) < i10) {
                return this.f15535d.a((int) (jD >> 32));
            }
            i10--;
        }
        return 0;
    }

    static /* synthetic */ int y(m mVar, androidx.compose.ui.text.m4 m4Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i11 & 1) != 0) {
            i10 = mVar.d0();
        }
        return mVar.x(m4Var, i10);
    }

    public final long A() {
        return this.f15537f;
    }

    @qd.l
    public final u5 B() {
        return this.f15536e;
    }

    @qd.l
    public final String C() {
        return this.f15538g.m();
    }

    @qd.l
    public final T F() {
        androidx.compose.ui.text.m4 m4Var;
        if (this.f15538g.m().length() > 0 && (m4Var = this.f15534c) != null) {
            int iE = E(m4Var, 1);
            b0(iE, iE);
        }
        return this;
    }

    @qd.l
    public final T G() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (D()) {
                L();
            } else {
                I();
            }
        }
        return this;
    }

    @qd.l
    public final T H() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (D()) {
                N();
            } else {
                K();
            }
        }
        return this;
    }

    @qd.l
    public final T J() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            int iA = h6.a(this.f15538g.m(), androidx.compose.ui.text.t4.k(this.f15537f));
            if (iA == androidx.compose.ui.text.t4.k(this.f15537f) && iA != this.f15538g.m().length()) {
                iA = h6.a(this.f15538g.m(), iA + 1);
            }
            b0(iA, iA);
        }
        return this;
    }

    @qd.l
    public final T M() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            int iB = h6.b(this.f15538g.m(), androidx.compose.ui.text.t4.l(this.f15537f));
            if (iB == androidx.compose.ui.text.t4.l(this.f15537f) && iB != 0) {
                iB = h6.b(this.f15538g.m(), iB - 1);
            }
            b0(iB, iB);
        }
        return this;
    }

    @qd.l
    public final T O() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (D()) {
                I();
            } else {
                L();
            }
        }
        return this;
    }

    @qd.l
    public final T P() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (D()) {
                K();
            } else {
                N();
            }
        }
        return this;
    }

    @qd.l
    public final T Q() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            int length = this.f15538g.m().length();
            b0(length, length);
        }
        return this;
    }

    @qd.l
    public final T R() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            b0(0, 0);
        }
        return this;
    }

    @qd.l
    public final T S() {
        Integer numI;
        this.f15536e.b();
        if (this.f15538g.m().length() > 0 && (numI = i()) != null) {
            int iIntValue = numI.intValue();
            b0(iIntValue, iIntValue);
        }
        return this;
    }

    @qd.l
    public final T T() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (D()) {
                V();
            } else {
                S();
            }
        }
        return this;
    }

    @qd.l
    public final T U() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (D()) {
                S();
            } else {
                V();
            }
        }
        return this;
    }

    @qd.l
    public final T V() {
        Integer numL;
        this.f15536e.b();
        if (this.f15538g.m().length() > 0 && (numL = l()) != null) {
            int iIntValue = numL.intValue();
            b0(iIntValue, iIntValue);
        }
        return this;
    }

    @qd.l
    public final T W() {
        androidx.compose.ui.text.m4 m4Var;
        if (this.f15538g.m().length() > 0 && (m4Var = this.f15534c) != null) {
            int iE = E(m4Var, -1);
            b0(iE, iE);
        }
        return this;
    }

    @qd.l
    public final T X() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            b0(0, this.f15538g.m().length());
        }
        return this;
    }

    @qd.l
    public final T Y() {
        if (this.f15538g.m().length() > 0) {
            this.f15537f = androidx.compose.ui.text.u4.b(androidx.compose.ui.text.t4.n(this.f15533b), (int) (this.f15537f & 4294967295L));
        }
        return this;
    }

    public final void Z(@qd.l androidx.compose.ui.text.f fVar) {
        this.f15538g = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    protected final <U> T a(U u10, boolean z10, @qd.l Function1<? super U, Unit> function1) {
        if (z10) {
            this.f15536e.b();
        }
        if (this.f15538g.m().length() > 0) {
            function1.invoke(u10);
        }
        Intrinsics.n(u10, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return (T) u10;
    }

    protected final void a0(int i10) {
        b0(i10, i10);
    }

    protected final void b0(int i10, int i11) {
        this.f15537f = androidx.compose.ui.text.u4.b(i10, i11);
    }

    public final void c0(long j10) {
        this.f15537f = j10;
    }

    @qd.l
    public final T d(@qd.l Function1<? super T, Unit> function1) {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (androidx.compose.ui.text.t4.h(this.f15537f)) {
                function1.invoke(this);
            } else if (D()) {
                int iL = androidx.compose.ui.text.t4.l(this.f15537f);
                b0(iL, iL);
            } else {
                int iK = androidx.compose.ui.text.t4.k(this.f15537f);
                b0(iK, iK);
            }
        }
        return this;
    }

    @qd.l
    public final T e(@qd.l Function1<? super T, Unit> function1) {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            if (androidx.compose.ui.text.t4.h(this.f15537f)) {
                function1.invoke(this);
            } else if (D()) {
                int iK = androidx.compose.ui.text.t4.k(this.f15537f);
                b0(iK, iK);
            } else {
                int iL = androidx.compose.ui.text.t4.l(this.f15537f);
                b0(iL, iL);
            }
        }
        return this;
    }

    @qd.l
    public final T f() {
        this.f15536e.b();
        if (this.f15538g.m().length() > 0) {
            int i10 = androidx.compose.ui.text.t4.i(this.f15537f);
            b0(i10, i10);
        }
        return this;
    }

    @qd.l
    public final androidx.compose.ui.text.f g() {
        return this.f15538g;
    }

    @qd.m
    public final androidx.compose.ui.text.m4 h() {
        return this.f15534c;
    }

    @qd.m
    public final Integer i() {
        androidx.compose.ui.text.m4 m4Var = this.f15534c;
        if (m4Var != null) {
            return Integer.valueOf(k(this, m4Var, 0, 1, null));
        }
        return null;
    }

    @qd.m
    public final Integer l() {
        androidx.compose.ui.text.m4 m4Var = this.f15534c;
        if (m4Var != null) {
            return Integer.valueOf(n(this, m4Var, 0, 1, null));
        }
        return null;
    }

    public final int o() {
        return i6.c(this.f15538g.m(), androidx.compose.ui.text.t4.i(this.f15537f));
    }

    @qd.m
    public final Integer p() {
        androidx.compose.ui.text.m4 m4Var = this.f15534c;
        if (m4Var != null) {
            return Integer.valueOf(r(this, m4Var, 0, 1, null));
        }
        return null;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m0 s() {
        return this.f15535d;
    }

    public final long t() {
        return this.f15533b;
    }

    @qd.l
    public final androidx.compose.ui.text.f u() {
        return this.f15532a;
    }

    public final int v() {
        return i6.d(this.f15538g.m(), androidx.compose.ui.text.t4.i(this.f15537f));
    }

    public final int w() {
        return i6.b(this.f15538g.m(), androidx.compose.ui.text.t4.i(this.f15537f), -1);
    }

    @qd.m
    public final Integer z() {
        androidx.compose.ui.text.m4 m4Var = this.f15534c;
        if (m4Var != null) {
            return Integer.valueOf(y(this, m4Var, 0, 1, null));
        }
        return null;
    }

    private m(androidx.compose.ui.text.f fVar, long j10, androidx.compose.ui.text.m4 m4Var, androidx.compose.ui.text.input.m0 m0Var, u5 u5Var) {
        this.f15532a = fVar;
        this.f15533b = j10;
        this.f15534c = m4Var;
        this.f15535d = m0Var;
        this.f15536e = u5Var;
        this.f15537f = j10;
        this.f15538g = fVar;
    }
}