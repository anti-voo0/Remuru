package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: BitwiseOperators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001c\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\f¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\f¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\f¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u001c\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\f¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"", "other", "c", "(II)I", "", "d", "(JI)J", "a", "b", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i {
    public static final int a(int i10, int i11) {
        return Integer.rotateLeft(i10, i11);
    }

    public static final long b(long j10, int i10) {
        return Long.rotateLeft(j10, i10);
    }

    public static final int c(int i10, int i11) {
        return Integer.rotateRight(i10, i11);
    }

    public static final long d(long j10, int i10) {
        return Long.rotateRight(j10, i10);
    }
}