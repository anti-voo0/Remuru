package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import org.objectweb.asm.signature.b;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MapBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001b*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\f\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001BG\b\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0002\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0002\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0001\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0001\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0013J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00028\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u001eH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u0013J\u0017\u0010.\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010 J\u0017\u0010/\u001a\u00020\f2\u0006\u0010%\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u0010'J\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00028\u0001H\u0002¢\u0006\u0004\b1\u0010'J\u0017\u00103\u001a\u00020\u00182\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0013J\u0017\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u0013J\u001f\u00108\u001a\u00020\u001e2\u000e\u00107\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u000306H\u0002¢\u0006\u0004\b8\u00109J#\u0010<\u001a\u00020\u001e2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:H\u0002¢\u0006\u0004\b<\u0010=J)\u0010@\u001a\u00020\u001e2\u0018\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:0>H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000106¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u001eH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u001e2\u0006\u0010%\u001a\u00028\u0000H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u001e2\u0006\u00100\u001a\u00028\u0001H\u0016¢\u0006\u0004\bH\u0010GJ\u001a\u0010I\u001a\u0004\u0018\u00018\u00012\u0006\u0010%\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u0004\u0018\u00018\u00012\u0006\u0010%\u001a\u00028\u00002\u0006\u00100\u001a\u00028\u0001H\u0016¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u00020\u00182\u0014\u0010?\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000106H\u0016¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00018\u00012\u0006\u0010%\u001a\u00028\u0000H\u0016¢\u0006\u0004\bO\u0010JJ\u000f\u0010P\u001a\u00020\u0018H\u0016¢\u0006\u0004\bP\u0010\u0011J\u001a\u0010Q\u001a\u00020\u001e2\b\u00107\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\bQ\u0010GJ\u000f\u0010R\u001a\u00020\fH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010W\u001a\u00020\f2\u0006\u0010%\u001a\u00028\u0000H\u0000¢\u0006\u0004\bW\u0010'J\u0017\u0010X\u001a\u00020\u001e2\u0006\u0010%\u001a\u00028\u0000H\u0000¢\u0006\u0004\bX\u0010GJ#\u0010Y\u001a\u00020\u001e2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:H\u0000¢\u0006\u0004\bY\u0010=J\u001b\u0010Z\u001a\u00020\u001e2\n\u0010B\u001a\u0006\u0012\u0002\b\u00030>H\u0000¢\u0006\u0004\bZ\u0010AJ#\u0010[\u001a\u00020\u001e2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010:H\u0000¢\u0006\u0004\b[\u0010=J\u0017\u0010]\u001a\u00020\u001e2\u0006\u0010\\\u001a\u00028\u0001H\u0000¢\u0006\u0004\b]\u0010GJ\u001b\u0010_\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010^H\u0000¢\u0006\u0004\b_\u0010`J\u001b\u0010b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010aH\u0000¢\u0006\u0004\bb\u0010cJ\u001b\u0010e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010dH\u0000¢\u0006\u0004\be\u0010fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010kR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010.R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010.R\u0016\u0010p\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010.R\u0016\u0010r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010.R$\u0010t\u001a\u00020\f2\u0006\u00100\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\bs\u0010SR\u001e\u0010w\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010vR\u001e\u0010{\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR$\u0010~\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010}R&\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u001e8\u0000@BX\u0080\u000e¢\u0006\r\n\u0004\bB\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010ER\u0016\u0010\u0083\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010SR\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0088\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R+\u0010\u008e\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u008c\u00010\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u0086\u0001R\u0016\u0010\u0090\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010S¨\u0006\u0097\u0001"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "keysArray", "valuesArray", "", "presenceArray", "hashArray", "", "maxProbeDistance", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "J", "(Ljava/io/ObjectInputStream;)V", "n", "t", "extraCapacity", "", "S", "(I)Z", "minCapacity", "s", "l", "()[Ljava/lang/Object;", "key", "D", "(Ljava/lang/Object;)I", "updateHashArray", "o", "(Z)V", "newHashSize", "L", "i", "I", "v", "value", "w", "index", "N", "removedHash", "O", "", "other", "r", "(Ljava/util/Map;)Z", "", "entry", "H", "(Ljava/util/Map$Entry;)Z", "", "from", "G", "(Ljava/util/Collection;)Z", "m", "()Ljava/util/Map;", "isEmpty", "()Z", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "j", "P", "q", "p", "M", "element", "R", "Lkotlin/collections/builders/MapBuilder$KeysItr;", "F", "()Lkotlin/collections/builders/MapBuilder$KeysItr;", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "U", "()Lkotlin/collections/builders/MapBuilder$ValuesItr;", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "u", "()Lkotlin/collections/builders/MapBuilder$EntriesItr;", "a", "[Ljava/lang/Object;", "b", "c", "[I", "d", "e", "f", "g", "hashShift", "h", "modCount", "B", "size", "Lkotlin/collections/builders/MapBuilderKeys;", "Lkotlin/collections/builders/MapBuilderKeys;", "keysView", "Lkotlin/collections/builders/MapBuilderValues;", "k", "Lkotlin/collections/builders/MapBuilderValues;", "valuesView", "Lkotlin/collections/builders/MapBuilderEntries;", "Lkotlin/collections/builders/MapBuilderEntries;", "entriesView", "Z", "E", "isReadOnly", "z", "hashSize", "", "A", "()Ljava/util/Set;", "keys", "", "C", "()Ljava/util/Collection;", "values", "", "y", "entries", "x", "capacity", "Companion", "Itr", "KeysItr", "ValuesItr", "EntriesItr", "EntryRef", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,751:1\n1#2:752\n*E\n"})
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    public static final Companion f107921n = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f107922o = -1640531527;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f107923p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f107924q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f107925r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @l
    private static final MapBuilder f107926s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private K[] f107927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private V[] f107928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private int[] f107929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private int[] f107930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f107931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f107932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f107933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f107934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f107935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private MapBuilderKeys<K> f107936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private MapBuilderValues<V> f107937k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m
    private MapBuilderEntries<K, V> f107938l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f107939m;

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "", "capacity", "c", "(I)I", "hashSize", "d", "Lkotlin/collections/builders/MapBuilder;", "", "Empty", "Lkotlin/collections/builders/MapBuilder;", "e", "()Lkotlin/collections/builders/MapBuilder;", "MAGIC", "I", "INITIAL_CAPACITY", "INITIAL_MAX_PROBE_DISTANCE", "TOMBSTONE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i10) {
            if (i10 < 1) {
                i10 = 1;
            }
            return Integer.highestOneBit(i10 * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        @l
        public final MapBuilder e() {
            return MapBuilder.f107926s;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0004B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "i", "()Lkotlin/collections/builders/MapBuilder$EntryRef;", "", "l", "()I", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "", "j", "(Ljava/lang/StringBuilder;)V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntriesItr(@l MapBuilder<K, V> map) {
            super(map);
            Intrinsics.p(map, "map");
        }

        @Override // java.util.Iterator
        @l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public EntryRef<K, V> next() {
            a();
            if (b() >= ((MapBuilder) d()).f107932f) {
                throw new NoSuchElementException();
            }
            int iB = b();
            g(iB + 1);
            h(iB);
            EntryRef<K, V> entryRef = new EntryRef<>(d(), c());
            e();
            return entryRef;
        }

        public final void j(@l StringBuilder sb2) {
            Intrinsics.p(sb2, "sb");
            if (b() >= ((MapBuilder) d()).f107932f) {
                throw new NoSuchElementException();
            }
            int iB = b();
            g(iB + 1);
            h(iB);
            Object obj = ((MapBuilder) d()).f107927a[c()];
            if (obj == d()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append(b.f117579d);
            Object[] objArr = ((MapBuilder) d()).f107928b;
            Intrinsics.m(objArr);
            Object obj2 = objArr[c()];
            if (obj2 == d()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            e();
        }

        public final int l() {
            if (b() >= ((MapBuilder) d()).f107932f) {
                throw new NoSuchElementException();
            }
            int iB = b();
            g(iB + 1);
            h(iB);
            Object obj = ((MapBuilder) d()).f107927a[c()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = ((MapBuilder) d()).f107928b;
            Intrinsics.m(objArr);
            Object obj2 = objArr[c()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            e();
            return iHashCode2;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00028\u00032\u0006\u0010\r\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010!\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, d2 = {"Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", "V", "", "Lkotlin/collections/builders/MapBuilder;", "map", "", "index", "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "", "a", "()V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/collections/builders/MapBuilder;", "b", "I", "c", "expectedModCount", "getKey", "()Ljava/lang/Object;", "key", "getValue", "value", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final MapBuilder<K, V> f107940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f107941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f107942c;

        public EntryRef(@l MapBuilder<K, V> map, int i10) {
            Intrinsics.p(map, "map");
            this.f107940a = map;
            this.f107941b = i10;
            this.f107942c = ((MapBuilder) map).f107934h;
        }

        private final void a() {
            if (((MapBuilder) this.f107940a).f107934h != this.f107942c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(@m Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.g(entry.getKey(), getKey()) && Intrinsics.g(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            a();
            return (K) ((MapBuilder) this.f107940a).f107927a[this.f107941b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            a();
            Object[] objArr = ((MapBuilder) this.f107940a).f107928b;
            Intrinsics.m(objArr);
            return (V) objArr[this.f107941b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            a();
            this.f107940a.n();
            Object[] objArrL = this.f107940a.l();
            int i10 = this.f107941b;
            V v11 = (V) objArrL[i10];
            objArrL[i10] = v10;
            return v11;
        }

        @l
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append(b.f117579d);
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\nR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u001e"}, d2 = {"Lkotlin/collections/builders/MapBuilder$Itr;", "K", "V", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "", "e", "()V", "", "hasNext", "()Z", "remove", "a", "Lkotlin/collections/builders/MapBuilder;", "d", "()Lkotlin/collections/builders/MapBuilder;", "", "b", "I", "()I", "g", "(I)V", "index", "c", "h", "lastIndex", "expectedModCount", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapBuilder.kt\nkotlin/collections/builders/MapBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,751:1\n1#2:752\n*E\n"})
    public static class Itr<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final MapBuilder<K, V> f107943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f107944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f107945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f107946d;

        public Itr(@l MapBuilder<K, V> map) {
            Intrinsics.p(map, "map");
            this.f107943a = map;
            this.f107945c = -1;
            this.f107946d = ((MapBuilder) map).f107934h;
            e();
        }

        public final void a() {
            if (((MapBuilder) this.f107943a).f107934h != this.f107946d) {
                throw new ConcurrentModificationException();
            }
        }

        public final int b() {
            return this.f107944b;
        }

        public final int c() {
            return this.f107945c;
        }

        @l
        public final MapBuilder<K, V> d() {
            return this.f107943a;
        }

        public final void e() {
            while (this.f107944b < ((MapBuilder) this.f107943a).f107932f) {
                int[] iArr = ((MapBuilder) this.f107943a).f107929c;
                int i10 = this.f107944b;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.f107944b = i10 + 1;
                }
            }
        }

        public final void g(int i10) {
            this.f107944b = i10;
        }

        public final void h(int i10) {
            this.f107945c = i10;
        }

        public final boolean hasNext() {
            return this.f107944b < ((MapBuilder) this.f107943a).f107932f;
        }

        public final void remove() {
            a();
            if (this.f107945c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f107943a.n();
            this.f107943a.N(this.f107945c);
            this.f107945c = -1;
            this.f107946d = ((MapBuilder) this.f107943a).f107934h;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeysItr(@l MapBuilder<K, V> map) {
            super(map);
            Intrinsics.p(map, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            a();
            if (b() >= ((MapBuilder) d()).f107932f) {
                throw new NoSuchElementException();
            }
            int iB = b();
            g(iB + 1);
            h(iB);
            K k10 = (K) ((MapBuilder) d()).f107927a[c()];
            e();
            return k10;
        }
    }

    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValuesItr(@l MapBuilder<K, V> map) {
            super(map);
            Intrinsics.p(map, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            a();
            if (b() >= ((MapBuilder) d()).f107932f) {
                throw new NoSuchElementException();
            }
            int iB = b();
            g(iB + 1);
            h(iB);
            Object[] objArr = ((MapBuilder) d()).f107928b;
            Intrinsics.m(objArr);
            V v10 = (V) objArr[c()];
            e();
            return v10;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.f107939m = true;
        f107926s = mapBuilder;
    }

    private MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f107927a = kArr;
        this.f107928b = vArr;
        this.f107929c = iArr;
        this.f107930d = iArr2;
        this.f107931e = i10;
        this.f107932f = i11;
        this.f107933g = f107921n.d(iArr2.length);
    }

    private final int D(K k10) {
        return ((k10 != null ? k10.hashCode() : 0) * f107922o) >>> this.f107933g;
    }

    private final boolean G(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        t(collection.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = collection.iterator();
        while (it.hasNext()) {
            if (H(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean H(Map.Entry<? extends K, ? extends V> entry) {
        int iJ = j(entry.getKey());
        V[] vArrL = l();
        if (iJ >= 0) {
            vArrL[iJ] = entry.getValue();
            return true;
        }
        int i10 = (-iJ) - 1;
        if (Intrinsics.g(entry.getValue(), vArrL[i10])) {
            return false;
        }
        vArrL[i10] = entry.getValue();
        return true;
    }

    private final boolean I(int i10) {
        int iD = D(this.f107927a[i10]);
        int i11 = this.f107931e;
        while (true) {
            int[] iArr = this.f107930d;
            if (iArr[iD] == 0) {
                iArr[iD] = i10 + 1;
                this.f107929c[i10] = iD;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iD = iD == 0 ? iArr.length - 1 : iD - 1;
        }
    }

    private final void J(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final void K() {
        this.f107934h++;
    }

    private final void L(int i10) {
        K();
        int i11 = 0;
        if (this.f107932f > this.f107935i) {
            o(false);
        }
        this.f107930d = new int[i10];
        this.f107933g = f107921n.d(i10);
        while (i11 < this.f107932f) {
            int i12 = i11 + 1;
            if (!I(i11)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(int i10) {
        ListBuilderKt.f(this.f107927a, i10);
        V[] vArr = this.f107928b;
        if (vArr != null) {
            vArr[i10] = null;
        }
        O(this.f107929c[i10]);
        this.f107929c[i10] = -1;
        this.f107935i--;
        K();
    }

    private final void O(int i10) {
        int i11 = this.f107931e * 2;
        int length = this.f107930d.length / 2;
        if (i11 > length) {
            i11 = length;
        }
        int i12 = i11;
        int i13 = 0;
        int i14 = i10;
        do {
            i10 = i10 == 0 ? this.f107930d.length - 1 : i10 - 1;
            i13++;
            if (i13 > this.f107931e) {
                this.f107930d[i14] = 0;
                return;
            }
            int[] iArr = this.f107930d;
            int i15 = iArr[i10];
            if (i15 == 0) {
                iArr[i14] = 0;
                return;
            }
            if (i15 < 0) {
                iArr[i14] = -1;
            } else {
                int i16 = i15 - 1;
                int iD = D(this.f107927a[i16]) - i10;
                int[] iArr2 = this.f107930d;
                if ((iD & (iArr2.length - 1)) >= i13) {
                    iArr2[i14] = i15;
                    this.f107929c[i16] = i14;
                }
                i12--;
            }
            i14 = i10;
            i13 = 0;
            i12--;
        } while (i12 >= 0);
        this.f107930d[i14] = -1;
    }

    private final boolean S(int i10) {
        K[] kArr = this.f107927a;
        int length = kArr.length;
        int i11 = this.f107932f;
        int i12 = length - i11;
        int i13 = i11 - this.f107935i;
        return i12 < i10 && i12 + i13 >= i10 && i13 >= kArr.length / 4;
    }

    private final Object V() throws NotSerializableException {
        if (this.f107939m) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V[] l() {
        V[] vArr = this.f107928b;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) ListBuilderKt.d(this.f107927a.length);
        this.f107928b = vArr2;
        return vArr2;
    }

    private final void o(boolean z10) {
        int i10;
        V[] vArr = this.f107928b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f107932f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f107929c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                K[] kArr = this.f107927a;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f107930d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        ListBuilderKt.g(this.f107927a, i12, i10);
        if (vArr != null) {
            ListBuilderKt.g(vArr, i12, this.f107932f);
        }
        this.f107932f = i12;
    }

    private final boolean r(Map<?, ?> map) {
        return this.f107935i == map.size() && p(map.entrySet());
    }

    private final void s(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        K[] kArr = this.f107927a;
        if (i10 > kArr.length) {
            int iE = AbstractList.f107797a.e(kArr.length, i10);
            this.f107927a = (K[]) ListBuilderKt.e(this.f107927a, iE);
            V[] vArr = this.f107928b;
            this.f107928b = vArr != null ? (V[]) ListBuilderKt.e(vArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f107929c, iE);
            Intrinsics.o(iArrCopyOf, "copyOf(...)");
            this.f107929c = iArrCopyOf;
            int iC = f107921n.c(iE);
            if (iC > this.f107930d.length) {
                L(iC);
            }
        }
    }

    private final void t(int i10) {
        if (S(i10)) {
            o(true);
        } else {
            s(this.f107932f + i10);
        }
    }

    private final int v(K k10) {
        int iD = D(k10);
        int i10 = this.f107931e;
        while (true) {
            int i11 = this.f107930d[iD];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics.g(this.f107927a[i12], k10)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iD = iD == 0 ? this.f107930d.length - 1 : iD - 1;
        }
    }

    private final int w(V v10) {
        int i10 = this.f107932f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f107929c[i10] >= 0) {
                V[] vArr = this.f107928b;
                Intrinsics.m(vArr);
                if (Intrinsics.g(vArr[i10], v10)) {
                    return i10;
                }
            }
        }
    }

    private final int z() {
        return this.f107930d.length;
    }

    @l
    public Set<K> A() {
        MapBuilderKeys<K> mapBuilderKeys = this.f107936j;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys<K> mapBuilderKeys2 = new MapBuilderKeys<>(this);
        this.f107936j = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    public int B() {
        return this.f107935i;
    }

    @l
    public Collection<V> C() {
        MapBuilderValues<V> mapBuilderValues = this.f107937k;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues<V> mapBuilderValues2 = new MapBuilderValues<>(this);
        this.f107937k = mapBuilderValues2;
        return mapBuilderValues2;
    }

    public final boolean E() {
        return this.f107939m;
    }

    @l
    public final KeysItr<K, V> F() {
        return new KeysItr<>(this);
    }

    public final boolean M(@l Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.p(entry, "entry");
        n();
        int iV = v(entry.getKey());
        if (iV < 0) {
            return false;
        }
        V[] vArr = this.f107928b;
        Intrinsics.m(vArr);
        if (!Intrinsics.g(vArr[iV], entry.getValue())) {
            return false;
        }
        N(iV);
        return true;
    }

    public final boolean P(K k10) {
        n();
        int iV = v(k10);
        if (iV < 0) {
            return false;
        }
        N(iV);
        return true;
    }

    public final boolean R(V v10) {
        n();
        int iW = w(v10);
        if (iW < 0) {
            return false;
        }
        N(iW);
        return true;
    }

    @l
    public final ValuesItr<K, V> U() {
        return new ValuesItr<>(this);
    }

    @Override // java.util.Map
    public void clear() {
        n();
        int i10 = this.f107932f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f107929c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f107930d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        ListBuilderKt.g(this.f107927a, 0, this.f107932f);
        V[] vArr = this.f107928b;
        if (vArr != null) {
            ListBuilderKt.g(vArr, 0, this.f107932f);
        }
        this.f107935i = 0;
        this.f107932f = 0;
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return v(obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return w(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return y();
    }

    @Override // java.util.Map
    public boolean equals(@m Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && r((Map) obj);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @m
    public V get(Object obj) {
        int iV = v(obj);
        if (iV < 0) {
            return null;
        }
        V[] vArr = this.f107928b;
        Intrinsics.m(vArr);
        return vArr[iV];
    }

    @Override // java.util.Map
    public int hashCode() {
        EntriesItr entriesItr = new EntriesItr(this);
        int iL = 0;
        while (entriesItr.hasNext()) {
            iL += entriesItr.l();
        }
        return iL;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f107935i == 0;
    }

    public final int j(K k10) {
        n();
        while (true) {
            int iD = D(k10);
            int i10 = this.f107931e * 2;
            int length = this.f107930d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.f107930d;
                int i12 = iArr[iD];
                if (i12 <= 0) {
                    int i13 = this.f107932f;
                    K[] kArr = this.f107927a;
                    if (i13 < kArr.length) {
                        int i14 = i13 + 1;
                        this.f107932f = i14;
                        kArr[i13] = k10;
                        this.f107929c[i13] = iD;
                        iArr[iD] = i14;
                        this.f107935i++;
                        K();
                        if (i11 > this.f107931e) {
                            this.f107931e = i11;
                        }
                        return i13;
                    }
                    t(1);
                } else {
                    if (Intrinsics.g(this.f107927a[i12 - 1], k10)) {
                        return -i12;
                    }
                    i11++;
                    if (i11 > i10) {
                        L(this.f107930d.length * 2);
                        break;
                    }
                    iD = iD == 0 ? this.f107930d.length - 1 : iD - 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return A();
    }

    @l
    public final Map<K, V> m() {
        n();
        this.f107939m = true;
        if (this.f107935i > 0) {
            return this;
        }
        MapBuilder mapBuilder = f107926s;
        Intrinsics.n(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    public final void n() {
        if (this.f107939m) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean p(@l Collection<?> m10) {
        Intrinsics.p(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!q((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    @m
    public V put(K k10, V v10) {
        n();
        int iJ = j(k10);
        V[] vArrL = l();
        if (iJ >= 0) {
            vArrL[iJ] = v10;
            return null;
        }
        int i10 = (-iJ) - 1;
        V v11 = vArrL[i10];
        vArrL[i10] = v10;
        return v11;
    }

    @Override // java.util.Map
    public void putAll(@l Map<? extends K, ? extends V> from) {
        Intrinsics.p(from, "from");
        n();
        G(from.entrySet());
    }

    public final boolean q(@l Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.p(entry, "entry");
        int iV = v(entry.getKey());
        if (iV < 0) {
            return false;
        }
        V[] vArr = this.f107928b;
        Intrinsics.m(vArr);
        return Intrinsics.g(vArr[iV], entry.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @m
    public V remove(Object obj) {
        n();
        int iV = v(obj);
        if (iV < 0) {
            return null;
        }
        V[] vArr = this.f107928b;
        Intrinsics.m(vArr);
        V v10 = vArr[iV];
        N(iV);
        return v10;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f107935i;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f107935i * 3) + 2);
        sb2.append("{");
        EntriesItr entriesItr = new EntriesItr(this);
        int i10 = 0;
        while (entriesItr.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            entriesItr.j(sb2);
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @l
    public final EntriesItr<K, V> u() {
        return new EntriesItr<>(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return C();
    }

    public final int x() {
        return this.f107927a.length;
    }

    @l
    public Set<Map.Entry<K, V>> y() {
        MapBuilderEntries<K, V> mapBuilderEntries = this.f107938l;
        if (mapBuilderEntries != null) {
            return mapBuilderEntries;
        }
        MapBuilderEntries<K, V> mapBuilderEntries2 = new MapBuilderEntries<>(this);
        this.f107938l = mapBuilderEntries2;
        return mapBuilderEntries2;
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i10) {
        this(ListBuilderKt.d(i10), null, new int[i10], new int[f107921n.c(i10)], 2, 0);
    }
}