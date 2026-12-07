package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldKeyEventHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/input/internal/q;", "", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/b5;", "", "handler", "b", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.foundation.text.b5, Unit> f14160a;

    private /* synthetic */ q(Function1 function1) {
        this.f14160a = function1;
    }

    public static final /* synthetic */ q a(Function1 function1) {
        return new q(function1);
    }

    @qd.l
    public static Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> b(@qd.l Function1<? super androidx.compose.foundation.text.b5, Unit> function1) {
        return function1;
    }

    public static boolean c(Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1, Object obj) {
        return (obj instanceof q) && Intrinsics.g(function1, ((q) obj).f14160a);
    }

    public static final boolean d(Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1, Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function12) {
        return Intrinsics.g(function1, function12);
    }

    public static int f(Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1) {
        return function1.hashCode();
    }

    public static String g(Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1) {
        return "ClipboardKeyCommandsHandler(handler=" + function1 + ')';
    }

    @qd.l
    public final Function1<androidx.compose.foundation.text.b5, Unit> e() {
        return this.f14160a;
    }

    public boolean equals(Object obj) {
        return c(this.f14160a, obj);
    }

    public final /* synthetic */ Function1 h() {
        return this.f14160a;
    }

    public int hashCode() {
        return this.f14160a.hashCode();
    }

    public String toString() {
        return g(this.f14160a);
    }
}