package androidx.compose.ui.focus;

import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusRequesterModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/ui/focus/l0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/focus/r0;", "Landroidx/compose/ui/focus/k0;", "focusRequester", "<init>", "(Landroidx/compose/ui/focus/k0;)V", "h", "()Landroidx/compose/ui/focus/r0;", "node", "", "j", "(Landroidx/compose/ui/focus/r0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/focus/k0;", "f", "(Landroidx/compose/ui/focus/k0;)Landroidx/compose/ui/focus/l0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/focus/k0;", "J1", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequesterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterElement\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,79:1\n648#2,2:80\n643#2,2:82\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifier.kt\nandroidx/compose/ui/focus/FocusRequesterElement\n*L\n56#1:80,2\n58#1:82,2\n*E\n"})
final class l0 extends androidx.compose.ui.node.g1<r0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final k0 f32104c;

    public l0(@qd.l k0 k0Var) {
        this.f32104c = k0Var;
    }

    public static l0 g(l0 l0Var, k0 k0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            k0Var = l0Var.f32104c;
        }
        l0Var.getClass();
        return new l0(k0Var);
    }

    @qd.l
    public final k0 J1() {
        return this.f32104c;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("focusRequester");
        n2Var.b().c("focusRequester", this.f32104c);
    }

    @qd.l
    public final k0 e() {
        return this.f32104c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && Intrinsics.g(this.f32104c, ((l0) obj).f32104c);
    }

    @qd.l
    public final l0 f(@qd.l k0 k0Var) {
        return new l0(k0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public r0 a() {
        return new r0(this.f32104c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f32104c.hashCode();
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l r0 r0Var) {
        r0Var.J1().g().remove(r0Var);
        r0Var.gc(this.f32104c);
        r0Var.J1().g().add(r0Var);
    }

    @qd.l
    public String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f32104c + ')';
    }
}