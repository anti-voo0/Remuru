package androidx.compose.ui.draw;

import kotlin.Metadata;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/draw/w;", "Landroidx/compose/ui/draw/h;", "<init>", "()V", "Lo0/n;", "b", "J", "e", "()J", "size", "Landroidx/compose/ui/unit/x;", "c", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "d", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "density", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class w implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final w f31980a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f31981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.unit.x f31982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.unit.e f31983d;

    static {
        o0.n.f114514b.getClass();
        f31981b = o0.n.f114516d;
        f31982c = androidx.compose.ui.unit.x.Ltr;
        f31983d = androidx.compose.ui.unit.g.a(1.0f, 1.0f);
    }

    private w() {
    }

    @Override // androidx.compose.ui.draw.h
    @qd.l
    public androidx.compose.ui.unit.e a() {
        return f31983d;
    }

    @Override // androidx.compose.ui.draw.h
    public long e() {
        return f31981b;
    }

    @Override // androidx.compose.ui.draw.h
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return f31982c;
    }
}