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

/* JADX INFO: compiled from: IntList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\bJA\u0010\u000f\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0011\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u0019\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0018JA\u0010\u001c\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001c\u0010\u001aJd\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u00028\u000026\u0010!\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000\u001fH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b\"\u0010#Jy\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u00028\u00002K\u0010!\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000$H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b&\u0010'Jd\u0010(\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u00028\u000026\u0010!\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u00000\u001fH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b(\u0010#Jy\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u001e\u001a\u00028\u00002K\u0010!\u001aG\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b( \u0012\u0004\u0012\u00028\u00000$H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\b)\u0010'JA\u0010,\u001a\u00020*2!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020*0\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b,\u0010-JV\u0010.\u001a\u00020*26\u0010+\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020*0\u001fH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b.\u0010/JA\u00100\u001a\u00020*2!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020*0\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b0\u0010-JV\u00101\u001a\u00020*26\u0010+\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020*0\u001fH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b1\u0010/J\u001a\u00102\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020\u0002¢\u0006\u0004\b4\u00103J@\u00106\u001a\u00020\u00022\b\b\u0001\u0010%\u001a\u00020\u00022!\u00105\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00020\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b8\u00103JA\u00109\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b9\u0010\u001aJA\u0010:\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b:\u0010\u001aJ\u0010\u0010;\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b;\u0010\bJ\u0010\u0010<\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b<\u0010\bJ\r\u0010=\u001a\u00020\u0002¢\u0006\u0004\b=\u0010\u0018JA\u0010>\u001a\u00020\u00022!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\nH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b>\u0010\u001aJ\u0015\u0010?\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b?\u00103J+\u0010B\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010@\u001a\u00020\u00022\b\b\u0002\u0010A\u001a\u00020\u0002H\u0007¢\u0006\u0004\bB\u0010CJA\u0010K\u001a\u00020J2\b\b\u0002\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020D2\b\b\u0002\u0010G\u001a\u00020D2\b\b\u0002\u0010H\u001a\u00020\u00022\b\b\u0002\u0010I\u001a\u00020DH\u0007¢\u0006\u0004\bK\u0010LJ[\u0010N\u001a\u00020J2\b\b\u0002\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020D2\b\b\u0002\u0010G\u001a\u00020D2\b\b\u0002\u0010H\u001a\u00020\u00022\b\b\u0002\u0010I\u001a\u00020D2\u0014\b\u0004\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020D0\nH\u0087\bø\u0001\u0000¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0002H\u0016¢\u0006\u0004\bP\u0010\u0018J\u001a\u0010R\u001a\u00020\u00062\b\u0010Q\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020JH\u0016¢\u0006\u0004\bT\u0010UR\u001c\u0010Z\u001a\u00020V8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\t\u0010W\u0012\u0004\bX\u0010YR\u001c\u0010]\u001a\u00020\u00028\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u000f\u0010[\u0012\u0004\b\\\u0010YR\u0012\u0010_\u001a\u00020\u00028Ç\u0002¢\u0006\u0006\u001a\u0004\b^\u0010\u0018R\u0012\u0010a\u001a\u00020\u00028Ç\u0002¢\u0006\u0006\u001a\u0004\b`\u0010\u0018R\u0012\u0010e\u001a\u00020b8Æ\u0002¢\u0006\u0006\u001a\u0004\bc\u0010d\u0082\u0001\u0001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006g"}, d2 = {"Landroidx/collection/m0;", "", "", "initialCapacity", "<init>", "(I)V", "", "Y", "()Z", "a", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "element", "predicate", "b", "(Lkotlin/jvm/functions/Function1;)Z", "Z", "g", "(I)Z", "elements", "h", "(Landroidx/collection/m0;)Z", "i", "()I", "j", "(Lkotlin/jvm/functions/Function1;)I", "m", "n", "R", "initial", "Lkotlin/Function2;", "acc", "operation", "o", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function3;", "index", "p", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "q", "r", "", "block", "s", "(Lkotlin/jvm/functions/Function1;)V", "t", "(Lkotlin/jvm/functions/Function2;)V", "u", "v", "w", "(I)I", "k", "defaultValue", "l", "(ILkotlin/jvm/functions/Function1;)I", "C", "D", "E", "F", "G", "V", "W", "X", "fromIndex", "toIndex", "e", "(III)I", "", "separator", "prefix", "postfix", "limit", "truncated", "", "M", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "transform", "N", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "", "[I", "x", "()V", "content", "I", "B", "_size", "A", "size", "z", "lastIndex", "Lkotlin/ranges/IntRange;", "y", "()Lkotlin/ranges/IntRange;", "indices", "Landroidx/collection/y1;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,968:1\n363#1:969\n366#1:970\n237#1,6:971\n265#1,6:977\n237#1,6:983\n74#1:989\n237#1,6:990\n363#1:996\n237#1,6:997\n237#1,6:1003\n251#1,6:1009\n265#1,6:1015\n279#1,6:1021\n251#1,6:1027\n251#1,6:1033\n279#1,6:1039\n363#1:1045\n70#1:1046\n265#1,6:1047\n279#1,6:1053\n65#1:1059\n251#1,6:1060\n251#1,6:1066\n237#1,6:1072\n74#1:1078\n484#1,10:1079\n251#1,4:1089\n494#1,9:1093\n256#1:1102\n503#1,2:1103\n484#1,10:1105\n251#1,4:1115\n494#1,9:1119\n256#1:1128\n503#1,2:1129\n484#1,10:1131\n251#1,4:1141\n494#1,9:1145\n256#1:1154\n503#1,2:1155\n484#1,10:1157\n251#1,4:1167\n494#1,9:1171\n256#1:1180\n503#1,2:1181\n484#1,10:1183\n251#1,4:1193\n494#1,9:1197\n256#1:1206\n503#1,2:1207\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/IntList\n*L\n78#1:969\n83#1:970\n89#1:971,6\n103#1:977,6\n113#1:983,6\n126#1:989\n143#1:990,6\n152#1:996\n166#1:997,6\n182#1:1003,6\n196#1:1009,6\n212#1:1015,6\n226#1:1021,6\n328#1:1027,6\n341#1:1033,6\n354#1:1039,6\n373#1:1045\n376#1:1046\n387#1:1047,6\n400#1:1053,6\n422#1:1059\n462#1:1060,6\n493#1:1066,6\n509#1:1072,6\n522#1:1078\n-1#1:1079,10\n-1#1:1089,4\n-1#1:1093,9\n-1#1:1102\n-1#1:1103,2\n-1#1:1105,10\n-1#1:1115,4\n-1#1:1119,9\n-1#1:1128\n-1#1:1129,2\n-1#1:1131,10\n-1#1:1141,4\n-1#1:1145,9\n-1#1:1154\n-1#1:1155,2\n-1#1:1157,10\n-1#1:1167,4\n-1#1:1171,9\n-1#1:1180\n-1#1:1181,2\n-1#1:1183,10\n-1#1:1193,4\n-1#1:1197,9\n-1#1:1206\n-1#1:1207,2\n*E\n"})
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public int[] f6065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f6066b;

    public /* synthetic */ m0(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @PublishedApi
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ String T(m0 m0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        return m0Var.M(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public static /* synthetic */ String U(m0 m0Var, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence charSequence, Function1 function1, int i11, Object obj) {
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
        int[] iArr = m0Var.f6065a;
        int i12 = m0Var.f6066b;
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                sbA.append(postfix);
                break;
            }
            int i14 = iArr[i13];
            if (i13 == i10) {
                sbA.append(charSequence);
                break;
            }
            if (i13 != 0) {
                sbA.append(separator);
            }
            sbA.append((CharSequence) function1.invoke(Integer.valueOf(i14)));
            i13++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ int f(m0 m0Var, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binarySearch");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = m0Var.f6066b;
        }
        return m0Var.e(i10, i11, i12);
    }

    @PublishedApi
    public static /* synthetic */ void x() {
    }

    @androidx.annotation.g0(from = 0)
    public final int A() {
        return this.f6066b;
    }

    public final int C(int i10) {
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i10 == iArr[i12]) {
                return i12;
            }
        }
        return -1;
    }

    public final int D(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(Integer.valueOf(iArr[i11])).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public final int E(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!predicate.invoke(Integer.valueOf(iArr[i10])).booleanValue());
        return i10;
    }

    public final boolean F() {
        return this.f6066b == 0;
    }

    public final boolean G() {
        return this.f6066b != 0;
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
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            int i13 = iArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence2);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(i13);
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String N(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10, @qd.l CharSequence charSequence, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = k.a(charSequence, "truncated", function1, "transform", prefix);
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(postfix);
                break;
            }
            int i13 = iArr[i12];
            if (i12 == i10) {
                sbA.append(charSequence);
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Integer.valueOf(i13)));
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String O(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        int i12 = 0;
        while (true) {
            if (i12 >= i11) {
                sbA.append(charSequence);
                break;
            }
            int i13 = iArr[i12];
            if (i12 == i10) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i12 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Integer.valueOf(i13)));
            i12++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String P(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sbA.append(charSequence);
                break;
            }
            int i12 = iArr[i11];
            if (i11 == -1) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Integer.valueOf(i12)));
            i11++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String Q(@qd.l CharSequence separator, @qd.l CharSequence charSequence, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        StringBuilder sbA = k.a(charSequence, "prefix", function1, "transform", charSequence);
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sbA.append((CharSequence) "");
                break;
            }
            int i12 = iArr[i11];
            if (i11 == -1) {
                sbA.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sbA.append(separator);
            }
            sbA.append(function1.invoke(Integer.valueOf(i12)));
            i11++;
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String R(@qd.l CharSequence separator, @qd.l Function1<? super Integer, ? extends CharSequence> transform) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "");
                break;
            }
            int i12 = iArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append(separator);
            }
            sb2.append(transform.invoke(Integer.valueOf(i12)));
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String S(@qd.l Function1<? super Integer, ? extends CharSequence> transform) {
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "");
                break;
            }
            int i12 = iArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(transform.invoke(Integer.valueOf(i12)));
            i11++;
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final int V() {
        int i10 = this.f6066b;
        if (i10 != 0) {
            return this.f6065a[i10 - 1];
        }
        r.f.f("IntList is empty.");
        throw null;
    }

    public final int W(@qd.l Function1<? super Integer, Boolean> predicate) {
        int i10;
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        do {
            i11--;
            if (-1 >= i11) {
                throw new NoSuchElementException("IntList contains no element matching the predicate.");
            }
            i10 = iArr[i11];
        } while (!predicate.invoke(Integer.valueOf(i10)).booleanValue());
        return i10;
    }

    public final int X(int i10) {
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        do {
            i11--;
            if (-1 >= i11) {
                return -1;
            }
        } while (iArr[i11] != i10);
        return i11;
    }

    public final boolean Y() {
        return this.f6066b == 0;
    }

    public final boolean Z(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        for (int i10 = this.f6066b - 1; -1 < i10; i10--) {
            if (predicate.invoke(Integer.valueOf(iArr[i10])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean a() {
        return this.f6066b != 0;
    }

    public final boolean b(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (predicate.invoke(Integer.valueOf(iArr[i11])).booleanValue()) {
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
        if (i11 < 0 || i11 >= i12 || i12 > this.f6066b) {
            r.f.e("");
            throw null;
        }
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = this.f6065a[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            int i10 = m0Var.f6066b;
            int i11 = this.f6066b;
            if (i10 == i11) {
                int[] iArr = this.f6065a;
                int[] iArr2 = m0Var.f6065a;
                IntRange intRangeW1 = RangesKt.W1(0, i11);
                int iJ = intRangeW1.j();
                int iL = intRangeW1.l();
                if (iJ > iL) {
                    return true;
                }
                while (iArr[iJ] == iArr2[iJ]) {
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

    public final boolean g(int i10) {
        int[] iArr = this.f6065a;
        int i11 = this.f6066b;
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] == i10) {
                return true;
            }
        }
        return false;
    }

    public final boolean h(@qd.l m0 elements) {
        Intrinsics.p(elements, "elements");
        IntRange intRangeW1 = RangesKt.W1(0, elements.f6066b);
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
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Integer.hashCode(iArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final int i() {
        return this.f6066b;
    }

    public final int j(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (predicate.invoke(Integer.valueOf(iArr[i12])).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    public final int k(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6066b) {
            return this.f6065a[i10];
        }
        r.f.e("Index must be between 0 and size");
        throw null;
    }

    public final int l(@androidx.annotation.g0(from = 0) int i10, @qd.l Function1<? super Integer, Integer> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return (i10 < 0 || i10 >= this.f6066b) ? defaultValue.invoke(Integer.valueOf(i10)).intValue() : this.f6065a[i10];
    }

    public final int m() {
        if (this.f6066b != 0) {
            return this.f6065a[0];
        }
        r.f.f("IntList is empty.");
        throw null;
    }

    public final int n(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (predicate.invoke(Integer.valueOf(i12)).booleanValue()) {
                return i12;
            }
        }
        throw new NoSuchElementException("IntList contains no element matching the predicate.");
    }

    public final <R> R o(R r10, @qd.l Function2<? super R, ? super Integer, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = operation.invoke(r10, Integer.valueOf(iArr[i11]));
        }
        return r10;
    }

    public final <R> R p(R r10, @qd.l Function3<? super Integer, ? super R, ? super Integer, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            R r11 = r10;
            r10 = operation.r(Integer.valueOf(i11), r11, Integer.valueOf(iArr[i11]));
        }
        return r10;
    }

    public final <R> R q(R r10, @qd.l Function2<? super Integer, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.invoke(Integer.valueOf(iArr[i10]), r10);
        }
    }

    public final <R> R r(R r10, @qd.l Function3<? super Integer, ? super Integer, ? super R, ? extends R> operation) {
        Intrinsics.p(operation, "operation");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = operation.r(Integer.valueOf(i10), Integer.valueOf(iArr[i10]), r10);
        }
    }

    public final void s(@qd.l Function1<? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        int iA = 0;
        while (iA < i10) {
            iA = l0.a(iArr[iA], block, iA, 1);
        }
    }

    public final void t(@qd.l Function2<? super Integer, ? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Integer.valueOf(i11), Integer.valueOf(iArr[i11]));
        }
    }

    @qd.l
    public String toString() {
        return T(this, null, "[", "]", 0, null, 25, null);
    }

    public final void u(@qd.l Function1<? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        int[] iArr = this.f6065a;
        int iA = this.f6066b - 1;
        while (-1 < iA) {
            iA = l0.a(iArr[iA], block, iA, -1);
        }
    }

    public final void v(@qd.l Function2<? super Integer, ? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        int[] iArr = this.f6065a;
        int i10 = this.f6066b;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Integer.valueOf(i10), Integer.valueOf(iArr[i10]));
            }
        }
    }

    public final int w(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 >= 0 && i10 < this.f6066b) {
            return this.f6065a[i10];
        }
        r.f.e("Index must be between 0 and size");
        throw null;
    }

    @qd.l
    public final IntRange y() {
        return RangesKt.W1(0, this.f6066b);
    }

    @androidx.annotation.g0(from = -1)
    public final int z() {
        return this.f6066b - 1;
    }

    private m0(int i10) {
        this.f6065a = i10 == 0 ? t0.d() : new int[i10];
    }
}