package coil3.compose;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalAsyncImageModelEqualityDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@j4.b
@a9
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcoil3/compose/e;", "", "self", "other", "", "equals", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "hashCode", "(Ljava/lang/Object;)I", "a", "c", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f68696a = c.f68699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final e f68697b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final e f68698c = new a();

    /* JADX INFO: compiled from: LocalAsyncImageModelEqualityDelegate.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"coil3/compose/e$a", "Lcoil3/compose/e;", "", "self", "other", "", "equals", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "hashCode", "(Ljava/lang/Object;)I", "", "toString", "()Ljava/lang/String;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements e {
        a() {
        }

        @Override // coil3.compose.e
        public boolean equals(Object obj, Object obj2) {
            return Intrinsics.g(obj, obj2);
        }

        @Override // coil3.compose.e
        public int hashCode(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "AsyncImageModelEqualityDelegate.AllProperties";
        }
    }

    /* JADX INFO: compiled from: LocalAsyncImageModelEqualityDelegate.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"coil3/compose/e$b", "Lcoil3/compose/e;", "", "self", "other", "", "equals", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "hashCode", "(Ljava/lang/Object;)I", "", "toString", "()Ljava/lang/String;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements e {
        b() {
        }

        @Override // coil3.compose.e
        public boolean equals(Object obj, Object obj2) {
            if (this == obj2) {
                return true;
            }
            if (!(obj instanceof coil3.request.f) || !(obj2 instanceof coil3.request.f)) {
                return Intrinsics.g(obj, obj2);
            }
            coil3.request.f fVar = (coil3.request.f) obj;
            coil3.request.f fVar2 = (coil3.request.f) obj2;
            return Intrinsics.g(fVar.c(), fVar2.c()) && Intrinsics.g(fVar.d(), fVar2.d()) && Intrinsics.g(fVar.s(), fVar2.s()) && Intrinsics.g(fVar.t(), fVar2.t()) && Intrinsics.g(fVar.i(), fVar2.i()) && Intrinsics.g(fVar.A(), fVar2.A()) && fVar.z() == fVar2.z() && fVar.y() == fVar2.y();
        }

        @Override // coil3.compose.e
        public int hashCode(Object obj) {
            if (!(obj instanceof coil3.request.f)) {
                if (obj != null) {
                    return obj.hashCode();
                }
                return 0;
            }
            coil3.request.f fVar = (coil3.request.f) obj;
            int iHashCode = (fVar.d().hashCode() + (fVar.c().hashCode() * 31)) * 31;
            String strS = fVar.s();
            int iHashCode2 = (fVar.t().hashCode() + ((iHashCode + (strS != null ? strS.hashCode() : 0)) * 31)) * 31;
            String strI = fVar.i();
            return fVar.y().hashCode() + ((fVar.z().hashCode() + ((fVar.A().hashCode() + ((iHashCode2 + (strI != null ? strI.hashCode() : 0)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "AsyncImageModelEqualityDelegate.Default";
        }
    }

    /* JADX INFO: compiled from: LocalAsyncImageModelEqualityDelegate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001¨\u0006\b"}, d2 = {"Lcoil3/compose/e$c;", "", "<init>", "()V", "Lcoil3/compose/e;", "Default", "Lcoil3/compose/e;", "AllProperties", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ c f68699a = new c();

        private c() {
        }
    }

    boolean equals(@qd.m Object obj, @qd.m Object obj2);

    int hashCode(@qd.m Object obj);
}