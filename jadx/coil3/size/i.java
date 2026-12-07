package coil3.size;

import coil3.size.a;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcoil3/size/i;", "", "Lcoil3/size/a;", "width", "height", "<init>", "(Lcoil3/size/a;Lcoil3/size/a;)V", "a", "()Lcoil3/size/a;", "b", "c", "(Lcoil3/size/a;Lcoil3/size/a;)Lcoil3/size/i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcoil3/size/a;", "f", "e", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f69562c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final i f69563d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.size.a f69564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final coil3.size.a f69565b;

    /* JADX INFO: compiled from: Size.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/size/i$a;", "", "<init>", "()V", "Lcoil3/size/i;", "ORIGINAL", "Lcoil3/size/i;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a.b bVar = a.b.f69553a;
        f69563d = new i(bVar, bVar);
    }

    public i(@qd.l coil3.size.a aVar, @qd.l coil3.size.a aVar2) {
        this.f69564a = aVar;
        this.f69565b = aVar2;
    }

    public static i d(i iVar, coil3.size.a aVar, coil3.size.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = iVar.f69564a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = iVar.f69565b;
        }
        iVar.getClass();
        return new i(aVar, aVar2);
    }

    @qd.l
    public final coil3.size.a a() {
        return this.f69564a;
    }

    @qd.l
    public final coil3.size.a b() {
        return this.f69565b;
    }

    @qd.l
    public final i c(@qd.l coil3.size.a aVar, @qd.l coil3.size.a aVar2) {
        return new i(aVar, aVar2);
    }

    @qd.l
    public final coil3.size.a e() {
        return this.f69565b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.g(this.f69564a, iVar.f69564a) && Intrinsics.g(this.f69565b, iVar.f69565b);
    }

    @qd.l
    public final coil3.size.a f() {
        return this.f69564a;
    }

    public int hashCode() {
        return this.f69565b.hashCode() + (this.f69564a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "Size(width=" + this.f69564a + ", height=" + this.f69565b + ')';
    }
}