package androidx.room;

import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: AmbiguousColumnResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u001f !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJQ\u0010\u0015\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072$\u0010\u0014\u001a \u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0004\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J]\u0010\u001d\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u00172\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00042\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00122\u0018\u0010\u001c\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00130\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Landroidx/room/d;", "", "<init>", "()V", "", "", "resultColumns", "", "mappings", "", "g", "(Ljava/util/List;[[Ljava/lang/String;)[[I", "h", "([Ljava/lang/String;[[Ljava/lang/String;)[[I", "Landroidx/room/d$b;", "content", "pattern", "Lkotlin/Function3;", "", "", "onHashMatch", "f", "(Ljava/util/List;[Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "T", "", "current", "depth", "Lkotlin/Function1;", "block", "d", "(Ljava/util/List;Ljava/util/List;ILkotlin/jvm/functions/Function1;)V", "b", "a", "c", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nAmbiguousColumnResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n37#2:271\n36#2,3:272\n37#2:297\n36#2,3:298\n1#3:275\n13472#4,2:276\n13537#4,3:278\n13537#4,2:281\n11228#4:283\n11563#4,2:284\n11565#4:288\n13539#4:289\n11228#4:303\n11563#4,2:304\n11565#4:308\n1869#5,2:286\n1740#5,3:290\n1563#5:293\n1634#5,3:294\n1869#5,2:301\n295#5,2:306\n*S KotlinDebug\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver\n*L\n65#1:271\n65#1:272,3\n171#1:297\n171#1:298,3\n102#1:276,2\n104#1:278,3\n113#1:281,2\n138#1:283\n138#1:284,2\n138#1:288\n113#1:289\n120#1:303\n120#1:304,2\n120#1:308\n140#1:286,2\n161#1:290,3\n171#1:293\n171#1:294,3\n208#1:301,2\n122#1:306,2\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d f62200a = new d();

    /* JADX INFO: compiled from: AmbiguousColumnResolver.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/room/d$a;", "", "Lkotlin/ranges/IntRange;", "resultRange", "", "", "resultIndices", "<init>", "(Lkotlin/ranges/IntRange;Ljava/util/List;)V", "a", "Lkotlin/ranges/IntRange;", "b", "()Lkotlin/ranges/IntRange;", "Ljava/util/List;", "()Ljava/util/List;", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final IntRange f62201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<Integer> f62202b;

        public a(@qd.l IntRange resultRange, @qd.l List<Integer> resultIndices) {
            Intrinsics.p(resultRange, "resultRange");
            Intrinsics.p(resultIndices, "resultIndices");
            this.f62201a = resultRange;
            this.f62202b = resultIndices;
        }

        @qd.l
        public final List<Integer> a() {
            return this.f62202b;
        }

        @qd.l
        public final IntRange b() {
            return this.f62201a;
        }
    }

    /* JADX INFO: compiled from: AmbiguousColumnResolver.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Landroidx/room/d$b;", "", "", "name", "", "index", "<init>", "(Ljava/lang/String;I)V", "a", "()Ljava/lang/String;", "b", "()I", "c", "(Ljava/lang/String;I)Landroidx/room/d$b;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "I", "e", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f62203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f62204b;

        public b(@qd.l String name, int i10) {
            Intrinsics.p(name, "name");
            this.f62203a = name;
            this.f62204b = i10;
        }

        public static /* synthetic */ b d(b bVar, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = bVar.f62203a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f62204b;
            }
            return bVar.c(str, i10);
        }

        @qd.l
        public final String a() {
            return this.f62203a;
        }

        public final int b() {
            return this.f62204b;
        }

        @qd.l
        public final b c(@qd.l String name, int i10) {
            Intrinsics.p(name, "name");
            return new b(name, i10);
        }

        public final int e() {
            return this.f62204b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f62203a, bVar.f62203a) && this.f62204b == bVar.f62204b;
        }

        @qd.l
        public final String f() {
            return this.f62203a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f62204b) + (this.f62203a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ResultColumn(name=");
            sb2.append(this.f62203a);
            sb2.append(", index=");
            return androidx.collection.j0.a(sb2, this.f62204b, ')');
        }
    }

    /* JADX INFO: compiled from: AmbiguousColumnResolver.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/room/d$c;", "", "", "Landroidx/room/d$a;", "matches", "", "coverageOffset", "overlaps", "<init>", "(Ljava/util/List;II)V", "other", "b", "(Landroidx/room/d$c;)I", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "I", "c", "()I", "e", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final a f62205d = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final c f62206e = new c(EmptyList.f107855a, Integer.MAX_VALUE, Integer.MAX_VALUE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<a> f62207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f62208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f62209c;

        /* JADX INFO: compiled from: AmbiguousColumnResolver.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/room/d$c$a;", "", "<init>", "()V", "", "Landroidx/room/d$a;", "matches", "Landroidx/room/d$c;", "a", "(Ljava/util/List;)Landroidx/room/d$c;", "NO_SOLUTION", "Landroidx/room/d$c;", "b", "()Landroidx/room/d$c;", "room-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAmbiguousColumnResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1#2:271\n1788#3,3:272\n1869#3,2:275\n1791#3:277\n*S KotlinDebug\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n*L\n249#1:272,3\n251#1:275,2\n249#1:277\n*E\n"})
        public static final class a {
            private a() {
            }

            @qd.l
            public final c a(@qd.l List<a> matches) {
                Intrinsics.p(matches, "matches");
                List<a> list = matches;
                int i10 = 0;
                int iL = 0;
                for (a aVar : list) {
                    iL += ((aVar.b().l() - aVar.b().j()) + 1) - aVar.a().size();
                }
                Iterator<T> it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iJ = ((a) it.next()).b().j();
                while (it.hasNext()) {
                    int iJ2 = ((a) it.next()).b().j();
                    if (iJ > iJ2) {
                        iJ = iJ2;
                    }
                }
                Iterator<T> it2 = list.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iL2 = ((a) it2.next()).b().l();
                while (it2.hasNext()) {
                    int iL3 = ((a) it2.next()).b().l();
                    if (iL2 < iL3) {
                        iL2 = iL3;
                    }
                }
                Iterable intRange = new IntRange(iJ, iL2, 1);
                if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                    Iterator it3 = intRange.iterator();
                    int i11 = 0;
                    while (it3.hasNext()) {
                        int iB = ((IntIterator) it3).b();
                        Iterator<T> it4 = list.iterator();
                        int i12 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (((a) it4.next()).b().q(iB)) {
                                i12++;
                            }
                            if (i12 > 1) {
                                i11++;
                                if (i11 < 0) {
                                    CollectionsKt.a0();
                                    throw null;
                                }
                            }
                        }
                    }
                    i10 = i11;
                }
                return new c(matches, iL, i10);
            }

            @qd.l
            public final c b() {
                return c.f62206e;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public c(@qd.l List<a> matches, int i10, int i11) {
            Intrinsics.p(matches, "matches");
            this.f62207a = matches;
            this.f62208b = i10;
            this.f62209c = i11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(@qd.l c other) {
            Intrinsics.p(other, "other");
            int iT = Intrinsics.t(this.f62209c, other.f62209c);
            return iT != 0 ? iT : Intrinsics.t(this.f62208b, other.f62208b);
        }

        public final int c() {
            return this.f62208b;
        }

        @qd.l
        public final List<a> d() {
            return this.f62207a;
        }

        public final int e() {
            return this.f62209c;
        }
    }

    private d() {
    }

    private final <T> void d(List<? extends List<? extends T>> list, List<T> list2, int i10, Function1<? super List<? extends T>, Unit> function1) {
        if (i10 == list.size()) {
            function1.invoke(CollectionsKt.a6(list2));
            return;
        }
        Iterator<T> it = list.get(i10).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            f62200a.d(list, list2, i10 + 1, function1);
            list2.remove(CollectionsKt.L(list2));
        }
    }

    static /* synthetic */ void e(d dVar, List list, List list2, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        dVar.d(list, list2, i10, function1);
    }

    private final void f(List<b> list, String[] strArr, Function3<? super Integer, ? super Integer, ? super List<b>, Unit> function3) {
        int i10 = 0;
        int iHashCode = 0;
        for (String str : strArr) {
            iHashCode += str.hashCode();
        }
        int length = strArr.length;
        Iterator<T> it = list.subList(0, length).iterator();
        int iHashCode2 = 0;
        while (it.hasNext()) {
            iHashCode2 += ((b) it.next()).f().hashCode();
        }
        while (true) {
            if (iHashCode == iHashCode2) {
                function3.r(Integer.valueOf(i10), Integer.valueOf(length), list.subList(i10, length));
            }
            int i11 = i10 + 1;
            int i12 = length + 1;
            if (i12 > list.size()) {
                return;
            }
            iHashCode2 = (iHashCode2 - list.get(i10).f().hashCode()) + list.get(length).f().hashCode();
            i10 = i11;
            length = i12;
        }
    }

    @JvmStatic
    @qd.l
    public static final int[][] g(@qd.l List<String> resultColumns, @qd.l String[][] mappings) {
        Intrinsics.p(resultColumns, "resultColumns");
        Intrinsics.p(mappings, "mappings");
        return h((String[]) resultColumns.toArray(new String[0]), mappings);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.room.d$c] */
    @JvmStatic
    @qd.l
    public static final int[][] h(@qd.l String[] resultColumns, @qd.l String[][] mappings) {
        Intrinsics.p(resultColumns, "resultColumns");
        Intrinsics.p(mappings, "mappings");
        int length = resultColumns.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strSubstring = resultColumns[i11];
            if (strSubstring.charAt(0) == '`' && strSubstring.charAt(strSubstring.length() - 1) == '`') {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                Intrinsics.o(strSubstring, "substring(...)");
            }
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.o(lowerCase, "toLowerCase(...)");
            resultColumns[i11] = lowerCase;
        }
        int length2 = mappings.length;
        for (int i12 = 0; i12 < length2; i12++) {
            int length3 = mappings[i12].length;
            for (int i13 = 0; i13 < length3; i13++) {
                String[] strArr = mappings[i12];
                String lowerCase2 = strArr[i13].toLowerCase(Locale.ROOT);
                Intrinsics.o(lowerCase2, "toLowerCase(...)");
                strArr[i13] = lowerCase2;
            }
        }
        SetBuilder setBuilder = new SetBuilder();
        for (String[] strArr2 : mappings) {
            CollectionsKt.u0(setBuilder, strArr2);
        }
        Set setA = SetsKt.a(setBuilder);
        List listJ = CollectionsKt.j();
        int length4 = resultColumns.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length4) {
            String str = resultColumns[i14];
            int i16 = i15 + 1;
            if (((SetBuilder) setA).contains(str)) {
                ((ListBuilder) listJ).add(new b(str, i15));
            }
            i14++;
            i15 = i16;
        }
        List<b> listB = CollectionsKt.b(listJ);
        int length5 = mappings.length;
        final ArrayList arrayList = new ArrayList(length5);
        for (int i17 = 0; i17 < length5; i17++) {
            arrayList.add(new ArrayList());
        }
        int length6 = mappings.length;
        int i18 = 0;
        final int i19 = 0;
        while (i18 < length6) {
            final String[] strArr3 = mappings[i18];
            int i20 = i19 + 1;
            f62200a.f(listB, strArr3, new Function3() { // from class: androidx.room.a
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return d.j(strArr3, arrayList, i19, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (List) obj3);
                }
            });
            if (((List) arrayList.get(i19)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr3.length);
                int length7 = strArr3.length;
                for (int i21 = i10; i21 < length7; i21++) {
                    String str2 = strArr3[i21];
                    List listJ2 = CollectionsKt.j();
                    for (b bVar : listB) {
                        if (Intrinsics.g(str2, bVar.f())) {
                            ((ListBuilder) listJ2).add(Integer.valueOf(bVar.e()));
                        }
                    }
                    List listB2 = CollectionsKt.b(listJ2);
                    if (listB2.isEmpty()) {
                        throw new IllegalStateException(android.support.v4.media.d.a("Column ", str2, " not found in result").toString());
                    }
                    arrayList2.add(listB2);
                }
                e(f62200a, arrayList2, null, 0, new Function1() { // from class: androidx.room.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return d.i(arrayList, i19, (List) obj);
                    }
                }, 6, null);
            }
            i18++;
            i19 = i20;
            i10 = 0;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i22 = 0;
            while (i22 < size) {
                Object obj = arrayList.get(i22);
                i22++;
                if (((List) obj).isEmpty()) {
                    throw new IllegalStateException("Failed to find matches for all mappings");
                }
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c.f62205d.getClass();
        objectRef.f108336a = c.f62206e;
        e(f62200a, arrayList, null, 0, new Function1() { // from class: androidx.room.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return d.k(objectRef, (List) obj2);
            }
        }, 6, null);
        List<a> listD = ((c) objectRef.f108336a).d();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.d0(listD, 10));
        Iterator<T> it = listD.iterator();
        while (it.hasNext()) {
            arrayList3.add(CollectionsKt.Z5(((a) it.next()).a()));
        }
        return (int[][]) arrayList3.toArray(new int[0][]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, int i10, List indices) {
        Intrinsics.p(indices, "indices");
        List list2 = indices;
        Iterator it = list2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue = ((Number) it.next()).intValue();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            if (iIntValue > iIntValue2) {
                iIntValue = iIntValue2;
            }
        }
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int iIntValue3 = ((Number) it2.next()).intValue();
        while (it2.hasNext()) {
            int iIntValue4 = ((Number) it2.next()).intValue();
            if (iIntValue3 < iIntValue4) {
                iIntValue3 = iIntValue4;
            }
        }
        ((List) list.get(i10)).add(new a(new IntRange(iIntValue, iIntValue3, 1), indices));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String[] strArr, List list, int i10, int i11, int i12, List resultColumnsSublist) {
        Object next;
        Intrinsics.p(resultColumnsSublist, "resultColumnsSublist");
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Iterator it = resultColumnsSublist.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.g(str, ((b) next).a())) {
                    break;
                }
            }
            b bVar = (b) next;
            if (bVar == null) {
                return Unit.f107790a;
            }
            arrayList.add(Integer.valueOf(bVar.e()));
        }
        ((List) list.get(i10)).add(new a(new IntRange(i11, i12 - 1, 1), arrayList));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.room.d$c] */
    public static final Unit k(Ref.ObjectRef objectRef, List it) {
        Intrinsics.p(it, "it");
        ?? A = c.f62205d.a(it);
        if (A.compareTo((c) objectRef.f108336a) < 0) {
            objectRef.f108336a = A;
        }
        return Unit.f107790a;
    }
}