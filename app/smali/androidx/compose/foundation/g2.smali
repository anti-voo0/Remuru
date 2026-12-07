.class final Landroidx/compose/foundation/g2;
.super Landroidx/compose/foundation/d;
.source "Clickable.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/g2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,2354:1\n88#2:2355\n35#2,5:2356\n89#2:2361\n35#2,5:2362\n88#2:2367\n35#2,5:2368\n89#2:2373\n103#2:2374\n35#2,5:2375\n104#2:2380\n88#2:2381\n35#2,5:2382\n89#2:2387\n35#2,5:2388\n88#2:2393\n35#2,5:2394\n89#2:2399\n103#2:2400\n35#2,5:2401\n104#2:2406\n103#2:2407\n35#2,5:2408\n104#2:2413\n103#2:2414\n35#2,5:2415\n104#2:2420\n103#2:2421\n35#2,5:2422\n104#2:2427\n397#3,3:2428\n354#3,6:2431\n364#3,3:2438\n367#3,9:2442\n400#3:2451\n397#3,3:2452\n354#3,6:2455\n364#3,3:2462\n367#3,9:2466\n400#3:2475\n1399#4:2437\n1270#4:2441\n1399#4:2461\n1270#4:2465\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n*L\n1168#1:2355\n1168#1:2356,5\n1168#1:2361\n1178#1:2362,5\n1183#1:2367\n1183#1:2368,5\n1183#1:2373\n1203#1:2374\n1203#1:2375,5\n1203#1:2380\n1210#1:2381\n1210#1:2382,5\n1210#1:2387\n1223#1:2388,5\n1228#1:2393\n1228#1:2394,5\n1228#1:2399\n1394#1:2400\n1394#1:2401,5\n1394#1:2406\n1405#1:2407\n1405#1:2408,5\n1405#1:2413\n1434#1:2414\n1434#1:2415,5\n1434#1:2420\n1447#1:2421\n1447#1:2422,5\n1447#1:2427\n1668#1:2428,3\n1668#1:2431,6\n1668#1:2438,3\n1668#1:2442,9\n1668#1:2451\n1672#1:2452,3\n1672#1:2455,6\n1672#1:2462,3\n1672#1:2466,9\n1672#1:2475\n1668#1:2437\n1668#1:2441\n1672#1:2461\n1672#1:2465\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\'\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0084\u0001B\u007f\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00101\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0002\u00a2\u0006\u0004\u00083\u0010.J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u00087\u00100J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016\u00a2\u0006\u0004\u00089\u0010:J\'\u0010=\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010<\u001a\u00020;2\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u001f\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020+2\u0006\u0010<\u001a\u00020;H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008B\u00100J\u000f\u0010C\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008C\u00100J}\u0010D\u001a\u00020\u00042\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008D\u0010EJ\u0013\u0010G\u001a\u00020\u0004*\u00020FH\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010J\u001a\u00020\n2\u0006\u0010?\u001a\u00020IH\u0014\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010L\u001a\u00020\n2\u0006\u0010?\u001a\u00020IH\u0014\u00a2\u0006\u0004\u0008L\u0010KJ\u000f\u0010M\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008M\u00100J\u000f\u0010N\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008N\u00100R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u001e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010RR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010W\"\u0004\u0008X\u00106R\u001a\u0010]\u001a\u0008\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u001a\u0010`\u001a\u0008\u0012\u0004\u0012\u00020^0Y8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010\\R\u001a\u0010c\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008a\u0010U\u0012\u0004\u0008b\u00100R\u0018\u0010f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010hR\u0016\u0010m\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010UR\u0016\u0010o\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010UR\u0016\u0010r\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008p\u0010qR\u0016\u0010t\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008s\u0010UR\u0018\u0010w\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008x\u0010hR\u0018\u0010{\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008z\u0010hR\u0016\u0010}\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008|\u0010UR\u0016\u0010\u007f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008~\u0010UR\u0018\u0010\u0081\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0080\u0001\u0010qR\u0018\u0010\u0083\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0082\u0001\u0010U\u00a8\u0006\u0085\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/g2;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/foundation/d;",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "",
        "onLongClickLabel",
        "onLongClick",
        "onDoubleClick",
        "",
        "hapticFeedbackEnabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/foundation/e4;",
        "indicationNodeFactory",
        "useLocalIndication",
        "enabled",
        "onClickLabel",
        "Landroidx/compose/ui/semantics/n;",
        "role",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/input/pointer/f0;",
        "down",
        "zd",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "Ls0/f;",
        "Ad",
        "(Ls0/f;)V",
        "",
        "uptimeMillis",
        "downChange",
        "Dd",
        "(JLandroidx/compose/ui/input/pointer/f0;)V",
        "Ed",
        "(JLs0/f;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "Cd",
        "(Landroidx/compose/ui/input/pointer/s;J)V",
        "Ls0/c;",
        "indirectPointerEvent",
        "Bd",
        "(Ls0/c;)V",
        "yd",
        "()V",
        "vd",
        "(Landroidx/compose/ui/input/pointer/s;)V",
        "wd",
        "indirectPointer",
        "ud",
        "(Z)V",
        "Gd",
        "Landroidx/compose/ui/input/pointer/c1;",
        "Fc",
        "()Landroidx/compose/ui/input/pointer/c1;",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "event",
        "v8",
        "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V",
        "s4",
        "Ba",
        "Id",
        "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "Dc",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Landroidx/compose/ui/input/key/c;",
        "Zc",
        "(Landroid/view/KeyEvent;)Z",
        "ad",
        "Yc",
        "Rb",
        "Q1",
        "Ljava/lang/String;",
        "p2",
        "Lkotlin/jvm/functions/Function0;",
        "w2",
        "x2",
        "Z",
        "xd",
        "()Z",
        "Hd",
        "Landroidx/collection/h2;",
        "Lkotlinx/coroutines/m2;",
        "y2",
        "Landroidx/collection/h2;",
        "longKeyPressJobs",
        "Landroidx/compose/foundation/g2$a;",
        "z2",
        "doubleKeyClickStates",
        "A2",
        "Fd",
        "isSuspendingPointerInputEnabled",
        "B2",
        "Landroidx/compose/ui/input/pointer/f0;",
        "downEvent",
        "C2",
        "Lkotlinx/coroutines/m2;",
        "longPressJob",
        "D2",
        "tapJob",
        "E2",
        "isSecondTap",
        "F2",
        "longPressTriggered",
        "G2",
        "J",
        "firstTapUpTime",
        "H2",
        "ignoreNextUp",
        "I2",
        "Ls0/f;",
        "indirectDownEvent",
        "J2",
        "indirectLongPressJob",
        "K2",
        "indirectTapJob",
        "L2",
        "indirectIsSecondTap",
        "M2",
        "indirectLongPressTriggered",
        "N2",
        "indirectFirstTapUpTime",
        "O2",
        "indirectIgnoreNextUp",
        "a",
        "foundation"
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
        "SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,2354:1\n88#2:2355\n35#2,5:2356\n89#2:2361\n35#2,5:2362\n88#2:2367\n35#2,5:2368\n89#2:2373\n103#2:2374\n35#2,5:2375\n104#2:2380\n88#2:2381\n35#2,5:2382\n89#2:2387\n35#2,5:2388\n88#2:2393\n35#2,5:2394\n89#2:2399\n103#2:2400\n35#2,5:2401\n104#2:2406\n103#2:2407\n35#2,5:2408\n104#2:2413\n103#2:2414\n35#2,5:2415\n104#2:2420\n103#2:2421\n35#2,5:2422\n104#2:2427\n397#3,3:2428\n354#3,6:2431\n364#3,3:2438\n367#3,9:2442\n400#3:2451\n397#3,3:2452\n354#3,6:2455\n364#3,3:2462\n367#3,9:2466\n400#3:2475\n1399#4:2437\n1270#4:2441\n1399#4:2461\n1270#4:2465\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n*L\n1168#1:2355\n1168#1:2356,5\n1168#1:2361\n1178#1:2362,5\n1183#1:2367\n1183#1:2368,5\n1183#1:2373\n1203#1:2374\n1203#1:2375,5\n1203#1:2380\n1210#1:2381\n1210#1:2382,5\n1210#1:2387\n1223#1:2388,5\n1228#1:2393\n1228#1:2394,5\n1228#1:2399\n1394#1:2400\n1394#1:2401,5\n1394#1:2406\n1405#1:2407\n1405#1:2408,5\n1405#1:2413\n1434#1:2414\n1434#1:2415,5\n1434#1:2420\n1447#1:2421\n1447#1:2422,5\n1447#1:2427\n1668#1:2428,3\n1668#1:2431,6\n1668#1:2438,3\n1668#1:2442,9\n1668#1:2451\n1672#1:2452,3\n1672#1:2455,6\n1672#1:2462,3\n1672#1:2466,9\n1672#1:2475\n1668#1:2437\n1668#1:2441\n1672#1:2461\n1672#1:2465\n*E\n"
    }
