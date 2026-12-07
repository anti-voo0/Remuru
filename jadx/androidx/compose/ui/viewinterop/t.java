package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.ui.focus.b1;
import androidx.compose.ui.focus.c0;
import androidx.compose.ui.focus.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005R$\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010+\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0002\b&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R(\u0010.\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$¢\u0006\u0002\b&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*¨\u0006/"}, d2 = {"Landroidx/compose/ui/viewinterop/t;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/focus/g0;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "<init>", "()V", "Landroidx/compose/ui/focus/z0;", "hc", "()Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/focus/c0;", "focusProperties", "", "u9", "(Landroidx/compose/ui/focus/c0;)V", "Landroid/view/View;", "oldFocus", "newFocus", "onGlobalFocusChanged", "(Landroid/view/View;Landroid/view/View;)V", "Pb", "Qb", "p", "Landroid/view/View;", "ic", "()Landroid/view/View;", "mc", "(Landroid/view/View;)V", "focusedChild", "Landroid/view/ViewTreeObserver;", "q", "Landroid/view/ViewTreeObserver;", "gc", "()Landroid/view/ViewTreeObserver;", "lc", "(Landroid/view/ViewTreeObserver;)V", "attachedViewTreeObserver", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/i;", "Lkotlin/ExtensionFunctionType;", "r", "Lkotlin/jvm/functions/Function1;", "jc", "()Lkotlin/jvm/functions/Function1;", "onEnter", "s", "kc", "onExit", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,346:1\n119#2:347\n251#3:348\n213#3,8:349\n221#3,6:361\n573#3:367\n586#3,12:368\n602#3,2:381\n604#3,8:386\n612#3,9:397\n621#3,8:409\n228#3,3:417\n57#4,4:357\n247#5:380\n240#6,3:383\n243#6,3:406\n1107#7:394\n1085#7,2:395\n*S KotlinDebug\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n*L\n220#1:347\n220#1:348\n220#1:349,8\n220#1:361,6\n220#1:367\n220#1:368,12\n220#1:381,2\n220#1:386,8\n220#1:397,9\n220#1:409,8\n220#1:417,3\n220#1:357,4\n220#1:380\n220#1:383,3\n220#1:406,3\n220#1:394\n220#1:395,2\n*E\n"})
final class t extends g0.d implements androidx.compose.ui.focus.g0, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private View f37398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private ViewTreeObserver f37399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.focus.i, Unit> f37400r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.focus.i, Unit> f37401s = new b();

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.focus.i, Unit> {
        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.focus.i iVar) {
            View viewC = r.c(t.this);
            if (viewC.isFocused() || viewC.hasFocus()) {
                return;
            }
            if (androidx.compose.ui.focus.p.b(viewC, androidx.compose.ui.focus.p.c(iVar.c()), r.b(androidx.compose.ui.node.k.A(t.this).Y(), androidx.compose.ui.node.l.a(t.this), viewC))) {
                return;
            }
            iVar.a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.focus.i iVar) {
            d(iVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode$onExit$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n1#2:347\n*E\n"})
    static final class b extends Lambda implements Function1<androidx.compose.ui.focus.i, Unit> {
        b() {
            super(1);
        }

        public final void d(androidx.compose.ui.focus.i iVar) {
            View viewC = r.c(t.this);
            if (androidx.compose.ui.l.f34025b) {
                if (viewC.hasFocus() || viewC.isFocused()) {
                    viewC.clearFocus();
                    return;
                }
                return;
            }
            if (androidx.compose.ui.l.f34026c || !viewC.hasFocus()) {
                return;
            }
            androidx.compose.ui.focus.y yVarY = androidx.compose.ui.node.k.A(t.this).Y();
            View viewA = androidx.compose.ui.node.l.a(t.this);
            if (!(viewC instanceof ViewGroup)) {
                if (!viewA.requestFocus()) {
                    throw new IllegalStateException("host view did not take focus");
                }
                return;
            }
            Rect rectB = r.b(yVarY, viewA, viewC);
            Integer numC = androidx.compose.ui.focus.p.c(iVar.c());
            int iIntValue = numC != null ? numC.intValue() : 130;
            FocusFinder focusFinder = FocusFinder.getInstance();
            t tVar = t.this;
            View viewFindNextFocus = tVar.ic() != null ? focusFinder.findNextFocus((ViewGroup) viewA, tVar.ic(), iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) viewA, rectB, iIntValue);
            if (viewFindNextFocus == null || !r.a(viewC, viewFindNextFocus)) {
                if (!viewA.requestFocus()) {
                    throw new IllegalStateException("host view did not take focus");
                }
            } else {
                viewFindNextFocus.requestFocus(iIntValue, rectB);
                iVar.a();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.focus.i iVar) {
            d(iVar);
            return Unit.f107790a;
        }
    }

    private final z0 hc() {
        boolean z10;
        if (!z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = z();
        if ((dVarZ.yb() & 1024) != 0) {
            boolean z11 = false;
            for (g0.d dVarZb = dVarZ.zb(); dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & 1024) != 0) {
                    g0.d dVarB = dVarZb;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarB != null) {
                        if (dVarB instanceof z0) {
                            z0 z0Var = (z0) dVarB;
                            if (z11) {
                                return z0Var;
                            }
                            z10 = false;
                            z11 = true;
                        } else {
                            z10 = true;
                        }
                        if (z10 && (dVarB.Eb() & 1024) != 0 && (dVarB instanceof androidx.compose.ui.node.m)) {
                            int i10 = 0;
                            for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarB).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                if ((dVarJc.Eb() & 1024) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarB = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarB != null) {
                                            dVar.add(dVarB);
                                            dVarB = null;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarB = androidx.compose.ui.node.k.b(dVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        ViewTreeObserver viewTreeObserver = androidx.compose.ui.node.l.a(this).getViewTreeObserver();
        this.f37399q = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        ViewTreeObserver viewTreeObserver = this.f37399q;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f37399q = null;
        androidx.compose.ui.node.l.a(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.f37398p = null;
    }

    @qd.m
    public final ViewTreeObserver gc() {
        return this.f37399q;
    }

    @qd.m
    public final View ic() {
        return this.f37398p;
    }

    @qd.l
    public final Function1<androidx.compose.ui.focus.i, Unit> jc() {
        return this.f37400r;
    }

    @qd.l
    public final Function1<androidx.compose.ui.focus.i, Unit> kc() {
        return this.f37401s;
    }

    public final void lc(@qd.m ViewTreeObserver viewTreeObserver) {
        this.f37399q = viewTreeObserver;
    }

    public final void mc(@qd.m View view) {
        this.f37398p = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(@qd.m View view, @qd.m View view2) {
        if (androidx.compose.ui.node.k.z(this).K0() == null) {
            return;
        }
        View viewC = r.c(this);
        androidx.compose.ui.focus.y yVarY = androidx.compose.ui.node.k.A(this).Y();
        z1 z1VarA = androidx.compose.ui.node.k.A(this);
        boolean z10 = (view == null || view.equals(z1VarA) || !r.a(viewC, view)) ? false : true;
        boolean z11 = (view2 == null || view2.equals(z1VarA) || !r.a(viewC, view2)) ? false : true;
        if (z10 && z11) {
            this.f37398p = view2;
            return;
        }
        if (z11) {
            this.f37398p = view2;
            z0 z0VarHc = hc();
            if (z0VarHc.K6().c()) {
                return;
            }
            b1.l(z0VarHc);
            return;
        }
        if (!z10) {
            this.f37398p = null;
            return;
        }
        this.f37398p = null;
        if (hc().K6().a()) {
            androidx.compose.ui.focus.h.f32076b.getClass();
            yVarY.s(false, true, false, androidx.compose.ui.focus.h.c());
        }
    }

    @Override // androidx.compose.ui.focus.g0
    public void u9(@qd.l c0 c0Var) {
        c0Var.M(false);
        c0Var.X(this.f37400r);
        c0Var.c0(this.f37401s);
    }
}