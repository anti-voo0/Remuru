.class public abstract Landroidx/compose/ui/node/m1;
.super Landroidx/compose/ui/node/u0;
.source "NodeCoordinator.kt"

# interfaces
.implements Landroidx/compose/ui/layout/e1;
.implements Landroidx/compose/ui/layout/j0;
.implements Landroidx/compose/ui/node/a2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/m1$e;,
        Landroidx/compose/ui/node/m1$f;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 2 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 10 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 14 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 15 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 16 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 18 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 19 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 20 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 21 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 22 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 23 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n1#1,1770:1\n114#1,5:1771\n119#1,4:1826\n114#1,9:1830\n125#1:1846\n114#1,5:1847\n119#1,8:1902\n125#1:1992\n114#1,5:1993\n119#1,8:2048\n125#1:2059\n114#1,5:2060\n119#1,8:2115\n125#1:2129\n114#1,5:2130\n119#1,8:2185\n573#2:1776\n586#2,12:1777\n602#2,2:1790\n604#2,8:1795\n612#2,9:1806\n621#2,8:1818\n573#2:1852\n586#2,12:1853\n602#2,2:1866\n604#2,8:1871\n612#2,9:1882\n621#2,8:1894\n573#2:1917\n586#2,6:1918\n592#2,3:1925\n589#2,9:1928\n602#2,2:1938\n604#2,8:1943\n612#2,9:1954\n621#2,8:1966\n573#2:1998\n586#2,12:1999\n602#2,2:2012\n604#2,8:2017\n612#2,9:2028\n621#2,8:2040\n573#2:2065\n586#2,12:2066\n602#2,2:2079\n604#2,8:2084\n612#2,9:2095\n621#2,8:2107\n573#2:2135\n586#2,12:2136\n602#2,2:2149\n604#2,8:2154\n612#2,9:2165\n621#2,8:2177\n573#2:2248\n586#2,6:2249\n592#2,3:2267\n589#2,9:2270\n602#2,2:2280\n604#2,8:2285\n612#2,9:2296\n621#2,8:2308\n233#2:2407\n234#2,8:2412\n246#2:2422\n220#2:2423\n221#2,6:2428\n573#2:2434\n586#2,12:2435\n602#2,2:2448\n604#2,8:2453\n612#2,9:2464\n621#2,8:2476\n228#2,3:2484\n247#3:1789\n247#3:1865\n247#3:1915\n247#3:1937\n247#3:2011\n247#3:2078\n247#3:2148\n247#3:2279\n247#3:2447\n240#4,3:1792\n243#4,3:1815\n240#4,3:1868\n243#4,3:1891\n240#4,3:1940\n243#4,3:1963\n240#4,3:2014\n243#4,3:2037\n240#4,3:2081\n243#4,3:2104\n240#4,3:2151\n243#4,3:2174\n240#4,3:2282\n243#4,3:2305\n240#4,3:2450\n243#4,3:2473\n1107#5:1803\n1085#5,2:1804\n1107#5:1879\n1085#5,2:1880\n1107#5:1951\n1085#5,2:1952\n1107#5:2025\n1085#5,2:2026\n1107#5:2092\n1085#5,2:2093\n1107#5:2162\n1085#5,2:2163\n1107#5:2293\n1085#5,2:2294\n1107#5:2461\n1085#5,2:2462\n216#6,2:1839\n30#7:1841\n30#7:1843\n80#8:1842\n80#8:1844\n60#8:2256\n60#8:2259\n70#8:2262\n70#8:2265\n60#8:2317\n70#8:2320\n60#8:2323\n70#8:2326\n60#8:2344\n70#8:2347\n85#8:2357\n90#8:2359\n85#8:2365\n90#8:2367\n60#8:2370\n70#8:2374\n85#8:2377\n90#8:2380\n60#8:2382\n70#8:2385\n70#8:2388\n85#8:2391\n90#8:2393\n85#8:2395\n90#8:2397\n60#8:2401\n70#8:2404\n60#8:2488\n70#8:2491\n53#8,3:2494\n60#8:2498\n70#8:2501\n53#8,3:2504\n85#8:2508\n90#8:2510\n60#8:2513\n70#8:2517\n53#8,3:2521\n60#8:2525\n70#8:2528\n60#8:2532\n70#8:2536\n60#8:2538\n70#8:2541\n87#9:1845\n103#9:1910\n103#9:1914\n103#9:1916\n107#9:1985\n107#9:1991\n155#9:2057\n155#9:2058\n87#9:2127\n163#9:2128\n83#9:2210\n83#9:2228\n83#9:2231\n83#9:2232\n83#9:2242\n83#9:2245\n83#9:2246\n95#9:2247\n83#9:2406\n95#9:2420\n95#9:2421\n683#10,3:1911\n686#10,3:1974\n1#11:1924\n57#12,4:1977\n57#12,4:1981\n103#12,4:2123\n103#12,4:2193\n78#12,5:2197\n57#12,4:2204\n57#12,4:2328\n57#12,4:2332\n57#12,4:2336\n57#12,4:2348\n57#12,4:2352\n57#12,4:2360\n57#12,4:2408\n57#12,4:2424\n614#13,5:1986\n620#13:2056\n138#14,2:2202\n139#15:2208\n139#15:2209\n92#16,9:2211\n113#16,8:2220\n121#16,2:2229\n100#16:2233\n113#16,8:2234\n121#16,2:2243\n65#17:2255\n65#17:2258\n69#17:2261\n69#17:2264\n150#17:2340\n150#17:2341\n65#17:2343\n69#17:2346\n71#17:2368\n65#17:2369\n73#17:2372\n69#17:2373\n65#17:2400\n69#17:2403\n65#17:2487\n69#17:2490\n65#17:2537\n69#17:2540\n23#18:2257\n23#18:2260\n23#18:2263\n23#18:2266\n23#18:2318\n23#18:2321\n23#18:2324\n23#18:2327\n23#18:2345\n23#18:2371\n23#18:2383\n23#18:2386\n23#18:2389\n23#18:2402\n23#18:2405\n23#18:2489\n23#18:2492\n23#18:2499\n23#18:2502\n23#18:2514\n23#18:2526\n23#18:2529\n23#18:2533\n23#18:2539\n57#19:2316\n61#19:2319\n57#19:2322\n61#19:2325\n57#19:2381\n61#19:2384\n61#19:2387\n57#19:2497\n61#19:2500\n63#19:2511\n57#19:2512\n65#19:2515\n61#19:2516\n57#19:2524\n61#19:2527\n63#19:2530\n57#19:2531\n65#19:2534\n61#19:2535\n273#20:2342\n266#20,2:2398\n30#20:2493\n30#20:2520\n54#21:2356\n59#21:2358\n54#21:2364\n59#21:2366\n61#21:2375\n54#21:2376\n63#21:2378\n59#21:2379\n54#21:2390\n59#21:2392\n54#21:2394\n59#21:2396\n54#21:2507\n59#21:2509\n33#22:2503\n37#23:2518\n41#23:2519\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n125#1:1771,5\n125#1:1826,4\n133#1:1830,9\n253#1:1846\n253#1:1847,5\n253#1:1902,8\n352#1:1992\n352#1:1993,5\n352#1:2048,8\n359#1:2059\n359#1:2060,5\n359#1:2115,8\n497#1:2129\n497#1:2130,5\n497#1:2185,8\n125#1:1776\n125#1:1777,12\n125#1:1790,2\n125#1:1795,8\n125#1:1806,9\n125#1:1818,8\n253#1:1852\n253#1:1853,12\n253#1:1866,2\n253#1:1871,8\n253#1:1882,9\n253#1:1894,8\n276#1:1917\n276#1:1918,6\n276#1:1925,3\n276#1:1928,9\n276#1:1938,2\n276#1:1943,8\n276#1:1954,9\n276#1:1966,8\n352#1:1998\n352#1:1999,12\n352#1:2012,2\n352#1:2017,8\n352#1:2028,9\n352#1:2040,8\n359#1:2065\n359#1:2066,12\n359#1:2079,2\n359#1:2084,8\n359#1:2095,9\n359#1:2107,8\n497#1:2135\n497#1:2136,12\n497#1:2149,2\n497#1:2154,8\n497#1:2165,9\n497#1:2177,8\n946#1:2248\n946#1:2249,6\n946#1:2267,3\n946#1:2270,9\n946#1:2280,2\n946#1:2285,8\n946#1:2296,9\n946#1:2308,8\n1408#1:2407\n1408#1:2412,8\n1444#1:2422\n1444#1:2423\n1444#1:2428,6\n1444#1:2434\n1444#1:2435,12\n1444#1:2448,2\n1444#1:2453,8\n1444#1:2464,9\n1444#1:2476,8\n1444#1:2484,3\n125#1:1789\n253#1:1865\n275#1:1915\n276#1:1937\n352#1:2011\n359#1:2078\n497#1:2148\n946#1:2279\n1444#1:2447\n125#1:1792,3\n125#1:1815,3\n253#1:1868,3\n253#1:1891,3\n276#1:1940,3\n276#1:1963,3\n352#1:2014,3\n352#1:2037,3\n359#1:2081,3\n359#1:2104,3\n497#1:2151,3\n497#1:2174,3\n946#1:2282,3\n946#1:2305,3\n1444#1:2450,3\n1444#1:2473,3\n125#1:1803\n125#1:1804,2\n253#1:1879\n253#1:1880,2\n276#1:1951\n276#1:1952,2\n352#1:2025\n352#1:2026,2\n359#1:2092\n359#1:2093,2\n497#1:2162\n497#1:2163,2\n946#1:2293\n946#1:2294,2\n1444#1:2461\n1444#1:2462,2\n205#1:1839,2\n242#1:1841\n249#1:1843\n242#1:1842\n249#1:1844\n949#1:2256\n950#1:2259\n951#1:2262\n952#1:2265\n984#1:2317\n985#1:2320\n986#1:2323\n987#1:2326\n1100#1:2344\n1100#1:2347\n1146#1:2357\n1147#1:2359\n1260#1:2365\n1261#1:2367\n1312#1:2370\n1312#1:2374\n1313#1:2377\n1313#1:2380\n1315#1:2382\n1318#1:2385\n1319#1:2388\n1323#1:2391\n1323#1:2393\n1358#1:2395\n1358#1:2397\n1379#1:2401\n1380#1:2404\n1453#1:2488\n1455#1:2491\n1458#1:2494,3\n1467#1:2498\n1468#1:2501\n1469#1:2504,3\n1486#1:2508\n1488#1:2510\n1492#1:2513\n1492#1:2517\n1507#1:2521,3\n1520#1:2525\n1521#1:2528\n1527#1:2532\n1527#1:2536\n1531#1:2538\n1531#1:2541\n253#1:1845\n268#1:1910\n275#1:1914\n276#1:1916\n350#1:1985\n352#1:1991\n358#1:2057\n359#1:2058\n483#1:2127\n497#1:2128\n748#1:2210\n752#1:2228\n790#1:2231\n850#1:2232\n862#1:2242\n892#1:2245\n917#1:2246\n946#1:2247\n1408#1:2406\n1438#1:2420\n1444#1:2421\n274#1:1911,3\n274#1:1974,3\n293#1:1977,4\n316#1:1981,4\n392#1:2123,4\n540#1:2193,4\n593#1:2197,5\n641#1:2204,4\n1006#1:2328,4\n1014#1:2332,4\n1021#1:2336,4\n1135#1:2348,4\n1136#1:2352,4\n1191#1:2360,4\n1408#1:2408,4\n1444#1:2424,4\n351#1:1986,5\n351#1:2056\n600#1:2202,2\n694#1:2208\n719#1:2209\n751#1:2211,9\n751#1:2220,8\n751#1:2229,2\n861#1:2233\n861#1:2234,8\n861#1:2243,2\n949#1:2255\n950#1:2258\n951#1:2261\n952#1:2264\n1057#1:2340\n1055#1:2341\n1100#1:2343\n1100#1:2346\n1312#1:2368\n1312#1:2369\n1312#1:2372\n1312#1:2373\n1379#1:2400\n1380#1:2403\n1453#1:2487\n1455#1:2490\n1531#1:2537\n1531#1:2540\n949#1:2257\n950#1:2260\n951#1:2263\n952#1:2266\n984#1:2318\n985#1:2321\n986#1:2324\n987#1:2327\n1100#1:2345\n1312#1:2371\n1315#1:2383\n1318#1:2386\n1319#1:2389\n1379#1:2402\n1380#1:2405\n1453#1:2489\n1455#1:2492\n1467#1:2499\n1468#1:2502\n1492#1:2514\n1520#1:2526\n1521#1:2529\n1527#1:2533\n1531#1:2539\n984#1:2316\n985#1:2319\n986#1:2322\n987#1:2325\n1315#1:2381\n1318#1:2384\n1319#1:2387\n1467#1:2497\n1468#1:2500\n1492#1:2511\n1492#1:2512\n1492#1:2515\n1492#1:2516\n1520#1:2524\n1521#1:2527\n1527#1:2530\n1527#1:2531\n1527#1:2534\n1527#1:2535\n1099#1:2342\n1367#1:2398,2\n1458#1:2493\n1507#1:2520\n1146#1:2356\n1147#1:2358\n1260#1:2364\n1261#1:2366\n1313#1:2375\n1313#1:2376\n1313#1:2378\n1313#1:2379\n1323#1:2390\n1323#1:2392\n1358#1:2394\n1358#1:2396\n1486#1:2507\n1488#1:2509\n1469#1:2503\n1493#1:2518\n1500#1:2519\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b0\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008(\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0013\u0008!\u0018\u0000 \u00e0\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u00e1\u0002\u00e2\u0002B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001b\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\u0008\u00030\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011JD\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0008\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0019\u0010%\u001a\u00020\u00182\u0008\u0008\u0002\u0010$\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008%\u0010&J=\u00100\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u00080\u00101JM\u00104\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u00084\u00105JE\u00106\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00086\u00107JE\u00108\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00088\u00107J%\u00109\u001a\u00020\t*\u0004\u0018\u00010\u000b2\u0006\u0010*\u001a\u00020)2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0013\u0010;\u001a\u00020\u0000*\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u001f\u0010@\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u001f\u0010B\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H\u0002\u00a2\u0006\u0004\u0008B\u0010AJ\'\u0010E\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010C\u001a\u00020)2\u0006\u0010D\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008E\u0010FJ\'\u0010J\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010L\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010O\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008O\u0010PJ4\u0010T\u001a\u00020\u00182\u0006\u0010R\u001a\u00020Q2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00180\u0016H\u0086\u0008\u00a2\u0006\u0004\u0008T\u0010UJ:\u0010W\u001a\u00020\u0018\"\u0006\u0008\u0000\u0010V\u0018\u00012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u0016H\u0086\u0008\u00a2\u0006\u0004\u0008W\u0010XJ\u001b\u0010Y\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\u0008\u00030\u000e\u00a2\u0006\u0004\u0008Y\u0010ZJ\r\u0010[\u001a\u00020\t\u00a2\u0006\u0004\u0008[\u0010\\J\u000f\u0010]\u001a\u00020\u0018H\u0010\u00a2\u0006\u0004\u0008]\u0010^J\u000f\u0010_\u001a\u00020\u0018H&\u00a2\u0006\u0004\u0008_\u0010^J\u001f\u0010b\u001a\u00020\u00182\u0006\u0010`\u001a\u00020Q2\u0006\u0010a\u001a\u00020QH\u0014\u00a2\u0006\u0004\u0008b\u0010cJ\u000f\u0010d\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008d\u0010^J(\u0010i\u001a\u00020h2\u0006\u0010f\u001a\u00020e2\u000e\u0008\u0004\u0010S\u001a\u0008\u0012\u0004\u0012\u00020h0gH\u0084\u0008\u00a2\u0006\u0004\u0008i\u0010jJ\r\u0010k\u001a\u00020\u0018\u00a2\u0006\u0004\u0008k\u0010^J\r\u0010l\u001a\u00020\u0018\u00a2\u0006\u0004\u0008l\u0010^J:\u0010m\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u0019H\u0014\u00a2\u0006\u0004\u0008m\u0010nJ\'\u0010p\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u001bH\u0014\u00a2\u0006\u0004\u0008p\u0010qJ\r\u0010r\u001a\u00020\u0018\u00a2\u0006\u0004\u0008r\u0010^JB\u0010s\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u00192\u0008\u0010o\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008s\u0010\u001eJ\u001f\u0010t\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0008\u0010!\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008t\u0010#J!\u0010u\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0008\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016\u00a2\u0006\u0004\u0008u\u0010#J\r\u0010v\u001a\u00020\u0018\u00a2\u0006\u0004\u0008v\u0010^J2\u0010x\u001a\u00020\u00182\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u00192\u0008\u0008\u0002\u0010w\u001a\u00020\t\u00a2\u0006\u0004\u0008x\u0010yJ5\u0010z\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t\u00a2\u0006\u0004\u0008z\u0010{J7\u0010|\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008|\u0010{J\r\u0010~\u001a\u00020}\u00a2\u0006\u0004\u0008~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020)2\u0007\u0010\u0080\u0001\u001a\u00020)H\u0016\u00a2\u0006\u0005\u0008\u0081\u0001\u0010PJ\u001a\u0010\u0083\u0001\u001a\u00020)2\u0007\u0010\u0082\u0001\u001a\u00020)H\u0016\u00a2\u0006\u0005\u0008\u0083\u0001\u0010PJ\u001a\u0010\u0085\u0001\u001a\u00020)2\u0007\u0010\u0084\u0001\u001a\u00020)H\u0016\u00a2\u0006\u0005\u0008\u0085\u0001\u0010PJ\u001a\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0082\u0001\u001a\u00020)H\u0016\u00a2\u0006\u0005\u0008\u0086\u0001\u0010PJ$\u0010\u0089\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0007\u0010\u0088\u0001\u001a\u00020)H\u0016\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001J,\u0010\u008b\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0007\u0010\u0088\u0001\u001a\u00020)2\u0006\u0010D\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J#\u0010\u008d\u0001\u001a\u00020\u00182\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0006\u0010?\u001a\u00020>H\u0016\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u00182\u0006\u0010?\u001a\u00020>H\u0016\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001J#\u0010\u0091\u0001\u001a\u00020}2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0093\u0001\u001a\u00020)2\u0007\u0010\u0082\u0001\u001a\u00020)H\u0016\u00a2\u0006\u0005\u0008\u0093\u0001\u0010PJ/\u0010\u0094\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00180\u0016H\u0084\u0008\u00a2\u0006\u0006\u0008\u0094\u0001\u0010\u0095\u0001J$\u0010\u0096\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\u0008\u0008\u0002\u0010D\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u0096\u0001\u0010\u0097\u0001J$\u0010\u0098\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\u0008\u0008\u0002\u0010D\u001a\u00020\tH\u0016\u00a2\u0006\u0006\u0008\u0098\u0001\u0010\u0097\u0001J$\u0010\u009b\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0008\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0004\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009c\u0001J\u000f\u0010\u009d\u0001\u001a\u00020\u0018\u00a2\u0006\u0005\u0008\u009d\u0001\u0010^J\u000f\u0010\u009e\u0001\u001a\u00020\u0018\u00a2\u0006\u0005\u0008\u009e\u0001\u0010^J-\u0010\u00a0\u0001\u001a\u00020\u00182\u0006\u0010L\u001a\u00020G2\u0006\u0010I\u001a\u00020\t2\t\u0008\u0002\u0010\u009f\u0001\u001a\u00020\tH\u0000\u00a2\u0006\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001J\u001a\u0010\u00a2\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004\u00a2\u0006\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001J\u001a\u0010\u00a4\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004\u00a2\u0006\u0006\u0008\u00a4\u0001\u0010\u00a3\u0001J\u0011\u0010\u00a5\u0001\u001a\u00020\u0018H\u0016\u00a2\u0006\u0005\u0008\u00a5\u0001\u0010^J\u0011\u0010\u00a6\u0001\u001a\u00020\u0018H\u0016\u00a2\u0006\u0005\u0008\u00a6\u0001\u0010^J\u001b\u0010\u00a8\u0001\u001a\u00020\u00002\u0007\u0010\u00a7\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001J\u000f\u0010\u00aa\u0001\u001a\u00020\t\u00a2\u0006\u0005\u0008\u00aa\u0001\u0010\\J\u001c\u0010\u00ad\u0001\u001a\u00030\u00ab\u00012\u0008\u0010\u00ac\u0001\u001a\u00030\u00ab\u0001H\u0004\u00a2\u0006\u0005\u0008\u00ad\u0001\u0010PJ%\u0010\u00af\u0001\u001a\u00020)2\u0007\u0010\u00ae\u0001\u001a\u00020G2\u0008\u0010\u00ac\u0001\u001a\u00030\u00ab\u0001H\u0004\u00a2\u0006\u0006\u0008\u00af\u0001\u0010\u00b0\u0001J$\u0010\u00b1\u0001\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\u0008\u0010\u00ac\u0001\u001a\u00030\u00ab\u0001H\u0004\u00a2\u0006\u0006\u0008\u00b1\u0001\u0010\u00b2\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001\u001a\u0006\u0008\u00b5\u0001\u0010\u00b6\u0001R\'\u0010\u00bb\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001\u001a\u0005\u0008\u00b9\u0001\u0010\\\"\u0005\u0008\u00ba\u0001\u0010&R\'\u0010\u00bf\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0006\u0008\u00bc\u0001\u0010\u00b8\u0001\u001a\u0005\u0008\u00bd\u0001\u0010\\\"\u0005\u0008\u00be\u0001\u0010&R+\u0010\u00c6\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001\u001a\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001\"\u0006\u0008\u00c4\u0001\u0010\u00c5\u0001R+\u0010\u00ca\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00c7\u0001\u0010\u00c1\u0001\u001a\u0006\u0008\u00c8\u0001\u0010\u00c3\u0001\"\u0006\u0008\u00c9\u0001\u0010\u00c5\u0001R\u0019\u0010\u00cc\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cb\u0001\u0010\u00b8\u0001R\u0019\u0010\u00ce\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cd\u0001\u0010\u00b8\u0001RO\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u00192\u001a\u0010\u00cf\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u00198\u0004@BX\u0084\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001\u001a\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001R\u001a\u0010\u00d7\u0001\u001a\u00030\u00d4\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R\u001a\u0010\u00db\u0001\u001a\u00030\u00d8\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d9\u0001\u0010\u00da\u0001R\u0019\u0010\u00de\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00dc\u0001\u0010\u00dd\u0001R\u001c\u0010\u00e2\u0001\u001a\u0005\u0018\u00010\u00df\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e0\u0001\u0010\u00e1\u0001R#\u0010\u00e7\u0001\u001a\u000c\u0012\u0005\u0012\u00030\u00e4\u0001\u0018\u00010\u00e3\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001R1\u0010\u0013\u001a\u00020\u00122\u0007\u0010\u00cf\u0001\u001a\u00020\u00128\u0016@TX\u0096\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00dd\u0001\u0010\u00e8\u0001\u001a\u0006\u0008\u00e9\u0001\u0010\u00ea\u0001\"\u0006\u0008\u00eb\u0001\u0010\u00ec\u0001R1\u0010\u0015\u001a\u00020\u00142\u0007\u0010\u00cf\u0001\u001a\u00020\u00148\u0006@DX\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u0083\u0001\u0010\u00dd\u0001\u001a\u0006\u0008\u00ed\u0001\u0010\u00ee\u0001\"\u0006\u0008\u00ef\u0001\u0010\u00f0\u0001R\u001b\u0010\u00f3\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00f1\u0001\u0010\u00f2\u0001R\u001c\u0010\u00f7\u0001\u001a\u0005\u0018\u00010\u00f4\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00f5\u0001\u0010\u00f6\u0001R*\u0010\u00ff\u0001\u001a\u00030\u00f8\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00f9\u0001\u0010\u00fa\u0001\u001a\u0006\u0008\u00fb\u0001\u0010\u00fc\u0001\"\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001R\'\u0010\u0083\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0080\u0002\u0010\u00b8\u0001\u001a\u0005\u0008\u0081\u0002\u0010\\\"\u0005\u0008\u0082\u0002\u0010&R\'\u0010\u0087\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0016\n\u0006\u0008\u0084\u0002\u0010\u00b8\u0001\u001a\u0005\u0008\u0085\u0002\u0010\\\"\u0005\u0008\u0086\u0002\u0010&R\u001b\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0088\u0002\u0010\u0089\u0002R\u001b\u0010\u008d\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0002\u0010\u008c\u0002R0\u0010\u0090\u0002\u001a\u0019\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u008e\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0001\u0010\u008f\u0002R\u001d\u0010\u0093\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0002\u0010\u0092\u0002R)\u0010\u0096\u0002\u001a\u00020\t2\u0007\u0010\u00cf\u0001\u001a\u00020\t8\u0000@BX\u0080\u000e\u00a2\u0006\u000f\n\u0006\u0008\u0094\u0002\u0010\u00b8\u0001\u001a\u0005\u0008\u0095\u0002\u0010\\R/\u0010o\u001a\u0005\u0018\u00010\u0097\u00022\n\u0010\u00cf\u0001\u001a\u0005\u0018\u00010\u0097\u00028\u0006@BX\u0086\u000e\u00a2\u0006\u0010\n\u0006\u0008\u0098\u0002\u0010\u0099\u0002\u001a\u0006\u0008\u009a\u0002\u0010\u009b\u0002R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0002\u0010\u0089\u0002R\u0018\u0010\u00a0\u0002\u001a\u00030\u009d\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u009e\u0002\u0010\u009f\u0002R,\u0010\u00a3\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00180\u008e\u00028BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a1\u0002\u0010\u00a2\u0002R\u0017\u0010\u00a6\u0002\u001a\u00020\u000b8&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a4\u0002\u0010\u00a5\u0002R\u0018\u0010\u00a9\u0002\u001a\u00030\u00d8\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00a7\u0002\u0010\u00a8\u0002R\u0017\u0010\u00ab\u0002\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00aa\u0002\u0010\u00ee\u0001R\u0017\u0010\u00ad\u0002\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ac\u0002\u0010\u00ee\u0001R\u0019\u0010\u00b0\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ae\u0002\u0010\u00af\u0002R\u0017\u0010\u00b2\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0088\u0002\u0010\u00b1\u0002R\u0016\u0010\u00b4\u0002\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b3\u0002\u0010\\R\u0015\u0010\u00b7\u0002\u001a\u00030\u00b5\u00028F\u00a2\u0006\u0008\u001a\u0006\u0008\u00b6\u0002\u0010\u00ea\u0001R\u0018\u0010\u00bb\u0002\u001a\u00030\u00b8\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b9\u0002\u0010\u00ba\u0002R\u0019\u0010\u00bd\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bc\u0002\u0010\u00af\u0002R\u0016\u0010\u00bf\u0002\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00be\u0002\u0010\\R\u0016\u0010\u00c0\u0002\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00d0\u0001\u0010\\R,\u0010\u00c5\u0002\u001a\u00030\u00df\u00012\u0008\u0010\u00cf\u0001\u001a\u00030\u00df\u00018P@PX\u0090\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c1\u0002\u0010\u00c2\u0002\"\u0006\u0008\u00c3\u0002\u0010\u00c4\u0002R0\u0010\u00cb\u0002\u001a\u0005\u0018\u00010\u00c6\u00022\n\u0010\u00cf\u0001\u001a\u0005\u0018\u00010\u00c6\u00028&@dX\u00a6\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c7\u0002\u0010\u00c8\u0002\"\u0006\u0008\u00c9\u0002\u0010\u00ca\u0002R\u001f\u0010\u00cf\u0002\u001a\n\u0012\u0005\u0012\u00030\u00e4\u00010\u00cc\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cd\u0002\u0010\u00ce\u0002R\u001a\u0010\u00d3\u0002\u001a\u0005\u0018\u00010\u00d0\u00028VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d1\u0002\u0010\u00d2\u0002R\u0016\u0010\u00d5\u0002\u001a\u0004\u0018\u00010\u00038F\u00a2\u0006\u0008\u001a\u0006\u0008\u00d4\u0002\u0010\u00b1\u0002R\u0016\u0010\u00d7\u0002\u001a\u0004\u0018\u00010\u00038F\u00a2\u0006\u0008\u001a\u0006\u0008\u00d6\u0002\u0010\u00b1\u0002R\u0017\u0010\u00da\u0002\u001a\u00020G8DX\u0084\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d8\u0002\u0010\u00d9\u0002R\u0017\u0010\u00dc\u0002\u001a\u00020e8@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00db\u0002\u0010\u00ea\u0001R\u0016\u0010\u00de\u0002\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00dd\u0002\u0010\\R\u0015\u0010\u00ac\u0001\u001a\u00030\u00ab\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00df\u0002\u0010\u00ea\u0001\u00a8\u0006\u00e3\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/node/m1;",
        "Landroidx/compose/ui/node/u0;",
        "Landroidx/compose/ui/layout/e1;",
        "Landroidx/compose/ui/layout/j0;",
        "Landroidx/compose/ui/node/a2;",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "<init>",
        "(Landroidx/compose/ui/node/l0;)V",
        "",
        "includeTail",
        "Landroidx/compose/ui/g0$d;",
        "K6",
        "(Z)Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/o1;",
        "type",
        "F6",
        "(I)Z",
        "Landroidx/compose/ui/unit/r;",
        "position",
        "",
        "zIndex",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "layerBlock",
        "Landroidx/compose/ui/graphics/layer/c;",
        "explicitLayer",
        "q8",
        "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "graphicsLayer",
        "b5",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V",
        "invokeOnLayoutChange",
        "S9",
        "(Z)V",
        "Landroidx/compose/ui/node/m1$f;",
        "hitTestSource",
        "Lo0/g;",
        "pointerPosition",
        "Landroidx/compose/ui/node/w;",
        "hitTestResult",
        "Landroidx/compose/ui/input/pointer/t0;",
        "pointerType",
        "isInLayer",
        "P6",
        "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V",
        "distanceFromEdge",
        "isHitInMinimumTouchTargetBetter",
        "c8",
        "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V",
        "X6",
        "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V",
        "m9",
        "h7",
        "(Landroidx/compose/ui/g0$d;JI)Z",
        "q9",
        "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;",
        "ancestor",
        "Landroidx/compose/ui/graphics/v3;",
        "matrix",
        "G9",
        "(Landroidx/compose/ui/node/m1;[F)V",
        "x9",
        "offset",
        "includeMotionFrameOfReference",
        "F4",
        "(Landroidx/compose/ui/node/m1;JZ)J",
        "Lo0/e;",
        "rect",
        "clipBounds",
        "E4",
        "(Landroidx/compose/ui/node/m1;Lo0/e;Z)V",
        "bounds",
        "l5",
        "(Lo0/e;Z)V",
        "n7",
        "(J)J",
        "",
        "mask",
        "block",
        "W9",
        "(IZLkotlin/jvm/functions/Function1;)V",
        "T",
        "X9",
        "(ILkotlin/jvm/functions/Function1;)V",
        "I6",
        "(I)Landroidx/compose/ui/g0$d;",
        "m7",
        "()Z",
        "C3",
        "()V",
        "c5",
        "width",
        "height",
        "J7",
        "(II)V",
        "p7",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/t2;",
        "n8",
        "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/t2;",
        "Q7",
        "Y7",
        "C1",
        "(JFLkotlin/jvm/functions/Function1;)V",
        "layer",
        "B1",
        "(JFLandroidx/compose/ui/graphics/layer/c;)V",
        "y8",
        "t8",
        "N4",
        "j8",
        "U7",
        "forceUpdateLayerParameters",
        "J9",
        "(Lkotlin/jvm/functions/Function1;Z)V",
        "c7",
        "(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V",
        "e7",
        "Lo0/j;",
        "u9",
        "()Lo0/j;",
        "relativeToScreen",
        "o",
        "relativeToLocal",
        "G",
        "relativeToWindow",
        "C0",
        "b0",
        "sourceCoordinates",
        "relativeToSource",
        "w0",
        "(Landroidx/compose/ui/layout/j0;J)J",
        "S",
        "(Landroidx/compose/ui/layout/j0;JZ)J",
        "E0",
        "(Landroidx/compose/ui/layout/j0;[F)V",
        "Q0",
        "([F)V",
        "c0",
        "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;",
        "j0",
        "ca",
        "(Landroidx/compose/ui/graphics/z1;Lkotlin/jvm/functions/Function1;)V",
        "s9",
        "(JZ)J",
        "h5",
        "Landroidx/compose/ui/graphics/a4;",
        "paint",
        "Z4",
        "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/a4;)V",
        "u7",
        "X7",
        "clipToMinimumTouchTargetSize",
        "v8",
        "(Lo0/e;ZZ)V",
        "da",
        "(J)Z",
        "k7",
        "f7",
        "t7",
        "other",
        "g5",
        "(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;",
        "j9",
        "Lo0/n;",
        "minimumTouchTargetSize",
        "J4",
        "childRect",
        "G4",
        "(Lo0/e;J)J",
        "L4",
        "(JJ)F",
        "s",
        "Landroidx/compose/ui/node/l0;",
        "C5",
        "()Landroidx/compose/ui/node/l0;",
        "t",
        "Z",
        "s5",
        "G8",
        "forcePlaceWithLookaheadOffset",
        "u",
        "q5",
        "B8",
        "forceMeasureWithLookaheadConstraints",
        "v",
        "Landroidx/compose/ui/node/m1;",
        "v6",
        "()Landroidx/compose/ui/node/m1;",
        "d9",
        "(Landroidx/compose/ui/node/m1;)V",
        "wrapped",
        "w",
        "y6",
        "e9",
        "wrappedBy",
        "x",
        "released",
        "y",
        "isClipping",
        "value",
        "z",
        "Lkotlin/jvm/functions/Function1;",
        "Y5",
        "()Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/ui/unit/e;",
        "A",
        "Landroidx/compose/ui/unit/e;",
        "layerDensity",
        "Landroidx/compose/ui/unit/x;",
        "B",
        "Landroidx/compose/ui/unit/x;",
        "layerLayoutDirection",
        "C",
        "F",
        "lastLayerAlpha",
        "Landroidx/compose/ui/layout/g1;",
        "D",
        "Landroidx/compose/ui/layout/g1;",
        "_measureResult",
        "Landroidx/collection/m2;",
        "Landroidx/compose/ui/layout/a;",
        "E",
        "Landroidx/collection/m2;",
        "oldAlignmentLines",
        "J",
        "L2",
        "()J",
        "a9",
        "(J)V",
        "A6",
        "()F",
        "i9",
        "(F)V",
        "H",
        "Lo0/e;",
        "_rectCache",
        "Landroidx/compose/ui/node/e0;",
        "I",
        "Landroidx/compose/ui/node/e0;",
        "layerPositionalProperties",
        "Landroidx/compose/ui/graphics/j5;",
        "L",
        "Landroidx/compose/ui/graphics/j5;",
        "Q5",
        "()Landroidx/compose/ui/graphics/j5;",
        "L8",
        "(Landroidx/compose/ui/graphics/j5;)V",
        "lastShape",
        "M",
        "v5",
        "H8",
        "lastClip",
        "Q",
        "u6",
        "c9",
        "wasLayerBlockInvoked",
        "X",
        "Landroidx/compose/ui/graphics/layer/c;",
        "drawBlockParentLayer",
        "Y",
        "Landroidx/compose/ui/graphics/z1;",
        "drawBlockCanvas",
        "Lkotlin/Function2;",
        "Lkotlin/jvm/functions/Function2;",
        "_drawBlock",
        "p0",
        "Lkotlin/jvm/functions/Function0;",
        "invalidateParentLayer",
        "p1",
        "H5",
        "lastLayerDrawingWasSkipped",
        "Landroidx/compose/ui/node/y1;",
        "Q1",
        "Landroidx/compose/ui/node/y1;",
        "W5",
        "()Landroidx/compose/ui/node/y1;",
        "p2",
        "Landroidx/compose/ui/node/b2;",
        "n6",
        "()Landroidx/compose/ui/node/b2;",
        "snapshotObserver",
        "m5",
        "()Lkotlin/jvm/functions/Function2;",
        "drawBlock",
        "q6",
        "()Landroidx/compose/ui/g0$d;",
        "tail",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "a",
        "density",
        "s0",
        "fontScale",
        "A2",
        "()Landroidx/compose/ui/node/u0;",
        "parent",
        "()Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "P",
        "introducesMotionFrameOfReference",
        "Landroidx/compose/ui/unit/v;",
        "b",
        "size",
        "Landroidx/compose/ui/node/b;",
        "l2",
        "()Landroidx/compose/ui/node/b;",
        "alignmentLinesOwner",
        "q2",
        "child",
        "y2",
        "hasMeasureResult",
        "isAttached",
        "z2",
        "()Landroidx/compose/ui/layout/g1;",
        "U8",
        "(Landroidx/compose/ui/layout/g1;)V",
        "measureResult",
        "Landroidx/compose/ui/node/v0;",
        "g6",
        "()Landroidx/compose/ui/node/v0;",
        "T8",
        "(Landroidx/compose/ui/node/v0;)V",
        "lookaheadDelegate",
        "",
        "a1",
        "()Ljava/util/Set;",
        "providedAlignmentLines",
        "",
        "i",
        "()Ljava/lang/Object;",
        "parentData",
        "h0",
        "parentLayoutCoordinates",
        "x0",
        "parentCoordinates",
        "k6",
        "()Lo0/e;",
        "rectCache",
        "I5",
        "lastMeasurementConstraints",
        "E3",
        "isValidOwnerScope",
        "j6",
        "w2",
        "f",
        "e",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 2 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 10 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 14 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 15 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 16 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 18 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 19 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 20 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 21 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 22 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 23 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n1#1,1770:1\n114#1,5:1771\n119#1,4:1826\n114#1,9:1830\n125#1:1846\n114#1,5:1847\n119#1,8:1902\n125#1:1992\n114#1,5:1993\n119#1,8:2048\n125#1:2059\n114#1,5:2060\n119#1,8:2115\n125#1:2129\n114#1,5:2130\n119#1,8:2185\n573#2:1776\n586#2,12:1777\n602#2,2:1790\n604#2,8:1795\n612#2,9:1806\n621#2,8:1818\n573#2:1852\n586#2,12:1853\n602#2,2:1866\n604#2,8:1871\n612#2,9:1882\n621#2,8:1894\n573#2:1917\n586#2,6:1918\n592#2,3:1925\n589#2,9:1928\n602#2,2:1938\n604#2,8:1943\n612#2,9:1954\n621#2,8:1966\n573#2:1998\n586#2,12:1999\n602#2,2:2012\n604#2,8:2017\n612#2,9:2028\n621#2,8:2040\n573#2:2065\n586#2,12:2066\n602#2,2:2079\n604#2,8:2084\n612#2,9:2095\n621#2,8:2107\n573#2:2135\n586#2,12:2136\n602#2,2:2149\n604#2,8:2154\n612#2,9:2165\n621#2,8:2177\n573#2:2248\n586#2,6:2249\n592#2,3:2267\n589#2,9:2270\n602#2,2:2280\n604#2,8:2285\n612#2,9:2296\n621#2,8:2308\n233#2:2407\n234#2,8:2412\n246#2:2422\n220#2:2423\n221#2,6:2428\n573#2:2434\n586#2,12:2435\n602#2,2:2448\n604#2,8:2453\n612#2,9:2464\n621#2,8:2476\n228#2,3:2484\n247#3:1789\n247#3:1865\n247#3:1915\n247#3:1937\n247#3:2011\n247#3:2078\n247#3:2148\n247#3:2279\n247#3:2447\n240#4,3:1792\n243#4,3:1815\n240#4,3:1868\n243#4,3:1891\n240#4,3:1940\n243#4,3:1963\n240#4,3:2014\n243#4,3:2037\n240#4,3:2081\n243#4,3:2104\n240#4,3:2151\n243#4,3:2174\n240#4,3:2282\n243#4,3:2305\n240#4,3:2450\n243#4,3:2473\n1107#5:1803\n1085#5,2:1804\n1107#5:1879\n1085#5,2:1880\n1107#5:1951\n1085#5,2:1952\n1107#5:2025\n1085#5,2:2026\n1107#5:2092\n1085#5,2:2093\n1107#5:2162\n1085#5,2:2163\n1107#5:2293\n1085#5,2:2294\n1107#5:2461\n1085#5,2:2462\n216#6,2:1839\n30#7:1841\n30#7:1843\n80#8:1842\n80#8:1844\n60#8:2256\n60#8:2259\n70#8:2262\n70#8:2265\n60#8:2317\n70#8:2320\n60#8:2323\n70#8:2326\n60#8:2344\n70#8:2347\n85#8:2357\n90#8:2359\n85#8:2365\n90#8:2367\n60#8:2370\n70#8:2374\n85#8:2377\n90#8:2380\n60#8:2382\n70#8:2385\n70#8:2388\n85#8:2391\n90#8:2393\n85#8:2395\n90#8:2397\n60#8:2401\n70#8:2404\n60#8:2488\n70#8:2491\n53#8,3:2494\n60#8:2498\n70#8:2501\n53#8,3:2504\n85#8:2508\n90#8:2510\n60#8:2513\n70#8:2517\n53#8,3:2521\n60#8:2525\n70#8:2528\n60#8:2532\n70#8:2536\n60#8:2538\n70#8:2541\n87#9:1845\n103#9:1910\n103#9:1914\n103#9:1916\n107#9:1985\n107#9:1991\n155#9:2057\n155#9:2058\n87#9:2127\n163#9:2128\n83#9:2210\n83#9:2228\n83#9:2231\n83#9:2232\n83#9:2242\n83#9:2245\n83#9:2246\n95#9:2247\n83#9:2406\n95#9:2420\n95#9:2421\n683#10,3:1911\n686#10,3:1974\n1#11:1924\n57#12,4:1977\n57#12,4:1981\n103#12,4:2123\n103#12,4:2193\n78#12,5:2197\n57#12,4:2204\n57#12,4:2328\n57#12,4:2332\n57#12,4:2336\n57#12,4:2348\n57#12,4:2352\n57#12,4:2360\n57#12,4:2408\n57#12,4:2424\n614#13,5:1986\n620#13:2056\n138#14,2:2202\n139#15:2208\n139#15:2209\n92#16,9:2211\n113#16,8:2220\n121#16,2:2229\n100#16:2233\n113#16,8:2234\n121#16,2:2243\n65#17:2255\n65#17:2258\n69#17:2261\n69#17:2264\n150#17:2340\n150#17:2341\n65#17:2343\n69#17:2346\n71#17:2368\n65#17:2369\n73#17:2372\n69#17:2373\n65#17:2400\n69#17:2403\n65#17:2487\n69#17:2490\n65#17:2537\n69#17:2540\n23#18:2257\n23#18:2260\n23#18:2263\n23#18:2266\n23#18:2318\n23#18:2321\n23#18:2324\n23#18:2327\n23#18:2345\n23#18:2371\n23#18:2383\n23#18:2386\n23#18:2389\n23#18:2402\n23#18:2405\n23#18:2489\n23#18:2492\n23#18:2499\n23#18:2502\n23#18:2514\n23#18:2526\n23#18:2529\n23#18:2533\n23#18:2539\n57#19:2316\n61#19:2319\n57#19:2322\n61#19:2325\n57#19:2381\n61#19:2384\n61#19:2387\n57#19:2497\n61#19:2500\n63#19:2511\n57#19:2512\n65#19:2515\n61#19:2516\n57#19:2524\n61#19:2527\n63#19:2530\n57#19:2531\n65#19:2534\n61#19:2535\n273#20:2342\n266#20,2:2398\n30#20:2493\n30#20:2520\n54#21:2356\n59#21:2358\n54#21:2364\n59#21:2366\n61#21:2375\n54#21:2376\n63#21:2378\n59#21:2379\n54#21:2390\n59#21:2392\n54#21:2394\n59#21:2396\n54#21:2507\n59#21:2509\n33#22:2503\n37#23:2518\n41#23:2519\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n125#1:1771,5\n125#1:1826,4\n133#1:1830,9\n253#1:1846\n253#1:1847,5\n253#1:1902,8\n352#1:1992\n352#1:1993,5\n352#1:2048,8\n359#1:2059\n359#1:2060,5\n359#1:2115,8\n497#1:2129\n497#1:2130,5\n497#1:2185,8\n125#1:1776\n125#1:1777,12\n125#1:1790,2\n125#1:1795,8\n125#1:1806,9\n125#1:1818,8\n253#1:1852\n253#1:1853,12\n253#1:1866,2\n253#1:1871,8\n253#1:1882,9\n253#1:1894,8\n276#1:1917\n276#1:1918,6\n276#1:1925,3\n276#1:1928,9\n276#1:1938,2\n276#1:1943,8\n276#1:1954,9\n276#1:1966,8\n352#1:1998\n352#1:1999,12\n352#1:2012,2\n352#1:2017,8\n352#1:2028,9\n352#1:2040,8\n359#1:2065\n359#1:2066,12\n359#1:2079,2\n359#1:2084,8\n359#1:2095,9\n359#1:2107,8\n497#1:2135\n497#1:2136,12\n497#1:2149,2\n497#1:2154,8\n497#1:2165,9\n497#1:2177,8\n946#1:2248\n946#1:2249,6\n946#1:2267,3\n946#1:2270,9\n946#1:2280,2\n946#1:2285,8\n946#1:2296,9\n946#1:2308,8\n1408#1:2407\n1408#1:2412,8\n1444#1:2422\n1444#1:2423\n1444#1:2428,6\n1444#1:2434\n1444#1:2435,12\n1444#1:2448,2\n1444#1:2453,8\n1444#1:2464,9\n1444#1:2476,8\n1444#1:2484,3\n125#1:1789\n253#1:1865\n275#1:1915\n276#1:1937\n352#1:2011\n359#1:2078\n497#1:2148\n946#1:2279\n1444#1:2447\n125#1:1792,3\n125#1:1815,3\n253#1:1868,3\n253#1:1891,3\n276#1:1940,3\n276#1:1963,3\n352#1:2014,3\n352#1:2037,3\n359#1:2081,3\n359#1:2104,3\n497#1:2151,3\n497#1:2174,3\n946#1:2282,3\n946#1:2305,3\n1444#1:2450,3\n1444#1:2473,3\n125#1:1803\n125#1:1804,2\n253#1:1879\n253#1:1880,2\n276#1:1951\n276#1:1952,2\n352#1:2025\n352#1:2026,2\n359#1:2092\n359#1:2093,2\n497#1:2162\n497#1:2163,2\n946#1:2293\n946#1:2294,2\n1444#1:2461\n1444#1:2462,2\n205#1:1839,2\n242#1:1841\n249#1:1843\n242#1:1842\n249#1:1844\n949#1:2256\n950#1:2259\n951#1:2262\n952#1:2265\n984#1:2317\n985#1:2320\n986#1:2323\n987#1:2326\n1100#1:2344\n1100#1:2347\n1146#1:2357\n1147#1:2359\n1260#1:2365\n1261#1:2367\n1312#1:2370\n1312#1:2374\n1313#1:2377\n1313#1:2380\n1315#1:2382\n1318#1:2385\n1319#1:2388\n1323#1:2391\n1323#1:2393\n1358#1:2395\n1358#1:2397\n1379#1:2401\n1380#1:2404\n1453#1:2488\n1455#1:2491\n1458#1:2494,3\n1467#1:2498\n1468#1:2501\n1469#1:2504,3\n1486#1:2508\n1488#1:2510\n1492#1:2513\n1492#1:2517\n1507#1:2521,3\n1520#1:2525\n1521#1:2528\n1527#1:2532\n1527#1:2536\n1531#1:2538\n1531#1:2541\n253#1:1845\n268#1:1910\n275#1:1914\n276#1:1916\n350#1:1985\n352#1:1991\n358#1:2057\n359#1:2058\n483#1:2127\n497#1:2128\n748#1:2210\n752#1:2228\n790#1:2231\n850#1:2232\n862#1:2242\n892#1:2245\n917#1:2246\n946#1:2247\n1408#1:2406\n1438#1:2420\n1444#1:2421\n274#1:1911,3\n274#1:1974,3\n293#1:1977,4\n316#1:1981,4\n392#1:2123,4\n540#1:2193,4\n593#1:2197,5\n641#1:2204,4\n1006#1:2328,4\n1014#1:2332,4\n1021#1:2336,4\n1135#1:2348,4\n1136#1:2352,4\n1191#1:2360,4\n1408#1:2408,4\n1444#1:2424,4\n351#1:1986,5\n351#1:2056\n600#1:2202,2\n694#1:2208\n719#1:2209\n751#1:2211,9\n751#1:2220,8\n751#1:2229,2\n861#1:2233\n861#1:2234,8\n861#1:2243,2\n949#1:2255\n950#1:2258\n951#1:2261\n952#1:2264\n1057#1:2340\n1055#1:2341\n1100#1:2343\n1100#1:2346\n1312#1:2368\n1312#1:2369\n1312#1:2372\n1312#1:2373\n1379#1:2400\n1380#1:2403\n1453#1:2487\n1455#1:2490\n1531#1:2537\n1531#1:2540\n949#1:2257\n950#1:2260\n951#1:2263\n952#1:2266\n984#1:2318\n985#1:2321\n986#1:2324\n987#1:2327\n1100#1:2345\n1312#1:2371\n1315#1:2383\n1318#1:2386\n1319#1:2389\n1379#1:2402\n1380#1:2405\n1453#1:2489\n1455#1:2492\n1467#1:2499\n1468#1:2502\n1492#1:2514\n1520#1:2526\n1521#1:2529\n1527#1:2533\n1531#1:2539\n984#1:2316\n985#1:2319\n986#1:2322\n987#1:2325\n1315#1:2381\n1318#1:2384\n1319#1:2387\n1467#1:2497\n1468#1:2500\n1492#1:2511\n1492#1:2512\n1492#1:2515\n1492#1:2516\n1520#1:2524\n1521#1:2527\n1527#1:2530\n1527#1:2531\n1527#1:2534\n1527#1:2535\n1099#1:2342\n1367#1:2398,2\n1458#1:2493\n1507#1:2520\n1146#1:2356\n1147#1:2358\n1260#1:2364\n1261#1:2366\n1313#1:2375\n1313#1:2376\n1313#1:2378\n1313#1:2379\n1323#1:2390\n1323#1:2392\n1358#1:2394\n1358#1:2396\n1486#1:2507\n1488#1:2509\n1469#1:2503\n1493#1:2518\n1500#1:2519\n*E\n"
    }
