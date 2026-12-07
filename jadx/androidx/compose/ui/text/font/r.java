package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DelegatingFontLoaderForDeprecatedUsage.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/r;", "Landroidx/compose/ui/text/font/d1;", "Landroidx/compose/ui/text/font/x$b;", "loader", "<init>", "(Landroidx/compose/ui/text/font/x$b;)V", "Landroidx/compose/ui/text/font/x;", "font", "", "c", "(Landroidx/compose/ui/text/font/x;)Ljava/lang/Object;", "b", "(Landroidx/compose/ui/text/font/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/text/font/x$b;", "d", "()Landroidx/compose/ui/text/font/x$b;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class r implements d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36513c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x.b f36514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object f36515b = new Object();

    public r(@qd.l x.b bVar) {
        this.f36514a = bVar;
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.l
    public Object a() {
        return this.f36515b;
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.m
    public Object b(@qd.l x xVar, @qd.l Continuation<Object> continuation) {
        return this.f36514a.a(xVar);
    }

    @Override // androidx.compose.ui.text.font.d1
    @qd.l
    public Object c(@qd.l x xVar) {
        return this.f36514a.a(xVar);
    }

    @qd.l
    public final x.b d() {
        return this.f36514a;
    }
}