package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.q7;
import androidx.compose.ui.input.key.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldKeyEventHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ]\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010,¨\u0006."}, d2 = {"Landroidx/compose/foundation/text/input/internal/s6;", "", "<init>", "()V", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/q;", "clipboardKeyCommandsHandler", "Landroidx/compose/ui/platform/v4;", "keyboardController", "", "editable", "singleLine", "Lkotlin/Function0;", "onSubmit", "f", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z", "", "c", "(Landroidx/compose/foundation/text/input/internal/d7;)F", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/ui/focus/s;", "focusManager", "e", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/focus/s;Landroidx/compose/ui/platform/v4;)Z", "d", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z", "Landroidx/compose/foundation/text/input/internal/selection/n;", "a", "Landroidx/compose/foundation/text/input/internal/selection/n;", "preparedSelectionState", "Landroidx/compose/foundation/text/j4;", "b", "Landroidx/compose/foundation/text/j4;", "deadKeyCombiner", "Landroidx/compose/foundation/text/d5;", "Landroidx/compose/foundation/text/d5;", "keyMapping", "Landroidx/collection/i2;", "Landroidx/collection/i2;", "currentlyConsumedDownKeys", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldKeyEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,310:1\n1#2:311\n61#3:312\n70#4:313\n23#5:314\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n*L\n305#1:312\n305#1:313\n305#1:314\n*E\n"})
public abstract class s6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14197e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.internal.selection.n f14198a = new androidx.compose.foundation.text.input.internal.selection.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.j4 f14199b = new androidx.compose.foundation.text.j4();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.d5 f14200c = androidx.compose.foundation.text.f5.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.collection.i2 f14201d;

    /* JADX INFO: compiled from: TextFieldKeyEventHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14202a;

        static {
            int[] iArr = new int[androidx.compose.foundation.text.b5.values().length];
            try {
                iArr[androidx.compose.foundation.text.b5.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[androidx.compose.foundation.text.b5.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f14202a = iArr;
        }
    }

    public static Unit a(androidx.compose.foundation.text.input.internal.selection.e eVar) {
        eVar.M();
        return Unit.f107790a;
    }

    public static Unit b(androidx.compose.foundation.text.input.internal.selection.e eVar) {
        eVar.D();
        return Unit.f107790a;
    }

    private final float c(d7 d7Var) {
        androidx.compose.ui.layout.j0 j0VarK = d7Var.k();
        if (j0VarK == null) {
            return Float.NaN;
        }
        o0.j jVarT = null;
        if (!j0VarK.z()) {
            j0VarK = null;
        }
        if (j0VarK == null) {
            return Float.NaN;
        }
        androidx.compose.ui.layout.j0 j0VarE = d7Var.e();
        if (j0VarE != null) {
            if (!j0VarE.z()) {
                j0VarE = null;
            }
            if (j0VarE != null) {
                jVarT = androidx.compose.ui.layout.j0.T(j0VarE, j0VarK, false, 2, null);
            }
        }
        if (jVarT != null) {
            return Float.intBitsToFloat((int) (jVarT.z() & 4294967295L));
        }
        return Float.NaN;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0229  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean f(KeyEvent keyEvent, n7 n7Var, d7 d7Var, Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1, androidx.compose.ui.platform.v4 v4Var, boolean z10, boolean z11, Function0<Boolean> function0) {
        p7 p7VarX;
        Integer numA;
        boolean zBooleanValue = false;
        if (!q7.a(keyEvent) || (numA = this.f14199b.a(keyEvent)) == null) {
            androidx.compose.foundation.text.b5 b5VarA = this.f14200c.a(keyEvent);
            if (b5VarA != null && (!b5VarA.b() || z10)) {
                androidx.compose.foundation.text.input.internal.selection.e eVar = new androidx.compose.foundation.text.input.internal.selection.e(n7Var, d7Var.f(), t6.b(keyEvent), c(d7Var), this.f14198a);
                switch (a.f14202a[b5VarA.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        function1.invoke(b5VarA);
                        Unit unit = Unit.f107790a;
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP || b5VarA == androidx.compose.foundation.text.b5.DOWN || b5VarA == androidx.compose.foundation.text.b5.LEFT_CHAR || b5VarA == androidx.compose.foundation.text.b5.RIGHT_CHAR) {
                            zBooleanValue = !androidx.compose.ui.text.t4.g(eVar.k().h(), eVar.w());
                        }
                        if (!androidx.compose.ui.text.t4.g(eVar.w(), eVar.k().h())) {
                            n7Var.O(eVar.w());
                        }
                        if (eVar.x() != null && (p7VarX = eVar.x()) != null) {
                            if (!androidx.compose.ui.text.t4.h(n7Var.u().h())) {
                                n7Var.Q(new u4(p7VarX, p7VarX));
                                return zBooleanValue;
                            }
                            n7Var.Q(u4.d(eVar.l(), null, p7VarX, 1, null));
                        }
                        break;
                    case 4:
                        eVar.g(new q6());
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                            zBooleanValue = !androidx.compose.ui.text.t4.g(eVar.k().h(), eVar.w());
                            if (!androidx.compose.ui.text.t4.g(eVar.w(), eVar.k().h())) {
                            }
                            if (eVar.x() != null) {
                                if (!androidx.compose.ui.text.t4.h(n7Var.u().h())) {
                                }
                            }
                        }
                        break;
                    case 5:
                        eVar.h(new r6());
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 6:
                        eVar.E();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 7:
                        eVar.N();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 8:
                        eVar.K();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 9:
                        eVar.G();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 10:
                        eVar.W();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 11:
                        eVar.B();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 12:
                        eVar.X();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 13:
                        eVar.C();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 14:
                        eVar.V();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 15:
                        eVar.S();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 16:
                        eVar.T();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 17:
                        eVar.U();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 18:
                        eVar.R();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 19:
                        eVar.Q();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 20:
                        eVar.J();
                        eVar.i();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 21:
                        eVar.F();
                        eVar.i();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 22:
                        eVar.L();
                        eVar.i();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 23:
                        eVar.H();
                        eVar.i();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 24:
                        eVar.V();
                        eVar.i();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 25:
                        eVar.S();
                        eVar.i();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 26:
                        if (z11) {
                            zBooleanValue = function0.invoke().booleanValue();
                        } else {
                            n7.K(n7Var, "\n", true, null, !t6.b(keyEvent), 4, null);
                            zBooleanValue = true;
                        }
                        Unit unit2 = Unit.f107790a;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 27:
                        if (!z11) {
                            n7.K(n7Var, "\t", true, null, !t6.b(keyEvent), 4, null);
                            zBooleanValue = true;
                        }
                        Unit unit3 = Unit.f107790a;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 28:
                        eVar.Y();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 29:
                        eVar.D();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 30:
                        eVar.M();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 31:
                        eVar.E();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 32:
                        eVar.N();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 33:
                        eVar.K();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 34:
                        eVar.G();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 35:
                        eVar.V();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 36:
                        eVar.S();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 37:
                        eVar.T();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 38:
                        eVar.U();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 39:
                        eVar.W();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 40:
                        eVar.B();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 41:
                        eVar.X();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 42:
                        eVar.C();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 43:
                        eVar.R();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 44:
                        eVar.Q();
                        eVar.Z();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 45:
                        eVar.j();
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 46:
                        n7Var.R();
                        Unit unit4 = Unit.f107790a;
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 47:
                        n7Var.H();
                        Unit unit5 = Unit.f107790a;
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 48:
                        Unit unit6 = Unit.f107790a;
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    case 49:
                        v4Var.a();
                        Unit unit7 = Unit.f107790a;
                        zBooleanValue = true;
                        if (b5VarA == androidx.compose.foundation.text.b5.UP) {
                        }
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            String string = new StringBuilder(2).appendCodePoint(numA.intValue()).toString();
            if (z10) {
                n7.K(n7Var, string, true, null, !t6.b(keyEvent), 4, null);
                this.f14198a.b();
                return true;
            }
        }
        return zBooleanValue;
    }

    private static final Unit g(androidx.compose.foundation.text.input.internal.selection.e eVar) {
        eVar.D();
        return Unit.f107790a;
    }

    private static final Unit h(androidx.compose.foundation.text.input.internal.selection.e eVar) {
        eVar.M();
        return Unit.f107790a;
    }

    public boolean d(@qd.l KeyEvent keyEvent, @qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1, @qd.l androidx.compose.ui.platform.v4 v4Var, boolean z10, boolean z11, @qd.l Function0<Boolean> function0) {
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        d.a aVar = androidx.compose.ui.input.key.d.f33718b;
        aVar.getClass();
        if (iB == androidx.compose.ui.input.key.d.f33720d) {
            androidx.collection.i2 i2Var = this.f14201d;
            if (i2Var == null || !i2Var.d(jA)) {
                return false;
            }
            androidx.collection.i2 i2Var2 = this.f14201d;
            if (i2Var2 != null) {
                i2Var2.X(jA);
            }
            return true;
        }
        int iB2 = androidx.compose.ui.input.key.e.b(keyEvent);
        aVar.getClass();
        if (iB2 == androidx.compose.ui.input.key.d.f33719c && !q7.a(keyEvent)) {
            return false;
        }
        boolean zF = f(keyEvent, n7Var, d7Var, function1, v4Var, z10, z11, function0);
        if (zF) {
            androidx.collection.i2 i2Var3 = this.f14201d;
            if (i2Var3 == null) {
                i2Var3 = new androidx.collection.i2(3);
                this.f14201d = i2Var3;
            }
            i2Var3.U(jA);
        }
        return zF;
    }

    public boolean e(@qd.l KeyEvent keyEvent, @qd.l n7 n7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l androidx.compose.ui.focus.s sVar, @qd.l androidx.compose.ui.platform.v4 v4Var) {
        if (androidx.compose.ui.text.t4.h(n7Var.w().h()) || !androidx.compose.foundation.text.c5.a(keyEvent)) {
            return false;
        }
        a0Var.Q();
        return true;
    }
}