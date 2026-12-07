package okio;

import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InflaterSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokio/c1;", "Ljava/util/zip/Inflater;", "Lokio/Inflater;", "inflater", "Lokio/e0;", "a", "(Lokio/c1;Ljava/util/zip/Inflater;)Lokio/e0;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-InflaterSourceExtensions")
public final class h {
    @qd.l
    public static final e0 a(@qd.l c1 c1Var, @qd.l Inflater inflater) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(inflater, "inflater");
        return new e0(c1Var, inflater);
    }

    public static /* synthetic */ e0 b(c1 c1Var, Inflater inflater, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            inflater = new Inflater();
        }
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(inflater, "inflater");
        return new e0(c1Var, inflater);
    }
}