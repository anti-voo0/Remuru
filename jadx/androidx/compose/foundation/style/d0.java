package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StyleState.kt */
/* JADX INFO: loaded from: classes.dex */
@c
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0017\u0018\u0000 \u0018*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00028\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/style/d0;", "T", "", "defaultValue", "<init>", "(Ljava/lang/Object;)V", "Landroidx/compose/foundation/interaction/g;", "interaction", "Landroidx/compose/foundation/style/e;", "styleState", "", "h", "(Landroidx/compose/foundation/interaction/g;Landroidx/compose/foundation/style/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "state", "g", "(Landroidx/compose/foundation/style/e;)Ljava/lang/Object;", "value", "k", "(Ljava/lang/Object;Landroidx/compose/foundation/style/e;)V", "a", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public class d0<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12875c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f12881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f12874b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final d0<Boolean> f12876d = new androidx.compose.foundation.style.a(1, false, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final d0<Boolean> f12877e = new androidx.compose.foundation.style.a(2, false, 2, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final d0<Boolean> f12878f = new androidx.compose.foundation.style.a(4, false, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final d0<Boolean> f12879g = new androidx.compose.foundation.style.a(8, false, 2, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final d0<Boolean> f12880h = new androidx.compose.foundation.style.a(16, true);

    /* JADX INFO: compiled from: StyleState.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/style/d0$a;", "", "<init>", "()V", "Landroidx/compose/foundation/style/d0;", "", "Pressed", "Landroidx/compose/foundation/style/d0;", "d", "()Landroidx/compose/foundation/style/d0;", "Hovered", "c", "Focused", "b", "Selected", "e", "Enabled", "a", "Lx0/a;", "f", "Toggle", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final d0<Boolean> a() {
            return d0.f12880h;
        }

        @qd.l
        public final d0<Boolean> b() {
            return d0.f12878f;
        }

        @qd.l
        public final d0<Boolean> c() {
            return d0.f12877e;
        }

        @qd.l
        public final d0<Boolean> d() {
            return d0.f12876d;
        }

        @qd.l
        public final d0<Boolean> e() {
            return d0.f12879g;
        }

        @qd.l
        public final d0<x0.a> f() {
            return g.f12896i;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public d0(T t10) {
        this.f12881a = t10;
    }

    public final T f() {
        return this.f12881a;
    }

    public T g(@qd.l e eVar) {
        return (T) eVar.l(this);
    }

    @qd.m
    protected Object h(@qd.l androidx.compose.foundation.interaction.g gVar, @qd.l e eVar, @qd.l Continuation<? super Unit> continuation) {
        return Unit.f107790a;
    }

    @qd.m
    public final Object j(@qd.l androidx.compose.foundation.interaction.g gVar, @qd.l e eVar, @qd.l Continuation<? super Unit> continuation) {
        Object objH = h(gVar, eVar, continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    public void k(T t10, @qd.l e eVar) {
        eVar.r(this, t10);
    }
}