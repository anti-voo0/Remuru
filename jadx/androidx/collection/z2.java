package androidx.collection;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ObjectList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJA\u0010\u0010\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0012\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"JA\u0010#\u001a\u00020\u00032!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&JA\u0010'\u001a\u00028\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\b)\u0010&JC\u0010*\u001a\u0004\u0018\u00018\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b*\u0010(Jd\u00100\u001a\u00028\u0001\"\u0004\b\u0001\u0010+2\u0006\u0010,\u001a\u00028\u000126\u0010/\u001a2\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(.\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00010-H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b0\u00101Jy\u00104\u001a\u00028\u0001\"\u0004\b\u0001\u0010+2\u0006\u0010,\u001a\u00028\u00012K\u0010/\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(3\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(.\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u000102H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b4\u00105Jd\u00106\u001a\u00028\u0001\"\u0004\b\u0001\u0010+2\u0006\u0010,\u001a\u00028\u000126\u0010/\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(.\u0012\u0004\u0012\u00028\u00010-H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b6\u00101Jy\u00107\u001a\u00028\u0001\"\u0004\b\u0001\u0010+2\u0006\u0010,\u001a\u00028\u00012K\u0010/\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(3\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(.\u0012\u0004\u0012\u00028\u000102H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b7\u00105JA\u0010:\u001a\u0002082!\u00109\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002080\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b:\u0010;JV\u0010<\u001a\u00020826\u00109\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(3\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002080-H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b<\u0010=JA\u0010>\u001a\u0002082!\u00109\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002080\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b>\u0010;JV\u0010?\u001a\u00020826\u00109\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(3\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002080-H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b?\u0010=J\u001a\u0010@\u001a\u00028\u00002\b\b\u0001\u00103\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00028\u00002\b\b\u0001\u00103\u001a\u00020\u0003¢\u0006\u0004\bB\u0010AJ\u0017\u0010C\u001a\u0002082\u0006\u00103\u001a\u00020\u0003H\u0000¢\u0006\u0004\bC\u0010\u0006J@\u0010E\u001a\u00028\u00002\b\b\u0001\u00103\u001a\u00020\u00032!\u0010D\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(3\u0012\u0004\u0012\u00028\u00000\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\bE\u0010FJ\u0015\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0001\u0010GJA\u0010H\u001a\u00020\u00032!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bH\u0010$JA\u0010I\u001a\u00020\u00032!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bI\u0010$J\r\u0010J\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\tJ\r\u0010K\u001a\u00020\u0007¢\u0006\u0004\bK\u0010\tJ\r\u0010+\u001a\u00028\u0000¢\u0006\u0004\b+\u0010&JA\u0010L\u001a\u00028\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bL\u0010(J\u0012\u0010M\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\bM\u0010&JC\u0010N\u001a\u0004\u0018\u00018\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\u000bH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bN\u0010(J\u0015\u0010O\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\bO\u0010GJY\u0010X\u001a\u00020W2\b\b\u0002\u0010Q\u001a\u00020P2\b\b\u0002\u0010R\u001a\u00020P2\b\b\u0002\u0010S\u001a\u00020P2\b\b\u0002\u0010T\u001a\u00020\u00032\b\b\u0002\u0010U\u001a\u00020P2\u0016\b\u0002\u0010V\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020P\u0018\u00010\u000bH\u0007¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H&¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\\\u0010\"J\u001a\u0010^\u001a\u00020\u00072\b\u0010]\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b^\u0010\u0014J\u000f\u0010_\u001a\u00020WH\u0016¢\u0006\u0004\b_\u0010`R$\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00158\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\n\u0010a\u0012\u0004\bb\u0010cR\u001c\u0010f\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0010\u0010K\u0012\u0004\be\u0010cR\u0011\u0010h\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\bg\u0010\"R\u0012\u0010j\u001a\u00020\u00038Ç\u0002¢\u0006\u0006\u001a\u0004\bi\u0010\"R\u0012\u0010n\u001a\u00020k8Æ\u0002¢\u0006\u0006\u001a\u0004\bl\u0010m\u0082\u0001\u0001o\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006p"}, d2 = {"Landroidx/collection/z2;", "E", "", "", "initialCapacity", "<init>", "(I)V", "", "W", "()Z", "a", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "element", "predicate", "b", "(Lkotlin/jvm/functions/Function1;)Z", "X", "d", "(Ljava/lang/Object;)Z", "", "elements", "h", "([Ljava/lang/Object;)Z", "", "g", "(Ljava/util/List;)Z", "", "f", "(Ljava/lang/Iterable;)Z", "e", "(Landroidx/collection/z2;)Z", "i", "()I", "j", "(Lkotlin/jvm/functions/Function1;)I", "m", "()Ljava/lang/Object;", "n", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "o", "p", "R", "initial", "Lkotlin/Function2;", "acc", "operation", "q", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function3;", "index", "r", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "s", "t", "", "block", "u", "(Lkotlin/jvm/functions/Function1;)V", "v", "(Lkotlin/jvm/functions/Function2;)V", "w", "x", "y", "(I)Ljava/lang/Object;", "k", "Y", "defaultValue", "l", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Ljava/lang/Object;)I", "F", "G", "H", "I", "S", "U", "V", "T", "", "separator", "prefix", "postfix", "limit", "truncated", "transform", "", "P", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "c", "()Ljava/util/List;", "hashCode", "other", "equals", "toString", "()Ljava/lang/String;", "[Ljava/lang/Object;", "z", "()V", "content", "D", "_size", "C", "size", "B", "lastIndex", "Lkotlin/ranges/IntRange;", "A", "()Lkotlin/ranges/IntRange;", "indices", "Landroidx/collection/n2;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1548:1\n287#1,6:1549\n315#1,6:1555\n287#1,6:1563\n287#1,6:1569\n287#1,6:1575\n287#1,6:1581\n287#1,6:1587\n301#1,6:1593\n315#1,6:1599\n329#1,6:1605\n80#1:1611\n301#1,6:1612\n301#1,6:1618\n301#1,6:1624\n329#1,6:1630\n80#1:1636\n315#1,6:1637\n80#1:1643\n315#1,6:1644\n329#1,6:1650\n329#1,6:1656\n301#1,6:1662\n287#1,6:1668\n84#1:1674\n1855#2,2:1561\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n99#1:1549,6\n113#1:1555,6\n162#1:1563,6\n177#1:1569,6\n201#1:1575,6\n216#1:1581,6\n232#1:1587,6\n246#1:1593,6\n262#1:1599,6\n276#1:1605,6\n359#1:1611\n386#1:1612,6\n392#1:1618,6\n408#1:1624,6\n422#1:1630,6\n444#1:1636\n456#1:1637,6\n465#1:1643\n475#1:1644,6\n492#1:1650,6\n498#1:1656,6\n528#1:1662,6\n557#1:1668,6\n571#1:1674\n153#1:1561,2\n*E\n"})
public abstract class z2<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public Object[] f6297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f6298b;

    /* JADX INFO: compiled from: ObjectList.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "element", "", "d", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function1<E, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2<E> f6299b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z2<E> z2Var) {
            super(1);
            this.f6299b = z2Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(E e10) {
            return e10 == this.f6299b ? "(this)" : String.valueOf(e10);
        }
    }

    public /* synthetic */ z2(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @PublishedApi
    public static /* synthetic */ void D() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String Q(z2 z2Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return z2Var.P(charSequence, charSequence2, charSequence3, i10, charSequence5, function12);
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }

    @qd.l
    public final IntRange A() {
        return RangesKt.W1(0, this.f6298b);
    }

    @androidx.annotation.g0(from = -1)
    public final int B() {
        return this.f6298b - 1;
    }

    @androidx.annotation.g0(from = 0)
    public final int C() {
        return this.f6298b;
    }

    public final int E(E e10) {
        int i10 = 0;
        if (e10 == null) {
            Object[] objArr = this.f6297a;
            int i11 = this.f6298b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f6297a;
        int i12 = this.f6298b;
        while (i10 < i12) {
            if (e10.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final int F(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(objArr[i11]).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public final int G(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!predicate.invoke(objArr[i10]).booleanValue());
        return i10;
    }

    public final boolean H() {
        return this.f6298b == 0;
    }

    public final boolean I() {
        return this.f6298b != 0;
    }

    @JvmOverloads
    @qd.l
    public final String J() {
        return Q(this, null, null, null, 0, null, null, 63, null);
    }

    @JvmOverloads
    @qd.l
    public final String K(@qd.l CharSequence separator) {
        Intrinsics.p(separator, "separator");
        return Q(this, separator, null, null, 0, null, null, 62, null);
    }

    @JvmOverloads
    @qd.l
    public final String L(@qd.l CharSequence separator, @qd.l CharSequence prefix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        return Q(this, separator, prefix, null, 0, null, null, 60, null);
    }

    @JvmOverloads
    @qd.l
    public final String M(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return Q(this, separator, prefix, postfix, 0, null, null, 56, null);
    }

    @JvmOverloads
    @qd.l
    public final String N(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return Q(this, separator, prefix, postfix, i10, null, null, 48, null);
    }

    @JvmOverloads
    @qd.l
    public final String O(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10, @qd.l CharSequence truncated) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        Intrinsics.p(truncated, "truncated");
        return Q(this, separator, prefix, postfix, i10, truncated, null, 32, null);
    }

    @JvmOverloads
    @qd.l
    public final String P(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l CharSequence charSequence2, @qd.m Function1<? super E, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = j.a(charSequence, "postfix", charSequence2, "truncated", prefix);
        Object[] objArr = this.f6297a;
        int i11 = this.f6298b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            Object obj = objArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence2);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            if (function1 == null) {
                sbA.append(obj);
            } else {
                sbA.append(function1.invoke(obj));
            }
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final E R() {
        if (!H()) {
            return (E) this.f6297a[this.f6298b - 1];
        }
        r.f.f("ObjectList is empty.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    public final E S(@qd.l Function1<? super E, Boolean> predicate) {
        ?? r22;
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        do {
            i10--;
            if (-1 >= i10) {
                throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
            }
            r22 = (Object) objArr[i10];
        } while (!predicate.invoke(r22).booleanValue());
        return r22;
    }

    public final int T(E e10) {
        if (e10 == null) {
            Object[] objArr = this.f6297a;
            for (int i10 = this.f6298b - 1; -1 < i10; i10--) {
                if (objArr[i10] == null) {
                    return i10;
                }
            }
        } else {
            Object[] objArr2 = this.f6297a;
            for (int i11 = this.f6298b - 1; -1 < i11; i11--) {
                if (e10.equals(objArr2[i11])) {
                    return i11;
                }
            }
        }
        return -1;
    }

    @qd.m
    public final E U() {
        if (H()) {
            return null;
        }
        return (E) this.f6297a[this.f6298b - 1];
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    @qd.m
    public final E V(@qd.l Function1<? super E, Boolean> predicate) {
        ?? r22;
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        do {
            i10--;
            if (-1 >= i10) {
                return null;
            }
            r22 = (Object) objArr[i10];
        } while (!predicate.invoke(r22).booleanValue());
        return r22;
    }

    public final boolean W() {
        return H();
    }

    public final boolean X(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        for (int i10 = this.f6298b - 1; -1 < i10; i10--) {
            if (predicate.invoke(objArr[i10]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void Y(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index ", i10, " must be in 0..");
        sbA.append(this.f6298b - 1);
        r.f.e(sbA.toString());
        throw null;
    }

    public final boolean a() {
        return I();
    }

    public final boolean b(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(objArr[i11]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public abstract List<E> c();

    public final boolean d(E e10) {
        return E(e10) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(@qd.l z2<E> elements) {
        Intrinsics.p(elements, "elements");
        Object[] objArr = elements.f6297a;
        int i10 = elements.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!d(objArr[i11])) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof z2) {
            z2 z2Var = (z2) obj;
            int i10 = z2Var.f6298b;
            int i11 = this.f6298b;
            if (i10 == i11) {
                Object[] objArr = this.f6297a;
                Object[] objArr2 = z2Var.f6297a;
                IntRange intRangeW1 = RangesKt.W1(0, i11);
                int iJ = intRangeW1.j();
                int iL = intRangeW1.l();
                if (iJ > iL) {
                    return true;
                }
                while (Intrinsics.g(objArr[iJ], objArr2[iJ])) {
                    if (iJ == iL) {
                        return true;
                    }
                    iJ++;
                }
                return false;
            }
        }
        return false;
    }

    public final boolean f(@qd.l Iterable<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        Iterator<? extends E> it = elements.iterator();
        while (it.hasNext()) {
            if (!d(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean g(@qd.l List<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        int size = elements.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!d(elements.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final boolean h(@qd.l E[] elements) {
        Intrinsics.p(elements, "elements");
        for (E e10 : elements) {
            if (!d(e10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final int i() {
        return this.f6298b;
    }

    public final int j(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (predicate.invoke(objArr[i12]).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    public final E k(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6298b) {
            return (E) this.f6297a[i10];
        }
        Y(i10);
        throw null;
    }

    public final E l(@androidx.annotation.g0(from = 0) int i10, @qd.l Function1<? super Integer, ? extends E> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return (i10 < 0 || i10 >= this.f6298b) ? defaultValue.invoke(Integer.valueOf(i10)) : (E) this.f6297a[i10];
    }

    public final E m() {
        if (!H()) {
            return (E) this.f6297a[0];
        }
        r.f.f("ObjectList is empty.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    public final E n(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            ?? r32 = (Object) objArr[i11];
            if (predicate.invoke(r32).booleanValue()) {
                return r32;
            }
        }
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    @qd.m
    public final E o() {
        if (H()) {
            return null;
        }
        return y(0);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    @qd.m
    public final E p(@qd.l Function1<? super E, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            ?? r32 = (Object) objArr[i11];
            if (predicate.invoke(r32).booleanValue()) {
                return r32;
            }
        }
        return null;
    }

    public final <R> R q(R r10, @qd.l Function2<? super R, ? super E, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = operation.invoke(r10, objArr[i11]);
        }
        return r10;
    }

    public final <R> R r(R r10, @qd.l Function3<? super Integer, ? super R, ? super E, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = operation.r(Integer.valueOf(i11), r10, objArr[i11]);
        }
        return r10;
    }

    public final <R> R s(R r10, @qd.l Function2<? super E, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.invoke(objArr[i10], r10);
        }
    }

    public final <R> R t(R r10, @qd.l Function3<? super Integer, ? super E, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.r(Integer.valueOf(i10), objArr[i10], r10);
        }
    }

    @qd.l
    public String toString() {
        return Q(this, null, "[", "]", 0, null, new a(this), 25, null);
    }

    public final void u(@qd.l Function1<? super E, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(objArr[i11]);
        }
    }

    public final void v(@qd.l Function2<? super Integer, ? super E, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Integer.valueOf(i11), objArr[i11]);
        }
    }

    public final void w(@qd.l Function1<? super E, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(objArr[i10]);
            }
        }
    }

    public final void x(@qd.l Function2<? super Integer, ? super E, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6297a;
        int i10 = this.f6298b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Integer.valueOf(i10), objArr[i10]);
            }
        }
    }

    public final E y(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6298b) {
            return (E) this.f6297a[i10];
        }
        Y(i10);
        throw null;
    }

    private z2(int i10) {
        this.f6297a = i10 == 0 ? a3.f5904a : new Object[i10];
    }
}