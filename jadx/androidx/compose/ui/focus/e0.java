package androidx.compose.ui.focus;

import androidx.compose.ui.focus.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0012\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001a\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\"\u0010\u001e\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\"\u0010\"\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R\"\u0010&\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u0011R\"\u0010*\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011R\"\u0010.\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\r\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u0011R3\u00109\u001a\u0013\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/¢\u0006\u0002\b28\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R3\u0010=\u001a\u0013\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/¢\u0006\u0002\b28\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b:\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R\"\u0010D\u001a\u00020>8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b#\u0010A\"\u0004\bB\u0010C¨\u0006E"}, d2 = {"Landroidx/compose/ui/focus/e0;", "Landroidx/compose/ui/focus/c0;", "<init>", "()V", "", "b", "Z", "()Z", "M", "(Z)V", "canFocus", "Landroidx/compose/ui/focus/k0;", "c", "Landroidx/compose/ui/focus/k0;", "F", "()Landroidx/compose/ui/focus/k0;", "f0", "(Landroidx/compose/ui/focus/k0;)V", "next", "d", "Q", "S", "previous", "e", "I", "K", "up", "f", "L", "N", "down", "g", "H", "W", "left", "h", "G", "Y", "right", "i", "B", "P", "start", "j", "E", "V", "end", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/i;", "", "Lkotlin/ExtensionFunctionType;", "k", "Lkotlin/jvm/functions/Function1;", "a0", "()Lkotlin/jvm/functions/Function1;", "X", "(Lkotlin/jvm/functions/Function1;)V", "onEnter", "l", "b0", "c0", "onExit", "Lo0/j;", "m", "Lo0/j;", "()Lo0/j;", "O", "(Lo0/j;)V", "focusRect", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class e0 implements c0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f32047n = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f32048b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private k0 f32049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private k0 f32050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private k0 f32051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private k0 f32052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private k0 f32053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private k0 f32054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private k0 f32055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private k0 f32056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private Function1<? super i, Unit> f32057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private Function1<? super i, Unit> f32058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private o0.j f32059m;

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<i, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f32060b = new a(1);

        a() {
            super(1);
        }

        public final void d(i iVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i iVar) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<i, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f32061b = new b(1);

        b() {
            super(1);
        }

        public final void d(i iVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i iVar) {
            return Unit.f107790a;
        }
    }

    public e0() {
        k0.a aVar = k0.f32096b;
        aVar.getClass();
        this.f32049c = k0.f32098d;
        aVar.getClass();
        this.f32050d = k0.f32098d;
        aVar.getClass();
        this.f32051e = k0.f32098d;
        aVar.getClass();
        this.f32052f = k0.f32098d;
        aVar.getClass();
        this.f32053g = k0.f32098d;
        aVar.getClass();
        this.f32054h = k0.f32098d;
        aVar.getClass();
        this.f32055i = k0.f32098d;
        aVar.getClass();
        this.f32056j = k0.f32098d;
        this.f32057k = a.f32060b;
        this.f32058l = b.f32061b;
        this.f32059m = c0.f32031a.a();
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 B() {
        return this.f32055i;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 E() {
        return this.f32056j;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 F() {
        return this.f32049c;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 G() {
        return this.f32054h;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 H() {
        return this.f32053g;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 I() {
        return this.f32051e;
    }

    @Override // androidx.compose.ui.focus.c0
    public void K(@qd.l k0 k0Var) {
        this.f32051e = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 L() {
        return this.f32052f;
    }

    @Override // androidx.compose.ui.focus.c0
    public void M(boolean z10) {
        this.f32048b = z10;
    }

    @Override // androidx.compose.ui.focus.c0
    public void N(@qd.l k0 k0Var) {
        this.f32052f = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    public void O(@qd.l o0.j jVar) {
        this.f32059m = jVar;
    }

    @Override // androidx.compose.ui.focus.c0
    public void P(@qd.l k0 k0Var) {
        this.f32055i = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public k0 Q() {
        return this.f32050d;
    }

    @Override // androidx.compose.ui.focus.c0
    public void S(@qd.l k0 k0Var) {
        this.f32050d = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    public void V(@qd.l k0 k0Var) {
        this.f32056j = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    public void W(@qd.l k0 k0Var) {
        this.f32053g = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    public void X(@qd.l Function1<? super i, Unit> function1) {
        this.f32057k = function1;
    }

    @Override // androidx.compose.ui.focus.c0
    public void Y(@qd.l k0 k0Var) {
        this.f32054h = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    public boolean Z() {
        return this.f32048b;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public Function1<i, Unit> a0() {
        return this.f32057k;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public Function1<i, Unit> b0() {
        return this.f32058l;
    }

    @Override // androidx.compose.ui.focus.c0
    public void c0(@qd.l Function1<? super i, Unit> function1) {
        this.f32058l = function1;
    }

    @Override // androidx.compose.ui.focus.c0
    public void f0(@qd.l k0 k0Var) {
        this.f32049c = k0Var;
    }

    @Override // androidx.compose.ui.focus.c0
    @qd.l
    public o0.j h() {
        return this.f32059m;
    }
}