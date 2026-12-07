package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u001aB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0017¨\u0006\u001b"}, d2 = {"Lokio/q0;", "Lkotlin/collections/AbstractList;", "Lokio/o;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([Lokio/o;[I)V", "", "index", "j", "(I)Lokio/o;", "c", "[Lokio/o;", "l", "()[Lokio/o;", "d", "[I", "m", "()[I", "()I", "size", "e", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q0 extends AbstractList<o> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f115920e = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final o[] f115921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final int[] f115922d;

    /* JADX INFO: compiled from: Options.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lokio/q0$a;", "", "<init>", "()V", "", "nodeOffset", "Lokio/l;", "node", "", "byteStringOffset", "", "Lokio/o;", "byteStrings", "fromIndex", "toIndex", "indexes", "", "a", "(JLokio/l;ILjava/util/List;IILjava/util/List;)V", "", "Lokio/q0;", "d", "([Lokio/o;)Lokio/q0;", "c", "(Lokio/l;)J", "intCount", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Options.kt\nokio/Options$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,238:1\n1#2:239\n13374#3,3:240\n74#4:243\n74#4:244\n*S KotlinDebug\n*F\n+ 1 Options.kt\nokio/Options$Companion\n*L\n48#1:240,3\n153#1:243\n210#1:244\n*E\n"})
    public static final class a {
        private a() {
        }

        private final void a(long j10, l lVar, int i10, List<? extends o> list, int i11, int i12, List<Integer> list2) throws IOException {
            int i13;
            int i14;
            int i15;
            long j11;
            int i16 = i10;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (list.get(i17).s() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            o oVar = list.get(i11);
            o oVar2 = list.get(i12 - 1);
            if (i16 == oVar.s()) {
                int iIntValue = list2.get(i11).intValue();
                int i18 = i11 + 1;
                o oVar3 = list.get(i18);
                i13 = i18;
                i14 = iIntValue;
                oVar = oVar3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (oVar.G(i16) == oVar2.G(i16)) {
                int iMin = Math.min(oVar.s(), oVar2.s());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && oVar.G(i20) == oVar2.G(i20); i20++) {
                    i19++;
                }
                long jC = j10 + c(lVar) + ((long) 2) + ((long) i19) + 1;
                lVar.v0(-i19);
                lVar.v0(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    lVar.v0(oVar.G(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != list.get(i13).s()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    lVar.v0(list2.get(i13).intValue());
                    return;
                } else {
                    l lVar2 = new l();
                    lVar.v0(((int) ((lVar2.size() / ((long) 4)) + jC)) * (-1));
                    a(jC, lVar2, i21, list, i13, i12, list2);
                    lVar.o3(lVar2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (list.get(i23 - 1).G(i16) != list.get(i23).G(i16)) {
                    i22++;
                }
            }
            long jC2 = j10 + c(lVar) + ((long) 2) + ((long) (i22 * 2));
            lVar.v0(i22);
            lVar.v0(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                byte bG = list.get(i24).G(i16);
                if (i24 == i13 || bG != list.get(i24 - 1).G(i16)) {
                    lVar.v0(bG & 255);
                }
            }
            l lVar3 = new l();
            while (i13 < i12) {
                byte bG2 = list.get(i13).G(i16);
                int i25 = i13 + 1;
                int i26 = i25;
                while (true) {
                    if (i26 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (bG2 != list.get(i26).G(i16)) {
                            i15 = i26;
                            break;
                        }
                        i26++;
                    }
                }
                if (i25 == i15 && i16 + 1 == list.get(i13).s()) {
                    lVar.v0(list2.get(i13).intValue());
                    j11 = jC2;
                } else {
                    lVar.v0(((int) ((lVar3.size() / ((long) 4)) + jC2)) * (-1));
                    j11 = jC2;
                    a(j11, lVar3, i16 + 1, list, i13, i15, list2);
                }
                jC2 = j11;
                i13 = i15;
            }
            lVar.o3(lVar3);
        }

        static /* synthetic */ void b(a aVar, long j10, l lVar, int i10, List list, int i11, int i12, List list2, int i13, Object obj) throws IOException {
            if ((i13 & 1) != 0) {
                j10 = 0;
            }
            aVar.a(j10, lVar, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(l lVar) {
            return lVar.size() / ((long) 4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
        
            continue;
         */
        @JvmStatic
        @qd.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final q0 d(@qd.l o... byteStrings) throws IOException {
            Intrinsics.p(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new q0(new o[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listMz = ArraysKt.mz(byteStrings);
            CollectionsKt.o0(listMz);
            ArrayList arrayList = (ArrayList) listMz;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList2.add(-1);
            }
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                arrayList2.set(CollectionsKt.A(listMz, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((o) arrayList.get(0)).s() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i13 = 0;
            while (i13 < arrayList.size()) {
                o oVar = (o) arrayList.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < arrayList.size()) {
                    o oVar2 = (o) arrayList.get(i15);
                    if (oVar2.c0(oVar)) {
                        if (oVar2.s() == oVar.s()) {
                            throw new IllegalArgumentException(("duplicate option: " + oVar2).toString());
                        }
                        if (((Number) arrayList2.get(i15)).intValue() > ((Number) arrayList2.get(i13)).intValue()) {
                            arrayList.remove(i15);
                            arrayList2.remove(i15);
                        } else {
                            i15++;
                        }
                    }
                }
                i13 = i14;
            }
            l lVar = new l();
            b(this, 0L, lVar, 0, listMz, 0, 0, arrayList2, 53, null);
            int size2 = (int) (lVar.size() / ((long) 4));
            int[] iArr = new int[size2];
            for (int i16 = 0; i16 < size2; i16++) {
                iArr[i16] = lVar.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            return new q0((o[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ q0(o[] oVarArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVarArr, iArr);
    }

    @JvmStatic
    @qd.l
    public static final q0 q(@qd.l o... oVarArr) {
        return f115920e.d(oVarArr);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f115921c.length;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof o) {
            return super.contains((o) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f115921c[i10];
    }

    public /* bridge */ boolean i(o oVar) {
        return super.contains(oVar);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof o) {
            return super.indexOf((o) obj);
        }
        return -1;
    }

    @qd.l
    public o j(int i10) {
        return this.f115921c[i10];
    }

    @qd.l
    public final o[] l() {
        return this.f115921c;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof o) {
            return super.lastIndexOf((o) obj);
        }
        return -1;
    }

    @qd.l
    public final int[] m() {
        return this.f115922d;
    }

    public /* bridge */ int n(o oVar) {
        return super.indexOf(oVar);
    }

    public /* bridge */ int o(o oVar) {
        return super.lastIndexOf(oVar);
    }

    private q0(o[] oVarArr, int[] iArr) {
        this.f115921c = oVarArr;
        this.f115922d = iArr;
    }
}