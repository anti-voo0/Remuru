package androidx.compose.foundation.text;

import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJi\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010E\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\f\"\u0004\bC\u0010DR+\u0010L\u001a\u00020F2\u0006\u0010?\u001a\u00020F8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010NR\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010AR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR+\u0010^\u001a\u00020Y2\u0006\u0010?\u001a\u00020Y8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010A\u001a\u0004\bG\u0010[\"\u0004\b\\\u0010]R+\u0010a\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010A\u001a\u0004\b_\u0010\f\"\u0004\b`\u0010DR+\u0010e\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010A\u001a\u0004\bc\u0010\f\"\u0004\bd\u0010DR+\u0010i\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010A\u001a\u0004\bg\u0010\f\"\u0004\bh\u0010DR+\u0010l\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010A\u001a\u0004\bj\u0010\f\"\u0004\bk\u0010DR$\u0010p\u001a\u00020\n2\u0006\u0010m\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bn\u0010'\u001a\u0004\bo\u0010\fR+\u0010t\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010A\u001a\u0004\br\u0010\f\"\u0004\bs\u0010DR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR+\u0010z\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010A\u001a\u0004\b8\u0010\f\"\u0004\by\u0010DR+\u0010|\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010A\u001a\u0004\bZ\u0010\f\"\u0004\b{\u0010DR\"\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010~\u001a\u0005\bv\u0010\u0081\u0001R&\u0010\u0083\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\r\n\u0004\bj\u0010~\u001a\u0005\bn\u0010\u0081\u0001R&\u0010\u0084\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0004\u0012\u00020\n0\u00178\u0006¢\u0006\r\n\u0004\b_\u0010~\u001a\u0005\bq\u0010\u0081\u0001R\u001b\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0006¢\u0006\u000e\n\u0005\bg\u0010\u0086\u0001\u001a\u0005\bR\u0010\u0087\u0001R%\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bc\u0010y\u001a\u0005\b}\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R2\u0010\u008e\u0001\u001a\u00030\u008c\u00012\u0007\u0010?\u001a\u00030\u008c\u00018F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0004\b%\u0010A\u001a\u0006\b\u0080\u0001\u0010\u0089\u0001\"\u0006\b\u008d\u0001\u0010\u008b\u0001R1\u0010\u0090\u0001\u001a\u00030\u008c\u00012\u0007\u0010?\u001a\u00030\u008c\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0004\bU\u0010A\u001a\u0005\b@\u0010\u0089\u0001\"\u0006\b\u008f\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0004\u0018\u00010M2\b\u0010m\u001a\u0004\u0018\u00010M8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bb\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u0098\u0001\u001a\u0004\u0018\u00010Q2\b\u0010m\u001a\u0004\u0018\u00010Q8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bf\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u0099\u0001"}, d2 = {"Landroidx/compose/foundation/text/s5;", "", "Landroidx/compose/foundation/text/p6;", "textDelegate", "Landroidx/compose/runtime/k6;", "recomposeScope", "Landroidx/compose/ui/platform/v4;", "keyboardController", "<init>", "(Landroidx/compose/foundation/text/p6;Landroidx/compose/runtime/k6;Landroidx/compose/ui/platform/v4;)V", "", "C", "()Z", "Landroidx/compose/ui/text/f;", "untransformedText", "visualText", "Landroidx/compose/ui/text/v4;", "textStyle", "softWrap", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/y0;", "", "onValueChange", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "Landroidx/compose/ui/focus/s;", "focusManager", "Landroidx/compose/ui/graphics/h2;", "selectionBackgroundColor", "b0", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;ZLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/k5;Landroidx/compose/ui/focus/s;J)V", "a", "Landroidx/compose/foundation/text/p6;", "A", "()Landroidx/compose/foundation/text/p6;", "Z", "(Landroidx/compose/foundation/text/p6;)V", "b", "Landroidx/compose/runtime/k6;", "t", "()Landroidx/compose/runtime/k6;", "c", "Landroidx/compose/ui/platform/v4;", "l", "()Landroidx/compose/ui/platform/v4;", "Landroidx/compose/ui/text/input/m;", "d", "Landroidx/compose/ui/text/input/m;", "s", "()Landroidx/compose/ui/text/input/m;", "processor", "Landroidx/compose/ui/text/input/g1;", "e", "Landroidx/compose/ui/text/input/g1;", "j", "()Landroidx/compose/ui/text/input/g1;", "O", "(Landroidx/compose/ui/text/input/g1;)V", "inputSession", "<set-?>", "f", "Landroidx/compose/runtime/e5;", "h", "M", "(Z)V", "hasFocus", "Landroidx/compose/ui/unit/i;", "g", "o", "()F", "S", "(F)V", "minHeightForSingleLineField", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/j0;", "_layoutCoordinates", "Landroidx/compose/runtime/e5;", "Landroidx/compose/foundation/text/r8;", "i", "layoutResultState", "Landroidx/compose/ui/text/f;", "B", "()Landroidx/compose/ui/text/f;", "a0", "(Landroidx/compose/ui/text/f;)V", "Landroidx/compose/foundation/text/n4;", "k", "()Landroidx/compose/foundation/text/n4;", "L", "(Landroidx/compose/foundation/text/n4;)V", "handleState", "x", "W", "showFloatingToolbar", "m", "z", "Y", "showSelectionHandleStart", "n", "y", "X", "showSelectionHandleEnd", "w", "V", "showCursorHandle", "value", "p", "E", "isLayoutResultStale", "q", "D", "N", "isInTouchMode", "Landroidx/compose/foundation/text/i5;", "r", "Landroidx/compose/foundation/text/i5;", "keyboardActionRunner", "J", "autofillHighlightOn", "P", "justAutofilled", "u", "Lkotlin/jvm/functions/Function1;", "onValueChangeOriginal", "v", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/text/input/t;", "onImeActionPerformed", "onImeActionPerformedWithResult", "Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/a4;", "()Landroidx/compose/ui/graphics/a4;", "highlightPaint", "()J", "T", "(J)V", "Landroidx/compose/ui/text/t4;", "U", "selectionPreviewHighlightRange", "K", "deletionPreviewHighlightRange", "()Landroidx/compose/ui/layout/j0;", "Q", "(Landroidx/compose/ui/layout/j0;)V", "layoutCoordinates", "()Landroidx/compose/foundation/text/r8;", "R", "(Landroidx/compose/foundation/text/r8;)V", "layoutResult", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCoreTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1197:1\n118#2:1198\n85#3:1199\n117#3,2:1200\n85#3:1202\n117#3,2:1203\n85#3:1206\n117#3,2:1207\n85#3:1209\n117#3,2:1210\n85#3:1212\n117#3,2:1213\n85#3:1215\n117#3,2:1216\n85#3:1218\n117#3,2:1219\n85#3:1221\n117#3,2:1222\n85#3:1224\n117#3,2:1225\n85#3:1227\n117#3,2:1228\n85#3:1230\n117#3,2:1231\n85#3:1233\n117#3,2:1234\n1#4:1205\n*S KotlinDebug\n*F\n+ 1 CoreTextField.kt\nandroidx/compose/foundation/text/LegacyTextFieldState\n*L\n740#1:1198\n737#1:1199\n737#1:1200,2\n740#1:1202\n740#1:1203,2\n799#1:1206\n799#1:1207,2\n809#1:1209\n809#1:1210,2\n815#1:1212\n815#1:1213,2\n821#1:1215\n821#1:1216,2\n827#1:1218\n827#1:1219,2\n839#1:1221\n839#1:1222,2\n845#1:1224\n845#1:1225,2\n846#1:1227\n846#1:1228,2\n885#1:1230\n885#1:1231,2\n886#1:1233\n886#1:1234,2\n*E\n"})
public final class s5 {
    public static final int C = 8;

    @qd.l
    private final androidx.compose.runtime.e5 A;

    @qd.l
    private final androidx.compose.runtime.e5 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private p6 f15253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.k6 f15254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.platform.v4 f15255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.m f15256d = new androidx.compose.ui.text.input.m();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.input.g1 f15257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f15260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<r8> f15261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.f f15262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15265m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15266n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f15268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15269q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final i5 f15270r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15271s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15272t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.text.input.y0, Unit> f15273u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.text.input.y0, Unit> f15274v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.text.input.t, Unit> f15275w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.text.input.t, Boolean> f15276x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.a4 f15277y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f15278z;

    public s5(@qd.l p6 p6Var, @qd.l androidx.compose.runtime.k6 k6Var, @qd.m androidx.compose.ui.platform.v4 v4Var) {
        this.f15253a = p6Var;
        this.f15254b = k6Var;
        this.f15255c = v4Var;
        Boolean bool = Boolean.FALSE;
        this.f15258f = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15259g = androidx.compose.runtime.y8.g(androidx.compose.ui.unit.i.d(0), null, 2, null);
        this.f15261i = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f15263k = androidx.compose.runtime.y8.g(n4.None, null, 2, null);
        this.f15264l = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15265m = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15266n = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15267o = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15268p = true;
        this.f15269q = androidx.compose.runtime.y8.g(Boolean.TRUE, null, 2, null);
        this.f15270r = new i5(v4Var);
        this.f15271s = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15272t = androidx.compose.runtime.y8.g(bool, null, 2, null);
        this.f15273u = new o5();
        this.f15274v = new Function1() { // from class: androidx.compose.foundation.text.p5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s5.H(this.f15104a, (androidx.compose.ui.text.input.y0) obj);
            }
        };
        this.f15275w = new Function1() { // from class: androidx.compose.foundation.text.q5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s5.F(this.f15180a, (androidx.compose.ui.text.input.t) obj);
            }
        };
        this.f15276x = new Function1() { // from class: androidx.compose.foundation.text.r5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(s5.G(this.f15199a, (androidx.compose.ui.text.input.t) obj));
            }
        };
        this.f15277y = new androidx.compose.ui.graphics.t0();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        this.f15278z = androidx.compose.ui.graphics.h2.f32507o;
        t4.a aVar = androidx.compose.ui.text.t4.f37106b;
        aVar.getClass();
        this.A = androidx.compose.runtime.y8.g(androidx.compose.ui.text.t4.b(androidx.compose.ui.text.t4.f37107c), null, 2, null);
        aVar.getClass();
        this.B = androidx.compose.runtime.y8.g(androidx.compose.ui.text.t4.b(androidx.compose.ui.text.t4.f37107c), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(s5 s5Var, androidx.compose.ui.text.input.t tVar) {
        s5Var.f15270r.e(tVar.p());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G(s5 s5Var, androidx.compose.ui.text.input.t tVar) {
        return s5Var.f15270r.e(tVar.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(s5 s5Var, androidx.compose.ui.text.input.y0 y0Var) {
        String strM = y0Var.m();
        androidx.compose.ui.text.f fVar = s5Var.f15262j;
        if (!Intrinsics.g(strM, fVar != null ? fVar.m() : null)) {
            s5Var.L(n4.None);
            if (s5Var.k()) {
                s5Var.P(false);
            } else {
                s5Var.J(false);
            }
        }
        t4.a aVar = androidx.compose.ui.text.t4.f37106b;
        aVar.getClass();
        s5Var.U(androidx.compose.ui.text.t4.f37107c);
        aVar.getClass();
        s5Var.K(androidx.compose.ui.text.t4.f37107c);
        s5Var.f15273u.invoke(y0Var);
        s5Var.f15254b.invalidate();
        return Unit.f107790a;
    }

    private static final Unit I(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    public static Unit d(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    @qd.l
    public final p6 A() {
        return this.f15253a;
    }

    @qd.m
    public final androidx.compose.ui.text.f B() {
        return this.f15262j;
    }

    public final boolean C() {
        return (androidx.compose.ui.text.t4.h(v()) && androidx.compose.ui.text.t4.h(f())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D() {
        return ((Boolean) this.f15269q.getValue()).booleanValue();
    }

    public final boolean E() {
        return this.f15268p;
    }

    public final void J(boolean z10) {
        this.f15271s.setValue(Boolean.valueOf(z10));
    }

    public final void K(long j10) {
        this.B.setValue(androidx.compose.ui.text.t4.b(j10));
    }

    public final void L(@qd.l n4 n4Var) {
        this.f15263k.setValue(n4Var);
    }

    public final void M(boolean z10) {
        this.f15258f.setValue(Boolean.valueOf(z10));
    }

    public final void N(boolean z10) {
        this.f15269q.setValue(Boolean.valueOf(z10));
    }

    public final void O(@qd.m androidx.compose.ui.text.input.g1 g1Var) {
        this.f15257e = g1Var;
    }

    public final void P(boolean z10) {
        this.f15272t.setValue(Boolean.valueOf(z10));
    }

    public final void Q(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f15260h = j0Var;
    }

    public final void R(@qd.m r8 r8Var) {
        this.f15261i.setValue(r8Var);
        this.f15268p = false;
    }

    public final void S(float f10) {
        this.f15259g.setValue(androidx.compose.ui.unit.i.d(f10));
    }

    public final void T(long j10) {
        this.f15278z = j10;
    }

    public final void U(long j10) {
        this.A.setValue(androidx.compose.ui.text.t4.b(j10));
    }

    public final void V(boolean z10) {
        this.f15267o.setValue(Boolean.valueOf(z10));
    }

    public final void W(boolean z10) {
        this.f15264l.setValue(Boolean.valueOf(z10));
    }

    public final void X(boolean z10) {
        this.f15266n.setValue(Boolean.valueOf(z10));
    }

    public final void Y(boolean z10) {
        this.f15265m.setValue(Boolean.valueOf(z10));
    }

    public final void Z(@qd.l p6 p6Var) {
        this.f15253a = p6Var;
    }

    public final void a0(@qd.m androidx.compose.ui.text.f fVar) {
        this.f15262j = fVar;
    }

    public final void b0(@qd.l androidx.compose.ui.text.f fVar, @qd.l androidx.compose.ui.text.f fVar2, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.l k5 k5Var, @qd.l androidx.compose.ui.focus.s sVar, long j10) {
        this.f15273u = function1;
        this.f15278z = j10;
        i5 i5Var = this.f15270r;
        i5Var.f13721b = k5Var;
        i5Var.f13722c = sVar;
        this.f15262j = fVar;
        p6 p6VarC = q6.c(this.f15253a, fVar2, v4Var, eVar, bVar, z10, 0, 0, 0, EmptyList.f107855a, 448, null);
        if (this.f15253a != p6VarC) {
            this.f15268p = true;
        }
        this.f15253a = p6VarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e() {
        return ((Boolean) this.f15271s.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f() {
        return ((androidx.compose.ui.text.t4) this.B.getValue()).r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final n4 g() {
        return (n4) this.f15263k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h() {
        return ((Boolean) this.f15258f.getValue()).booleanValue();
    }

    @qd.l
    public final androidx.compose.ui.graphics.a4 i() {
        return this.f15277y;
    }

    @qd.m
    public final androidx.compose.ui.text.input.g1 j() {
        return this.f15257e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return ((Boolean) this.f15272t.getValue()).booleanValue();
    }

    @qd.m
    public final androidx.compose.ui.platform.v4 l() {
        return this.f15255c;
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 m() {
        androidx.compose.ui.layout.j0 j0Var = this.f15260h;
        if (j0Var == null || !j0Var.z()) {
            return null;
        }
        return j0Var;
    }

    @qd.m
    public final r8 n() {
        return this.f15261i.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float o() {
        return ((androidx.compose.ui.unit.i) this.f15259g.getValue()).u();
    }

    @qd.l
    public final Function1<androidx.compose.ui.text.input.t, Unit> p() {
        return this.f15275w;
    }

    @qd.l
    public final Function1<androidx.compose.ui.text.input.t, Boolean> q() {
        return this.f15276x;
    }

    @qd.l
    public final Function1<androidx.compose.ui.text.input.y0, Unit> r() {
        return this.f15274v;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m s() {
        return this.f15256d;
    }

    @qd.l
    public final androidx.compose.runtime.k6 t() {
        return this.f15254b;
    }

    public final long u() {
        return this.f15278z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long v() {
        return ((androidx.compose.ui.text.t4) this.A.getValue()).r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        return ((Boolean) this.f15267o.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x() {
        return ((Boolean) this.f15264l.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y() {
        return ((Boolean) this.f15266n.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z() {
        return ((Boolean) this.f15265m.getValue()).booleanValue();
    }
}