package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.n2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FocusOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H&¢\u0006\u0004\b\u001e\u0010\u0016J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H&¢\u0006\u0004\b#\u0010\"J'\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&H&¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u000200H&¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0014H&¢\u0006\u0004\b3\u0010\u0016J\u000f\u00104\u001a\u00020\u0014H&¢\u0006\u0004\b4\u0010\u0016J\u0017\u00106\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u000bH&¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00142\u0006\u00105\u001a\u000208H&¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0014H&¢\u0006\u0004\b;\u0010\u0016R\u0014\u0010?\u001a\u00020<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020A0@8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001e\u0010L\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u00107R\u001c\u0010P\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u0010\"\"\u0004\bN\u0010Oø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006QÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/y;", "Landroidx/compose/ui/focus/s;", "Landroidx/compose/ui/focus/h;", "focusDirection", "Lo0/j;", "previouslyFocusedRect", "", "d", "(Landroidx/compose/ui/focus/h;Lo0/j;)Z", "focusedRect", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/z0;", "onFound", "F", "(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "wrapAroundForOneDimensionalFocus", "x", "(IZ)Z", "D", "(ILo0/j;)Z", "", "E", "()V", "force", "refreshFocusEvents", "clearOwnerFocus", "s", "(ZZZI)Z", "u", "(I)Z", "g", "h", "()Lo0/j;", "t", "()Z", "A", "Landroidx/compose/ui/input/key/c;", "keyEvent", "Lkotlin/Function0;", "onFocusedItem", "z", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "l", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/input/rotary/e;", "event", "p", "(Landroidx/compose/ui/input/rotary/e;Lkotlin/jvm/functions/Function0;)Z", "Ls0/c;", "C", "(Ls0/c;)Z", "q", "f", "node", "y", "(Landroidx/compose/ui/focus/z0;)V", "Landroidx/compose/ui/focus/m;", "w", "(Landroidx/compose/ui/focus/m;)V", "o", "Landroidx/compose/ui/g0;", "b", "()Landroidx/compose/ui/g0;", "modifier", "Landroidx/collection/n2;", "Landroidx/compose/ui/focus/r;", "i", "()Landroidx/collection/n2;", "listeners", "Landroidx/compose/ui/focus/v0;", "B", "()Landroidx/compose/ui/focus/v0;", "rootState", "m", "()Landroidx/compose/ui/focus/z0;", "v", "activeFocusTargetNode", "r", "j", "(Z)V", "isFocusCaptured", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface y extends s {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: FocusOwner.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    public static final class a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f32134b = new a(0);

        a() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: FocusOwner.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f32135b = new b(0);

        b() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean k(y yVar, KeyEvent keyEvent, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i10 & 2) != 0) {
            function0 = a.f32134b;
        }
        return yVar.z(keyEvent, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean n(y yVar, androidx.compose.ui.input.rotary.e eVar, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchRotaryEvent");
        }
        if ((i10 & 2) != 0) {
            function0 = b.f32135b;
        }
        return yVar.p(eVar, function0);
    }

    boolean A();

    @qd.l
    v0 B();

    boolean C(@qd.l s0.c cVar);

    boolean D(int i10, @qd.m o0.j jVar);

    void E();

    @qd.m
    Boolean F(int i10, @qd.m o0.j jVar, @qd.l Function1<? super z0, Boolean> function1);

    @qd.l
    androidx.compose.ui.g0 b();

    boolean d(@qd.m h hVar, @qd.m o0.j jVar);

    void f();

    void g();

    @qd.m
    o0.j h();

    @qd.l
    n2<r> i();

    void j(boolean z10);

    boolean l(@qd.l KeyEvent keyEvent);

    @qd.m
    z0 m();

    void o();

    boolean p(@qd.l androidx.compose.ui.input.rotary.e eVar, @qd.l Function0<Boolean> function0);

    void q();

    boolean r();

    boolean s(boolean z10, boolean z11, boolean z12, int i10);

    boolean t();

    boolean u(int i10);

    void v(@qd.m z0 z0Var);

    void w(@qd.l m mVar);

    boolean x(int i10, boolean z10);

    void y(@qd.l z0 z0Var);

    boolean z(@qd.l KeyEvent keyEvent, @qd.l Function0<Boolean> function0);
}