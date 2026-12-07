package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0016\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000 a*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003Y\\bB\u0011\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u0017\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0001\u0010\u000bJ\u001b\u0010\u0019\u001a\u00020\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u001dJ5\u0010+\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u00100J\u0018\u00102\u001a\u00028\u00002\u0006\u00101\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b2\u0010&J \u00103\u001a\u00028\u00002\u0006\u00101\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b7\u00106J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00028\u000008H\u0096\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000;H\u0016¢\u0006\u0004\b<\u0010=J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000;2\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010>J\u0017\u0010?\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010?\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u0010 J\u001d\u0010A\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\bA\u0010BJ%\u0010A\u001a\u00020\u00182\u0006\u00101\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\bA\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010\u0011J\u0017\u0010E\u001a\u00028\u00002\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010&J\u0017\u0010F\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bF\u0010@J\u001d\u0010G\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\bG\u0010BJ\u001d\u0010H\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\bH\u0010BJ%\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bK\u0010LJ)\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00010N\"\u0004\b\u0001\u0010M2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0NH\u0016¢\u0006\u0004\bP\u0010RJ\u001a\u0010S\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\bS\u0010@J\u000f\u0010T\u001a\u00020\bH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u0010R\u0016\u0010_\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010^R\u0014\u0010`\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010U¨\u0006c"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "initialCapacity", "<init>", "(I)V", "", "Q", "()Ljava/lang/Object;", "", "I", "()V", "z", "n", "F", "minCapacity", "", "other", "", "B", "(Ljava/util/List;)Z", "i", "G", "(II)V", "element", "w", "(ILjava/lang/Object;)V", "", "elements", "t", "(ILjava/util/Collection;I)V", "J", "(I)Ljava/lang/Object;", "rangeOffset", "rangeLength", "M", "retain", "O", "(IILjava/util/Collection;Z)I", "x", "()Ljava/util/List;", "isEmpty", "()Z", "index", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "clear", "c", "remove", "removeAll", "retainAll", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "[Ljava/lang/Object;", "backing", "b", "length", "Z", "isReadOnly", "size", "d", "BuilderSubList", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final a f107903d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final ListBuilder f107904e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private E[] f107905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f107906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f107907c;

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0014\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00010\u00052\u00060\u0006j\u0002`\u0007:\u0001\\BC\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u001b\u0010!\u001a\u00020 2\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00028\u0001H\u0002¢\u0006\u0004\b%\u0010&J-\u0010)\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00028\u00012\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010\u0001\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0001\u0010/J5\u00101\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'2\u0006\u00100\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020 H\u0016¢\u0006\u0004\b3\u00104J\u0018\u00106\u001a\u00028\u00012\u0006\u00105\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b6\u0010,J \u00107\u001a\u00028\u00012\u0006\u00105\u001a\u00020\n2\u0006\u0010$\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\n2\u0006\u0010$\u001a\u00028\u0001H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\n2\u0006\u0010$\u001a\u00028\u0001H\u0016¢\u0006\u0004\b;\u0010:J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00010<H\u0096\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00010?2\u0006\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010BJ\u0017\u0010C\u001a\u00020 2\u0006\u0010$\u001a\u00028\u0001H\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010C\u001a\u00020\u00172\u0006\u00105\u001a\u00020\n2\u0006\u0010$\u001a\u00028\u0001H\u0016¢\u0006\u0004\bC\u0010&J\u001d\u0010E\u001a\u00020 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'H\u0016¢\u0006\u0004\bE\u0010FJ%\u0010E\u001a\u00020 2\u0006\u00105\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'H\u0016¢\u0006\u0004\bE\u0010GJ\u000f\u0010H\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010\u001bJ\u0017\u0010I\u001a\u00028\u00012\u0006\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010,J\u0017\u0010J\u001a\u00020 2\u0006\u0010$\u001a\u00028\u0001H\u0016¢\u0006\u0004\bJ\u0010DJ\u001d\u0010K\u001a\u00020 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'H\u0016¢\u0006\u0004\bK\u0010FJ\u001d\u0010L\u001a\u00020 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010'H\u0016¢\u0006\u0004\bL\u0010FJ%\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010PJ)\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00020\b\"\u0004\b\u0002\u0010Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00020\bH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\bH\u0016¢\u0006\u0004\bS\u0010UJ\u001a\u0010V\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\bV\u0010DJ\u000f\u0010W\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010_R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u00104R\u0014\u0010f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010X¨\u0006g"}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "backing", "", "offset", "length", "parent", "Lkotlin/collections/builders/ListBuilder;", "root", "<init>", "([Ljava/lang/Object;IILkotlin/collections/builders/ListBuilder$BuilderSubList;Lkotlin/collections/builders/ListBuilder;)V", "", "G", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "input", "", "x", "(Ljava/io/ObjectInputStream;)V", "z", "()V", "q", "s", "", "other", "", "t", "(Ljava/util/List;)Z", "i", "element", "o", "(ILjava/lang/Object;)V", "", "elements", "n", "(ILjava/util/Collection;I)V", "B", "(I)Ljava/lang/Object;", "rangeOffset", "rangeLength", "(II)V", "retain", "F", "(IILjava/util/Collection;Z)I", "isEmpty", "()Z", "index", "get", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "clear", "c", "remove", "removeAll", "retainAll", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "T", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "[Ljava/lang/Object;", "b", "I", "d", "Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "e", "Lkotlin/collections/builders/ListBuilder;", "w", "isReadOnly", "size", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BuilderSubList<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private E[] f107908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f107909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f107910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @m
        private final BuilderSubList<E> f107911d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        private final ListBuilder<E> f107912e;

        /* JADX INFO: compiled from: ListBuilder.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001d¨\u0006\""}, d2 = {"Lkotlin/collections/builders/ListBuilder$BuilderSubList$a;", "E", "", "Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "list", "", "index", "<init>", "(Lkotlin/collections/builders/ListBuilder$BuilderSubList;I)V", "", "a", "()V", "", "hasPrevious", "()Z", "hasNext", "previousIndex", "()I", "nextIndex", "previous", "()Ljava/lang/Object;", "next", "element", "set", "(Ljava/lang/Object;)V", "add", "remove", "Lkotlin/collections/builders/ListBuilder$BuilderSubList;", "b", "I", "c", "lastIndex", "d", "expectedModCount", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$BuilderSubList$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
        private static final class a<E> implements ListIterator<E>, KMutableListIterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @l
            private final BuilderSubList<E> f107913a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f107914b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f107915c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f107916d;

            public a(@l BuilderSubList<E> list, int i10) {
                Intrinsics.p(list, "list");
                this.f107913a = list;
                this.f107914b = i10;
                this.f107915c = -1;
                this.f107916d = ((AbstractList) list).modCount;
            }

            private final void a() {
                if (((AbstractList) ((BuilderSubList) this.f107913a).f107912e).modCount != this.f107916d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(E e10) {
                a();
                BuilderSubList<E> builderSubList = this.f107913a;
                int i10 = this.f107914b;
                this.f107914b = i10 + 1;
                builderSubList.add(i10, e10);
                this.f107915c = -1;
                this.f107916d = ((AbstractList) this.f107913a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f107914b < ((BuilderSubList) this.f107913a).f107910c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f107914b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public E next() {
                a();
                if (this.f107914b >= ((BuilderSubList) this.f107913a).f107910c) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f107914b;
                this.f107914b = i10 + 1;
                this.f107915c = i10;
                return (E) ((BuilderSubList) this.f107913a).f107908a[((BuilderSubList) this.f107913a).f107909b + this.f107915c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f107914b;
            }

            @Override // java.util.ListIterator
            public E previous() {
                a();
                int i10 = this.f107914b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f107914b = i11;
                this.f107915c = i11;
                return (E) ((BuilderSubList) this.f107913a).f107908a[((BuilderSubList) this.f107913a).f107909b + this.f107915c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f107914b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                a();
                int i10 = this.f107915c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f107913a.c(i10);
                this.f107914b = this.f107915c;
                this.f107915c = -1;
                this.f107916d = ((AbstractList) this.f107913a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(E e10) {
                a();
                int i10 = this.f107915c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f107913a.set(i10, e10);
            }
        }

        public BuilderSubList(@l E[] backing, int i10, int i11, @m BuilderSubList<E> builderSubList, @l ListBuilder<E> root) {
            Intrinsics.p(backing, "backing");
            Intrinsics.p(root, "root");
            this.f107908a = backing;
            this.f107909b = i10;
            this.f107910c = i11;
            this.f107911d = builderSubList;
            this.f107912e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final E B(int i10) {
            z();
            BuilderSubList<E> builderSubList = this.f107911d;
            this.f107910c--;
            return builderSubList != null ? builderSubList.B(i10) : (E) this.f107912e.J(i10);
        }

        private final void E(int i10, int i11) {
            if (i11 > 0) {
                z();
            }
            BuilderSubList<E> builderSubList = this.f107911d;
            if (builderSubList != null) {
                builderSubList.E(i10, i11);
            } else {
                this.f107912e.M(i10, i11);
            }
            this.f107910c -= i11;
        }

        private final int F(int i10, int i11, Collection<? extends E> collection, boolean z10) {
            BuilderSubList<E> builderSubList = this.f107911d;
            int iF = builderSubList != null ? builderSubList.F(i10, i11, collection, z10) : this.f107912e.O(i10, i11, collection, z10);
            if (iF > 0) {
                z();
            }
            this.f107910c -= iF;
            return iF;
        }

        private final Object G() throws NotSerializableException {
            if (((ListBuilder) this.f107912e).f107907c) {
                return new SerializedCollection(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        private final void n(int i10, Collection<? extends E> collection, int i11) {
            z();
            BuilderSubList<E> builderSubList = this.f107911d;
            if (builderSubList != null) {
                builderSubList.n(i10, collection, i11);
            } else {
                this.f107912e.t(i10, collection, i11);
            }
            this.f107908a = (E[]) ((ListBuilder) this.f107912e).f107905a;
            this.f107910c += i11;
        }

        private final void o(int i10, E e10) {
            z();
            BuilderSubList<E> builderSubList = this.f107911d;
            if (builderSubList != null) {
                builderSubList.o(i10, e10);
            } else {
                this.f107912e.w(i10, e10);
            }
            this.f107908a = (E[]) ((ListBuilder) this.f107912e).f107905a;
            this.f107910c++;
        }

        private final void q() {
            if (((AbstractList) this.f107912e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void s() {
            if (((ListBuilder) this.f107912e).f107907c) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean t(List<?> list) {
            return ListBuilderKt.h(this.f107908a, this.f107909b, this.f107910c, list);
        }

        private final boolean w() {
            return ((ListBuilder) this.f107912e).f107907c;
        }

        private final void x(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final void z() {
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e10) {
            s();
            q();
            o(this.f107909b + this.f107910c, e10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(@l Collection<? extends E> elements) {
            Intrinsics.p(elements, "elements");
            s();
            q();
            int size = elements.size();
            n(this.f107909b + this.f107910c, elements, size);
            return size > 0;
        }

        @Override // kotlin.collections.AbstractMutableList
        public int b() {
            q();
            return this.f107910c;
        }

        @Override // kotlin.collections.AbstractMutableList
        public E c(int i10) {
            s();
            q();
            kotlin.collections.AbstractList.f107797a.b(i10, this.f107910c);
            return B(this.f107909b + i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            s();
            q();
            E(this.f107909b, this.f107910c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@m Object obj) {
            q();
            if (obj != this) {
                return (obj instanceof List) && t((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            q();
            kotlin.collections.AbstractList.f107797a.b(i10, this.f107910c);
            return this.f107908a[this.f107909b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            q();
            return ListBuilderKt.i(this.f107908a, this.f107909b, this.f107910c);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            q();
            for (int i10 = 0; i10 < this.f107910c; i10++) {
                if (Intrinsics.g(this.f107908a[this.f107909b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            q();
            return this.f107910c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        @l
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            q();
            for (int i10 = this.f107910c - 1; i10 >= 0; i10--) {
                if (Intrinsics.g(this.f107908a[this.f107909b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        @l
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            s();
            q();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                c(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(@l Collection<?> elements) {
            Intrinsics.p(elements, "elements");
            s();
            q();
            return F(this.f107909b, this.f107910c, elements, false) > 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(@l Collection<?> elements) {
            Intrinsics.p(elements, "elements");
            s();
            q();
            return F(this.f107909b, this.f107910c, elements, true) > 0;
        }

        @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
        public E set(int i10, E e10) {
            s();
            q();
            kotlin.collections.AbstractList.f107797a.b(i10, this.f107910c);
            E[] eArr = this.f107908a;
            int i11 = this.f107909b;
            E e11 = eArr[i11 + i10];
            eArr[i11 + i10] = e10;
            return e11;
        }

        @Override // java.util.AbstractList, java.util.List
        @l
        public List<E> subList(int i10, int i11) {
            kotlin.collections.AbstractList.f107797a.d(i10, i11, this.f107910c);
            return new BuilderSubList(this.f107908a, this.f107909b + i10, i11 - i10, this, this.f107912e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @l
        public <T> T[] toArray(@l T[] array) {
            Intrinsics.p(array, "array");
            q();
            int length = array.length;
            int i10 = this.f107910c;
            if (length < i10) {
                E[] eArr = this.f107908a;
                int i11 = this.f107909b;
                T[] tArr = (T[]) Arrays.copyOfRange(eArr, i11, i10 + i11, array.getClass());
                Intrinsics.o(tArr, "copyOfRange(...)");
                return tArr;
            }
            E[] eArr2 = this.f107908a;
            int i12 = this.f107909b;
            ArraysKt.B0(eArr2, array, 0, i12, i10 + i12);
            CollectionsKt.o(this.f107910c, array);
            return array;
        }

        @Override // java.util.AbstractCollection
        @l
        public String toString() {
            q();
            return ListBuilderKt.j(this.f107908a, this.f107909b, this.f107910c, this);
        }

        @Override // java.util.AbstractList, java.util.List
        @l
        public ListIterator<E> listIterator(int i10) {
            q();
            kotlin.collections.AbstractList.f107797a.c(i10, this.f107910c);
            return new a(this, i10);
        }

        @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
        public void add(int i10, E e10) {
            s();
            q();
            kotlin.collections.AbstractList.f107797a.c(i10, this.f107910c);
            o(this.f107909b + i10, e10);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, @l Collection<? extends E> elements) {
            Intrinsics.p(elements, "elements");
            s();
            q();
            kotlin.collections.AbstractList.f107797a.c(i10, this.f107910c);
            int size = elements.size();
            n(this.f107909b + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        @l
        public Object[] toArray() {
            q();
            E[] eArr = this.f107908a;
            int i10 = this.f107909b;
            return ArraysKt.l1(eArr, i10, this.f107910c + i10);
        }
    }

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/collections/builders/ListBuilder$a;", "", "<init>", "()V", "Lkotlin/collections/builders/ListBuilder;", "", "Empty", "Lkotlin/collections/builders/ListBuilder;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001d¨\u0006\""}, d2 = {"Lkotlin/collections/builders/ListBuilder$b;", "E", "", "Lkotlin/collections/builders/ListBuilder;", "list", "", "index", "<init>", "(Lkotlin/collections/builders/ListBuilder;I)V", "", "a", "()V", "", "hasPrevious", "()Z", "hasNext", "previousIndex", "()I", "nextIndex", "previous", "()Ljava/lang/Object;", "next", "element", "set", "(Ljava/lang/Object;)V", "add", "remove", "Lkotlin/collections/builders/ListBuilder;", "b", "I", "c", "lastIndex", "d", "expectedModCount", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/ListBuilder$Itr\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,722:1\n1#2:723\n*E\n"})
    private static final class b<E> implements ListIterator<E>, KMutableListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final ListBuilder<E> f107917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f107918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f107919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f107920d;

        public b(@l ListBuilder<E> list, int i10) {
            Intrinsics.p(list, "list");
            this.f107917a = list;
            this.f107918b = i10;
            this.f107919c = -1;
            this.f107920d = ((AbstractList) list).modCount;
        }

        private final void a() {
            if (((AbstractList) this.f107917a).modCount != this.f107920d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(E e10) {
            a();
            ListBuilder<E> listBuilder = this.f107917a;
            int i10 = this.f107918b;
            this.f107918b = i10 + 1;
            listBuilder.add(i10, e10);
            this.f107919c = -1;
            this.f107920d = ((AbstractList) this.f107917a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f107918b < ((ListBuilder) this.f107917a).f107906b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f107918b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            a();
            if (this.f107918b >= ((ListBuilder) this.f107917a).f107906b) {
                throw new NoSuchElementException();
            }
            int i10 = this.f107918b;
            this.f107918b = i10 + 1;
            this.f107919c = i10;
            return (E) ((ListBuilder) this.f107917a).f107905a[this.f107919c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f107918b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            a();
            int i10 = this.f107918b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f107918b = i11;
            this.f107919c = i11;
            return (E) ((ListBuilder) this.f107917a).f107905a[this.f107919c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f107918b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            int i10 = this.f107919c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f107917a.c(i10);
            this.f107918b = this.f107919c;
            this.f107919c = -1;
            this.f107920d = ((AbstractList) this.f107917a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(E e10) {
            a();
            int i10 = this.f107919c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f107917a.set(i10, e10);
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.f107907c = true;
        f107904e = listBuilder;
    }

    public ListBuilder() {
        this(0, 1, null);
    }

    private final boolean B(List<?> list) {
        return ListBuilderKt.h(this.f107905a, 0, this.f107906b, list);
    }

    private final void E(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.f107905a;
        if (i10 > eArr.length) {
            this.f107905a = (E[]) ListBuilderKt.e(this.f107905a, kotlin.collections.AbstractList.f107797a.e(eArr.length, i10));
        }
    }

    private final void F(int i10) {
        E(this.f107906b + i10);
    }

    private final void G(int i10, int i11) {
        F(i11);
        E[] eArr = this.f107905a;
        ArraysKt.B0(eArr, eArr, i10 + i11, i10, this.f107906b);
        this.f107906b += i11;
    }

    private final void I() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final E J(int i10) {
        I();
        E[] eArr = this.f107905a;
        E e10 = eArr[i10];
        ArraysKt.B0(eArr, eArr, i10, i10 + 1, this.f107906b);
        ListBuilderKt.f(this.f107905a, this.f107906b - 1);
        this.f107906b--;
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(int i10, int i11) {
        if (i11 > 0) {
            I();
        }
        E[] eArr = this.f107905a;
        ArraysKt.B0(eArr, eArr, i10, i10 + i11, this.f107906b);
        E[] eArr2 = this.f107905a;
        int i12 = this.f107906b;
        ListBuilderKt.g(eArr2, i12 - i11, i12);
        this.f107906b -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f107905a[i14]) == z10) {
                E[] eArr = this.f107905a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f107905a;
        ArraysKt.B0(eArr2, eArr2, i10 + i13, i11 + i10, this.f107906b);
        E[] eArr3 = this.f107905a;
        int i16 = this.f107906b;
        ListBuilderKt.g(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            I();
        }
        this.f107906b -= i15;
        return i15;
    }

    private final Object Q() throws NotSerializableException {
        if (this.f107907c) {
            return new SerializedCollection(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(int i10, Collection<? extends E> collection, int i11) {
        I();
        G(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f107905a[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i10, E e10) {
        I();
        G(i10, 1);
        this.f107905a[i10] = e10;
    }

    private final void z() {
        if (this.f107907c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        z();
        w(this.f107906b, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        z();
        int size = elements.size();
        t(this.f107906b, elements, size);
        return size > 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    public int b() {
        return this.f107906b;
    }

    @Override // kotlin.collections.AbstractMutableList
    public E c(int i10) {
        z();
        kotlin.collections.AbstractList.f107797a.b(i10, this.f107906b);
        return J(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        z();
        M(0, this.f107906b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(@m Object obj) {
        if (obj != this) {
            return (obj instanceof List) && B((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        kotlin.collections.AbstractList.f107797a.b(i10, this.f107906b);
        return this.f107905a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return ListBuilderKt.i(this.f107905a, 0, this.f107906b);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f107906b; i10++) {
            if (Intrinsics.g(this.f107905a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f107906b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @l
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f107906b - 1; i10 >= 0; i10--) {
            if (Intrinsics.g(this.f107905a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    @l
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        z();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            c(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@l Collection<?> elements) {
        Intrinsics.p(elements, "elements");
        z();
        return O(0, this.f107906b, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@l Collection<?> elements) {
        Intrinsics.p(elements, "elements");
        z();
        return O(0, this.f107906b, elements, true) > 0;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        z();
        kotlin.collections.AbstractList.f107797a.b(i10, this.f107906b);
        E[] eArr = this.f107905a;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    @l
    public List<E> subList(int i10, int i11) {
        kotlin.collections.AbstractList.f107797a.d(i10, i11, this.f107906b);
        return new BuilderSubList(this.f107905a, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @l
    public <T> T[] toArray(@l T[] array) {
        Intrinsics.p(array, "array");
        int length = array.length;
        int i10 = this.f107906b;
        if (length < i10) {
            T[] tArr = (T[]) Arrays.copyOfRange(this.f107905a, 0, i10, array.getClass());
            Intrinsics.o(tArr, "copyOfRange(...)");
            return tArr;
        }
        ArraysKt.B0(this.f107905a, array, 0, 0, i10);
        CollectionsKt.o(this.f107906b, array);
        return array;
    }

    @Override // java.util.AbstractCollection
    @l
    public String toString() {
        return ListBuilderKt.j(this.f107905a, 0, this.f107906b, this);
    }

    @l
    public final List<E> x() {
        z();
        this.f107907c = true;
        return this.f107906b > 0 ? this : f107904e;
    }

    public ListBuilder(int i10) {
        this.f107905a = (E[]) ListBuilderKt.d(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    @l
    public ListIterator<E> listIterator(int i10) {
        kotlin.collections.AbstractList.f107797a.c(i10, this.f107906b);
        return new b(this, i10);
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        z();
        kotlin.collections.AbstractList.f107797a.c(i10, this.f107906b);
        w(i10, e10);
    }

    public /* synthetic */ ListBuilder(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, @l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        z();
        kotlin.collections.AbstractList.f107797a.c(i10, this.f107906b);
        int size = elements.size();
        t(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @l
    public Object[] toArray() {
        return ArraysKt.l1(this.f107905a, 0, this.f107906b);
    }
}