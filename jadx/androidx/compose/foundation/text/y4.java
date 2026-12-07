package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: InlineTextContent.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR(\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/y4;", "", "Landroidx/compose/ui/text/w0;", "placeholder", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/q;", "children", "<init>", "(Landroidx/compose/ui/text/w0;Lkotlin/jvm/functions/Function3;)V", "a", "Landroidx/compose/ui/text/w0;", "b", "()Landroidx/compose/ui/text/w0;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16039c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.w0 f16040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function3<String, androidx.compose.runtime.h0, Integer, Unit> f16041b;

    /* JADX WARN: Multi-variable type inference failed */
    public y4(@qd.l androidx.compose.ui.text.w0 w0Var, @qd.l Function3<? super String, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f16040a = w0Var;
        this.f16041b = function3;
    }

    @qd.l
    public final Function3<String, androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f16041b;
    }

    @qd.l
    public final androidx.compose.ui.text.w0 b() {
        return this.f16040a;
    }
}