package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\"\b\u0000\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bR3\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/draw/r;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/c;", "", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31975b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> f31976a;

    public r(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1) {
        this.f31976a = function1;
    }

    @qd.l
    public final Function1<androidx.compose.ui.graphics.drawscope.c, Unit> a() {
        return this.f31976a;
    }

    public final void b(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1) {
        this.f31976a = function1;
    }
}