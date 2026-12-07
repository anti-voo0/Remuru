package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H¦\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH @¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\t8 X \u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0001\u0001#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/style/c0;", "", "<init>", "()V", "T", "Landroidx/compose/foundation/style/d0;", "key", "a", "(Landroidx/compose/foundation/style/d0;)Ljava/lang/Object;", "Landroidx/compose/foundation/interaction/h;", "interactions", "", "j", "(Landroidx/compose/foundation/interaction/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e", "()Z", "isEnabled", "f", "isFocused", "g", "isHovered", "h", "isPressed", "i", "isSelected", "d", "isChecked", "Lx0/a;", "c", "()Lx0/a;", "triStateToggle", "b", "()Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/foundation/style/e;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f12872a = 0;

    public /* synthetic */ c0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract <T> T a(@qd.l d0<T> d0Var);

    @qd.m
    public abstract androidx.compose.foundation.interaction.h b();

    @qd.l
    public abstract x0.a c();

    public abstract boolean d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract boolean i();

    @qd.m
    public abstract Object j(@qd.l androidx.compose.foundation.interaction.h hVar, @qd.l Continuation<? super Unit> continuation);

    private c0() {
    }
}