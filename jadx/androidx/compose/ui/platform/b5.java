package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: TextToolbar.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Jq\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ_\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/b5;", "", "Lo0/j;", "rect", "Lkotlin/Function0;", "", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "onAutofillRequested", "d", "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "b", "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "Landroidx/compose/ui/platform/d5;", "getStatus", "()Landroidx/compose/ui/platform/d5;", "status", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b5 {

    /* JADX INFO: compiled from: TextToolbar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void a(@qd.l b5 b5Var, @qd.l o0.j jVar, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, @qd.m Function0<Unit> function03, @qd.m Function0<Unit> function04, @qd.m Function0<Unit> function05) {
            b5Var.b(jVar, function0, function02, function03, function04);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void a(b5 b5Var, o0.j jVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        if ((i10 & 4) != 0) {
            function02 = null;
        }
        if ((i10 & 8) != 0) {
            function03 = null;
        }
        if ((i10 & 16) != 0) {
            function04 = null;
        }
        b5Var.b(jVar, function0, function02, function03, function04);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void e(b5 b5Var, o0.j jVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        if ((i10 & 4) != 0) {
            function02 = null;
        }
        if ((i10 & 8) != 0) {
            function03 = null;
        }
        if ((i10 & 16) != 0) {
            function04 = null;
        }
        if ((i10 & 32) != 0) {
            function05 = null;
        }
        b5Var.d(jVar, function0, function02, function03, function04, function05);
    }

    static void f(b5 b5Var, o0.j jVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        b5Var.b(jVar, function0, function02, function03, function04);
    }

    void b(@qd.l o0.j jVar, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, @qd.m Function0<Unit> function03, @qd.m Function0<Unit> function04);

    void c();

    default void d(@qd.l o0.j jVar, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, @qd.m Function0<Unit> function03, @qd.m Function0<Unit> function04, @qd.m Function0<Unit> function05) {
        b(jVar, function0, function02, function03, function04);
    }

    @qd.l
    d5 getStatus();
}