.end annotation


# instance fields
.field private final A2:Z

.field private B2:Landroidx/compose/ui/input/pointer/f0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private C2:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private D2:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private E2:Z

.field private F2:Z

.field private G2:J

.field private H2:Z

.field private I2:Ls0/f;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private J2:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private K2:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private L2:Z

.field private M2:Z

.field private N2:J

.field private O2:Z

.field private Q1:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private p2:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private w2:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private x2:Z

.field private final y2:Landroidx/collection/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h2<",
            "Lkotlinx/coroutines/m2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final z2:Landroidx/collection/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h2<",
            "Landroidx/compose/foundation/g2$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/semantics/n;",
            ")V"
        }
    .end annotation

    .prologue
    const/4 v8, 0x0

    move-object v0, p0

    move-object v7, p1

    move-object v1, p6

    move-object/from16 v2, p7

    move/from16 v3, p8

    move/from16 v4, p9

    move-object/from16 v5, p10

    move-object/from16 v6, p11

    .line 2
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/d;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/g2;->Q1:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-boolean p5, p0, Landroidx/compose/foundation/g2;->x2:Z

    .line 7
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 8
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 9
    sget-boolean p1, Landroidx/compose/foundation/k2;->m:Z

    xor-int/lit8 p1, p1, 0x1

    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->A2:Z

    const-wide/16 p1, -0x1

    .line 10
    iput-wide p1, p0, Landroidx/compose/foundation/g2;->G2:J

    .line 11
    iput-wide p1, p0, Landroidx/compose/foundation/g2;->N2:J

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p11}, Landroidx/compose/foundation/g2;-><init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;)V

    return-void
.end method

