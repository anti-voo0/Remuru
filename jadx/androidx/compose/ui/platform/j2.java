package androidx.compose.ui.platform;

import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InspectableValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.WARNING, message = "This API will create more invalidations of your modifier than necessary, so it's use is discouraged. Implementing the inspectableProperties method on ModifierNodeElement is the recommended zero-cost alternative to exposing properties on a Modifier to tooling.")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00060\nR\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/j2;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/platform/o2;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/platform/j2$a;", "d", "Landroidx/compose/ui/platform/j2$a;", "()Landroidx/compose/ui/platform/j2$a;", "end", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class j2 extends o2 implements g0.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35376e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a f35377d;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/j2$a;", "Landroidx/compose/ui/g0$c;", "<init>", "(Landroidx/compose/ui/platform/j2;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements g0.c {
        public a() {
        }
    }

    public j2(@qd.l Function1<? super n2, Unit> function1) {
        super(function1);
        this.f35377d = new a();
    }

    @qd.l
    public final a d() {
        return this.f35377d;
    }
}