package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.h6;
import androidx.compose.foundation.text.i6;
import androidx.compose.foundation.text.input.internal.n7;
import androidx.compose.foundation.text.input.internal.p7;
import androidx.compose.foundation.text.input.internal.u4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u0000 S2\u00020\u0001:\u0001JB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\b\u0011H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001d\u001a\u00020\u0016*\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0082\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u0016*\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0082\u0010¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010 \u001a\u00020\u0016*\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010\u001eJ\u001d\u0010!\u001a\u00020\u0016*\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u001b\u0010#\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u001eJ\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010&J\r\u0010)\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0000¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0000¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\u0000¢\u0006\u0004\b-\u0010*J&\u0010/\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\b\u0011¢\u0006\u0004\b/\u00100J&\u00101\u001a\u00020\u00002\u0017\u0010.\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\b\u0011¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0016¢\u0006\u0004\b4\u00103J\r\u00105\u001a\u00020\u0000¢\u0006\u0004\b5\u0010*J\r\u00106\u001a\u00020\u0000¢\u0006\u0004\b6\u0010*J\r\u00107\u001a\u00020\u0000¢\u0006\u0004\b7\u0010*J\r\u00108\u001a\u00020\u0000¢\u0006\u0004\b8\u0010*J\r\u00109\u001a\u00020\u0000¢\u0006\u0004\b9\u0010*J\r\u0010:\u001a\u00020\u0000¢\u0006\u0004\b:\u0010*J\r\u0010;\u001a\u00020\u0000¢\u0006\u0004\b;\u0010*J\r\u0010<\u001a\u00020\u0000¢\u0006\u0004\b<\u0010*J\r\u0010=\u001a\u00020\u0000¢\u0006\u0004\b=\u0010*J\r\u0010>\u001a\u00020\u0000¢\u0006\u0004\b>\u0010*J\r\u0010?\u001a\u00020\u0000¢\u0006\u0004\b?\u0010*J\r\u0010@\u001a\u00020\u0000¢\u0006\u0004\b@\u0010*J\r\u0010A\u001a\u00020\u0000¢\u0006\u0004\bA\u0010*J\r\u0010B\u001a\u00020\u0000¢\u0006\u0004\bB\u0010*J\r\u0010C\u001a\u00020\u0000¢\u0006\u0004\bC\u0010*J\r\u0010D\u001a\u00020\u0000¢\u0006\u0004\bD\u0010*J\r\u0010E\u001a\u00020\u0000¢\u0006\u0004\bE\u0010*J\r\u0010F\u001a\u00020\u0000¢\u0006\u0004\bF\u0010*J\r\u0010G\u001a\u00020\u0000¢\u0006\u0004\bG\u0010*J\r\u0010H\u001a\u00020\u0000¢\u0006\u0004\bH\u0010*J\r\u0010I\u001a\u00020\u0000¢\u0006\u0004\bI\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010HR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0017\u0010U\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\b(\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010Z\u001a\u00020V8\u0006¢\u0006\f\n\u0004\b/\u0010W\u001a\u0004\bX\u0010YR\"\u0010`\u001a\u00020[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00105\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010g\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u0014\u0010j\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010i¨\u0006k"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/e;", "", "Landroidx/compose/foundation/text/input/internal/n7;", "state", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "", "isFromSoftKeyboard", "", "visibleTextLayoutHeight", "Landroidx/compose/foundation/text/input/internal/selection/n;", "textPreparedSelectionState", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/m4;ZFLandroidx/compose/foundation/text/input/internal/selection/n;)V", "resetCachedX", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "d", "(ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;", "Lkotlin/Function0;", "", "proposedCursorMovement", "O", "(ZLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/input/internal/selection/e;", "y", "()Z", "currentOffset", "r", "(Landroidx/compose/ui/text/m4;I)I", "u", "o", "m", "linesAmount", "z", "pagesAmount", "A", "(I)I", "offset", "f", "Y", "()Landroidx/compose/foundation/text/input/internal/selection/e;", "j", "D", "M", "or", "g", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;", "h", "t", "()I", "q", "J", "I", "F", "R", "Q", "E", "N", "H", "L", "K", "G", "W", "B", "T", "U", "V", "S", "X", "C", "Z", "i", "a", "Landroidx/compose/foundation/text/input/internal/n7;", "b", "Landroidx/compose/ui/text/m4;", "c", "e", "Landroidx/compose/foundation/text/input/internal/selection/n;", "Landroidx/compose/foundation/text/input/m;", "Landroidx/compose/foundation/text/input/m;", "k", "()Landroidx/compose/foundation/text/input/m;", "initialValue", "Landroidx/compose/foundation/text/input/internal/u4;", "Landroidx/compose/foundation/text/input/internal/u4;", "l", "()Landroidx/compose/foundation/text/input/internal/u4;", "initialWedgeAffinity", "Landroidx/compose/ui/text/t4;", "w", "()J", "a0", "(J)V", "selection", "Landroidx/compose/foundation/text/input/internal/p7;", "Landroidx/compose/foundation/text/input/internal/p7;", "x", "()Landroidx/compose/foundation/text/input/internal/p7;", "b0", "(Landroidx/compose/foundation/text/input/internal/p7;)V", "wedgeAffinity", "", "Ljava/lang/String;", "text", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/SelectionMovementDeletionContext\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,587:1\n127#1,11:595\n127#1,11:606\n127#1,11:617\n127#1,11:628\n131#1,7:639\n197#1,5:646\n131#1,5:651\n202#1,15:656\n137#1:671\n197#1,5:672\n131#1,5:677\n202#1,15:682\n137#1:697\n197#1,5:698\n131#1,5:703\n202#1,15:708\n137#1:723\n197#1,5:724\n131#1,5:729\n202#1,15:734\n137#1:749\n197#1,5:750\n131#1,5:755\n202#1,15:760\n137#1:775\n197#1,5:776\n131#1,5:781\n202#1,15:786\n137#1:801\n197#1,5:802\n131#1,5:807\n202#1,15:812\n137#1:827\n197#1,5:828\n131#1,5:833\n202#1,15:838\n137#1:853\n197#1,5:854\n131#1,5:859\n202#1,15:864\n137#1:879\n201#1:880\n131#1,5:881\n202#1,15:886\n137#1:901\n201#1:902\n131#1,5:903\n202#1,15:908\n137#1:923\n197#1,5:924\n131#1,5:929\n202#1,15:934\n137#1:949\n197#1,5:950\n131#1,5:955\n202#1,15:960\n137#1:975\n201#1:976\n131#1,5:977\n202#1,15:982\n137#1:997\n201#1:998\n131#1,5:999\n202#1,15:1004\n137#1:1019\n131#1,7:1020\n131#1,7:1027\n614#2,7:588\n30#3:1034\n53#4,3:1035\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/SelectionMovementDeletionContext\n*L\n140#1:595,11\n142#1:606,11\n159#1:617,11\n172#1:628,11\n201#1:639,7\n218#1:646,5\n218#1:651,5\n218#1:656,15\n218#1:671\n222#1:672,5\n222#1:677,5\n222#1:682,15\n222#1:697\n224#1:698,5\n224#1:703,5\n224#1:708,15\n224#1:723\n226#1:724,5\n226#1:729,5\n226#1:734,15\n226#1:749\n228#1:750,5\n228#1:755,5\n228#1:760,15\n228#1:775\n244#1:776,5\n244#1:781,5\n244#1:786,15\n244#1:801\n248#1:802,5\n248#1:807,5\n248#1:812,15\n248#1:827\n252#1:828,5\n252#1:833,5\n252#1:838,15\n252#1:853\n260#1:854,5\n260#1:859,5\n260#1:864,15\n260#1:879\n271#1:880\n271#1:881,5\n271#1:886,15\n271#1:901\n277#1:902\n277#1:903,5\n277#1:908,15\n277#1:923\n296#1:924,5\n296#1:929,5\n296#1:934,15\n296#1:949\n300#1:950,5\n300#1:955,5\n300#1:960,15\n300#1:975\n305#1:976\n305#1:977,5\n305#1:982,15\n305#1:997\n308#1:998\n308#1:999,5\n308#1:1004,15\n308#1:1019\n312#1:1020,7\n317#1:1027,7\n107#1:588,7\n422#1:1034\n422#1:1035,3\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final a f14327k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f14328l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f14329m = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n7 f14330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final m4 f14331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f14332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f14333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final n f14334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.m f14335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final u4 f14336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f14337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private p7 f14338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final String f14339j;

    /* JADX INFO: compiled from: TextPreparedSelection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/e$a;", "", "<init>", "()V", "", "NoCharacterFound", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public e(@qd.l n7 n7Var, @qd.m m4 m4Var, boolean z10, float f10, @qd.l n nVar) {
        this.f14330a = n7Var;
        this.f14331b = m4Var;
        this.f14332c = z10;
        this.f14333d = f10;
        this.f14334e = nVar;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            androidx.compose.foundation.text.input.m mVarW = n7Var.w();
            this.f14335f = mVarW;
            this.f14336g = n7Var.s();
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
            this.f14337h = mVarW.h();
            this.f14339j = mVarW.i().toString();
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    private final int A(int i10) {
        int i11 = t4.i(this.f14335f.h());
        if (this.f14331b == null || Float.isNaN(this.f14333d)) {
            return i11;
        }
        o0.j jVarS = this.f14331b.e(i11).S(0.0f, this.f14333d * i10);
        float fN = this.f14331b.n(this.f14331b.s(jVarS.B()));
        return Math.abs(jVarS.B() - fN) > Math.abs(jVarS.j() - fN) ? this.f14331b.y(jVarS.E()) : this.f14331b.y(jVarS.m());
    }

    private final e O(boolean z10, Function0<Integer> function0) {
        if (z10) {
            this.f14334e.b();
        }
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(function0.invoke().intValue(), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    static e P(e eVar, boolean z10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if (z10) {
            eVar.f14334e.b();
        }
        if (eVar.f14339j.length() > 0) {
            int i11 = t4.i(eVar.f14337h);
            long jA = p0.a(((Number) function0.invoke()).intValue(), i11, eVar.f14330a);
            int i12 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i12 != i11 || !t4.h(eVar.f14337h)) {
                eVar.f14337h = androidx.compose.ui.text.u4.b(i12, i12);
            }
            if (p7VarJ != null) {
                eVar.f14338i = p7VarJ;
            }
        }
        return eVar;
    }

    private final e d(boolean z10, Function1<? super e, Unit> function1) {
        if (z10) {
            this.f14334e.b();
        }
        if (this.f14339j.length() > 0) {
            function1.invoke(this);
        }
        return this;
    }

    static /* synthetic */ e e(e eVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if (z10) {
            eVar.f14334e.b();
        }
        if (eVar.f14339j.length() > 0) {
            function1.invoke(eVar);
        }
        return eVar;
    }

    private final int f(int i10) {
        int length = this.f14339j.length() - 1;
        return i10 > length ? length : i10;
    }

    private final int m(m4 m4Var, int i10) {
        return m4Var.p(m4Var.r(i10), true);
    }

    static /* synthetic */ int n(e eVar, m4 m4Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = t4.k(eVar.f14337h);
        }
        return eVar.m(m4Var, i10);
    }

    private final int o(m4 m4Var, int i10) {
        return m4Var.v(m4Var.r(i10));
    }

    static /* synthetic */ int p(e eVar, m4 m4Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = t4.l(eVar.f14337h);
        }
        return eVar.o(m4Var, i10);
    }

    private final int r(m4 m4Var, int i10) {
        while (i10 < this.f14335f.length()) {
            long jD = m4Var.D(f(i10));
            if (t4.i(jD) > i10) {
                return (int) (4294967295L & jD);
            }
            i10++;
        }
        return this.f14335f.length();
    }

    static /* synthetic */ int s(e eVar, m4 m4Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = t4.i(eVar.f14337h);
        }
        return eVar.r(m4Var, i10);
    }

    private final int u(m4 m4Var, int i10) {
        while (i10 > 0) {
            long jD = m4Var.D(f(i10));
            if (t4.n(jD) < i10) {
                return (int) (jD >> 32);
            }
            i10--;
        }
        return 0;
    }

    static /* synthetic */ int v(e eVar, m4 m4Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = t4.i(eVar.f14337h);
        }
        return eVar.u(m4Var, i10);
    }

    private final boolean y() {
        androidx.compose.ui.text.style.k kVarZ;
        m4 m4Var = this.f14331b;
        return m4Var == null || (kVarZ = m4Var.z(t4.i(this.f14337h))) == null || kVarZ == androidx.compose.ui.text.style.k.Ltr;
    }

    private final int z(m4 m4Var, int i10) {
        int i11 = t4.i(this.f14337h);
        if (Float.isNaN(this.f14334e.a())) {
            this.f14334e.c(m4Var.e(i11).t());
        }
        int iR = m4Var.r(i11) + i10;
        if (iR < 0) {
            return Integer.MIN_VALUE;
        }
        if (iR >= m4Var.o()) {
            return Integer.MAX_VALUE;
        }
        float fN = m4Var.n(iR) - 1;
        float fA = this.f14334e.a();
        if ((y() && fA >= m4Var.u(iR)) || (!y() && fA <= m4Var.t(iR))) {
            return m4Var.p(iR, true);
        }
        return m4Var.y((((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fN)) & 4294967295L));
    }

    @qd.l
    public final e B() {
        m4 m4Var = this.f14331b;
        int iZ = m4Var != null ? z(m4Var, 1) : Integer.MAX_VALUE;
        if (iZ == Integer.MAX_VALUE) {
            this.f14334e.b();
        }
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            int length = this.f14339j.length();
            if (iZ > length) {
                iZ = length;
            }
            long jA = p0.a(iZ, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e C() {
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(A(1), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e D() {
        if (y()) {
            I();
            return this;
        }
        F();
        return this;
    }

    @qd.l
    public final e E() {
        if (y()) {
            L();
            return this;
        }
        H();
        return this;
    }

    @qd.l
    public final e F() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(i6.c(this.f14339j, (int) (this.f14337h & 4294967295L)), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e G() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            int iA = h6.a(this.f14339j, t4.k(this.f14337h));
            if (iA == t4.k(this.f14337h) && iA != this.f14339j.length()) {
                iA = h6.a(this.f14339j, iA + 1);
            }
            long jA = p0.a(iA, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e H() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            m4 m4Var = this.f14331b;
            long jA = p0.a(m4Var != null ? s(this, m4Var, 0, 1, null) : this.f14339j.length(), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e I() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(i6.d(this.f14339j, (int) (this.f14337h & 4294967295L)), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e J() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(i6.b(this.f14339j, (int) (this.f14337h & 4294967295L), -1), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e K() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            int iB = h6.b(this.f14339j, t4.l(this.f14337h));
            if (iB == t4.l(this.f14337h) && iB != 0) {
                iB = h6.b(this.f14339j, iB - 1);
            }
            long jA = p0.a(iB, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e L() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            m4 m4Var = this.f14331b;
            long jA = p0.a(m4Var != null ? v(this, m4Var, 0, 1, null) : 0, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e M() {
        if (y()) {
            F();
            return this;
        }
        I();
        return this;
    }

    @qd.l
    public final e N() {
        if (y()) {
            H();
            return this;
        }
        L();
        return this;
    }

    @qd.l
    public final e Q() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(this.f14339j.length(), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e R() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(0, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e S() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            m4 m4Var = this.f14331b;
            long jA = p0.a(m4Var != null ? n(this, m4Var, 0, 1, null) : this.f14339j.length(), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e T() {
        if (y()) {
            V();
            return this;
        }
        S();
        return this;
    }

    @qd.l
    public final e U() {
        if (y()) {
            S();
            return this;
        }
        V();
        return this;
    }

    @qd.l
    public final e V() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            m4 m4Var = this.f14331b;
            long jA = p0.a(m4Var != null ? p(this, m4Var, 0, 1, null) : 0, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e W() {
        m4 m4Var = this.f14331b;
        int iZ = m4Var != null ? z(m4Var, -1) : Integer.MIN_VALUE;
        if (iZ == Integer.MIN_VALUE) {
            this.f14334e.b();
        }
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            if (iZ < 0) {
                iZ = 0;
            }
            long jA = p0.a(iZ, i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e X() {
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            long jA = p0.a(A(-1), i10, this.f14330a);
            int i11 = (int) (jA >> 32);
            p7 p7VarJ = c.j(jA);
            if (i11 != i10 || !t4.h(this.f14337h)) {
                this.f14337h = androidx.compose.ui.text.u4.b(i11, i11);
            }
            if (p7VarJ != null) {
                this.f14338i = p7VarJ;
            }
        }
        return this;
    }

    @qd.l
    public final e Y() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            this.f14337h = androidx.compose.ui.text.u4.b(0, this.f14339j.length());
        }
        return this;
    }

    @qd.l
    public final e Z() {
        if (this.f14339j.length() > 0) {
            this.f14337h = androidx.compose.ui.text.u4.b(t4.n(this.f14335f.h()), (int) (this.f14337h & 4294967295L));
        }
        return this;
    }

    public final void a0(long j10) {
        this.f14337h = j10;
    }

    public final void b0(@qd.m p7 p7Var) {
        this.f14338i = p7Var;
    }

    @qd.l
    public final e g(@qd.l Function1<? super e, Unit> function1) {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            if (t4.h(this.f14337h)) {
                function1.invoke(this);
                return this;
            }
            if (y()) {
                int iL = t4.l(this.f14337h);
                this.f14337h = androidx.compose.ui.text.u4.b(iL, iL);
                return this;
            }
            int iK = t4.k(this.f14337h);
            this.f14337h = androidx.compose.ui.text.u4.b(iK, iK);
        }
        return this;
    }

    @qd.l
    public final e h(@qd.l Function1<? super e, Unit> function1) {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            if (t4.h(this.f14337h)) {
                function1.invoke(this);
                return this;
            }
            if (y()) {
                int iK = t4.k(this.f14337h);
                this.f14337h = androidx.compose.ui.text.u4.b(iK, iK);
                return this;
            }
            int iL = t4.l(this.f14337h);
            this.f14337h = androidx.compose.ui.text.u4.b(iL, iL);
        }
        return this;
    }

    @qd.l
    public final e i() {
        if (this.f14339j.length() > 0) {
            if (t4.h(this.f14335f.h())) {
                n7.M(this.f14330a, "", androidx.compose.ui.text.u4.b((int) (this.f14335f.h() >> 32), (int) (this.f14337h & 4294967295L)), null, !this.f14332c, 4, null);
            } else {
                this.f14330a.o();
            }
            this.f14337h = this.f14330a.w().h();
            this.f14338i = p7.Start;
        }
        return this;
    }

    @qd.l
    public final e j() {
        this.f14334e.b();
        if (this.f14339j.length() > 0) {
            int i10 = t4.i(this.f14337h);
            this.f14337h = androidx.compose.ui.text.u4.b(i10, i10);
        }
        return this;
    }

    @qd.l
    public final androidx.compose.foundation.text.input.m k() {
        return this.f14335f;
    }

    @qd.l
    public final u4 l() {
        return this.f14336g;
    }

    public final int q() {
        return i6.c(this.f14339j, t4.i(this.f14337h));
    }

    public final int t() {
        return i6.d(this.f14339j, t4.i(this.f14337h));
    }

    public final long w() {
        return this.f14337h;
    }

    @qd.m
    public final p7 x() {
        return this.f14338i;
    }
}