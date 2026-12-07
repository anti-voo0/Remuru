package androidx.compose.foundation.text;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldKeyInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b+\b\u0001\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J(\u0010*\u001a\u00020\u00162\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b(H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010R¨\u0006S"}, d2 = {"Landroidx/compose/foundation/text/m7;", "", "Landroidx/compose/foundation/text/s5;", "state", "Landroidx/compose/foundation/text/selection/s4;", "selectionManager", "Landroidx/compose/ui/text/input/y0;", "value", "", "editable", "singleLine", "Landroidx/compose/foundation/text/selection/u5;", "preparedSelectionState", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/q9;", "undoManager", "Landroidx/compose/foundation/text/j4;", "keyCombiner", "Landroidx/compose/foundation/text/d5;", "keyMapping", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/text/input/t;", "imeAction", "<init>", "(Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;ZZLandroidx/compose/foundation/text/selection/u5;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/q9;Landroidx/compose/foundation/text/j4;Landroidx/compose/foundation/text/d5;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/text/input/j;", "m", "(Ljava/util/List;)V", "l", "(Landroidx/compose/ui/text/input/j;)V", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/ui/text/input/b;", "G", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/text/input/b;", "Landroidx/compose/foundation/text/selection/p4;", "Lkotlin/ExtensionFunctionType;", "block", "n", "(Lkotlin/jvm/functions/Function1;)V", "w", "(Landroid/view/KeyEvent;)Z", "a", "Landroidx/compose/foundation/text/s5;", "t", "()Landroidx/compose/foundation/text/s5;", "b", "Landroidx/compose/foundation/text/selection/s4;", "r", "()Landroidx/compose/foundation/text/selection/s4;", "c", "Landroidx/compose/ui/text/input/y0;", "v", "()Landroidx/compose/ui/text/input/y0;", "d", "Z", "o", "()Z", "e", "s", "f", "Landroidx/compose/foundation/text/selection/u5;", "q", "()Landroidx/compose/foundation/text/selection/u5;", "g", "Landroidx/compose/ui/text/input/m0;", "p", "()Landroidx/compose/ui/text/input/m0;", "h", "Landroidx/compose/foundation/text/q9;", "u", "()Landroidx/compose/foundation/text/q9;", "i", "Landroidx/compose/foundation/text/j4;", "j", "Landroidx/compose/foundation/text/d5;", "k", "Lkotlin/jvm/functions/Function1;", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
public final class m7 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f14794m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s5 f14795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.selection.s4 f14796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.y0 f14797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f14798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f14799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.selection.u5 f14800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.input.m0 f14801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final q9 f14802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final j4 f14803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final d5 f14804j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.text.input.y0, Unit> f14805k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f14806l;

    /* JADX INFO: compiled from: TextFieldKeyInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14807a;

        static {
            int[] iArr = new int[b5.values().length];
            try {
                iArr[b5.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b5.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b5.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b5.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b5.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b5.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b5.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[b5.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[b5.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[b5.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[b5.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[b5.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[b5.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[b5.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[b5.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[b5.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[b5.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[b5.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[b5.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[b5.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[b5.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[b5.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[b5.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[b5.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[b5.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[b5.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[b5.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[b5.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[b5.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[b5.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[b5.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[b5.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[b5.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[b5.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[b5.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[b5.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[b5.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[b5.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[b5.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[b5.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[b5.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[b5.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[b5.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[b5.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[b5.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[b5.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[b5.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[b5.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[b5.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f14807a = iArr;
        }
    }

    public /* synthetic */ m7(s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.foundation.text.selection.u5 u5Var, androidx.compose.ui.text.input.m0 m0Var, q9 q9Var, j4 j4Var, d5 d5Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(s5Var, s4Var, y0Var, z10, z11, u5Var, m0Var, q9Var, j4Var, d5Var, function1, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.j A(androidx.compose.foundation.text.selection.p4 p4Var) {
        int iW = p4Var.w();
        if (iW == -1) {
            return null;
        }
        return new androidx.compose.ui.text.input.h(((int) (p4Var.A() & 4294967295L)) - iW, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.j B(androidx.compose.foundation.text.selection.p4 p4Var) {
        int iO = p4Var.o();
        if (iO != -1) {
            return new androidx.compose.ui.text.input.h(0, iO - ((int) (p4Var.A() & 4294967295L)));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.j C(androidx.compose.foundation.text.selection.p4 p4Var) {
        Integer numZ = p4Var.z();
        if (numZ == null) {
            return null;
        }
        return new androidx.compose.ui.text.input.h(androidx.compose.ui.text.t4.i(p4Var.A()) - numZ.intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.j D(androidx.compose.foundation.text.selection.p4 p4Var) {
        Integer numP = p4Var.p();
        if (numP != null) {
            return new androidx.compose.ui.text.input.h(0, numP.intValue() - androidx.compose.ui.text.t4.i(p4Var.A()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.j E(androidx.compose.foundation.text.selection.p4 p4Var) {
        Integer numL = p4Var.l();
        if (numL == null) {
            return null;
        }
        return new androidx.compose.ui.text.input.h(androidx.compose.ui.text.t4.i(p4Var.A()) - numL.intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.input.j F(androidx.compose.foundation.text.selection.p4 p4Var) {
        Integer numI = p4Var.i();
        if (numI != null) {
            return new androidx.compose.ui.text.input.h(0, numI.intValue() - androidx.compose.ui.text.t4.i(p4Var.A()));
        }
        return null;
    }

    private final androidx.compose.ui.text.input.b G(KeyEvent keyEvent) {
        Integer numA;
        if (q7.a(keyEvent) && (numA = this.f14803i.a(keyEvent)) != null) {
            return new androidx.compose.ui.text.input.b(new StringBuilder().appendCodePoint(numA.intValue()).toString(), 1);
        }
        return null;
    }

    public static Unit a(androidx.compose.foundation.text.selection.p4 p4Var) {
        p4Var.G();
        return Unit.f107790a;
    }

    public static Unit d(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    public static Unit j(androidx.compose.foundation.text.selection.p4 p4Var) {
        p4Var.O();
        return Unit.f107790a;
    }

    private static final Unit k(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    private final void l(androidx.compose.ui.text.input.j jVar) {
        m(CollectionsKt.l(jVar));
    }

    private final void m(List<? extends androidx.compose.ui.text.input.j> list) {
        androidx.compose.ui.text.input.m mVarS = this.f14795a.s();
        List<? extends androidx.compose.ui.text.input.j> listD6 = CollectionsKt.d6(list);
        ((ArrayList) listD6).add(0, new androidx.compose.ui.text.input.p());
        this.f14805k.invoke(mVarS.b(listD6));
    }

    private final void n(Function1<? super androidx.compose.foundation.text.selection.p4, Unit> function1) {
        androidx.compose.foundation.text.selection.p4 p4Var = new androidx.compose.foundation.text.selection.p4(this.f14797c, this.f14801g, this.f14795a.n(), this.f14800f);
        function1.invoke(p4Var);
        if (androidx.compose.ui.text.t4.g(p4Var.A(), this.f14797c.l()) && Intrinsics.g(p4Var.g(), this.f14797c.j())) {
            return;
        }
        this.f14805k.invoke(p4Var.j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(b5 b5Var, m7 m7Var, Ref.BooleanRef booleanRef, androidx.compose.foundation.text.selection.p4 p4Var) {
        androidx.compose.ui.text.input.y0 y0VarH;
        androidx.compose.ui.text.input.y0 y0VarD;
        switch (a.f14807a[b5Var.ordinal()]) {
            case 1:
                m7Var.f14796b.C(false);
                break;
            case 2:
                m7Var.f14796b.G0();
                break;
            case 3:
                m7Var.f14796b.I();
                break;
            case 4:
                p4Var.d(new d7());
                break;
            case 5:
                p4Var.e(new e7());
                break;
            case 6:
                p4Var.H();
                break;
            case 7:
                p4Var.P();
                break;
            case 8:
                p4Var.M();
                break;
            case 9:
                p4Var.J();
                break;
            case 10:
                p4Var.W();
                break;
            case 11:
                p4Var.F();
                break;
            case 12:
                p4Var.m0();
                break;
            case 13:
                p4Var.l0();
                break;
            case 14:
                p4Var.V();
                break;
            case 15:
                p4Var.S();
                break;
            case 16:
                p4Var.T();
                break;
            case 17:
                p4Var.U();
                break;
            case 18:
                p4Var.R();
                break;
            case 19:
                p4Var.Q();
                break;
            case 20:
                List<androidx.compose.ui.text.input.j> listG0 = p4Var.g0(new f7());
                if (listG0 != null) {
                    m7Var.m(listG0);
                    Unit unit = Unit.f107790a;
                }
                break;
            case 21:
                List<androidx.compose.ui.text.input.j> listG02 = p4Var.g0(new g7());
                if (listG02 != null) {
                    m7Var.m(listG02);
                    Unit unit2 = Unit.f107790a;
                }
                break;
            case 22:
                List<androidx.compose.ui.text.input.j> listG03 = p4Var.g0(new h7());
                if (listG03 != null) {
                    m7Var.m(listG03);
                    Unit unit3 = Unit.f107790a;
                }
                break;
            case 23:
                List<androidx.compose.ui.text.input.j> listG04 = p4Var.g0(new i7());
                if (listG04 != null) {
                    m7Var.m(listG04);
                    Unit unit4 = Unit.f107790a;
                }
                break;
            case 24:
                List<androidx.compose.ui.text.input.j> listG05 = p4Var.g0(new j7());
                if (listG05 != null) {
                    m7Var.m(listG05);
                    Unit unit5 = Unit.f107790a;
                }
                break;
            case 25:
                List<androidx.compose.ui.text.input.j> listG06 = p4Var.g0(new k7());
                if (listG06 != null) {
                    m7Var.m(listG06);
                    Unit unit6 = Unit.f107790a;
                }
                break;
            case 26:
                if (m7Var.f14799e) {
                    booleanRef.f108329a = m7Var.f14795a.q().invoke(androidx.compose.ui.text.input.t.j(m7Var.f14806l)).booleanValue();
                } else {
                    m7Var.l(new androidx.compose.ui.text.input.b("\n", 1));
                }
                Unit unit7 = Unit.f107790a;
                break;
            case 27:
                if (m7Var.f14799e) {
                    booleanRef.f108329a = false;
                } else {
                    m7Var.l(new androidx.compose.ui.text.input.b("\t", 1));
                }
                Unit unit8 = Unit.f107790a;
                break;
            case 28:
                p4Var.X();
                break;
            case 29:
                p4Var.G();
                p4Var.Y();
                break;
            case 30:
                p4Var.O();
                p4Var.Y();
                break;
            case 31:
                p4Var.H();
                p4Var.Y();
                break;
            case 32:
                p4Var.P();
                p4Var.Y();
                break;
            case 33:
                p4Var.M();
                p4Var.Y();
                break;
            case 34:
                p4Var.J();
                p4Var.Y();
                break;
            case 35:
                p4Var.V();
                p4Var.Y();
                break;
            case 36:
                p4Var.S();
                p4Var.Y();
                break;
            case 37:
                p4Var.T();
                p4Var.Y();
                break;
            case 38:
                p4Var.U();
                p4Var.Y();
                break;
            case 39:
                p4Var.W();
                p4Var.Y();
                break;
            case 40:
                p4Var.F();
                p4Var.Y();
                break;
            case 41:
                p4Var.m0();
                p4Var.Y();
                break;
            case 42:
                p4Var.l0();
                p4Var.Y();
                break;
            case 43:
                p4Var.R();
                p4Var.Y();
                break;
            case 44:
                p4Var.Q();
                p4Var.Y();
                break;
            case 45:
                p4Var.f();
                break;
            case 46:
                q9 q9Var = m7Var.f14802h;
                if (q9Var != null) {
                    q9Var.c(p4Var.j0());
                }
                q9 q9Var2 = m7Var.f14802h;
                if (q9Var2 != null && (y0VarH = q9Var2.h()) != null) {
                    m7Var.f14805k.invoke(y0VarH);
                    Unit unit9 = Unit.f107790a;
                }
                break;
            case 47:
                q9 q9Var3 = m7Var.f14802h;
                if (q9Var3 != null && (y0VarD = q9Var3.d()) != null) {
                    m7Var.f14805k.invoke(y0VarD);
                    Unit unit10 = Unit.f107790a;
                }
                break;
            case 48:
            case 49:
                Unit unit11 = Unit.f107790a;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.f107790a;
    }

    private static final Unit y(androidx.compose.foundation.text.selection.p4 p4Var) {
        p4Var.G();
        return Unit.f107790a;
    }

    private static final Unit z(androidx.compose.foundation.text.selection.p4 p4Var) {
        p4Var.O();
        return Unit.f107790a;
    }

    public final boolean o() {
        return this.f14798d;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m0 p() {
        return this.f14801g;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.u5 q() {
        return this.f14800f;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.s4 r() {
        return this.f14796b;
    }

    public final boolean s() {
        return this.f14799e;
    }

    @qd.l
    public final s5 t() {
        return this.f14795a;
    }

    @qd.m
    public final q9 u() {
        return this.f14802h;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 v() {
        return this.f14797c;
    }

    public final boolean w(@qd.l KeyEvent keyEvent) {
        final b5 b5VarA;
        androidx.compose.ui.text.input.b bVarG = G(keyEvent);
        if (bVarG != null) {
            if (!this.f14798d) {
                return false;
            }
            l(bVarG);
            this.f14800f.b();
            return true;
        }
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        if (iB != androidx.compose.ui.input.key.d.f33721e || (b5VarA = this.f14804j.a(keyEvent)) == null) {
            return false;
        }
        if (b5VarA.b() && !this.f14798d) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f108329a = true;
        n(new Function1() { // from class: androidx.compose.foundation.text.c7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m7.x(b5VarA, this, booleanRef, (androidx.compose.foundation.text.selection.p4) obj);
            }
        });
        q9 q9Var = this.f14802h;
        if (q9Var != null) {
            q9Var.a();
        }
        return booleanRef.f108329a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m7(s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.foundation.text.selection.u5 u5Var, androidx.compose.ui.text.input.m0 m0Var, q9 q9Var, j4 j4Var, d5 d5Var, Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, int i10) {
        this.f14795a = s5Var;
        this.f14796b = s4Var;
        this.f14797c = y0Var;
        this.f14798d = z10;
        this.f14799e = z11;
        this.f14800f = u5Var;
        this.f14801g = m0Var;
        this.f14802h = q9Var;
        this.f14803i = j4Var;
        this.f14804j = d5Var;
        this.f14805k = function1;
        this.f14806l = i10;
    }

    public /* synthetic */ m7(s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.foundation.text.selection.u5 u5Var, androidx.compose.ui.text.input.m0 m0Var, q9 q9Var, j4 j4Var, d5 d5Var, Function1 function1, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(s5Var, s4Var, (i11 & 4) != 0 ? new androidx.compose.ui.text.input.y0((String) null, 0L, (androidx.compose.ui.text.t4) null, 7, (DefaultConstructorMarker) null) : y0Var, (i11 & 8) != 0 ? true : z10, (i11 & 16) != 0 ? false : z11, u5Var, (i11 & 64) != 0 ? androidx.compose.ui.text.input.m0.f36717a.a() : m0Var, (i11 & 128) != 0 ? null : q9Var, j4Var, (i11 & 512) != 0 ? f5.a() : d5Var, (i11 & 1024) != 0 ? new l7() : function1, i10);
    }
}