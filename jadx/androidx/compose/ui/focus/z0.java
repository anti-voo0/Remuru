package androidx.compose.ui.focus;

import android.os.Trace;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.s1;
import androidx.compose.ui.node.t1;
import androidx.compose.ui.platform.n2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusTargetNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001dBo\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012:\b\u0002\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJK\u0010!\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u00132\u001d\u0010 \u001a\u0019\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\u0002\b\u001fH\u0082\b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010\u001aJ\u000f\u0010&\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010'J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001dH\u0000¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0002012\n\b\u0002\u00100\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b2\u00103J,\u00104\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u0013H\u0080\b¢\u0006\u0004\b4\u00105J,\u00106\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u0013H\u0080\b¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\u0011H\u0000¢\u0006\u0004\b7\u0010'J\u001f\u0010:\u001a\u00020\u00112\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\fH\u0000¢\u0006\u0004\b:\u0010;R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010$RF\u0010\u0012\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010=R\u0016\u0010F\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010=R\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010M\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\bK\u0010=\u001a\u0004\bL\u0010$R*\u0010\b\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0013\u0010c\u001a\u0004\u0018\u00010`8F¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006e"}, d2 = {"Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/ui/focus/x0;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/modifier/j;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/focus/d1;", "focusability", "", "isInteropViewHost", "Lkotlin/Function2;", "Landroidx/compose/ui/focus/v0;", "Lkotlin/ParameterName;", "name", "previous", "current", "", "onFocusChange", "Lkotlin/Function1;", "onDispatchEventsCompleted", "<init>", "(IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/focus/h;", "focusDirection", "lc", "(I)Z", "Landroidx/compose/ui/focus/k0;", "block", "Landroidx/compose/ui/focus/c0;", "Landroidx/compose/ui/focus/i;", "Lkotlin/ExtensionFunctionType;", "enterOrExit", "oc", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "n4", "()Z", "n6", "X7", "()V", "Rb", "Qb", "Landroidx/compose/ui/layout/j0;", "coordinates", "G", "(Landroidx/compose/ui/layout/j0;)V", "qc", "()Landroidx/compose/ui/focus/c0;", "relativeCoordinates", "Lo0/j;", "rc", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "nc", "(ILkotlin/jvm/functions/Function1;)V", "pc", "wc", "previousState", "newState", "mc", "(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V", "p", "Z", "xc", "q", "Lkotlin/jvm/functions/Function2;", "r", "Lkotlin/jvm/functions/Function1;", "s", "isProcessingCustomExit", "t", "isProcessingCustomEnter", "Landroidx/compose/ui/focus/w0;", "u", "Landroidx/compose/ui/focus/w0;", "committedFocusState", "v", "Ib", "shouldAutoInvalidate", "value", "w", "I", "Z3", "()I", "v3", "(I)V", "", "x", "Ljava/lang/Integer;", "vc", "()Ljava/lang/Integer;", "yc", "(Ljava/lang/Integer;)V", "previouslyFocusedChildHash", "uc", "()Landroidx/compose/ui/focus/w0;", "focusState", "Landroidx/compose/ui/layout/j;", "tc", "()Landroidx/compose/ui/layout/j;", "beyondBoundsLayoutParent", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFocusTargetNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,394:1\n283#1,12:559\n283#1,12:571\n119#2:395\n123#2:476\n119#2:477\n127#2:583\n119#2:584\n269#3,6:396\n101#3:402\n102#3,8:407\n586#3,12:415\n602#3,2:428\n604#3,8:433\n612#3,9:444\n621#3,8:456\n111#3,7:464\n281#3,2:478\n101#3:480\n102#3,8:485\n283#3:493\n284#3,2:495\n573#3:497\n586#3,18:498\n604#3,8:519\n612#3,9:530\n621#3,8:542\n287#3:550\n111#3,7:551\n288#3:558\n281#3,2:585\n101#3:587\n102#3,8:592\n283#3:600\n284#3,2:602\n573#3:604\n586#3,18:605\n604#3,8:626\n612#3,9:637\n621#3,8:649\n287#3:657\n111#3,7:658\n288#3:665\n57#4,4:403\n57#4,4:481\n57#4,4:588\n247#5:427\n247#5:494\n247#5:601\n240#6,3:430\n243#6,3:453\n240#6,3:516\n243#6,3:539\n240#6,3:623\n243#6,3:646\n1107#7:441\n1085#7,2:442\n1107#7:527\n1085#7,2:528\n1107#7:634\n1085#7,2:635\n27#8,5:471\n*S KotlinDebug\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n313#1:559,12\n337#1:571,12\n86#1:395\n243#1:476\n243#1:477\n366#1:583\n366#1:584\n86#1:396,6\n86#1:402\n86#1:407,8\n86#1:415,12\n86#1:428,2\n86#1:433,8\n86#1:444,9\n86#1:456,8\n86#1:464,7\n243#1:478,2\n243#1:480\n243#1:485,8\n243#1:493\n243#1:495,2\n243#1:497\n243#1:498,18\n243#1:519,8\n243#1:530,9\n243#1:542,8\n243#1:550\n243#1:551,7\n243#1:558\n366#1:585,2\n366#1:587\n366#1:592,8\n366#1:600\n366#1:602,2\n366#1:604\n366#1:605,18\n366#1:626,8\n366#1:637,9\n366#1:649,8\n366#1:657\n366#1:658,7\n366#1:665\n86#1:403,4\n243#1:481,4\n366#1:588,4\n86#1:427\n243#1:494\n366#1:601\n86#1:430,3\n86#1:453,3\n243#1:516,3\n243#1:539,3\n366#1:623,3\n366#1:646,3\n86#1:441\n86#1:442,2\n243#1:527\n243#1:528,2\n366#1:634\n366#1:635,2\n104#1:471,5\n*E\n"})
public final class z0 extends g0.d implements androidx.compose.ui.node.h, androidx.compose.ui.node.f0, x0, s1, androidx.compose.ui.modifier.j {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f32155y = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f32156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final Function2<v0, v0, Unit> f32157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private final Function1<z0, Unit> f32158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f32159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f32160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private w0 f32161u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f32162v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32163w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private Integer f32164x;

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/focus/z0$a;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/focus/z0;", "<init>", "()V", "e", "()Landroidx/compose/ui/focus/z0;", "node", "", "f", "(Landroidx/compose/ui/focus/z0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a extends androidx.compose.ui.node.g1<z0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final a f32165c = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f32166d = 0;

        private a() {
        }

        @Override // androidx.compose.ui.node.g1
        public void c(@qd.l n2 n2Var) {
            n2Var.d("focusTarget");
        }

        @Override // androidx.compose.ui.node.g1
        public /* bridge */ /* synthetic */ void d(g0.d dVar) {
        }

        @Override // androidx.compose.ui.node.g1
        @qd.l
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public z0 a() {
            return new z0(0, false, null, null, 15, null);
        }

        @Override // androidx.compose.ui.node.g1
        public boolean equals(@qd.m Object obj) {
            return obj == this;
        }

        public void f(@qd.l z0 z0Var) {
        }

        @Override // androidx.compose.ui.node.g1
        public int hashCode() {
            return 1739042953;
        }
    }

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f32168b;

        static {
            int[] iArr = new int[androidx.compose.ui.focus.d.values().length];
            try {
                iArr[androidx.compose.ui.focus.d.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.focus.d.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.focus.d.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.ui.focus.d.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32167a = iArr;
            int[] iArr2 = new int[w0.values().length];
            try {
                iArr2[w0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[w0.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[w0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[w0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f32168b = iArr2;
        }
    }

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<c0> f32169b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0 f32170c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef<c0> objectRef, z0 z0Var) {
            super(0);
            this.f32169b = objectRef;
            this.f32170c = z0Var;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.focus.c0] */
        public final void d() {
            this.f32169b.f108336a = this.f32170c.qc();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/z0;", "it", "", "d", "(Landroidx/compose/ui/focus/z0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<z0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f32171b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10) {
            super(1);
            this.f32171b = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(z0 z0Var) {
            return Boolean.valueOf(z0Var.lc(this.f32171b));
        }
    }

    public /* synthetic */ z0(int i10, boolean z10, Function2 function2, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10, function2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean lc(int i10) {
        int i11 = b.f32167a[b1.k(this, i10).ordinal()];
        if (i11 == 1) {
            return b1.l(this);
        }
        if (i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void oc(int i10, Function1<? super k0, Unit> function1, Function2<? super c0, ? super i, Unit> function2) {
        c0 c0VarQc = qc();
        androidx.compose.ui.focus.c cVar = new androidx.compose.ui.focus.c(i10, null);
        y yVarY = androidx.compose.ui.node.k.A(this).Y();
        z0 z0VarM = yVarY.m();
        function2.invoke(c0VarQc, cVar);
        z0 z0VarM2 = yVarY.m();
        if (cVar.d()) {
            k0.f32096b.getClass();
            function1.invoke(k0.f32099e);
        } else {
            if (z0VarM == z0VarM2 || z0VarM2 == null) {
                return;
            }
            k0.f32096b.getClass();
            function1.invoke(k0.f32100f);
        }
    }

    public static /* synthetic */ o0.j sc(z0 z0Var, androidx.compose.ui.layout.j0 j0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j0Var = null;
        }
        return z0Var.rc(j0Var);
    }

    @Override // androidx.compose.ui.node.f0
    public void G(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        if (androidx.compose.ui.l.f34027d) {
            androidx.compose.ui.node.k.A(z()).Y().f();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f32162v;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        int i10 = b.f32168b[K6().ordinal()];
        if (i10 == 1 || i10 == 2) {
            y yVarY = androidx.compose.ui.node.k.A(this).Y();
            h.f32076b.getClass();
            yVarY.s(true, true, false, h.f32084j);
            if (this.f32156p) {
                yVarY.d(null, null);
            }
            yVarY.o();
        } else if (i10 == 3) {
            y yVarY2 = androidx.compose.ui.node.k.A(this).Y();
            z0 z0VarB = c1.b(this);
            if (z0VarB != null && z0VarB.f32156p) {
                yVarY2.d(null, null);
                yVarY2.o();
            }
        } else if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        this.f32161u = null;
        this.f32164x = null;
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        if (K6().a()) {
            y yVarY = androidx.compose.ui.node.k.A(this).Y();
            h.f32076b.getClass();
            yVarY.s(true, true, true, h.f32084j);
        }
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        wc();
    }

    @Override // androidx.compose.ui.focus.x0
    public int Z3() {
        return this.f32163w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    public final void mc(@qd.l v0 v0Var, @qd.l v0 v0Var2) {
        k1 k1VarD0;
        Function2<v0, v0, Unit> function2;
        y yVarY = androidx.compose.ui.node.k.A(this).Y();
        z0 z0VarM = yVarY.m();
        if (!Intrinsics.g(v0Var, v0Var2) && (function2 = this.f32157q) != null) {
            function2.invoke(v0Var, v0Var2);
        }
        g0.d dVarZ = z();
        if (!z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ2 = z();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(this);
        loop0: while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 5120) != 0) {
                while (dVarZ2 != null) {
                    if ((dVarZ2.Eb() & 5120) != 0) {
                        if (dVarZ2 != dVarZ && (dVarZ2.Eb() & 1024) != 0) {
                            break loop0;
                        }
                        if ((dVarZ2.Eb() & 4096) != 0) {
                            g0.d dVarS = dVarZ2;
                            androidx.compose.runtime.collection.d dVar = null;
                            while (dVarS != 0) {
                                if (dVarS instanceof m) {
                                    m mVar = (m) dVarS;
                                    if (z0VarM == yVarY.m()) {
                                        mVar.e0(v0Var2);
                                    }
                                } else if ((dVarS.Eb() & 4096) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc();
                                    int i10 = 0;
                                    dVarS = dVarS;
                                    while (dVarJc != null) {
                                        if ((dVarJc.Eb() & 4096) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != 0) {
                                                    dVar.add(dVarS);
                                                    dVarS = 0;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                        dVarJc = dVarJc.zb();
                                        dVarS = dVarS;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                    }
                    dVarZ2 = dVarZ2.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ2 = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        Function1<z0, Unit> function1 = this.f32158r;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // androidx.compose.ui.focus.x0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the version accepting FocusDirection", replaceWith = @ReplaceWith(expression = "this.requestFocus()", imports = {}))
    public boolean n4() {
        h.f32076b.getClass();
        return n6(h.f32083i);
    }

    @Override // androidx.compose.ui.focus.x0
    public boolean n6(int i10) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return ((e0) qc()).Z() ? lc(i10) : j1.k(this, i10, new d(i10));
        } finally {
            Trace.endSection();
        }
    }

    public final void nc(int i10, @qd.l Function1<? super k0, Unit> function1) {
        if (this.f32160t) {
            return;
        }
        this.f32160t = true;
        try {
            c0 c0VarQc = qc();
            androidx.compose.ui.focus.c cVar = new androidx.compose.ui.focus.c(i10, null);
            y yVarY = androidx.compose.ui.node.k.A(this).Y();
            z0 z0VarM = yVarY.m();
            ((e0) c0VarQc).a0().invoke(cVar);
            z0 z0VarM2 = yVarY.m();
            if (cVar.d()) {
                k0.f32096b.getClass();
                function1.invoke(k0.f32099e);
            } else if (z0VarM != z0VarM2 && z0VarM2 != null) {
                k0.f32096b.getClass();
                function1.invoke(k0.f32100f);
            }
            this.f32160t = false;
        } catch (Throwable th) {
            this.f32160t = false;
            throw th;
        }
    }

    public final void pc(int i10, @qd.l Function1<? super k0, Unit> function1) {
        if (this.f32159s) {
            return;
        }
        this.f32159s = true;
        try {
            c0 c0VarQc = qc();
            androidx.compose.ui.focus.c cVar = new androidx.compose.ui.focus.c(i10, null);
            y yVarY = androidx.compose.ui.node.k.A(this).Y();
            z0 z0VarM = yVarY.m();
            ((e0) c0VarQc).b0().invoke(cVar);
            z0 z0VarM2 = yVarY.m();
            if (cVar.d()) {
                k0.f32096b.getClass();
                function1.invoke(k0.f32099e);
            } else if (z0VarM != z0VarM2 && z0VarM2 != null) {
                k0.f32096b.getClass();
                function1.invoke(k0.f32100f);
            }
            this.f32159s = false;
        } catch (Throwable th) {
            this.f32159s = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    @qd.l
    public final c0 qc() {
        k1 k1VarD0;
        e0 e0Var = new e0();
        e0Var.M(d1.e(this.f32163w, this));
        g0.d dVarZ = z();
        if (!z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ2 = z();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(this);
        loop0: while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 3072) != 0) {
                while (dVarZ2 != null) {
                    if ((dVarZ2.Eb() & 3072) != 0) {
                        if (dVarZ2 != dVarZ && (dVarZ2.Eb() & 1024) != 0) {
                            break loop0;
                        }
                        if ((dVarZ2.Eb() & 2048) != 0) {
                            g0.d dVarS = dVarZ2;
                            androidx.compose.runtime.collection.d dVar = null;
                            while (dVarS != 0) {
                                if (dVarS instanceof g0) {
                                    ((g0) dVarS).u9(e0Var);
                                } else if ((dVarS.Eb() & 2048) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc();
                                    int i10 = 0;
                                    dVarS = dVarS;
                                    while (dVarJc != null) {
                                        if ((dVarJc.Eb() & 2048) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != 0) {
                                                    dVar.add(dVarS);
                                                    dVarS = 0;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                        dVarJc = dVarJc.zb();
                                        dVarS = dVarS;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                    }
                    dVarZ2 = dVarZ2.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ2 = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return e0Var;
    }

    @qd.l
    public final o0.j rc(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        o0.j jVarC0;
        o0.j jVarH = ((e0) qc()).h();
        if (jVarH != c0.f32031a.a()) {
            return j0Var == null ? jVarH : jVarH.T(androidx.compose.ui.layout.j0.F0(j0Var, androidx.compose.ui.node.k.x(this), 0L, false, 6, null));
        }
        if (j0Var != null && (jVarC0 = j0Var.c0(androidx.compose.ui.node.k.x(this), false)) != null) {
            return jVarC0;
        }
        o0.g.f114490b.getClass();
        return o0.k.c(o0.g.f114491c, androidx.compose.ui.unit.w.h(androidx.compose.ui.node.k.x(this).b()));
    }

    @qd.m
    public final androidx.compose.ui.layout.j tc() {
        return androidx.compose.ui.node.k.j(this);
    }

    @Override // androidx.compose.ui.focus.x0
    @qd.l
    /* JADX INFO: renamed from: uc, reason: merged with bridge method [inline-methods] */
    public w0 K6() {
        k1 k1VarD0;
        if (!Lb()) {
            return w0.Inactive;
        }
        y yVarY = androidx.compose.ui.node.k.A(this).Y();
        z0 z0VarM = yVarY.m();
        if (z0VarM == null) {
            return w0.Inactive;
        }
        if (this == z0VarM) {
            return yVarY.r() ? w0.Captured : w0.Active;
        }
        if (z0VarM.Lb()) {
            if (!z0VarM.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarHb = z0VarM.z().Hb();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarM);
            while (l0VarZ != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 1024) != 0) {
                    while (dVarHb != null) {
                        if ((dVarHb.Eb() & 1024) != 0) {
                            g0.d dVarS = dVarHb;
                            androidx.compose.runtime.collection.d dVar = null;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    if (this == ((z0) dVarS)) {
                                        return w0.ActiveParent;
                                    }
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                        dVarHb = dVarHb.Hb();
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
            }
        }
        return w0.Inactive;
    }

    @Override // androidx.compose.ui.focus.x0
    public void v3(int i10) {
        if (this.f32163w == i10) {
            return;
        }
        this.f32163w = i10;
        if (Lb() && this == androidx.compose.ui.node.k.A(this).Y().m() && !d1.e(this.f32163w, this)) {
            if (!androidx.compose.ui.l.f34030g) {
                b1.d(this, true, true);
                return;
            }
            if (b1.d(this, true, true)) {
                z0 z0VarM = androidx.compose.ui.node.k.A(this).Y().m();
                androidx.compose.ui.node.k.A(this).Y().v(null);
                if (z0VarM != null) {
                    z0VarM.mc(w0.Active, w0.Inactive);
                }
            }
        }
    }

    @qd.m
    public final Integer vc() {
        return this.f32164x;
    }

    public final void wc() {
        int i10 = b.f32168b[K6().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        t1.a(this, new c(objectRef, this));
        T t10 = objectRef.f108336a;
        if (t10 == 0) {
            Intrinsics.S("focusProperties");
            throw null;
        }
        if (((c0) t10).Z()) {
            return;
        }
        androidx.compose.ui.node.k.A(this).Y().e(true);
    }

    public final boolean xc() {
        return this.f32156p;
    }

    public final void yc(@qd.m Integer num) {
        this.f32164x = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private z0(int i10, boolean z10, Function2<? super v0, ? super v0, Unit> function2, Function1<? super z0, Unit> function1) {
        this.f32156p = z10;
        this.f32157q = function2;
        this.f32158r = function1;
        this.f32163w = i10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z0(int i10, boolean z10, Function2 function2, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            d1.f32041b.getClass();
            i10 = d1.f32042c;
        }
        this(i10, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : function2, (i11 & 8) != 0 ? null : function1);
    }
}