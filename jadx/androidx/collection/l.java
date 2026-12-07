package androidx.collection;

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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DoubleList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0013\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\bJA\u0010\u0010\u001a\u00020\u00062!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0012\u001a\u00020\u00062!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001a\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010\u001e\u001a\u00020\u000b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001e\u0010\u001fJd\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u000026\u0010$\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00000\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b%\u0010&Jy\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u00002K\u0010$\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00000'H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b)\u0010*Jd\u0010+\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u000026\u0010$\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b+\u0010&Jy\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u00002K\u0010$\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000'H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b,\u0010*JA\u0010/\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b/\u00100JV\u00101\u001a\u00020-26\u0010.\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b1\u00102JA\u00103\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b3\u00100JV\u00104\u001a\u00020-26\u0010.\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b4\u00102J\u001a\u00105\u001a\u00020\u000b2\b\b\u0001\u0010(\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000b2\b\b\u0001\u0010(\u001a\u00020\u0002¢\u0006\u0004\b7\u00106J@\u00109\u001a\u00020\u000b2\b\b\u0001\u0010(\u001a\u00020\u00022!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u000b0\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<JA\u0010=\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b=\u0010\u001bJA\u0010>\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b>\u0010\u001bJ\u0010\u0010?\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b?\u0010\bJ\u0010\u0010@\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b@\u0010\bJ\r\u0010A\u001a\u00020\u000b¢\u0006\u0004\bA\u0010\u001dJA\u0010B\u001a\u00020\u000b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bB\u0010\u001fJ\u0015\u0010C\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\bC\u0010<J+\u0010F\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010D\u001a\u00020\u00022\b\b\u0002\u0010E\u001a\u00020\u0002H\u0007¢\u0006\u0004\bF\u0010GJA\u0010O\u001a\u00020N2\b\b\u0002\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020H2\b\b\u0002\u0010K\u001a\u00020H2\b\b\u0002\u0010L\u001a\u00020\u00022\b\b\u0002\u0010M\u001a\u00020HH\u0007¢\u0006\u0004\bO\u0010PJ[\u0010R\u001a\u00020N2\b\b\u0002\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020H2\b\b\u0002\u0010K\u001a\u00020H2\b\b\u0002\u0010L\u001a\u00020\u00022\b\b\u0002\u0010M\u001a\u00020H2\u0014\b\u0004\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020H0\nH\u0087\bø\u0001\u0000¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0002H\u0016¢\u0006\u0004\bT\u0010\u0019J\u001a\u0010V\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020NH\u0016¢\u0006\u0004\bX\u0010YR\u001c\u0010^\u001a\u00020Z8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\t\u0010[\u0012\u0004\b\\\u0010]R\u001c\u0010a\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0010\u0010_\u0012\u0004\b`\u0010]R\u0012\u0010c\u001a\u00020\u00028Ç\u0002¢\u0006\u0006\u001a\u0004\bb\u0010\u0019R\u0012\u0010e\u001a\u00020\u00028Ç\u0002¢\u0006\u0006\u001a\u0004\bd\u0010\u0019R\u0012\u0010i\u001a\u00020f8Æ\u0002¢\u0006\u0006\u001a\u0004\bg\u0010h\u0082\u0001\u0001j\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006k"}, d2 = {"Landroidx/collection/l;", "", "", "initialCapacity", "<init>", "(I)V", "", "Y", "()Z", "a", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "element", "predicate", "b", "(Lkotlin/jvm/functions/Function1;)Z", "Z", "g", "(D)Z", "elements", "h", "(Landroidx/collection/l;)Z", "i", "()I", "j", "(Lkotlin/jvm/functions/Function1;)I", "m", "()D", "n", "(Lkotlin/jvm/functions/Function1;)D", "R", "initial", "Lkotlin/Function2;", "acc", "operation", "o", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function3;", "index", "p", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "q", "r", "", "block", "s", "(Lkotlin/jvm/functions/Function1;)V", "t", "(Lkotlin/jvm/functions/Function2;)V", "u", "v", "w", "(I)D", "k", "defaultValue", "l", "(ILkotlin/jvm/functions/Function1;)D", "C", "(D)I", "D", "E", "F", "G", "V", "W", "X", "fromIndex", "toIndex", "e", "(III)I", "", "separator", "prefix", "postfix", "limit", "truncated", "", "M", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "transform", "N", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[D", "x", "()V", "content", "I", "B", "_size", "A", "size", "z", "lastIndex", "Lkotlin/ranges/IntRange;", "y", "()Lkotlin/ranges/IntRange;", "indices", "Landroidx/collection/o1;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleList.kt\nandroidx/collection/DoubleList\n*L\n1#1,983:1\n367#1:984\n370#1:985\n239#1,6:986\n267#1,6:992\n239#1,6:998\n76#1:1004\n239#1,6:1005\n367#1:1011\n239#1,6:1012\n239#1,6:1018\n253#1,6:1024\n267#1,6:1030\n281#1,6:1036\n253#1,6:1042\n253#1,6:1048\n281#1,6:1054\n367#1:1060\n72#1:1061\n267#1,6:1062\n281#1,6:1068\n65#1:1074\n253#1,6:1075\n253#1,6:1081\n239#1,6:1087\n76#1:1093\n488#1,10:1094\n253#1,4:1104\n498#1,9:1108\n258#1:1117\n507#1,2:1118\n488#1,10:1120\n253#1,4:1130\n498#1,9:1134\n258#1:1143\n507#1,2:1144\n488#1,10:1146\n253#1,4:1156\n498#1,9:1160\n258#1:1169\n507#1,2:1170\n488#1,10:1172\n253#1,4:1182\n498#1,9:1186\n258#1:1195\n507#1,2:1196\n488#1,10:1198\n253#1,4:1208\n498#1,9:1212\n258#1:1221\n507#1,2:1222\n*S KotlinDebug\n*F\n+ 1 DoubleList.kt\nandroidx/collection/DoubleList\n*L\n80#1:984\n85#1:985\n91#1:986,6\n105#1:992,6\n115#1:998,6\n128#1:1004\n145#1:1005,6\n154#1:1011\n168#1:1012,6\n184#1:1018,6\n198#1:1024,6\n214#1:1030,6\n228#1:1036,6\n330#1:1042,6\n344#1:1048,6\n358#1:1054,6\n377#1:1060\n380#1:1061\n391#1:1062,6\n404#1:1068,6\n426#1:1074\n466#1:1075,6\n497#1:1081,6\n513#1:1087,6\n527#1:1093\n-1#1:1094,10\n-1#1:1104,4\n-1#1:1108,9\n-1#1:1117\n-1#1:1118,2\n-1#1:1120,10\n-1#1:1130,4\n-1#1:1134,9\n-1#1:1143\n-1#1:1144,2\n-1#1:1146,10\n-1#1:1156,4\n-1#1:1160,9\n-1#1:1169\n-1#1:1170,2\n-1#1:1172,10\n-1#1:1182,4\n-1#1:1186,9\n-1#1:1195\n-1#1:1196,2\n-1#1:1198,10\n-1#1:1208,4\n-1#1:1212,9\n-1#1:1221\n-1#1:1222,2\n*E\n"})
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public double[] f6043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f6044b;

    public /* synthetic */ l(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @PublishedApi
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ String T(l lVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return lVar.M(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public static /* synthetic */ String U(l lVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence charSequence, Function1 function1, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            separator = ", ";
        }
        if ((i11 & 2) != 0) {
            prefix = "";
        }
        if ((i11 & 4) != 0) {
            postfix = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence = "...";
        }
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = k.a(charSequence, "truncated", function1, "transform", prefix);
        double[] dArr = lVar.f6043a;
        int i12 = lVar.f6044b;
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                sbA.append(postfix);
                break;
            }
            double d10 = dArr[i13];
            if (i13 == i10) {
                sbA.append(charSequence);
                break;
            }
            if (i13 != 0) {
                sbA.append(separator);
            }
            sbA.append((CharSequence) function1.invoke(Double.valueOf(d10)));
            i13++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ int f(l lVar, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binarySearch");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = lVar.f6044b;
        }
        return lVar.e(i10, i11, i12);
    }

    @PublishedApi
    public static /* synthetic */ void x() {
    }

    @androidx.annotation.g0(from = 0)
    public final int A() {
        return this.f6044b;
    }

    public final int C(double d10) {
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (d10 == dArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public final int D(@qd.l Function1<? super Double, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(Double.valueOf(dArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public final int E(@qd.l Function1<? super Double, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!predicate.invoke(Double.valueOf(dArr[i10])).booleanValue());
        return i10;
    }

    public final boolean F() {
        return this.f6044b == 0;
    }

    public final boolean G() {
        return this.f6044b != 0;
    }

    @JvmOverloads
    @qd.l
    public final String H() {
        return T(this, null, null, null, 0, null, 31, null);
    }

    @JvmOverloads
    @qd.l
    public final String I(@qd.l CharSequence separator) {
        Intrinsics.p(separator, "separator");
        return T(this, separator, null, null, 0, null, 30, null);
    }

    @JvmOverloads
    @qd.l
    public final String J(@qd.l CharSequence separator, @qd.l CharSequence prefix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        return T(this, separator, prefix, null, 0, null, 28, null);
    }

    @JvmOverloads
    @qd.l
    public final String K(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return T(this, separator, prefix, postfix, 0, null, 24, null);
    }

    @JvmOverloads
    @qd.l
    public final String L(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return T(this, separator, prefix, postfix, i10, null, 16, null);
    }

    @JvmOverloads
    @qd.l
    public final String M(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l CharSequence charSequence2) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = j.a(charSequence, "postfix", charSequence2, "truncated", prefix);
        double[] dArr = this.f6043a;
        int i11 = this.f6044b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            double d10 = dArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence2);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(d10);
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String N(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10, @qd.l CharSequence charSequence, @qd.l Function1<? super Double, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = k.a(charSequence, "truncated", function1, "transform", prefix);
        double[] dArr = this.f6043a;
        int i11 = this.f6044b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(postfix);
                break;
            }
            double d10 = dArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Double.valueOf(d10)));
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String O(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l Function1<? super Double, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        double[] dArr = this.f6043a;
        int i11 = this.f6044b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            double d10 = dArr[i12];
            if (i12 == i10) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Double.valueOf(d10)));
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String P(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, @qd.l Function1<? super Double, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sbA.append(charSequence);
                break;
            }
            double d10 = dArr[i11];
            if (i11 == -1) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Double.valueOf(d10)));
            i11++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String Q(@qd.l CharSequence separator, @qd.l CharSequence charSequence, @qd.l Function1<? super Double, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        StringBuilder sbA = k.a(charSequence, "prefix", function1, "transform", charSequence);
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sbA.append((CharSequence) "");
                break;
            }
            double d10 = dArr[i11];
            if (i11 == -1) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Double.valueOf(d10)));
            i11++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String R(@qd.l CharSequence separator, @qd.l Function1<? super Double, ? extends CharSequence> transform) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "");
                break;
            }
            double d10 = dArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append(separator);
            }
            sb2.append(transform.invoke(Double.valueOf(d10)));
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String S(@qd.l Function1<? super Double, ? extends CharSequence> transform) {
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "");
                break;
            }
            double d10 = dArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(transform.invoke(Double.valueOf(d10)));
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final double V() {
        int i10 = this.f6044b;
        if (i10 != 0) {
            return this.f6043a[i10 - 1];
        }
        r.f.f("DoubleList is empty.");
        throw null;
    }

    public final double W(@qd.l Function1<? super Double, Boolean> predicate) {
        double d10;
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        do {
            i10--;
            if (-1 >= i10) {
                throw new NoSuchElementException("DoubleList contains no element matching the predicate.");
            }
            d10 = dArr[i10];
        } while (!predicate.invoke(Double.valueOf(d10)).booleanValue());
        return d10;
    }

    public final int X(double d10) {
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (dArr[i10] != d10);
        return i10;
    }

    public final boolean Y() {
        return this.f6044b == 0;
    }

    public final boolean Z(@qd.l Function1<? super Double, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        for (int i10 = this.f6044b - 1; -1 < i10; i10--) {
            if (predicate.invoke(Double.valueOf(dArr[i10])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean a() {
        return this.f6044b != 0;
    }

    public final boolean b(@qd.l Function1<? super Double, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(Double.valueOf(dArr[i11])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @JvmOverloads
    public final int c(int i10) {
        return f(this, i10, 0, 0, 6, null);
    }

    @JvmOverloads
    public final int d(int i10, int i11) {
        return f(this, i10, i11, 0, 4, null);
    }

    @JvmOverloads
    public final int e(int i10, int i11, int i12) {
        if (i11 < 0 || i11 >= i12 || i12 > this.f6044b) {
            r.f.e("");
            throw null;
        }
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            double d10 = this.f6043a[i14];
            double d11 = i10;
            if (d10 < d11) {
                i11 = i14 + 1;
            } else {
                if (d10 <= d11) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            int i10 = lVar.f6044b;
            int i11 = this.f6044b;
            if (i10 == i11) {
                double[] dArr = this.f6043a;
                double[] dArr2 = lVar.f6043a;
                IntRange intRangeW1 = RangesKt.W1(0, i11);
                int iJ = intRangeW1.j();
                int iL = intRangeW1.l();
                if (iJ > iL) {
                    return true;
                }
                while (dArr[iJ] == dArr2[iJ]) {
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

    public final boolean g(double d10) {
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (dArr[i11] == d10) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(@qd.l l elements) {
        Intrinsics.p(elements, "elements");
        IntRange intRangeW1 = RangesKt.W1(0, elements.f6044b);
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ > iL) {
            return true;
        }
        while (g(elements.w(iJ))) {
            if (iJ == iL) {
                return true;
            }
            iJ++;
        }
        return false;
    }

    public int hashCode() {
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Double.hashCode(dArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final int i() {
        return this.f6044b;
    }

    public final int j(@qd.l Function1<? super Double, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (predicate.invoke(Double.valueOf(dArr[i12])).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    public final double k(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6044b) {
            return this.f6043a[i10];
        }
        r.f.e("Index must be between 0 and size");
        throw null;
    }

    public final double l(@androidx.annotation.g0(from = 0) int i10, @qd.l Function1<? super Integer, Double> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return (i10 < 0 || i10 >= this.f6044b) ? defaultValue.invoke(Integer.valueOf(i10)).doubleValue() : this.f6043a[i10];
    }

    public final double m() {
        if (this.f6044b != 0) {
            return this.f6043a[0];
        }
        r.f.f("DoubleList is empty.");
        throw null;
    }

    public final double n(@qd.l Function1<? super Double, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            double d10 = dArr[i11];
            if (predicate.invoke(Double.valueOf(d10)).booleanValue()) {
                return d10;
            }
        }
        throw new NoSuchElementException("DoubleList contains no element matching the predicate.");
    }

    public final <R> R o(R r10, @qd.l Function2<? super R, ? super Double, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = operation.invoke(r10, Double.valueOf(dArr[i11]));
        }
        return r10;
    }

    public final <R> R p(R r10, @qd.l Function3<? super Integer, ? super R, ? super Double, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            R r11 = r10;
            r10 = operation.r(Integer.valueOf(i11), r11, Double.valueOf(dArr[i11]));
        }
        return r10;
    }

    public final <R> R q(R r10, @qd.l Function2<? super Double, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.invoke(Double.valueOf(dArr[i10]), r10);
        }
    }

    public final <R> R r(R r10, @qd.l Function3<? super Integer, ? super Double, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.r(Integer.valueOf(i10), Double.valueOf(dArr[i10]), r10);
        }
    }

    public final void s(@qd.l Function1<? super Double, Unit> block) {
        Intrinsics.p(block, "block");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Double.valueOf(dArr[i11]));
        }
    }

    public final void t(@qd.l Function2<? super Integer, ? super Double, Unit> block) {
        Intrinsics.p(block, "block");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Integer.valueOf(i11), Double.valueOf(dArr[i11]));
        }
    }

    @qd.l
    public String toString() {
        return T(this, null, "[", "]", 0, null, 25, null);
    }

    public final void u(@qd.l Function1<? super Double, Unit> block) {
        Intrinsics.p(block, "block");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Double.valueOf(dArr[i10]));
            }
        }
    }

    public final void v(@qd.l Function2<? super Integer, ? super Double, Unit> block) {
        Intrinsics.p(block, "block");
        double[] dArr = this.f6043a;
        int i10 = this.f6044b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Integer.valueOf(i10), Double.valueOf(dArr[i10]));
            }
        }
    }

    public final double w(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6044b) {
            return this.f6043a[i10];
        }
        r.f.e("Index must be between 0 and size");
        throw null;
    }

    @qd.l
    public final IntRange y() {
        return RangesKt.W1(0, this.f6044b);
    }

    @androidx.annotation.g0(from = -1)
    public final int z() {
        return this.f6044b - 1;
    }

    private l(int i10) {
        this.f6043a = i10 == 0 ? n.a() : new double[i10];
    }
}