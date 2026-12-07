package coil3.compose.internal;

import androidx.compose.runtime.a9;
import coil3.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcoil3/compose/internal/a;", "", "model", "Lcoil3/compose/e;", "modelEqualityDelegate", "Lcoil3/t;", "imageLoader", "<init>", "(Ljava/lang/Object;Lcoil3/compose/e;Lcoil3/t;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Lcoil3/compose/e;", "c", "()Lcoil3/compose/e;", "Lcoil3/t;", "()Lcoil3/t;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f68797d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final Object f68798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final coil3.compose.e f68799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final t f68800c;

    public a(@m Object obj, @l coil3.compose.e eVar, @l t tVar) {
        this.f68798a = obj;
        this.f68799b = eVar;
        this.f68800c = tVar;
    }

    @l
    public final t a() {
        return this.f68800c;
    }

    @m
    public final Object b() {
        return this.f68798a;
    }

    @l
    public final coil3.compose.e c() {
        return this.f68799b;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f68799b, aVar.f68799b) && this.f68799b.equals(this.f68798a, aVar.f68798a) && Intrinsics.g(this.f68800c, aVar.f68800c);
    }

    public int hashCode() {
        return this.f68800c.hashCode() + ((this.f68799b.hashCode(this.f68798a) + (this.f68799b.hashCode() * 31)) * 31);
    }
}