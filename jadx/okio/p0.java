package okio;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZlibOkio.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokio/v;", "Lokio/s0;", "zipPath", "a", "(Lokio/v;Lokio/s0;)Lokio/v;", "okio"}, k = 5, mv = {1, 9, 0}, xi = 48, xs = "okio/Okio")
final /* synthetic */ class p0 {
    @qd.l
    public static final v a(@qd.l v vVar, @qd.l s0 zipPath) throws IOException {
        Intrinsics.p(vVar, "<this>");
        Intrinsics.p(zipPath, "zipPath");
        return okio.internal.m.g(zipPath, vVar, null, 4, null);
    }
}