.method private final Ad(Ls0/f;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Ls0/f;->a()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-interface {v0}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 21
    move-result v0

    .line 22
    if-ne v0, v2, :cond_2

    .line 24
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroidx/compose/ui/platform/l5;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-virtual {p1}, Ls0/f;->i()J

    .line 40
    move-result-wide v3

    .line 41
    iget-wide v5, p0, Landroidx/compose/foundation/g2;->N2:J

    .line 43
    sub-long/2addr v3, v5

    .line 44
    const-wide/16 v5, 0x28

    .line 46
    cmp-long v0, v3, v5

    .line 48
    if-gez v0, :cond_0

    .line 50
    iput-boolean v2, p0, Landroidx/compose/foundation/g2;->O2:Z

    .line 52
    return-void

    .line 53
    :cond_0
    iput-boolean v2, p0, Landroidx/compose/foundation/g2;->L2:Z

    .line 55
    iget-object v0, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 57
    if-eqz v0, :cond_1

    .line 59
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 62
    :cond_1
    iput-object v1, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 64
    :cond_2
    const/4 v0, 0x0

    .line 65
    iput-boolean v0, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 67
    sget-boolean v0, Landroidx/compose/foundation/k2;->j:Z

    .line 69
    if-eqz v0, :cond_3

    .line 71
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/d;->Uc(Ls0/f;)V

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-virtual {p1}, Ls0/f;->c()J

    .line 78
    move-result-wide v3

    .line 79
    invoke-virtual {p0, v3, v4, v2}, Landroidx/compose/foundation/d;->Vc(JZ)V

    .line 82
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 84
    if-eqz p1, :cond_4

    .line 86
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 89
    move-result-object v2

    .line 90
    new-instance v5, Landroidx/compose/foundation/g2$d;

    .line 92
    invoke-direct {v5, p0, v1}, Landroidx/compose/foundation/g2$d;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

    .line 95
    const/4 v3, 0x0

    .line 96
    const/4 v4, 0x0

    .line 97
    const/4 v6, 0x3

    .line 98
    const/4 v7, 0x0

    .line 99
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, Landroidx/compose/foundation/g2;->J2:Lkotlinx/coroutines/m2;

    .line 105
    :cond_4
    return-void
.end method

.method private final Bd(Ls0/c;)V
    .locals 9

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/platform/l5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/platform/l5;->g()F

    .line 14
    move-result v0

    .line 15
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 18
    move-result-object p1

    .line 19
    move-object v1, p1

    .line 20
    check-cast v1, Ljava/util/Collection;

    .line 22
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    move v3, v2

    .line 28
    :goto_0
    if-ge v3, v1, :cond_3

    .line 30
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v4

    .line 34
    check-cast v4, Ls0/f;

    .line 36
    invoke-virtual {v4}, Ls0/f;->c()J

    .line 39
    move-result-wide v5

    .line 40
    iget-object v7, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 42
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 45
    invoke-virtual {v7}, Ls0/f;->c()J

    .line 48
    move-result-wide v7

    .line 49
    invoke-static {v5, v6, v7, v8}, Lo0/g;->v(JJ)J

    .line 52
    move-result-wide v5

    .line 53
    invoke-static {v5, v6}, Lo0/g;->m(J)F

    .line 56
    move-result v5

    .line 57
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 60
    move-result v5

    .line 61
    cmpl-float v5, v5, v0

    .line 63
    const/4 v6, 0x1

    .line 64
    if-lez v5, :cond_0

    .line 66
    move v5, v6

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    move v5, v2

    .line 69
    :goto_1
    invoke-virtual {v4}, Ls0/f;->j()Z

    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_2

    .line 75
    if-eqz v5, :cond_1

    .line 77
    goto :goto_2

    .line 78
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    :goto_2
    invoke-direct {p0, v6}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 84
    :cond_3
    return-void
.end method

.method private final Cd(Landroidx/compose/ui/input/pointer/s;J)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0, p2, p3}, Landroidx/compose/foundation/d;->Nc(J)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Ljava/util/Collection;

    .line 12
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v3

    .line 18
    :goto_0
    if-ge v4, v2, :cond_2

    .line 20
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 26
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 29
    move-result v6

    .line 30
    if-nez v6, :cond_1

    .line 32
    invoke-static {v5, p2, p3, v0, v1}, Landroidx/compose/ui/input/pointer/t;->j(Landroidx/compose/ui/input/pointer/f0;JJ)Z

    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    :goto_1
    invoke-direct {p0, v3}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 45
    :cond_2
    return-void
.end method

