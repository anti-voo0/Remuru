package coil3.decode;

import coil3.decode.u;
import kotlin.Metadata;
import okio.s0;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokio/s0;", "file", "Lokio/v;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Lcoil3/decode/u$a;", "metadata", "Lcoil3/decode/u;", "b", "(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;)Lcoil3/decode/u;", "Lokio/n;", "source", "a", "(Lokio/n;Lokio/v;Lcoil3/decode/u$a;)Lcoil3/decode/u;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v {
    @qd.l
    public static final u a(@qd.l okio.n nVar, @qd.l okio.v vVar, @qd.m u.a aVar) {
        return new x(nVar, vVar, aVar);
    }

    @qd.l
    public static final u b(@qd.l s0 s0Var, @qd.l okio.v vVar, @qd.m String str, @qd.m AutoCloseable autoCloseable, @qd.m u.a aVar) {
        return new t(s0Var, vVar, str, autoCloseable, aVar);
    }

    public static u c(okio.n nVar, okio.v vVar, u.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return new x(nVar, vVar, aVar);
    }

    public static u d(s0 s0Var, okio.v vVar, String str, AutoCloseable autoCloseable, u.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            autoCloseable = null;
        }
        return new t(s0Var, vVar, str, autoCloseable, (i10 & 16) != 0 ? null : aVar);
    }
}