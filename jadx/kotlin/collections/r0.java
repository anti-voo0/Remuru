package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: _UCollections.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\t0\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\r0\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\t0\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0013\u001a\u0019\u0010\u0017\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\r0\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"", "Lkotlin/UByte;", "Lkotlin/UByteArray;", "e", "(Ljava/util/Collection;)[B", "Lkotlin/UInt;", "Lkotlin/UIntArray;", "f", "(Ljava/util/Collection;)[I", "Lkotlin/ULong;", "Lkotlin/ULongArray;", "g", "(Ljava/util/Collection;)[J", "Lkotlin/UShort;", "Lkotlin/UShortArray;", "h", "(Ljava/util/Collection;)[S", "", "b", "(Ljava/lang/Iterable;)I", "c", "(Ljava/lang/Iterable;)J", "a", "d", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/UCollectionsKt")
class r0 {
    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfUByte")
    public static final int a(@qd.l Iterable<UByte> iterable) {
        Intrinsics.p(iterable, "<this>");
        Iterator<UByte> it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int iH0 = it.next().h0() & 255;
            UInt.h(iH0);
            i10 += iH0;
        }
        return i10;
    }

    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfUInt")
    public static final int b(@qd.l Iterable<UInt> iterable) {
        Intrinsics.p(iterable, "<this>");
        Iterator<UInt> it = iterable.iterator();
        int iJ0 = 0;
        while (it.hasNext()) {
            iJ0 += it.next().j0();
        }
        return iJ0;
    }

    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfULong")
    public static final long c(@qd.l Iterable<ULong> iterable) {
        Intrinsics.p(iterable, "<this>");
        Iterator<ULong> it = iterable.iterator();
        long jJ0 = 0;
        while (it.hasNext()) {
            jJ0 += it.next().j0();
        }
        return jJ0;
    }

    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfUShort")
    public static final int d(@qd.l Iterable<UShort> iterable) {
        Intrinsics.p(iterable, "<this>");
        Iterator<UShort> it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int iH0 = it.next().h0() & 65535;
            UInt.h(iH0);
            i10 += iH0;
        }
        return i10;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @ExperimentalUnsignedTypes
    public static final byte[] e(@qd.l Collection<UByte> collection) {
        Intrinsics.p(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator<UByte> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            bArr[i10] = it.next().h0();
            i10++;
        }
        return bArr;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @ExperimentalUnsignedTypes
    public static final int[] f(@qd.l Collection<UInt> collection) {
        Intrinsics.p(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<UInt> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().j0();
            i10++;
        }
        return iArr;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @ExperimentalUnsignedTypes
    public static final long[] g(@qd.l Collection<ULong> collection) {
        Intrinsics.p(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<ULong> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().j0();
            i10++;
        }
        return jArr;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @ExperimentalUnsignedTypes
    public static final short[] h(@qd.l Collection<UShort> collection) {
        Intrinsics.p(collection, "<this>");
        short[] sArr = new short[collection.size()];
        Iterator<UShort> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            sArr[i10] = it.next().h0();
            i10++;
        }
        return sArr;
    }
}