.method private final Dd(JLandroidx/compose/ui/input/pointer/f0;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->H2:Z

    .line 11
    if-nez v0, :cond_2

    .line 13
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 16
    move-result-wide v3

    .line 17
    invoke-virtual {p0, v3, v4, v1}, Landroidx/compose/foundation/d;->Sc(JZ)V

    .line 20
    iput-wide p1, p0, Landroidx/compose/foundation/g2;->G2:J

    .line 22
    iget-boolean p1, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 24
    if-nez p1, :cond_2

    .line 26
    iget-boolean p1, p0, Landroidx/compose/foundation/g2;->E2:Z

    .line 28
    if-eqz p1, :cond_0

    .line 30
    iget-object p1, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 32
    if-eqz p1, :cond_2

    .line 34
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 40
    if-eqz p1, :cond_1

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 45
    move-result-object v3

    .line 46
    new-instance v6, Landroidx/compose/foundation/g2$e;

    .line 48
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/g2$e;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

    .line 51
    const/4 v7, 0x3

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v5, 0x0

    .line 55
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Oc()Lkotlin/jvm/functions/Function0;

    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 69
    :cond_2
    :goto_0
    iput-object v2, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 71
    iput-boolean v1, p0, Landroidx/compose/foundation/g2;->H2:Z

    .line 73
    iput-boolean v1, p0, Landroidx/compose/foundation/g2;->E2:Z

    .line 75
    iget-object p1, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 77
    if-eqz p1, :cond_3

    .line 79
    const/4 p2, 0x1

    .line 80
    invoke-static {p1, v2, p2, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 83
    :cond_3
    iput-object v2, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 85
    iput-boolean v1, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 87
    return-void
.end method

.method private final Ed(JLs0/f;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->O2:Z

    .line 11
    if-nez v0, :cond_2

    .line 13
    invoke-virtual {p3}, Ls0/f;->c()J

    .line 16
    move-result-wide v3

    .line 17
    invoke-virtual {p0, v3, v4, v1}, Landroidx/compose/foundation/d;->Sc(JZ)V

    .line 20
    iput-wide p1, p0, Landroidx/compose/foundation/g2;->N2:J

    .line 22
    iget-boolean p1, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 24
    if-nez p1, :cond_2

    .line 26
    iget-boolean p1, p0, Landroidx/compose/foundation/g2;->L2:Z

    .line 28
    if-eqz p1, :cond_0

    .line 30
    iget-object p1, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 32
    if-eqz p1, :cond_2

    .line 34
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 40
    if-eqz p1, :cond_1

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 45
    move-result-object v3

    .line 46
    new-instance v6, Landroidx/compose/foundation/g2$f;

    .line 48
    invoke-direct {v6, p0, v2}, Landroidx/compose/foundation/g2$f;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

    .line 51
    const/4 v7, 0x3

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v5, 0x0

    .line 55
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Oc()Lkotlin/jvm/functions/Function0;

    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 69
    :cond_2
    :goto_0
    iput-object v2, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 71
    const/4 p1, 0x0

    .line 72
    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->O2:Z

    .line 74
    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->L2:Z

    .line 76
    iget-object p2, p0, Landroidx/compose/foundation/g2;->J2:Lkotlinx/coroutines/m2;

    .line 78
    if-eqz p2, :cond_3

    .line 80
    invoke-static {p2, v2, v1, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 83
    :cond_3
    iput-object v2, p0, Landroidx/compose/foundation/g2;->J2:Lkotlinx/coroutines/m2;

    .line 85
    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 87
    return-void
.end method

.method private static synthetic Fd()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final Gd()V
    .locals 24

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 5
    iget-object v2, v1, Landroidx/collection/e1;->c:[Ljava/lang/Object;

    .line 7
    iget-object v3, v1, Landroidx/collection/e1;->a:[J

    .line 9
    array-length v4, v3

    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 12
    const/4 v9, 0x7

    .line 13
    const/4 v10, 0x0

    .line 14
    const/4 v13, 0x1

    .line 15
    const/16 v14, 0x8

    .line 17
    const/4 v15, 0x0

    .line 18
    if-ltz v4, :cond_3

    .line 20
    move v5, v15

    .line 21
    const-wide/16 v16, 0x80

    .line 23
    const-wide/16 v18, 0xff

    .line 25
    :goto_0
    aget-wide v7, v3, v5

    .line 27
    const-wide v20, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 32
    not-long v11, v7

    .line 33
    shl-long/2addr v11, v9

    .line 34
    and-long/2addr v11, v7

    .line 35
    and-long v11, v11, v20

    .line 37
    cmp-long v6, v11, v20

    .line 39
    if-eqz v6, :cond_2

    .line 41
    sub-int v6, v5, v4

    .line 43
    not-int v6, v6

    .line 44
    ushr-int/lit8 v6, v6, 0x1f

    .line 46
    rsub-int/lit8 v6, v6, 0x8

    .line 48
    move v11, v15

    .line 49
    :goto_1
    if-ge v11, v6, :cond_1

    .line 51
    and-long v22, v7, v18

    .line 53
    cmp-long v12, v22, v16

    .line 55
    if-gez v12, :cond_0

    .line 57
    shl-int/lit8 v12, v5, 0x3

    .line 59
    add-int/2addr v12, v11

    .line 60
    aget-object v12, v2, v12

    .line 62
    check-cast v12, Lkotlinx/coroutines/m2;

    .line 64
    invoke-static {v12, v10, v13, v10}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 67
    :cond_0
    shr-long/2addr v7, v14

    .line 68
    add-int/lit8 v11, v11, 0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    if-ne v6, v14, :cond_4

    .line 73
    :cond_2
    if-eq v5, v4, :cond_4

    .line 75
    add-int/lit8 v5, v5, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    const-wide/16 v16, 0x80

    .line 80
    const-wide/16 v18, 0xff

    .line 82
    const-wide v20, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 87
    :cond_4
    invoke-virtual {v1}, Landroidx/collection/h2;->P()V

    .line 90
    iget-object v1, v0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 92
    iget-object v2, v1, Landroidx/collection/e1;->c:[Ljava/lang/Object;

    .line 94
    iget-object v3, v1, Landroidx/collection/e1;->a:[J

    .line 96
    array-length v4, v3

    .line 97
    add-int/lit8 v4, v4, -0x2

    .line 99
    if-ltz v4, :cond_8

    .line 101
    move v5, v15

    .line 102
    :goto_2
    aget-wide v6, v3, v5

    .line 104
    not-long v11, v6

    .line 105
    shl-long/2addr v11, v9

    .line 106
    and-long/2addr v11, v6

    .line 107
    and-long v11, v11, v20

    .line 109
    cmp-long v8, v11, v20

    .line 111
    if-eqz v8, :cond_7

    .line 113
    sub-int v8, v5, v4

    .line 115
    not-int v8, v8

    .line 116
    ushr-int/lit8 v8, v8, 0x1f

    .line 118
    rsub-int/lit8 v8, v8, 0x8

    .line 120
    move v11, v15

    .line 121
    :goto_3
    if-ge v11, v8, :cond_6

    .line 123
    and-long v22, v6, v18

    .line 125
    cmp-long v12, v22, v16

    .line 127
    if-gez v12, :cond_5

    .line 129
    shl-int/lit8 v12, v5, 0x3

    .line 131
    add-int/2addr v12, v11

    .line 132
    aget-object v12, v2, v12

    .line 134
    check-cast v12, Landroidx/compose/foundation/g2$a;

    .line 136
    invoke-virtual {v12}, Landroidx/compose/foundation/g2$a;->b()Lkotlinx/coroutines/m2;

    .line 139
    move-result-object v12

    .line 140
    invoke-static {v12, v10, v13, v10}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 143
    :cond_5
    shr-long/2addr v6, v14

    .line 144
    add-int/lit8 v11, v11, 0x1

    .line 146
    goto :goto_3

    .line 147
    :cond_6
    if-ne v8, v14, :cond_8

    .line 149
    :cond_7
    if-eq v5, v4, :cond_8

    .line 151
    add-int/lit8 v5, v5, 0x1

    .line 153
    goto :goto_2

    .line 154
    :cond_8
    invoke-virtual {v1}, Landroidx/collection/h2;->P()V

    .line 157
    return-void
.end method

.method public static synthetic hd(Landroidx/compose/foundation/g2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/g2;->td(Landroidx/compose/foundation/g2;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static final synthetic id(Landroidx/compose/foundation/g2;)Landroidx/collection/h2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 3
    return-object p0
.end method

.method public static final synthetic jd(Landroidx/compose/foundation/g2;)Lkotlinx/coroutines/m2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 3
    return-object p0
.end method

.method public static final synthetic kd(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic ld(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic md(Landroidx/compose/foundation/g2;)Lkotlinx/coroutines/m2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 3
    return-object p0
.end method

.method public static final synthetic nd(Landroidx/compose/foundation/g2;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/g2;->J2:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public static final synthetic od(Landroidx/compose/foundation/g2;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 3
    return-void
.end method

.method public static final synthetic pd(Landroidx/compose/foundation/g2;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public static final synthetic qd(Landroidx/compose/foundation/g2;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public static final synthetic rd(Landroidx/compose/foundation/g2;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 3
    return-void
.end method

.method public static final synthetic sd(Landroidx/compose/foundation/g2;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method private static final td(Landroidx/compose/foundation/g2;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    const/4 p0, 0x1

    .line 9
    return p0
.end method

.method private final ud(Z)V
    .locals 6

    .prologue
    .line 1
    const-wide/16 v0, -0x1

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    iput-object v4, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 10
    iget-object v5, p0, Landroidx/compose/foundation/g2;->J2:Lkotlinx/coroutines/m2;

    .line 12
    if-eqz v5, :cond_0

    .line 14
    invoke-static {v5, v4, v2, v4}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 17
    :cond_0
    iput-object v4, p0, Landroidx/compose/foundation/g2;->J2:Lkotlinx/coroutines/m2;

    .line 19
    iget-object v5, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 21
    if-eqz v5, :cond_1

    .line 23
    invoke-static {v5, v4, v2, v4}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 26
    :cond_1
    iput-object v4, p0, Landroidx/compose/foundation/g2;->K2:Lkotlinx/coroutines/m2;

    .line 28
    iput-boolean v3, p0, Landroidx/compose/foundation/g2;->L2:Z

    .line 30
    iput-boolean v3, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 32
    iput-wide v0, p0, Landroidx/compose/foundation/g2;->N2:J

    .line 34
    iput-boolean v3, p0, Landroidx/compose/foundation/g2;->O2:Z

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iput-object v4, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 39
    iget-object v5, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 41
    if-eqz v5, :cond_3

    .line 43
    invoke-static {v5, v4, v2, v4}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 46
    :cond_3
    iput-object v4, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 48
    iget-object v5, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 50
    if-eqz v5, :cond_4

    .line 52
    invoke-static {v5, v4, v2, v4}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 55
    :cond_4
    iput-object v4, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 57
    iput-boolean v3, p0, Landroidx/compose/foundation/g2;->E2:Z

    .line 59
    iput-boolean v3, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 61
    iput-wide v0, p0, Landroidx/compose/foundation/g2;->G2:J

    .line 63
    iput-boolean v3, p0, Landroidx/compose/foundation/g2;->H2:Z

    .line 65
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/d;->Qc(Z)V

    .line 68
    return-void
.end method

.method private final vd(Landroidx/compose/ui/input/pointer/s;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Ljava/util/Collection;

    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    move v2, v1

    .line 22
    :goto_0
    if-ge v2, v0, :cond_1

    .line 24
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 30
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_0

    .line 36
    iget-object v4, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 44
    invoke-direct {p0, v1}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 47
    return-void

    .line 48
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method private final wd(Ls0/c;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Ljava/util/Collection;

    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_1

    .line 23
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ls0/f;

    .line 29
    invoke-virtual {v2}, Ls0/f;->j()Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 35
    iget-object v3, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_0

    .line 43
    const/4 p1, 0x1

    .line 44
    invoke-direct {p0, p1}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 47
    return-void

    .line 48
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method private final yd()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 3
    if-nez v0, :cond_3

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 13
    if-eqz v0, :cond_3

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 24
    :cond_0
    iput-object v2, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 26
    iget-object v0, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 33
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->x2:Z

    .line 35
    if-eqz v0, :cond_2

    .line 37
    invoke-static {}, Landroidx/compose/ui/platform/o1;->s()Landroidx/compose/runtime/g6;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lq0/a;

    .line 47
    sget-object v2, Lq0/b;->b:Lq0/b$a;

    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    sget-object v2, Lq0/d;->a:Lq0/d;

    .line 54
    invoke-virtual {v2}, Lq0/d;->f()I

    .line 57
    move-result v2

    .line 58
    invoke-interface {v0, v2}, Lq0/a;->a(I)V

    .line 61
    :cond_2
    iput-boolean v1, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 63
    :cond_3
    return-void
.end method

.method private final zd(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-interface {v0}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v0, v2, :cond_2

    .line 24
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {p0, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroidx/compose/ui/platform/l5;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 40
    move-result-wide v3

    .line 41
    iget-wide v5, p0, Landroidx/compose/foundation/g2;->G2:J

    .line 43
    sub-long/2addr v3, v5

    .line 44
    const-wide/16 v5, 0x28

    .line 46
    cmp-long v0, v3, v5

    .line 48
    if-gez v0, :cond_0

    .line 50
    iput-boolean v2, p0, Landroidx/compose/foundation/g2;->H2:Z

    .line 52
    return-void

    .line 53
    :cond_0
    iput-boolean v2, p0, Landroidx/compose/foundation/g2;->E2:Z

    .line 55
    iget-object v0, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 57
    if-eqz v0, :cond_1

    .line 59
    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 62
    :cond_1
    iput-object v1, p0, Landroidx/compose/foundation/g2;->D2:Lkotlinx/coroutines/m2;

    .line 64
    :cond_2
    const/4 v0, 0x0

    .line 65
    iput-boolean v0, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 67
    sget-boolean v2, Landroidx/compose/foundation/k2;->j:Z

    .line 69
    if-eqz v2, :cond_3

    .line 71
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/d;->Tc(Landroidx/compose/ui/input/pointer/f0;)V

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 78
    move-result-wide v2

    .line 79
    invoke-virtual {p0, v2, v3, v0}, Landroidx/compose/foundation/d;->Vc(JZ)V

    .line 82
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 84
    if-eqz p1, :cond_4

    .line 86
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 89
    move-result-object v2

    .line 90
    new-instance v5, Landroidx/compose/foundation/g2$c;

    .line 92
    invoke-direct {v5, p0, v1}, Landroidx/compose/foundation/g2$c;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

    .line 95
    const/4 v3, 0x0

    .line 96
    const/4 v4, 0x0

    .line 97
    const/4 v6, 0x3

    .line 98
    const/4 v7, 0x0

    .line 99
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 102
    move-result-object p1

    .line 103
    iput-object p1, p0, Landroidx/compose/foundation/g2;->C2:Lkotlinx/coroutines/m2;

    .line 105
    :cond_4
    return-void
.end method


# virtual methods
.method public Ba()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 5
    return-void
.end method

.method public Dc(Landroidx/compose/ui/semantics/k0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/g2;->Q1:Ljava/lang/String;

    .line 7
    new-instance v1, Landroidx/compose/foundation/f2;

    .line 9
    invoke-direct {v1, p0}, Landroidx/compose/foundation/f2;-><init>(Landroidx/compose/foundation/g2;)V

    .line 12
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/semantics/h0;->b1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 15
    :cond_0
    return-void
.end method

.method public Fc()Landroidx/compose/ui/input/pointer/c1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->A2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/foundation/g2$b;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/g2$b;-><init>(Landroidx/compose/foundation/g2;)V

    .line 10
    invoke-static {v0}, Landroidx/compose/ui/input/pointer/a1;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/input/pointer/c1;

    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public final Hd(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/g2;->x2:Z

    .line 3
    return-void
.end method

.method public final Id(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;)V
    .locals 3
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/e4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/semantics/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/e4;",
            "ZZ",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/semantics/n;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/g2;->Q1:Ljava/lang/String;

    .line 3
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p2, p0, Landroidx/compose/foundation/g2;->Q1:Ljava/lang/String;

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->i1()V

    .line 18
    :cond_0
    iget-object p2, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 20
    const/4 v0, 0x1

    .line 21
    const/4 v1, 0x0

    .line 22
    if-nez p2, :cond_1

    .line 24
    move p2, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move p2, v1

    .line 27
    :goto_0
    if-nez p3, :cond_2

    .line 29
    move v2, v0

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    move v2, v1

    .line 32
    :goto_1
    if-eq p2, v2, :cond_3

    .line 34
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Jc()V

    .line 37
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->i1()V

    .line 44
    move p2, v0

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    move p2, v1

    .line 47
    :goto_2
    iput-object p3, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 49
    iget-object p3, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 51
    if-nez p3, :cond_4

    .line 53
    move p3, v0

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    move p3, v1

    .line 56
    :goto_3
    if-nez p4, :cond_5

    .line 58
    move v2, v0

    .line 59
    goto :goto_4

    .line 60
    :cond_5
    move v2, v1

    .line 61
    :goto_4
    if-eq p3, v2, :cond_6

    .line 63
    move p2, v0

    .line 64
    :cond_6
    iput-object p4, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 66
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Mc()Z

    .line 69
    move-result p3

    .line 70
    if-eq p3, p8, :cond_7

    .line 72
    move p2, v0

    .line 73
    :cond_7
    move-object p3, p0

    .line 74
    move-object p4, p5

    .line 75
    move-object p5, p6

    .line 76
    move p6, p7

    .line 77
    move p7, p8

    .line 78
    move-object p8, p9

    .line 79
    move-object p9, p10

    .line 80
    move-object p10, p1

    .line 81
    invoke-virtual/range {p3 .. p10}, Landroidx/compose/foundation/d;->gd(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V

    .line 84
    if-eqz p2, :cond_8

    .line 86
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->ed()Lkotlin/Unit;

    .line 89
    invoke-direct {p0, v1}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 92
    invoke-direct {p0, v0}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 95
    :cond_8
    return-void
.end method

.method public Rb()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/g2;->Gd()V

    .line 4
    return-void
.end method

.method protected Yc()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/g2;->Gd()V

    .line 4
    return-void
.end method

.method protected Zc(Landroid/view/KeyEvent;)Z
    .locals 10
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 4
    move-result-wide v0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/g2;->p2:Lkotlin/jvm/functions/Function0;

    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 13
    invoke-virtual {p1, v0, v1}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    iget-object p1, p0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 24
    move-result-object v4

    .line 25
    new-instance v7, Landroidx/compose/foundation/g2$g;

    .line 27
    invoke-direct {v7, p0, v3}, Landroidx/compose/foundation/g2$g;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

    .line 30
    const/4 v8, 0x3

    .line 31
    const/4 v9, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {p1, v0, v1, v4}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 41
    move p1, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p1, 0x0

    .line 44
    :goto_0
    iget-object v4, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 46
    invoke-virtual {v4, v0, v1}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Landroidx/compose/foundation/g2$a;

    .line 52
    if-eqz v4, :cond_2

    .line 54
    invoke-virtual {v4}, Landroidx/compose/foundation/g2$a;->b()Lkotlinx/coroutines/m2;

    .line 57
    move-result-object v5

    .line 58
    invoke-interface {v5}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_1

    .line 64
    invoke-virtual {v4}, Landroidx/compose/foundation/g2$a;->b()Lkotlinx/coroutines/m2;

    .line 67
    move-result-object v5

    .line 68
    invoke-static {v5, v3, v2, v3}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 71
    invoke-virtual {v4}, Landroidx/compose/foundation/g2$a;->a()Z

    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_2

    .line 77
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Oc()Lkotlin/jvm/functions/Function0;

    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 84
    iget-object v2, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 86
    invoke-virtual {v2, v0, v1}, Landroidx/collection/h2;->e0(J)Ljava/lang/Object;

    .line 89
    return p1

    .line 90
    :cond_1
    iget-object v2, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 92
    invoke-virtual {v2, v0, v1}, Landroidx/collection/h2;->e0(J)Ljava/lang/Object;

    .line 95
    :cond_2
    return p1
.end method

.method protected ad(Landroid/view/KeyEvent;)Z
    .locals 11
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 4
    move-result-wide v0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 7
    invoke-virtual {p1, v0, v1}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz p1, :cond_2

    .line 16
    iget-object p1, p0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 18
    invoke-virtual {p1, v0, v1}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lkotlinx/coroutines/m2;

    .line 24
    if-eqz p1, :cond_1

    .line 26
    invoke-interface {p1}, Lkotlinx/coroutines/m2;->isActive()Z

    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_0

    .line 32
    invoke-static {p1, v3, v2, v3}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v4, v2

    .line 37
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/g2;->y2:Landroidx/collection/h2;

    .line 39
    invoke-virtual {p1, v0, v1}, Landroidx/collection/h2;->e0(J)Ljava/lang/Object;

    .line 42
    :cond_2
    iget-object p1, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 44
    if-eqz p1, :cond_5

    .line 46
    iget-object p1, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 48
    invoke-virtual {p1, v0, v1}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_3

    .line 54
    if-nez v4, :cond_6

    .line 56
    iget-object p1, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 58
    new-instance v4, Landroidx/compose/foundation/g2$a;

    .line 60
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 63
    move-result-object v5

    .line 64
    new-instance v8, Landroidx/compose/foundation/g2$h;

    .line 66
    invoke-direct {v8, p0, v0, v1, v3}, Landroidx/compose/foundation/g2$h;-><init>(Landroidx/compose/foundation/g2;JLkotlin/coroutines/Continuation;)V

    .line 69
    const/4 v9, 0x3

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 76
    move-result-object v3

    .line 77
    invoke-direct {v4, v3}, Landroidx/compose/foundation/g2$a;-><init>(Lkotlinx/coroutines/m2;)V

    .line 80
    invoke-virtual {p1, v0, v1, v4}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    if-nez v4, :cond_4

    .line 86
    iget-object p1, p0, Landroidx/compose/foundation/g2;->w2:Lkotlin/jvm/functions/Function0;

    .line 88
    if-eqz p1, :cond_4

    .line 90
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 93
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/g2;->z2:Landroidx/collection/h2;

    .line 95
    invoke-virtual {p1, v0, v1}, Landroidx/collection/h2;->e0(J)Ljava/lang/Object;

    .line 98
    goto :goto_1

    .line 99
    :cond_5
    if-nez v4, :cond_6

    .line 101
    invoke-virtual {p0}, Landroidx/compose/foundation/d;->Oc()Lkotlin/jvm/functions/Function0;

    .line 104
    move-result-object p1

    .line 105
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 108
    :cond_6
    :goto_1
    return v2
.end method

.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 4
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/d;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 4
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->A2:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    goto/16 :goto_3

    .line 10
    :cond_0
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 12
    if-ne p2, v0, :cond_8

    .line 14
    iget-object p2, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 16
    const/4 v0, 0x0

    .line 17
    if-nez p2, :cond_1

    .line 19
    const/4 p2, 0x2

    .line 20
    const/4 p3, 0x0

    .line 21
    const/4 p4, 0x1

    .line 22
    invoke-static {p1, p4, v0, p2, p3}, Landroidx/compose/foundation/gestures/j5;->q(Landroidx/compose/ui/input/pointer/s;ZZILjava/lang/Object;)Z

    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_9

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 38
    invoke-direct {p0, p1}, Landroidx/compose/foundation/g2;->zd(Landroidx/compose/ui/input/pointer/f0;)V

    .line 41
    return-void

    .line 42
    :cond_1
    invoke-static {p1}, Landroidx/compose/foundation/gestures/k5;->b(Landroidx/compose/ui/input/pointer/s;)Z

    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_2

    .line 48
    invoke-direct {p0}, Landroidx/compose/foundation/g2;->yd()V

    .line 51
    :cond_2
    iget-boolean p2, p0, Landroidx/compose/foundation/g2;->F2:Z

    .line 53
    if-eqz p2, :cond_5

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 58
    move-result-object p2

    .line 59
    move-object p3, p2

    .line 60
    check-cast p3, Ljava/util/Collection;

    .line 62
    invoke-interface {p3}, Ljava/util/Collection;->size()I

    .line 65
    move-result p3

    .line 66
    move p4, v0

    .line 67
    :goto_0
    if-ge p4, p3, :cond_4

    .line 69
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 75
    invoke-static {v1}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_3

    .line 81
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 84
    move-result-object p1

    .line 85
    move-object p2, p1

    .line 86
    check-cast p2, Ljava/util/Collection;

    .line 88
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 91
    move-result p2

    .line 92
    :goto_1
    if-ge v0, p2, :cond_9

    .line 94
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    move-result-object p3

    .line 98
    check-cast p3, Landroidx/compose/ui/input/pointer/f0;

    .line 100
    invoke-virtual {p3}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 103
    add-int/lit8 v0, v0, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_3
    add-int/lit8 p4, p4, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 112
    move-result-object p1

    .line 113
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 119
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 122
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 125
    move-result-wide p1

    .line 126
    iget-object p3, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 128
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 131
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/g2;->Dd(JLandroidx/compose/ui/input/pointer/f0;)V

    .line 134
    return-void

    .line 135
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 138
    move-result-object p2

    .line 139
    move-object v1, p2

    .line 140
    check-cast v1, Ljava/util/Collection;

    .line 142
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 145
    move-result v1

    .line 146
    move v2, v0

    .line 147
    :goto_2
    if-ge v2, v1, :cond_7

    .line 149
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    move-result-object v3

    .line 153
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 155
    invoke-static {v3}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 158
    move-result v3

    .line 159
    if-nez v3, :cond_6

    .line 161
    invoke-direct {p0, p1, p3, p4}, Landroidx/compose/foundation/g2;->Cd(Landroidx/compose/ui/input/pointer/s;J)V

    .line 164
    return-void

    .line 165
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 167
    goto :goto_2

    .line 168
    :cond_7
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 171
    move-result-object p1

    .line 172
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 175
    move-result-object p1

    .line 176
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 178
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 181
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 184
    move-result-wide p1

    .line 185
    iget-object p3, p0, Landroidx/compose/foundation/g2;->B2:Landroidx/compose/ui/input/pointer/f0;

    .line 187
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 190
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/g2;->Dd(JLandroidx/compose/ui/input/pointer/f0;)V

    .line 193
    return-void

    .line 194
    :cond_8
    sget-object p3, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 196
    if-ne p2, p3, :cond_9

    .line 198
    invoke-direct {p0, p1}, Landroidx/compose/foundation/g2;->vd(Landroidx/compose/ui/input/pointer/s;)V

    .line 201
    :cond_9
    :goto_3
    return-void
.end method

.method public s4()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/foundation/d;->s4()V

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, v0}, Landroidx/compose/foundation/g2;->ud(Z)V

    .line 8
    return-void
.end method

.method public v8(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V
    .locals 4
    .param p1    # Ls0/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/foundation/d;->v8(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V

    .line 4
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 6
    if-ne p2, v0, :cond_7

    .line 8
    iget-object p2, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 10
    const/4 v0, 0x0

    .line 11
    if-nez p2, :cond_1

    .line 13
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 16
    move-result-object p2

    .line 17
    move-object v1, p2

    .line 18
    check-cast v1, Ljava/util/Collection;

    .line 20
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 23
    move-result v1

    .line 24
    move v2, v0

    .line 25
    :goto_0
    if-ge v2, v1, :cond_8

    .line 27
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ls0/f;

    .line 33
    invoke-static {v3}, Landroidx/compose/foundation/gestures/b3;->h(Ls0/f;)Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 42
    move-result-object p1

    .line 43
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ls0/f;

    .line 49
    invoke-direct {p0, p1}, Landroidx/compose/foundation/g2;->Ad(Ls0/f;)V

    .line 52
    return-void

    .line 53
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-boolean p2, p0, Landroidx/compose/foundation/g2;->M2:Z

    .line 58
    if-eqz p2, :cond_4

    .line 60
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 63
    move-result-object p2

    .line 64
    move-object v1, p2

    .line 65
    check-cast v1, Ljava/util/Collection;

    .line 67
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 70
    move-result v1

    .line 71
    move v2, v0

    .line 72
    :goto_1
    if-ge v2, v1, :cond_3

    .line 74
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Ls0/f;

    .line 80
    invoke-static {v3}, Landroidx/compose/foundation/a2;->h(Ls0/f;)Z

    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_2

    .line 86
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 89
    move-result-object p1

    .line 90
    move-object p2, p1

    .line 91
    check-cast p2, Ljava/util/Collection;

    .line 93
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 96
    move-result p2

    .line 97
    :goto_2
    if-ge v0, p2, :cond_8

    .line 99
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Ls0/f;

    .line 105
    invoke-virtual {v1}, Ls0/f;->a()V

    .line 108
    add-int/lit8 v0, v0, 0x1

    .line 110
    goto :goto_2

    .line 111
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 113
    goto :goto_1

    .line 114
    :cond_3
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 117
    move-result-object p1

    .line 118
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Ls0/f;

    .line 124
    invoke-virtual {p1}, Ls0/f;->a()V

    .line 127
    invoke-virtual {p1}, Ls0/f;->i()J

    .line 130
    move-result-wide p1

    .line 131
    iget-object v0, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 133
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 136
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/g2;->Ed(JLs0/f;)V

    .line 139
    return-void

    .line 140
    :cond_4
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 143
    move-result-object p2

    .line 144
    move-object v1, p2

    .line 145
    check-cast v1, Ljava/util/Collection;

    .line 147
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 150
    move-result v1

    .line 151
    move v2, v0

    .line 152
    :goto_3
    if-ge v2, v1, :cond_6

    .line 154
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Ls0/f;

    .line 160
    invoke-static {v3}, Landroidx/compose/foundation/a2;->g(Ls0/f;)Z

    .line 163
    move-result v3

    .line 164
    if-nez v3, :cond_5

    .line 166
    invoke-direct {p0, p1}, Landroidx/compose/foundation/g2;->Bd(Ls0/c;)V

    .line 169
    return-void

    .line 170
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 172
    goto :goto_3

    .line 173
    :cond_6
    invoke-interface {p1}, Ls0/c;->c()Ljava/util/List;

    .line 176
    move-result-object p1

    .line 177
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Ls0/f;

    .line 183
    invoke-virtual {p1}, Ls0/f;->a()V

    .line 186
    invoke-virtual {p1}, Ls0/f;->i()J

    .line 189
    move-result-wide p1

    .line 190
    iget-object v0, p0, Landroidx/compose/foundation/g2;->I2:Ls0/f;

    .line 192
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 195
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/g2;->Ed(JLs0/f;)V

    .line 198
    return-void

    .line 199
    :cond_7
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 201
    if-ne p2, v0, :cond_8

    .line 203
    invoke-direct {p0, p1}, Landroidx/compose/foundation/g2;->wd(Ls0/c;)V

    .line 206
    :cond_8
    return-void
.end method

.method public final xd()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/g2;->x2:Z

    .line 3
    return v0
.end method
