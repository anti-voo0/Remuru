package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0014\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/layout/y3;", "Landroidx/compose/ui/layout/x3;", "", "name", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/layout/t2$a;", "scope", "Landroidx/compose/ui/layout/v3;", "c", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/v3;", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "d", "Landroidx/compose/ui/layout/x2;", "Landroidx/compose/ui/layout/x2;", "a", "()Landroidx/compose/ui/layout/x2;", "current", "maximum", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y3 implements x3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f34429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x2 f34430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final x2 f34431d;

    public y3(@qd.l String str) {
        this.f34429b = str;
        this.f34430c = new y2(str);
        this.f34431d = new y2(androidx.camera.core.k.a(str, " maximum"));
    }

    @Override // androidx.compose.ui.layout.x3
    @qd.l
    public x2 a() {
        return this.f34430c;
    }

    @Override // androidx.compose.ui.layout.x3
    @qd.l
    public x2 b() {
        return this.f34431d;
    }

    @Override // androidx.compose.ui.layout.x3
    @qd.l
    public v3 c(@qd.l t2.a aVar) {
        return a4.c(aVar, this);
    }

    @qd.l
    public final String d() {
        return this.f34429b;
    }

    @qd.l
    public String toString() {
        return this.f34429b;
    }
}