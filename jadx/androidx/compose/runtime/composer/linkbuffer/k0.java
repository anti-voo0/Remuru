package androidx.compose.runtime.composer.linkbuffer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/k0;", "", "parentIdentity", "", "index", "<init>", "(Ljava/lang/Object;I)V", "a", "()Ljava/lang/Object;", "b", "()I", "c", "(Ljava/lang/Object;I)Landroidx/compose/runtime/composer/linkbuffer/k0;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "f", "I", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f30090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30091b;

    public k0(@qd.l Object obj, int i10) {
        this.f30090a = obj;
        this.f30091b = i10;
    }

    public static k0 d(k0 k0Var, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = k0Var.f30090a;
        }
        if ((i11 & 2) != 0) {
            i10 = k0Var.f30091b;
        }
        k0Var.getClass();
        return new k0(obj, i10);
    }

    @qd.l
    public final Object a() {
        return this.f30090a;
    }

    public final int b() {
        return this.f30091b;
    }

    @qd.l
    public final k0 c(@qd.l Object obj, int i10) {
        return new k0(obj, i10);
    }

    public final int e() {
        return this.f30091b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.g(this.f30090a, k0Var.f30090a) && this.f30091b == k0Var.f30091b;
    }

    @qd.l
    public final Object f() {
        return this.f30090a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f30091b) + (this.f30090a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SourceInformationSlotTableGroupIdentity(parentIdentity=");
        sb2.append(this.f30090a);
        sb2.append(", index=");
        return androidx.collection.j0.a(sb2, this.f30091b, ')');
    }
}