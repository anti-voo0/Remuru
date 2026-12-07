package kotlin;

import kotlin.internal.InlineOnly;

/* JADX INFO: compiled from: UInt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u00020\nH\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\rH\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\u0010H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "Lkotlin/UInt;", "a", "(B)I", "", "f", "(S)I", "", "d", "(I)I", "", "e", "(J)I", "", "c", "(F)I", "", "b", "(D)I", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UIntKt {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int a(byte b10) {
        UInt.h(b10);
        return b10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int b(double d10) {
        return UnsignedKt.a(d10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int c(float f10) {
        return UnsignedKt.a(f10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int d(int i10) {
        UInt.h(i10);
        return i10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int e(long j10) {
        int i10 = (int) j10;
        UInt.h(i10);
        return i10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int f(short s10) {
        UInt.h(s10);
        return s10;
    }
}