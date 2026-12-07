package coil3.size;

import coil3.size.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\"\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"", "width", "Lcoil3/size/a;", "height", "Lcoil3/size/i;", "b", "(ILcoil3/size/a;)Lcoil3/size/i;", "c", "(Lcoil3/size/a;I)Lcoil3/size/i;", "a", "(II)Lcoil3/size/i;", "", "d", "(Lcoil3/size/i;)Z", "isOriginal", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j {
    @qd.l
    public static final i a(int i10, int i11) {
        a.C0700a.b(i10);
        a.C0700a c0700aA = a.C0700a.a(i10);
        a.C0700a.b(i11);
        return new i(c0700aA, a.C0700a.a(i11));
    }

    @qd.l
    public static final i b(int i10, @qd.l a aVar) {
        a.C0700a.b(i10);
        return new i(a.C0700a.a(i10), aVar);
    }

    @qd.l
    public static final i c(@qd.l a aVar, int i10) {
        a.C0700a.b(i10);
        return new i(aVar, a.C0700a.a(i10));
    }

    public static final boolean d(@qd.l i iVar) {
        return Intrinsics.g(iVar, i.f69563d);
    }
}