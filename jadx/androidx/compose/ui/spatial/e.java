package androidx.compose.ui.spatial;

import androidx.compose.runtime.internal.y0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.f0;

/* JADX INFO: compiled from: RectList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013Jg\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u001fJU\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u0016\u0010$J\u0015\u0010%\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J5\u0010'\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b+\u0010,J5\u0010-\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J=\u0010/\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b/\u00100J%\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J;\u00108\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00042$\u00107\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b06¢\u0006\u0004\b8\u00109J/\u0010;\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00042\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0:¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b?\u0010&J\u0015\u0010@\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\bB\u0010>JD\u0010D\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0CH\u0086\b¢\u0006\u0004\bD\u0010EJD\u0010F\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0CH\u0086\b¢\u0006\u0004\bF\u0010EJD\u0010G\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0CH\u0086\b¢\u0006\u0004\bG\u0010EJ<\u0010I\u001a\u00020\u000b2*\u00107\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0HH\u0086\b¢\u0006\u0004\bI\u0010JJ4\u0010\u0015\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u00042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0CH\u0086\b¢\u0006\u0004\b\u0015\u0010LJD\u0010N\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u00042*\u00107\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0HH\u0086\b¢\u0006\u0004\bN\u0010OJ7\u0010K\u001a\u00020Q2\u0006\u0010P\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\bK\u0010RJÎ\u0001\u0010W\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u008b\u0001\u00107\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(V\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u000b0SH\u0086\b¢\u0006\u0004\bW\u0010XJ8\u0010Y\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u000b¢\u0006\u0004\b[\u0010\u0003J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0003J0\u0010]\u001a\u00020\u000b2\u001e\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\\H\u0086\b¢\u0006\u0004\b]\u0010^J\r\u0010`\u001a\u00020_¢\u0006\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010bR\u0016\u0010d\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010bR\u0016\u0010f\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b?\u0010eR\u0011\u0010h\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bg\u0010\u0006¨\u0006i"}, d2 = {"Landroidx/compose/ui/spatial/e;", "", "<init>", "()V", "", "a", "()I", "actualSize", "currentSize", "", "currentItems", "", "A", "(II[J)V", "", "stackMeta", "deltaX", "deltaY", "F", "(JII)V", "value", "l", "t", "r", "b", "parentId", "", "focusable", "gesturable", "hasCallbacks", "parentIndexInRectList", "(IIIIIIZZZI)V", "offsetFromParentX", "offsetFromParentY", "width", "height", "(IIIIIIZZZ)V", "z", "(I)Z", "B", "(IIIII)Z", "C", "(IZZ)Z", "D", "(IZ)Z", "w", "(IIIII)V", "x", "(IIIIII)V", "id", "E", "(III)V", "u", "(I)V", "Lkotlin/Function4;", "block", "G", "(ILkotlin/jvm/functions/Function4;)Z", "Lkotlin/Function2;", "H", "(ILkotlin/jvm/functions/Function2;)Z", "p", "(I)J", "c", "q", "(I)I", "v", "Lkotlin/Function1;", "k", "(IIIILkotlin/jvm/functions/Function1;)V", "i", "h", "Lkotlin/Function5;", "m", "(Lkotlin/jvm/functions/Function5;)V", "y", "(IILkotlin/jvm/functions/Function1;)V", "index", "j", "(ILkotlin/jvm/functions/Function5;)V", "searchAxis", "", "(IIIII)[I", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "score", "f", "(IIIIIILkotlin/jvm/functions/Function6;)V", "g", "(IIIII)I", "e", "Lkotlin/Function3;", "n", "(Lkotlin/jvm/functions/Function3;)V", "", "d", "()Ljava/lang/String;", "[J", "items", "stack", "I", "itemsSize", "o", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,1268:1\n106#1,8:1269\n1051#2:1277\n1051#2:1278\n1063#2:1279\n1170#2:1280\n1064#2:1281\n1170#2:1282\n1065#2:1283\n1170#2:1284\n1066#2:1285\n1170#2:1286\n1067#2,4:1287\n1072#2:1291\n1106#2,3:1292\n1072#2:1295\n1137#2:1296\n1139#2:1297\n1072#2:1298\n1072#2:1299\n1051#2:1300\n1051#2:1301\n1123#2:1302\n1072#2:1303\n1094#2,4:1304\n1098#2:1309\n1072#2:1310\n1130#2,4:1311\n1134#2:1316\n1072#2:1317\n1051#2:1318\n1051#2:1319\n1123#2:1320\n1137#2:1321\n1139#2:1322\n1085#2,2:1323\n1072#2:1325\n1137#2:1326\n1139#2:1327\n1072#2:1328\n1137#2:1329\n1139#2:1330\n1051#2:1331\n1051#2:1332\n1123#2:1333\n1085#2,2:1334\n1063#2:1336\n1170#2:1337\n1064#2:1338\n1170#2:1339\n1065#2:1340\n1170#2:1341\n1066#2:1342\n1170#2:1343\n1067#2,4:1344\n1072#2:1348\n1075#2:1349\n1082#2:1350\n1075#2:1351\n1137#2,3:1352\n1051#2:1355\n1137#2,3:1356\n1051#2:1359\n1123#2:1360\n1082#2:1361\n1085#2,2:1362\n1072#2:1364\n1123#2:1365\n1072#2:1366\n1137#2:1367\n1139#2:1368\n1137#2:1369\n1139#2:1370\n1072#2:1371\n1072#2:1372\n1072#2:1373\n1072#2:1374\n1072#2:1375\n1051#2:1376\n1051#2:1377\n1160#2,2:1378\n1072#2:1380\n1051#2:1381\n1051#2:1382\n1114#2:1383\n1160#2,2:1384\n1072#2:1386\n1051#2:1387\n1051#2:1388\n1111#2:1389\n1160#2,2:1390\n1072#2:1392\n1072#2:1393\n1137#2:1394\n1139#2:1395\n1137#2:1396\n1139#2:1397\n1051#2:1398\n1160#2,2:1399\n1072#2:1401\n1160#2,2:1402\n1137#2:1404\n1139#2:1405\n1137#2:1406\n1139#2:1407\n1072#2:1408\n1137#2:1409\n1139#2:1410\n1137#2:1411\n1139#2:1412\n1072#2:1413\n1137#2:1414\n1139#2:1415\n1137#2:1416\n1139#2:1417\n1137#2:1418\n1139#2:1419\n1137#2:1420\n1139#2:1421\n1072#2:1422\n1091#2:1423\n1117#2:1424\n1072#2:1425\n1072#2:1426\n1075#2:1427\n1137#2:1428\n1139#2:1429\n1137#2:1430\n1139#2:1431\n1082#2:1432\n1117#2:1433\n1111#2:1434\n1114#2:1435\n703#3:1308\n703#3:1315\n*S KotlinDebug\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectList\n*L\n156#1:1269,8\n159#1:1277\n160#1:1278\n162#1:1279\n162#1:1280\n162#1:1281\n162#1:1282\n162#1:1283\n162#1:1284\n162#1:1285\n162#1:1286\n162#1:1287,4\n185#1:1291\n187#1:1292,3\n229#1:1295\n231#1:1296\n232#1:1297\n270#1:1298\n299#1:1299\n300#1:1300\n301#1:1301\n302#1:1302\n325#1:1303\n326#1:1304,4\n326#1:1309\n343#1:1310\n345#1:1311,4\n345#1:1316\n372#1:1317\n374#1:1318\n375#1:1319\n376#1:1320\n377#1:1321\n378#1:1322\n380#1:1323,2\n409#1:1325\n411#1:1326\n412#1:1327\n423#1:1328\n425#1:1329\n426#1:1330\n429#1:1331\n430#1:1332\n431#1:1333\n434#1:1334,2\n452#1:1336\n452#1:1337\n452#1:1338\n452#1:1339\n452#1:1340\n452#1:1341\n452#1:1342\n452#1:1343\n452#1:1344,4\n491#1:1348\n492#1:1349\n493#1:1350\n501#1:1351\n504#1:1352,3\n504#1:1355\n506#1:1356,3\n506#1:1359\n507#1:1360\n508#1:1361\n512#1:1362,2\n528#1:1364\n529#1:1365\n545#1:1366\n549#1:1367\n550#1:1368\n551#1:1369\n552#1:1370\n570#1:1371\n589#1:1372\n606#1:1373\n628#1:1374\n645#1:1375\n658#1:1376\n659#1:1377\n667#1:1378,2\n671#1:1380\n683#1:1381\n684#1:1382\n691#1:1383\n695#1:1384,2\n699#1:1386\n712#1:1387\n713#1:1388\n720#1:1389\n724#1:1390,2\n725#1:1392\n742#1:1393\n743#1:1394\n744#1:1395\n745#1:1396\n746#1:1397\n758#1:1398\n766#1:1399,2\n768#1:1401\n797#1:1402,2\n799#1:1404\n800#1:1405\n801#1:1406\n802#1:1407\n803#1:1408\n835#1:1409\n836#1:1410\n837#1:1411\n838#1:1412\n880#1:1413\n881#1:1414\n882#1:1415\n883#1:1416\n884#1:1417\n915#1:1418\n916#1:1419\n917#1:1420\n918#1:1421\n928#1:1422\n965#1:1423\n977#1:1424\n980#1:1425\n995#1:1426\n996#1:1427\n997#1:1428\n998#1:1429\n999#1:1430\n1000#1:1431\n1001#1:1432\n1002#1:1433\n1003#1:1434\n1004#1:1435\n326#1:1308\n345#1:1315\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36065d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public long[] f36066a = new long[192];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public long[] f36067b = new long[192];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public int f36068c;

    private final void A(int i10, int i11, long[] jArr) {
        int iMax = Math.max(i10 * 2, i11 + 3);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
        Intrinsics.o(jArrCopyOf, "copyOf(...)");
        this.f36066a = jArrCopyOf;
        long[] jArrCopyOf2 = Arrays.copyOf(this.f36067b, iMax);
        Intrinsics.o(jArrCopyOf2, "copyOf(...)");
        this.f36067b = jArrCopyOf2;
    }

    private final void F(long j10, int i10, int i11) {
        int i12;
        char c10;
        char c11;
        long[] jArr = this.f36066a;
        long[] jArr2 = this.f36067b;
        jArr2[0] = j10;
        int i13 = 1;
        while (i13 > 0) {
            i13--;
            long j11 = jArr2[i13];
            int i14 = 33554431;
            int i15 = ((int) j11) & 33554431;
            char c12 = 25;
            int i16 = ((int) (j11 >> 25)) & 33554431;
            char c13 = '2';
            int i17 = ((int) (j11 >> 50)) & 1023;
            int i18 = i17 == 1023 ? this.f36068c : (i17 * 3) + i16;
            if (i16 < 0) {
                return;
            }
            while (i16 < jArr.length - 2 && i16 < i18) {
                int i19 = i16 + 2;
                long j12 = jArr[i19];
                if ((((int) (j12 >> c12)) & i14) == i15) {
                    long j13 = jArr[i16];
                    int i20 = i16 + 1;
                    i12 = i14;
                    c10 = c12;
                    long j14 = jArr[i20];
                    c11 = c13;
                    jArr[i16] = (((long) (((int) j13) + i11)) & 4294967295L) | (((long) (((int) (j13 >> 32)) + i10)) << 32);
                    jArr[i20] = (((long) (((int) j14) + i11)) & 4294967295L) | (((long) (((int) (j14 >> 32)) + i10)) << 32);
                    jArr[i19] = (((j12 >> 63) & 1) << 60) | j12;
                    if ((((int) (j12 >> c11)) & 1023) > 0) {
                        jArr2[i13] = (i.d() & j12) | (((long) ((i16 + 3) & i12)) << c10);
                        i13++;
                    }
                } else {
                    i12 = i14;
                    c10 = c12;
                    c11 = c13;
                }
                i16 += 3;
                i14 = i12;
                c12 = c10;
                c13 = c11;
            }
        }
    }

    private final int a() {
        long[] jArr = this.f36066a;
        int i10 = this.f36068c;
        int i11 = i10 + 3;
        this.f36068c = i11;
        int length = jArr.length;
        if (length <= i11) {
            A(length, i10, jArr);
        }
        return i10;
    }

    public static /* synthetic */ void s(e eVar, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, boolean z12, int i16, int i17, Object obj) {
        if ((i17 & 32) != 0) {
            i15 = -1;
        }
        if ((i17 & 64) != 0) {
            z10 = false;
        }
        if ((i17 & 128) != 0) {
            z11 = false;
        }
        if ((i17 & 256) != 0) {
            z12 = false;
        }
        if ((i17 & 512) != 0) {
            i16 = -1;
        }
        eVar.r(i10, i11, i12, i13, i14, i15, z10, z11, z12, i16);
    }

    public final boolean B(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i16 = this.f36068c;
        for (int i17 = 0; i17 < jArr.length - 2 && i17 < i16; i17 += 3) {
            int i18 = i17 + 2;
            long j10 = jArr[i18];
            if ((((int) j10) & 33554431) == i15) {
                jArr[i17] = (((long) i11) << 32) | (((long) i12) & 4294967295L);
                jArr[i17 + 1] = (((long) i13) << 32) | (((long) i14) & 4294967295L);
                jArr[i18] = (((j10 >> 63) & 1) << 60) | j10;
                return true;
            }
        }
        return false;
    }

    public final boolean C(int i10, boolean z10, boolean z11) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j10 = jArr[i14];
            if ((((int) j10) & 33554431) == i11) {
                jArr[i14] = ((z10 ? 1L : 0L) * f0.f110427r) | ((-6917529027641081857L) & j10) | ((z11 ? 1L : 0L) * 4611686018427387904L);
                return true;
            }
        }
        return false;
    }

    public final boolean D(int i10, boolean z10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j10 = jArr[i14];
            if ((((int) j10) & 33554431) == i11) {
                jArr[i14] = ((z10 ? 1L : 0L) * Long.MIN_VALUE) | (8070450532247928831L & j10) | ((z10 ? 1L : 0L) * 1152921504606846976L);
                return true;
            }
        }
        return false;
    }

    public final void E(int i10, int i11, int i12) {
        F((((long) Math.min(this.f36068c / 3, 1023)) << 50) | (((long) 0) << 25) | ((long) (i10 & 33554431)), i11, i12);
    }

    public final boolean G(int i10, @qd.l Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                long j10 = jArr[i13];
                long j11 = jArr[i13 + 1];
                function4.H(Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
                return true;
            }
        }
        return false;
    }

    public final boolean H(int i10, @qd.l Function2<? super Long, ? super Long, Unit> function2) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                function2.invoke(Long.valueOf(jArr[i13]), Long.valueOf(jArr[i13 + 1]));
                return true;
            }
        }
        return false;
    }

    public final void b() {
        long[] jArr = this.f36066a;
        int i10 = this.f36068c;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            int i12 = i11 + 2;
            jArr[i12] = jArr[i12] & (-1152921504606846977L);
        }
    }

    public final boolean c(int i10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        long[] jArr = this.f36066a;
        int i10 = this.f36068c;
        int i11 = 0;
        while (i11 < jArr.length - 2 && i11 < i10) {
            long j10 = jArr[i11];
            long j11 = jArr[i11 + 1];
            long j12 = jArr[i11 + 2];
            long[] jArr2 = jArr;
            int i12 = i10;
            StringBuilder sb3 = sb2;
            StringBuilder sb4 = new StringBuilder("id=");
            sb4.append(((int) j12) & 33554431);
            sb4.append(", rect=[");
            sb4.append((int) (j10 >> 32));
            sb4.append(StringUtil.COMMA);
            sb4.append((int) j10);
            sb4.append(StringUtil.COMMA);
            sb4.append((int) (j11 >> 32));
            sb4.append(StringUtil.COMMA);
            d.a(sb4, (int) j11, "], parent=", 33554431 & ((int) (j12 >> 25)), ", lastChildOffset=");
            d.a(sb4, ((int) (j12 >> 50)) & 1023, ", updated=", ((int) (j12 >> 60)) & 1, ", focusable=");
            sb4.append(((int) (j12 >> 61)) & 1);
            sb4.append(", gesturable=");
            sb4.append(((int) (j12 >> 62)) & 1);
            sb3.append(sb4.toString());
            sb3.append('\n');
            i11 += 3;
            jArr = jArr2;
            sb2 = sb3;
            i10 = i12;
        }
        return sb2.toString();
    }

    public final void e() {
        long[] jArr = this.f36066a;
        int i10 = this.f36068c;
        long[] jArr2 = this.f36067b;
        int i11 = 0;
        for (int i12 = 0; i12 < jArr.length - 2 && i11 < jArr2.length - 2 && i12 < i10; i12 += 3) {
            int i13 = i12 + 2;
            if (jArr[i13] != i.e()) {
                jArr2[i11] = jArr[i12];
                jArr2[i11 + 1] = jArr[i12 + 1];
                jArr2[i11 + 2] = jArr[i13];
                i11 += 3;
            }
        }
        this.f36068c = i11;
        this.f36066a = jArr2;
        this.f36067b = jArr;
    }

    public final void f(int i10, int i11, int i12, int i13, int i14, int i15, @qd.l Function6<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function6) {
        int i16;
        int[] iArrY = y(i10, i12, i13, i14, i15);
        long[] jArr = this.f36066a;
        int i17 = 1;
        int i18 = 0;
        int i19 = 0;
        while (i18 <= i11) {
            int iMin = Integer.MAX_VALUE;
            int i20 = 0;
            while (i20 < iArrY.length) {
                int i21 = iArrY[i20];
                if (i21 > i17) {
                    iMin = Math.min(iMin, i21);
                }
                if (i21 == i17) {
                    int i22 = i20 * 3;
                    long j10 = jArr[i22];
                    long j11 = jArr[i22 + 1];
                    i16 = i17;
                    function6.K(Integer.valueOf(i21), Integer.valueOf(((int) jArr[i22 + 2]) & 33554431), Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
                    i19++;
                    if (i19 == i11) {
                        return;
                    }
                } else {
                    i16 = i17;
                }
                i20++;
                i17 = i16;
            }
            i18++;
            i17 = iMin;
        }
    }

    public final int g(int i10, int i11, int i12, int i13, int i14) {
        long[] jArr = this.f36066a;
        int i15 = this.f36068c;
        int i16 = Integer.MAX_VALUE;
        int i17 = -1;
        for (int i18 = 0; i18 < jArr.length - 2 && i18 < i15; i18 += 3) {
            long j10 = jArr[i18];
            int i19 = i18 + 1;
            long j11 = jArr[i19];
            int iA = i.a(i10, i11, i12, i13, i14, (int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
            boolean z10 = (iA < i16) & (iA > 0);
            if (z10) {
                i16 = iA;
            }
            if (z10) {
                i17 = i19;
            }
        }
        if (i17 < 0 || i17 >= jArr.length) {
            return -1;
        }
        return ((int) jArr[i17]) & 33554431;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i10, int i11, int i12, int i13, @qd.l Function1<? super Integer, Unit> function1) {
        long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        long j11 = (((long) i12) << 32) | (((long) i13) & 4294967295L);
        long[] jArr = this.f36066a;
        int i14 = this.f36068c;
        for (int i15 = 0; i15 < jArr.length - 2 && i15 < i14; i15 += 3) {
            long j12 = jArr[i15 + 2];
            if ((((int) (j12 >> 61)) & 1) != 0) {
                if (((((j11 - jArr[i15]) - o0.d.f114482g) | ((jArr[i15 + 1] - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                    function1.invoke(Integer.valueOf(((int) j12) & 33554431));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i10, int i11, int i12, int i13, @qd.l Function1<? super Integer, Unit> function1) {
        long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        long j11 = (((long) i12) << 32) | (((long) i13) & 4294967295L);
        long[] jArr = this.f36066a;
        int i14 = this.f36068c;
        for (int i15 = 0; i15 < jArr.length - 2 && i15 < i14; i15 += 3) {
            long j12 = jArr[i15 + 2];
            if ((((int) (j12 >> 62)) & 1) != 0) {
                if (((((j11 - jArr[i15]) - o0.d.f114482g) | ((jArr[i15 + 1] - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                    function1.invoke(Integer.valueOf(((int) j12) & 33554431));
                }
            }
        }
    }

    public final void j(int i10, @qd.l Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function5) {
        long[] jArr = this.f36066a;
        int i11 = this.f36068c;
        long j10 = jArr[i10];
        long j11 = jArr[i10 + 1];
        for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
            if (i12 != i10) {
                long j12 = jArr[i12];
                long j13 = jArr[i12 + 1];
                if (((((j11 - j12) - o0.d.f114482g) | ((j13 - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                    function5.v(Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) j12), Integer.valueOf((int) (j13 >> 32)), Integer.valueOf((int) j13), Integer.valueOf(((int) jArr[i12 + 2]) & 33554431));
                }
            }
        }
    }

    public final void k(int i10, int i11, int i12, int i13, @qd.l Function1<? super Integer, Unit> function1) {
        long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        long j11 = (((long) i12) << 32) | (((long) i13) & 4294967295L);
        long[] jArr = this.f36066a;
        int i14 = this.f36068c;
        for (int i15 = 0; i15 < jArr.length - 2 && i15 < i14; i15 += 3) {
            if (((((j11 - jArr[i15]) - o0.d.f114482g) | ((jArr[i15 + 1] - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                function1.invoke(Integer.valueOf(((int) jArr[i15 + 2]) & 33554431));
            }
        }
    }

    public final void l(int i10, int i11, @qd.l Function1<? super Integer, Unit> function1) {
        long j10 = (((long) i11) & 4294967295L) | (((long) i10) << 32);
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if (((((j10 - jArr[i13]) - o0.d.f114482g) | ((jArr[i13 + 1] - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                function1.invoke(Integer.valueOf(((int) jArr[i13 + 2]) & 33554431));
            }
        }
    }

    public final void m(@qd.l Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function5) {
        long[] jArr = this.f36066a;
        int i10 = this.f36068c;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            long j10 = jArr[i11];
            long j11 = jArr[i11 + 1];
            function5.v(Integer.valueOf(((int) jArr[i11 + 2]) & 33554431), Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
        }
    }

    public final void n(@qd.l Function3<? super Integer, ? super Long, ? super Long, Unit> function3) {
        long[] jArr = this.f36066a;
        int i10 = this.f36068c;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            long j10 = jArr[i11 + 2];
            if ((((int) (j10 >> 60)) & 1) != 0) {
                function3.r(Integer.valueOf(((int) j10) & 33554431), Long.valueOf(jArr[i11]), Long.valueOf(jArr[i11 + 1]));
            }
        }
    }

    public final int o() {
        return this.f36068c / 3;
    }

    public final long p(int i10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                return jArr[i13];
            }
        }
        return Long.MAX_VALUE;
    }

    public final int q(int i10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                return i13;
            }
        }
        return -1;
    }

    public final void r(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, boolean z12, int i16) {
        long[] jArr = this.f36066a;
        int i17 = this.f36068c;
        int i18 = i17 + 3;
        this.f36068c = i18;
        int length = jArr.length;
        if (length <= i18) {
            A(length, i17, jArr);
        }
        long[] jArr2 = this.f36066a;
        jArr2[i17] = (((long) i11) << 32) | (((long) i12) & 4294967295L);
        jArr2[i17 + 1] = (((long) i13) << 32) | (((long) i14) & 4294967295L);
        int i19 = i15 & 33554431;
        jArr2[i17 + 2] = ((z12 ? 1L : 0L) << 63) | ((z11 ? 1L : 0L) << 62) | ((z10 ? 1L : 0L) << 61) | (((long) 1) << 60) | (((long) Math.min(0, 1023)) << 50) | (((long) i19) << 25) | ((long) (i10 & 33554431));
        if (i15 < 0) {
            return;
        }
        for (int i20 = i16 != -1 ? i16 : i17 - 3; i20 >= 0; i20 -= 3) {
            int i21 = i20 + 2;
            long j10 = jArr2[i21];
            if ((((int) j10) & 33554431) == i19) {
                jArr2[i21] = (j10 & i.c()) | (((long) Math.min((i17 - i20) / 3, 1023)) << 50);
                return;
            }
        }
    }

    public final void t(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, boolean z12) {
        int i16 = i10 & 33554431;
        long[] jArr = this.f36066a;
        for (int i17 = this.f36068c - 3; i17 >= 0; i17 -= 3) {
            if ((((int) jArr[i17 + 2]) & 33554431) == i11) {
                long j10 = jArr[i17];
                int i18 = ((int) (j10 >> 32)) + i12;
                int i19 = ((int) j10) + i13;
                r(i16, i18, i19, i18 + i14, i19 + i15, i11, z10, z11, z12, i17);
                return;
            }
        }
    }

    public final void u(int i10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j10 = jArr[i14];
            if ((((int) j10) & 33554431) == i11) {
                jArr[i14] = (((j10 >> 63) & 1) << 60) | j10;
                return;
            }
        }
    }

    public final long v(int i10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            long j10 = jArr[i13 + 2];
            if ((((int) j10) & 33554431) == i11) {
                return j10;
            }
        }
        return i.e();
    }

    public final void w(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i16 = this.f36068c;
        for (int i17 = 0; i17 < jArr.length - 2 && i17 < i16; i17 += 3) {
            int i18 = i17 + 2;
            long j10 = jArr[i18];
            if ((((int) j10) & 33554431) == i15) {
                long j11 = jArr[i17];
                jArr[i17] = (((long) i12) & 4294967295L) | (((long) i11) << 32);
                int i19 = i17;
                jArr[i17 + 1] = (((long) i14) & 4294967295L) | (((long) i13) << 32);
                jArr[i18] = (((j10 >> 63) & 1) << 60) | j10;
                int i20 = i11 - ((int) (j11 >> 32));
                int i21 = i12 - ((int) j11);
                if ((i20 != 0) || (i21 != 0)) {
                    F((i.d() & j10) | (((long) ((i19 + 3) & 33554431)) << 25), i20, i21);
                    return;
                }
                return;
            }
        }
    }

    public final void x(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16;
        long j10;
        int i17 = 33554431;
        int i18 = i10 & 33554431;
        int i19 = this.f36068c;
        int i20 = 0;
        for (long[] jArr = this.f36066a; i20 < jArr.length - 2 && i20 < i19; jArr = jArr) {
            if ((((int) jArr[i20 + 2]) & i17) == i11) {
                long j11 = jArr[i20];
                int i21 = ((int) (j11 >> 32)) + i12;
                int i22 = ((int) j11) + i13;
                int i23 = i21 + i14;
                int i24 = i22 + i15;
                do {
                    i20 += 3;
                    if (i20 >= jArr.length - 2 || i20 >= i19) {
                        break;
                    }
                    i16 = i20 + 2;
                    j10 = jArr[i16];
                } while ((((int) j10) & i17) != i18);
                int i25 = i17;
                long j12 = jArr[i20];
                int i26 = i21 - ((int) (j12 >> 32));
                int i27 = i22 - ((int) j12);
                long[] jArr2 = jArr;
                jArr2[i20] = (((long) i22) & 4294967295L) | (((long) i21) << 32);
                jArr2[i20 + 1] = (((long) i23) << 32) | (((long) i24) & 4294967295L);
                jArr2[i16] = (((j10 >> 63) & 1) << 60) | j10;
                if (i26 == 0 && i27 == 0) {
                    return;
                }
                F((i.d() & j10) | (((long) ((i20 + 3) & i25)) << 25), i26, i27);
                return;
            }
            i20 += 3;
            i17 = i17;
        }
    }

    @qd.l
    public final int[] y(int i10, int i11, int i12, int i13, int i14) {
        long[] jArr = this.f36066a;
        int i15 = this.f36068c / 3;
        int[] iArr = new int[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            int i17 = i16 * 3;
            if (i17 < 0 || i17 >= jArr.length - 1) {
                break;
            }
            long j10 = jArr[i17];
            long j11 = jArr[i17 + 1];
            iArr[i16] = i.a(i10, i11, i12, i13, i14, (int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
        }
        return iArr;
    }

    public final boolean z(int i10) {
        int i11 = i10 & 33554431;
        long[] jArr = this.f36066a;
        int i12 = this.f36068c;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            if ((((int) jArr[i14]) & 33554431) == i11) {
                jArr[i13] = -1;
                jArr[i13 + 1] = -1;
                jArr[i14] = i.e();
                return true;
            }
        }
        return false;
    }
}