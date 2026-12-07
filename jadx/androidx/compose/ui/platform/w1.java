package androidx.compose.ui.platform;

import androidx.compose.runtime.saveable.w;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DisposableSaveableStateRegistry.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0003H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00180\u0017H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/w1;", "Landroidx/compose/runtime/saveable/w;", "saveableStateRegistry", "Lkotlin/Function0;", "", "onDispose", "<init>", "(Landroidx/compose/runtime/saveable/w;Lkotlin/jvm/functions/Function0;)V", "d", "()V", "", "key", "", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "valueProvider", "Landroidx/compose/runtime/saveable/w$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "", "", "c", "()Ljava/util/Map;", "Lkotlin/jvm/functions/Function0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class w1 implements androidx.compose.runtime.saveable.w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35742c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ androidx.compose.runtime.saveable.w f35743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f35744b;

    public w1(@qd.l androidx.compose.runtime.saveable.w wVar, @qd.l Function0<Unit> function0) {
        this.f35743a = wVar;
        this.f35744b = function0;
    }

    @Override // androidx.compose.runtime.saveable.w
    public boolean a(@qd.l Object obj) {
        return this.f35743a.a(obj);
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    public w.a b(@qd.l String str, @qd.l Function0<? extends Object> function0) {
        return this.f35743a.b(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.l
    public Map<String, List<Object>> c() {
        return this.f35743a.c();
    }

    public final void d() {
        this.f35744b.invoke();
    }

    @Override // androidx.compose.runtime.saveable.w
    @qd.m
    public Object f(@qd.l String str) {
        return this.f35743a.f(str);
    }
}