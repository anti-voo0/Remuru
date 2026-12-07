package androidx.collection;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ObjectList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003lmcB\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086\u0002¢\u0006\u0004\b+\u0010,J\u001e\u0010-\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0086\u0002¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0086\u0002¢\u0006\u0004\b/\u00100J\u001e\u00101\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0086\u0002¢\u0006\u0004\b1\u00102J\u001e\u00103\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0086\u0002¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\b2\b\b\u0002\u00107\u001a\u00020\u0003¢\u0006\u0004\b8\u0010\u0006J\u0018\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b:\u0010\u0006J'\u0010=\u001a\u00020\b2\u0006\u00109\u001a\u00020\u00032\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0\u0010H\u0001¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b?\u0010@J\u0018\u0010A\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\bA\u0010@J\u0015\u0010B\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\bB\u0010\rJ6\u0010G\u001a\u00020\b2!\u0010F\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0CH\u0086\bø\u0001\u0000¢\u0006\u0004\bG\u0010HJ\u001b\u0010I\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\bI\u0010\u001fJ\u001b\u0010J\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bJ\u0010\u001aJ\u001b\u0010K\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0004\bK\u0010\u001dJ\u001b\u0010L\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\bL\u0010\"J\u001b\u0010M\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\bM\u0010%J\u001b\u0010N\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\bN\u0010(J\u001e\u0010O\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0086\u0002¢\u0006\u0004\bO\u0010.J\u001e\u0010P\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002¢\u0006\u0004\bP\u0010*J\u001e\u0010Q\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086\u0002¢\u0006\u0004\bQ\u0010,J\u001e\u0010R\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0086\u0002¢\u0006\u0004\bR\u00100J\u001e\u0010S\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0086\u0002¢\u0006\u0004\bS\u00102J\u001e\u0010T\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000&H\u0086\u0002¢\u0006\u0004\bT\u00104J\u0017\u0010U\u001a\u00028\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\bU\u0010VJ!\u0010Y\u001a\u00020\b2\b\b\u0001\u0010W\u001a\u00020\u00032\b\b\u0001\u0010X\u001a\u00020\u0003¢\u0006\u0004\bY\u0010ZJ\u001b\u0010[\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b[\u0010\u001fJ\u001b\u0010\\\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\\\u0010\u001aJ\u001b\u0010]\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b]\u0010^J\u001b\u0010_\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b_\u0010%J\u001b\u0010`\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\b`\u0010(J\"\u0010a\u001a\u00028\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\bc\u0010dJ\u0013\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000e¢\u0006\u0004\bf\u0010dR\u001e\u0010i\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010hR\u0012\u00109\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\bj\u0010k\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006n"}, d2 = {"Landroidx/collection/n2;", "E", "Landroidx/collection/z2;", "", "initialCapacity", "<init>", "(I)V", "index", "", "T0", "element", "", "a0", "(Ljava/lang/Object;)Z", "Z", "(ILjava/lang/Object;)V", "", "elements", "d0", "(I[Ljava/lang/Object;)Z", "", "c0", "(ILjava/util/Collection;)Z", "b0", "(ILandroidx/collection/z2;)Z", "e0", "(Landroidx/collection/z2;)Z", "Landroidx/collection/j3;", "f0", "(Landroidx/collection/j3;)Z", "j0", "([Ljava/lang/Object;)Z", "", "h0", "(Ljava/util/List;)Z", "", "g0", "(Ljava/lang/Iterable;)Z", "Lkotlin/sequences/Sequence;", "i0", "(Lkotlin/sequences/Sequence;)Z", "v0", "(Landroidx/collection/z2;)V", "w0", "(Landroidx/collection/j3;)V", "B0", "([Ljava/lang/Object;)V", "z0", "(Ljava/util/List;)V", "x0", "(Ljava/lang/Iterable;)V", "A0", "(Lkotlin/sequences/Sequence;)V", "l0", "()V", "minCapacity", "U0", "capacity", "m0", "", "oldContent", "M0", "(I[Ljava/lang/Object;)V", "y0", "(Ljava/lang/Object;)V", "r0", "C0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "predicate", "K0", "(Lkotlin/jvm/functions/Function1;)V", "I0", "D0", "E0", "G0", "F0", "H0", "u0", "o0", "p0", "s0", "q0", "t0", "J0", "(I)Ljava/lang/Object;", "start", "end", "L0", "(II)V", "R0", "N0", "P0", "(Ljava/util/Collection;)Z", "O0", "Q0", "S0", "(ILjava/lang/Object;)Ljava/lang/Object;", "c", "()Ljava/util/List;", "", "k0", "Landroidx/collection/n2$b;", "Landroidx/collection/n2$b;", "list", "n0", "()I", "a", "b", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1548:1\n903#1,5:1549\n903#1,5:1554\n903#1,5:1559\n903#1,5:1564\n903#1,5:1572\n903#1,5:1577\n903#1,5:1582\n919#1,2:1604\n903#1,5:1613\n903#1,5:1618\n919#1,2:1624\n919#1,2:1628\n629#1:1631\n924#1,2:1634\n924#1,2:1641\n924#1,2:1661\n924#1,2:1670\n924#1,2:1673\n924#1,2:1677\n1864#2,3:1569\n1855#2:1623\n1856#2:1626\n1855#2:1672\n1856#2:1675\n231#3,3:1587\n200#3,7:1590\n211#3,3:1598\n214#3,2:1602\n217#3,6:1606\n234#3:1612\n231#3,3:1644\n200#3,7:1647\n211#3,3:1655\n214#3,2:1659\n217#3,6:1663\n234#3:1669\n1399#4:1597\n1270#4:1601\n1399#4:1654\n1270#4:1658\n1313#5:1627\n1314#5:1630\n1313#5:1676\n1314#5:1679\n84#6:1632\n287#6,4:1637\n292#6:1643\n80#6:1680\n80#6:1681\n80#6:1682\n80#6:1683\n80#6:1684\n80#6:1685\n13309#7:1633\n13310#7:1636\n1#8:1686\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n633#1:1549,5\n649#1:1554,5\n678#1:1559,5\n708#1:1564,5\n738#1:1572,5\n825#1:1577,5\n839#1:1582,5\n840#1:1604,2\n846#1:1613,5\n856#1:1618,5\n866#1:1624,2\n871#1:1628,2\n892#1:1631\n1020#1:1634,2\n1025#1:1641,2\n1030#1:1661,2\n1036#1:1670,2\n1042#1:1673,2\n1047#1:1677,2\n718#1:1569,3\n866#1:1623\n866#1:1626\n1042#1:1672\n1042#1:1675\n840#1:1587,3\n840#1:1590,7\n840#1:1598,3\n840#1:1602,2\n840#1:1606,6\n840#1:1612\n1030#1:1644,3\n1030#1:1647,7\n1030#1:1655,3\n1030#1:1659,2\n1030#1:1663,6\n1030#1:1669\n840#1:1597\n840#1:1601\n1030#1:1654\n1030#1:1658\n871#1:1627\n871#1:1630\n1047#1:1676\n1047#1:1679\n946#1:1632\n1025#1:1637,4\n1025#1:1643\n1061#1:1680\n1113#1:1681\n1130#1:1682\n1147#1:1683\n1164#1:1684\n1181#1:1685\n1020#1:1633\n1020#1:1636\n*E\n"})
public final class n2<E> extends z2<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private b<E> f6094c;

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/collection/n2$a;", "T", "", "", "list", "", "index", "<init>", "(Ljava/util/List;I)V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "hasPrevious", "nextIndex", "()I", "previous", "previousIndex", "element", "add", "(Ljava/lang/Object;)V", "set", "a", "Ljava/util/List;", "b", "I", "prevIndex", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a<T> implements ListIterator<T>, KMutableListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<T> f6095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6096b;

        public a(@qd.l List<T> list, int i10) {
            Intrinsics.p(list, "list");
            this.f6095a = list;
            this.f6096b = i10 - 1;
        }

        @Override // java.util.ListIterator
        public void add(T t10) {
            List<T> list = this.f6095a;
            int i10 = this.f6096b + 1;
            this.f6096b = i10;
            list.add(i10, t10);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f6096b < this.f6095a.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f6096b >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> list = this.f6095a;
            int i10 = this.f6096b + 1;
            this.f6096b = i10;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f6096b + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            List<T> list = this.f6095a;
            int i10 = this.f6096b;
            this.f6096b = i10 - 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f6096b;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f6095a.remove(this.f6096b);
            this.f6096b--;
        }

        @Override // java.util.ListIterator
        public void set(T t10) {
            this.f6095a.set(this.f6096b, t10);
        }
    }

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010+\n\u0002\b\u0013\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u001f\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\u001e\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b&\u0010\nJ\u001d\u0010'\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b'\u0010\u000eJ\u0017\u0010(\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b(\u0010\u0012J\u001d\u0010)\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b)\u0010\u000eJ \u0010*\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Landroidx/collection/n2$b;", "T", "", "Landroidx/collection/n2;", "objectList", "<init>", "(Landroidx/collection/n2;)V", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "add", "", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "()V", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "remove", "removeAll", "c", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "a", "Landroidx/collection/n2;", "b", "()I", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class b<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n2<T> f6097a;

        public b(@qd.l n2<T> objectList) {
            Intrinsics.p(objectList, "objectList");
            this.f6097a = objectList;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t10) {
            this.f6097a.a0(t10);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, @qd.l Collection<? extends T> elements) {
            Intrinsics.p(elements, "elements");
            return this.f6097a.c0(i10, elements);
        }

        public int b() {
            return this.f6097a.f6298b;
        }

        public T c(int i10) {
            a3.a(this, i10);
            return this.f6097a.J0(i10);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f6097a.l0();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f6097a.d(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@qd.l Collection<? extends Object> elements) {
            Intrinsics.p(elements, "elements");
            return this.f6097a.f(elements);
        }

        @Override // java.util.List
        public T get(int i10) {
            a3.a(this, i10);
            return this.f6097a.y(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f6097a.E(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f6097a.H();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @qd.l
        public Iterator<T> iterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f6097a.T(obj);
        }

        @Override // java.util.List
        @qd.l
        public ListIterator<T> listIterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i10) {
            return c(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@qd.l Collection<? extends Object> elements) {
            Intrinsics.p(elements, "elements");
            return this.f6097a.F0(elements);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@qd.l Collection<? extends Object> elements) {
            Intrinsics.p(elements, "elements");
            return this.f6097a.P0(elements);
        }

        @Override // java.util.List
        public T set(int i10, T t10) {
            a3.a(this, i10);
            return this.f6097a.S0(i10, t10);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f6097a.f6298b;
        }

        @Override // java.util.List
        @qd.l
        public List<T> subList(int i10, int i11) {
            a3.b(this, i10, i11);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.a(this);
        }

        @Override // java.util.List
        public void add(int i10, T t10) {
            this.f6097a.Z(i10, t10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@qd.l Collection<? extends T> elements) {
            Intrinsics.p(elements, "elements");
            return this.f6097a.g0(elements);
        }

        @Override // java.util.List
        @qd.l
        public ListIterator<T> listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f6097a.C0(obj);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] array) {
            Intrinsics.p(array, "array");
            return (T[]) CollectionToArray.b(this, array);
        }
    }

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010+\n\u0002\b\u0014\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\fJ\u001f\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ%\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\u001f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010#2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b'\u0010\fJ\u001d\u0010(\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010)\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u0013J\u001d\u0010*\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b*\u0010\u0010J \u0010+\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b+\u0010,J%\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u00100R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00104R\u0014\u00106\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00105¨\u00067"}, d2 = {"Landroidx/collection/n2$c;", "T", "", "list", "", "start", "end", "<init>", "(Ljava/util/List;II)V", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "add", "", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "()V", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "remove", "removeAll", "c", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "a", "Ljava/util/List;", "b", "I", "()I", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1548:1\n1855#2,2:1549\n1855#2,2:1551\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/MutableObjectList$SubList\n*L\n1345#1:1549,2\n1427#1:1551,2\n*E\n"})
    private static final class c<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<T> f6098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6100c;

        public c(@qd.l List<T> list, int i10, int i11) {
            Intrinsics.p(list, "list");
            this.f6098a = list;
            this.f6099b = i10;
            this.f6100c = i11;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t10) {
            List<T> list = this.f6098a;
            int i10 = this.f6100c;
            this.f6100c = i10 + 1;
            list.add(i10, t10);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, @qd.l Collection<? extends T> elements) {
            Intrinsics.p(elements, "elements");
            this.f6098a.addAll(i10 + this.f6099b, elements);
            this.f6100c = elements.size() + this.f6100c;
            return elements.size() > 0;
        }

        public int b() {
            return this.f6100c - this.f6099b;
        }

        public T c(int i10) {
            a3.a(this, i10);
            this.f6100c--;
            return this.f6098a.remove(i10 + this.f6099b);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.f6100c - 1;
            int i11 = this.f6099b;
            if (i11 <= i10) {
                while (true) {
                    this.f6098a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f6100c = this.f6099b;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.f6100c;
            for (int i11 = this.f6099b; i11 < i10; i11++) {
                if (Intrinsics.g(this.f6098a.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@qd.l Collection<? extends Object> elements) {
            Intrinsics.p(elements, "elements");
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public T get(int i10) {
            a3.a(this, i10);
            return this.f6098a.get(i10 + this.f6099b);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.f6100c;
            for (int i11 = this.f6099b; i11 < i10; i11++) {
                if (Intrinsics.g(this.f6098a.get(i11), obj)) {
                    return i11 - this.f6099b;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f6100c == this.f6099b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @qd.l
        public Iterator<T> iterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.f6100c - 1;
            int i11 = this.f6099b;
            if (i11 > i10) {
                return -1;
            }
            while (!Intrinsics.g(this.f6098a.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f6099b;
        }

        @Override // java.util.List
        @qd.l
        public ListIterator<T> listIterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i10) {
            return c(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@qd.l Collection<? extends Object> elements) {
            Intrinsics.p(elements, "elements");
            int i10 = this.f6100c;
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f6100c;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@qd.l Collection<? extends Object> elements) {
            Intrinsics.p(elements, "elements");
            int i10 = this.f6100c;
            int i11 = i10 - 1;
            int i12 = this.f6099b;
            if (i12 <= i11) {
                while (true) {
                    if (!elements.contains(this.f6098a.get(i11))) {
                        this.f6098a.remove(i11);
                        this.f6100c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f6100c;
        }

        @Override // java.util.List
        public T set(int i10, T t10) {
            a3.a(this, i10);
            return this.f6098a.set(i10 + this.f6099b, t10);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return b();
        }

        @Override // java.util.List
        @qd.l
        public List<T> subList(int i10, int i11) {
            a3.b(this, i10, i11);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.a(this);
        }

        @Override // java.util.List
        public void add(int i10, T t10) {
            this.f6098a.add(i10 + this.f6099b, t10);
            this.f6100c++;
        }

        @Override // java.util.List
        @qd.l
        public ListIterator<T> listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.f6100c;
            for (int i11 = this.f6099b; i11 < i10; i11++) {
                if (Intrinsics.g(this.f6098a.get(i11), obj)) {
                    this.f6098a.remove(i11);
                    this.f6100c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] array) {
            Intrinsics.p(array, "array");
            return (T[]) CollectionToArray.b(this, array);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@qd.l Collection<? extends T> elements) {
            Intrinsics.p(elements, "elements");
            this.f6098a.addAll(this.f6100c, elements);
            this.f6100c = elements.size() + this.f6100c;
            return elements.size() > 0;
        }
    }

    public n2() {
        this(0, 1, null);
    }

    private final void T0(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index ", i10, " must be in 0..");
        sbA.append(this.f6298b);
        r.f.e(sbA.toString());
        throw null;
    }

    public static /* synthetic */ void V0(n2 n2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = n2Var.f6298b;
        }
        n2Var.U0(i10);
    }

    public final void A0(@qd.l Sequence<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            a0(it.next());
        }
    }

    public final void B0(@qd.l E[] elements) {
        Intrinsics.p(elements, "elements");
        if (elements.length == 0) {
            return;
        }
        int length = this.f6298b + elements.length;
        Object[] objArr = this.f6297a;
        if (objArr.length < length) {
            M0(length, objArr);
        }
        ArraysKt.K0(elements, this.f6297a, this.f6298b, 0, 0, 12, null);
        this.f6298b += elements.length;
    }

    public final boolean C0(E e10) {
        int iE = E(e10);
        if (iE < 0) {
            return false;
        }
        J0(iE);
        return true;
    }

    public final boolean D0(@qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        o0(elements);
        return i10 != this.f6298b;
    }

    public final boolean E0(@qd.l j3<E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        p0(elements);
        return i10 != this.f6298b;
    }

    public final boolean F0(@qd.l Iterable<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        q0(elements);
        return i10 != this.f6298b;
    }

    public final boolean G0(@qd.l List<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        s0(elements);
        return i10 != this.f6298b;
    }

    public final boolean H0(@qd.l Sequence<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        t0(elements);
        return i10 != this.f6298b;
    }

    public final boolean I0(@qd.l E[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        for (E e10 : elements) {
            C0(e10);
        }
        return i10 != this.f6298b;
    }

    public final E J0(@androidx.annotation.g0(from = 0) int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f6298b)) {
            Y(i10);
            throw null;
        }
        Object[] objArr = this.f6297a;
        E e10 = (E) objArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.B0(objArr, objArr, i10, i10 + 1, i11);
        }
        int i12 = this.f6298b - 1;
        this.f6298b = i12;
        objArr[i12] = null;
        return e10;
    }

    public final void K0(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int i10 = this.f6298b;
        Object[] objArr = this.f6297a;
        int i11 = 0;
        IntRange intRangeW1 = RangesKt.W1(0, i10);
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ <= iL) {
            while (true) {
                objArr[iJ - i11] = objArr[iJ];
                if (predicate.invoke(objArr[iJ]).booleanValue()) {
                    i11++;
                }
                if (iJ == iL) {
                    break;
                } else {
                    iJ++;
                }
            }
        }
        ArraysKt.M1(objArr, null, i10 - i11, i10);
        this.f6298b -= i11;
    }

    public final void L0(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f6298b) || i11 < 0 || i11 > i12) {
            StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Start (", i10, ") and end (", i11, ") must be in 0..");
            sbA.append(this.f6298b);
            r.f.e(sbA.toString());
            throw null;
        }
        if (i11 < i10) {
            r.f.c("Start (" + i10 + ") is more than end (" + i11 + ')');
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                Object[] objArr = this.f6297a;
                ArraysKt.B0(objArr, objArr, i10, i11, i12);
            }
            int i13 = this.f6298b;
            int i14 = i13 - (i11 - i10);
            ArraysKt.M1(this.f6297a, null, i14, i13);
            this.f6298b = i14;
        }
    }

    @PublishedApi
    public final void M0(int i10, @qd.l Object[] oldContent) {
        Intrinsics.p(oldContent, "oldContent");
        int length = oldContent.length;
        Object[] objArr = new Object[Math.max(i10, (length * 3) / 2)];
        ArraysKt.B0(oldContent, objArr, 0, 0, length);
        this.f6297a = objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean N0(@qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        Object[] objArr = this.f6297a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.d(objArr[i11])) {
                J0(i11);
            }
        }
        return i10 != this.f6298b;
    }

    public final boolean O0(@qd.l Iterable<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        Object[] objArr = this.f6297a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!CollectionsKt.a2(elements, objArr[i11])) {
                J0(i11);
            }
        }
        return i10 != this.f6298b;
    }

    public final boolean P0(@qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        Object[] objArr = this.f6297a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.contains(objArr[i11])) {
                J0(i11);
            }
        }
        return i10 != this.f6298b;
    }

    public final boolean Q0(@qd.l Sequence<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        Object[] objArr = this.f6297a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!SequencesKt.D0(elements, objArr[i11])) {
                J0(i11);
            }
        }
        return i10 != this.f6298b;
    }

    public final boolean R0(@qd.l E[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        Object[] objArr = this.f6297a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (ArraysKt.ag(elements, objArr[i11]) < 0) {
                J0(i11);
            }
        }
        return i10 != this.f6298b;
    }

    public final E S0(@androidx.annotation.g0(from = 0) int i10, E e10) {
        if (i10 < 0 || i10 >= this.f6298b) {
            Y(i10);
            throw null;
        }
        Object[] objArr = this.f6297a;
        E e11 = (E) objArr[i10];
        objArr[i10] = e10;
        return e11;
    }

    public final void U0(int i10) {
        int iMax = Math.max(i10, this.f6298b);
        Object[] objArr = this.f6297a;
        if (objArr.length > iMax) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, iMax);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f6297a = objArrCopyOf;
        }
    }

    public final void Z(@androidx.annotation.g0(from = 0) int i10, E e10) {
        int i11;
        if (i10 < 0 || i10 > (i11 = this.f6298b)) {
            T0(i10);
            throw null;
        }
        int i12 = i11 + 1;
        Object[] objArr = this.f6297a;
        if (objArr.length < i12) {
            M0(i12, objArr);
        }
        Object[] objArr2 = this.f6297a;
        int i13 = this.f6298b;
        if (i10 != i13) {
            ArraysKt.B0(objArr2, objArr2, i10 + 1, i10, i13);
        }
        objArr2[i10] = e10;
        this.f6298b++;
    }

    public final boolean a0(E e10) {
        int i10 = this.f6298b + 1;
        Object[] objArr = this.f6297a;
        if (objArr.length < i10) {
            M0(i10, objArr);
        }
        Object[] objArr2 = this.f6297a;
        int i11 = this.f6298b;
        objArr2[i11] = e10;
        this.f6298b = i11 + 1;
        return true;
    }

    public final boolean b0(@androidx.annotation.g0(from = 0) int i10, @qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > this.f6298b) {
            T0(i10);
            throw null;
        }
        if (elements.H()) {
            return false;
        }
        int i11 = this.f6298b + elements.f6298b;
        Object[] objArr = this.f6297a;
        if (objArr.length < i11) {
            M0(i11, objArr);
        }
        Object[] objArr2 = this.f6297a;
        int i12 = this.f6298b;
        if (i10 != i12) {
            ArraysKt.B0(objArr2, objArr2, elements.f6298b + i10, i10, i12);
        }
        ArraysKt.B0(elements.f6297a, objArr2, i10, 0, elements.f6298b);
        this.f6298b += elements.f6298b;
        return true;
    }

    @Override // androidx.collection.z2
    @qd.l
    public List<E> c() {
        return k0();
    }

    public final boolean c0(@androidx.annotation.g0(from = 0) int i10, @qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > this.f6298b) {
            T0(i10);
            throw null;
        }
        int i11 = 0;
        if (elements.isEmpty()) {
            return false;
        }
        int size = elements.size() + this.f6298b;
        Object[] objArr = this.f6297a;
        if (objArr.length < size) {
            M0(size, objArr);
        }
        Object[] objArr2 = this.f6297a;
        if (i10 != this.f6298b) {
            ArraysKt.B0(objArr2, objArr2, elements.size() + i10, i10, this.f6298b);
        }
        for (Object obj : elements) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            objArr2[i11 + i10] = obj;
            i11 = i12;
        }
        this.f6298b = elements.size() + this.f6298b;
        return true;
    }

    public final boolean d0(@androidx.annotation.g0(from = 0) int i10, @qd.l E[] elements) {
        int i11;
        Intrinsics.p(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.f6298b)) {
            T0(i10);
            throw null;
        }
        if (elements.length == 0) {
            return false;
        }
        int length = i11 + elements.length;
        Object[] objArr = this.f6297a;
        if (objArr.length < length) {
            M0(length, objArr);
        }
        Object[] objArr2 = this.f6297a;
        int i12 = this.f6298b;
        if (i10 != i12) {
            ArraysKt.B0(objArr2, objArr2, elements.length + i10, i10, i12);
        }
        ArraysKt.K0(elements, objArr2, i10, 0, 0, 12, null);
        this.f6298b += elements.length;
        return true;
    }

    public final boolean e0(@qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        v0(elements);
        return i10 != this.f6298b;
    }

    public final boolean f0(@qd.l j3<E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        w0(elements);
        return i10 != this.f6298b;
    }

    public final boolean g0(@qd.l Iterable<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        x0(elements);
        return i10 != this.f6298b;
    }

    public final boolean h0(@qd.l List<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        z0(elements);
        return i10 != this.f6298b;
    }

    public final boolean i0(@qd.l Sequence<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        A0(elements);
        return i10 != this.f6298b;
    }

    public final boolean j0(@qd.l E[] elements) {
        Intrinsics.p(elements, "elements");
        int i10 = this.f6298b;
        B0(elements);
        return i10 != this.f6298b;
    }

    @qd.l
    public final List<E> k0() {
        b<E> bVar = this.f6094c;
        if (bVar != null) {
            return bVar;
        }
        b<E> bVar2 = new b<>(this);
        this.f6094c = bVar2;
        return bVar2;
    }

    public final void l0() {
        ArraysKt.M1(this.f6297a, null, 0, this.f6298b);
        this.f6298b = 0;
    }

    public final void m0(int i10) {
        Object[] objArr = this.f6297a;
        if (objArr.length < i10) {
            M0(i10, objArr);
        }
    }

    public final int n0() {
        return this.f6297a.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(@qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        Object[] objArr = elements.f6297a;
        int i10 = elements.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            C0(objArr[i11]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(@qd.l j3<E> elements) {
        Intrinsics.p(elements, "elements");
        Object[] objArr = elements.f6033b;
        long[] jArr = elements.f6032a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C0(objArr[(i10 << 3) + i12]);
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void q0(@qd.l Iterable<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            C0(it.next());
        }
    }

    public final void r0(E e10) {
        C0(e10);
    }

    public final void s0(@qd.l List<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int size = elements.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0(elements.get(i10));
        }
    }

    public final void t0(@qd.l Sequence<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            C0(it.next());
        }
    }

    public final void u0(@qd.l E[] elements) {
        Intrinsics.p(elements, "elements");
        for (E e10 : elements) {
            C0(e10);
        }
    }

    public final void v0(@qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        if (elements.H()) {
            return;
        }
        int i10 = this.f6298b + elements.f6298b;
        Object[] objArr = this.f6297a;
        if (objArr.length < i10) {
            M0(i10, objArr);
        }
        ArraysKt.B0(elements.f6297a, this.f6297a, this.f6298b, 0, elements.f6298b);
        this.f6298b += elements.f6298b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(@qd.l j3<E> elements) {
        Intrinsics.p(elements, "elements");
        if (elements.r()) {
            return;
        }
        int i10 = this.f6298b + elements.f6035d;
        Object[] objArr = this.f6297a;
        if (objArr.length < i10) {
            M0(i10, objArr);
        }
        Object[] objArr2 = elements.f6033b;
        long[] jArr = elements.f6032a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j10 = jArr[i11];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128) {
                        a0(objArr2[(i11 << 3) + i13]);
                    }
                    j10 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final void x0(@qd.l Iterable<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            a0(it.next());
        }
    }

    public final void y0(E e10) {
        a0(e10);
    }

    public final void z0(@qd.l List<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        int i10 = this.f6298b;
        int size = elements.size() + i10;
        Object[] objArr = this.f6297a;
        if (objArr.length < size) {
            M0(size, objArr);
        }
        Object[] objArr2 = this.f6297a;
        int size2 = elements.size();
        for (int i11 = 0; i11 < size2; i11++) {
            objArr2[i11 + i10] = elements.get(i11);
        }
        this.f6298b = elements.size() + this.f6298b;
    }

    public n2(int i10) {
        super(i10, null);
    }

    public n2(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        super((i11 & 1) != 0 ? 16 : i10, null);
    }
}