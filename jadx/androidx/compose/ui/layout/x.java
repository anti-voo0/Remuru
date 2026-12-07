package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010 R\u0014\u0010#\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001d¨\u0006$"}, d2 = {"Landroidx/compose/ui/layout/x;", "Landroidx/compose/ui/layout/v3;", "Landroidx/compose/ui/layout/t2$a;", "scope", "", "Landroidx/compose/ui/layout/x3;", "rulers", "<init>", "(Landroidx/compose/ui/layout/t2$a;[Landroidx/compose/ui/layout/x3;)V", "a", "Landroidx/compose/ui/layout/t2$a;", "f", "()Landroidx/compose/ui/layout/t2$a;", "b", "[Landroidx/compose/ui/layout/x3;", "e", "()[Landroidx/compose/ui/layout/x3;", "Landroidx/compose/ui/layout/x2;", "getSource", "()Landroidx/compose/ui/layout/x2;", "source", "c", "target", "", "isVisible", "()Z", "isAnimating", "", "d", "()F", "fraction", "", "()J", "durationMillis", "getAlpha", "alpha", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.kt\nandroidx/compose/ui/layout/InnermostAnimationProperties\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,361:1\n12637#2,2:362\n12637#2,2:364\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.kt\nandroidx/compose/ui/layout/InnermostAnimationProperties\n*L\n347#1:362,2\n350#1:364,2\n*E\n"})
final class x implements v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t2.a f34337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x3[] f34338b;

    public x(@qd.l t2.a aVar, @qd.l x3[] x3VarArr) {
        this.f34337a = aVar;
        this.f34338b = x3VarArr;
    }

    @Override // androidx.compose.ui.layout.v3
    public long a() {
        return 0L;
    }

    @Override // androidx.compose.ui.layout.v3
    public boolean b() {
        for (x3 x3Var : this.f34338b) {
            if (x3Var.c(this.f34337a).b()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.v3
    @qd.l
    public x2 c() {
        return z3.b();
    }

    @Override // androidx.compose.ui.layout.v3
    public float d() {
        return 0.0f;
    }

    @qd.l
    public final x3[] e() {
        return this.f34338b;
    }

    @qd.l
    public final t2.a f() {
        return this.f34337a;
    }

    @Override // androidx.compose.ui.layout.v3
    public float getAlpha() {
        return 1.0f;
    }

    @Override // androidx.compose.ui.layout.v3
    @qd.l
    public x2 getSource() {
        return z3.b();
    }

    @Override // androidx.compose.ui.layout.v3
    public boolean isVisible() {
        for (x3 x3Var : this.f34338b) {
            if (x3Var.c(this.f34337a).isVisible()) {
                return true;
            }
        }
        return false;
    }
}