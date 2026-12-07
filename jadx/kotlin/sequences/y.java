package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: _USequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00070\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0003\u001a\u0019\u0010\n\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\t0\u0000H\u0007¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lkotlin/sequences/Sequence;", "Lkotlin/UInt;", "b", "(Lkotlin/sequences/Sequence;)I", "Lkotlin/ULong;", "c", "(Lkotlin/sequences/Sequence;)J", "Lkotlin/UByte;", "a", "Lkotlin/UShort;", "d", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/sequences/USequencesKt")
class y {
    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfUByte")
    public static final int a(@qd.l Sequence<UByte> sequence) {
        Intrinsics.p(sequence, "<this>");
        Iterator it = sequence.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int iH0 = ((UByte) it.next()).h0() & 255;
            UInt.h(iH0);
            i10 += iH0;
        }
        return i10;
    }

    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfUInt")
    public static final int b(@qd.l Sequence<UInt> sequence) {
        Intrinsics.p(sequence, "<this>");
        Iterator it = sequence.iterator();
        int iJ0 = 0;
        while (it.hasNext()) {
            iJ0 += ((UInt) it.next()).j0();
        }
        return iJ0;
    }

    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfULong")
    public static final long c(@qd.l Sequence<ULong> sequence) {
        Intrinsics.p(sequence, "<this>");
        Iterator it = sequence.iterator();
        long jJ0 = 0;
        while (it.hasNext()) {
            jJ0 += ((ULong) it.next()).j0();
        }
        return jJ0;
    }

    @SinceKotlin(version = "1.5")
    @JvmName(name = "sumOfUShort")
    public static final int d(@qd.l Sequence<UShort> sequence) {
        Intrinsics.p(sequence, "<this>");
        Iterator it = sequence.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int iH0 = ((UShort) it.next()).h0() & 65535;
            UInt.h(iH0);
            i10 += iH0;
        }
        return i10;
    }
}