package k0;

import androidx.collection.j0;
import androidx.compose.animation.core.r1;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ComposableMethod.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, d2 = {"Lk0/a;", "", "", "isComposable", "", "realParamsCount", "changedParams", "defaultParams", "<init>", "(ZIII)V", "a", "()Z", "b", "()I", "c", "d", "e", "(ZIII)Lk0/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "j", "I", "i", "g", "h", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f104181e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f104182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f104183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f104185d;

    public a(boolean z10, int i10, int i11, int i12) {
        this.f104182a = z10;
        this.f104183b = i10;
        this.f104184c = i11;
        this.f104185d = i12;
    }

    public static a f(a aVar, boolean z10, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = aVar.f104182a;
        }
        if ((i13 & 2) != 0) {
            i10 = aVar.f104183b;
        }
        if ((i13 & 4) != 0) {
            i11 = aVar.f104184c;
        }
        if ((i13 & 8) != 0) {
            i12 = aVar.f104185d;
        }
        aVar.getClass();
        return new a(z10, i10, i11, i12);
    }

    public final boolean a() {
        return this.f104182a;
    }

    public final int b() {
        return this.f104183b;
    }

    public final int c() {
        return this.f104184c;
    }

    public final int d() {
        return this.f104185d;
    }

    @l
    public final a e(boolean z10, int i10, int i11, int i12) {
        return new a(z10, i10, i11, i12);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f104182a == aVar.f104182a && this.f104183b == aVar.f104183b && this.f104184c == aVar.f104184c && this.f104185d == aVar.f104185d;
    }

    public final int g() {
        return this.f104184c;
    }

    public final int h() {
        return this.f104185d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f104185d) + r1.a(this.f104184c, r1.a(this.f104183b, Boolean.hashCode(this.f104182a) * 31, 31), 31);
    }

    public final int i() {
        return this.f104183b;
    }

    public final boolean j() {
        return this.f104182a;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ComposableInfo(isComposable=");
        sb2.append(this.f104182a);
        sb2.append(", realParamsCount=");
        sb2.append(this.f104183b);
        sb2.append(", changedParams=");
        sb2.append(this.f104184c);
        sb2.append(", defaultParams=");
        return j0.a(sb2, this.f104185d, ')');
    }
}