package okio;

import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeflaterSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokio/a1;", "Ljava/util/zip/Deflater;", "Lokio/Deflater;", "deflater", "Lokio/r;", "a", "(Lokio/a1;Ljava/util/zip/Deflater;)Lokio/r;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-DeflaterSinkExtensions")
public final class b {
    @qd.l
    public static final r a(@qd.l a1 a1Var, @qd.l Deflater deflater) {
        Intrinsics.p(a1Var, "<this>");
        Intrinsics.p(deflater, "deflater");
        return new r(a1Var, deflater);
    }

    public static /* synthetic */ r b(a1 a1Var, Deflater deflater, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deflater = new Deflater();
        }
        Intrinsics.p(a1Var, "<this>");
        Intrinsics.p(deflater, "deflater");
        return new r(a1Var, deflater);
    }
}