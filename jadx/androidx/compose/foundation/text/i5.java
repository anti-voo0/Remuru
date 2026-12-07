package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyboardActionRunner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/i5;", "Landroidx/compose/foundation/text/j5;", "Landroidx/compose/ui/platform/v4;", "keyboardController", "<init>", "(Landroidx/compose/ui/platform/v4;)V", "Landroidx/compose/ui/text/input/t;", "imeAction", "", "b", "(I)Z", "e", "", "a", "(I)V", "Landroidx/compose/ui/platform/v4;", "Landroidx/compose/foundation/text/k5;", "Landroidx/compose/foundation/text/k5;", "d", "()Landroidx/compose/foundation/text/k5;", "g", "(Landroidx/compose/foundation/text/k5;)V", "keyboardActions", "Landroidx/compose/ui/focus/s;", "c", "Landroidx/compose/ui/focus/s;", "()Landroidx/compose/ui/focus/s;", "f", "(Landroidx/compose/ui/focus/s;)V", "focusManager", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class i5 implements j5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13719d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.platform.v4 f13720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k5 f13721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.focus.s f13722c;

    public i5(@qd.m androidx.compose.ui.platform.v4 v4Var) {
        this.f13720a = v4Var;
    }

    private final boolean b(int i10) {
        androidx.compose.ui.platform.v4 v4Var;
        t.a aVar = androidx.compose.ui.text.input.t.f36758b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.input.t.f36766j) {
            androidx.compose.ui.focus.s sVarC = c();
            androidx.compose.ui.focus.h.f32076b.getClass();
            sVarC.c(androidx.compose.ui.focus.h.f32077c);
            return true;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.input.t.f36765i) {
            androidx.compose.ui.focus.s sVarC2 = c();
            androidx.compose.ui.focus.h.f32076b.getClass();
            sVarC2.c(androidx.compose.ui.focus.h.f32078d);
            return true;
        }
        aVar.getClass();
        if (i10 != androidx.compose.ui.text.input.t.f36767k || (v4Var = this.f13720a) == null) {
            return false;
        }
        v4Var.c();
        return true;
    }

    @Override // androidx.compose.foundation.text.j5
    public void a(int i10) {
        b(i10);
    }

    @qd.l
    public final androidx.compose.ui.focus.s c() {
        androidx.compose.ui.focus.s sVar = this.f13722c;
        if (sVar != null) {
            return sVar;
        }
        Intrinsics.S("focusManager");
        throw null;
    }

    @qd.l
    public final k5 d() {
        k5 k5Var = this.f13721b;
        if (k5Var != null) {
            return k5Var;
        }
        Intrinsics.S("keyboardActions");
        throw null;
    }

    public final boolean e(int i10) {
        Function1<j5, Unit> function1G;
        t.a aVar = androidx.compose.ui.text.input.t.f36758b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.input.t.f36767k) {
            function1G = d().b();
        } else {
            aVar.getClass();
            if (i10 == androidx.compose.ui.text.input.t.f36762f) {
                function1G = d().c();
            } else {
                aVar.getClass();
                if (i10 == androidx.compose.ui.text.input.t.f36766j) {
                    function1G = d().d();
                } else {
                    aVar.getClass();
                    if (i10 == androidx.compose.ui.text.input.t.f36765i) {
                        function1G = d().e();
                    } else {
                        aVar.getClass();
                        if (i10 == androidx.compose.ui.text.input.t.f36763g) {
                            function1G = d().f();
                        } else {
                            aVar.getClass();
                            if (i10 == androidx.compose.ui.text.input.t.f36764h) {
                                function1G = d().g();
                            } else {
                                aVar.getClass();
                                if (i10 != androidx.compose.ui.text.input.t.f36760d) {
                                    aVar.getClass();
                                    if (i10 != androidx.compose.ui.text.input.t.f36761e) {
                                        throw new IllegalStateException("invalid ImeAction");
                                    }
                                }
                                function1G = null;
                            }
                        }
                    }
                }
            }
        }
        if (function1G == null) {
            return b(i10);
        }
        function1G.invoke(this);
        return true;
    }

    public final void f(@qd.l androidx.compose.ui.focus.s sVar) {
        this.f13722c = sVar;
    }

    public final void g(@qd.l k5 k5Var) {
        this.f13721b = k5Var;
    }
}