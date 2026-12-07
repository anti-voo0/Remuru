package androidx.compose.ui.focus;

import androidx.compose.ui.focus.f0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 A2\u00020\u0001:\u0001ARB\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028V@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tRB\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028V@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR\u001c\u0010\u0016\u001a\u00020\u00118&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010\"\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR$\u0010%\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR$\u0010(\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR$\u0010+\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR$\u0010.\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR$\u00101\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bRF\u00107\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002¢\u0006\u0002\b42\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002¢\u0006\u0002\b48V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tRF\u0010:\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002¢\u0006\u0002\b42\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0002¢\u0006\u0002\b48V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR$\u0010@\u001a\u00020;2\u0006\u0010\u0017\u001a\u00020;8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006BÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/c0;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/h;", "Landroidx/compose/ui/focus/k0;", "value", "U", "()Lkotlin/jvm/functions/Function1;", "e0", "(Lkotlin/jvm/functions/Function1;)V", "R", "()V", "enter", "J", "T", "d0", "exit", "", "Z", "()Z", "M", "(Z)V", "canFocus", "_", "F", "()Landroidx/compose/ui/focus/k0;", "f0", "(Landroidx/compose/ui/focus/k0;)V", "next", "Q", "S", "previous", "I", "K", "up", "L", "N", "down", "H", "W", "left", "G", "Y", "right", "B", "P", "start", "E", "V", "end", "Landroidx/compose/ui/focus/i;", "", "Lkotlin/ExtensionFunctionType;", "a0", "X", "onEnter", "b0", "c0", "onExit", "Lo0/j;", "h", "()Lo0/j;", "O", "(Lo0/j;)V", "focusRect", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f32031a = a.f32032a;

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/focus/c0$a;", "", "<init>", "()V", "Lo0/j;", "b", "Lo0/j;", "a", "()Lo0/j;", "UnsetFocusRect", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32032a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final o0.j f32033b = new o0.j(Float.NaN, Float.NaN, Float.NaN, Float.NaN);

        private a() {
        }

        @qd.l
        public final o0.j a() {
            return f32033b;
        }
    }

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/h;", "it", "Landroidx/compose/ui/focus/k0;", "d", "(I)Landroidx/compose/ui/focus/k0;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<h, k0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f32034b = new b(1);

        b() {
            super(1);
        }

        public final k0 d(int i10) {
            k0.f32096b.getClass();
            return k0.f32098d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ k0 invoke(h hVar) {
            return d(hVar.o());
        }
    }

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/h;", "it", "Landroidx/compose/ui/focus/k0;", "d", "(I)Landroidx/compose/ui/focus/k0;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<h, k0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f32035b = new c(1);

        c() {
            super(1);
        }

        public final k0 d(int i10) {
            k0.f32096b.getClass();
            return k0.f32098d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ k0 invoke(h hVar) {
            return d(hVar.o());
        }
    }

    /* JADX INFO: compiled from: FocusProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/focus/i;", "", "d", "(Landroidx/compose/ui/focus/i;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<i, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f32036b = new d(1);

        d() {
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
    static final class e extends Lambda implements Function1<i, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f32037b = new e(1);

        e() {
            super(1);
        }

        public final void d(i iVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(i iVar) {
            return Unit.f107790a;
        }
    }

    @androidx.compose.ui.q
    static /* synthetic */ void R() {
    }

    @androidx.compose.ui.q
    static /* synthetic */ void d0() {
    }

    @qd.l
    default k0 B() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.l
    default k0 E() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.l
    default k0 F() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.l
    default k0 G() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.l
    default k0 H() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.l
    default k0 I() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    @qd.l
    default Function1<h, k0> J() {
        return c.f32035b;
    }

    default void K(@qd.l k0 k0Var) {
    }

    @qd.l
    default k0 L() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    void M(boolean z10);

    default void N(@qd.l k0 k0Var) {
    }

    default void O(@qd.l o0.j jVar) {
    }

    default void P(@qd.l k0 k0Var) {
    }

    @qd.l
    default k0 Q() {
        k0.f32096b.getClass();
        return k0.f32098d;
    }

    default void S(@qd.l k0 k0Var) {
    }

    @Deprecated(message = "Use onExit instead", replaceWith = @ReplaceWith(expression = "onExit", imports = {}))
    default void T(@qd.l Function1<? super h, k0> function1) {
        c0(new f0.b(function1));
    }

    @qd.l
    default Function1<h, k0> U() {
        return b.f32034b;
    }

    default void V(@qd.l k0 k0Var) {
    }

    default void W(@qd.l k0 k0Var) {
    }

    default void X(@qd.l Function1<? super i, Unit> function1) {
    }

    default void Y(@qd.l k0 k0Var) {
    }

    boolean Z();

    @qd.l
    default Function1<i, Unit> a0() {
        return d.f32036b;
    }

    @qd.l
    default Function1<i, Unit> b0() {
        return e.f32037b;
    }

    default void c0(@qd.l Function1<? super i, Unit> function1) {
    }

    @Deprecated(message = "Use onEnter instead", replaceWith = @ReplaceWith(expression = "onEnter", imports = {}))
    default void e0(@qd.l Function1<? super h, k0> function1) {
        X(new f0.b(function1));
    }

    default void f0(@qd.l k0 k0Var) {
    }

    @qd.l
    default o0.j h() {
        return f32031a.a();
    }
}