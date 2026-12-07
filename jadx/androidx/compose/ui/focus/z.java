package androidx.compose.ui.focus;

import android.os.Trace;
import android.view.KeyEvent;
import androidx.collection.i2;
import androidx.collection.n2;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.key.d;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusOwnerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJd\u0010\u0017\u001a\u00020\u0012\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\r*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u0011H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018J0\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u0019*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0082\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00102\u001a\u00020\u00122\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u00103J/\u00105\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u00104\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b9\u00108J\u001f\u0010;\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010:\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010<J7\u0010?\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020&2\b\u0010=\u001a\u0004\u0018\u00010(2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0\u0011H\u0016¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bD\u0010%J%\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020E2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\b2\u0006\u0010F\u001a\u00020IH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0012H\u0016¢\u0006\u0004\bL\u0010/J\u000f\u0010M\u001a\u00020\u0012H\u0016¢\u0006\u0004\bM\u0010/J\u0017\u0010O\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u001cH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00122\u0006\u0010N\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0012H\u0016¢\u0006\u0004\bT\u0010/J\u0011\u0010U\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\bH\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010a\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010^\u001a\u0004\b_\u0010\u001e\"\u0004\b`\u0010PR\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010cR\u001a\u0010h\u001a\u00020e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010f\u001a\u0004\b\\\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010jR \u0010q\u001a\b\u0012\u0004\u0012\u00020m0l8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010n\u001a\u0004\bo\u0010pR.\u0010u\u001a\u0004\u0018\u00010\u001c2\b\u0010r\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bU\u0010^\u001a\u0004\bs\u0010\u001e\"\u0004\bt\u0010PR*\u0010y\u001a\u00020\b2\u0006\u0010r\u001a\u00020\b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010v\u001a\u0004\bw\u0010X\"\u0004\bx\u00103R\u0014\u0010}\u001a\u00020z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, d2 = {"Landroidx/compose/ui/focus/z;", "Landroidx/compose/ui/focus/y;", "Landroidx/compose/ui/focus/h1;", "platformFocusOwner", "Landroidx/compose/ui/node/z1;", "owner", "<init>", "(Landroidx/compose/ui/focus/h1;Landroidx/compose/ui/node/z1;)V", "", "forced", "refreshFocusEvents", "G", "(ZZ)Z", "Landroidx/compose/ui/node/j;", "T", "Landroidx/compose/ui/node/o1;", "type", "Lkotlin/Function1;", "", "onPreVisit", "Lkotlin/Function0;", "onVisit", "onPostVisit", "N", "(Landroidx/compose/ui/node/j;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "L", "(Landroidx/compose/ui/node/j;I)Ljava/lang/Object;", "Landroidx/compose/ui/focus/z0;", "I", "()Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/g0$d;", "K", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/input/key/c;", "keyEvent", "O", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/focus/h;", "focusDirection", "Lo0/j;", "previouslyFocusedRect", "d", "(Landroidx/compose/ui/focus/h;Lo0/j;)Z", "D", "(ILo0/j;)Z", "E", "()V", "g", "force", "e", "(Z)V", "clearOwnerFocus", "s", "(ZZZI)Z", "u", "(I)Z", "c", "wrapAroundForOneDimensionalFocus", "x", "(IZ)Z", "focusedRect", "onFound", "F", "(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "onFocusedItem", "z", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "l", "Landroidx/compose/ui/input/rotary/e;", "event", "p", "(Landroidx/compose/ui/input/rotary/e;Lkotlin/jvm/functions/Function0;)Z", "Ls0/c;", "C", "(Ls0/c;)Z", "q", "f", "node", "y", "(Landroidx/compose/ui/focus/z0;)V", "Landroidx/compose/ui/focus/m;", "w", "(Landroidx/compose/ui/focus/m;)V", "o", "h", "()Lo0/j;", "t", "()Z", "A", "a", "Landroidx/compose/ui/focus/h1;", "b", "Landroidx/compose/ui/node/z1;", "Landroidx/compose/ui/focus/z0;", "J", "M", "rootFocusNode", "Landroidx/compose/ui/focus/q;", "Landroidx/compose/ui/focus/q;", "focusInvalidationManager", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/g0;", "()Landroidx/compose/ui/g0;", "modifier", "Landroidx/collection/i2;", "Landroidx/collection/i2;", "keysCurrentlyDown", "Landroidx/collection/n2;", "Landroidx/compose/ui/focus/r;", "Landroidx/collection/n2;", "i", "()Landroidx/collection/n2;", "listeners", "value", "m", "v", "activeFocusTargetNode", "Z", "r", "j", "isFocusCaptured", "Landroidx/compose/ui/focus/v0;", "B", "()Landroidx/compose/ui/focus/v0;", "rootState", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFocusOwnerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusOwnerImpl.kt\nandroidx/compose/ui/focus/FocusOwnerImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 11 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 12 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 13 ObjectList.kt\nandroidx/collection/ObjectList\n+ 14 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n*L\n1#1,626:1\n517#1:824\n518#1:850\n520#1:905\n506#1:990\n507#1:1082\n508#1:1088\n509#1,2:1142\n511#1:1197\n512#1:1203\n517#1:1205\n518#1:1231\n520#1:1286\n506#1:1288\n507#1:1380\n508#1:1386\n509#1,2:1440\n511#1:1495\n512#1:1501\n517#1:1503\n518#1:1529\n520#1:1584\n506#1:1586\n507#1:1678\n508#1:1684\n509#1,2:1738\n511#1:1793\n512#1:1799\n517#1:1801\n518#1:1827\n520#1:1882\n517#1:1998\n518#1:2024\n520#1:2079\n119#2:627\n119#2:719\n131#2:823\n131#2:906\n131#2:989\n143#2:1204\n143#2:1287\n135#2:1502\n135#2:1585\n159#2:1800\n159#2:1883\n159#2:1997\n159#2:2080\n119#2:2453\n119#2:2537\n119#2:2631\n131#2:2632\n119#2:2652\n269#3,6:628\n101#3:634\n102#3,8:639\n586#3,12:647\n602#3,2:660\n604#3,8:665\n612#3,9:676\n621#3,8:688\n111#3,7:696\n321#3,5:720\n159#3:725\n160#3:730\n161#3,3:734\n164#3:738\n165#3,9:740\n573#3:749\n586#3,6:750\n592#3,3:761\n589#3,9:764\n602#3,2:774\n604#3,17:779\n621#3,8:799\n174#3,6:807\n269#3,6:825\n101#3:831\n102#3,8:836\n586#3,6:844\n594#3:851\n589#3,9:852\n602#3,2:862\n604#3,8:867\n612#3,9:878\n621#3,8:890\n111#3,7:898\n315#3:907\n269#3,6:908\n101#3:914\n102#3,8:919\n586#3,6:927\n316#3:933\n594#3:934\n589#3,9:935\n602#3,2:945\n604#3,8:950\n612#3,9:961\n621#3,8:973\n111#3,7:981\n318#3:988\n290#3,6:991\n269#3,6:997\n101#3:1003\n102#3,8:1008\n586#3,6:1016\n296#3,3:1022\n592#3,3:1025\n589#3,9:1028\n602#3,2:1038\n604#3,8:1043\n612#3,9:1054\n621#3,8:1066\n111#3,7:1074\n299#3:1081\n573#3:1089\n586#3,18:1090\n604#3,8:1111\n612#3,9:1122\n621#3,8:1134\n573#3:1144\n586#3,18:1145\n604#3,8:1166\n612#3,9:1177\n621#3,8:1189\n269#3,6:1206\n101#3:1212\n102#3,8:1217\n586#3,6:1225\n594#3:1232\n589#3,9:1233\n602#3,2:1243\n604#3,8:1248\n612#3,9:1259\n621#3,8:1271\n111#3,7:1279\n290#3,6:1289\n269#3,6:1295\n101#3:1301\n102#3,8:1306\n586#3,6:1314\n296#3,3:1320\n592#3,3:1323\n589#3,9:1326\n602#3,2:1336\n604#3,8:1341\n612#3,9:1352\n621#3,8:1364\n111#3,7:1372\n299#3:1379\n573#3:1387\n586#3,18:1388\n604#3,8:1409\n612#3,9:1420\n621#3,8:1432\n573#3:1442\n586#3,18:1443\n604#3,8:1464\n612#3,9:1475\n621#3,8:1487\n269#3,6:1504\n101#3:1510\n102#3,8:1515\n586#3,6:1523\n594#3:1530\n589#3,9:1531\n602#3,2:1541\n604#3,8:1546\n612#3,9:1557\n621#3,8:1569\n111#3,7:1577\n290#3,6:1587\n269#3,6:1593\n101#3:1599\n102#3,8:1604\n586#3,6:1612\n296#3,3:1618\n592#3,3:1621\n589#3,9:1624\n602#3,2:1634\n604#3,8:1639\n612#3,9:1650\n621#3,8:1662\n111#3,7:1670\n299#3:1677\n573#3:1685\n586#3,18:1686\n604#3,8:1707\n612#3,9:1718\n621#3,8:1730\n573#3:1740\n586#3,18:1741\n604#3,8:1762\n612#3,9:1773\n621#3,8:1785\n269#3,6:1802\n101#3:1808\n102#3,8:1813\n586#3,6:1821\n594#3:1828\n589#3,9:1829\n602#3,2:1839\n604#3,8:1844\n612#3,9:1855\n621#3,8:1867\n111#3,7:1875\n290#3,6:1884\n269#3,6:1890\n101#3:1896\n102#3,8:1901\n586#3,6:1909\n296#3,3:1915\n592#3,3:1918\n589#3,9:1921\n602#3,2:1931\n604#3,8:1936\n612#3,9:1947\n621#3,8:1959\n111#3,7:1967\n299#3:1974\n269#3,6:1999\n101#3:2005\n102#3,8:2010\n586#3,6:2018\n594#3:2025\n589#3,9:2026\n602#3,2:2036\n604#3,8:2041\n612#3,9:2052\n621#3,8:2064\n111#3,7:2072\n290#3,6:2081\n269#3,6:2087\n101#3:2093\n102#3,8:2098\n586#3,6:2106\n296#3,3:2112\n592#3,3:2115\n589#3,9:2118\n602#3,2:2128\n604#3,8:2133\n612#3,9:2144\n621#3,8:2156\n111#3,7:2164\n299#3:2171\n290#3,6:2177\n269#3,6:2183\n101#3:2189\n102#3,8:2194\n586#3,6:2202\n296#3,3:2208\n592#3,3:2211\n589#3,9:2214\n602#3,2:2224\n604#3,8:2229\n612#3,9:2240\n621#3,8:2252\n111#3,7:2260\n299#3:2267\n573#3:2273\n586#3,12:2274\n602#3,2:2287\n604#3,8:2292\n612#3,9:2303\n621#3,8:2315\n573#3:2323\n586#3,12:2324\n602#3,2:2337\n604#3,8:2342\n612#3,9:2353\n621#3,8:2365\n269#3,6:2378\n101#3:2384\n102#3,8:2389\n586#3,12:2397\n602#3,2:2410\n604#3,8:2415\n612#3,9:2426\n621#3,8:2438\n111#3,7:2446\n346#3,6:2454\n190#3:2460\n191#3:2465\n192#3,3:2469\n195#3,6:2473\n352#3:2479\n573#3:2480\n586#3,12:2481\n602#3,2:2494\n604#3,17:2499\n621#3,8:2519\n353#3:2527\n201#3,8:2528\n354#3:2536\n346#3,6:2538\n190#3:2544\n191#3:2549\n192#3,3:2553\n195#3,6:2557\n352#3:2563\n573#3:2564\n586#3,12:2565\n602#3,2:2578\n604#3,17:2583\n621#3,8:2603\n353#3:2611\n201#3,8:2612\n354#3:2620\n213#3,8:2634\n221#3,6:2646\n228#3,3:2654\n57#4,4:635\n57#4,4:726\n57#4,4:832\n57#4,4:915\n57#4,4:1004\n57#4,4:1213\n57#4,4:1302\n57#4,4:1511\n57#4,4:1600\n57#4,4:1809\n57#4,4:1897\n57#4,4:2006\n57#4,4:2094\n57#4,4:2190\n57#4,4:2385\n57#4,4:2461\n57#4,4:2545\n103#4,4:2627\n57#4,4:2642\n247#5:659\n247#5:773\n247#5:861\n247#5:944\n247#5:1037\n247#5:1242\n247#5:1335\n247#5:1540\n247#5:1633\n247#5:1838\n247#5:1930\n247#5:2035\n247#5:2127\n247#5:2223\n247#5:2286\n247#5:2336\n247#5:2409\n247#5:2493\n247#5:2577\n247#5:2653\n240#6,3:662\n243#6,3:685\n240#6,3:776\n243#6,3:796\n240#6,3:864\n243#6,3:887\n240#6,3:947\n243#6,3:970\n240#6,3:1040\n243#6,3:1063\n240#6,3:1108\n243#6,3:1131\n240#6,3:1163\n243#6,3:1186\n240#6,3:1245\n243#6,3:1268\n240#6,3:1338\n243#6,3:1361\n240#6,3:1406\n243#6,3:1429\n240#6,3:1461\n243#6,3:1484\n240#6,3:1543\n243#6,3:1566\n240#6,3:1636\n243#6,3:1659\n240#6,3:1704\n243#6,3:1727\n240#6,3:1759\n243#6,3:1782\n240#6,3:1841\n243#6,3:1864\n240#6,3:1933\n243#6,3:1956\n240#6,3:2038\n243#6,3:2061\n240#6,3:2130\n243#6,3:2153\n240#6,3:2226\n243#6,3:2249\n240#6,3:2289\n243#6,3:2312\n240#6,3:2339\n243#6,3:2362\n240#6,3:2412\n243#6,3:2435\n240#6,3:2496\n243#6,3:2516\n240#6,3:2580\n243#6,3:2600\n1107#7:673\n1085#7,2:674\n1107#7:731\n1085#7,2:732\n1107#7:875\n1085#7,2:876\n1107#7:958\n1085#7,2:959\n1107#7:1051\n1085#7,2:1052\n1107#7:1119\n1085#7,2:1120\n1107#7:1174\n1085#7,2:1175\n1107#7:1256\n1085#7,2:1257\n1107#7:1349\n1085#7,2:1350\n1107#7:1417\n1085#7,2:1418\n1107#7:1472\n1085#7,2:1473\n1107#7:1554\n1085#7,2:1555\n1107#7:1647\n1085#7,2:1648\n1107#7:1715\n1085#7,2:1716\n1107#7:1770\n1085#7,2:1771\n1107#7:1852\n1085#7,2:1853\n1107#7:1944\n1085#7,2:1945\n1107#7:2049\n1085#7,2:2050\n1107#7:2141\n1085#7,2:2142\n1107#7:2237\n1085#7,2:2238\n1107#7:2300\n1085#7,2:2301\n1107#7:2350\n1085#7,2:2351\n1107#7:2423\n1085#7,2:2424\n1107#7:2466\n1085#7,2:2467\n1107#7:2550\n1085#7,2:2551\n262#8:703\n263#8,2:705\n265#8,5:708\n270#8:718\n271#8,5:756\n276#8:813\n277#8:817\n1#9:704\n1#9:2657\n516#10:707\n424#10,5:713\n519#10:737\n44#10:739\n429#10,3:814\n519#10:2472\n519#10:2556\n27#11,5:818\n53#12,5:1083\n35#12,5:1198\n53#12,5:1381\n35#12,5:1496\n53#12,5:1679\n35#12,5:1794\n53#12,5:1975\n35#12,5:1980\n53#12,5:1985\n103#12:1990\n35#12,5:1991\n104#12:1996\n35#12,5:2172\n53#12,5:2268\n35#12,5:2373\n287#13,6:2621\n55#14:2633\n*S KotlinDebug\n*F\n+ 1 FocusOwnerImpl.kt\nandroidx/compose/ui/focus/FocusOwnerImpl\n*L\n372#1:824\n372#1:850\n372#1:905\n375#1:990\n375#1:1082\n375#1:1088\n375#1:1142,2\n375#1:1197\n375#1:1203\n398#1:1205\n398#1:1231\n398#1:1286\n400#1:1288\n400#1:1380\n400#1:1386\n400#1:1440,2\n400#1:1495\n400#1:1501\n423#1:1503\n423#1:1529\n423#1:1584\n425#1:1586\n425#1:1678\n425#1:1684\n425#1:1738,2\n425#1:1793\n425#1:1799\n445#1:1801\n445#1:1827\n445#1:1882\n473#1:1998\n473#1:2024\n473#1:2079\n241#1:627\n346#1:719\n372#1:823\n373#1:906\n376#1:989\n398#1:1204\n401#1:1287\n423#1:1502\n426#1:1585\n445#1:1800\n448#1:1883\n473#1:1997\n476#1:2080\n531#1:2453\n542#1:2537\n583#1:2631\n583#1:2632\n584#1:2652\n241#1:628,6\n241#1:634\n241#1:639,8\n241#1:647,12\n241#1:660,2\n241#1:665,8\n241#1:676,9\n241#1:688,8\n241#1:696,7\n346#1:720,5\n346#1:725\n346#1:730\n346#1:734,3\n346#1:738\n346#1:740,9\n346#1:749\n346#1:750,6\n346#1:761,3\n346#1:764,9\n346#1:774,2\n346#1:779,17\n346#1:799,8\n346#1:807,6\n372#1:825,6\n372#1:831\n372#1:836,8\n372#1:844,6\n372#1:851\n372#1:852,9\n372#1:862,2\n372#1:867,8\n372#1:878,9\n372#1:890,8\n372#1:898,7\n373#1:907\n373#1:908,6\n373#1:914\n373#1:919,8\n373#1:927,6\n373#1:933\n373#1:934\n373#1:935,9\n373#1:945,2\n373#1:950,8\n373#1:961,9\n373#1:973,8\n373#1:981,7\n373#1:988\n375#1:991,6\n375#1:997,6\n375#1:1003\n375#1:1008,8\n375#1:1016,6\n375#1:1022,3\n375#1:1025,3\n375#1:1028,9\n375#1:1038,2\n375#1:1043,8\n375#1:1054,9\n375#1:1066,8\n375#1:1074,7\n375#1:1081\n375#1:1089\n375#1:1090,18\n375#1:1111,8\n375#1:1122,9\n375#1:1134,8\n375#1:1144\n375#1:1145,18\n375#1:1166,8\n375#1:1177,9\n375#1:1189,8\n398#1:1206,6\n398#1:1212\n398#1:1217,8\n398#1:1225,6\n398#1:1232\n398#1:1233,9\n398#1:1243,2\n398#1:1248,8\n398#1:1259,9\n398#1:1271,8\n398#1:1279,7\n400#1:1289,6\n400#1:1295,6\n400#1:1301\n400#1:1306,8\n400#1:1314,6\n400#1:1320,3\n400#1:1323,3\n400#1:1326,9\n400#1:1336,2\n400#1:1341,8\n400#1:1352,9\n400#1:1364,8\n400#1:1372,7\n400#1:1379\n400#1:1387\n400#1:1388,18\n400#1:1409,8\n400#1:1420,9\n400#1:1432,8\n400#1:1442\n400#1:1443,18\n400#1:1464,8\n400#1:1475,9\n400#1:1487,8\n423#1:1504,6\n423#1:1510\n423#1:1515,8\n423#1:1523,6\n423#1:1530\n423#1:1531,9\n423#1:1541,2\n423#1:1546,8\n423#1:1557,9\n423#1:1569,8\n423#1:1577,7\n425#1:1587,6\n425#1:1593,6\n425#1:1599\n425#1:1604,8\n425#1:1612,6\n425#1:1618,3\n425#1:1621,3\n425#1:1624,9\n425#1:1634,2\n425#1:1639,8\n425#1:1650,9\n425#1:1662,8\n425#1:1670,7\n425#1:1677\n425#1:1685\n425#1:1686,18\n425#1:1707,8\n425#1:1718,9\n425#1:1730,8\n425#1:1740\n425#1:1741,18\n425#1:1762,8\n425#1:1773,9\n425#1:1785,8\n445#1:1802,6\n445#1:1808\n445#1:1813,8\n445#1:1821,6\n445#1:1828\n445#1:1829,9\n445#1:1839,2\n445#1:1844,8\n445#1:1855,9\n445#1:1867,8\n445#1:1875,7\n448#1:1884,6\n448#1:1890,6\n448#1:1896\n448#1:1901,8\n448#1:1909,6\n448#1:1915,3\n448#1:1918,3\n448#1:1921,9\n448#1:1931,2\n448#1:1936,8\n448#1:1947,9\n448#1:1959,8\n448#1:1967,7\n448#1:1974\n473#1:1999,6\n473#1:2005\n473#1:2010,8\n473#1:2018,6\n473#1:2025\n473#1:2026,9\n473#1:2036,2\n473#1:2041,8\n473#1:2052,9\n473#1:2064,8\n473#1:2072,7\n476#1:2081,6\n476#1:2087,6\n476#1:2093\n476#1:2098,8\n476#1:2106,6\n476#1:2112,3\n476#1:2115,3\n476#1:2118,9\n476#1:2128,2\n476#1:2133,8\n476#1:2144,9\n476#1:2156,8\n476#1:2164,7\n476#1:2171\n506#1:2177,6\n506#1:2183,6\n506#1:2189\n506#1:2194,8\n506#1:2202,6\n506#1:2208,3\n506#1:2211,3\n506#1:2214,9\n506#1:2224,2\n506#1:2229,8\n506#1:2240,9\n506#1:2252,8\n506#1:2260,7\n506#1:2267\n508#1:2273\n508#1:2274,12\n508#1:2287,2\n508#1:2292,8\n508#1:2303,9\n508#1:2315,8\n510#1:2323\n510#1:2324,12\n510#1:2337,2\n510#1:2342,8\n510#1:2353,9\n510#1:2365,8\n517#1:2378,6\n517#1:2384\n517#1:2389,8\n517#1:2397,12\n517#1:2410,2\n517#1:2415,8\n517#1:2426,9\n517#1:2438,8\n517#1:2446,7\n531#1:2454,6\n531#1:2460\n531#1:2465\n531#1:2469,3\n531#1:2473,6\n531#1:2479\n531#1:2480\n531#1:2481,12\n531#1:2494,2\n531#1:2499,17\n531#1:2519,8\n531#1:2527\n531#1:2528,8\n531#1:2536\n542#1:2538,6\n542#1:2544\n542#1:2549\n542#1:2553,3\n542#1:2557,6\n542#1:2563\n542#1:2564\n542#1:2565,12\n542#1:2578,2\n542#1:2583,17\n542#1:2603,8\n542#1:2611\n542#1:2612,8\n542#1:2620\n583#1:2634,8\n583#1:2646,6\n583#1:2654,3\n241#1:635,4\n346#1:726,4\n372#1:832,4\n373#1:915,4\n375#1:1004,4\n398#1:1213,4\n400#1:1302,4\n423#1:1511,4\n425#1:1600,4\n445#1:1809,4\n448#1:1897,4\n473#1:2006,4\n476#1:2094,4\n506#1:2190,4\n517#1:2385,4\n531#1:2461,4\n542#1:2545,4\n575#1:2627,4\n583#1:2642,4\n241#1:659\n346#1:773\n372#1:861\n373#1:944\n375#1:1037\n398#1:1242\n400#1:1335\n423#1:1540\n425#1:1633\n445#1:1838\n448#1:1930\n473#1:2035\n476#1:2127\n506#1:2223\n508#1:2286\n510#1:2336\n517#1:2409\n531#1:2493\n542#1:2577\n584#1:2653\n241#1:662,3\n241#1:685,3\n346#1:776,3\n346#1:796,3\n372#1:864,3\n372#1:887,3\n373#1:947,3\n373#1:970,3\n375#1:1040,3\n375#1:1063,3\n375#1:1108,3\n375#1:1131,3\n375#1:1163,3\n375#1:1186,3\n398#1:1245,3\n398#1:1268,3\n400#1:1338,3\n400#1:1361,3\n400#1:1406,3\n400#1:1429,3\n400#1:1461,3\n400#1:1484,3\n423#1:1543,3\n423#1:1566,3\n425#1:1636,3\n425#1:1659,3\n425#1:1704,3\n425#1:1727,3\n425#1:1759,3\n425#1:1782,3\n445#1:1841,3\n445#1:1864,3\n448#1:1933,3\n448#1:1956,3\n473#1:2038,3\n473#1:2061,3\n476#1:2130,3\n476#1:2153,3\n506#1:2226,3\n506#1:2249,3\n508#1:2289,3\n508#1:2312,3\n510#1:2339,3\n510#1:2362,3\n517#1:2412,3\n517#1:2435,3\n531#1:2496,3\n531#1:2516,3\n542#1:2580,3\n542#1:2600,3\n241#1:673\n241#1:674,2\n346#1:731\n346#1:732,2\n372#1:875\n372#1:876,2\n373#1:958\n373#1:959,2\n375#1:1051\n375#1:1052,2\n375#1:1119\n375#1:1120,2\n375#1:1174\n375#1:1175,2\n398#1:1256\n398#1:1257,2\n400#1:1349\n400#1:1350,2\n400#1:1417\n400#1:1418,2\n400#1:1472\n400#1:1473,2\n423#1:1554\n423#1:1555,2\n425#1:1647\n425#1:1648,2\n425#1:1715\n425#1:1716,2\n425#1:1770\n425#1:1771,2\n445#1:1852\n445#1:1853,2\n448#1:1944\n448#1:1945,2\n473#1:2049\n473#1:2050,2\n476#1:2141\n476#1:2142,2\n506#1:2237\n506#1:2238,2\n508#1:2300\n508#1:2301,2\n510#1:2350\n510#1:2351,2\n517#1:2423\n517#1:2424,2\n531#1:2466\n531#1:2467,2\n542#1:2550\n542#1:2551,2\n346#1:703\n346#1:705,2\n346#1:708,5\n346#1:718\n346#1:756,5\n346#1:813\n346#1:817\n346#1:704\n346#1:707\n346#1:713,5\n346#1:737\n346#1:739\n346#1:814,3\n531#1:2472\n542#1:2556\n361#1:818,5\n375#1:1083,5\n375#1:1198,5\n400#1:1381,5\n400#1:1496,5\n425#1:1679,5\n425#1:1794,5\n451#1:1975,5\n458#1:1980,5\n461#1:1985,5\n467#1:1990\n467#1:1991,5\n467#1:1996\n480#1:2172,5\n507#1:2268,5\n511#1:2373,5\n570#1:2621,6\n583#1:2633\n*E\n"})
public final class z implements y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f32136j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h1 f32137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final z1 f32138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private z0 f32139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final q f32140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f32141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private i2 f32142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final n2<r> f32143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private z0 f32144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32145i;

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32146a;

        static {
            int[] iArr = new int[androidx.compose.ui.focus.d.values().length];
            try {
                iArr[androidx.compose.ui.focus.d.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.focus.d.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.focus.d.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.ui.focus.d.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32146a = iArr;
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/z0;", "it", "", "d", "(Landroidx/compose/ui/focus/z0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<z0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f32147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z f32148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<z0, Boolean> f32149d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z0 z0Var, z zVar, Function1<? super z0, Boolean> function1) {
            super(1);
            this.f32147b = z0Var;
            this.f32148c = zVar;
            this.f32149d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(z0 z0Var) {
            boolean zBooleanValue;
            if (Intrinsics.g(z0Var, this.f32147b)) {
                zBooleanValue = false;
            } else {
                if (Intrinsics.g(z0Var, this.f32148c.J())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = this.f32149d.invoke(z0Var).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0006*\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"androidx/compose/ui/focus/z$c", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/focus/z0;", "e", "()Landroidx/compose/ui/focus/z0;", "node", "", "f", "(Landroidx/compose/ui/focus/z0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends androidx.compose.ui.node.g1<z0> {
        c() {
        }

        @Override // androidx.compose.ui.node.g1
        public g0.d a() {
            return z.this.J();
        }

        @Override // androidx.compose.ui.node.g1
        public void c(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("RootFocusTarget");
        }

        @Override // androidx.compose.ui.node.g1
        public /* bridge */ /* synthetic */ void d(g0.d dVar) {
        }

        public z0 e() {
            return z.this.J();
        }

        @Override // androidx.compose.ui.node.g1
        public boolean equals(Object obj) {
            return obj == this;
        }

        public void f(z0 z0Var) {
        }

        @Override // androidx.compose.ui.node.g1
        public int hashCode() {
            return z.this.J().hashCode();
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/z0;", "it", "", "d", "(Landroidx/compose/ui/focus/z0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<z0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Boolean> f32151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f32152c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef<Boolean> objectRef, int i10) {
            super(1);
            this.f32151b = objectRef;
            this.f32152c = i10;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(z0 z0Var) {
            this.f32151b.f108336a = Boolean.valueOf(z0Var.n6(this.f32152c));
            return this.f32151b.f108336a;
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/z0;", "it", "", "d", "(Landroidx/compose/ui/focus/z0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<z0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f32153b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i10) {
            super(1);
            this.f32153b = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(z0 z0Var) {
            return Boolean.valueOf(z0Var.n6(this.f32153b));
        }
    }

    /* JADX INFO: compiled from: FocusOwnerImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/z0;", "it", "", "d", "(Landroidx/compose/ui/focus/z0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<z0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f32154b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i10) {
            super(1);
            this.f32154b = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(z0 z0Var) {
            return Boolean.valueOf(z0Var.n6(this.f32154b));
        }
    }

    public z(@qd.l h1 h1Var, @qd.l z1 z1Var) {
        this.f32137a = h1Var;
        this.f32138b = z1Var;
        d1.f32041b.getClass();
        this.f32139c = new z0(d1.b(), false, null, null, 14, null);
        this.f32140d = new q(this, z1Var);
        this.f32141e = new c();
        this.f32143g = new n2<>(1, null);
    }

    private final boolean G(boolean z10, boolean z11) {
        k1 k1VarD0;
        if (m() != null) {
            if (this.f32145i && !z10) {
                return false;
            }
            z0 z0VarM = m();
            v(null);
            if (z11 && z0VarM != null) {
                z0VarM.mc(this.f32145i ? w0.Captured : w0.Active, w0.Inactive);
                if (!z0VarM.z().Lb()) {
                    u0.a.i("visitAncestors called on an unattached node");
                }
                g0.d dVarHb = z0VarM.z().Hb();
                androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarM);
                while (l0VarZ != null) {
                    if ((androidx.compose.ui.focus.a.a(l0VarZ) & 1024) != 0) {
                        while (dVarHb != null) {
                            if ((dVarHb.Eb() & 1024) != 0) {
                                g0.d dVarS = dVarHb;
                                androidx.compose.runtime.collection.d dVar = null;
                                while (dVarS != null) {
                                    if (dVarS instanceof z0) {
                                        ((z0) dVarS).mc(w0.ActiveParent, w0.Inactive);
                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    dVarS = androidx.compose.ui.node.k.s(dVar);
                                }
                            }
                            dVarHb = dVarHb.Hb();
                        }
                    }
                    l0VarZ = l0VarZ.L0();
                    dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
                }
            }
        }
        return true;
    }

    static /* synthetic */ boolean H(z zVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return zVar.G(z10, z11);
    }

    private final z0 I() {
        return c1.b(this.f32139c);
    }

    private final g0.d K(androidx.compose.ui.node.j jVar) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitLocalDescendants called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        g0.d dVar = null;
        if ((dVarZ.yb() & 9216) != 0) {
            for (g0.d dVarZb = dVarZ.zb(); dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & 9216) != 0) {
                    if ((dVarZb.Eb() & 1024) != 0) {
                        break;
                    }
                    dVar = dVarZb;
                }
            }
        }
        return dVar;
    }

    private final <T> T L(androidx.compose.ui.node.j jVar, int i10) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarZ = jVar.z();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarZ = dVarZ.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarZ = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    private final <T extends androidx.compose.ui.node.j> void N(androidx.compose.ui.node.j jVar, int i10, Function1<? super T, Unit> function1, Function0<Unit> function0, Function1<? super T, Unit> function12) {
        k1 k1VarD0;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & i10) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & i10) != 0) {
                        Intrinsics.P();
                        throw null;
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        if (jVar.z() != null) {
            Intrinsics.P();
            throw null;
        }
        function0.invoke();
        if (jVar.z() == null) {
            return;
        }
        Intrinsics.P();
        throw null;
    }

    private final boolean O(KeyEvent keyEvent) {
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        d.a aVar = androidx.compose.ui.input.key.d.f33718b;
        aVar.getClass();
        if (iB == androidx.compose.ui.input.key.d.f33721e) {
            i2 i2Var = this.f32142f;
            if (i2Var == null) {
                i2Var = new i2(3);
                this.f32142f = i2Var;
            }
            i2Var.U(jA);
        } else {
            aVar.getClass();
            if (iB == androidx.compose.ui.input.key.d.f33720d) {
                i2 i2Var2 = this.f32142f;
                if (i2Var2 == null || !i2Var2.d(jA)) {
                    return false;
                }
                i2 i2Var3 = this.f32142f;
                if (i2Var3 != null) {
                    i2Var3.X(jA);
                }
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.focus.y
    public boolean A() {
        if (this.f32139c.Lb()) {
            z0 z0Var = this.f32139c;
            if (!z0Var.z().Lb()) {
                u0.a.i("visitSubtreeIf called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
            g0.d dVarZb = z0Var.z().zb();
            if (dVarZb == null) {
                androidx.compose.ui.node.k.c(dVar, z0Var.z(), false);
            } else {
                dVar.add(dVarZb);
            }
            while (dVar.J() != 0) {
                g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
                if ((dVar2.yb() & 1024) != 0) {
                    for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                        if ((dVarZb2.Eb() & 1024) != 0) {
                            g0.d dVarS = dVarZb2;
                            androidx.compose.runtime.collection.d dVar3 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    z0 z0Var2 = (z0) dVarS;
                                    if (z0Var2.Lb()) {
                                        c0 c0VarQc = z0Var2.qc();
                                        if (z0Var2.Lb() && !z0Var2.xc() && ((e0) c0VarQc).Z()) {
                                            return true;
                                        }
                                    }
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar3.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar3.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar3);
                            }
                        }
                    }
                }
                androidx.compose.ui.node.k.c(dVar, dVar2, false);
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.y
    @qd.l
    public v0 B() {
        return this.f32139c.K6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r8v10, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    @Override // androidx.compose.ui.focus.y
    public boolean C(@qd.l s0.c cVar) {
        s0.g gVar;
        int size;
        int size2;
        k1 k1VarD0;
        boolean z10;
        ?? S;
        k1 k1VarD02;
        if (this.f32140d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
            return false;
        }
        z0 z0VarM = m();
        if (z0VarM != null) {
            if (!z0VarM.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarZ = z0VarM.z();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarM);
            loop0: while (true) {
                if (l0VarZ == null) {
                    S = 0;
                    break;
                }
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 2097152) != 0) {
                    while (dVarZ != null) {
                        if ((dVarZ.Eb() & 2097152) != 0) {
                            ?? dVar = 0;
                            S = dVarZ;
                            while (S != 0) {
                                if (S instanceof s0.g) {
                                    break loop0;
                                }
                                if ((S.Eb() & 2097152) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                    g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                    int i10 = 0;
                                    S = S;
                                    dVar = dVar;
                                    while (dVarJc != null) {
                                        if ((dVarJc.Eb() & 2097152) != 0) {
                                            i10++;
                                            dVar = dVar;
                                            if (i10 == 1) {
                                                S = dVarJc;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (S != 0) {
                                                    dVar.add(S);
                                                    S = 0;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                        dVarJc = dVarJc.zb();
                                        S = S;
                                        dVar = dVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                S = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                        dVarZ = dVarZ.Hb();
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarZ = (l0VarZ == null || (k1VarD02 = l0VarZ.D0()) == null) ? null : k1VarD02.q();
            }
            gVar = (s0.g) S;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            if (!gVar.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarHb = gVar.z().Hb();
            androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(gVar);
            ArrayList arrayList = null;
            while (l0VarZ2 != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ2) & 2097152) != 0) {
                    while (dVarHb != null) {
                        if ((dVarHb.Eb() & 2097152) != 0) {
                            g0.d dVarS = dVarHb;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof s0.g) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(dVarS);
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                if (z10 && (dVarS.Eb() & 2097152) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i11 = 0;
                                    for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                        if ((dVarJc2.Eb() & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                dVarS = dVarJc2;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        }
                        dVarHb = dVarHb.Hb();
                    }
                }
                l0VarZ2 = l0VarZ2.L0();
                dVarHb = (l0VarZ2 == null || (k1VarD0 = l0VarZ2.D0()) == null) ? null : k1VarD0.q();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i12 = size2 - 1;
                    ((s0.g) arrayList.get(size2)).v8(cVar, androidx.compose.ui.input.pointer.u.Initial);
                    if (i12 < 0) {
                        break;
                    }
                    size2 = i12;
                }
            }
            gVar.v8(cVar, androidx.compose.ui.input.pointer.u.Initial);
            gVar.v8(cVar, androidx.compose.ui.input.pointer.u.Main);
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((s0.g) arrayList.get(i13)).v8(cVar, androidx.compose.ui.input.pointer.u.Main);
                }
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i14 = size - 1;
                    ((s0.g) arrayList.get(size)).v8(cVar, androidx.compose.ui.input.pointer.u.Final);
                    if (i14 < 0) {
                        break;
                    }
                    size = i14;
                }
            }
            gVar.v8(cVar, androidx.compose.ui.input.pointer.u.Final);
        }
        List<s0.f> listC = cVar.c();
        int size4 = listC.size();
        for (int i15 = 0; i15 < size4; i15++) {
            if (listC.get(i15).j()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.y
    public boolean D(int i10, @qd.m o0.j jVar) {
        Boolean boolF = F(i10, jVar, new f(i10));
        if (boolF != null) {
            return boolF.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.y
    public void E() {
        b1.d(this.f32139c, true, true);
        if (!androidx.compose.ui.l.f34030g || m() == null) {
            return;
        }
        z0 z0VarM = m();
        v(null);
        if (z0VarM != null) {
            z0VarM.mc(w0.Active, w0.Inactive);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x00a8, code lost:
    
        continue;
     */
    @Override // androidx.compose.ui.focus.y
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean F(int i10, @qd.m o0.j jVar, @qd.l Function1<? super z0, Boolean> function1) {
        z0 z0VarB = c1.b(this.f32139c);
        if (z0VarB != null) {
            k0 k0VarA = c1.a(z0VarB, i10, this.f32138b.getLayoutDirection());
            k0.f32096b.getClass();
            if (!Intrinsics.g(k0VarA, k0.a())) {
                if (Intrinsics.g(k0VarA, k0.c())) {
                    z0 z0VarB2 = c1.b(this.f32139c);
                    if (z0VarB2 != null) {
                        return function1.invoke(z0VarB2);
                    }
                } else if (!Intrinsics.g(k0VarA, k0.b())) {
                    if (k0VarA == k0.b()) {
                        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    }
                    if (k0VarA == k0.a()) {
                        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                    }
                    boolean z10 = false;
                    if (k0VarA.g().J() == 0) {
                        System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                    } else {
                        androidx.compose.runtime.collection.d dVarG = k0VarA.g();
                        Object[] objArr = dVarG.f29587a;
                        int iJ = dVarG.J();
                        boolean z11 = false;
                        for (int i11 = 0; i11 < iJ; i11++) {
                            p0 p0Var = (p0) objArr[i11];
                            if (!p0Var.z().Lb()) {
                                u0.a.i("visitChildren called on an unattached node");
                            }
                            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            g0.d dVarZb = p0Var.z().zb();
                            if (dVarZb == null) {
                                androidx.compose.ui.node.k.c(dVar, p0Var.z(), false);
                            } else {
                                dVar.add(dVarZb);
                            }
                            while (true) {
                                if (dVar.J() != 0) {
                                    g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
                                    if ((dVarS.yb() & 1024) == 0) {
                                        androidx.compose.ui.node.k.c(dVar, dVarS, false);
                                    } else {
                                        while (true) {
                                            if (dVarS == null) {
                                                break;
                                            }
                                            if ((dVarS.Eb() & 1024) != 0) {
                                                androidx.compose.runtime.collection.d dVar2 = null;
                                                while (dVarS != null) {
                                                    if (dVarS instanceof z0) {
                                                        if (function1.invoke((z0) dVarS).booleanValue()) {
                                                            z11 = true;
                                                            break;
                                                        }
                                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                                        int i12 = 0;
                                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                                i12++;
                                                                if (i12 == 1) {
                                                                    dVarS = dVarJc;
                                                                } else {
                                                                    if (dVar2 == null) {
                                                                        dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                                    }
                                                                    if (dVarS != null) {
                                                                        dVar2.add(dVarS);
                                                                        dVarS = null;
                                                                    }
                                                                    dVar2.add(dVarJc);
                                                                }
                                                            }
                                                        }
                                                        if (i12 == 1) {
                                                        }
                                                    }
                                                    dVarS = androidx.compose.ui.node.k.s(dVar2);
                                                }
                                            } else {
                                                dVarS = dVarS.zb();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z10 = z11;
                    }
                    return Boolean.valueOf(z10);
                }
            }
            return null;
        }
        z0VarB = null;
        return c1.e(this.f32139c, i10, this.f32138b.getLayoutDirection(), jVar, new b(z0VarB, this, function1));
    }

    @qd.l
    public final z0 J() {
        return this.f32139c;
    }

    public final void M(@qd.l z0 z0Var) {
        this.f32139c = z0Var;
    }

    @Override // androidx.compose.ui.focus.y
    @qd.l
    public androidx.compose.ui.g0 b() {
        return this.f32141e;
    }

    @Override // androidx.compose.ui.focus.s
    public boolean c(int i10) {
        return x(i10, true);
    }

    @Override // androidx.compose.ui.focus.y
    public boolean d(@qd.m h hVar, @qd.m o0.j jVar) {
        return this.f32137a.d(hVar, jVar);
    }

    @Override // androidx.compose.ui.focus.s
    public void e(boolean z10) {
        h.f32076b.getClass();
        s(z10, true, true, h.c());
    }

    @Override // androidx.compose.ui.focus.y
    public void f() {
        this.f32137a.f();
    }

    @Override // androidx.compose.ui.focus.y
    public void g() {
        this.f32137a.g();
    }

    @Override // androidx.compose.ui.focus.y
    @qd.m
    public o0.j h() {
        z0 z0VarB = c1.b(this.f32139c);
        if (z0VarB != null) {
            return c1.d(z0VarB);
        }
        return null;
    }

    @Override // androidx.compose.ui.focus.y
    @qd.l
    public n2<r> i() {
        return this.f32143g;
    }

    @Override // androidx.compose.ui.focus.y
    public void j(boolean z10) {
        if (!((z10 && m() == null) ? false : true)) {
            u0.a.g("Cannot capture focus when the active focus target node is unset");
        }
        this.f32145i = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // androidx.compose.ui.focus.y
    public boolean l(@qd.l KeyEvent keyEvent) {
        androidx.compose.ui.input.key.l lVar;
        k1 k1VarD0;
        boolean z10;
        ?? S;
        k1 k1VarD02;
        if (this.f32140d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        z0 z0VarB = c1.b(this.f32139c);
        if (z0VarB != null) {
            if (!z0VarB.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarZ = z0VarB.z();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarB);
            loop0: while (true) {
                if (l0VarZ == null) {
                    S = 0;
                    break;
                }
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 131072) != 0) {
                    while (dVarZ != null) {
                        if ((dVarZ.Eb() & 131072) != 0) {
                            ?? dVar = 0;
                            S = dVarZ;
                            while (S != 0) {
                                if (S instanceof androidx.compose.ui.input.key.l) {
                                    break loop0;
                                }
                                if ((S.Eb() & 131072) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                    g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                    int i10 = 0;
                                    S = S;
                                    dVar = dVar;
                                    while (dVarJc != null) {
                                        if ((dVarJc.Eb() & 131072) != 0) {
                                            i10++;
                                            dVar = dVar;
                                            if (i10 == 1) {
                                                Unit unit = Unit.f107790a;
                                                S = dVarJc;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (S != 0) {
                                                    dVar.add(S);
                                                    S = 0;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                        dVarJc = dVarJc.zb();
                                        S = S;
                                        dVar = dVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                S = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                        dVarZ = dVarZ.Hb();
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarZ = (l0VarZ == null || (k1VarD02 = l0VarZ.D0()) == null) ? null : k1VarD02.q();
            }
            lVar = (androidx.compose.ui.input.key.l) S;
        } else {
            lVar = null;
        }
        if (lVar != null) {
            if (!lVar.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarHb = lVar.z().Hb();
            androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(lVar);
            ArrayList arrayList = null;
            while (l0VarZ2 != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ2) & 131072) != 0) {
                    while (dVarHb != null) {
                        if ((dVarHb.Eb() & 131072) != 0) {
                            g0.d dVarS = dVarHb;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof androidx.compose.ui.input.key.l) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(dVarS);
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                if (z10 && (dVarS.Eb() & 131072) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i11 = 0;
                                    for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                        if ((dVarJc2.Eb() & 131072) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                Unit unit2 = Unit.f107790a;
                                                dVarS = dVarJc2;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        }
                        dVarHb = dVarHb.Hb();
                    }
                }
                l0VarZ2 = l0VarZ2.L0();
                dVarHb = (l0VarZ2 == null || (k1VarD0 = l0VarZ2.D0()) == null) ? null : k1VarD0.q();
            }
            if (arrayList != null) {
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i12 = size - 1;
                        if (((androidx.compose.ui.input.key.l) arrayList.get(size)).L0(keyEvent)) {
                            break;
                        }
                        if (i12 < 0) {
                            break;
                        }
                        size = i12;
                    }
                }
                Unit unit3 = Unit.f107790a;
            }
            ?? Z = lVar.z();
            ?? dVar3 = 0;
            while (true) {
                if (Z != 0) {
                    if (Z instanceof androidx.compose.ui.input.key.l) {
                        if (((androidx.compose.ui.input.key.l) Z).L0(keyEvent)) {
                            break;
                        }
                    } else if ((Z.Eb() & 131072) != 0 && (Z instanceof androidx.compose.ui.node.m)) {
                        g0.d dVarJc3 = ((androidx.compose.ui.node.m) Z).jc();
                        int i13 = 0;
                        Z = Z;
                        dVar3 = dVar3;
                        while (dVarJc3 != null) {
                            if ((dVarJc3.Eb() & 131072) != 0) {
                                i13++;
                                dVar3 = dVar3;
                                if (i13 == 1) {
                                    Unit unit4 = Unit.f107790a;
                                    Z = dVarJc3;
                                } else {
                                    if (dVar3 == 0) {
                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (Z != 0) {
                                        dVar3.add(Z);
                                        Z = 0;
                                    }
                                    dVar3.add(dVarJc3);
                                }
                            }
                            dVarJc3 = dVarJc3.zb();
                            Z = Z;
                            dVar3 = dVar3;
                        }
                        if (i13 == 1) {
                        }
                    }
                    Z = androidx.compose.ui.node.k.s(dVar3);
                } else {
                    ?? Z2 = lVar.z();
                    ?? dVar4 = 0;
                    while (true) {
                        if (Z2 != 0) {
                            if (Z2 instanceof androidx.compose.ui.input.key.l) {
                                if (((androidx.compose.ui.input.key.l) Z2).g2(keyEvent)) {
                                    break;
                                }
                            } else if ((Z2.Eb() & 131072) != 0 && (Z2 instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc4 = ((androidx.compose.ui.node.m) Z2).jc();
                                int i14 = 0;
                                Z2 = Z2;
                                dVar4 = dVar4;
                                while (dVarJc4 != null) {
                                    if ((dVarJc4.Eb() & 131072) != 0) {
                                        i14++;
                                        dVar4 = dVar4;
                                        if (i14 == 1) {
                                            Unit unit5 = Unit.f107790a;
                                            Z2 = dVarJc4;
                                        } else {
                                            if (dVar4 == 0) {
                                                dVar4 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (Z2 != 0) {
                                                dVar4.add(Z2);
                                                Z2 = 0;
                                            }
                                            dVar4.add(dVarJc4);
                                        }
                                    }
                                    dVarJc4 = dVarJc4.zb();
                                    Z2 = Z2;
                                    dVar4 = dVar4;
                                }
                                if (i14 == 1) {
                                }
                            }
                            Z2 = androidx.compose.ui.node.k.s(dVar4);
                        } else {
                            if (arrayList != null) {
                                int size2 = arrayList.size();
                                for (int i15 = 0; i15 < size2; i15++) {
                                    if (!((androidx.compose.ui.input.key.l) arrayList.get(i15)).g2(keyEvent)) {
                                    }
                                }
                                Unit unit6 = Unit.f107790a;
                            }
                            Unit unit7 = Unit.f107790a;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.y
    @qd.m
    public z0 m() {
        z0 z0Var = this.f32144h;
        if (z0Var == null || !z0Var.Lb()) {
            return null;
        }
        return this.f32144h;
    }

    @Override // androidx.compose.ui.focus.y
    public void o() {
        this.f32140d.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r15v10, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v4, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r15v5, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v16 */
    @Override // androidx.compose.ui.focus.y
    public boolean p(@qd.l androidx.compose.ui.input.rotary.e eVar, @qd.l Function0<Boolean> function0) {
        androidx.compose.ui.input.rotary.c cVar;
        k1 k1VarD0;
        boolean z10;
        ?? S;
        k1 k1VarD02;
        if (this.f32140d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        z0 z0VarB = c1.b(this.f32139c);
        if (z0VarB != null) {
            if (!z0VarB.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarZ = z0VarB.z();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarB);
            loop0: while (true) {
                if (l0VarZ == null) {
                    S = 0;
                    break;
                }
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 16384) != 0) {
                    while (dVarZ != null) {
                        if ((dVarZ.Eb() & 16384) != 0) {
                            ?? dVar = 0;
                            S = dVarZ;
                            while (S != 0) {
                                if (S instanceof androidx.compose.ui.input.rotary.c) {
                                    break loop0;
                                }
                                if ((S.Eb() & 16384) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                    g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                    int i10 = 0;
                                    S = S;
                                    dVar = dVar;
                                    while (dVarJc != null) {
                                        if ((dVarJc.Eb() & 16384) != 0) {
                                            i10++;
                                            dVar = dVar;
                                            if (i10 == 1) {
                                                Unit unit = Unit.f107790a;
                                                S = dVarJc;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (S != 0) {
                                                    dVar.add(S);
                                                    S = 0;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                        dVarJc = dVarJc.zb();
                                        S = S;
                                        dVar = dVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                S = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                        dVarZ = dVarZ.Hb();
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarZ = (l0VarZ == null || (k1VarD02 = l0VarZ.D0()) == null) ? null : k1VarD02.q();
            }
            cVar = (androidx.compose.ui.input.rotary.c) S;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            if (!cVar.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarHb = cVar.z().Hb();
            androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(cVar);
            ArrayList arrayList = null;
            while (l0VarZ2 != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ2) & 16384) != 0) {
                    while (dVarHb != null) {
                        if ((dVarHb.Eb() & 16384) != 0) {
                            g0.d dVarS = dVarHb;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof androidx.compose.ui.input.rotary.c) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(dVarS);
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                if (z10 && (dVarS.Eb() & 16384) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i11 = 0;
                                    for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                        if ((dVarJc2.Eb() & 16384) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                Unit unit2 = Unit.f107790a;
                                                dVarS = dVarJc2;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        }
                        dVarHb = dVarHb.Hb();
                    }
                }
                l0VarZ2 = l0VarZ2.L0();
                dVarHb = (l0VarZ2 == null || (k1VarD0 = l0VarZ2.D0()) == null) ? null : k1VarD0.q();
            }
            if (arrayList != null) {
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i12 = size - 1;
                        if (((androidx.compose.ui.input.rotary.c) arrayList.get(size)).e7(eVar)) {
                            break;
                        }
                        if (i12 < 0) {
                            break;
                        }
                        size = i12;
                    }
                }
                Unit unit3 = Unit.f107790a;
            }
            ?? Z = cVar.z();
            ?? dVar3 = 0;
            while (true) {
                if (Z != 0) {
                    if (Z instanceof androidx.compose.ui.input.rotary.c) {
                        if (((androidx.compose.ui.input.rotary.c) Z).e7(eVar)) {
                            break;
                        }
                    } else if ((Z.Eb() & 16384) != 0 && (Z instanceof androidx.compose.ui.node.m)) {
                        g0.d dVarJc3 = ((androidx.compose.ui.node.m) Z).jc();
                        int i13 = 0;
                        Z = Z;
                        dVar3 = dVar3;
                        while (dVarJc3 != null) {
                            if ((dVarJc3.Eb() & 16384) != 0) {
                                i13++;
                                dVar3 = dVar3;
                                if (i13 == 1) {
                                    Unit unit4 = Unit.f107790a;
                                    Z = dVarJc3;
                                } else {
                                    if (dVar3 == 0) {
                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (Z != 0) {
                                        dVar3.add(Z);
                                        Z = 0;
                                    }
                                    dVar3.add(dVarJc3);
                                }
                            }
                            dVarJc3 = dVarJc3.zb();
                            Z = Z;
                            dVar3 = dVar3;
                        }
                        if (i13 == 1) {
                        }
                    }
                    Z = androidx.compose.ui.node.k.s(dVar3);
                } else if (!function0.invoke().booleanValue()) {
                    ?? Z2 = cVar.z();
                    ?? dVar4 = 0;
                    while (true) {
                        if (Z2 != 0) {
                            if (Z2 instanceof androidx.compose.ui.input.rotary.c) {
                                if (((androidx.compose.ui.input.rotary.c) Z2).J9(eVar)) {
                                    break;
                                }
                            } else if ((Z2.Eb() & 16384) != 0 && (Z2 instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc4 = ((androidx.compose.ui.node.m) Z2).jc();
                                int i14 = 0;
                                dVar4 = dVar4;
                                Z2 = Z2;
                                while (dVarJc4 != null) {
                                    if ((dVarJc4.Eb() & 16384) != 0) {
                                        i14++;
                                        dVar4 = dVar4;
                                        if (i14 == 1) {
                                            Unit unit5 = Unit.f107790a;
                                            Z2 = dVarJc4;
                                        } else {
                                            if (dVar4 == 0) {
                                                dVar4 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (Z2 != 0) {
                                                dVar4.add(Z2);
                                                Z2 = 0;
                                            }
                                            dVar4.add(dVarJc4);
                                        }
                                    }
                                    dVarJc4 = dVarJc4.zb();
                                    dVar4 = dVar4;
                                    Z2 = Z2;
                                }
                                if (i14 == 1) {
                                }
                            }
                            Z2 = androidx.compose.ui.node.k.s(dVar4);
                        } else {
                            if (arrayList != null) {
                                int size2 = arrayList.size();
                                for (int i15 = 0; i15 < size2; i15++) {
                                    if (!((androidx.compose.ui.input.rotary.c) arrayList.get(i15)).J9(eVar)) {
                                    }
                                }
                                Unit unit6 = Unit.f107790a;
                            }
                            Unit unit7 = Unit.f107790a;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r8v10, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    @Override // androidx.compose.ui.focus.y
    public void q() {
        s0.g gVar;
        k1 k1VarD0;
        boolean z10;
        ?? S;
        k1 k1VarD02;
        z0 z0VarM = m();
        if (z0VarM != null) {
            if (!z0VarM.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarZ = z0VarM.z();
            androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0VarM);
            loop0: while (true) {
                if (l0VarZ == null) {
                    S = 0;
                    break;
                }
                if ((androidx.compose.ui.focus.a.a(l0VarZ) & 2097152) != 0) {
                    while (dVarZ != null) {
                        if ((dVarZ.Eb() & 2097152) != 0) {
                            ?? dVar = 0;
                            S = dVarZ;
                            while (S != 0) {
                                if (S instanceof s0.g) {
                                    break loop0;
                                }
                                if ((S.Eb() & 2097152) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                    g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                    int i10 = 0;
                                    S = S;
                                    dVar = dVar;
                                    while (dVarJc != null) {
                                        if ((dVarJc.Eb() & 2097152) != 0) {
                                            i10++;
                                            dVar = dVar;
                                            if (i10 == 1) {
                                                S = dVarJc;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (S != 0) {
                                                    dVar.add(S);
                                                    S = 0;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                        dVarJc = dVarJc.zb();
                                        S = S;
                                        dVar = dVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                S = androidx.compose.ui.node.k.s(dVar);
                            }
                        }
                        dVarZ = dVarZ.Hb();
                    }
                }
                l0VarZ = l0VarZ.L0();
                dVarZ = (l0VarZ == null || (k1VarD02 = l0VarZ.D0()) == null) ? null : k1VarD02.q();
            }
            gVar = (s0.g) S;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            if (!gVar.z().Lb()) {
                u0.a.i("visitAncestors called on an unattached node");
            }
            g0.d dVarHb = gVar.z().Hb();
            androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(gVar);
            ArrayList arrayList = null;
            while (l0VarZ2 != null) {
                if ((androidx.compose.ui.focus.a.a(l0VarZ2) & 2097152) != 0) {
                    while (dVarHb != null) {
                        if ((dVarHb.Eb() & 2097152) != 0) {
                            g0.d dVarS = dVarHb;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof s0.g) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(dVarS);
                                    z10 = false;
                                } else {
                                    z10 = true;
                                }
                                if (z10 && (dVarS.Eb() & 2097152) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i11 = 0;
                                    for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                        if ((dVarJc2.Eb() & 2097152) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                dVarS = dVarJc2;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        }
                        dVarHb = dVarHb.Hb();
                    }
                }
                l0VarZ2 = l0VarZ2.L0();
                dVarHb = (l0VarZ2 == null || (k1VarD0 = l0VarZ2.D0()) == null) ? null : k1VarD0.q();
            }
            gVar.Ba();
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((s0.g) arrayList.get(i12)).Ba();
                }
            }
        }
    }

    @Override // androidx.compose.ui.focus.y
    public boolean r() {
        return this.f32145i;
    }

    @Override // androidx.compose.ui.focus.y
    public boolean s(boolean z10, boolean z11, boolean z12, int i10) {
        boolean zG;
        if (z10) {
            zG = G(z10, z11);
        } else {
            int i11 = a.f32146a[b1.h(this.f32139c, i10).ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                zG = false;
            } else {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zG = G(z10, z11);
            }
        }
        if (zG && z12) {
            g();
        }
        return zG;
    }

    @Override // androidx.compose.ui.focus.y
    public boolean t() {
        if (this.f32139c.Lb()) {
            z0 z0Var = this.f32139c;
            if (!z0Var.z().Lb()) {
                u0.a.i("visitSubtreeIf called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
            g0.d dVarZb = z0Var.z().zb();
            if (dVarZb == null) {
                androidx.compose.ui.node.k.c(dVar, z0Var.z(), false);
            } else {
                dVar.add(dVarZb);
            }
            while (dVar.J() != 0) {
                g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
                if ((dVar2.yb() & 1024) != 0) {
                    for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                        if ((dVarZb2.Eb() & 1024) != 0) {
                            g0.d dVarS = dVarZb2;
                            androidx.compose.runtime.collection.d dVar3 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    z0 z0Var2 = (z0) dVarS;
                                    if (z0Var2.Lb() && ((e0) z0Var2.qc()).Z()) {
                                        return true;
                                    }
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar3.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar3.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar3);
                            }
                        }
                    }
                }
                androidx.compose.ui.node.k.c(dVar, dVar2, false);
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.y
    public boolean u(int i10) {
        if (!s(false, true, false, i10)) {
            return false;
        }
        Boolean boolF = F(i10, null, new e(i10));
        boolean zBooleanValue = boolF != null ? boolF.booleanValue() : false;
        if (!zBooleanValue) {
            g();
        }
        return zBooleanValue;
    }

    @Override // androidx.compose.ui.focus.y
    public void v(@qd.m z0 z0Var) {
        z0 z0Var2 = this.f32144h;
        this.f32144h = z0Var;
        if (z0Var == null || z0Var2 != z0Var) {
            j(false);
        }
        n2<r> n2Var = this.f32143g;
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((r) objArr[i11]).T(z0Var2, z0Var);
        }
    }

    @Override // androidx.compose.ui.focus.y
    public void w(@qd.l m mVar) {
        this.f32140d.f(mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Boolean] */
    @Override // androidx.compose.ui.focus.y
    public boolean x(int i10, boolean z10) {
        z0 z0VarM;
        if ((androidx.compose.ui.l.f34025b || (androidx.compose.ui.l.f34026c && (z0VarM = m()) != null && z0VarM.xc())) && this.f32137a.X(i10)) {
            return true;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = Boolean.FALSE;
        z0 z0VarM2 = m();
        Boolean boolF = F(i10, this.f32137a.u0(), new d(objectRef, i10));
        if (Intrinsics.g(boolF, Boolean.TRUE) && z0VarM2 != m()) {
            return true;
        }
        if (boolF != null && objectRef.f108336a != 0) {
            if (boolF.booleanValue() && ((Boolean) objectRef.f108336a).booleanValue()) {
                return true;
            }
            if (a0.a(i10) && z10) {
                return s(false, true, false, i10) && D(i10, null);
            }
            if (!androidx.compose.ui.l.f34025b && !androidx.compose.ui.l.f34026c) {
                return this.f32137a.X(i10);
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.y
    public void y(@qd.l z0 z0Var) {
        this.f32140d.g(z0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e1 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0005, B:5:0x000e, B:10:0x001c, B:14:0x0026, B:17:0x0034, B:114:0x018e, B:116:0x0198, B:117:0x019b, B:119:0x01aa, B:122:0x01bc, B:126:0x01c8, B:129:0x01ce, B:130:0x01d3, B:133:0x01db, B:135:0x01e3, B:137:0x01e7, B:139:0x01f1, B:141:0x01f9, B:143:0x01fd, B:145:0x0203, B:147:0x020c, B:148:0x0210, B:149:0x0213, B:152:0x021b, B:153:0x0220, B:154:0x0225, B:156:0x022b, B:158:0x0231, B:161:0x023c, B:163:0x0244, B:170:0x025b, B:171:0x025d, B:173:0x0264, B:175:0x0268, B:198:0x02b4, B:179:0x0274, B:181:0x027c, B:183:0x0280, B:185:0x028a, B:187:0x0292, B:189:0x0296, B:191:0x029c, B:193:0x02a5, B:194:0x02a9, B:195:0x02ac, B:199:0x02b9, B:203:0x02c9, B:205:0x02d0, B:207:0x02d4, B:230:0x0320, B:211:0x02e0, B:213:0x02e8, B:215:0x02ec, B:217:0x02f6, B:219:0x02fe, B:221:0x0302, B:223:0x0308, B:225:0x0311, B:226:0x0315, B:227:0x0318, B:232:0x0327, B:234:0x032e, B:239:0x0341, B:240:0x0343, B:20:0x003c, B:22:0x0046, B:23:0x0049, B:25:0x0053, B:28:0x0065, B:32:0x0071, B:63:0x00d7, B:65:0x00db, B:35:0x0077, B:37:0x007f, B:39:0x0083, B:41:0x008d, B:43:0x0095, B:45:0x0099, B:47:0x009f, B:49:0x00a8, B:50:0x00ac, B:51:0x00af, B:54:0x00b7, B:55:0x00bc, B:56:0x00c1, B:58:0x00c7, B:60:0x00cd, B:66:0x00e1, B:68:0x00ed, B:69:0x00f0, B:71:0x00fe, B:74:0x0110, B:78:0x011c, B:109:0x0182, B:111:0x0186, B:81:0x0122, B:83:0x012a, B:85:0x012e, B:87:0x0138, B:89:0x0140, B:91:0x0144, B:93:0x014a, B:95:0x0153, B:96:0x0157, B:97:0x015a, B:100:0x0162, B:101:0x0167, B:102:0x016c, B:104:0x0172, B:106:0x0178), top: B:245:0x0005 }] */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v19, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r0v33, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v4, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r15v5, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r15v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v17, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // androidx.compose.ui.focus.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean z(@qd.l KeyEvent keyEvent, @qd.l Function0<Boolean> function0) {
        Object obj;
        g0.d dVarZ;
        k1 k1VarD0;
        Object obj2;
        k1 k1VarD02;
        k1 k1VarD03;
        boolean z10;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f32140d.b()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                return false;
            }
            if (!O(keyEvent)) {
                return false;
            }
            z0 z0VarB = c1.b(this.f32139c);
            if (z0VarB == null || (dVarZ = K(z0VarB)) == null) {
                if (z0VarB == null) {
                    z0 z0Var = this.f32139c;
                    if (!z0Var.z().Lb()) {
                        u0.a.i("visitAncestors called on an unattached node");
                    }
                    g0.d dVarHb = z0Var.z().Hb();
                    androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0Var);
                    loop14: while (true) {
                        if (l0VarZ == null) {
                            obj = null;
                            break;
                        }
                        if ((l0VarZ.D0().l().yb() & 8192) != 0) {
                            while (dVarHb != null) {
                                if ((dVarHb.Eb() & 8192) != 0) {
                                    androidx.compose.runtime.collection.d dVar = null;
                                    g0.d dVarS = dVarHb;
                                    while (dVarS != null) {
                                        if (dVarS instanceof androidx.compose.ui.input.key.h) {
                                            obj = dVarS;
                                            break loop14;
                                        }
                                        if ((dVarS.Eb() & 8192) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                            g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc();
                                            int i10 = 0;
                                            dVarS = dVarS;
                                            dVar = dVar;
                                            while (dVarJc != null) {
                                                if ((dVarJc.Eb() & 8192) != 0) {
                                                    i10++;
                                                    dVar = dVar;
                                                    if (i10 == 1) {
                                                        Unit unit = Unit.f107790a;
                                                        dVarS = dVarJc;
                                                    } else {
                                                        if (dVar == null) {
                                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                        }
                                                        if (dVarS != null) {
                                                            dVar.add(dVarS);
                                                            dVarS = null;
                                                        }
                                                        dVar.add(dVarJc);
                                                    }
                                                }
                                                dVarJc = dVarJc.zb();
                                                dVarS = dVarS;
                                                dVar = dVar;
                                            }
                                            if (i10 == 1) {
                                            }
                                        }
                                        dVarS = androidx.compose.ui.node.k.s(dVar);
                                    }
                                }
                                dVarHb = dVarHb.Hb();
                            }
                        }
                        l0VarZ = l0VarZ.L0();
                        dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
                    }
                    androidx.compose.ui.input.key.h hVar = (androidx.compose.ui.input.key.h) obj;
                    dVarZ = hVar != null ? hVar.z() : null;
                } else {
                    if (!z0VarB.z().Lb()) {
                        u0.a.i("visitAncestors called on an unattached node");
                    }
                    g0.d dVarZ2 = z0VarB.z();
                    androidx.compose.ui.node.l0 l0VarZ2 = androidx.compose.ui.node.k.z(z0VarB);
                    loop10: while (true) {
                        if (l0VarZ2 == null) {
                            obj2 = null;
                            break;
                        }
                        if ((l0VarZ2.D0().l().yb() & 8192) != 0) {
                            while (dVarZ2 != null) {
                                if ((dVarZ2.Eb() & 8192) != 0) {
                                    androidx.compose.runtime.collection.d dVar2 = null;
                                    g0.d dVarS2 = dVarZ2;
                                    while (dVarS2 != null) {
                                        if (dVarS2 instanceof androidx.compose.ui.input.key.h) {
                                            obj2 = dVarS2;
                                            break loop10;
                                        }
                                        if ((dVarS2.Eb() & 8192) != 0 && (dVarS2 instanceof androidx.compose.ui.node.m)) {
                                            g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS2).jc();
                                            int i11 = 0;
                                            dVarS2 = dVarS2;
                                            dVar2 = dVar2;
                                            while (dVarJc2 != null) {
                                                if ((dVarJc2.Eb() & 8192) != 0) {
                                                    i11++;
                                                    dVar2 = dVar2;
                                                    if (i11 == 1) {
                                                        Unit unit2 = Unit.f107790a;
                                                        dVarS2 = dVarJc2;
                                                    } else {
                                                        if (dVar2 == null) {
                                                            dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                        }
                                                        if (dVarS2 != null) {
                                                            dVar2.add(dVarS2);
                                                            dVarS2 = null;
                                                        }
                                                        dVar2.add(dVarJc2);
                                                    }
                                                }
                                                dVarJc2 = dVarJc2.zb();
                                                dVarS2 = dVarS2;
                                                dVar2 = dVar2;
                                            }
                                            if (i11 == 1) {
                                            }
                                        }
                                        dVarS2 = androidx.compose.ui.node.k.s(dVar2);
                                    }
                                }
                                dVarZ2 = dVarZ2.Hb();
                            }
                        }
                        l0VarZ2 = l0VarZ2.L0();
                        dVarZ2 = (l0VarZ2 == null || (k1VarD02 = l0VarZ2.D0()) == null) ? null : k1VarD02.q();
                    }
                    androidx.compose.ui.input.key.h hVar2 = (androidx.compose.ui.input.key.h) obj2;
                    if (hVar2 != null) {
                        dVarZ = hVar2.z();
                    }
                }
            }
            if (dVarZ != null) {
                if (!dVarZ.z().Lb()) {
                    u0.a.i("visitAncestors called on an unattached node");
                }
                g0.d dVarHb2 = dVarZ.z().Hb();
                androidx.compose.ui.node.l0 l0VarZ3 = androidx.compose.ui.node.k.z(dVarZ);
                ArrayList arrayList = null;
                while (l0VarZ3 != null) {
                    if ((l0VarZ3.D0().l().yb() & 8192) != 0) {
                        while (dVarHb2 != null) {
                            if ((dVarHb2.Eb() & 8192) != 0) {
                                g0.d dVarS3 = dVarHb2;
                                androidx.compose.runtime.collection.d dVar3 = null;
                                while (dVarS3 != null) {
                                    if (dVarS3 instanceof androidx.compose.ui.input.key.h) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(dVarS3);
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    if (z10 && (dVarS3.Eb() & 8192) != 0 && (dVarS3 instanceof androidx.compose.ui.node.m)) {
                                        int i12 = 0;
                                        for (g0.d dVarJc3 = ((androidx.compose.ui.node.m) dVarS3).jc(); dVarJc3 != null; dVarJc3 = dVarJc3.zb()) {
                                            if ((dVarJc3.Eb() & 8192) != 0) {
                                                i12++;
                                                if (i12 == 1) {
                                                    Unit unit3 = Unit.f107790a;
                                                    dVarS3 = dVarJc3;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS3 != null) {
                                                        dVar3.add(dVarS3);
                                                        dVarS3 = null;
                                                    }
                                                    dVar3.add(dVarJc3);
                                                }
                                            }
                                        }
                                        if (i12 == 1) {
                                        }
                                    }
                                    dVarS3 = androidx.compose.ui.node.k.s(dVar3);
                                }
                            }
                            dVarHb2 = dVarHb2.Hb();
                        }
                    }
                    l0VarZ3 = l0VarZ3.L0();
                    dVarHb2 = (l0VarZ3 == null || (k1VarD03 = l0VarZ3.D0()) == null) ? null : k1VarD03.q();
                }
                if (arrayList != null) {
                    int size = arrayList.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i13 = size - 1;
                            if (((androidx.compose.ui.input.key.h) arrayList.get(size)).p3(keyEvent)) {
                                return true;
                            }
                            if (i13 < 0) {
                                break;
                            }
                            size = i13;
                        }
                    }
                    Unit unit4 = Unit.f107790a;
                }
                ?? Z = dVarZ.z();
                ?? dVar4 = 0;
                while (Z != 0) {
                    if (Z instanceof androidx.compose.ui.input.key.h) {
                        if (((androidx.compose.ui.input.key.h) Z).p3(keyEvent)) {
                            return true;
                        }
                    } else if ((Z.Eb() & 8192) != 0 && (Z instanceof androidx.compose.ui.node.m)) {
                        g0.d dVarJc4 = ((androidx.compose.ui.node.m) Z).jc();
                        int i14 = 0;
                        Z = Z;
                        dVar4 = dVar4;
                        while (dVarJc4 != null) {
                            if ((dVarJc4.Eb() & 8192) != 0) {
                                i14++;
                                dVar4 = dVar4;
                                if (i14 == 1) {
                                    Unit unit5 = Unit.f107790a;
                                    Z = dVarJc4;
                                } else {
                                    if (dVar4 == 0) {
                                        dVar4 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (Z != 0) {
                                        dVar4.add(Z);
                                        Z = 0;
                                    }
                                    dVar4.add(dVarJc4);
                                }
                            }
                            dVarJc4 = dVarJc4.zb();
                            Z = Z;
                            dVar4 = dVar4;
                        }
                        if (i14 == 1) {
                        }
                    }
                    Z = androidx.compose.ui.node.k.s(dVar4);
                }
                if (function0.invoke().booleanValue()) {
                    return true;
                }
                ?? Z2 = dVarZ.z();
                ?? dVar5 = 0;
                while (Z2 != 0) {
                    if (Z2 instanceof androidx.compose.ui.input.key.h) {
                        if (((androidx.compose.ui.input.key.h) Z2).G9(keyEvent)) {
                            return true;
                        }
                    } else if ((Z2.Eb() & 8192) != 0 && (Z2 instanceof androidx.compose.ui.node.m)) {
                        g0.d dVarJc5 = ((androidx.compose.ui.node.m) Z2).jc();
                        int i15 = 0;
                        dVar5 = dVar5;
                        Z2 = Z2;
                        while (dVarJc5 != null) {
                            if ((dVarJc5.Eb() & 8192) != 0) {
                                i15++;
                                dVar5 = dVar5;
                                if (i15 == 1) {
                                    Unit unit6 = Unit.f107790a;
                                    Z2 = dVarJc5;
                                } else {
                                    if (dVar5 == 0) {
                                        dVar5 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (Z2 != 0) {
                                        dVar5.add(Z2);
                                        Z2 = 0;
                                    }
                                    dVar5.add(dVarJc5);
                                }
                            }
                            dVarJc5 = dVarJc5.zb();
                            dVar5 = dVar5;
                            Z2 = Z2;
                        }
                        if (i15 == 1) {
                        }
                    }
                    Z2 = androidx.compose.ui.node.k.s(dVar5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        if (((androidx.compose.ui.input.key.h) arrayList.get(i16)).G9(keyEvent)) {
                            return true;
                        }
                    }
                    Unit unit7 = Unit.f107790a;
                }
                Unit unit8 = Unit.f107790a;
            }
            return false;
        } finally {
            Trace.endSection();
        }
    }
}