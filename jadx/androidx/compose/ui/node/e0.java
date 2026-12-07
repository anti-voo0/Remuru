package androidx.compose.ui.node;

import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.s5;
import kotlin.Metadata;

/* JADX INFO: compiled from: NodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0016\u0010\u001b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001d\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/node/e0;", "", "<init>", "()V", "other", "", "b", "(Landroidx/compose/ui/node/e0;)V", "Landroidx/compose/ui/graphics/j3;", "scope", "a", "(Landroidx/compose/ui/graphics/j3;)V", "", "c", "(Landroidx/compose/ui/node/e0;)Z", "", "F", "scaleX", "scaleY", "translationX", "d", "translationY", "e", "rotationX", "f", "rotationY", "g", "rotationZ", "h", "cameraDistance", "Landroidx/compose/ui/graphics/s5;", "i", "J", "transformOrigin", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f34566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f34567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f34568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f34569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f34570g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34572i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f34564a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f34565b = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f34571h = 8.0f;

    public e0() {
        s5.f32902b.getClass();
        this.f34572i = s5.a();
    }

    public final void a(@qd.l j3 j3Var) {
        this.f34564a = j3Var.C();
        this.f34565b = j3Var.I();
        this.f34566c = j3Var.v();
        this.f34567d = j3Var.u();
        this.f34568e = j3Var.E();
        this.f34569f = j3Var.x();
        this.f34570g = j3Var.y();
        this.f34571h = j3Var.p();
        this.f34572i = j3Var.b8();
    }

    public final void b(@qd.l e0 e0Var) {
        this.f34564a = e0Var.f34564a;
        this.f34565b = e0Var.f34565b;
        this.f34566c = e0Var.f34566c;
        this.f34567d = e0Var.f34567d;
        this.f34568e = e0Var.f34568e;
        this.f34569f = e0Var.f34569f;
        this.f34570g = e0Var.f34570g;
        this.f34571h = e0Var.f34571h;
        this.f34572i = e0Var.f34572i;
    }

    public final boolean c(@qd.l e0 e0Var) {
        return this.f34564a == e0Var.f34564a && this.f34565b == e0Var.f34565b && this.f34566c == e0Var.f34566c && this.f34567d == e0Var.f34567d && this.f34568e == e0Var.f34568e && this.f34569f == e0Var.f34569f && this.f34570g == e0Var.f34570g && this.f34571h == e0Var.f34571h && s5.i(this.f34572i, e0Var.f34572i);
    }
}