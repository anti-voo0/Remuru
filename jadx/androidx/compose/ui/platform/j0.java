package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AndroidTextToolbar.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jg\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/ui/platform/j0;", "Landroidx/compose/ui/platform/b5;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lo0/j;", "rect", "Lkotlin/Function0;", "", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "onAutofillRequested", "d", "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "b", "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "a", "Landroid/view/View;", "Landroid/view/ActionMode;", "Landroid/view/ActionMode;", "actionMode", "Lv0/d;", "Lv0/d;", "textActionModeCallback", "Landroidx/compose/ui/platform/d5;", "value", "Landroidx/compose/ui/platform/d5;", "getStatus", "()Landroidx/compose/ui/platform/d5;", "status", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j0 implements b5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35370e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f35371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private ActionMode f35372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final v0.d f35373c = new v0.d(new a(), null, null, null, null, null, null, 126, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private d5 f35374d = d5.Hidden;

    /* JADX INFO: compiled from: AndroidTextToolbar.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            j0.this.f35372b = null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public j0(@qd.l View view) {
        this.f35371a = view;
    }

    @Override // androidx.compose.ui.platform.b5
    public void b(@qd.l o0.j jVar, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, @qd.m Function0<Unit> function03, @qd.m Function0<Unit> function04) {
        d(jVar, function0, function02, function03, function04, null);
    }

    @Override // androidx.compose.ui.platform.b5
    public void c() {
        this.f35374d = d5.Hidden;
        ActionMode actionMode = this.f35372b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f35372b = null;
    }

    @Override // androidx.compose.ui.platform.b5
    public void d(@qd.l o0.j jVar, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, @qd.m Function0<Unit> function03, @qd.m Function0<Unit> function04, @qd.m Function0<Unit> function05) {
        this.f35373c.s(jVar);
        this.f35373c.o(function0);
        this.f35373c.p(function03);
        this.f35373c.q(function02);
        this.f35373c.r(function04);
        this.f35373c.n(function05);
        ActionMode actionMode = this.f35372b;
        if (actionMode != null) {
            if (actionMode != null) {
                actionMode.invalidate();
            }
        } else {
            this.f35374d = d5.Shown;
            c5 c5Var = c5.f35206a;
            View view = this.f35371a;
            v0.a aVar = new v0.a(this.f35373c);
            c5Var.getClass();
            this.f35372b = view.startActionMode(aVar, 1);
        }
    }

    @Override // androidx.compose.ui.platform.b5
    @qd.l
    public d5 getStatus() {
        return this.f35374d;
    }
}