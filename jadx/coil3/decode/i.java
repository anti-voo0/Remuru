package coil3.decode;

import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecodeResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/decode/i;", "", "Lcoil3/n;", "image", "", "isSampled", "<init>", "(Lcoil3/n;Z)V", "a", "Lcoil3/n;", "()Lcoil3/n;", "b", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.n f68916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f68917b;

    public i(@qd.l coil3.n nVar, boolean z10) {
        this.f68916a = nVar;
        this.f68917b = z10;
    }

    @qd.l
    public final coil3.n a() {
        return this.f68916a;
    }

    public final boolean b() {
        return this.f68917b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.g(this.f68916a, iVar.f68916a) && this.f68917b == iVar.f68917b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f68917b) + (this.f68916a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DecodeResult(image=");
        sb2.append(this.f68916a);
        sb2.append(", isSampled=");
        return r3.a(sb2, this.f68917b, ')');
    }
}