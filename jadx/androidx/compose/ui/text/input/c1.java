package androidx.compose.ui.text.input;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.t4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001.B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010 JM\u0010+\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0018\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0012\u0004\u0012\u00020\u00100%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100%H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b-\u0010\u0014J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010\u0014J\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0014J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010\u0014J!\u00103\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010!2\u0006\u00102\u001a\u00020!H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u000205H\u0017¢\u0006\u0004\b7\u00108JK\u0010B\u001a\u00020\u00102\u0006\u00109\u001a\u00020!2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00100%2\u0006\u0010@\u001a\u0002052\u0006\u0010A\u001a\u000205H\u0016¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010HR\u0016\u0010J\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010IR(\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010KR\"\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00100%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010KR$\u0010O\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bB\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010PR\"\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0R0Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u000e0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006m"}, d2 = {"Landroidx/compose/ui/text/input/c1;", "Landroidx/compose/ui/text/input/q0;", "Landroid/view/View;", "view", "Landroidx/compose/ui/input/pointer/i;", "rootPositionCalculator", "Landroidx/compose/ui/text/input/x;", "inputMethodManager", "Ljava/util/concurrent/Executor;", "inputCommandProcessorExecutor", "<init>", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;Landroidx/compose/ui/text/input/x;Ljava/util/concurrent/Executor;)V", "positionCalculator", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/i;)V", "Landroidx/compose/ui/text/input/c1$a;", "command", "", "w", "(Landroidx/compose/ui/text/input/c1$a;)V", "t", "()V", "v", "", "visible", "y", "(Z)V", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "o", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "s", "()Z", "Landroidx/compose/ui/text/input/y0;", "value", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/input/j;", "onEditCommand", "Landroidx/compose/ui/text/input/t;", "onImeActionPerformed", "h", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", "a", "f", "e", "oldValue", "newValue", "b", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/y0;)V", "Lo0/j;", "rect", "c", "(Lo0/j;)V", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroidx/compose/ui/graphics/v3;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "g", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lkotlin/jvm/functions/Function1;Lo0/j;Lo0/j;)V", "Landroid/view/View;", "r", "()Landroid/view/View;", "Landroidx/compose/ui/text/input/x;", "Ljava/util/concurrent/Executor;", "Z", "editorHasFocus", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/text/input/y0;", "q", "()Landroidx/compose/ui/text/input/y0;", "state", "Landroidx/compose/ui/text/input/u;", "", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/text/input/r0;", "i", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "j", "Lkotlin/Lazy;", "p", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "k", "Landroid/graphics/Rect;", "focusedRect", "Landroidx/compose/ui/text/input/f;", "l", "Landroidx/compose/ui/text/input/f;", "cursorAnchorInfoController", "Landroidx/compose/runtime/collection/d;", "m", "Landroidx/compose/runtime/collection/d;", "textInputCommandQueue", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "frameCallback", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@SourceDebugExtension({"SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1107#2:583\n1085#2,2:584\n643#3,2:586\n424#3,8:589\n1#4:588\n*S KotlinDebug\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n*L\n116#1:583\n116#1:584,2\n257#1:586,2\n334#1:589,8\n*E\n"})
public final class c1 implements q0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f36645o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f36646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x f36647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Executor f36648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function1<? super List<? extends j>, Unit> f36650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private Function1<? super t, Unit> f36651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private y0 f36652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private u f36653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private List<WeakReference<r0>> f36654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Lazy f36655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private Rect f36656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.f f36657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<a> f36658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private Runnable f36659n;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/input/c1$a;", "", "<init>", "(Ljava/lang/String;I)V", "StartInput", "StopInput", "ShowKeyboard", "HideKeyboard", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a StartInput = new a("StartInput", 0);
        public static final a StopInput = new a("StopInput", 1);
        public static final a ShowKeyboard = new a("ShowKeyboard", 2);
        public static final a HideKeyboard = new a("HideKeyboard", 3);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{StartInput, StopInput, ShowKeyboard, HideKeyboard};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36660a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f36660a = iArr;
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/inputmethod/BaseInputConnection;", "d", "()Landroid/view/inputmethod/BaseInputConnection;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<BaseInputConnection> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(c1.this.r(), false);
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"androidx/compose/ui/text/input/c1$d", "Landroidx/compose/ui/text/input/v;", "", "Landroidx/compose/ui/text/input/j;", "editCommands", "", "b", "(Ljava/util/List;)V", "Landroidx/compose/ui/text/input/t;", "imeAction", "a", "(I)V", "Landroid/view/KeyEvent;", "event", "c", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "d", "(ZZZZZZ)V", "Landroidx/compose/ui/text/input/r0;", "inputConnection", "e", "(Landroidx/compose/ui/text/input/r0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements v {
        d() {
        }

        @Override // androidx.compose.ui.text.input.v
        public void a(int i10) {
            c1.this.f36651f.invoke(t.j(i10));
        }

        @Override // androidx.compose.ui.text.input.v
        public void b(List<? extends j> list) {
            c1.this.f36650e.invoke(list);
        }

        @Override // androidx.compose.ui.text.input.v
        public void c(KeyEvent keyEvent) {
            c1.this.p().sendKeyEvent(keyEvent);
        }

        @Override // androidx.compose.ui.text.input.v
        public void d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
            c1.this.f36657l.b(z10, z11, z12, z13, z14, z15);
        }

        @Override // androidx.compose.ui.text.input.v
        public void e(r0 r0Var) {
            int size = c1.this.f36654i.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (Intrinsics.g(((WeakReference) c1.this.f36654i.get(i10)).get(), r0Var)) {
                    c1.this.f36654i.remove(i10);
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/input/j;", "it", "", "d", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<List<? extends j>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f36663b = new e(1);

        e() {
            super(1);
        }

        public final void d(List<? extends j> list) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends j> list) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/t;", "it", "", "d", "(I)V"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<t, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f36664b = new f(1);

        f() {
            super(1);
        }

        public final void d(int i10) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t tVar) {
            tVar.p();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/input/j;", "it", "", "d", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<List<? extends j>, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f36665b = new g(1);

        g() {
            super(1);
        }

        public final void d(List<? extends j> list) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends j> list) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/t;", "it", "", "d", "(I)V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<t, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f36666b = new h(1);

        h() {
            super(1);
        }

        public final void d(int i10) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t tVar) {
            tVar.p();
            return Unit.f107790a;
        }
    }

    public c1(@qd.l View view, @qd.l androidx.compose.ui.input.pointer.i iVar, @qd.l x xVar, @qd.l Executor executor) {
        this.f36646a = view;
        this.f36647b = xVar;
        this.f36648c = executor;
        this.f36650e = e.f36663b;
        this.f36651f = f.f36664b;
        t4.f37106b.getClass();
        this.f36652g = new y0("", t4.f37107c, (t4) null, 4, (DefaultConstructorMarker) null);
        u.f36772h.getClass();
        this.f36653h = u.f36774j;
        this.f36654i = new ArrayList();
        this.f36655j = LazyKt.b(LazyThreadSafetyMode.NONE, new c());
        this.f36657l = new androidx.compose.ui.text.input.f(iVar, xVar);
        this.f36658m = new androidx.compose.runtime.collection.d<>(new a[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection p() {
        return (BaseInputConnection) this.f36655j.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t() {
        View viewFindFocus;
        if (!this.f36646a.isFocused() && (viewFindFocus = this.f36646a.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
            this.f36658m.clear();
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        androidx.compose.runtime.collection.d<a> dVar = this.f36658m;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            u((a) objArr[i10], objectRef, objectRef2);
        }
        this.f36658m.clear();
        if (Intrinsics.g(objectRef.f108336a, Boolean.TRUE)) {
            v();
        }
        Boolean bool = (Boolean) objectRef2.f108336a;
        if (bool != null) {
            y(bool.booleanValue());
        }
        if (Intrinsics.g(objectRef.f108336a, Boolean.FALSE)) {
            v();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
    private static final void u(a aVar, Ref.ObjectRef<Boolean> objectRef, Ref.ObjectRef<Boolean> objectRef2) {
        int i10 = b.f36660a[aVar.ordinal()];
        if (i10 == 1) {
            ?? r32 = Boolean.TRUE;
            objectRef.f108336a = r32;
            objectRef2.f108336a = r32;
        } else if (i10 == 2) {
            ?? r33 = Boolean.FALSE;
            objectRef.f108336a = r33;
            objectRef2.f108336a = r33;
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.g(objectRef.f108336a, Boolean.FALSE)) {
                return;
            }
            objectRef2.f108336a = Boolean.valueOf(aVar == a.ShowKeyboard);
        }
    }

    private final void v() {
        this.f36647b.b();
    }

    private final void w(a aVar) {
        this.f36658m.add(aVar);
        if (this.f36659n == null) {
            Runnable runnable = new Runnable() { // from class: androidx.compose.ui.text.input.b1
                @Override // java.lang.Runnable
                public final void run() {
                    c1.x(this.f36643a);
                }
            };
            this.f36648c.execute(runnable);
            this.f36659n = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(c1 c1Var) {
        c1Var.f36659n = null;
        c1Var.t();
    }

    private final void y(boolean z10) {
        if (z10) {
            this.f36647b.f();
        } else {
            this.f36647b.c();
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    public void a() {
        this.f36649d = false;
        this.f36650e = g.f36665b;
        this.f36651f = h.f36666b;
        this.f36656k = null;
        w(a.StopInput);
    }

    @Override // androidx.compose.ui.text.input.q0
    public void b(@qd.m y0 y0Var, @qd.l y0 y0Var2) {
        boolean z10 = (t4.g(this.f36652g.l(), y0Var2.l()) && Intrinsics.g(this.f36652g.k(), y0Var2.k())) ? false : true;
        this.f36652g = y0Var2;
        int size = this.f36654i.size();
        for (int i10 = 0; i10 < size; i10++) {
            r0 r0Var = this.f36654i.get(i10).get();
            if (r0Var != null) {
                r0Var.k(y0Var2);
            }
        }
        this.f36657l.a();
        if (Intrinsics.g(y0Var, y0Var2)) {
            if (z10) {
                x xVar = this.f36647b;
                int iL = t4.l(y0Var2.l());
                int iK = t4.k(y0Var2.l());
                t4 t4VarK = this.f36652g.k();
                int iL2 = t4VarK != null ? t4.l(t4VarK.r()) : -1;
                t4 t4VarK2 = this.f36652g.k();
                xVar.a(iL, iK, iL2, t4VarK2 != null ? t4.k(t4VarK2.r()) : -1);
                return;
            }
            return;
        }
        if (y0Var != null && (!Intrinsics.g(y0Var.m(), y0Var2.m()) || (t4.g(y0Var.l(), y0Var2.l()) && !Intrinsics.g(y0Var.k(), y0Var2.k())))) {
            v();
            return;
        }
        int size2 = this.f36654i.size();
        for (int i11 = 0; i11 < size2; i11++) {
            r0 r0Var2 = this.f36654i.get(i11).get();
            if (r0Var2 != null) {
                r0Var2.l(this.f36652g, this.f36647b);
            }
        }
    }

    @Override // androidx.compose.ui.text.input.q0
    @Deprecated(message = "This method should not be called, used BringIntoViewRequester instead.")
    public void c(@qd.l o0.j jVar) {
        Rect rect;
        this.f36656k = new Rect(MathKt.L0(jVar.t()), MathKt.L0(jVar.B()), MathKt.L0(jVar.x()), MathKt.L0(jVar.j()));
        if (!this.f36654i.isEmpty() || (rect = this.f36656k) == null) {
            return;
        }
        this.f36646a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // androidx.compose.ui.text.input.q0
    public void d() {
        w(a.StartInput);
    }

    @Override // androidx.compose.ui.text.input.q0
    public void e() {
        w(a.HideKeyboard);
    }

    @Override // androidx.compose.ui.text.input.q0
    public void f() {
        w(a.ShowKeyboard);
    }

    @Override // androidx.compose.ui.text.input.q0
    public void g(@qd.l y0 y0Var, @qd.l m0 m0Var, @qd.l m4 m4Var, @qd.l Function1<? super v3, Unit> function1, @qd.l o0.j jVar, @qd.l o0.j jVar2) {
        this.f36657l.d(y0Var, m0Var, m4Var, function1, jVar, jVar2);
    }

    @Override // androidx.compose.ui.text.input.q0
    public void h(@qd.l y0 y0Var, @qd.l u uVar, @qd.l Function1<? super List<? extends j>, Unit> function1, @qd.l Function1<? super t, Unit> function12) {
        this.f36649d = true;
        this.f36652g = y0Var;
        this.f36653h = uVar;
        this.f36650e = function1;
        this.f36651f = function12;
        w(a.StartInput);
    }

    @qd.m
    public final InputConnection o(@qd.l EditorInfo editorInfo) {
        if (!this.f36649d) {
            return null;
        }
        f1.h(editorInfo, this.f36653h, this.f36652g);
        f1.i(editorInfo);
        r0 r0Var = new r0(this.f36652g, new d(), this.f36653h.h());
        this.f36654i.add(new WeakReference<>(r0Var));
        return r0Var;
    }

    @qd.l
    public final y0 q() {
        return this.f36652g;
    }

    @qd.l
    public final View r() {
        return this.f36646a;
    }

    public final boolean s() {
        return this.f36649d;
    }

    public c1(View view, androidx.compose.ui.input.pointer.i iVar, x xVar, Executor executor, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, iVar, xVar, (i10 & 8) != 0 ? new d1(Choreographer.getInstance()) : executor);
    }

    public c1(@qd.l View view, @qd.l androidx.compose.ui.input.pointer.i iVar) {
        this(view, iVar, new y(view), null, 8, null);
    }
}