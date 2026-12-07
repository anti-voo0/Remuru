package androidx.compose.ui.node;

import android.view.KeyEvent;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: RootForTest.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u001fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00198&X§\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/i2;", "", "Landroidx/compose/ui/input/key/c;", "keyEvent", "", "L", "(Landroid/view/KeyEvent;)Z", "Ls0/c;", "indirectPointerEvent", "O", "(Ls0/c;)Z", "enable", "", "A0", "(Z)V", "", "intervalMillis", "K", "(J)V", "x", "()V", "Landroidx/compose/ui/node/i2$a;", "handler", "H0", "(Landroidx/compose/ui/node/i2$a;)V", "Landroidx/compose/ui/text/input/a1;", "h", "()Landroidx/compose/ui/text/input/a1;", "j0", "textInputService", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/semantics/d0;", "b", "()Landroidx/compose/ui/semantics/d0;", "semanticsOwner", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface i2 {

    /* JADX INFO: compiled from: RootForTest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/i2$a;", "", "", "t", "", "a", "(Ljava/lang/Throwable;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void a(@qd.l Throwable th);
    }

    @Deprecated(message = "Use PlatformTextInputModifierNode instead.")
    static /* synthetic */ void j0() {
    }

    default void A0(boolean z10) {
    }

    default void H0(@qd.m a aVar) {
    }

    default void K(long j10) {
    }

    boolean L(@qd.l KeyEvent keyEvent);

    @androidx.compose.ui.r
    default boolean O(@qd.l s0.c cVar) {
        return false;
    }

    @qd.l
    androidx.compose.ui.unit.e a();

    @qd.l
    androidx.compose.ui.semantics.d0 b();

    @qd.l
    androidx.compose.ui.text.input.a1 h();

    default void x() {
    }
}