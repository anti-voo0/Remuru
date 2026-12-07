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

/* JADX INFO: compiled from: FloatList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\bJA\u0010\u0010\u001a\u00020\u00062!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0012\u001a\u00020\u00062!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001a\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010\u001e\u001a\u00020\u000b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001e\u0010\u001fJd\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u000026\u0010$\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00000\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b%\u0010&Jy\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u00002K\u0010$\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00000'H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b)\u0010*Jd\u0010+\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u000026\u0010$\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b+\u0010&Jy\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00028\u00002K\u0010$\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(#\u0012\u0004\u0012\u00028\u00000'H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b,\u0010*JA\u0010/\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b/\u00100JV\u00101\u001a\u00020-26\u0010.\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b1\u00102JA\u00103\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b3\u00100JV\u00104\u001a\u00020-26\u0010.\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020-0\"H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b4\u00102J\u001a\u00105\u001a\u00020\u000b2\b\b\u0001\u0010(\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000b2\b\b\u0001\u0010(\u001a\u00020\u0002¢\u0006\u0004\b7\u00106J@\u00109\u001a\u00020\u000b2\b\b\u0001\u0010(\u001a\u00020\u00022!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u000b0\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<JA\u0010=\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b=\u0010\u001bJA\u0010>\u001a\u00020\u00022!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b>\u0010\u001bJ\u0010\u0010?\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b?\u0010\bJ\u0010\u0010@\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b@\u0010\bJ\r\u0010A\u001a\u00020\u000b¢\u0006\u0004\bA\u0010\u001dJA\u0010B\u001a\u00020\u000b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bB\u0010\u001fJ\u0015\u0010C\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\bC\u0010<J+\u0010F\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010D\u001a\u00020\u00022\b\b\u0002\u0010E\u001a\u00020\u0002H\u0007¢\u0006\u0004\bF\u0010GJA\u0010O\u001a\u00020N2\b\b\u0002\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020H2\b\b\u0002\u0010K\u001a\u00020H2\b\b\u0002\u0010L\u001a\u00020\u00022\b\b\u0002\u0010M\u001a\u00020HH\u0007¢\u0006\u0004\bO\u0010PJ[\u0010R\u001a\u00020N2\b\b\u0002\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020H2\b\b\u0002\u0010K\u001a\u00020H2\b\b\u0002\u0010L\u001a\u00020\u00022\b\b\u0002\u0010M\u001a\u00020H2\u0014\b\u0004\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020H0\nH\u0087\bø\u0001\u0000¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0002H\u0016¢\u0006\u0004\bT\u0010\u0019J\u001a\u0010V\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020NH\u0016¢\u0006\u0004\bX\u0010YR\u001c\u0010^\u001a\u00020Z8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\t\u0010[\u0012\u0004\b\\\u0010]R\u001c\u0010a\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0010\u0010_\u0012\u0004\b`\u0010]R\u0012\u0010c\u001a\u00020\u00028Ç\u0002¢\u0006\u0006\u001a\u0004\bb\u0010\u0019R\u0012\u0010e\u001a\u00020\u00028Ç\u0002¢\u0006\u0006\u001a\u0004\bd\u0010\u0019R\u0012\u0010i\u001a\u00020f8Æ\u0002¢\u0006\u0006\u001a\u0004\bg\u0010h\u0082\u0001\u0001j\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006k"}, d2 = {"Landroidx/collection/w;", "", "", "initialCapacity", "<init>", "(I)V", "", "Y", "()Z", "a", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "element", "predicate", "b", "(Lkotlin/jvm/functions/Function1;)Z", "Z", "g", "(F)Z", "elements", "h", "(Landroidx/collection/w;)Z", "i", "()I", "j", "(Lkotlin/jvm/functions/Function1;)I", "m", "()F", "n", "(Lkotlin/jvm/functions/Function1;)F", "R", "initial", "Lkotlin/Function2;", "acc", "operation", "o", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function3;", "index", "p", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "q", "r", "", "block", "s", "(Lkotlin/jvm/functions/Function1;)V", "t", "(Lkotlin/jvm/functions/Function2;)V", "u", "v", "w", "(I)F", "k", "defaultValue", "l", "(ILkotlin/jvm/functions/Function1;)F", "C", "(F)I", "D", "E", "F", "G", "V", "W", "X", "fromIndex", "toIndex", "e", "(III)I", "", "separator", "prefix", "postfix", "limit", "truncated", "", "M", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "transform", "N", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[F", "x", "()V", "content", "I", "B", "_size", "A", "size", "z", "lastIndex", "Lkotlin/ranges/IntRange;", "y", "()Lkotlin/ranges/IntRange;", "indices", "Landroidx/collection/s1;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatList\n*L\n1#1,976:1\n365#1:977\n368#1:978\n237#1,6:979\n265#1,6:985\n237#1,6:991\n74#1:997\n237#1,6:998\n365#1:1004\n237#1,6:1005\n237#1,6:1011\n251#1,6:1017\n265#1,6:1023\n279#1,6:1029\n251#1,6:1035\n251#1,6:1041\n279#1,6:1047\n365#1:1053\n70#1:1054\n265#1,6:1055\n279#1,6:1061\n65#1:1067\n251#1,6:1068\n251#1,6:1074\n237#1,6:1080\n74#1:1086\n486#1,10:1087\n251#1,4:1097\n496#1,9:1101\n256#1:1110\n505#1,2:1111\n486#1,10:1113\n251#1,4:1123\n496#1,9:1127\n256#1:1136\n505#1,2:1137\n486#1,10:1139\n251#1,4:1149\n496#1,9:1153\n256#1:1162\n505#1,2:1163\n486#1,10:1165\n251#1,4:1175\n496#1,9:1179\n256#1:1188\n505#1,2:1189\n486#1,10:1191\n251#1,4:1201\n496#1,9:1205\n256#1:1214\n505#1,2:1215\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatList\n*L\n78#1:977\n83#1:978\n89#1:979,6\n103#1:985,6\n113#1:991,6\n126#1:997\n143#1:998,6\n152#1:1004\n166#1:1005,6\n182#1:1011,6\n196#1:1017,6\n212#1:1023,6\n226#1:1029,6\n328#1:1035,6\n342#1:1041,6\n356#1:1047,6\n375#1:1053\n378#1:1054\n389#1:1055,6\n402#1:1061,6\n424#1:1067\n464#1:1068,6\n495#1:1074,6\n511#1:1080,6\n524#1:1086\n-1#1:1087,10\n-1#1:1097,4\n-1#1:1101,9\n-1#1:1110\n-1#1:1111,2\n-1#1:1113,10\n-1#1:1123,4\n-1#1:1127,9\n-1#1:1136\n-1#1:1137,2\n-1#1:1139,10\n-1#1:1149,4\n-1#1:1153,9\n-1#1:1162\n-1#1:1163,2\n-1#1:1165,10\n-1#1:1175,4\n-1#1:1179,9\n-1#1:1188\n-1#1:1189,2\n-1#1:1191,10\n-1#1:1201,4\n-1#1:1205,9\n-1#1:1214\n-1#1:1215,2\n*E\n"})
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public float[] f6269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f6270b;

    public /* synthetic */ w(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @PublishedApi
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ String T(w wVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        return wVar.M(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public static /* synthetic */ String U(w wVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence charSequence, Function1 function1, int i11, Object obj) {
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
        float[] fArr = wVar.f6269a;
        int i12 = wVar.f6270b;
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                sbA.append(postfix);
                break;
            }
            float f10 = fArr[i13];
            if (i13 == i10) {
                sbA.append(charSequence);
                break;
            }
            if (i13 != 0) {
                sbA.append(separator);
            }
            sbA.append((CharSequence) function1.invoke(Float.valueOf(f10)));
            i13++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ int f(w wVar, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binarySearch");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = wVar.f6270b;
        }
        return wVar.e(i10, i11, i12);
    }

    @PublishedApi
    public static /* synthetic */ void x() {
    }

    @androidx.annotation.g0(from = 0)
    public final int A() {
        return this.f6270b;
    }

    public final int C(float f10) {
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (f10 == fArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public final int D(@qd.l Function1<? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(Float.valueOf(fArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public final int E(@qd.l Function1<? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!predicate.invoke(Float.valueOf(fArr[i10])).booleanValue());
        return i10;
    }

    public final boolean F() {
        return this.f6270b == 0;
    }

    public final boolean G() {
        return this.f6270b != 0;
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
        float[] fArr = this.f6269a;
        int i11 = this.f6270b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            float f10 = fArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence2);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(f10);
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String N(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10, @qd.l CharSequence charSequence, @qd.l Function1<? super Float, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = k.a(charSequence, "truncated", function1, "transform", prefix);
        float[] fArr = this.f6269a;
        int i11 = this.f6270b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(postfix);
                break;
            }
            float f10 = fArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Float.valueOf(f10)));
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String O(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l Function1<? super Float, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        float[] fArr = this.f6269a;
        int i11 = this.f6270b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            float f10 = fArr[i12];
            if (i12 == i10) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Float.valueOf(f10)));
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String P(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, @qd.l Function1<? super Float, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sbA.append(charSequence);
                break;
            }
            float f10 = fArr[i11];
            if (i11 == -1) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Float.valueOf(f10)));
            i11++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String Q(@qd.l CharSequence separator, @qd.l CharSequence charSequence, @qd.l Function1<? super Float, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        StringBuilder sbA = k.a(charSequence, "prefix", function1, "transform", charSequence);
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sbA.append((CharSequence) "");
                break;
            }
            float f10 = fArr[i11];
            if (i11 == -1) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Float.valueOf(f10)));
            i11++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String R(@qd.l CharSequence separator, @qd.l Function1<? super Float, ? extends CharSequence> transform) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "");
                break;
            }
            float f10 = fArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append(separator);
            }
            sb2.append(transform.invoke(Float.valueOf(f10)));
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String S(@qd.l Function1<? super Float, ? extends CharSequence> transform) {
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "");
                break;
            }
            float f10 = fArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(transform.invoke(Float.valueOf(f10)));
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final float V() {
        int i10 = this.f6270b;
        if (i10 != 0) {
            return this.f6269a[i10 - 1];
        }
        r.f.f("FloatList is empty.");
        throw null;
    }

    public final float W(@qd.l Function1<? super Float, Boolean> predicate) {
        float f10;
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        do {
            i10--;
            if (-1 >= i10) {
                throw new NoSuchElementException("FloatList contains no element matching the predicate.");
            }
            f10 = fArr[i10];
        } while (!predicate.invoke(Float.valueOf(f10)).booleanValue());
        return f10;
    }

    public final int X(float f10) {
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (fArr[i10] != f10);
        return i10;
    }

    public final boolean Y() {
        return this.f6270b == 0;
    }

    public final boolean Z(@qd.l Function1<? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        for (int i10 = this.f6270b - 1; -1 < i10; i10--) {
            if (predicate.invoke(Float.valueOf(fArr[i10])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean a() {
        return this.f6270b != 0;
    }

    public final boolean b(@qd.l Function1<? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(Float.valueOf(fArr[i11])).booleanValue()) {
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
        if (i11 < 0 || i11 >= i12 || i12 > this.f6270b) {
            r.f.e("");
            throw null;
        }
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            float f10 = this.f6269a[i14];
            float f11 = i10;
            if (f10 < f11) {
                i11 = i14 + 1;
            } else {
                if (f10 <= f11) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            int i10 = wVar.f6270b;
            int i11 = this.f6270b;
            if (i10 == i11) {
                float[] fArr = this.f6269a;
                float[] fArr2 = wVar.f6269a;
                IntRange intRangeW1 = RangesKt.W1(0, i11);
                int iJ = intRangeW1.j();
                int iL = intRangeW1.l();
                if (iJ > iL) {
                    return true;
                }
                while (fArr[iJ] == fArr2[iJ]) {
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

    public final boolean g(float f10) {
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (fArr[i11] == f10) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(@qd.l w elements) {
        Intrinsics.p(elements, "elements");
        IntRange intRangeW1 = RangesKt.W1(0, elements.f6270b);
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
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Float.hashCode(fArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final int i() {
        return this.f6270b;
    }

    public final int j(@qd.l Function1<? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (predicate.invoke(Float.valueOf(fArr[i12])).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    public final float k(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6270b) {
            return this.f6269a[i10];
        }
        r.f.e("Index must be between 0 and size");
        throw null;
    }

    public final float l(@androidx.annotation.g0(from = 0) int i10, @qd.l Function1<? super Integer, Float> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return (i10 < 0 || i10 >= this.f6270b) ? defaultValue.invoke(Integer.valueOf(i10)).floatValue() : this.f6269a[i10];
    }

    public final float m() {
        if (this.f6270b != 0) {
            return this.f6269a[0];
        }
        r.f.f("FloatList is empty.");
        throw null;
    }

    public final float n(@qd.l Function1<? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            float f10 = fArr[i11];
            if (predicate.invoke(Float.valueOf(f10)).booleanValue()) {
                return f10;
            }
        }
        throw new NoSuchElementException("FloatList contains no element matching the predicate.");
    }

    public final <R> R o(R r10, @qd.l Function2<? super R, ? super Float, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = operation.invoke(r10, Float.valueOf(fArr[i11]));
        }
        return r10;
    }

    public final <R> R p(R r10, @qd.l Function3<? super Integer, ? super R, ? super Float, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            R r11 = r10;
            r10 = operation.r(Integer.valueOf(i11), r11, Float.valueOf(fArr[i11]));
        }
        return r10;
    }

    public final <R> R q(R r10, @qd.l Function2<? super Float, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.invoke(Float.valueOf(fArr[i10]), r10);
        }
    }

    public final <R> R r(R r10, @qd.l Function3<? super Integer, ? super Float, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.r(Integer.valueOf(i10), Float.valueOf(fArr[i10]), r10);
        }
    }

    public final void s(@qd.l Function1<? super Float, Unit> block) {
        Intrinsics.p(block, "block");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Float.valueOf(fArr[i11]));
        }
    }

    public final void t(@qd.l Function2<? super Integer, ? super Float, Unit> block) {
        Intrinsics.p(block, "block");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Integer.valueOf(i11), Float.valueOf(fArr[i11]));
        }
    }

    @qd.l
    public String toString() {
        return T(this, null, "[", "]", 0, null, 25, null);
    }

    public final void u(@qd.l Function1<? super Float, Unit> block) {
        Intrinsics.p(block, "block");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Float.valueOf(fArr[i10]));
            }
        }
    }

    public final void v(@qd.l Function2<? super Integer, ? super Float, Unit> block) {
        Intrinsics.p(block, "block");
        float[] fArr = this.f6269a;
        int i10 = this.f6270b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Integer.valueOf(i10), Float.valueOf(fArr[i10]));
            }
        }
    }

    public final float w(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6270b) {
            return this.f6269a[i10];
        }
        r.f.e("Index must be between 0 and size");
        throw null;
    }

    @qd.l
    public final IntRange y() {
        return RangesKt.W1(0, this.f6270b);
    }

    @androidx.annotation.g0(from = -1)
    public final int z() {
        return this.f6270b - 1;
    }

    private w(int i10) {
        this.f6269a = i10 == 0 ? d0.i() : new float[i10];
    }
}