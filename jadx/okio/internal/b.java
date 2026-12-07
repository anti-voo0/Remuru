package okio.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.g1;

/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "Lokio/n;", "Lokio/g1;", "options", "a", "(Lokio/n;Lokio/g1;)Ljava/lang/Object;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-BufferedSource")
public final class b {
    @qd.m
    public static final <T> T a(@qd.l okio.n nVar, @qd.l g1<T> options) throws IOException {
        Intrinsics.p(nVar, "<this>");
        Intrinsics.p(options, "options");
        int iN4 = nVar.N4(options.j());
        if (iN4 == -1) {
            return null;
        }
        return (T) options.get(iN4);
    }
}