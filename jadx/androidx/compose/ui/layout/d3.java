package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Ruler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B*\b\u0004\u0012\u001f\u0010\u0006\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH ¢\u0006\u0004\b\r\u0010\u000eR3\u0010\u0006\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/layout/d3;", "", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "calculate", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "coordinate", "Landroidx/compose/ui/layout/j0;", "sourceCoordinates", "targetCoordinates", "a", "(FLandroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)F", "Lkotlin/jvm/functions/Function2;", "b", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/ui/layout/v;", "Landroidx/compose/ui/layout/u3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class d3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34089b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function2<t2.a, Float, Float> f34090a;

    public /* synthetic */ d3(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    public abstract float a(float f10, @qd.l j0 j0Var, @qd.l j0 j0Var2);

    @qd.m
    public final Function2<t2.a, Float, Float> b() {
        return this.f34090a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d3(Function2<? super t2.a, ? super Float, Float> function2) {
        this.f34090a = function2;
    }
}