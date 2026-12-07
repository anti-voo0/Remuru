package androidx.compose.foundation.text;

import android.view.InputDevice;
import android.view.KeyEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextFieldFocusModifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/s5;", "state", "Landroidx/compose/ui/focus/s;", "focusManager", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/s;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/key/c;", "", "keyCode", "", "c", "(Landroid/view/KeyEvent;I)Z", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a7 {

    /* JADX INFO: compiled from: TextFieldFocusModifier.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.s f13116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s5 f13117b;

        a(androidx.compose.ui.focus.s sVar, s5 s5Var) {
            this.f13116a = sVar;
            this.f13117b = s5Var;
        }

        public final Boolean d(KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zC = false;
            if (device != null && device.supportsSource(androidx.core.view.h0.f43952j) && (!device.isVirtual() || keyEvent.getSource() == 33554433)) {
                int iB = androidx.compose.ui.input.key.e.b(keyEvent);
                androidx.compose.ui.input.key.d.f33718b.getClass();
                if (iB == androidx.compose.ui.input.key.d.f33721e && keyEvent.getSource() != 257) {
                    if (a7.c(keyEvent, 19)) {
                        androidx.compose.ui.focus.s sVar = this.f13116a;
                        androidx.compose.ui.focus.h.f32076b.getClass();
                        zC = sVar.c(androidx.compose.ui.focus.h.f32081g);
                    } else if (a7.c(keyEvent, 20)) {
                        androidx.compose.ui.focus.s sVar2 = this.f13116a;
                        androidx.compose.ui.focus.h.f32076b.getClass();
                        zC = sVar2.c(androidx.compose.ui.focus.h.f32082h);
                    } else if (a7.c(keyEvent, 21)) {
                        androidx.compose.ui.focus.s sVar3 = this.f13116a;
                        androidx.compose.ui.focus.h.f32076b.getClass();
                        zC = sVar3.c(androidx.compose.ui.focus.h.f32079e);
                    } else if (a7.c(keyEvent, 22)) {
                        androidx.compose.ui.focus.s sVar4 = this.f13116a;
                        androidx.compose.ui.focus.h.f32076b.getClass();
                        zC = sVar4.c(androidx.compose.ui.focus.h.f32080f);
                    } else if (a7.c(keyEvent, 23)) {
                        androidx.compose.ui.platform.v4 v4VarL = this.f13117b.l();
                        if (v4VarL != null) {
                            v4VarL.a();
                        }
                        zC = true;
                    }
                }
            }
            return Boolean.valueOf(zC);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l s5 s5Var, @qd.l androidx.compose.ui.focus.s sVar) {
        return androidx.compose.ui.input.key.g.b(g0Var, new a(sVar, s5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(KeyEvent keyEvent, int i10) {
        return ((int) (androidx.compose.ui.input.key.e.a(keyEvent) >> 32)) == i10;
    }
}