package androidx.collection;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\nH\u0086\b¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0012\u001a\u00020\n2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\rH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0017\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\rH\u0081\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u0019\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00150\rH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u0019\u0010\u0018JA\u0010\u001a\u001a\u00020\u00042!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\rH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00042!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\rH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001d\u0010\fJA\u0010\u001e\u001a\u00020\n2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\rH\u0087\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u0018\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u001f\u0010 JA\u0010(\u001a\u00020'2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!2\b\b\u0002\u0010%\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020!H\u0007¢\u0006\u0004\b(\u0010)J[\u0010+\u001a\u00020'2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!2\b\b\u0002\u0010%\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020!2\u0014\b\u0004\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020!0\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\fJ\u001a\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020'H\u0016¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0080\b¢\u0006\u0004\b3\u00104R\u001c\u00108\u001a\u0002058\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u001a\u00106\u0012\u0004\b7\u0010\u0003R\u001c\u0010<\u001a\u0002098\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0005\u0010:\u0012\u0004\b;\u0010\u0003R\u0016\u0010>\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010=R\u0016\u0010?\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010=R\u0011\u0010A\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b@\u0010\fR\u0011\u0010C\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\bB\u0010\f\u0082\u0001\u0001D\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006E"}, d2 = {"Landroidx/collection/s0;", "", "<init>", "()V", "", "b", "()Z", "F", "p", "q", "", "h", "()I", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "element", "predicate", "i", "(Lkotlin/jvm/functions/Function1;)I", "index", "", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "j", "a", "(Lkotlin/jvm/functions/Function1;)Z", "c", "e", "f", "d", "(I)Z", "", "separator", "prefix", "postfix", "limit", "truncated", "", "w", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "transform", "x", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "g", "(I)I", "", "[J", "n", "metadata", "", "[I", "m", "elements", "I", "_capacity", "_size", "l", "capacity", "o", "size", "Landroidx/collection/b2;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntSet.kt\nandroidx/collection/IntSet\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 3 IntSet.kt\nandroidx/collection/IntSetKt\n*L\n1#1,884:1\n255#1,4:885\n225#1,7:889\n236#1,3:897\n239#1,9:901\n259#1:910\n255#1,4:911\n225#1,7:915\n236#1,3:923\n239#1,9:927\n259#1:936\n225#1,7:939\n236#1,3:947\n239#1,9:951\n255#1,4:960\n225#1,7:964\n236#1,3:972\n239#1,9:976\n259#1:985\n255#1,4:986\n225#1,7:990\n236#1,3:998\n239#1,9:1002\n259#1:1011\n255#1,4:1012\n225#1,7:1016\n236#1,3:1024\n239#1,9:1028\n259#1:1037\n425#1:1038\n426#1:1042\n428#1,2:1044\n430#1,3:1047\n433#1:1053\n434#1:1057\n435#1:1059\n436#1,4:1062\n442#1:1067\n443#1,8:1069\n255#1,4:1077\n225#1,7:1081\n236#1,3:1089\n239#1,9:1093\n259#1:1102\n255#1,4:1103\n225#1,7:1107\n236#1,3:1115\n239#1,9:1119\n259#1:1128\n255#1,4:1129\n225#1,7:1133\n236#1,3:1141\n239#1,9:1145\n259#1:1154\n255#1,4:1155\n225#1,7:1159\n236#1,3:1167\n239#1,9:1171\n259#1:1180\n255#1,4:1181\n225#1,7:1185\n236#1,3:1193\n239#1,9:1197\n259#1:1206\n350#1,11:1223\n255#1,4:1234\n225#1,7:1238\n236#1,3:1246\n239#1,2:1250\n361#1,10:1252\n242#1,6:1262\n259#1:1268\n371#1,2:1269\n350#1,11:1271\n255#1,4:1282\n225#1,7:1286\n236#1,3:1294\n239#1,2:1298\n361#1,10:1300\n242#1,6:1310\n259#1:1316\n371#1,2:1317\n350#1,11:1319\n255#1,4:1330\n225#1,7:1334\n236#1,3:1342\n239#1,2:1346\n361#1,10:1348\n242#1,6:1358\n259#1:1364\n371#1,2:1365\n350#1,11:1367\n255#1,4:1378\n225#1,7:1382\n236#1,3:1390\n239#1,2:1394\n361#1,10:1396\n242#1,6:1406\n259#1:1412\n371#1,2:1413\n350#1,11:1415\n255#1,4:1426\n225#1,7:1430\n236#1,3:1438\n239#1,2:1442\n361#1,10:1444\n242#1,6:1454\n259#1:1460\n371#1,2:1461\n1399#2:896\n1270#2:900\n1399#2:922\n1270#2:926\n1399#2:937\n1270#2:938\n1399#2:946\n1270#2:950\n1399#2:971\n1270#2:975\n1399#2:997\n1270#2:1001\n1399#2:1023\n1270#2:1027\n1179#2:1043\n1175#2:1046\n1372#2,3:1050\n1386#2,3:1054\n1312#2:1058\n1303#2:1060\n1297#2:1061\n1309#2:1066\n1393#2:1068\n1399#2:1088\n1270#2:1092\n1399#2:1114\n1270#2:1118\n1399#2:1140\n1270#2:1144\n1399#2:1166\n1270#2:1170\n1399#2:1192\n1270#2:1196\n1179#2:1210\n1175#2:1211\n1372#2,3:1212\n1386#2,3:1215\n1312#2:1218\n1303#2:1219\n1297#2:1220\n1309#2:1221\n1393#2:1222\n1399#2:1245\n1270#2:1249\n1399#2:1293\n1270#2:1297\n1399#2:1341\n1270#2:1345\n1399#2:1389\n1270#2:1393\n1399#2:1437\n1270#2:1441\n880#3,3:1039\n880#3,3:1207\n*S KotlinDebug\n*F\n+ 1 IntSet.kt\nandroidx/collection/IntSet\n*L\n197#1:885,4\n197#1:889,7\n197#1:897,3\n197#1:901,9\n197#1:910\n218#1:911,4\n218#1:915,7\n218#1:923,3\n218#1:927,9\n218#1:936\n258#1:939,7\n258#1:947,3\n258#1:951,9\n269#1:960,4\n269#1:964,7\n269#1:972,3\n269#1:976,9\n269#1:985\n281#1:986,4\n281#1:990,7\n281#1:998,3\n281#1:1002,9\n281#1:1011\n298#1:1012,4\n298#1:1016,7\n298#1:1024,3\n298#1:1028,9\n298#1:1037\n307#1:1038\n307#1:1042\n307#1:1044,2\n307#1:1047,3\n307#1:1053\n307#1:1057\n307#1:1059\n307#1:1062,4\n307#1:1067\n307#1:1069,8\n327#1:1077,4\n327#1:1081,7\n327#1:1089,3\n327#1:1093,9\n327#1:1102\n360#1:1103,4\n360#1:1107,7\n360#1:1115,3\n360#1:1119,9\n360#1:1128\n360#1:1129,4\n360#1:1133,7\n360#1:1141,3\n360#1:1145,9\n360#1:1154\n381#1:1155,4\n381#1:1159,7\n381#1:1167,3\n381#1:1171,9\n381#1:1180\n405#1:1181,4\n405#1:1185,7\n405#1:1193,3\n405#1:1197,9\n405#1:1206\n-1#1:1223,11\n-1#1:1234,4\n-1#1:1238,7\n-1#1:1246,3\n-1#1:1250,2\n-1#1:1252,10\n-1#1:1262,6\n-1#1:1268\n-1#1:1269,2\n-1#1:1271,11\n-1#1:1282,4\n-1#1:1286,7\n-1#1:1294,3\n-1#1:1298,2\n-1#1:1300,10\n-1#1:1310,6\n-1#1:1316\n-1#1:1317,2\n-1#1:1319,11\n-1#1:1330,4\n-1#1:1334,7\n-1#1:1342,3\n-1#1:1346,2\n-1#1:1348,10\n-1#1:1358,6\n-1#1:1364\n-1#1:1365,2\n-1#1:1367,11\n-1#1:1378,4\n-1#1:1382,7\n-1#1:1390,3\n-1#1:1394,2\n-1#1:1396,10\n-1#1:1406,6\n-1#1:1412\n-1#1:1413,2\n-1#1:1415,11\n-1#1:1426,4\n-1#1:1430,7\n-1#1:1438,3\n-1#1:1442,2\n-1#1:1444,10\n-1#1:1454,6\n-1#1:1460\n-1#1:1461,2\n197#1:896\n197#1:900\n218#1:922\n218#1:926\n231#1:937\n238#1:938\n258#1:946\n258#1:950\n269#1:971\n269#1:975\n281#1:997\n281#1:1001\n298#1:1023\n298#1:1027\n307#1:1043\n307#1:1046\n307#1:1050,3\n307#1:1054,3\n307#1:1058\n307#1:1060\n307#1:1061\n307#1:1066\n307#1:1068\n327#1:1088\n327#1:1092\n360#1:1114\n360#1:1118\n360#1:1140\n360#1:1144\n381#1:1166\n381#1:1170\n405#1:1192\n405#1:1196\n426#1:1210\n429#1:1211\n432#1:1212,3\n433#1:1215,3\n434#1:1218\n435#1:1219\n435#1:1220\n439#1:1221\n442#1:1222\n-1#1:1245\n-1#1:1249\n-1#1:1293\n-1#1:1297\n-1#1:1341\n-1#1:1345\n-1#1:1389\n-1#1:1393\n-1#1:1437\n-1#1:1441\n307#1:1039,3\n425#1:1207,3\n*E\n"})
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public long[] f6187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public int[] f6188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public int f6189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public int f6190d;

    public /* synthetic */ s0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ String D(s0 s0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        return s0Var.w(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab A[PHI: r11
      0x00ab: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:28:0x0064, B:42:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ String E(s0 s0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        int i12;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        CharSequence separator = (i11 & 1) != 0 ? ", " : charSequence;
        CharSequence prefix = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence postfix = (i11 & 4) == 0 ? charSequence3 : "";
        int i13 = (i11 & 8) != 0 ? -1 : i10;
        CharSequence charSequence5 = (i11 & 16) != 0 ? "..." : charSequence4;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = k.a(charSequence5, "truncated", function1, "transform", prefix);
        int[] iArr = s0Var.f6188b;
        long[] jArr = s0Var.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i14 = 0;
            int i15 = 0;
            loop0: while (true) {
                long j10 = jArr[i14];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i14 - length)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j10 & 255) < 128) {
                            int i19 = iArr[(i14 << 3) + i18];
                            if (i15 == i13) {
                                sbA.append(charSequence5);
                                break loop0;
                            }
                            if (i15 != 0) {
                                sbA.append(separator);
                            }
                            i12 = i16;
                            sbA.append((CharSequence) function1.invoke(Integer.valueOf(i19)));
                            i15++;
                        } else {
                            i12 = i16;
                        }
                        j10 >>= i12;
                        i18++;
                        i16 = i12;
                    }
                    if (i17 != i16) {
                        break;
                    }
                    if (i14 == length) {
                        break;
                    }
                    i14++;
                }
            }
            sbA.append(postfix);
        } else {
            sbA.append(postfix);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @PublishedApi
    public static /* synthetic */ void m() {
    }

    @PublishedApi
    public static /* synthetic */ void n() {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[PHI: r9
      0x006d: PHI (r9v2 int) = (r9v1 int), (r9v3 int) binds: [B:6:0x002e, B:18:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A(@qd.l CharSequence separator, @qd.l CharSequence charSequence, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        StringBuilder sbA = k.a(charSequence, "prefix", function1, "transform", charSequence);
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            loop0: while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = iArr[(i10 << 3) + i13];
                            if (i11 == -1) {
                                sbA.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i11 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(function1.invoke(Integer.valueOf(i14)));
                            i11++;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            sbA.append((CharSequence) "");
        } else {
            sbA.append((CharSequence) "");
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[PHI: r10
      0x0071: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x0030, B:18:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String B(@qd.l CharSequence separator, @qd.l Function1<? super Integer, ? extends CharSequence> transform) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            loop0: while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j10 & 255) < 128) {
                            int i14 = iArr[(i10 << 3) + i13];
                            if (i11 == -1) {
                                sb2.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i11 != 0) {
                                sb2.append(separator);
                            }
                            sb2.append(transform.invoke(Integer.valueOf(i14)));
                            i11++;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            sb2.append((CharSequence) "");
        } else {
            sb2.append((CharSequence) "");
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006a A[PHI: r9
      0x006a: PHI (r9v2 int) = (r9v1 int), (r9v3 int) binds: [B:6:0x0029, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String C(@qd.l Function1<? super Integer, ? extends CharSequence> transform) {
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            loop0: while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = iArr[(i10 << 3) + i13];
                            if (i11 == -1) {
                                sb2.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i11 != 0) {
                                sb2.append((CharSequence) ", ");
                            }
                            sb2.append(transform.invoke(Integer.valueOf(i14)));
                            i11++;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            sb2.append((CharSequence) "");
        } else {
            sb2.append((CharSequence) "");
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final boolean F() {
        return this.f6190d == 0;
    }

    public final boolean a(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128 && !predicate.invoke(Integer.valueOf(iArr[(i10 << 3) + i12])).booleanValue()) {
                        return false;
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    public final boolean b() {
        return this.f6190d != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && predicate.invoke(Integer.valueOf(iArr[(i10 << 3) + i12])).booleanValue()) {
                            return true;
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0067, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0069, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i10) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i10) * i3.f6021j;
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f6189c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f6187a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * i3.f6022k) ^ j10;
            long j12 = (~j11) & (j11 - i3.f6022k) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.f6188b[iNumberOfTrailingZeros] == i10) {
                    break loop0;
                }
                j12 &= j12 - 1;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    @androidx.annotation.g0(from = 0)
    public final int e() {
        return this.f6190d;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@qd.m Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (s0Var.f6190d != this.f6190d) {
            return false;
        }
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && !s0Var.d(iArr[(i10 << 3) + i12])) {
                            return false;
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return true;
    }

    @androidx.annotation.g0(from = 0)
    public final int f(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128 && predicate.invoke(Integer.valueOf(iArr[(i10 << 3) + i13])).booleanValue()) {
                        i11++;
                    }
                    j10 >>= 8;
                }
                if (i12 != 8) {
                    return i11;
                }
            }
            if (i10 == length) {
                return i11;
            }
            i10++;
        }
    }

    public final int g(int i10) {
        int iHashCode = Integer.hashCode(i10) * i3.f6021j;
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f6189c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f6187a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * i3.f6022k) ^ j10;
            for (long j12 = (~j11) & (j11 - i3.f6022k) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                if (this.f6188b[iNumberOfTrailingZeros] == i10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h() {
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            return iArr[(i10 << 3) + i12];
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        throw new NoSuchElementException("The IntSet is empty");
    }

    public int hashCode() {
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int iHashCode = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        iHashCode = Integer.hashCode(iArr[(i10 << 3) + i12]) + iHashCode;
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return iHashCode;
                }
            }
            if (i10 == length) {
                return iHashCode;
            }
            i10++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(@qd.l Function1<? super Integer, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = iArr[(i10 << 3) + i12];
                            if (predicate.invoke(Integer.valueOf(i13)).booleanValue()) {
                                return i13;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        throw new NoSuchElementException("Could not find a match");
    }

    public final void j(@qd.l Function1<? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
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
                        block.invoke(Integer.valueOf(iArr[(i10 << 3) + i12]));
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

    @PublishedApi
    public final void k(@qd.l Function1<? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        long[] jArr = this.f6187a;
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
                        p.a(i10 << 3, i12, block);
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

    @androidx.annotation.g0(from = 0)
    public final int l() {
        return this.f6189c;
    }

    @androidx.annotation.g0(from = 0)
    public final int o() {
        return this.f6190d;
    }

    public final boolean p() {
        return this.f6190d == 0;
    }

    public final boolean q() {
        return this.f6190d != 0;
    }

    @JvmOverloads
    @qd.l
    public final String r() {
        return D(this, null, null, null, 0, null, 31, null);
    }

    @JvmOverloads
    @qd.l
    public final String s(@qd.l CharSequence separator) {
        Intrinsics.p(separator, "separator");
        return D(this, separator, null, null, 0, null, 30, null);
    }

    @JvmOverloads
    @qd.l
    public final String t(@qd.l CharSequence separator, @qd.l CharSequence prefix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        return D(this, separator, prefix, null, 0, null, 28, null);
    }

    @qd.l
    public String toString() {
        return D(this, null, "[", "]", 0, null, 25, null);
    }

    @JvmOverloads
    @qd.l
    public final String u(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return D(this, separator, prefix, postfix, 0, null, 24, null);
    }

    @JvmOverloads
    @qd.l
    public final String v(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return D(this, separator, prefix, postfix, i10, null, 16, null);
    }

    @JvmOverloads
    @qd.l
    public final String w(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l CharSequence charSequence2) {
        int i11;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = j.a(charSequence, "postfix", charSequence2, "truncated", prefix);
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            loop0: while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i12 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j10 & 255) < 128) {
                            int i17 = iArr[(i12 << 3) + i16];
                            i11 = i14;
                            if (i13 == i10) {
                                sbA.append(charSequence2);
                                break loop0;
                            }
                            if (i13 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(i17);
                            i13++;
                        } else {
                            i11 = i14;
                        }
                        j10 >>= i11;
                        i16++;
                        i14 = i11;
                    }
                    if (i15 != i14) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                }
                i12++;
            }
            sbA.append(charSequence);
        } else {
            sbA.append(charSequence);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String x(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10, @qd.l CharSequence charSequence, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        int i11;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = k.a(charSequence, "truncated", function1, "transform", prefix);
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            loop0: while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i12 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j10 & 255) < 128) {
                            int i17 = iArr[(i12 << 3) + i16];
                            i11 = i14;
                            if (i13 == i10) {
                                sbA.append(charSequence);
                                break loop0;
                            }
                            if (i13 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(function1.invoke(Integer.valueOf(i17)));
                            i13++;
                        } else {
                            i11 = i14;
                        }
                        j10 >>= i11;
                        i16++;
                        i14 = i11;
                    }
                    if (i15 != i14) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                }
                i12++;
            }
            sbA.append(postfix);
        } else {
            sbA.append(postfix);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    @qd.l
    public final String y(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        int i11;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            loop0: while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i12 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j10 & 255) < 128) {
                            int i17 = iArr[(i12 << 3) + i16];
                            if (i13 == i10) {
                                sbA.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i13 != 0) {
                                sbA.append(separator);
                            }
                            i11 = i14;
                            sbA.append(function1.invoke(Integer.valueOf(i17)));
                            i13++;
                        } else {
                            i11 = i14;
                        }
                        j10 >>= i11;
                        i16++;
                        i14 = i11;
                    }
                    if (i15 != i14) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                }
                i12++;
            }
            sbA.append(charSequence);
        } else {
            sbA.append(charSequence);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[PHI: r10
      0x0076: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x0035, B:18:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String z(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, @qd.l Function1<? super Integer, ? extends CharSequence> function1) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = k.a(charSequence, "postfix", function1, "transform", prefix);
        int[] iArr = this.f6188b;
        long[] jArr = this.f6187a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            loop0: while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j10 & 255) < 128) {
                            int i14 = iArr[(i10 << 3) + i13];
                            if (i11 == -1) {
                                sbA.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i11 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(function1.invoke(Integer.valueOf(i14)));
                            i11++;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
            sbA.append(charSequence);
        } else {
            sbA.append(charSequence);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    private s0() {
        this.f6187a = i3.f6016e;
        this.f6188b = t0.d();
    }
}