package androidx.compose.ui;

import androidx.compose.ui.g0;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.platform.o2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B>\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\b\t¢\u0006\u0002\b\u0006¢\u0006\u0004\b\u000b\u0010\fR-\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\b\t¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/m;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/platform/o2;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/q;", "factory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "d", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
class m extends o2 implements g0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function3<g0, androidx.compose.runtime.h0, Integer, g0> f34447d;

    /* JADX WARN: Multi-variable type inference failed */
    public m(@qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        super(function1);
        this.f34447d = function3;
    }

    @qd.l
    public final Function3<g0, androidx.compose.runtime.h0, Integer, g0> d() {
        return this.f34447d;
    }
}