.end annotation


# static fields
.field private static final A2:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/node/m1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final B2:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/node/m1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final C2:Landroidx/compose/ui/graphics/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final D2:Landroidx/compose/ui/node/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final E2:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final F2:Landroidx/compose/ui/node/m1$f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final G2:Landroidx/compose/ui/node/m1$f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final w2:Landroidx/compose/ui/node/m1$e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final x2:I

.field public static final y2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final z2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private A:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private C:F

.field private D:Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private E:Landroidx/collection/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/m2<",
            "Landroidx/compose/ui/layout/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private F:J

.field private G:F

.field private H:Lo0/e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private I:Landroidx/compose/ui/node/e0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private L:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private M:Z

.field private Q:Z

.field private Q1:Landroidx/compose/ui/node/y1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private X:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Y:Landroidx/compose/ui/graphics/z1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private Z:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "-",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final p0:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private p1:Z

.field private p2:Landroidx/compose/ui/graphics/layer/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final s:Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Z

.field private u:Z

.field private v:Landroidx/compose/ui/node/m1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Landroidx/compose/ui/node/m1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private x:Z

.field private y:Z

.field private z:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "Asking for measurement result of unmeasured layout modifier"

    sput-object v0, Landroidx/compose/ui/node/m1;->z2:Ljava/lang/String;

    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    sput-object v0, Landroidx/compose/ui/node/m1;->y2:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/ui/node/m1$e;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/node/m1;->w2:Landroidx/compose/ui/node/m1$e;

    .line 8
    sget-object v0, Landroidx/compose/ui/node/m1$d;->b:Landroidx/compose/ui/node/m1$d;

    .line 10
    sput-object v0, Landroidx/compose/ui/node/m1;->A2:Lkotlin/jvm/functions/Function1;

    .line 12
    sget-object v0, Landroidx/compose/ui/node/m1$c;->b:Landroidx/compose/ui/node/m1$c;

    .line 14
    sput-object v0, Landroidx/compose/ui/node/m1;->B2:Lkotlin/jvm/functions/Function1;

    .line 16
    new-instance v0, Landroidx/compose/ui/graphics/e5;

    .line 18
    invoke-direct {v0}, Landroidx/compose/ui/graphics/e5;-><init>()V

    .line 21
    sput-object v0, Landroidx/compose/ui/node/m1;->C2:Landroidx/compose/ui/graphics/e5;

    .line 23
    new-instance v0, Landroidx/compose/ui/node/e0;

    .line 25
    invoke-direct {v0}, Landroidx/compose/ui/node/e0;-><init>()V

    .line 28
    sput-object v0, Landroidx/compose/ui/node/m1;->D2:Landroidx/compose/ui/node/e0;

    .line 30
    const/4 v0, 0x1

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {v1, v0, v1}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Landroidx/compose/ui/node/m1;->E2:[F

    .line 38
    new-instance v0, Landroidx/compose/ui/node/m1$a;

    .line 40
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 43
    sput-object v0, Landroidx/compose/ui/node/m1;->F2:Landroidx/compose/ui/node/m1$f;

    .line 45
    new-instance v0, Landroidx/compose/ui/node/m1$b;

    .line 47
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 50
    sput-object v0, Landroidx/compose/ui/node/m1;->G2:Landroidx/compose/ui/node/m1$f;

    .line 52
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/l0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/u0;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->s:Landroidx/compose/ui/node/l0;

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->A:Landroidx/compose/ui/unit/e;

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->B:Landroidx/compose/ui/unit/x;

    .line 26
    const p1, 0x3f4ccccd    # 0.8f

    .line 29
    iput p1, p0, Landroidx/compose/ui/node/m1;->C:F

    .line 31
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 39
    move-result-wide v0

    .line 40
    iput-wide v0, p0, Landroidx/compose/ui/node/m1;->F:J

    .line 42
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->L:Landroidx/compose/ui/graphics/j5;

    .line 48
    new-instance p1, Landroidx/compose/ui/node/m1$i;

    .line 50
    invoke-direct {p1, p0}, Landroidx/compose/ui/node/m1$i;-><init>(Landroidx/compose/ui/node/m1;)V

    .line 53
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 55
    return-void
.end method

.method public static final synthetic C4(Landroidx/compose/ui/node/m1;J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 4
    return-void
.end method

.method private final E4(Landroidx/compose/ui/node/m1;Lo0/e;Z)V
    .locals 1

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/ui/node/m1;->E4(Landroidx/compose/ui/node/m1;Lo0/e;Z)V

    .line 11
    :cond_1
    invoke-direct {p0, p2, p3}, Landroidx/compose/ui/node/m1;->l5(Lo0/e;Z)V

    .line 14
    return-void
.end method

.method private final F4(Landroidx/compose/ui/node/m1;JZ)J
    .locals 2

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    return-wide p2

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 6
    if-eqz v0, :cond_2

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/compose/ui/node/m1;->F4(Landroidx/compose/ui/node/m1;JZ)J

    .line 18
    move-result-wide p1

    .line 19
    invoke-virtual {p0, p1, p2, p4}, Landroidx/compose/ui/node/m1;->h5(JZ)J

    .line 22
    move-result-wide p1

    .line 23
    return-wide p1

    .line 24
    :cond_2
    :goto_0
    invoke-virtual {p0, p2, p3, p4}, Landroidx/compose/ui/node/m1;->h5(JZ)J

    .line 27
    move-result-wide p1

    .line 28
    return-wide p1
.end method

.method private final F6(I)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-static {v0, p1}, Landroidx/compose/ui/node/k;->l(Landroidx/compose/ui/node/j;I)Z

    .line 15
    move-result p1

    .line 16
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_0

    .line 19
    return v0

    .line 20
    :cond_0
    return v1
.end method

.method private final G9(Landroidx/compose/ui/node/m1;[F)V
    .locals 10

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_2

    .line 8
    iget-object v1, v0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-interface {v1, p2}, Landroidx/compose/ui/node/y1;->a([F)V

    .line 15
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 18
    move-result-wide v1

    .line 19
    sget-object v3, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 27
    move-result-wide v3

    .line 28
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 34
    sget-object v4, Landroidx/compose/ui/node/m1;->E2:[F

    .line 36
    invoke-static {v4}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 39
    const/16 v3, 0x20

    .line 41
    shr-long v5, v1, v3

    .line 43
    long-to-int v3, v5

    .line 44
    int-to-float v5, v3

    .line 45
    const-wide v6, 0xffffffffL

    .line 50
    and-long/2addr v1, v6

    .line 51
    long-to-int v1, v1

    .line 52
    int-to-float v6, v1

    .line 53
    const/4 v9, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v8, 0x4

    .line 56
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/graphics/v3;->z([FFFFILjava/lang/Object;)V

    .line 59
    invoke-static {p2, v4}, Landroidx/compose/ui/graphics/v3;->w([F[F)V

    .line 62
    :cond_1
    iget-object v0, v0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 64
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    return-void
.end method

.method private final K6(Z)Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 8
    move-result-object v0

    .line 9
    if-ne v0, p0, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/node/k1;->l()Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 26
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 28
    if-eqz p1, :cond_2

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 43
    if-eqz p1, :cond_2

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_2
    const/4 p1, 0x0

    .line 51
    return-object p1
.end method

.method private final P6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V
    .locals 8

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p2

    .line 5
    move-wide v2, p3

    .line 6
    move-object v4, p5

    .line 7
    move v5, p6

    .line 8
    move v6, p7

    .line 9
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/node/m1;->e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 12
    return-void

    .line 13
    :cond_0
    move-object v2, p2

    .line 14
    move-wide v3, p3

    .line 15
    move-object v5, p5

    .line 16
    move v6, p6

    .line 17
    move v7, p7

    .line 18
    invoke-interface {v2, p1}, Landroidx/compose/ui/node/m1$f;->f(Landroidx/compose/ui/g0$d;)Z

    .line 21
    move-result p2

    .line 22
    const/4 p3, 0x2

    .line 23
    if-nez p2, :cond_1

    .line 25
    invoke-interface {v2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 28
    move-result p2

    .line 29
    invoke-static {p1, p2, p3}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 32
    move-result-object v1

    .line 33
    move-object v0, p0

    .line 34
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/node/m1;->P6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 37
    return-void

    .line 38
    :cond_1
    invoke-static {v5}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 41
    move-result p2

    .line 42
    invoke-static {v5}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 45
    move-result p4

    .line 46
    add-int/lit8 p4, p4, 0x1

    .line 48
    invoke-virtual {v5}, Landroidx/compose/ui/node/w;->size()I

    .line 51
    move-result p5

    .line 52
    invoke-static {v5, p4, p5}, Landroidx/compose/ui/node/w;->j(Landroidx/compose/ui/node/w;II)V

    .line 55
    invoke-static {v5}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 58
    move-result p4

    .line 59
    add-int/lit8 p4, p4, 0x1

    .line 61
    invoke-static {v5, p4}, Landroidx/compose/ui/node/w;->l(Landroidx/compose/ui/node/w;I)V

    .line 64
    invoke-static {v5}, Landroidx/compose/ui/node/w;->i(Landroidx/compose/ui/node/w;)Landroidx/collection/n2;

    .line 67
    move-result-object p4

    .line 68
    invoke-virtual {p4, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 71
    invoke-static {v5}, Landroidx/compose/ui/node/w;->c(Landroidx/compose/ui/node/w;)Landroidx/collection/f2;

    .line 74
    move-result-object p4

    .line 75
    const/high16 p5, -0x40800000    # -1.0f

    .line 77
    const/4 p6, 0x0

    .line 78
    invoke-static {p5, v7, p6}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 81
    move-result-wide p5

    .line 82
    invoke-virtual {p4, p5, p6}, Landroidx/collection/f2;->b0(J)Z

    .line 85
    invoke-interface {v2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 88
    move-result p4

    .line 89
    invoke-static {p1, p4, p3}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 92
    move-result-object v1

    .line 93
    move-object v0, p0

    .line 94
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/node/m1;->P6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 97
    invoke-static {v5, p2}, Landroidx/compose/ui/node/w;->l(Landroidx/compose/ui/node/w;I)V

    .line 100
    return-void
.end method

.method public static synthetic P9(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->J9(Lkotlin/jvm/functions/Function1;Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: updateLayerBlock"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method private final S9(Z)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto/16 :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 9
    if-eqz v0, :cond_6

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 13
    if-eqz v1, :cond_5

    .line 15
    sget-object v2, Landroidx/compose/ui/node/m1;->C2:Landroidx/compose/ui/graphics/e5;

    .line 17
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/e5;->G()V

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/e5;->L(Landroidx/compose/ui/unit/e;)V

    .line 31
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Landroidx/compose/ui/graphics/e5;->M(Landroidx/compose/ui/unit/x;)V

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 45
    move-result-wide v3

    .line 46
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 49
    move-result-wide v3

    .line 50
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/graphics/e5;->S(J)V

    .line 53
    invoke-direct {p0}, Landroidx/compose/ui/node/m1;->n6()Landroidx/compose/ui/node/b2;

    .line 56
    move-result-object v3

    .line 57
    sget-object v4, Landroidx/compose/ui/node/m1;->A2:Lkotlin/jvm/functions/Function1;

    .line 59
    new-instance v5, Landroidx/compose/ui/node/m1$l;

    .line 61
    invoke-direct {v5, v1, p0}, Landroidx/compose/ui/node/m1$l;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/node/m1;)V

    .line 64
    invoke-static {v3}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1, p0, v4, v5}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 71
    iget-object v1, p0, Landroidx/compose/ui/node/m1;->I:Landroidx/compose/ui/node/e0;

    .line 73
    if-nez v1, :cond_1

    .line 75
    new-instance v1, Landroidx/compose/ui/node/e0;

    .line 77
    invoke-direct {v1}, Landroidx/compose/ui/node/e0;-><init>()V

    .line 80
    iput-object v1, p0, Landroidx/compose/ui/node/m1;->I:Landroidx/compose/ui/node/e0;

    .line 82
    :cond_1
    sget-object v3, Landroidx/compose/ui/node/m1;->D2:Landroidx/compose/ui/node/e0;

    .line 84
    invoke-virtual {v3, v1}, Landroidx/compose/ui/node/e0;->b(Landroidx/compose/ui/node/e0;)V

    .line 87
    invoke-virtual {v1, v2}, Landroidx/compose/ui/node/e0;->a(Landroidx/compose/ui/graphics/j3;)V

    .line 90
    invoke-interface {v0, v2}, Landroidx/compose/ui/node/y1;->n(Landroidx/compose/ui/graphics/e5;)V

    .line 93
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->y:Z

    .line 95
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/e5;->d()Z

    .line 98
    move-result v4

    .line 99
    iput-boolean v4, p0, Landroidx/compose/ui/node/m1;->y:Z

    .line 101
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/e5;->getAlpha()F

    .line 104
    move-result v2

    .line 105
    iput v2, p0, Landroidx/compose/ui/node/m1;->C:F

    .line 107
    invoke-virtual {v3, v1}, Landroidx/compose/ui/node/e0;->c(Landroidx/compose/ui/node/e0;)Z

    .line 110
    move-result v1

    .line 111
    if-eqz p1, :cond_3

    .line 113
    if-eqz v1, :cond_2

    .line 115
    iget-boolean p1, p0, Landroidx/compose/ui/node/m1;->y:Z

    .line 117
    if-eq v0, p1, :cond_3

    .line 119
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 126
    move-result-object p1

    .line 127
    if-eqz p1, :cond_3

    .line 129
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 132
    move-result-object v0

    .line 133
    invoke-interface {p1, v0}, Landroidx/compose/ui/node/z1;->h0(Landroidx/compose/ui/node/l0;)V

    .line 136
    :cond_3
    if-nez v1, :cond_4

    .line 138
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1, p0}, Landroidx/compose/ui/node/l0;->H1(Landroidx/compose/ui/node/m1;)V

    .line 145
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->f0()I

    .line 148
    move-result v0

    .line 149
    if-lez v0, :cond_4

    .line 151
    invoke-static {p1}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 154
    move-result-object v0

    .line 155
    invoke-interface {v0, p1}, Landroidx/compose/ui/node/z1;->l(Landroidx/compose/ui/node/l0;)V

    .line 158
    :cond_4
    :goto_0
    return-void

    .line 159
    :cond_5
    const-string p1, "updateLayerParameters requires a non-null layerBlock"

    .line 161
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 164
    move-result-object p1

    .line 165
    throw p1

    .line 166
    :cond_6
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 168
    if-nez p1, :cond_7

    .line 170
    return-void

    .line 171
    :cond_7
    const-string p1, "null layer with a non-null layerBlock"

    .line 173
    invoke-static {p1}, Lu0/a;->i(Ljava/lang/String;)V

    .line 176
    return-void
.end method

.method static synthetic T9(Landroidx/compose/ui/node/m1;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p3, :cond_1

    .line 3
    const/4 p3, 0x1

    .line 4
    and-int/2addr p2, p3

    .line 5
    if-eqz p2, :cond_0

    .line 7
    move p1, p3

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;->S9(Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: updateLayerParameters"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static final synthetic X3(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/m1;->b5(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 4
    return-void
.end method

.method private final X6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V
    .locals 11

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p2

    .line 5
    move-wide v2, p3

    .line 6
    move-object/from16 v4, p5

    .line 8
    move/from16 v5, p6

    .line 10
    move/from16 v6, p7

    .line 12
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/node/m1;->e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p2, p1}, Landroidx/compose/ui/node/m1$f;->f(Landroidx/compose/ui/g0$d;)Z

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x2

    .line 21
    if-nez v0, :cond_1

    .line 23
    invoke-interface {p2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 26
    move-result v0

    .line 27
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 30
    move-result-object v1

    .line 31
    move-object v0, p0

    .line 32
    move-object v2, p2

    .line 33
    move-wide v3, p3

    .line 34
    move-object/from16 v5, p5

    .line 36
    move/from16 v6, p6

    .line 38
    move/from16 v7, p7

    .line 40
    move/from16 v8, p8

    .line 42
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/node/m1;->X6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V

    .line 45
    return-void

    .line 46
    :cond_1
    move-object/from16 v5, p5

    .line 48
    invoke-static {v5}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 51
    move-result v10

    .line 52
    invoke-static {v5}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 55
    move-result v0

    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 58
    invoke-virtual {v5}, Landroidx/compose/ui/node/w;->size()I

    .line 61
    move-result v2

    .line 62
    invoke-static {v5, v0, v2}, Landroidx/compose/ui/node/w;->j(Landroidx/compose/ui/node/w;II)V

    .line 65
    invoke-static {v5}, Landroidx/compose/ui/node/w;->e(Landroidx/compose/ui/node/w;)I

    .line 68
    move-result v0

    .line 69
    add-int/lit8 v0, v0, 0x1

    .line 71
    invoke-static {v5, v0}, Landroidx/compose/ui/node/w;->l(Landroidx/compose/ui/node/w;I)V

    .line 74
    invoke-static {v5}, Landroidx/compose/ui/node/w;->i(Landroidx/compose/ui/node/w;)Landroidx/collection/n2;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 81
    invoke-static {v5}, Landroidx/compose/ui/node/w;->c(Landroidx/compose/ui/node/w;)Landroidx/collection/f2;

    .line 84
    move-result-object v0

    .line 85
    const/4 v2, 0x0

    .line 86
    move/from16 v7, p7

    .line 88
    move/from16 v8, p8

    .line 90
    invoke-static {v8, v7, v2}, Landroidx/compose/ui/node/x;->c(FZZ)J

    .line 93
    move-result-wide v2

    .line 94
    invoke-virtual {v0, v2, v3}, Landroidx/collection/f2;->b0(J)Z

    .line 97
    invoke-interface {p2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 100
    move-result v0

    .line 101
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 104
    move-result-object v1

    .line 105
    const/4 v9, 0x1

    .line 106
    move-object v0, p0

    .line 107
    move-object v2, p2

    .line 108
    move-wide v3, p3

    .line 109
    move/from16 v6, p6

    .line 111
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/node/m1;->c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 114
    invoke-static {v5, v10}, Landroidx/compose/ui/node/w;->l(Landroidx/compose/ui/node/w;I)V

    .line 117
    return-void
.end method

.method public static final synthetic Z3(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/graphics/z1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/m1;->Y:Landroidx/compose/ui/graphics/z1;

    .line 3
    return-object p0
.end method

.method public static final synthetic a4(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/graphics/layer/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/m1;->X:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic b4()Landroidx/compose/ui/graphics/e5;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/m1;->C2:Landroidx/compose/ui/graphics/e5;

    .line 3
    return-object v0
.end method

.method private final b5(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m1;->I6(I)Landroidx/compose/ui/g0$d;

    .line 5
    move-result-object v6

    .line 6
    if-nez v6, :cond_0

    .line 8
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->j8(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->u0()Landroidx/compose/ui/node/n0;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 23
    move-result-wide v2

    .line 24
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 27
    move-result-wide v3

    .line 28
    move-object v5, p0

    .line 29
    move-object v2, p1

    .line 30
    move-object v7, p2

    .line 31
    invoke-virtual/range {v1 .. v7}, Landroidx/compose/ui/node/n0;->w(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/graphics/layer/c;)V

    .line 34
    return-void
.end method

.method private final c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V
    .locals 11

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p2

    .line 5
    move-wide v2, p3

    .line 6
    move-object/from16 v4, p5

    .line 8
    move/from16 v5, p6

    .line 10
    move/from16 v6, p7

    .line 12
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/node/m1;->e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p2, p1}, Landroidx/compose/ui/node/m1$f;->f(Landroidx/compose/ui/g0$d;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-interface {p2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 25
    move-result v0

    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-static {p1, v0, v2}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 30
    move-result-object p1

    .line 31
    move-object v0, p0

    .line 32
    move-object v1, p1

    .line 33
    move-object v2, p2

    .line 34
    move-wide v3, p3

    .line 35
    move-object/from16 v5, p5

    .line 37
    move/from16 v6, p6

    .line 39
    move/from16 v7, p7

    .line 41
    move/from16 v8, p8

    .line 43
    move/from16 v9, p9

    .line 45
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/node/m1;->c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 48
    return-void

    .line 49
    :cond_1
    move/from16 v6, p6

    .line 51
    invoke-direct {p0, p1, p3, p4, v6}, Landroidx/compose/ui/node/m1;->h7(Landroidx/compose/ui/g0$d;JI)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 57
    new-instance v0, Landroidx/compose/ui/node/m1$j;

    .line 59
    move-object v1, p0

    .line 60
    move-object v2, p1

    .line 61
    move-object v3, p2

    .line 62
    move-wide v4, p3

    .line 63
    move/from16 v8, p7

    .line 65
    move/from16 v9, p8

    .line 67
    move/from16 v10, p9

    .line 69
    move v7, v6

    .line 70
    move-object/from16 v6, p5

    .line 72
    invoke-direct/range {v0 .. v10}, Landroidx/compose/ui/node/m1$j;-><init>(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 75
    move v7, v8

    .line 76
    invoke-virtual {v6, p1, v7, v0}, Landroidx/compose/ui/node/w;->E(Landroidx/compose/ui/g0$d;ZLkotlin/jvm/functions/Function0;)V

    .line 79
    return-void

    .line 80
    :cond_2
    move-object/from16 v6, p5

    .line 82
    move/from16 v7, p7

    .line 84
    if-eqz p9, :cond_3

    .line 86
    invoke-direct/range {p0 .. p8}, Landroidx/compose/ui/node/m1;->X6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V

    .line 89
    return-void

    .line 90
    :cond_3
    invoke-direct/range {p0 .. p8}, Landroidx/compose/ui/node/m1;->m9(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V

    .line 93
    return-void
.end method

.method public static final synthetic e4()Lkotlin/jvm/functions/Function1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/m1;->B2:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method private final h7(Landroidx/compose/ui/g0$d;JI)Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->c()I

    .line 13
    move-result v2

    .line 14
    if-ne p4, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->a()I

    .line 23
    move-result v1

    .line 24
    if-ne p4, v1, :cond_a

    .line 26
    :goto_0
    const/4 p4, 0x0

    .line 27
    move-object v1, p4

    .line 28
    :goto_1
    if-eqz p1, :cond_a

    .line 30
    instance-of v2, p1, Landroidx/compose/ui/node/f2;

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    check-cast p1, Landroidx/compose/ui/node/f2;

    .line 37
    invoke-interface {p1}, Landroidx/compose/ui/node/f2;->u3()J

    .line 40
    move-result-wide v1

    .line 41
    const/16 p1, 0x20

    .line 43
    shr-long v4, p2, p1

    .line 45
    long-to-int p1, v4

    .line 46
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    move-result p4

    .line 50
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 53
    move-result-object v4

    .line 54
    invoke-static {v1, v2, v4}, Landroidx/compose/ui/node/p2;->c(JLandroidx/compose/ui/unit/x;)I

    .line 57
    move-result v4

    .line 58
    neg-int v4, v4

    .line 59
    int-to-float v4, v4

    .line 60
    cmpl-float p4, p4, v4

    .line 62
    if-ltz p4, :cond_2

    .line 64
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    move-result p1

    .line 68
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 71
    move-result p4

    .line 72
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 75
    move-result-object v4

    .line 76
    invoke-static {v1, v2, v4}, Landroidx/compose/ui/node/p2;->d(JLandroidx/compose/ui/unit/x;)I

    .line 79
    move-result v4

    .line 80
    add-int/2addr v4, p4

    .line 81
    int-to-float p4, v4

    .line 82
    cmpg-float p1, p1, p4

    .line 84
    if-gez p1, :cond_2

    .line 86
    const-wide v4, 0xffffffffL

    .line 91
    and-long p1, p2, v4

    .line 93
    long-to-int p1, p1

    .line 94
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 97
    move-result p2

    .line 98
    invoke-static {v1, v2}, Landroidx/compose/ui/node/p2;->k(J)I

    .line 101
    move-result p3

    .line 102
    neg-int p3, p3

    .line 103
    int-to-float p3, p3

    .line 104
    cmpl-float p2, p2, p3

    .line 106
    if-ltz p2, :cond_2

    .line 108
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 111
    move-result p1

    .line 112
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 115
    move-result p2

    .line 116
    invoke-static {v1, v2}, Landroidx/compose/ui/node/p2;->h(J)I

    .line 119
    move-result p3

    .line 120
    add-int/2addr p3, p2

    .line 121
    int-to-float p2, p3

    .line 122
    cmpg-float p1, p1, p2

    .line 124
    if-gez p1, :cond_2

    .line 126
    return v3

    .line 127
    :cond_2
    return v0

    .line 128
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 131
    move-result v2

    .line 132
    const/16 v4, 0x10

    .line 134
    and-int/2addr v2, v4

    .line 135
    if-eqz v2, :cond_9

    .line 137
    instance-of v2, p1, Landroidx/compose/ui/node/m;

    .line 139
    if-eqz v2, :cond_9

    .line 141
    move-object v2, p1

    .line 142
    check-cast v2, Landroidx/compose/ui/node/m;

    .line 144
    invoke-virtual {v2}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 147
    move-result-object v2

    .line 148
    move v5, v0

    .line 149
    :goto_2
    if-eqz v2, :cond_8

    .line 151
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 154
    move-result v6

    .line 155
    and-int/2addr v6, v4

    .line 156
    if-eqz v6, :cond_7

    .line 158
    add-int/lit8 v5, v5, 0x1

    .line 160
    if-ne v5, v3, :cond_4

    .line 162
    move-object p1, v2

    .line 163
    goto :goto_3

    .line 164
    :cond_4
    if-nez v1, :cond_5

    .line 166
    new-instance v1, Landroidx/compose/runtime/collection/d;

    .line 168
    new-array v6, v4, [Landroidx/compose/ui/g0$d;

    .line 170
    invoke-direct {v1, v6, v0}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 173
    :cond_5
    if-eqz p1, :cond_6

    .line 175
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 178
    move-object p1, p4

    .line 179
    :cond_6
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 182
    :cond_7
    :goto_3
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 185
    move-result-object v2

    .line 186
    goto :goto_2

    .line 187
    :cond_8
    if-ne v5, v3, :cond_9

    .line 189
    goto/16 :goto_1

    .line 191
    :cond_9
    invoke-static {v1}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 194
    move-result-object p1

    .line 195
    goto/16 :goto_1

    .line 197
    :cond_a
    return v0
.end method

.method public static synthetic k5(Landroidx/compose/ui/node/m1;JZILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p3, 0x1

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/node/m1;->h5(JZ)J

    .line 11
    move-result-wide p0

    .line 12
    return-wide p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static final synthetic l4()Landroidx/compose/ui/node/m1$f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/m1;->F2:Landroidx/compose/ui/node/m1$f;

    .line 3
    return-object v0
.end method

.method private final l5(Lo0/e;Z)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-virtual {p1}, Lo0/e;->k()F

    .line 12
    move-result v1

    .line 13
    int-to-float v0, v0

    .line 14
    sub-float/2addr v1, v0

    .line 15
    invoke-virtual {p1, v1}, Lo0/e;->D(F)V

    .line 18
    invoke-virtual {p1}, Lo0/e;->n()F

    .line 21
    move-result v1

    .line 22
    sub-float/2addr v1, v0

    .line 23
    invoke-virtual {p1, v1}, Lo0/e;->E(F)V

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 29
    move-result-wide v0

    .line 30
    const-wide v3, 0xffffffffL

    .line 35
    and-long/2addr v0, v3

    .line 36
    long-to-int v0, v0

    .line 37
    invoke-virtual {p1}, Lo0/e;->p()F

    .line 40
    move-result v1

    .line 41
    int-to-float v0, v0

    .line 42
    sub-float/2addr v1, v0

    .line 43
    invoke-virtual {p1, v1}, Lo0/e;->F(F)V

    .line 46
    invoke-virtual {p1}, Lo0/e;->c()F

    .line 49
    move-result v1

    .line 50
    sub-float/2addr v1, v0

    .line 51
    invoke-virtual {p1, v1}, Lo0/e;->C(F)V

    .line 54
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 56
    if-eqz v0, :cond_0

    .line 58
    const/4 v1, 0x1

    .line 59
    invoke-interface {v0, p1, v1}, Landroidx/compose/ui/node/y1;->h(Lo0/e;Z)V

    .line 62
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->y:Z

    .line 64
    if-eqz v0, :cond_0

    .line 66
    if-eqz p2, :cond_0

    .line 68
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 71
    move-result-wide v0

    .line 72
    shr-long/2addr v0, v2

    .line 73
    long-to-int p2, v0

    .line 74
    int-to-float p2, p2

    .line 75
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 78
    move-result-wide v0

    .line 79
    and-long/2addr v0, v3

    .line 80
    long-to-int v0, v0

    .line 81
    int-to-float v0, v0

    .line 82
    const/4 v1, 0x0

    .line 83
    invoke-virtual {p1, v1, v1, p2, v0}, Lo0/e;->v(FFFF)V

    .line 86
    :cond_0
    return-void
.end method

.method private final m5()Lkotlin/jvm/functions/Function2;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/graphics/z1;",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Z:Lkotlin/jvm/functions/Function2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/m1$h;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/ui/node/m1$h;-><init>(Landroidx/compose/ui/node/m1;)V

    .line 10
    new-instance v1, Landroidx/compose/ui/node/m1$g;

    .line 12
    invoke-direct {v1, p0, v0}, Landroidx/compose/ui/node/m1$g;-><init>(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function0;)V

    .line 15
    iput-object v1, p0, Landroidx/compose/ui/node/m1;->Z:Lkotlin/jvm/functions/Function2;

    .line 17
    return-object v1

    .line 18
    :cond_0
    return-object v0
.end method

.method private final m9(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V
    .locals 10

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p2

    .line 5
    move-wide v2, p3

    .line 6
    move-object v4, p5

    .line 7
    move/from16 v5, p6

    .line 9
    move/from16 v6, p7

    .line 11
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/node/m1;->e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p2, p1}, Landroidx/compose/ui/node/m1$f;->f(Landroidx/compose/ui/g0$d;)Z

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-interface {p2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 25
    move-result v0

    .line 26
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 29
    move-result-object v1

    .line 30
    move-object v0, p0

    .line 31
    move-object v2, p2

    .line 32
    move-wide v3, p3

    .line 33
    move-object v5, p5

    .line 34
    move/from16 v6, p6

    .line 36
    move/from16 v7, p7

    .line 38
    move/from16 v8, p8

    .line 40
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/node/m1;->m9(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V

    .line 43
    return-void

    .line 44
    :cond_1
    invoke-interface {p2, p1}, Landroidx/compose/ui/node/m1$f;->b(Landroidx/compose/ui/g0$d;)Z

    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 50
    new-instance v0, Landroidx/compose/ui/node/m1$k;

    .line 52
    move-object v1, p0

    .line 53
    move-object v2, p1

    .line 54
    move-object v3, p2

    .line 55
    move-wide v4, p3

    .line 56
    move-object v6, p5

    .line 57
    move/from16 v7, p6

    .line 59
    move/from16 v8, p7

    .line 61
    move/from16 v9, p8

    .line 63
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/node/m1$k;-><init>(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V

    .line 66
    move v7, v8

    .line 67
    move v8, v9

    .line 68
    invoke-virtual {p5, p1, v8, v7, v0}, Landroidx/compose/ui/node/w;->c0(Landroidx/compose/ui/g0$d;FZLkotlin/jvm/functions/Function0;)V

    .line 71
    return-void

    .line 72
    :cond_2
    move/from16 v7, p7

    .line 74
    move/from16 v8, p8

    .line 76
    invoke-interface {p2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 79
    move-result v0

    .line 80
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 83
    move-result-object v1

    .line 84
    const/4 v9, 0x0

    .line 85
    move-object v0, p0

    .line 86
    move-object v2, p2

    .line 87
    move-wide v3, p3

    .line 88
    move-object v5, p5

    .line 89
    move/from16 v6, p6

    .line 91
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/node/m1;->c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 94
    return-void
.end method

.method public static final synthetic n4()Landroidx/compose/ui/node/m1$f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/node/m1;->G2:Landroidx/compose/ui/node/m1$f;

    .line 3
    return-object v0
.end method

.method private final n6()Landroidx/compose/ui/node/b2;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method private final n7(J)J
    .locals 5

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p1, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    cmpg-float v3, v1, v2

    .line 13
    if-gez v3, :cond_0

    .line 15
    neg-float v1, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 20
    move-result v3

    .line 21
    int-to-float v3, v3

    .line 22
    sub-float/2addr v1, v3

    .line 23
    :goto_0
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 26
    move-result v1

    .line 27
    const-wide v3, 0xffffffffL

    .line 32
    and-long/2addr p1, v3

    .line 33
    long-to-int p1, p1

    .line 34
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    move-result p1

    .line 38
    cmpg-float p2, p1, v2

    .line 40
    if-gez p2, :cond_1

    .line 42
    neg-float p1, p1

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 47
    move-result p2

    .line 48
    int-to-float p2, p2

    .line 49
    sub-float/2addr p1, p2

    .line 50
    :goto_1
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 53
    move-result p1

    .line 54
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 57
    move-result p2

    .line 58
    int-to-long v1, p2

    .line 59
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 62
    move-result p1

    .line 63
    int-to-long p1, p1

    .line 64
    shl-long v0, v1, v0

    .line 66
    and-long/2addr p1, v3

    .line 67
    or-long/2addr p1, v0

    .line 68
    return-wide p1
.end method

.method public static final synthetic p4(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/b2;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m1;->n6()Landroidx/compose/ui/node/b2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q4(Landroidx/compose/ui/node/m1;Z)Landroidx/compose/ui/g0$d;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final q8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/layer/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz p5, :cond_2

    .line 6
    if-nez p4, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p4, "both ways to create layers shouldn\'t be used together"

    .line 11
    invoke-static {p4}, Lu0/a;->g(Ljava/lang/String;)V

    .line 14
    :goto_0
    iget-object p4, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 16
    if-eq p4, p5, :cond_1

    .line 18
    iput-object v2, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 20
    invoke-static {p0, v2, v1, v0, v2}, Landroidx/compose/ui/node/m1;->P9(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V

    .line 23
    iput-object p5, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 25
    :cond_1
    iget-object p4, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 27
    if-nez p4, :cond_4

    .line 29
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 32
    move-result-object p4

    .line 33
    invoke-static {p4}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 36
    move-result-object p4

    .line 37
    invoke-direct {p0}, Landroidx/compose/ui/node/m1;->m5()Lkotlin/jvm/functions/Function2;

    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 43
    invoke-interface {p4, v0, v1, p5}, Landroidx/compose/ui/node/z1;->I(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;)Landroidx/compose/ui/node/y1;

    .line 46
    move-result-object p4

    .line 47
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 50
    move-result-wide v0

    .line 51
    invoke-interface {p4, v0, v1}, Landroidx/compose/ui/node/y1;->k(J)V

    .line 54
    invoke-interface {p4, p1, p2}, Landroidx/compose/ui/node/y1;->q(J)V

    .line 57
    iput-object p4, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 59
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 62
    move-result-object p4

    .line 63
    const/4 p5, 0x1

    .line 64
    invoke-virtual {p4, p5}, Landroidx/compose/ui/node/l0;->j2(Z)V

    .line 67
    iget-object p4, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 69
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iget-object p5, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 75
    if-eqz p5, :cond_3

    .line 77
    iput-object v2, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 79
    invoke-static {p0, v2, v1, v0, v2}, Landroidx/compose/ui/node/m1;->P9(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V

    .line 82
    :cond_3
    invoke-static {p0, p4, v1, v0, v2}, Landroidx/compose/ui/node/m1;->P9(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V

    .line 85
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 88
    move-result-wide p4

    .line 89
    invoke-static {p4, p5, p1, p2}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 92
    move-result p4

    .line 93
    if-nez p4, :cond_7

    .line 95
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 98
    move-result-object p4

    .line 99
    invoke-static {p4}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 102
    move-result-object p4

    .line 103
    sget-object p5, Landroidx/compose/ui/t;->b:Landroidx/compose/ui/t$a;

    .line 105
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    invoke-static {}, Landroidx/compose/ui/t;->b()F

    .line 111
    move-result p5

    .line 112
    invoke-interface {p4, p5}, Landroidx/compose/ui/node/z1;->B0(F)V

    .line 115
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->a9(J)V

    .line 118
    iget-object p4, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 120
    if-eqz p4, :cond_5

    .line 122
    invoke-interface {p4, p1, p2}, Landroidx/compose/ui/node/y1;->q(J)V

    .line 125
    goto :goto_2

    .line 126
    :cond_5
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 128
    if-eqz p1, :cond_6

    .line 130
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->f7()V

    .line 133
    :cond_6
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1, p0}, Landroidx/compose/ui/node/l0;->H1(Landroidx/compose/ui/node/m1;)V

    .line 140
    invoke-virtual {p0, p0}, Landroidx/compose/ui/node/u0;->g3(Landroidx/compose/ui/node/m1;)V

    .line 143
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 150
    move-result-object p1

    .line 151
    if-eqz p1, :cond_7

    .line 153
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 156
    move-result-object p2

    .line 157
    invoke-interface {p1, p2}, Landroidx/compose/ui/node/z1;->h0(Landroidx/compose/ui/node/l0;)V

    .line 160
    :cond_7
    iput p3, p0, Landroidx/compose/ui/node/m1;->G:F

    .line 162
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 169
    move-result-object p1

    .line 170
    if-ne p0, p1, :cond_8

    .line 172
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 175
    move-result-object p1

    .line 176
    invoke-static {p1}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 179
    move-result-object p1

    .line 180
    invoke-interface {p1}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 187
    move-result-object p2

    .line 188
    invoke-virtual {p1, p2}, Landroidx/compose/ui/spatial/j;->r(Landroidx/compose/ui/node/l0;)V

    .line 191
    :cond_8
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->n3()Z

    .line 194
    move-result p1

    .line 195
    if-nez p1, :cond_9

    .line 197
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z2()Landroidx/compose/ui/layout/g1;

    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/u0;->g2(Landroidx/compose/ui/layout/g1;)V

    .line 204
    :cond_9
    return-void
.end method

.method private final q9(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/layout/z0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/ui/layout/z0;

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z0;->a()Landroidx/compose/ui/node/m1;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    return-object v0

    .line 20
    :cond_2
    :goto_1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"

    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    check-cast p1, Landroidx/compose/ui/node/m1;

    .line 27
    return-object p1
.end method

.method public static final synthetic r4(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Landroidx/compose/ui/node/m1;->c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 4
    return-void
.end method

.method public static final synthetic s4(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/graphics/z1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->Y:Landroidx/compose/ui/graphics/z1;

    .line 3
    return-void
.end method

.method public static synthetic t9(Landroidx/compose/ui/node/m1;JZILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p3, 0x1

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/node/m1;->s9(JZ)J

    .line 11
    move-result-wide p0

    .line 12
    return-wide p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static final synthetic v4(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->X:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    return-void
.end method

.method public static synthetic w8(Landroidx/compose/ui/node/m1;Lo0/e;ZZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/node/m1;->v8(Lo0/e;ZZ)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: rectInParent"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method private final x9(Landroidx/compose/ui/node/m1;[F)V
    .locals 6

    .prologue
    .line 1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 9
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/node/m1;->x9(Landroidx/compose/ui/node/m1;[F)V

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 18
    move-result-wide v0

    .line 19
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 27
    move-result-wide v2

    .line 28
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 34
    sget-object v0, Landroidx/compose/ui/node/m1;->E2:[F

    .line 36
    invoke-static {v0}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 42
    move-result-wide v1

    .line 43
    const/16 p1, 0x20

    .line 45
    shr-long/2addr v1, p1

    .line 46
    long-to-int p1, v1

    .line 47
    int-to-float p1, p1

    .line 48
    neg-float v1, p1

    .line 49
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 52
    move-result-wide v2

    .line 53
    const-wide v4, 0xffffffffL

    .line 58
    and-long/2addr v2, v4

    .line 59
    long-to-int p1, v2

    .line 60
    int-to-float p1, p1

    .line 61
    neg-float v2, p1

    .line 62
    const/4 v5, 0x0

    .line 63
    const/4 v3, 0x0

    .line 64
    const/4 v4, 0x4

    .line 65
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/v3;->z([FFFFILjava/lang/Object;)V

    .line 68
    invoke-static {p2, v0}, Landroidx/compose/ui/graphics/v3;->w([F[F)V

    .line 71
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 73
    if-eqz p1, :cond_1

    .line 75
    invoke-interface {p1, p2}, Landroidx/compose/ui/node/y1;->p([F)V

    .line 78
    :cond_1
    return-void
.end method

.method public static final synthetic y4(Landroidx/compose/ui/node/m1;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/m1;->p1:Z

    .line 3
    return-void
.end method


# virtual methods
.method public A2()Landroidx/compose/ui/node/u0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 3
    return-object v0
.end method

.method public final A6()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/m1;->G:F

    .line 3
    return v0
.end method

.method protected B1(JFLandroidx/compose/ui/graphics/layer/c;)V
    .locals 11
    .param p4    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->t:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/node/v0;->L2()J

    .line 15
    move-result-wide v1

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move v3, p3

    .line 19
    move-object v5, p4

    .line 20
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/m1;->q8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 23
    return-void

    .line 24
    :cond_0
    move v3, p3

    .line 25
    move-object v5, p4

    .line 26
    const/4 v9, 0x0

    .line 27
    move-wide v6, p1

    .line 28
    move v8, v3

    .line 29
    move-object v10, v5

    .line 30
    move-object v5, p0

    .line 31
    invoke-direct/range {v5 .. v10}, Landroidx/compose/ui/node/m1;->q8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 34
    return-void
.end method

.method public final B8(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/m1;->u:Z

    .line 3
    return-void
.end method

.method public C0(J)J
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1, p1, p2}, Landroidx/compose/ui/node/z1;->M(J)J

    .line 27
    move-result-wide p1

    .line 28
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 31
    move-result-wide v1

    .line 32
    invoke-static {p1, p2, v1, v2}, Lo0/g;->v(JJ)J

    .line 35
    move-result-wide p1

    .line 36
    invoke-virtual {p0, v0, p1, p2}, Landroidx/compose/ui/node/m1;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 39
    move-result-wide p1

    .line 40
    return-wide p1
.end method

.method protected C1(JFLkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v1, p0, Landroidx/compose/ui/node/m1;->t:Z

    .line 3
    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {v1}, Landroidx/compose/ui/node/v0;->L2()J

    .line 15
    move-result-wide v1

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move v3, p3

    .line 19
    move-object v4, p4

    .line 20
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/m1;->q8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v5, 0x0

    .line 25
    move-object v0, p0

    .line 26
    move-wide v1, p1

    .line 27
    move v3, p3

    .line 28
    move-object v4, p4

    .line 29
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/m1;->q8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 32
    return-void
.end method

.method public C3()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 8
    move-result-wide v1

    .line 9
    iget v3, p0, Landroidx/compose/ui/node/m1;->G:F

    .line 11
    invoke-virtual {p0, v1, v2, v3, v0}, Landroidx/compose/ui/node/m1;->B1(JFLandroidx/compose/ui/graphics/layer/c;)V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 18
    move-result-wide v0

    .line 19
    iget v2, p0, Landroidx/compose/ui/node/m1;->G:F

    .line 21
    iget-object v3, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 23
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/compose/ui/node/m1;->C1(JFLkotlin/jvm/functions/Function1;)V

    .line 26
    return-void
.end method

.method public C5()Landroidx/compose/ui/node/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->s:Landroidx/compose/ui/node/l0;

    .line 3
    return-object v0
.end method

.method public E0(Landroidx/compose/ui/layout/j0;[F)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;->q9(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->p7()V

    .line 8
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m1;->g5(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p2}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 15
    invoke-direct {p1, v0, p2}, Landroidx/compose/ui/node/m1;->G9(Landroidx/compose/ui/node/m1;[F)V

    .line 18
    invoke-direct {p0, v0, p2}, Landroidx/compose/ui/node/m1;->x9(Landroidx/compose/ui/node/m1;[F)V

    .line 21
    return-void
.end method

.method public E3()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->x:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public G(J)J
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->j0(J)J

    .line 15
    move-result-wide p1

    .line 16
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/input/pointer/u0;->G(J)J

    .line 27
    move-result-wide p1

    .line 28
    return-wide p1
.end method

.method protected final G4(Lo0/e;J)J
    .locals 9
    .param p1    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lo0/e;->k()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lo0/e;->p()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lo0/e;->n()F

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    cmpg-float v2, v2, v3

    .line 16
    if-ltz v2, :cond_5

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 21
    move-result-wide v4

    .line 22
    const/16 v2, 0x20

    .line 24
    shr-long/2addr v4, v2

    .line 25
    long-to-int v4, v4

    .line 26
    int-to-float v4, v4

    .line 27
    cmpl-float v4, v0, v4

    .line 29
    if-gtz v4, :cond_5

    .line 31
    invoke-virtual {p1}, Lo0/e;->c()F

    .line 34
    move-result v4

    .line 35
    cmpg-float v4, v4, v3

    .line 37
    if-ltz v4, :cond_5

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 42
    move-result-wide v4

    .line 43
    const-wide v6, 0xffffffffL

    .line 48
    and-long/2addr v4, v6

    .line 49
    long-to-int v4, v4

    .line 50
    int-to-float v4, v4

    .line 51
    cmpl-float v4, v1, v4

    .line 53
    if-lez v4, :cond_0

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    shr-long v4, p2, v2

    .line 58
    long-to-int v4, v4

    .line 59
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    move-result v4

    .line 63
    and-long/2addr p2, v6

    .line 64
    long-to-int p2, p2

    .line 65
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 68
    move-result p2

    .line 69
    invoke-virtual {p1}, Lo0/e;->n()F

    .line 72
    move-result p3

    .line 73
    invoke-virtual {p1}, Lo0/e;->k()F

    .line 76
    move-result v5

    .line 77
    sub-float/2addr p3, v5

    .line 78
    sub-float p3, v4, p3

    .line 80
    const/high16 v5, 0x40000000    # 2.0f

    .line 82
    div-float/2addr p3, v5

    .line 83
    cmpl-float v8, p3, v3

    .line 85
    if-lez v8, :cond_1

    .line 87
    sub-float/2addr v0, p3

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    neg-float p3, v4

    .line 90
    div-float/2addr p3, v5

    .line 91
    cmpg-float v4, v0, p3

    .line 93
    if-gez v4, :cond_2

    .line 95
    move v0, p3

    .line 96
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lo0/e;->c()F

    .line 99
    move-result p3

    .line 100
    invoke-virtual {p1}, Lo0/e;->p()F

    .line 103
    move-result p1

    .line 104
    sub-float/2addr p3, p1

    .line 105
    sub-float p1, p2, p3

    .line 107
    div-float/2addr p1, v5

    .line 108
    cmpl-float p3, p1, v3

    .line 110
    if-lez p3, :cond_3

    .line 112
    sub-float/2addr v1, p1

    .line 113
    goto :goto_1

    .line 114
    :cond_3
    neg-float p1, p2

    .line 115
    div-float/2addr p1, v5

    .line 116
    cmpg-float p2, v1, p1

    .line 118
    if-gez p2, :cond_4

    .line 120
    move v1, p1

    .line 121
    :cond_4
    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 124
    move-result p1

    .line 125
    int-to-long p1, p1

    .line 126
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 129
    move-result p3

    .line 130
    int-to-long v0, p3

    .line 131
    shl-long/2addr p1, v2

    .line 132
    and-long/2addr v0, v6

    .line 133
    or-long/2addr p1, v0

    .line 134
    return-wide p1

    .line 135
    :cond_5
    :goto_2
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 137
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    invoke-static {}, Lo0/g;->c()J

    .line 143
    move-result-wide p1

    .line 144
    return-wide p1
.end method

.method public final G8(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/m1;->t:Z

    .line 3
    return-void
.end method

.method public final H5()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->p1:Z

    .line 3
    return v0
.end method

.method public final H8(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/m1;->M:Z

    .line 3
    return-void
.end method

.method public final I5()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->v1()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final I6(I)Landroidx/compose/ui/g0$d;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 8
    move-result-object v1

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    :goto_0
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object v0

    .line 23
    :goto_1
    if-eqz v0, :cond_3

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 28
    move-result v2

    .line 29
    and-int/2addr v2, p1

    .line 30
    if-eqz v2, :cond_3

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 35
    move-result v2

    .line 36
    and-int/2addr v2, p1

    .line 37
    if-eqz v2, :cond_2

    .line 39
    return-object v0

    .line 40
    :cond_2
    if-eq v0, v1, :cond_3

    .line 42
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 45
    move-result-object v0

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method

.method protected final J4(J)J
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p1, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 13
    move-result v2

    .line 14
    int-to-float v2, v2

    .line 15
    sub-float/2addr v1, v2

    .line 16
    const-wide v2, 0xffffffffL

    .line 21
    and-long/2addr p1, v2

    .line 22
    long-to-int p1, p1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 30
    move-result p2

    .line 31
    int-to-float p2, p2

    .line 32
    sub-float/2addr p1, p2

    .line 33
    const/high16 p2, 0x40000000    # 2.0f

    .line 35
    div-float/2addr v1, p2

    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-static {v4, v1}, Ljava/lang/Math;->max(FF)F

    .line 40
    move-result v1

    .line 41
    div-float/2addr p1, p2

    .line 42
    invoke-static {v4, p1}, Ljava/lang/Math;->max(FF)F

    .line 45
    move-result p1

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result p2

    .line 50
    int-to-long v4, p2

    .line 51
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 54
    move-result p1

    .line 55
    int-to-long p1, p1

    .line 56
    shl-long v0, v4, v0

    .line 58
    and-long/2addr p1, v2

    .line 59
    or-long/2addr p1, v0

    .line 60
    return-wide p1
.end method

.method protected J7(II)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    const/16 v3, 0x20

    .line 10
    if-eqz v0, :cond_0

    .line 12
    int-to-long v4, p1

    .line 13
    shl-long/2addr v4, v3

    .line 14
    int-to-long v6, p2

    .line 15
    and-long/2addr v6, v1

    .line 16
    or-long/2addr v4, v6

    .line 17
    invoke-interface {v0, v4, v5}, Landroidx/compose/ui/node/y1;->k(J)V

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 33
    if-eqz v0, :cond_1

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->f7()V

    .line 38
    :cond_1
    :goto_0
    int-to-long v4, p1

    .line 39
    shl-long v3, v4, v3

    .line 41
    int-to-long p1, p2

    .line 42
    and-long/2addr p1, v1

    .line 43
    or-long/2addr p1, v3

    .line 44
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->H1(J)V

    .line 47
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 49
    const/4 p2, 0x0

    .line 50
    if-eqz p1, :cond_2

    .line 52
    invoke-direct {p0, p2}, Landroidx/compose/ui/node/m1;->S9(Z)V

    .line 55
    :cond_2
    const/4 p1, 0x4

    .line 56
    invoke-static {p1}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 63
    move-result-object v1

    .line 64
    if-eqz v0, :cond_3

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 70
    move-result-object v1

    .line 71
    if-nez v1, :cond_4

    .line 73
    goto/16 :goto_7

    .line 75
    :cond_4
    :goto_1
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 78
    move-result-object v0

    .line 79
    :goto_2
    if-eqz v0, :cond_d

    .line 81
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 84
    move-result v2

    .line 85
    and-int/2addr v2, p1

    .line 86
    if-eqz v2, :cond_d

    .line 88
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 91
    move-result v2

    .line 92
    and-int/2addr v2, p1

    .line 93
    if-eqz v2, :cond_c

    .line 95
    const/4 v2, 0x0

    .line 96
    move-object v3, v0

    .line 97
    move-object v4, v2

    .line 98
    :goto_3
    if-eqz v3, :cond_c

    .line 100
    instance-of v5, v3, Landroidx/compose/ui/node/t;

    .line 102
    if-eqz v5, :cond_5

    .line 104
    check-cast v3, Landroidx/compose/ui/node/t;

    .line 106
    invoke-interface {v3}, Landroidx/compose/ui/node/t;->C4()V

    .line 109
    goto :goto_6

    .line 110
    :cond_5
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 113
    move-result v5

    .line 114
    and-int/2addr v5, p1

    .line 115
    if-eqz v5, :cond_b

    .line 117
    instance-of v5, v3, Landroidx/compose/ui/node/m;

    .line 119
    if-eqz v5, :cond_b

    .line 121
    move-object v5, v3

    .line 122
    check-cast v5, Landroidx/compose/ui/node/m;

    .line 124
    invoke-virtual {v5}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 127
    move-result-object v5

    .line 128
    move v6, p2

    .line 129
    :goto_4
    const/4 v7, 0x1

    .line 130
    if-eqz v5, :cond_a

    .line 132
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 135
    move-result v8

    .line 136
    and-int/2addr v8, p1

    .line 137
    if-eqz v8, :cond_9

    .line 139
    add-int/lit8 v6, v6, 0x1

    .line 141
    if-ne v6, v7, :cond_6

    .line 143
    move-object v3, v5

    .line 144
    goto :goto_5

    .line 145
    :cond_6
    if-nez v4, :cond_7

    .line 147
    new-instance v4, Landroidx/compose/runtime/collection/d;

    .line 149
    const/16 v7, 0x10

    .line 151
    new-array v7, v7, [Landroidx/compose/ui/g0$d;

    .line 153
    invoke-direct {v4, v7, p2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 156
    :cond_7
    if-eqz v3, :cond_8

    .line 158
    invoke-virtual {v4, v3}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 161
    move-object v3, v2

    .line 162
    :cond_8
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 165
    :cond_9
    :goto_5
    invoke-virtual {v5}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 168
    move-result-object v5

    .line 169
    goto :goto_4

    .line 170
    :cond_a
    if-ne v6, v7, :cond_b

    .line 172
    goto :goto_3

    .line 173
    :cond_b
    :goto_6
    invoke-static {v4}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 176
    move-result-object v3

    .line 177
    goto :goto_3

    .line 178
    :cond_c
    if-eq v0, v1, :cond_d

    .line 180
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 183
    move-result-object v0

    .line 184
    goto :goto_2

    .line 185
    :cond_d
    :goto_7
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 192
    move-result-object p1

    .line 193
    if-eqz p1, :cond_e

    .line 195
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 198
    move-result-object p2

    .line 199
    invoke-interface {p1, p2}, Landroidx/compose/ui/node/z1;->h0(Landroidx/compose/ui/node/l0;)V

    .line 202
    :cond_e
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 205
    move-result-object p1

    .line 206
    invoke-virtual {p1, p0}, Landroidx/compose/ui/node/l0;->H1(Landroidx/compose/ui/node/m1;)V

    .line 209
    return-void
.end method

.method public final J9(Lkotlin/jvm/functions/Function1;Z)V
    .locals 11
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "layerBlock can\'t be provided when explicitLayer is provided"

    .line 10
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 13
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    if-nez p2, :cond_3

    .line 21
    iget-object p2, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 23
    if-ne p2, p1, :cond_3

    .line 25
    iget-object p2, p0, Landroidx/compose/ui/node/m1;->A:Landroidx/compose/ui/unit/e;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 30
    move-result-object v3

    .line 31
    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_3

    .line 37
    iget-object p2, p0, Landroidx/compose/ui/node/m1;->B:Landroidx/compose/ui/unit/x;

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 42
    move-result-object v3

    .line 43
    if-eq p2, v3, :cond_2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move p2, v1

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    move p2, v2

    .line 49
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 52
    move-result-object v3

    .line 53
    iput-object v3, p0, Landroidx/compose/ui/node/m1;->A:Landroidx/compose/ui/unit/e;

    .line 55
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 58
    move-result-object v3

    .line 59
    iput-object v3, p0, Landroidx/compose/ui/node/m1;->B:Landroidx/compose/ui/unit/x;

    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 64
    move-result v3

    .line 65
    const/4 v4, 0x0

    .line 66
    if-eqz v3, :cond_6

    .line 68
    if-eqz p1, :cond_6

    .line 70
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 72
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 74
    if-nez p1, :cond_4

    .line 76
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 79
    move-result-object v5

    .line 80
    invoke-direct {p0}, Landroidx/compose/ui/node/m1;->m5()Lkotlin/jvm/functions/Function2;

    .line 83
    move-result-object v6

    .line 84
    iget-object v7, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 86
    const/4 v10, 0x0

    .line 87
    const/4 v8, 0x0

    .line 88
    const/4 v9, 0x4

    .line 89
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/node/z1;->p0(Landroidx/compose/ui/node/z1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;ILjava/lang/Object;)Landroidx/compose/ui/node/y1;

    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 96
    move-result-wide v5

    .line 97
    invoke-interface {p1, v5, v6}, Landroidx/compose/ui/node/y1;->k(J)V

    .line 100
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 103
    move-result-wide v5

    .line 104
    invoke-interface {p1, v5, v6}, Landroidx/compose/ui/node/y1;->q(J)V

    .line 107
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 109
    invoke-static {p0, v1, v2, v4}, Landroidx/compose/ui/node/m1;->T9(Landroidx/compose/ui/node/m1;ZILjava/lang/Object;)V

    .line 112
    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/l0;->j2(Z)V

    .line 115
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 117
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 120
    return-void

    .line 121
    :cond_4
    if-eqz p2, :cond_5

    .line 123
    invoke-static {p0, v1, v2, v4}, Landroidx/compose/ui/node/m1;->T9(Landroidx/compose/ui/node/m1;ZILjava/lang/Object;)V

    .line 126
    :cond_5
    return-void

    .line 127
    :cond_6
    iput-object v4, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 129
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 131
    if-eqz p1, :cond_8

    .line 133
    invoke-interface {p1}, Landroidx/compose/ui/node/y1;->b()[F

    .line 136
    move-result-object p2

    .line 137
    invoke-static {p2}, Landroidx/compose/ui/graphics/w3;->b([F)Z

    .line 140
    move-result p2

    .line 141
    if-nez p2, :cond_7

    .line 143
    invoke-virtual {v0, p0}, Landroidx/compose/ui/node/l0;->H1(Landroidx/compose/ui/node/m1;)V

    .line 146
    :cond_7
    invoke-interface {p1}, Landroidx/compose/ui/node/y1;->destroy()V

    .line 149
    iput-object v4, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 151
    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/l0;->j2(Z)V

    .line 154
    iget-object p1, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 156
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 159
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_8

    .line 165
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_8

    .line 171
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 174
    move-result-object p1

    .line 175
    if-eqz p1, :cond_8

    .line 177
    invoke-interface {p1, v0}, Landroidx/compose/ui/node/z1;->h0(Landroidx/compose/ui/node/l0;)V

    .line 180
    :cond_8
    iput-boolean v1, p0, Landroidx/compose/ui/node/m1;->p1:Z

    .line 182
    return-void
.end method

.method public L2()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/node/m1;->F:J

    .line 3
    return-wide v0
.end method

.method protected final L4(JJ)F
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    const/16 v1, 0x20

    .line 8
    shr-long v2, p3, v1

    .line 10
    long-to-int v2, v2

    .line 11
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 14
    move-result v2

    .line 15
    cmpl-float v0, v0, v2

    .line 17
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 19
    const-wide v3, 0xffffffffL

    .line 24
    if-ltz v0, :cond_0

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 29
    move-result v0

    .line 30
    int-to-float v0, v0

    .line 31
    and-long v5, p3, v3

    .line 33
    long-to-int v5, v5

    .line 34
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 37
    move-result v5

    .line 38
    cmpl-float v0, v0, v5

    .line 40
    if-ltz v0, :cond_0

    .line 42
    return v2

    .line 43
    :cond_0
    invoke-virtual {p0, p3, p4}, Landroidx/compose/ui/node/m1;->J4(J)J

    .line 46
    move-result-wide p3

    .line 47
    shr-long v5, p3, v1

    .line 49
    long-to-int v0, v5

    .line 50
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    move-result v0

    .line 54
    and-long/2addr p3, v3

    .line 55
    long-to-int p3, p3

    .line 56
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 59
    move-result p3

    .line 60
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/m1;->n7(J)J

    .line 63
    move-result-wide p1

    .line 64
    const/4 p4, 0x0

    .line 65
    cmpl-float v5, v0, p4

    .line 67
    if-gtz v5, :cond_1

    .line 69
    cmpl-float p4, p3, p4

    .line 71
    if-lez p4, :cond_2

    .line 73
    :cond_1
    shr-long v5, p1, v1

    .line 75
    long-to-int p4, v5

    .line 76
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 79
    move-result p4

    .line 80
    cmpg-float p4, p4, v0

    .line 82
    if-gtz p4, :cond_2

    .line 84
    and-long v0, p1, v3

    .line 86
    long-to-int p4, v0

    .line 87
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 90
    move-result p4

    .line 91
    cmpg-float p3, p4, p3

    .line 93
    if-gtz p3, :cond_2

    .line 95
    invoke-static {p1, p2}, Lo0/g;->n(J)F

    .line 98
    move-result p1

    .line 99
    return p1

    .line 100
    :cond_2
    return v2
.end method

.method public final L8(Landroidx/compose/ui/graphics/j5;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->L:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-void
.end method

.method public final N4(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/node/y1;->d(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 12
    move-result-wide v0

    .line 13
    const/16 v2, 0x20

    .line 15
    shr-long/2addr v0, v2

    .line 16
    long-to-int v0, v0

    .line 17
    int-to-float v0, v0

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 21
    move-result-wide v1

    .line 22
    const-wide v3, 0xffffffffL

    .line 27
    and-long/2addr v1, v3

    .line 28
    long-to-int v1, v1

    .line 29
    int-to-float v1, v1

    .line 30
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 33
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/m1;->b5(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 36
    neg-float p2, v0

    .line 37
    neg-float v0, v1

    .line 38
    invoke-interface {p1, p2, v0}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 41
    return-void
.end method

.method public P()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->M0()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public Q0([F)V
    .locals 6
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {p0, v1}, Landroidx/compose/ui/node/m1;->q9(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;

    .line 16
    move-result-object v1

    .line 17
    invoke-direct {p0, v1, p1}, Landroidx/compose/ui/node/m1;->G9(Landroidx/compose/ui/node/m1;[F)V

    .line 20
    instance-of v2, v0, Landroidx/compose/ui/input/pointer/i;

    .line 22
    if-eqz v2, :cond_0

    .line 24
    check-cast v0, Landroidx/compose/ui/input/pointer/i;

    .line 26
    invoke-interface {v0, p1}, Landroidx/compose/ui/input/pointer/i;->t([F)V

    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {v1}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 33
    move-result-wide v0

    .line 34
    const-wide v2, 0x7fffffff7fffffffL

    .line 39
    and-long/2addr v2, v0

    .line 40
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 45
    cmp-long v2, v2, v4

    .line 47
    if-eqz v2, :cond_1

    .line 49
    const/16 v2, 0x20

    .line 51
    shr-long v2, v0, v2

    .line 53
    long-to-int v2, v2

    .line 54
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 57
    move-result v2

    .line 58
    const-wide v3, 0xffffffffL

    .line 63
    and-long/2addr v0, v3

    .line 64
    long-to-int v0, v0

    .line 65
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 68
    move-result v0

    .line 69
    const/4 v1, 0x0

    .line 70
    invoke-static {p1, v2, v0, v1}, Landroidx/compose/ui/graphics/v3;->y([FFFF)V

    .line 73
    :cond_1
    return-void
.end method

.method public final Q5()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->L:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public final Q7()V
    .locals 15

    .prologue
    .line 1
    const/16 v0, 0x80

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/m1;->F6(I)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_c

    .line 9
    sget-object v1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 18
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 21
    move-result-object v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v4, v3

    .line 24
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 27
    move-result-object v5

    .line 28
    :try_start_0
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_1

    .line 34
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 37
    move-result-object v7

    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto/16 :goto_8

    .line 42
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v7}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 49
    move-result-object v7

    .line 50
    if-nez v7, :cond_2

    .line 52
    goto/16 :goto_7

    .line 54
    :cond_2
    :goto_1
    invoke-direct {p0, v6}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 57
    move-result-object v6

    .line 58
    :goto_2
    if-eqz v6, :cond_b

    .line 60
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->yb()I

    .line 63
    move-result v8

    .line 64
    and-int/2addr v8, v0

    .line 65
    if-eqz v8, :cond_b

    .line 67
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 70
    move-result v8

    .line 71
    and-int/2addr v8, v0

    .line 72
    if-eqz v8, :cond_a

    .line 74
    move-object v9, v3

    .line 75
    move-object v8, v6

    .line 76
    :goto_3
    if-eqz v8, :cond_a

    .line 78
    instance-of v10, v8, Landroidx/compose/ui/node/e1;

    .line 80
    if-eqz v10, :cond_3

    .line 82
    check-cast v8, Landroidx/compose/ui/node/e1;

    .line 84
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 87
    move-result-wide v10

    .line 88
    invoke-interface {v8, v10, v11}, Landroidx/compose/ui/node/e1;->w(J)V

    .line 91
    goto :goto_6

    .line 92
    :cond_3
    invoke-virtual {v8}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 95
    move-result v10

    .line 96
    and-int/2addr v10, v0

    .line 97
    if-eqz v10, :cond_9

    .line 99
    instance-of v10, v8, Landroidx/compose/ui/node/m;

    .line 101
    if-eqz v10, :cond_9

    .line 103
    move-object v10, v8

    .line 104
    check-cast v10, Landroidx/compose/ui/node/m;

    .line 106
    invoke-virtual {v10}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 109
    move-result-object v10

    .line 110
    const/4 v11, 0x0

    .line 111
    move v12, v11

    .line 112
    :goto_4
    const/4 v13, 0x1

    .line 113
    if-eqz v10, :cond_8

    .line 115
    invoke-virtual {v10}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 118
    move-result v14

    .line 119
    and-int/2addr v14, v0

    .line 120
    if-eqz v14, :cond_7

    .line 122
    add-int/lit8 v12, v12, 0x1

    .line 124
    if-ne v12, v13, :cond_4

    .line 126
    move-object v8, v10

    .line 127
    goto :goto_5

    .line 128
    :cond_4
    if-nez v9, :cond_5

    .line 130
    new-instance v9, Landroidx/compose/runtime/collection/d;

    .line 132
    const/16 v13, 0x10

    .line 134
    new-array v13, v13, [Landroidx/compose/ui/g0$d;

    .line 136
    invoke-direct {v9, v13, v11}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 139
    :cond_5
    if-eqz v8, :cond_6

    .line 141
    invoke-virtual {v9, v8}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 144
    move-object v8, v3

    .line 145
    :cond_6
    invoke-virtual {v9, v10}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 148
    :cond_7
    :goto_5
    invoke-virtual {v10}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 151
    move-result-object v10

    .line 152
    goto :goto_4

    .line 153
    :cond_8
    if-ne v12, v13, :cond_9

    .line 155
    goto :goto_3

    .line 156
    :cond_9
    :goto_6
    invoke-static {v9}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 159
    move-result-object v8

    .line 160
    goto :goto_3

    .line 161
    :cond_a
    if-eq v6, v7, :cond_b

    .line 163
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 166
    move-result-object v6

    .line 167
    goto :goto_2

    .line 168
    :cond_b
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 170
    invoke-virtual {v1, v2, v5, v4}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 173
    return-void

    .line 174
    :goto_8
    invoke-virtual {v1, v2, v5, v4}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 177
    throw v0

    .line 178
    :cond_c
    return-void
.end method

.method public S(Landroidx/compose/ui/layout/j0;JZ)J
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/layout/z0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/ui/layout/z0;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/layout/z0;->a()Landroidx/compose/ui/node/m1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->p7()V

    .line 14
    const-wide v0, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 19
    xor-long/2addr p2, v0

    .line 20
    invoke-virtual {p1, p0, p2, p3, p4}, Landroidx/compose/ui/layout/z0;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 23
    move-result-wide p1

    .line 24
    xor-long/2addr p1, v0

    .line 25
    return-wide p1

    .line 26
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;->q9(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->p7()V

    .line 33
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m1;->g5(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;

    .line 36
    move-result-object v0

    .line 37
    :goto_0
    if-eq p1, v0, :cond_1

    .line 39
    invoke-virtual {p1, p2, p3, p4}, Landroidx/compose/ui/node/m1;->s9(JZ)J

    .line 42
    move-result-wide p2

    .line 43
    iget-object p1, p1, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-direct {p0, v0, p2, p3, p4}, Landroidx/compose/ui/node/m1;->F4(Landroidx/compose/ui/node/m1;JZ)J

    .line 52
    move-result-wide p1

    .line 53
    return-wide p1
.end method

.method protected abstract T8(Landroidx/compose/ui/node/v0;)V
    .param p1    # Landroidx/compose/ui/node/v0;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public final U7()V
    .locals 11

    .prologue
    .line 1
    const/high16 v0, 0x400000

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 10
    move-result-object v2

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_1

    .line 20
    goto/16 :goto_6

    .line 22
    :cond_1
    :goto_0
    invoke-direct {p0, v1}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 25
    move-result-object v1

    .line 26
    :goto_1
    if-eqz v1, :cond_a

    .line 28
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->yb()I

    .line 31
    move-result v3

    .line 32
    and-int/2addr v3, v0

    .line 33
    if-eqz v3, :cond_a

    .line 35
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 38
    move-result v3

    .line 39
    and-int/2addr v3, v0

    .line 40
    if-eqz v3, :cond_9

    .line 42
    const/4 v3, 0x0

    .line 43
    move-object v4, v1

    .line 44
    move-object v5, v3

    .line 45
    :goto_2
    if-eqz v4, :cond_9

    .line 47
    instance-of v6, v4, Landroidx/compose/ui/node/f0;

    .line 49
    if-eqz v6, :cond_2

    .line 51
    check-cast v4, Landroidx/compose/ui/node/f0;

    .line 53
    invoke-interface {v4, p0}, Landroidx/compose/ui/node/f0;->G(Landroidx/compose/ui/layout/j0;)V

    .line 56
    goto :goto_5

    .line 57
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 60
    move-result v6

    .line 61
    and-int/2addr v6, v0

    .line 62
    if-eqz v6, :cond_8

    .line 64
    instance-of v6, v4, Landroidx/compose/ui/node/m;

    .line 66
    if-eqz v6, :cond_8

    .line 68
    move-object v6, v4

    .line 69
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 71
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 74
    move-result-object v6

    .line 75
    const/4 v7, 0x0

    .line 76
    move v8, v7

    .line 77
    :goto_3
    const/4 v9, 0x1

    .line 78
    if-eqz v6, :cond_7

    .line 80
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 83
    move-result v10

    .line 84
    and-int/2addr v10, v0

    .line 85
    if-eqz v10, :cond_6

    .line 87
    add-int/lit8 v8, v8, 0x1

    .line 89
    if-ne v8, v9, :cond_3

    .line 91
    move-object v4, v6

    .line 92
    goto :goto_4

    .line 93
    :cond_3
    if-nez v5, :cond_4

    .line 95
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 97
    const/16 v9, 0x10

    .line 99
    new-array v9, v9, [Landroidx/compose/ui/g0$d;

    .line 101
    invoke-direct {v5, v9, v7}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 104
    :cond_4
    if-eqz v4, :cond_5

    .line 106
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 109
    move-object v4, v3

    .line 110
    :cond_5
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 113
    :cond_6
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 116
    move-result-object v6

    .line 117
    goto :goto_3

    .line 118
    :cond_7
    if-ne v8, v9, :cond_8

    .line 120
    goto :goto_2

    .line 121
    :cond_8
    :goto_5
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 124
    move-result-object v4

    .line 125
    goto :goto_2

    .line 126
    :cond_9
    if-eq v1, v2, :cond_a

    .line 128
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 131
    move-result-object v1

    .line 132
    goto :goto_1

    .line 133
    :cond_a
    :goto_6
    return-void
.end method

.method public U8(Landroidx/compose/ui/layout/g1;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->D:Landroidx/compose/ui/layout/g1;

    .line 3
    if-eq p1, v0, :cond_5

    .line 5
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->D:Landroidx/compose/ui/layout/g1;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 12
    move-result v1

    .line 13
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 16
    move-result v2

    .line 17
    if-ne v1, v2, :cond_0

    .line 19
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 22
    move-result v1

    .line 23
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 26
    move-result v0

    .line 27
    if-eq v1, v0, :cond_1

    .line 29
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 32
    move-result v0

    .line 33
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 36
    move-result v1

    .line 37
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/node/m1;->J7(II)V

    .line 40
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->E:Landroidx/collection/m2;

    .line 42
    if-eqz v0, :cond_2

    .line 44
    invoke-virtual {v0}, Landroidx/collection/x2;->y()Z

    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_3

    .line 50
    :cond_2
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_5

    .line 60
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->E:Landroidx/collection/m2;

    .line 62
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 65
    move-result-object v1

    .line 66
    invoke-static {v0, v1}, Landroidx/compose/ui/node/n1;->a(Landroidx/collection/m2;Ljava/util/Map;)Z

    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_5

    .line 72
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->l2()Landroidx/compose/ui/node/b;

    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroidx/compose/ui/node/b1;

    .line 78
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->w()Landroidx/compose/ui/node/a;

    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->q()V

    .line 85
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->E:Landroidx/collection/m2;

    .line 87
    if-nez v0, :cond_4

    .line 89
    invoke-static {}, Landroidx/collection/y2;->d()Landroidx/collection/m2;

    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Landroidx/compose/ui/node/m1;->E:Landroidx/collection/m2;

    .line 95
    :cond_4
    invoke-virtual {v0}, Landroidx/collection/m2;->P()V

    .line 98
    invoke-interface {p1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 101
    move-result-object p1

    .line 102
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 105
    move-result-object p1

    .line 106
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 109
    move-result-object p1

    .line 110
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_5

    .line 116
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Ljava/util/Map$Entry;

    .line 122
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 125
    move-result-object v2

    .line 126
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Ljava/lang/Number;

    .line 132
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 135
    move-result v1

    .line 136
    invoke-virtual {v0, v2, v1}, Landroidx/collection/m2;->l0(Ljava/lang/Object;I)V

    .line 139
    goto :goto_0

    .line 140
    :cond_5
    return-void
.end method

.method public final W5()Landroidx/compose/ui/node/y1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    return-object v0
.end method

.method public final W9(IZLkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/g0$d;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    if-eqz p2, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    goto :goto_2

    .line 15
    :cond_1
    :goto_0
    invoke-direct {p0, p2}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 18
    move-result-object p2

    .line 19
    :goto_1
    if-eqz p2, :cond_4

    .line 21
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->yb()I

    .line 24
    move-result v1

    .line 25
    and-int/2addr v1, p1

    .line 26
    if-nez v1, :cond_2

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 32
    move-result v1

    .line 33
    and-int/2addr v1, p1

    .line 34
    if-eqz v1, :cond_3

    .line 36
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    :cond_3
    if-eq p2, v0, :cond_4

    .line 41
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 44
    move-result-object p2

    .line 45
    goto :goto_1

    .line 46
    :cond_4
    :goto_2
    return-void
.end method

.method public X()Landroidx/compose/ui/layout/j0;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final X7()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/node/m1;->x:Z

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->p0:Lkotlin/jvm/functions/Function0;

    .line 6
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->y8()V

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 15
    move-result-wide v0

    .line 16
    sget-object v2, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 24
    move-result-wide v2

    .line 25
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p0}, Landroidx/compose/ui/node/l0;->H1(Landroidx/compose/ui/node/m1;)V

    .line 38
    :cond_0
    return-void
.end method

.method public final X9(ILkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 4
    move-result p2

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 8
    move-result-object v0

    .line 9
    if-eqz p2, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    goto :goto_2

    .line 19
    :cond_1
    :goto_0
    invoke-direct {p0, p2}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object p2

    .line 23
    :goto_1
    if-eqz p2, :cond_3

    .line 25
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->yb()I

    .line 28
    move-result v1

    .line 29
    and-int/2addr v1, p1

    .line 30
    if-eqz v1, :cond_3

    .line 32
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 35
    move-result v1

    .line 36
    and-int/2addr v1, p1

    .line 37
    if-nez v1, :cond_2

    .line 39
    if-eq p2, v0, :cond_3

    .line 41
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 44
    move-result-object p2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 49
    const/4 p1, 0x0

    .line 50
    throw p1

    .line 51
    :cond_3
    :goto_2
    return-void
.end method

.method protected final Y5()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->z:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final Y7()V
    .locals 11

    .prologue
    .line 1
    const/high16 v0, 0x100000

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/m1;->F6(I)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_a

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 16
    move-result-object v2

    .line 17
    if-eqz v1, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 23
    move-result-object v2

    .line 24
    if-nez v2, :cond_1

    .line 26
    goto/16 :goto_6

    .line 28
    :cond_1
    :goto_0
    invoke-direct {p0, v1}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 31
    move-result-object v1

    .line 32
    :goto_1
    if-eqz v1, :cond_a

    .line 34
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->yb()I

    .line 37
    move-result v3

    .line 38
    and-int/2addr v3, v0

    .line 39
    if-eqz v3, :cond_a

    .line 41
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 44
    move-result v3

    .line 45
    and-int/2addr v3, v0

    .line 46
    if-eqz v3, :cond_9

    .line 48
    const/4 v3, 0x0

    .line 49
    move-object v4, v1

    .line 50
    move-object v5, v3

    .line 51
    :goto_2
    if-eqz v4, :cond_9

    .line 53
    instance-of v6, v4, Landroidx/compose/ui/node/u2;

    .line 55
    if-eqz v6, :cond_2

    .line 57
    check-cast v4, Landroidx/compose/ui/node/u2;

    .line 59
    invoke-interface {v4}, Landroidx/compose/ui/node/u2;->wb()V

    .line 62
    goto :goto_5

    .line 63
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 66
    move-result v6

    .line 67
    and-int/2addr v6, v0

    .line 68
    if-eqz v6, :cond_8

    .line 70
    instance-of v6, v4, Landroidx/compose/ui/node/m;

    .line 72
    if-eqz v6, :cond_8

    .line 74
    move-object v6, v4

    .line 75
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 77
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 80
    move-result-object v6

    .line 81
    const/4 v7, 0x0

    .line 82
    move v8, v7

    .line 83
    :goto_3
    const/4 v9, 0x1

    .line 84
    if-eqz v6, :cond_7

    .line 86
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 89
    move-result v10

    .line 90
    and-int/2addr v10, v0

    .line 91
    if-eqz v10, :cond_6

    .line 93
    add-int/lit8 v8, v8, 0x1

    .line 95
    if-ne v8, v9, :cond_3

    .line 97
    move-object v4, v6

    .line 98
    goto :goto_4

    .line 99
    :cond_3
    if-nez v5, :cond_4

    .line 101
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 103
    const/16 v9, 0x10

    .line 105
    new-array v9, v9, [Landroidx/compose/ui/g0$d;

    .line 107
    invoke-direct {v5, v9, v7}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 110
    :cond_4
    if-eqz v4, :cond_5

    .line 112
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 115
    move-object v4, v3

    .line 116
    :cond_5
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 119
    :cond_6
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 122
    move-result-object v6

    .line 123
    goto :goto_3

    .line 124
    :cond_7
    if-ne v8, v9, :cond_8

    .line 126
    goto :goto_2

    .line 127
    :cond_8
    :goto_5
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 130
    move-result-object v4

    .line 131
    goto :goto_2

    .line 132
    :cond_9
    if-eq v1, v2, :cond_a

    .line 134
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 137
    move-result-object v1

    .line 138
    goto :goto_1

    .line 139
    :cond_a
    :goto_6
    return-void
.end method

.method protected final Z4(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/a4;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/a4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    int-to-float v0, v0

    .line 10
    const/high16 v1, 0x3f000000    # 0.5f

    .line 12
    sub-float v5, v0, v1

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 17
    move-result-wide v2

    .line 18
    const-wide v6, 0xffffffffL

    .line 23
    and-long/2addr v2, v6

    .line 24
    long-to-int v0, v2

    .line 25
    int-to-float v0, v0

    .line 26
    sub-float v6, v0, v1

    .line 28
    const/high16 v3, 0x3f000000    # 0.5f

    .line 30
    const/high16 v4, 0x3f000000    # 0.5f

    .line 32
    move-object v2, p1

    .line 33
    move-object v7, p2

    .line 34
    invoke-interface/range {v2 .. v7}, Landroidx/compose/ui/graphics/z1;->t(FFFFLandroidx/compose/ui/graphics/a4;)V

    .line 37
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public a1()Ljava/util/Set;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/compose/ui/layout/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, p0

    .line 3
    move-object v2, v0

    .line 4
    :goto_0
    if-eqz v1, :cond_3

    .line 6
    iget-object v3, v1, Landroidx/compose/ui/node/m1;->D:Landroidx/compose/ui/layout/g1;

    .line 8
    if-eqz v3, :cond_0

    .line 10
    invoke-interface {v3}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 13
    move-result-object v3

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    move-object v3, v0

    .line 16
    :goto_1
    if-eqz v3, :cond_2

    .line 18
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 21
    move-result v4

    .line 22
    const/4 v5, 0x1

    .line 23
    xor-int/2addr v4, v5

    .line 24
    if-ne v4, v5, :cond_2

    .line 26
    if-nez v2, :cond_1

    .line 28
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 31
    move-result-object v2

    .line 32
    :cond_1
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/lang/Iterable;

    .line 38
    invoke-virtual {v2, v3}, Landroidx/collection/s2;->G(Ljava/lang/Iterable;)Z

    .line 41
    :cond_2
    iget-object v1, v1, Landroidx/compose/ui/node/m1;->v:Landroidx/compose/ui/node/m1;

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    if-eqz v2, :cond_4

    .line 46
    invoke-virtual {v2}, Landroidx/collection/j3;->d()Ljava/util/Set;

    .line 49
    move-result-object v0

    .line 50
    return-object v0

    .line 51
    :cond_4
    sget-object v0, Lkotlin/collections/EmptySet;->a:Lkotlin/collections/EmptySet;

    .line 53
    return-object v0
.end method

.method protected a9(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/node/m1;->F:J

    .line 3
    return-void
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public b0(J)J
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/m1;->j0(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/node/z1;->d0(J)J

    .line 16
    move-result-wide p1

    .line 17
    return-wide p1
.end method

.method public c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;
    .locals 8
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    const-string v1, "LayoutCoordinates "

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    const-string v1, " is not attached!"

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 40
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/m1;->q9(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->p7()V

    .line 47
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m1;->g5(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->k6()Lo0/e;

    .line 54
    move-result-object v3

    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-virtual {v3, v2}, Lo0/e;->D(F)V

    .line 59
    invoke-virtual {v3, v2}, Lo0/e;->F(F)V

    .line 62
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 65
    move-result-wide v4

    .line 66
    const/16 v2, 0x20

    .line 68
    shr-long/2addr v4, v2

    .line 69
    long-to-int v2, v4

    .line 70
    int-to-float v2, v2

    .line 71
    invoke-virtual {v3, v2}, Lo0/e;->E(F)V

    .line 74
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 77
    move-result-wide v4

    .line 78
    const-wide v6, 0xffffffffL

    .line 83
    and-long/2addr v4, v6

    .line 84
    long-to-int p1, v4

    .line 85
    int-to-float p1, p1

    .line 86
    invoke-virtual {v3, p1}, Lo0/e;->C(F)V

    .line 89
    move-object v2, v0

    .line 90
    :goto_0
    if-eq v2, v1, :cond_3

    .line 92
    const/4 v6, 0x4

    .line 93
    const/4 v7, 0x0

    .line 94
    const/4 v5, 0x0

    .line 95
    move v4, p2

    .line 96
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/node/m1;->w8(Landroidx/compose/ui/node/m1;Lo0/e;ZZILjava/lang/Object;)V

    .line 99
    invoke-virtual {v3}, Lo0/e;->w()Z

    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_2

    .line 105
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 107
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :cond_2
    iget-object v2, v2, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 117
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 120
    move p2, v4

    .line 121
    goto :goto_0

    .line 122
    :cond_3
    move v4, p2

    .line 123
    invoke-direct {p0, v1, v3, v4}, Landroidx/compose/ui/node/m1;->E4(Landroidx/compose/ui/node/m1;Lo0/e;Z)V

    .line 126
    invoke-static {v3}, Lo0/f;->d(Lo0/e;)Lo0/j;

    .line 129
    move-result-object p1

    .line 130
    return-object p1
.end method

.method public abstract c5()V
.end method

.method public final c7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V
    .locals 13
    .param p1    # Landroidx/compose/ui/node/m1$f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/node/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-wide v3, p2

    .line 2
    move-object/from16 v5, p4

    .line 4
    move/from16 v6, p5

    .line 6
    invoke-interface {p1}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Landroidx/compose/ui/node/m1;->I6(I)Landroidx/compose/ui/g0$d;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0, v3, v4}, Landroidx/compose/ui/node/m1;->da(J)Z

    .line 17
    move-result v0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/high16 v9, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 21
    const v10, 0x7fffffff

    .line 24
    if-nez v0, :cond_1

    .line 26
    sget-object v0, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 34
    move-result v0

    .line 35
    if-ne v6, v0, :cond_0

    .line 37
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->j6()J

    .line 40
    move-result-wide v11

    .line 41
    invoke-virtual {p0, v3, v4, v11, v12}, Landroidx/compose/ui/node/m1;->L4(JJ)F

    .line 44
    move-result v0

    .line 45
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 48
    move-result v2

    .line 49
    and-int/2addr v2, v10

    .line 50
    if-ge v2, v9, :cond_0

    .line 52
    invoke-virtual {v5, v0, v8}, Landroidx/compose/ui/node/w;->J(FZ)Z

    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 58
    const/4 v7, 0x0

    .line 59
    move-object v2, p1

    .line 60
    move v8, v0

    .line 61
    move-object v0, p0

    .line 62
    invoke-direct/range {v0 .. v8}, Landroidx/compose/ui/node/m1;->X6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V

    .line 65
    :cond_0
    return-void

    .line 66
    :cond_1
    if-nez v1, :cond_2

    .line 68
    invoke-virtual/range {p0 .. p6}, Landroidx/compose/ui/node/m1;->e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 71
    return-void

    .line 72
    :cond_2
    invoke-virtual {p0, v3, v4}, Landroidx/compose/ui/node/m1;->k7(J)Z

    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_3

    .line 78
    move-object v0, p0

    .line 79
    move-object v2, p1

    .line 80
    move-object/from16 v5, p4

    .line 82
    move/from16 v6, p5

    .line 84
    move/from16 v7, p6

    .line 86
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/node/m1;->P6(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 89
    return-void

    .line 90
    :cond_3
    move-object/from16 v5, p4

    .line 92
    move/from16 v6, p5

    .line 94
    sget-object v2, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 96
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 102
    move-result v2

    .line 103
    if-ne v6, v2, :cond_4

    .line 105
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->j6()J

    .line 108
    move-result-wide v11

    .line 109
    invoke-virtual {p0, v3, v4, v11, v12}, Landroidx/compose/ui/node/m1;->L4(JJ)F

    .line 112
    move-result v2

    .line 113
    goto :goto_0

    .line 114
    :cond_4
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 116
    :goto_0
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 119
    move-result v7

    .line 120
    and-int/2addr v7, v10

    .line 121
    if-ge v7, v9, :cond_6

    .line 123
    move/from16 v7, p6

    .line 125
    invoke-virtual {v5, v2, v7}, Landroidx/compose/ui/node/w;->J(FZ)Z

    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_5

    .line 131
    const/4 v8, 0x1

    .line 132
    :cond_5
    :goto_1
    move-object v0, p0

    .line 133
    move v9, v8

    .line 134
    move v8, v2

    .line 135
    move-object v2, p1

    .line 136
    goto :goto_2

    .line 137
    :cond_6
    move/from16 v7, p6

    .line 139
    goto :goto_1

    .line 140
    :goto_2
    invoke-direct/range {v0 .. v9}, Landroidx/compose/ui/node/m1;->c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 143
    return-void
.end method

.method public final c9(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/m1;->Q:Z

    .line 3
    return-void
.end method

.method protected final ca(Landroidx/compose/ui/graphics/z1;Lkotlin/jvm/functions/Function1;)V
    .locals 5
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/graphics/z1;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/z1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    int-to-float v0, v0

    .line 10
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 13
    move-result-wide v1

    .line 14
    const-wide v3, 0xffffffffL

    .line 19
    and-long/2addr v1, v3

    .line 20
    long-to-int v1, v1

    .line 21
    int-to-float v1, v1

    .line 22
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 25
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    neg-float p2, v0

    .line 29
    neg-float v0, v1

    .line 30
    invoke-interface {p1, p2, v0}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 33
    return-void
.end method

.method public final d9(Landroidx/compose/ui/node/m1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->v:Landroidx/compose/ui/node/m1;

    .line 3
    return-void
.end method

.method protected final da(J)Z
    .locals 4

    .prologue
    .line 1
    const-wide v0, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 6
    and-long v2, p1, v0

    .line 8
    xor-long/2addr v0, v2

    .line 9
    const-wide v2, 0x100000001L

    .line 14
    sub-long/2addr v0, v2

    .line 15
    const-wide v2, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 20
    and-long/2addr v0, v2

    .line 21
    const-wide/16 v2, 0x0

    .line 23
    cmp-long v0, v0, v2

    .line 25
    const/4 v1, 0x0

    .line 26
    if-nez v0, :cond_2

    .line 28
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 30
    if-eqz v0, :cond_1

    .line 32
    iget-boolean v2, p0, Landroidx/compose/ui/node/m1;->y:Z

    .line 34
    if-eqz v2, :cond_1

    .line 36
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/node/y1;->m(J)Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return v1

    .line 44
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_2
    return v1
.end method

.method public e7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V
    .locals 7
    .param p1    # Landroidx/compose/ui/node/m1$f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/node/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->v:Landroidx/compose/ui/node/m1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v4, 0x2

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    move-wide v1, p2

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/node/m1;->k5(Landroidx/compose/ui/node/m1;JZILjava/lang/Object;)J

    .line 12
    move-result-wide v2

    .line 13
    move-object v1, p1

    .line 14
    move-object v4, p4

    .line 15
    move v5, p5

    .line 16
    move v6, p6

    .line 17
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/node/m1;->c7(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V

    .line 20
    :cond_0
    return-void
.end method

.method public final e9(Landroidx/compose/ui/node/m1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 3
    return-void
.end method

.method public f7()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/y1;->invalidate()V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->f7()V

    .line 16
    :cond_1
    return-void
.end method

.method public final g5(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;
    .locals 4
    .param p1    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 8
    move-result-object v1

    .line 9
    if-ne v0, v1, :cond_2

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 29
    const-string v2, "visitLocalAncestors called on an unattached node"

    .line 31
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 34
    :cond_0
    invoke-interface {v1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 41
    move-result-object v1

    .line 42
    :goto_0
    if-eqz v1, :cond_7

    .line 44
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 47
    move-result v2

    .line 48
    and-int/lit8 v2, v2, 0x2

    .line 50
    if-eqz v2, :cond_1

    .line 52
    if-ne v1, v0, :cond_1

    .line 54
    goto :goto_4

    .line 55
    :cond_1
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 58
    move-result-object v1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    :goto_1
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->d0()I

    .line 63
    move-result v2

    .line 64
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->d0()I

    .line 67
    move-result v3

    .line 68
    if-le v2, v3, :cond_3

    .line 70
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    :goto_2
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->d0()I

    .line 81
    move-result v2

    .line 82
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->d0()I

    .line 85
    move-result v3

    .line 86
    if-le v2, v3, :cond_4

    .line 88
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 91
    move-result-object v1

    .line 92
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    :goto_3
    if-eq v0, v1, :cond_6

    .line 98
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 105
    move-result-object v1

    .line 106
    if-eqz v0, :cond_5

    .line 108
    if-eqz v1, :cond_5

    .line 110
    goto :goto_3

    .line 111
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 113
    const-string v0, "layouts are not part of the same hierarchy"

    .line 115
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 118
    throw p1

    .line 119
    :cond_6
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 122
    move-result-object v2

    .line 123
    if-ne v1, v2, :cond_8

    .line 125
    :cond_7
    return-object p0

    .line 126
    :cond_8
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 129
    move-result-object v1

    .line 130
    if-ne v0, v1, :cond_9

    .line 132
    :goto_4
    return-object p1

    .line 133
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i0()Landroidx/compose/ui/node/m1;

    .line 136
    move-result-object p1

    .line 137
    return-object p1
.end method

.method public abstract g6()Landroidx/compose/ui/node/v0;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final h0()Landroidx/compose/ui/layout/j0;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    const-string v1, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v1

    .line 18
    :goto_0
    if-eqz v1, :cond_0

    .line 20
    const-string v2, "\n|"

    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    const-string v2, " isAttached="

    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->z()Z

    .line 36
    move-result v2

    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 40
    const-string v2, " modifier="

    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->b()Landroidx/compose/ui/g0;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    const-string v2, " tail="

    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 67
    move-result-object v1

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 76
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->p7()V

    .line 79
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 86
    move-result-object v0

    .line 87
    iget-object v0, v0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 89
    return-object v0
.end method

.method public h5(JZ)J
    .locals 2

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->M0()Z

    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/s;->c(JJ)J

    .line 17
    move-result-wide p1

    .line 18
    :goto_0
    iget-object p3, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 20
    if-eqz p3, :cond_1

    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-interface {p3, p1, p2, v0}, Landroidx/compose/ui/node/y1;->j(JZ)J

    .line 26
    move-result-wide p1

    .line 27
    :cond_1
    return-wide p1
.end method

.method public i()Ljava/lang/Object;
    .locals 11
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 8
    move-result-object v0

    .line 9
    const/16 v1, 0x40

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_9

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 21
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 23
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 26
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Landroidx/compose/ui/node/k1;->q()Landroidx/compose/ui/g0$d;

    .line 37
    move-result-object v3

    .line 38
    :goto_0
    if-eqz v3, :cond_8

    .line 40
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 43
    move-result v4

    .line 44
    and-int/2addr v4, v1

    .line 45
    if-eqz v4, :cond_7

    .line 47
    move-object v5, v2

    .line 48
    move-object v4, v3

    .line 49
    :goto_1
    if-eqz v4, :cond_7

    .line 51
    instance-of v6, v4, Landroidx/compose/ui/node/c2;

    .line 53
    if-eqz v6, :cond_0

    .line 55
    check-cast v4, Landroidx/compose/ui/node/c2;

    .line 57
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 64
    move-result-object v6

    .line 65
    iget-object v7, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 67
    invoke-interface {v4, v6, v7}, Landroidx/compose/ui/node/c2;->Z(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    move-result-object v4

    .line 71
    iput-object v4, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 73
    goto :goto_4

    .line 74
    :cond_0
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 77
    move-result v6

    .line 78
    and-int/2addr v6, v1

    .line 79
    if-eqz v6, :cond_6

    .line 81
    instance-of v6, v4, Landroidx/compose/ui/node/m;

    .line 83
    if-eqz v6, :cond_6

    .line 85
    move-object v6, v4

    .line 86
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 88
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 91
    move-result-object v6

    .line 92
    const/4 v7, 0x0

    .line 93
    move v8, v7

    .line 94
    :goto_2
    const/4 v9, 0x1

    .line 95
    if-eqz v6, :cond_5

    .line 97
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 100
    move-result v10

    .line 101
    and-int/2addr v10, v1

    .line 102
    if-eqz v10, :cond_4

    .line 104
    add-int/lit8 v8, v8, 0x1

    .line 106
    if-ne v8, v9, :cond_1

    .line 108
    move-object v4, v6

    .line 109
    goto :goto_3

    .line 110
    :cond_1
    if-nez v5, :cond_2

    .line 112
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 114
    const/16 v9, 0x10

    .line 116
    new-array v9, v9, [Landroidx/compose/ui/g0$d;

    .line 118
    invoke-direct {v5, v9, v7}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 121
    :cond_2
    if-eqz v4, :cond_3

    .line 123
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 126
    move-object v4, v2

    .line 127
    :cond_3
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 130
    :cond_4
    :goto_3
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 133
    move-result-object v6

    .line 134
    goto :goto_2

    .line 135
    :cond_5
    if-ne v8, v9, :cond_6

    .line 137
    goto :goto_1

    .line 138
    :cond_6
    :goto_4
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 141
    move-result-object v4

    .line 142
    goto :goto_1

    .line 143
    :cond_7
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 146
    move-result-object v3

    .line 147
    goto :goto_0

    .line 148
    :cond_8
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 150
    return-object v0

    .line 151
    :cond_9
    return-object v2
.end method

.method protected final i9(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/node/m1;->G:F

    .line 3
    return-void
.end method

.method public j0(J)J
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->p7()V

    .line 15
    move-object v1, p0

    .line 16
    move-wide v2, p1

    .line 17
    :goto_0
    if-eqz v1, :cond_2

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 26
    move-result-object p2

    .line 27
    if-ne v1, p2, :cond_1

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->h0()Z

    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_1

    .line 35
    invoke-static {p1}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 38
    move-result-object p2

    .line 39
    invoke-interface {p2}, Landroidx/compose/ui/node/z1;->m0()Landroidx/compose/ui/spatial/j;

    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p2, p1}, Landroidx/compose/ui/spatial/j;->e(Landroidx/compose/ui/node/l0;)J

    .line 46
    move-result-wide p1

    .line 47
    sget-object v0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 55
    move-result-wide v4

    .line 56
    invoke-static {p1, p2, v4, v5}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_1

    .line 62
    invoke-static {v2, v3, p1, p2}, Landroidx/compose/ui/unit/s;->e(JJ)J

    .line 65
    move-result-wide p1

    .line 66
    return-wide p1

    .line 67
    :cond_1
    const/4 v6, 0x0

    .line 68
    const/4 v4, 0x0

    .line 69
    const/4 v5, 0x2

    .line 70
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/m1;->t9(Landroidx/compose/ui/node/m1;JZILjava/lang/Object;)J

    .line 73
    move-result-wide v2

    .line 74
    iget-object v1, v1, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    return-wide v2
.end method

.method public final j6()J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->A:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->c()Landroidx/compose/ui/platform/l5;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Landroidx/compose/ui/platform/l5;->l()J

    .line 14
    move-result-wide v1

    .line 15
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method public j8(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->v:Landroidx/compose/ui/node/m1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->N4(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 8
    :cond_0
    return-void
.end method

.method public final j9()Z
    .locals 10

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->j(I)Z

    .line 6
    move-result v1

    .line 7
    invoke-direct {p0, v1}, Landroidx/compose/ui/node/m1;->K6(Z)Landroidx/compose/ui/g0$d;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 14
    goto/16 :goto_4

    .line 16
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_a

    .line 22
    invoke-interface {v1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_1

    .line 32
    const-string v3, "visitLocalDescendants called on an unattached node"

    .line 34
    invoke-static {v3}, Lu0/a;->i(Ljava/lang/String;)V

    .line 37
    :cond_1
    invoke-interface {v1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->yb()I

    .line 44
    move-result v3

    .line 45
    and-int/2addr v3, v0

    .line 46
    if-eqz v3, :cond_a

    .line 48
    :goto_0
    if-eqz v1, :cond_a

    .line 50
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 53
    move-result v3

    .line 54
    and-int/2addr v3, v0

    .line 55
    if-eqz v3, :cond_9

    .line 57
    const/4 v3, 0x0

    .line 58
    move-object v4, v1

    .line 59
    move-object v5, v3

    .line 60
    :goto_1
    if-eqz v4, :cond_9

    .line 62
    instance-of v6, v4, Landroidx/compose/ui/node/f2;

    .line 64
    const/4 v7, 0x1

    .line 65
    if-eqz v6, :cond_2

    .line 67
    check-cast v4, Landroidx/compose/ui/node/f2;

    .line 69
    invoke-interface {v4}, Landroidx/compose/ui/node/f2;->Ra()Z

    .line 72
    move-result v4

    .line 73
    if-eqz v4, :cond_8

    .line 75
    return v7

    .line 76
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 79
    move-result v6

    .line 80
    and-int/2addr v6, v0

    .line 81
    if-eqz v6, :cond_8

    .line 83
    instance-of v6, v4, Landroidx/compose/ui/node/m;

    .line 85
    if-eqz v6, :cond_8

    .line 87
    move-object v6, v4

    .line 88
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 90
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 93
    move-result-object v6

    .line 94
    move v8, v2

    .line 95
    :goto_2
    if-eqz v6, :cond_7

    .line 97
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 100
    move-result v9

    .line 101
    and-int/2addr v9, v0

    .line 102
    if-eqz v9, :cond_6

    .line 104
    add-int/lit8 v8, v8, 0x1

    .line 106
    if-ne v8, v7, :cond_3

    .line 108
    move-object v4, v6

    .line 109
    goto :goto_3

    .line 110
    :cond_3
    if-nez v5, :cond_4

    .line 112
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 114
    new-array v9, v0, [Landroidx/compose/ui/g0$d;

    .line 116
    invoke-direct {v5, v9, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 119
    :cond_4
    if-eqz v4, :cond_5

    .line 121
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 124
    move-object v4, v3

    .line 125
    :cond_5
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 128
    :cond_6
    :goto_3
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 131
    move-result-object v6

    .line 132
    goto :goto_2

    .line 133
    :cond_7
    if-ne v8, v7, :cond_8

    .line 135
    goto :goto_1

    .line 136
    :cond_8
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 139
    move-result-object v4

    .line 140
    goto :goto_1

    .line 141
    :cond_9
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 144
    move-result-object v1

    .line 145
    goto :goto_0

    .line 146
    :cond_a
    :goto_4
    return v2
.end method

.method protected final k6()Lo0/e;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->H:Lo0/e;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lo0/e;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1, v1, v1, v1}, Lo0/e;-><init>(FFFF)V

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/node/m1;->H:Lo0/e;

    .line 13
    :cond_0
    return-object v0
.end method

.method protected final k7(J)Z
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    const-wide v1, 0xffffffffL

    .line 15
    and-long/2addr p1, v1

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result p1

    .line 21
    const/4 p2, 0x0

    .line 22
    cmpl-float v1, v0, p2

    .line 24
    if-ltz v1, :cond_0

    .line 26
    cmpl-float p2, p1, p2

    .line 28
    if-ltz p2, :cond_0

    .line 30
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 33
    move-result p2

    .line 34
    int-to-float p2, p2

    .line 35
    cmpg-float p2, v0, p2

    .line 37
    if-gez p2, :cond_0

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 42
    move-result p2

    .line 43
    int-to-float p2, p2

    .line 44
    cmpg-float p1, p1, p2

    .line 46
    if-gez p1, :cond_0

    .line 48
    const/4 p1, 0x1

    .line 49
    return p1

    .line 50
    :cond_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method

.method public l2()Landroidx/compose/ui/node/b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->b()Landroidx/compose/ui/node/b;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final m7()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/compose/ui/node/m1;->C:F

    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 10
    if-gtz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->m7()Z

    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method protected final n8(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/t2;
    .locals 0
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/t2;",
            ">;)",
            "Landroidx/compose/ui/layout/t2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/t2;->J1(J)V

    .line 4
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroidx/compose/ui/layout/t2;

    .line 10
    return-object p1
.end method

.method public o(J)J
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/input/pointer/u0;->o(J)J

    .line 23
    move-result-wide p1

    .line 24
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0, p1, p2}, Landroidx/compose/ui/node/m1;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 31
    move-result-wide p1

    .line 32
    return-wide p1
.end method

.method public final p7()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->H()V

    .line 12
    return-void
.end method

.method public q2()Landroidx/compose/ui/node/u0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->v:Landroidx/compose/ui/node/m1;

    .line 3
    return-object v0
.end method

.method public final q5()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->u:Z

    .line 3
    return v0
.end method

.method public abstract q6()Landroidx/compose/ui/g0$d;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final s5()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->t:Z

    .line 3
    return v0
.end method

.method public s9(JZ)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, p1, p2, v1}, Landroidx/compose/ui/node/y1;->j(JZ)J

    .line 9
    move-result-wide p1

    .line 10
    :cond_0
    if-nez p3, :cond_1

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->M0()Z

    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_1

    .line 18
    return-wide p1

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 22
    move-result-wide v0

    .line 23
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/s;->e(JJ)J

    .line 26
    move-result-wide p1

    .line 27
    return-wide p1
.end method

.method public t7()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/node/y1;->invalidate()V

    .line 8
    :cond_0
    return-void
.end method

.method public final t8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V
    .locals 8
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/layer/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/layer/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->q1()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 8
    move-result-wide v3

    .line 9
    move-object v2, p0

    .line 10
    move v5, p3

    .line 11
    move-object v6, p4

    .line 12
    move-object v7, p5

    .line 13
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/node/m1;->q8(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 16
    return-void
.end method

.method public final u6()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->Q:Z

    .line 3
    return v0
.end method

.method public final u7()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->y8()V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->Y7()V

    .line 17
    :cond_0
    return-void
.end method

.method public final u9()Lo0/j;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 15
    move-result-object v0

    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->k6()Lo0/e;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->j6()J

    .line 28
    move-result-wide v2

    .line 29
    invoke-virtual {p0, v2, v3}, Landroidx/compose/ui/node/m1;->J4(J)J

    .line 32
    move-result-wide v2

    .line 33
    const/16 v4, 0x20

    .line 35
    shr-long v4, v2, v4

    .line 37
    long-to-int v4, v4

    .line 38
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result v5

    .line 42
    neg-float v5, v5

    .line 43
    invoke-virtual {v1, v5}, Lo0/e;->D(F)V

    .line 46
    const-wide v5, 0xffffffffL

    .line 51
    and-long/2addr v2, v5

    .line 52
    long-to-int v2, v2

    .line 53
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    move-result v3

    .line 57
    neg-float v3, v3

    .line 58
    invoke-virtual {v1, v3}, Lo0/e;->F(F)V

    .line 61
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->Z()I

    .line 64
    move-result v3

    .line 65
    int-to-float v3, v3

    .line 66
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 69
    move-result v4

    .line 70
    add-float/2addr v4, v3

    .line 71
    invoke-virtual {v1, v4}, Lo0/e;->E(F)V

    .line 74
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t0()I

    .line 77
    move-result v3

    .line 78
    int-to-float v3, v3

    .line 79
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 82
    move-result v2

    .line 83
    add-float/2addr v2, v3

    .line 84
    invoke-virtual {v1, v2}, Lo0/e;->C(F)V

    .line 87
    move-object v2, p0

    .line 88
    :goto_0
    if-eq v2, v0, :cond_2

    .line 90
    const/4 v3, 0x0

    .line 91
    const/4 v4, 0x1

    .line 92
    invoke-virtual {v2, v1, v3, v4}, Landroidx/compose/ui/node/m1;->v8(Lo0/e;ZZ)V

    .line 95
    invoke-virtual {v1}, Lo0/e;->w()Z

    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_1

    .line 101
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 103
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 109
    move-result-object v0

    .line 110
    return-object v0

    .line 111
    :cond_1
    iget-object v2, v2, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 113
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 116
    goto :goto_0

    .line 117
    :cond_2
    invoke-static {v1}, Lo0/f;->d(Lo0/e;)Lo0/j;

    .line 120
    move-result-object v0

    .line 121
    return-object v0
.end method

.method public final v5()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/m1;->M:Z

    .line 3
    return v0
.end method

.method public final v6()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->v:Landroidx/compose/ui/node/m1;

    .line 3
    return-object v0
.end method

.method public final v8(Lo0/e;ZZ)V
    .locals 11
    .param p1    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    const/16 v3, 0x20

    .line 10
    if-eqz v0, :cond_3

    .line 12
    iget-boolean v4, p0, Landroidx/compose/ui/node/m1;->y:Z

    .line 14
    if-eqz v4, :cond_2

    .line 16
    if-eqz p3, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->j6()J

    .line 21
    move-result-wide p2

    .line 22
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/node/m1;->G4(Lo0/e;J)J

    .line 25
    move-result-wide v4

    .line 26
    shr-long v6, v4, v3

    .line 28
    long-to-int v6, v6

    .line 29
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 32
    move-result v6

    .line 33
    and-long/2addr v4, v1

    .line 34
    long-to-int v4, v4

    .line 35
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    move-result v4

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 42
    move-result-wide v7

    .line 43
    shr-long v9, v7, v3

    .line 45
    long-to-int v5, v9

    .line 46
    and-long/2addr v7, v1

    .line 47
    long-to-int v7, v7

    .line 48
    int-to-float v5, v5

    .line 49
    shr-long v8, p2, v3

    .line 51
    long-to-int v8, v8

    .line 52
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    move-result v9

    .line 56
    add-float/2addr v9, v5

    .line 57
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 60
    move-result v8

    .line 61
    add-float/2addr v8, v6

    .line 62
    invoke-static {v5, v8}, Ljava/lang/Math;->max(FF)F

    .line 65
    move-result v5

    .line 66
    invoke-static {v9, v5}, Ljava/lang/Math;->min(FF)F

    .line 69
    move-result v5

    .line 70
    int-to-float v7, v7

    .line 71
    and-long/2addr p2, v1

    .line 72
    long-to-int p2, p2

    .line 73
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 76
    move-result p3

    .line 77
    add-float/2addr p3, v7

    .line 78
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 81
    move-result p2

    .line 82
    add-float/2addr p2, v4

    .line 83
    invoke-static {v7, p2}, Ljava/lang/Math;->max(FF)F

    .line 86
    move-result p2

    .line 87
    invoke-static {p3, p2}, Ljava/lang/Math;->min(FF)F

    .line 90
    move-result p2

    .line 91
    invoke-virtual {p1, v6, v4, v5, p2}, Lo0/e;->v(FFFF)V

    .line 94
    goto :goto_0

    .line 95
    :cond_0
    if-eqz p2, :cond_1

    .line 97
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 100
    move-result-wide p2

    .line 101
    shr-long/2addr p2, v3

    .line 102
    long-to-int p2, p2

    .line 103
    int-to-float p2, p2

    .line 104
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->u1()J

    .line 107
    move-result-wide v4

    .line 108
    and-long/2addr v4, v1

    .line 109
    long-to-int p3, v4

    .line 110
    int-to-float p3, p3

    .line 111
    const/4 v4, 0x0

    .line 112
    invoke-virtual {p1, v4, v4, p2, p3}, Lo0/e;->v(FFFF)V

    .line 115
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lo0/e;->w()Z

    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_2

    .line 121
    return-void

    .line 122
    :cond_2
    const/4 p2, 0x0

    .line 123
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/node/y1;->h(Lo0/e;Z)V

    .line 126
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 129
    move-result-wide p2

    .line 130
    shr-long/2addr p2, v3

    .line 131
    long-to-int p2, p2

    .line 132
    invoke-virtual {p1}, Lo0/e;->k()F

    .line 135
    move-result p3

    .line 136
    int-to-float p2, p2

    .line 137
    add-float/2addr p3, p2

    .line 138
    invoke-virtual {p1, p3}, Lo0/e;->D(F)V

    .line 141
    invoke-virtual {p1}, Lo0/e;->n()F

    .line 144
    move-result p3

    .line 145
    add-float/2addr p3, p2

    .line 146
    invoke-virtual {p1, p3}, Lo0/e;->E(F)V

    .line 149
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->L2()J

    .line 152
    move-result-wide p2

    .line 153
    and-long/2addr p2, v1

    .line 154
    long-to-int p2, p2

    .line 155
    invoke-virtual {p1}, Lo0/e;->p()F

    .line 158
    move-result p3

    .line 159
    int-to-float p2, p2

    .line 160
    add-float/2addr p3, p2

    .line 161
    invoke-virtual {p1, p3}, Lo0/e;->F(F)V

    .line 164
    invoke-virtual {p1}, Lo0/e;->c()F

    .line 167
    move-result p3

    .line 168
    add-float/2addr p3, p2

    .line 169
    invoke-virtual {p1, p3}, Lo0/e;->C(F)V

    .line 172
    return-void
.end method

.method public w0(Landroidx/compose/ui/layout/j0;J)J
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/compose/ui/node/m1;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 5
    move-result-wide p1

    .line 6
    return-wide p1
.end method

.method public final x0()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->p7()V

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 17
    return-object v0
.end method

.method public y2()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->D:Landroidx/compose/ui/layout/g1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final y6()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->w:Landroidx/compose/ui/node/m1;

    .line 3
    return-object v0
.end method

.method public final y8()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->Q1:Landroidx/compose/ui/node/y1;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iput-object v1, p0, Landroidx/compose/ui/node/m1;->p2:Landroidx/compose/ui/graphics/layer/c;

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    const/4 v2, 0x2

    .line 14
    invoke-static {p0, v1, v0, v2, v1}, Landroidx/compose/ui/node/m1;->P9(Landroidx/compose/ui/node/m1;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 20
    move-result-object v2

    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-static {v2, v0, v3, v1}, Landroidx/compose/ui/node/l0;->X1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V

    .line 25
    :cond_1
    return-void
.end method

.method public z()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1;->q6()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public z2()Landroidx/compose/ui/layout/g1;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1;->D:Landroidx/compose/ui/layout/g1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "Asking for measurement result of unmeasured layout modifier"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method
