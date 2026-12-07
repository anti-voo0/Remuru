package androidx.work.impl.constraints;

import androidx.camera.core.impl.r3;
import androidx.compose.animation.y2;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: NetworkState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Landroidx/work/impl/constraints/e;", "", "", "isConnected", "isValidated", "isMetered", "isNotRoaming", "<init>", "(ZZZZ)V", "a", "()Z", "b", "c", "d", "e", "(ZZZZ)Landroidx/work/impl/constraints/e;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "g", "j", "h", "i", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f65256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f65257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f65259d;

    public e(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f65256a = z10;
        this.f65257b = z11;
        this.f65258c = z12;
        this.f65259d = z13;
    }

    public static e f(e eVar, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = eVar.f65256a;
        }
        if ((i10 & 2) != 0) {
            z11 = eVar.f65257b;
        }
        if ((i10 & 4) != 0) {
            z12 = eVar.f65258c;
        }
        if ((i10 & 8) != 0) {
            z13 = eVar.f65259d;
        }
        eVar.getClass();
        return new e(z10, z11, z12, z13);
    }

    public final boolean a() {
        return this.f65256a;
    }

    public final boolean b() {
        return this.f65257b;
    }

    public final boolean c() {
        return this.f65258c;
    }

    public final boolean d() {
        return this.f65259d;
    }

    @l
    public final e e(boolean z10, boolean z11, boolean z12, boolean z13) {
        return new e(z10, z11, z12, z13);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f65256a == eVar.f65256a && this.f65257b == eVar.f65257b && this.f65258c == eVar.f65258c && this.f65259d == eVar.f65259d;
    }

    public final boolean g() {
        return this.f65256a;
    }

    public final boolean h() {
        return this.f65258c;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f65259d) + y2.a(this.f65258c, y2.a(this.f65257b, Boolean.hashCode(this.f65256a) * 31, 31), 31);
    }

    public final boolean i() {
        return this.f65259d;
    }

    public final boolean j() {
        return this.f65257b;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f65256a);
        sb2.append(", isValidated=");
        sb2.append(this.f65257b);
        sb2.append(", isMetered=");
        sb2.append(this.f65258c);
        sb2.append(", isNotRoaming=");
        return r3.a(sb2, this.f65259d, ')');
    }
}