package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DelegatingFontLoaderForDeprecatedUsage.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/font/q;", "Landroidx/compose/ui/text/font/d1;", "Landroidx/compose/ui/text/font/x$b;", "loader", "Landroid/content/Context;", "context", "<init>", "(Landroidx/compose/ui/text/font/x$b;Landroid/content/Context;)V", "Landroidx/compose/ui/text/font/x;", "font", "", "c", "(Landroidx/compose/ui/text/font/x;)Ljava/lang/Object;", "b", "(Landroidx/compose/ui/text/font/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/text/font/x$b;", "d", "()Landroidx/compose/ui/text/font/x$b;", "Landroid/content/Context;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q implements d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36503d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x.b f36504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Context f36505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f36506c = new Object();

    public q(@qd.l x.b bVar, @qd.l Context context) {
        this.f36504a = bVar;
        this.f36505b = context;
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.l
    public Object a() {
        return this.f36506c;
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.m
    public Object b(@qd.l x xVar, @qd.l Continuation<Object> continuation) {
        if (!(xVar instanceof d)) {
            return this.f36504a.a(xVar);
        }
        d dVar = (d) xVar;
        dVar.a().b(this.f36505b, dVar, continuation);
        throw null;
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.m
    public Object c(@qd.l x xVar) {
        if (!(xVar instanceof d)) {
            return this.f36504a.a(xVar);
        }
        d dVar = (d) xVar;
        return dVar.a().a(this.f36505b, dVar);
    }

    @qd.l
    public final x.b d() {
        return this.f36504a;
    }
}