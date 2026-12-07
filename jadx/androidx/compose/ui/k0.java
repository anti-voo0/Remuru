package androidx.compose.ui;

import androidx.camera.core.impl.r3;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SensitiveContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R*\u0010 \u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\u0005¨\u0006!"}, d2 = {"Landroidx/compose/ui/k0;", "Landroidx/compose/ui/g0$d;", "", "_isContentSensitive", "<init>", "(Z)V", "gc", "()Z", "", "Pb", "()V", "Qb", "hc", "(Z)Landroidx/compose/ui/k0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "p", "Z", "q", "isCountedSensitive", "value", "r", "jc", "kc", "isContentSensitive", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSensitiveContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensitiveContent.kt\nandroidx/compose/ui/SensitiveContentNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,82:1\n57#2,4:83\n*S KotlinDebug\n*F\n+ 1 SensitiveContent.kt\nandroidx/compose/ui/SensitiveContentNode\n*L\n68#1:83,4\n*E\n"})
final class k0 extends g0.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f34021p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f34022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f34023r;

    public k0(boolean z10) {
        this.f34021p = z10;
        this.f34023r = z10;
    }

    private final boolean gc() {
        return this.f34021p;
    }

    public static k0 ic(k0 k0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = k0Var.f34021p;
        }
        k0Var.getClass();
        return new k0(z10);
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        if (this.f34023r) {
            if (this.f34022q) {
                u0.a.i("invalid sensitive content state");
            }
            androidx.compose.ui.node.k.A(this).P();
            this.f34022q = true;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        if (this.f34022q) {
            androidx.compose.ui.node.k.A(this).U();
            this.f34022q = false;
        }
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && this.f34021p == ((k0) obj).f34021p;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f34021p);
    }

    @qd.l
    public final k0 hc(boolean z10) {
        return new k0(z10);
    }

    public final boolean jc() {
        return this.f34023r;
    }

    public final void kc(boolean z10) {
        this.f34023r = z10;
        if (z10 && !this.f34022q) {
            androidx.compose.ui.node.k.A(this).P();
            this.f34022q = true;
        } else {
            if (z10 || !this.f34022q) {
                return;
            }
            androidx.compose.ui.node.k.A(this).U();
            this.f34022q = false;
        }
    }

    @qd.l
    public String toString() {
        return r3.a(new StringBuilder("SensitiveContentNode(_isContentSensitive="), this.f34021p, ')');
    }
}