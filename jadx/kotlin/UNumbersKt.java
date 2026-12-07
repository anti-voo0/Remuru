package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: UNumbers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0014\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u001c\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u000b\u0010\n\u001a\u0014\u0010\r\u001a\u00020\u0001*\u00020\fH\u0087\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\fH\u0087\b¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\fH\u0087\b¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0014\u0010\u0011\u001a\u00020\f*\u00020\fH\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0014\u0010\u0013\u001a\u00020\f*\u00020\fH\u0087\b¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001c\u0010\u0014\u001a\u00020\f*\u00020\f2\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0016\u001a\u00020\f*\u00020\f2\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0014\u0010\u0018\u001a\u00020\u0001*\u00020\u0017H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0017H\u0087\b¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0014\u0010\u001b\u001a\u00020\u0001*\u00020\u0017H\u0087\b¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u0014\u0010\u001c\u001a\u00020\u0017*\u00020\u0017H\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0014\u0010\u001e\u001a\u00020\u0017*\u00020\u0017H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u001c\u0010\u001f\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010!\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b!\u0010 \u001a\u0014\u0010#\u001a\u00020\u0001*\u00020\"H\u0087\b¢\u0006\u0004\b#\u0010$\u001a\u0014\u0010%\u001a\u00020\u0001*\u00020\"H\u0087\b¢\u0006\u0004\b%\u0010$\u001a\u0014\u0010&\u001a\u00020\u0001*\u00020\"H\u0087\b¢\u0006\u0004\b&\u0010$\u001a\u0014\u0010'\u001a\u00020\"*\u00020\"H\u0087\b¢\u0006\u0004\b'\u0010(\u001a\u0014\u0010)\u001a\u00020\"*\u00020\"H\u0087\b¢\u0006\u0004\b)\u0010(\u001a\u001c\u0010*\u001a\u00020\"*\u00020\"2\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b*\u0010+\u001a\u001c\u0010,\u001a\u00020\"*\u00020\"2\u0006\u0010\b\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b,\u0010+¨\u0006-"}, d2 = {"Lkotlin/UInt;", "", "g", "(I)I", "c", "k", "w", "A", "bitCount", "o", "(II)I", "s", "Lkotlin/ULong;", "f", "(J)I", "b", "j", "v", "(J)J", "z", "m", "(JI)J", "q", "Lkotlin/UByte;", "e", "(B)I", "a", "i", "u", "(B)B", "y", "n", "(BI)B", "r", "Lkotlin/UShort;", "h", "(S)I", "d", "l", "x", "(S)S", "B", "p", "(SI)S", "t", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "UNumbersKt")
public final class UNumbersKt {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int A(int i10) {
        int iLowestOneBit = Integer.lowestOneBit(i10);
        UInt.h(iLowestOneBit);
        return iLowestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final short B(short s10) {
        short sLowestOneBit = (short) Integer.lowestOneBit(s10 & UShort.f107783d);
        UShort.h(sLowestOneBit);
        return sLowestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int a(byte b10) {
        return Integer.numberOfLeadingZeros(b10 & 255) - 24;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int b(long j10) {
        return Long.numberOfLeadingZeros(j10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int c(int i10) {
        return Integer.numberOfLeadingZeros(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int d(short s10) {
        return Integer.numberOfLeadingZeros(s10 & UShort.f107783d) - 16;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int e(byte b10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.bitCount(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int f(long j10) {
        return Long.bitCount(j10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int g(int i10) {
        return Integer.bitCount(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int h(short s10) {
        int i10 = s10 & UShort.f107783d;
        UInt.h(i10);
        return Integer.bitCount(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int i(byte b10) {
        return Integer.numberOfTrailingZeros(b10 | 256);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int j(long j10) {
        return Long.numberOfTrailingZeros(j10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int k(int i10) {
        return Integer.numberOfTrailingZeros(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int l(short s10) {
        return Integer.numberOfTrailingZeros(s10 | 65536);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final long m(long j10, int i10) {
        long jRotateLeft = Long.rotateLeft(j10, i10);
        ULong.h(jRotateLeft);
        return jRotateLeft;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final byte n(byte b10, int i10) {
        byte bZ0 = j.Z0(b10, i10);
        UByte.h(bZ0);
        return bZ0;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final int o(int i10, int i11) {
        int iRotateLeft = Integer.rotateLeft(i10, i11);
        UInt.h(iRotateLeft);
        return iRotateLeft;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final short p(short s10, int i10) {
        short sA1 = j.a1(s10, i10);
        UShort.h(sA1);
        return sA1;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final long q(long j10, int i10) {
        long jRotateRight = Long.rotateRight(j10, i10);
        ULong.h(jRotateRight);
        return jRotateRight;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final byte r(byte b10, int i10) {
        byte bB1 = j.b1(b10, i10);
        UByte.h(bB1);
        return bB1;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final int s(int i10, int i11) {
        int iRotateRight = Integer.rotateRight(i10, i11);
        UInt.h(iRotateRight);
        return iRotateRight;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final short t(short s10, int i10) {
        short sC1 = j.c1(s10, i10);
        UShort.h(sC1);
        return sC1;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final byte u(byte b10) {
        byte bHighestOneBit = (byte) Integer.highestOneBit(b10 & 255);
        UByte.h(bHighestOneBit);
        return bHighestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final long v(long j10) {
        long jHighestOneBit = Long.highestOneBit(j10);
        ULong.h(jHighestOneBit);
        return jHighestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int w(int i10) {
        int iHighestOneBit = Integer.highestOneBit(i10);
        UInt.h(iHighestOneBit);
        return iHighestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final short x(short s10) {
        short sHighestOneBit = (short) Integer.highestOneBit(s10 & UShort.f107783d);
        UShort.h(sHighestOneBit);
        return sHighestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final byte y(byte b10) {
        byte bLowestOneBit = (byte) Integer.lowestOneBit(b10 & 255);
        UByte.h(bLowestOneBit);
        return bLowestOneBit;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final long z(long j10) {
        long jLowestOneBit = Long.lowestOneBit(j10);
        ULong.h(jLowestOneBit);
        return jLowestOneBit;
    }
}