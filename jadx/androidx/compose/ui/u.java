package androidx.compose.ui;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;

/* JADX INFO: compiled from: FrameRate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/ui/u;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/w;", "", "frameRate", "<init>", "(F)V", "h", "()Landroidx/compose/ui/w;", "node", "", "k", "(Landroidx/compose/ui/w;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()F", "f", "(F)Landroidx/compose/ui/u;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "j", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u extends g1<w> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f37193c;

    public u(float f10) {
        this.f37193c = f10;
    }

    public static u g(u uVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = uVar.f37193c;
        }
        uVar.getClass();
        return new u(f10);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("FrameRateModifierNode");
        n2Var.b().c("frameRate", Float.valueOf(this.f37193c));
    }

    public final float e() {
        return this.f37193c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Float.compare(this.f37193c, ((u) obj).f37193c) == 0;
    }

    @qd.l
    public final u f(float f10) {
        return new u(f10);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public w a() {
        return new w(this.f37193c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Float.hashCode(this.f37193c);
    }

    public final float j() {
        return this.f37193c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l w wVar) {
        if (wVar.gc() == this.f37193c) {
            return;
        }
        wVar.lc(true);
        wVar.kc(this.f37193c);
        androidx.compose.ui.node.u.b(wVar);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("FrameRateElement(frameRate="), this.f37193c, ')');
    }
}