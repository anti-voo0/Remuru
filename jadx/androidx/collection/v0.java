package androidx.collection;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongFloatMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0006J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u001c\u001a\u00020\u001a2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0015H\u0081\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010 \u001a\u00020\u001a26\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b \u0010!J6\u0010\"\u001a\u00020\u001a2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u001a0\u0015H\u0086\bø\u0001\u0000¢\u0006\u0004\b\"\u0010\u001dJ6\u0010#\u001a\u00020\u001a2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u0015H\u0086\bø\u0001\u0000¢\u0006\u0004\b#\u0010\u001dJ-\u0010%\u001a\u00020\u00042\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\u00042\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J-\u0010*\u001a\u00020\u00162\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u001eH\u0086\bø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0086\n¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b.\u0010-J\u0015\u0010/\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b/\u00100JA\u00108\u001a\u0002072\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u0002012\b\b\u0002\u00104\u001a\u0002012\b\b\u0002\u00105\u001a\u00020\u00162\b\b\u0002\u00106\u001a\u000201H\u0007¢\u0006\u0004\b8\u00109J\u007f\u0010;\u001a\u0002072\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u0002012\b\b\u0002\u00104\u001a\u0002012\b\b\u0002\u00105\u001a\u00020\u00162\b\b\u0002\u00106\u001a\u00020128\b\u0004\u0010:\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u0002010\u001eH\u0087\bø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010)J\u001a\u0010?\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u000207H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\bC\u0010DR\u001c\u0010H\u001a\u00020E8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b%\u0010F\u0012\u0004\bG\u0010\u0003R\u001c\u0010J\u001a\u00020E8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0005\u0010F\u0012\u0004\bI\u0010\u0003R\u001c\u0010N\u001a\u00020K8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b'\u0010L\u0012\u0004\bM\u0010\u0003R\u001c\u0010Q\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b,\u0010O\u0012\u0004\bP\u0010\u0003R\u001c\u0010S\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b.\u0010O\u0012\u0004\bR\u0010\u0003R\u0011\u0010U\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bT\u0010)R\u0011\u0010W\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bV\u0010)\u0082\u0001\u0001X\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Y"}, d2 = {"Landroidx/collection/v0;", "", "<init>", "()V", "", "b", "()Z", "N", "x", "y", "", "key", "", "n", "(J)F", "defaultValue", "r", "(JF)F", "Lkotlin/Function0;", "s", "(JLkotlin/jvm/functions/Function0;)F", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "value", "j", "(Lkotlin/jvm/functions/Function2;)V", "l", "m", "predicate", "a", "(Lkotlin/jvm/functions/Function2;)Z", "c", "g", "()I", "h", "(Lkotlin/jvm/functions/Function2;)I", "d", "(J)Z", "e", "f", "(F)Z", "", "separator", "prefix", "postfix", "limit", "truncated", "", "E", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;)Ljava/lang/String;", "transform", "F", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "i", "(J)I", "", "[J", "q", "metadata", "p", "keys", "", "[F", "u", "values", "I", "v", "_capacity", "w", "_size", "o", "capacity", "t", "size", "Landroidx/collection/d2;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongFloatMap.kt\nandroidx/collection/LongFloatMap\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 3 LongSet.kt\nandroidx/collection/LongSetKt\n*L\n1#1,1036:1\n361#1,6:1039\n371#1,3:1046\n374#1,9:1050\n361#1,6:1059\n371#1,3:1066\n374#1,9:1070\n361#1,6:1079\n371#1,3:1086\n374#1,9:1090\n389#1,4:1099\n361#1,6:1103\n371#1,3:1110\n374#1,9:1114\n393#1:1123\n389#1,4:1124\n361#1,6:1128\n371#1,3:1135\n374#1,9:1139\n393#1:1148\n389#1,4:1149\n361#1,6:1153\n371#1,3:1160\n374#1,9:1164\n393#1:1173\n404#1,3:1174\n361#1,6:1177\n371#1,3:1184\n374#1,9:1188\n407#1:1197\n389#1,4:1198\n361#1,6:1202\n371#1,3:1209\n374#1,9:1213\n393#1:1222\n389#1,4:1223\n361#1,6:1227\n371#1,3:1234\n374#1,9:1238\n393#1:1247\n389#1,4:1248\n361#1,6:1252\n371#1,3:1259\n374#1,9:1263\n393#1:1272\n389#1,4:1273\n361#1,6:1277\n371#1,3:1284\n374#1,9:1288\n393#1:1297\n389#1,4:1298\n361#1,6:1302\n371#1,3:1309\n374#1,9:1313\n393#1:1322\n389#1,4:1323\n361#1,6:1327\n371#1,3:1334\n374#1,9:1338\n393#1:1347\n486#1,11:1364\n389#1,4:1375\n361#1,6:1379\n371#1,3:1386\n374#1,2:1390\n497#1,10:1392\n377#1,6:1402\n393#1:1408\n507#1,2:1409\n486#1,11:1411\n389#1,4:1422\n361#1,6:1426\n371#1,3:1433\n374#1,2:1437\n497#1,10:1439\n377#1,6:1449\n393#1:1455\n507#1,2:1456\n486#1,11:1458\n389#1,4:1469\n361#1,6:1473\n371#1,3:1480\n374#1,2:1484\n497#1,10:1486\n377#1,6:1496\n393#1:1502\n507#1,2:1503\n486#1,11:1505\n389#1,4:1516\n361#1,6:1520\n371#1,3:1527\n374#1,2:1531\n497#1,10:1533\n377#1,6:1543\n393#1:1549\n507#1,2:1550\n486#1,11:1552\n389#1,4:1563\n361#1,6:1567\n371#1,3:1574\n374#1,2:1578\n497#1,10:1580\n377#1,6:1590\n393#1:1596\n507#1,2:1597\n1399#2:1037\n1270#2:1038\n1399#2:1045\n1270#2:1049\n1399#2:1065\n1270#2:1069\n1399#2:1085\n1270#2:1089\n1399#2:1109\n1270#2:1113\n1399#2:1134\n1270#2:1138\n1399#2:1159\n1270#2:1163\n1399#2:1183\n1270#2:1187\n1399#2:1208\n1270#2:1212\n1399#2:1233\n1270#2:1237\n1399#2:1258\n1270#2:1262\n1399#2:1283\n1270#2:1287\n1399#2:1308\n1270#2:1312\n1399#2:1333\n1270#2:1337\n1179#2:1351\n1175#2:1352\n1372#2,3:1353\n1386#2,3:1356\n1312#2:1359\n1303#2:1360\n1297#2:1361\n1309#2:1362\n1393#2:1363\n1399#2:1385\n1270#2:1389\n1399#2:1432\n1270#2:1436\n1399#2:1479\n1270#2:1483\n1399#2:1526\n1270#2:1530\n1399#2:1573\n1270#2:1577\n881#3,3:1348\n*S KotlinDebug\n*F\n+ 1 LongFloatMap.kt\nandroidx/collection/LongFloatMap\n*L\n392#1:1039,6\n392#1:1046,3\n392#1:1050,9\n399#1:1059,6\n399#1:1066,3\n399#1:1070,9\n406#1:1079,6\n406#1:1086,3\n406#1:1090,9\n411#1:1099,4\n411#1:1103,6\n411#1:1110,3\n411#1:1114,9\n411#1:1123\n417#1:1124,4\n417#1:1128,6\n417#1:1135,3\n417#1:1139,9\n417#1:1148\n427#1:1149,4\n427#1:1153,6\n427#1:1160,3\n427#1:1164,9\n427#1:1173\n439#1:1174,3\n439#1:1177,6\n439#1:1184,3\n439#1:1188,9\n439#1:1197\n461#1:1198,4\n461#1:1202,6\n461#1:1209,3\n461#1:1213,9\n461#1:1222\n496#1:1223,4\n496#1:1227,6\n496#1:1234,3\n496#1:1238,9\n496#1:1247\n496#1:1248,4\n496#1:1252,6\n496#1:1259,3\n496#1:1263,9\n496#1:1272\n517#1:1273,4\n517#1:1277,6\n517#1:1284,3\n517#1:1288,9\n517#1:1297\n541#1:1298,4\n541#1:1302,6\n541#1:1309,3\n541#1:1313,9\n541#1:1322\n563#1:1323,4\n563#1:1327,6\n563#1:1334,3\n563#1:1338,9\n563#1:1347\n-1#1:1364,11\n-1#1:1375,4\n-1#1:1379,6\n-1#1:1386,3\n-1#1:1390,2\n-1#1:1392,10\n-1#1:1402,6\n-1#1:1408\n-1#1:1409,2\n-1#1:1411,11\n-1#1:1422,4\n-1#1:1426,6\n-1#1:1433,3\n-1#1:1437,2\n-1#1:1439,10\n-1#1:1449,6\n-1#1:1455\n-1#1:1456,2\n-1#1:1458,11\n-1#1:1469,4\n-1#1:1473,6\n-1#1:1480,3\n-1#1:1484,2\n-1#1:1486,10\n-1#1:1496,6\n-1#1:1502\n-1#1:1503,2\n-1#1:1505,11\n-1#1:1516,4\n-1#1:1520,6\n-1#1:1527,3\n-1#1:1531,2\n-1#1:1533,10\n-1#1:1543,6\n-1#1:1549\n-1#1:1550,2\n-1#1:1552,11\n-1#1:1563,4\n-1#1:1567,6\n-1#1:1574,3\n-1#1:1578,2\n-1#1:1580,10\n-1#1:1590,6\n-1#1:1596\n-1#1:1597,2\n366#1:1037\n373#1:1038\n392#1:1045\n392#1:1049\n399#1:1065\n399#1:1069\n406#1:1085\n406#1:1089\n411#1:1109\n411#1:1113\n417#1:1134\n417#1:1138\n427#1:1159\n427#1:1163\n439#1:1183\n439#1:1187\n461#1:1208\n461#1:1212\n496#1:1233\n496#1:1237\n496#1:1258\n496#1:1262\n517#1:1283\n517#1:1287\n541#1:1308\n541#1:1312\n563#1:1333\n563#1:1337\n583#1:1351\n586#1:1352\n590#1:1353,3\n591#1:1356,3\n592#1:1359\n593#1:1360\n593#1:1361\n597#1:1362\n600#1:1363\n-1#1:1385\n-1#1:1389\n-1#1:1432\n-1#1:1436\n-1#1:1479\n-1#1:1483\n-1#1:1526\n-1#1:1530\n-1#1:1573\n-1#1:1577\n582#1:1348,3\n*E\n"})
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public long[] f6258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public long[] f6259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public float[] f6260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public int f6261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public int f6262e;

    public /* synthetic */ v0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ String L(v0 v0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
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
        return v0Var.E(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public static /* synthetic */ String M(v0 v0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function2 function2, int i11, Object obj) {
        long[] jArr;
        long[] jArr2;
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
        StringBuilder sbA = q.a(charSequence5, "truncated", function2, "transform", prefix);
        long[] jArr3 = v0Var.f6259b;
        float[] fArr = v0Var.f6260c;
        long[] jArr4 = v0Var.f6258a;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i14 = 0;
            int i15 = 0;
            loop0: while (true) {
                long j10 = jArr4[i14];
                int i16 = i14;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8;
                    int i18 = 8 - ((~(i16 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j10 & 255) < 128) {
                            int i20 = (i16 << 3) + i19;
                            long j11 = jArr3[i20];
                            float f10 = fArr[i20];
                            if (i15 == i13) {
                                sbA.append(charSequence5);
                                break loop0;
                            }
                            if (i15 != 0) {
                                sbA.append(separator);
                            }
                            i12 = i17;
                            Long lValueOf = Long.valueOf(j11);
                            jArr2 = jArr4;
                            sbA.append((CharSequence) function2.invoke(lValueOf, Float.valueOf(f10)));
                            i15++;
                        } else {
                            jArr2 = jArr4;
                            i12 = i17;
                        }
                        j10 >>= i12;
                        i19++;
                        i17 = i12;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i18 != i17) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i16 == length) {
                    break;
                }
                i14 = i16 + 1;
                jArr4 = jArr;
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
    public static /* synthetic */ void p() {
    }

    @PublishedApi
    public static /* synthetic */ void q() {
    }

    @PublishedApi
    public static /* synthetic */ void u() {
    }

    public static /* synthetic */ void v() {
    }

    public static /* synthetic */ void w() {
    }

    @JvmOverloads
    @qd.l
    public final String A(@qd.l CharSequence separator) {
        Intrinsics.p(separator, "separator");
        return L(this, separator, null, null, 0, null, 30, null);
    }

    @JvmOverloads
    @qd.l
    public final String B(@qd.l CharSequence separator, @qd.l CharSequence prefix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        return L(this, separator, prefix, null, 0, null, 28, null);
    }

    @JvmOverloads
    @qd.l
    public final String C(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return L(this, separator, prefix, postfix, 0, null, 24, null);
    }

    @JvmOverloads
    @qd.l
    public final String D(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10) {
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        return L(this, separator, prefix, postfix, i10, null, 16, null);
    }

    @JvmOverloads
    @qd.l
    public final String E(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, int i10, @qd.l CharSequence charSequence2) {
        float[] fArr;
        long[] jArr;
        float[] fArr2;
        long[] jArr2;
        int i11;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = j.a(charSequence, "postfix", charSequence2, "truncated", prefix);
        long[] jArr3 = this.f6259b;
        float[] fArr3 = this.f6260c;
        long[] jArr4 = this.f6258a;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            loop0: while (true) {
                long j10 = jArr4[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i12 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j10 & 255) < 128) {
                            int i17 = (i12 << 3) + i16;
                            fArr2 = fArr3;
                            jArr2 = jArr4;
                            long j11 = jArr3[i17];
                            i11 = i14;
                            float f10 = fArr2[i17];
                            if (i13 == i10) {
                                sbA.append(charSequence2);
                                break loop0;
                            }
                            if (i13 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(j11);
                            sbA.append(org.objectweb.asm.signature.b.f117579d);
                            sbA.append(f10);
                            i13++;
                        } else {
                            fArr2 = fArr3;
                            jArr2 = jArr4;
                            i11 = i14;
                        }
                        j10 >>= i11;
                        i16++;
                        fArr3 = fArr2;
                        jArr4 = jArr2;
                        i14 = i11;
                    }
                    fArr = fArr3;
                    jArr = jArr4;
                    if (i15 != i14) {
                        break;
                    }
                } else {
                    fArr = fArr3;
                    jArr = jArr4;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                fArr3 = fArr;
                jArr4 = jArr;
            }
            sbA.append(charSequence);
        } else {
            sbA.append(charSequence);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0091 A[PHI: r12
      0x0091: PHI (r12v2 int) = (r12v1 int), (r12v3 int) binds: [B:6:0x0042, B:19:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String F(@qd.l CharSequence charSequence, @qd.l CharSequence prefix, @qd.l CharSequence postfix, int i10, @qd.l CharSequence charSequence2, @qd.l Function2<? super Long, ? super Float, ? extends CharSequence> function2) {
        CharSequence separator = charSequence;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(postfix, "postfix");
        StringBuilder sbA = q.a(charSequence2, "truncated", function2, "transform", prefix);
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            int i12 = 0;
            loop0: while (true) {
                long j10 = jArr2[i11];
                int i13 = i11;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j10 & 255) < 128) {
                            int i16 = (i13 << 3) + i15;
                            long j11 = jArr[i16];
                            float f10 = fArr[i16];
                            if (i12 == i10) {
                                sbA.append(charSequence2);
                                break loop0;
                            }
                            if (i12 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(function2.invoke(Long.valueOf(j11), Float.valueOf(f10)));
                            i12++;
                        }
                        j10 >>= 8;
                        i15++;
                        separator = charSequence;
                    }
                    if (i14 != 8) {
                        break;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i11 = i13 + 1;
                    separator = charSequence;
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

    @JvmOverloads
    @qd.l
    public final String G(@qd.l CharSequence charSequence, @qd.l CharSequence prefix, @qd.l CharSequence charSequence2, int i10, @qd.l Function2<? super Long, ? super Float, ? extends CharSequence> function2) {
        int i11;
        CharSequence separator = charSequence;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = q.a(charSequence2, "postfix", function2, "transform", prefix);
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            loop0: while (true) {
                long j10 = jArr2[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8;
                    int i15 = 8 - ((~(i12 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j10 & 255) < 128) {
                            int i17 = (i12 << 3) + i16;
                            long j11 = jArr[i17];
                            float f10 = fArr[i17];
                            i11 = i14;
                            if (i13 == i10) {
                                sbA.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i13 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(function2.invoke(Long.valueOf(j11), Float.valueOf(f10)));
                            i13++;
                        } else {
                            i11 = i14;
                        }
                        j10 >>= i11;
                        i16++;
                        separator = charSequence;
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
                separator = charSequence;
            }
            sbA.append(charSequence2);
        } else {
            sbA.append(charSequence2);
        }
        String string = sbA.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c A[PHI: r11
      0x008c: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x003a, B:20:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String H(@qd.l CharSequence separator, @qd.l CharSequence prefix, @qd.l CharSequence charSequence, @qd.l Function2<? super Long, ? super Float, ? extends CharSequence> function2) {
        int i10;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(prefix, "prefix");
        StringBuilder sbA = q.a(charSequence, "postfix", function2, "transform", prefix);
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            int i12 = 0;
            loop0: while (true) {
                long j10 = jArr2[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i11 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j10 & 255) < 128) {
                            int i16 = (i11 << 3) + i15;
                            long j11 = jArr[i16];
                            float f10 = fArr[i16];
                            i10 = i13;
                            if (i12 == -1) {
                                sbA.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i12 != 0) {
                                sbA.append(separator);
                            }
                            sbA.append(function2.invoke(Long.valueOf(j11), Float.valueOf(f10)));
                            i12++;
                        } else {
                            i10 = i13;
                        }
                        j10 >>= i10;
                        i15++;
                        i13 = i10;
                    }
                    if (i14 != i13) {
                        break;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080 A[PHI: r10
      0x0080: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x0030, B:20:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String I(@qd.l CharSequence separator, @qd.l CharSequence charSequence, @qd.l Function2<? super Long, ? super Float, ? extends CharSequence> function2) {
        int i10;
        Intrinsics.p(separator, "separator");
        StringBuilder sbA = q.a(charSequence, "prefix", function2, "transform", charSequence);
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            int i12 = 0;
            loop0: while (true) {
                long j10 = jArr2[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i11 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j10 & 255) < 128) {
                            int i16 = (i11 << 3) + i15;
                            long j11 = jArr[i16];
                            float f10 = fArr[i16];
                            if (i12 == -1) {
                                sbA.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i12 != 0) {
                                sbA.append(separator);
                            }
                            Long lValueOf = Long.valueOf(j11);
                            i10 = i13;
                            sbA.append(function2.invoke(lValueOf, Float.valueOf(f10)));
                            i12++;
                        } else {
                            i10 = i13;
                        }
                        j10 >>= i10;
                        i15++;
                        i13 = i10;
                    }
                    if (i14 != i13) {
                        break;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087 A[PHI: r11
      0x0087: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0035, B:20:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String J(@qd.l CharSequence separator, @qd.l Function2<? super Long, ? super Float, ? extends CharSequence> transform) {
        int i10;
        Intrinsics.p(separator, "separator");
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            int i12 = 0;
            loop0: while (true) {
                long j10 = jArr2[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i11 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j10 & 255) < 128) {
                            int i16 = (i11 << 3) + i15;
                            long j11 = jArr[i16];
                            float f10 = fArr[i16];
                            i10 = i13;
                            if (i12 == -1) {
                                sb2.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i12 != 0) {
                                sb2.append(separator);
                            }
                            sb2.append(transform.invoke(Long.valueOf(j11), Float.valueOf(f10)));
                            i12++;
                        } else {
                            i10 = i13;
                        }
                        j10 >>= i10;
                        i15++;
                        i13 = i10;
                    }
                    if (i14 != i13) {
                        break;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x007d A[PHI: r10
      0x007d: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:6:0x002b, B:20:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @JvmOverloads
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String K(@qd.l Function2<? super Long, ? super Float, ? extends CharSequence> transform) {
        int i10;
        Intrinsics.p(transform, "transform");
        StringBuilder sb2 = new StringBuilder("");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i11 = 0;
            int i12 = 0;
            loop0: while (true) {
                long j10 = jArr2[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i11 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j10 & 255) < 128) {
                            int i16 = (i11 << 3) + i15;
                            long j11 = jArr[i16];
                            float f10 = fArr[i16];
                            if (i12 == -1) {
                                sb2.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i12 != 0) {
                                sb2.append((CharSequence) ", ");
                            }
                            Long lValueOf = Long.valueOf(j11);
                            i10 = i13;
                            sb2.append(transform.invoke(lValueOf, Float.valueOf(f10)));
                            i12++;
                        } else {
                            i10 = i13;
                        }
                        j10 >>= i10;
                        i15++;
                        i13 = i10;
                    }
                    if (i14 != i13) {
                        break;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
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

    public final boolean N() {
        return this.f6262e == 0;
    }

    public final boolean a(@qd.l Function2<? super Long, ? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        if (!predicate.invoke(Long.valueOf(jArr[i13]), Float.valueOf(fArr[i13])).booleanValue()) {
                            return false;
                        }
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
        return this.f6262e != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(@qd.l Function2<? super Long, ? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            if (predicate.invoke(Long.valueOf(jArr[i13]), Float.valueOf(fArr[i13])).booleanValue()) {
                                return true;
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
        return false;
    }

    public final boolean d(long j10) {
        return e(j10);
    }

    public final boolean e(long j10) {
        return i(j10) >= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@qd.m Object obj) {
        boolean z10;
        long[] jArr;
        boolean z11;
        long[] jArr2;
        boolean z12 = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (v0Var.f6262e != this.f6262e) {
            return false;
        }
        long[] jArr3 = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr4 = this.f6258a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        loop0: while (true) {
            long j10 = jArr4[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        z11 = z12;
                        jArr2 = jArr3;
                        long j11 = jArr2[i13];
                        float f10 = fArr[i13];
                        int i14 = v0Var.i(j11);
                        if (i14 < 0 || f10 != v0Var.f6260c[i14]) {
                            break loop0;
                        }
                    } else {
                        z11 = z12;
                        jArr2 = jArr3;
                    }
                    j10 >>= 8;
                    i12++;
                    z12 = z11;
                    jArr3 = jArr2;
                }
                z10 = z12;
                jArr = jArr3;
                if (i11 != 8) {
                    return z10;
                }
            } else {
                z10 = z12;
                jArr = jArr3;
            }
            if (i10 == length) {
                return z10;
            }
            i10++;
            z12 = z10;
            jArr3 = jArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f10) {
        float[] fArr = this.f6260c;
        long[] jArr = this.f6258a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && f10 == fArr[(i10 << 3) + i12]) {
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

    public final int g() {
        return this.f6262e;
    }

    public final int h(@qd.l Function2<? super Long, ? super Float, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128) {
                        int i14 = (i10 << 3) + i13;
                        if (predicate.invoke(Long.valueOf(jArr[i14]), Float.valueOf(fArr[i14])).booleanValue()) {
                            i11++;
                        }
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

    public int hashCode() {
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int iHashCode = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        long j11 = jArr[i13];
                        iHashCode += Float.hashCode(fArr[i13]) ^ Long.hashCode(j11);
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

    @PublishedApi
    public final int i(long j10) {
        int iHashCode = Long.hashCode(j10) * i3.f6021j;
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f6261d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f6258a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = (((long) i11) * i3.f6022k) ^ j11;
            for (long j13 = (~j12) & (j12 - i3.f6022k) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j13) >> 3) + i13) & i12;
                if (this.f6259b[iNumberOfTrailingZeros] == j10) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j11 & ((~j11) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
    }

    public final void j(@qd.l Function2<? super Long, ? super Float, Unit> block) {
        Intrinsics.p(block, "block");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        block.invoke(Long.valueOf(jArr[i13]), Float.valueOf(fArr[i13]));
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
        long[] jArr = this.f6258a;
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

    public final void l(@qd.l Function1<? super Long, Unit> block) {
        Intrinsics.p(block, "block");
        long[] jArr = this.f6259b;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr2[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        block.invoke(Long.valueOf(jArr[(i10 << 3) + i12]));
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

    public final void m(@qd.l Function1<? super Float, Unit> block) {
        Intrinsics.p(block, "block");
        float[] fArr = this.f6260c;
        long[] jArr = this.f6258a;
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
                        block.invoke(Float.valueOf(fArr[(i10 << 3) + i12]));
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

    public final float n(long j10) {
        int i10 = i(j10);
        if (i10 >= 0) {
            return this.f6260c[i10];
        }
        r.f.f("Cannot find value for key " + j10);
        throw null;
    }

    public final int o() {
        return this.f6261d;
    }

    public final float r(long j10, float f10) {
        int i10 = i(j10);
        return i10 >= 0 ? this.f6260c[i10] : f10;
    }

    public final float s(long j10, @qd.l Function0<Float> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        int i10 = i(j10);
        return i10 < 0 ? defaultValue.invoke().floatValue() : this.f6260c[i10];
    }

    public final int t() {
        return this.f6262e;
    }

    @qd.l
    public String toString() {
        int i10;
        int i11;
        if (x()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        long[] jArr = this.f6259b;
        float[] fArr = this.f6260c;
        long[] jArr2 = this.f6258a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            while (true) {
                long j10 = jArr2[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((255 & j10) < 128) {
                            int i16 = (i12 << 3) + i15;
                            i11 = i12;
                            long j11 = jArr[i16];
                            float f10 = fArr[i16];
                            sb2.append(j11);
                            sb2.append("=");
                            sb2.append(f10);
                            i13++;
                            if (i13 < this.f6262e) {
                                sb2.append(", ");
                            }
                        } else {
                            i11 = i12;
                        }
                        j10 >>= 8;
                        i15++;
                        i12 = i11;
                    }
                    int i17 = i12;
                    if (i14 != 8) {
                        break;
                    }
                    i10 = i17;
                } else {
                    i10 = i12;
                }
                if (i10 == length) {
                    break;
                }
                i12 = i10 + 1;
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    public final boolean x() {
        return this.f6262e == 0;
    }

    public final boolean y() {
        return this.f6262e != 0;
    }

    @JvmOverloads
    @qd.l
    public final String z() {
        return L(this, null, null, null, 0, null, 31, null);
    }

    private v0() {
        this.f6258a = i3.f6016e;
        this.f6259b = h1.d();
        this.f6260c = d0.i();
    }
}