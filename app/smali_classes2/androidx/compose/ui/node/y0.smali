.class public final Landroidx/compose/ui/node/y0;
.super Ljava/lang/Object;
.source "MeasureAndLayoutDelegate.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/y0$a;,
        Landroidx/compose/ui/node/y0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMeasureAndLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 5 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 6 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegateKt\n+ 7 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 8 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,891:1\n529#1:910\n530#1:913\n532#1,10:915\n545#1,3:950\n542#1,9:953\n529#1:962\n530#1:965\n532#1,10:967\n545#1,3:995\n542#1,9:998\n529#1:1020\n530#1:1023\n532#1:1025\n533#1,18:1030\n1107#2:892\n1085#2,2:893\n1107#2:895\n1085#2,2:896\n103#3,4:898\n103#3,4:902\n57#3,4:906\n103#3,2:911\n106#3:914\n103#3,2:963\n106#3:966\n103#3,4:1016\n103#3,2:1021\n106#3:1024\n103#3,4:1026\n103#3,4:1057\n103#3,4:1061\n103#3,4:1065\n57#3,4:1142\n103#3,4:1146\n222#4,5:925\n227#4,19:931\n107#5:930\n871#6,2:977\n874#6,2:984\n871#6,2:986\n874#6,2:993\n871#6,2:1079\n874#6,2:1086\n871#6,2:1088\n874#6,2:1095\n871#6,2:1097\n874#6,2:1104\n871#6,2:1106\n874#6,2:1113\n879#6,2:1115\n882#6,2:1122\n879#6,2:1124\n882#6,2:1131\n27#7,5:979\n27#7,5:988\n27#7,5:1081\n27#7,5:1090\n27#7,5:1099\n27#7,5:1108\n27#7,5:1117\n27#7,5:1126\n27#7,5:1159\n213#8:1007\n213#8:1048\n213#8:1150\n424#9,8:1008\n424#9,8:1049\n643#9,2:1069\n424#9,8:1071\n519#9:1133\n424#9,8:1134\n424#9,8:1151\n*S KotlinDebug\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n*L\n401#1:910\n401#1:913\n401#1:915,10\n401#1:950,3\n401#1:953,9\n443#1:962\n443#1:965\n443#1:967,10\n443#1:995,3\n443#1:998,9\n488#1:1020\n488#1:1023\n488#1:1025\n488#1:1030,18\n70#1:892\n70#1:893,2\n91#1:895\n91#1:896,2\n78#1:898,4\n100#1:902,4\n141#1:906,4\n401#1:911,2\n401#1:914\n443#1:963,2\n443#1:966\n487#1:1016,4\n488#1:1021,2\n488#1:1024\n488#1:1026,4\n529#1:1057,4\n532#1:1061,4\n533#1:1065,4\n736#1:1142,4\n741#1:1146,4\n403#1:925,5\n403#1:931,19\n403#1:930\n444#1:977,2\n444#1:984,2\n459#1:986,2\n459#1:993,2\n591#1:1079,2\n591#1:1086,2\n599#1:1088,2\n599#1:1095,2\n604#1:1097,2\n604#1:1104,2\n613#1:1106,2\n613#1:1113,2\n664#1:1115,2\n664#1:1122,2\n671#1:1124,2\n671#1:1131,2\n444#1:979,5\n459#1:988,5\n591#1:1081,5\n599#1:1090,5\n604#1:1099,5\n613#1:1108,5\n664#1:1117,5\n671#1:1126,5\n811#1:1159,5\n467#1:1007\n517#1:1048\n759#1:1150\n467#1:1008,8\n517#1:1049,8\n553#1:1069,2\n557#1:1071,8\n691#1:1133\n692#1:1134,8\n759#1:1151,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008 \n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0001\u0018\u00002\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ!\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0005J&\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u0011H\u0082\u0008\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0017\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J+\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0017\u001a\u00020\t2\u0008\u0008\u0002\u0010\u001a\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u0016J\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008!\u0010\u001fJ\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\"\u0010\u001fJ\u001b\u0010#\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008#\u0010\u0019J\u0015\u0010$\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010\'\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008\'\u0010\u0019J\u001f\u0010(\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008(\u0010\u0019J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008)\u0010\u0019J\u001f\u0010*\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008*\u0010\u0019J\u0015\u0010+\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\u0008+\u0010\u0005J\u001f\u0010-\u001a\u00020\t2\u0010\u0008\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011\u00a2\u0006\u0004\u0008-\u0010.J\r\u0010/\u001a\u00020\r\u00a2\u0006\u0004\u0008/\u0010\u0016J\u001d\u00100\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u00080\u00101J\u0015\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\u00084\u00105J\u001d\u00106\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\t\u00a2\u0006\u0004\u00086\u0010\u001fJ\u0017\u00108\u001a\u00020\r2\u0008\u0008\u0002\u00107\u001a\u00020\t\u00a2\u0006\u0004\u00088\u00109J\u0015\u0010:\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0002\u00a2\u0006\u0004\u0008:\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\"\u0010F\u001a\u00020\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u00109R\u0016\u0010H\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010BR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010JR\u001a\u0010N\u001a\u0008\u0012\u0004\u0012\u0002020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u0010MR$\u0010T\u001a\u00020O2\u0006\u0010P\u001a\u00020O8F@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008Q\u0010\u001b\u001a\u0004\u0008R\u0010SR\u001a\u0010V\u001a\u0008\u0012\u0004\u0012\u00020U0L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010MR\u0018\u0010X\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010WR$\u0010_\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010Z\u001a\u0004\u0008[\u0010\\\"\u0004\u0008]\u0010^R\u0016\u0010b\u001a\u0004\u0018\u00010`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010aR\u0018\u0010e\u001a\u00020\t*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u0018\u0010g\u001a\u00020\t*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010dR\u0018\u0010i\u001a\u00020\t*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010dR\u0018\u0010k\u001a\u00020\t*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010dR\u0018\u0010m\u001a\u00020\t*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008l\u0010dR\u0018\u0010o\u001a\u00020\t*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010dR\u0011\u0010q\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008p\u0010DR\u0011\u0010s\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010D\u00a8\u0006t"
    }
    d2 = {
        "Landroidx/compose/ui/node/y0;",
        "",
        "Landroidx/compose/ui/node/l0;",
        "root",
        "<init>",
        "(Landroidx/compose/ui/node/l0;)V",
        "layoutNode",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "",
        "h",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z",
        "i",
        "",
        "L",
        "k",
        "fullPass",
        "Lkotlin/Function0;",
        "block",
        "F",
        "(ZLkotlin/jvm/functions/Function0;)V",
        "e",
        "()V",
        "affectsLookahead",
        "H",
        "(Landroidx/compose/ui/node/l0;Z)Z",
        "shouldTraceMeasure",
        "J",
        "(Landroidx/compose/ui/node/l0;ZZ)Z",
        "j",
        "M",
        "(Landroidx/compose/ui/node/l0;Z)V",
        "node",
        "E",
        "m",
        "C",
        "Y",
        "(J)V",
        "forced",
        "P",
        "U",
        "N",
        "S",
        "R",
        "onLayout",
        "y",
        "(Lkotlin/jvm/functions/Function0;)Z",
        "B",
        "A",
        "(Landroidx/compose/ui/node/l0;J)V",
        "Landroidx/compose/ui/node/z1$b;",
        "listener",
        "G",
        "(Landroidx/compose/ui/node/z1$b;)V",
        "l",
        "forceDispatch",
        "f",
        "(Z)V",
        "D",
        "a",
        "Landroidx/compose/ui/node/l0;",
        "Landroidx/compose/ui/node/p;",
        "b",
        "Landroidx/compose/ui/node/p;",
        "relayoutNodes",
        "c",
        "Z",
        "p",
        "()Z",
        "W",
        "duringMeasureLayout",
        "d",
        "duringFullMeasureLayoutPass",
        "Landroidx/compose/ui/node/v1;",
        "Landroidx/compose/ui/node/v1;",
        "onPositionedDispatcher",
        "Landroidx/compose/runtime/collection/d;",
        "Landroidx/compose/runtime/collection/d;",
        "onLayoutCompletedListeners",
        "",
        "value",
        "g",
        "t",
        "()J",
        "measureIteration",
        "Landroidx/compose/ui/node/y0$a;",
        "postponedMeasureRequests",
        "Landroidx/compose/ui/unit/c;",
        "rootConstraints",
        "Landroidx/compose/ui/node/i2$a;",
        "Landroidx/compose/ui/node/i2$a;",
        "w",
        "()Landroidx/compose/ui/node/i2$a;",
        "X",
        "(Landroidx/compose/ui/node/i2$a;)V",
        "uncaughtExceptionHandler",
        "Landroidx/compose/ui/node/s0;",
        "Landroidx/compose/ui/node/s0;",
        "consistencyChecker",
        "x",
        "(Landroidx/compose/ui/node/l0;)Z",
        "isUsedInMeasureOrLayout",
        "v",
        "remeasureCanAffectParentSize",
        "u",
        "measuredByPlacedParent",
        "o",
        "canAffectPlacedParent",
        "n",
        "canAffectParentInLookahead",
        "s",
        "lookaheadRemeasureCanAffectParentSize",
        "q",
        "hasPendingMeasureOrLayout",
        "r",
        "hasPendingOnPositionedCallbacks",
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
        "SMAP\nMeasureAndLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 5 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 6 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegateKt\n+ 7 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 8 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,891:1\n529#1:910\n530#1:913\n532#1,10:915\n545#1,3:950\n542#1,9:953\n529#1:962\n530#1:965\n532#1,10:967\n545#1,3:995\n542#1,9:998\n529#1:1020\n530#1:1023\n532#1:1025\n533#1,18:1030\n1107#2:892\n1085#2,2:893\n1107#2:895\n1085#2,2:896\n103#3,4:898\n103#3,4:902\n57#3,4:906\n103#3,2:911\n106#3:914\n103#3,2:963\n106#3:966\n103#3,4:1016\n103#3,2:1021\n106#3:1024\n103#3,4:1026\n103#3,4:1057\n103#3,4:1061\n103#3,4:1065\n57#3,4:1142\n103#3,4:1146\n222#4,5:925\n227#4,19:931\n107#5:930\n871#6,2:977\n874#6,2:984\n871#6,2:986\n874#6,2:993\n871#6,2:1079\n874#6,2:1086\n871#6,2:1088\n874#6,2:1095\n871#6,2:1097\n874#6,2:1104\n871#6,2:1106\n874#6,2:1113\n879#6,2:1115\n882#6,2:1122\n879#6,2:1124\n882#6,2:1131\n27#7,5:979\n27#7,5:988\n27#7,5:1081\n27#7,5:1090\n27#7,5:1099\n27#7,5:1108\n27#7,5:1117\n27#7,5:1126\n27#7,5:1159\n213#8:1007\n213#8:1048\n213#8:1150\n424#9,8:1008\n424#9,8:1049\n643#9,2:1069\n424#9,8:1071\n519#9:1133\n424#9,8:1134\n424#9,8:1151\n*S KotlinDebug\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n*L\n401#1:910\n401#1:913\n401#1:915,10\n401#1:950,3\n401#1:953,9\n443#1:962\n443#1:965\n443#1:967,10\n443#1:995,3\n443#1:998,9\n488#1:1020\n488#1:1023\n488#1:1025\n488#1:1030,18\n70#1:892\n70#1:893,2\n91#1:895\n91#1:896,2\n78#1:898,4\n100#1:902,4\n141#1:906,4\n401#1:911,2\n401#1:914\n443#1:963,2\n443#1:966\n487#1:1016,4\n488#1:1021,2\n488#1:1024\n488#1:1026,4\n529#1:1057,4\n532#1:1061,4\n533#1:1065,4\n736#1:1142,4\n741#1:1146,4\n403#1:925,5\n403#1:931,19\n403#1:930\n444#1:977,2\n444#1:984,2\n459#1:986,2\n459#1:993,2\n591#1:1079,2\n591#1:1086,2\n599#1:1088,2\n599#1:1095,2\n604#1:1097,2\n604#1:1104,2\n613#1:1106,2\n613#1:1113,2\n664#1:1115,2\n664#1:1122,2\n671#1:1124,2\n671#1:1131,2\n444#1:979,5\n459#1:988,5\n591#1:1081,5\n599#1:1090,5\n604#1:1099,5\n613#1:1108,5\n664#1:1117,5\n671#1:1126,5\n811#1:1159,5\n467#1:1007\n517#1:1048\n759#1:1150\n467#1:1008,8\n517#1:1049,8\n553#1:1069,2\n557#1:1071,8\n691#1:1133\n692#1:1134,8\n759#1:1151,8\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/node/p;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z

.field private d:Z

.field private final e:Landroidx/compose/ui/node/v1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/node/z1$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:J

.field private final h:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/node/y0$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/unit/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/node/i2$a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/node/s0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/node/l0;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 6
    new-instance v0, Landroidx/compose/ui/node/p;

    .line 8
    sget-object v1, Landroidx/compose/ui/node/z1;->T:Landroidx/compose/ui/node/z1$a;

    .line 10
    invoke-virtual {v1}, Landroidx/compose/ui/node/z1$a;->a()Z

    .line 13
    move-result v2

    .line 14
    invoke-direct {v0, v2}, Landroidx/compose/ui/node/p;-><init>(Z)V

    .line 17
    iput-object v0, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 19
    new-instance v2, Landroidx/compose/ui/node/v1;

    .line 21
    invoke-direct {v2}, Landroidx/compose/ui/node/v1;-><init>()V

    .line 24
    iput-object v2, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 26
    new-instance v2, Landroidx/compose/runtime/collection/d;

    .line 28
    const/16 v3, 0x10

    .line 30
    new-array v4, v3, [Landroidx/compose/ui/node/z1$b;

    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-direct {v2, v4, v5}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 36
    iput-object v2, p0, Landroidx/compose/ui/node/y0;->f:Landroidx/compose/runtime/collection/d;

    .line 38
    const-wide/16 v6, 0x1

    .line 40
    iput-wide v6, p0, Landroidx/compose/ui/node/y0;->g:J

    .line 42
    new-instance v2, Landroidx/compose/runtime/collection/d;

    .line 44
    new-array v3, v3, [Landroidx/compose/ui/node/y0$a;

    .line 46
    invoke-direct {v2, v3, v5}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 49
    iput-object v2, p0, Landroidx/compose/ui/node/y0;->h:Landroidx/compose/runtime/collection/d;

    .line 51
    invoke-virtual {v1}, Landroidx/compose/ui/node/z1$a;->a()Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_0

    .line 57
    new-instance v1, Landroidx/compose/ui/node/s0;

    .line 59
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->i()Ljava/util/List;

    .line 62
    move-result-object v2

    .line 63
    invoke-direct {v1, p1, v0, v2}, Landroidx/compose/ui/node/s0;-><init>(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/p;Ljava/util/List;)V

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 v1, 0x0

    .line 68
    :goto_0
    iput-object v1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 70
    return-void
.end method

.method private final C(Landroidx/compose/ui/node/l0;Z)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 6
    move-result p1

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method private final E(Landroidx/compose/ui/node/l0;Z)V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->C(Landroidx/compose/ui/node/l0;Z)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v5, 0x4

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move v3, p2

    .line 13
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/node/y0;->K(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZZILjava/lang/Object;)Z

    .line 16
    :cond_0
    return-void
.end method

.method private final F(ZLkotlin/jvm/functions/Function0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-string v0, "performMeasureAndLayout called with unattached root"

    .line 11
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    const-string v0, "performMeasureAndLayout called with unplaced root"

    .line 24
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 27
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 29
    if-eqz v0, :cond_2

    .line 31
    const-string v0, "performMeasureAndLayout called during measure layout"

    .line 33
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 38
    if-eqz v0, :cond_4

    .line 40
    const/4 v0, 0x1

    .line 41
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 43
    iput-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 45
    const/4 p1, 0x0

    .line 46
    :try_start_0
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    :goto_0
    iput-boolean p1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 51
    iput-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 53
    goto :goto_1

    .line 54
    :catchall_0
    move-exception p2

    .line 55
    :try_start_1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->j:Landroidx/compose/ui/node/i2$a;

    .line 57
    if-eqz v0, :cond_3

    .line 59
    invoke-interface {v0, p2}, Landroidx/compose/ui/node/i2$a;->a(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 62
    goto :goto_0

    .line 63
    :goto_1
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 65
    if-eqz p1, :cond_4

    .line 67
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 70
    goto :goto_3

    .line 71
    :catchall_1
    move-exception p2

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    :try_start_2
    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 74
    :goto_2
    iput-boolean p1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 76
    iput-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 78
    throw p2

    .line 79
    :cond_4
    :goto_3
    return-void
.end method

.method private final H(Landroidx/compose/ui/node/l0;Z)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->x(Landroidx/compose/ui/node/l0;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_f

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 17
    if-ne p1, v0, :cond_1

    .line 19
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    if-eqz p2, :cond_6

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_3

    .line 34
    sget-boolean p2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 36
    if-eqz p2, :cond_2

    .line 38
    const-string p2, "Compose:lookaheadMeasure"

    .line 40
    invoke-static {p2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 43
    :try_start_0
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 46
    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    :goto_1
    move v1, p2

    .line 51
    goto :goto_2

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 60
    move-result p2

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    :goto_2
    if-nez v1, :cond_4

    .line 64
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->q0()Z

    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_e

    .line 70
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n1()Ljava/lang/Boolean;

    .line 73
    move-result-object p2

    .line 74
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 76
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_e

    .line 82
    sget-boolean p2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 84
    if-eqz p2, :cond_5

    .line 86
    const-string p2, "Compose:lookaheadLayout"

    .line 88
    invoke-static {p2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 91
    :try_start_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->s1()V

    .line 94
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 96
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 99
    goto/16 :goto_7

    .line 101
    :catchall_1
    move-exception p1

    .line 102
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 105
    throw p1

    .line 106
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->s1()V

    .line 109
    goto/16 :goto_7

    .line 111
    :cond_6
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 114
    move-result p2

    .line 115
    if-eqz p2, :cond_8

    .line 117
    sget-boolean p2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 119
    if-eqz p2, :cond_7

    .line 121
    const-string p2, "Compose:measure"

    .line 123
    invoke-static {p2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 126
    :try_start_2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 129
    move-result p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 130
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 133
    goto :goto_3

    .line 134
    :catchall_2
    move-exception p1

    .line 135
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 138
    throw p1

    .line 139
    :cond_7
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 142
    move-result p2

    .line 143
    goto :goto_3

    .line 144
    :cond_8
    move p2, v1

    .line 145
    :goto_3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->o0()Z

    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_d

    .line 151
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 153
    if-eq p1, v0, :cond_9

    .line 155
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 158
    move-result-object v0

    .line 159
    if-eqz v0, :cond_d

    .line 161
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 164
    move-result v0

    .line 165
    const/4 v2, 0x1

    .line 166
    if-ne v0, v2, :cond_d

    .line 168
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->m1()Z

    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_d

    .line 174
    :cond_9
    sget-boolean v0, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 176
    if-eqz v0, :cond_b

    .line 178
    const-string v0, "Compose:layout"

    .line 180
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 183
    :try_start_3
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 185
    if-ne p1, v0, :cond_a

    .line 187
    invoke-virtual {p1, v1, v1}, Landroidx/compose/ui/node/l0;->K1(II)V

    .line 190
    goto :goto_4

    .line 191
    :catchall_3
    move-exception p1

    .line 192
    goto :goto_5

    .line 193
    :cond_a
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Q1()V

    .line 196
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 198
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 201
    goto :goto_6

    .line 202
    :goto_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 205
    throw p1

    .line 206
    :cond_b
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 208
    if-ne p1, v0, :cond_c

    .line 210
    invoke-virtual {p1, v1, v1}, Landroidx/compose/ui/node/l0;->K1(II)V

    .line 213
    goto :goto_6

    .line 214
    :cond_c
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Q1()V

    .line 217
    :goto_6
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 219
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v1;->d(Landroidx/compose/ui/node/l0;)V

    .line 222
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 224
    if-eqz p1, :cond_d

    .line 226
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 229
    :cond_d
    move v1, p2

    .line 230
    :cond_e
    :goto_7
    invoke-direct {p0}, Landroidx/compose/ui/node/y0;->j()V

    .line 233
    :cond_f
    return v1
.end method

.method static synthetic I(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->H(Landroidx/compose/ui/node/l0;Z)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final J(Landroidx/compose/ui/node/l0;ZZ)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->x(Landroidx/compose/ui/node/l0;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_6

    .line 15
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 17
    if-ne p1, v0, :cond_1

    .line 19
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    if-eqz p2, :cond_3

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_5

    .line 34
    sget-boolean p2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 36
    if-eqz p2, :cond_2

    .line 38
    if-eqz p3, :cond_2

    .line 40
    const-string p2, "Compose:lookaheadMeasure"

    .line 42
    invoke-static {p2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 45
    :try_start_0
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 48
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 52
    :goto_1
    move v1, p1

    .line 53
    goto :goto_2

    .line 54
    :catchall_0
    move-exception p1

    .line 55
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 58
    throw p1

    .line 59
    :cond_2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 62
    move-result p1

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_5

    .line 70
    sget-boolean p2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 72
    if-eqz p2, :cond_4

    .line 74
    if-eqz p3, :cond_4

    .line 76
    const-string p2, "Compose:measure"

    .line 78
    invoke-static {p2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 81
    :try_start_1
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 84
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 88
    goto :goto_1

    .line 89
    :catchall_1
    move-exception p1

    .line 90
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 93
    throw p1

    .line 94
    :cond_4
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 97
    move-result p1

    .line 98
    goto :goto_1

    .line 99
    :cond_5
    :goto_2
    invoke-direct {p0}, Landroidx/compose/ui/node/y0;->j()V

    .line 102
    :cond_6
    return v1
.end method

.method static synthetic K(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/node/y0;->J(Landroidx/compose/ui/node/l0;ZZ)Z

    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private final L(Landroidx/compose/ui/node/l0;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 10
    move-result p1

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, p1, :cond_2

    .line 14
    aget-object v2, v0, v1

    .line 16
    check-cast v2, Landroidx/compose/ui/node/l0;

    .line 18
    invoke-direct {p0, v2}, Landroidx/compose/ui/node/y0;->v(Landroidx/compose/ui/node/l0;)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 24
    invoke-static {v2}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_0

    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-direct {p0, v2, v3}, Landroidx/compose/ui/node/y0;->M(Landroidx/compose/ui/node/l0;Z)V

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-direct {p0, v2}, Landroidx/compose/ui/node/y0;->L(Landroidx/compose/ui/node/l0;)V

    .line 38
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    return-void
.end method

.method private final M(Landroidx/compose/ui/node/l0;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 10
    if-ne p1, v0, :cond_1

    .line 12
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-eqz p2, :cond_2

    .line 21
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 24
    return-void

    .line 25
    :cond_2
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/node/y0;->i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 28
    return-void
.end method

.method public static synthetic O(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/y0;->N(Landroidx/compose/ui/node/l0;Z)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static synthetic Q(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/y0;->P(Landroidx/compose/ui/node/l0;Z)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static synthetic T(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/y0;->S(Landroidx/compose/ui/node/l0;Z)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static synthetic V(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/node/y0;->U(Landroidx/compose/ui/node/l0;Z)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static final synthetic a(Landroidx/compose/ui/node/y0;)Landroidx/compose/ui/node/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/node/y0;)Landroidx/compose/ui/node/l0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;Z)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->H(Landroidx/compose/ui/node/l0;Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZZ)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/node/y0;->J(Landroidx/compose/ui/node/l0;ZZ)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final e()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->f:Landroidx/compose/runtime/collection/d;

    .line 3
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 12
    aget-object v3, v1, v2

    .line 14
    check-cast v3, Landroidx/compose/ui/node/z1$b;

    .line 16
    invoke-interface {v3}, Landroidx/compose/ui/node/z1$b;->r()V

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->f:Landroidx/compose/runtime/collection/d;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 27
    return-void
.end method

.method public static synthetic g(Landroidx/compose/ui/node/y0;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/y0;->f(Z)V

    .line 9
    return-void
.end method

.method private final h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz p2, :cond_1

    .line 13
    invoke-virtual {p1, p2}, Landroidx/compose/ui/node/l0;->q1(Landroidx/compose/ui/unit/c;)Z

    .line 16
    move-result p2

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-static {p1, v2, v0, v2}, Landroidx/compose/ui/node/l0;->r1(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;ILjava/lang/Object;)Z

    .line 21
    move-result p2

    .line 22
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 25
    move-result-object v3

    .line 26
    if-eqz p2, :cond_4

    .line 28
    if-eqz v3, :cond_4

    .line 30
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 33
    move-result-object v4

    .line 34
    if-nez v4, :cond_2

    .line 36
    const/4 v7, 0x3

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/node/l0;->Z1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 44
    return p2

    .line 45
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->B0()Landroidx/compose/ui/node/l0$g;

    .line 48
    move-result-object v4

    .line 49
    sget-object v5, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 51
    if-ne v4, v5, :cond_3

    .line 53
    const/4 v7, 0x3

    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v4, 0x0

    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v6, 0x0

    .line 58
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 61
    return p2

    .line 62
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->B0()Landroidx/compose/ui/node/l0$g;

    .line 65
    move-result-object p1

    .line 66
    sget-object v4, Landroidx/compose/ui/node/l0$g;->InLayoutBlock:Landroidx/compose/ui/node/l0$g;

    .line 68
    if-ne p1, v4, :cond_4

    .line 70
    invoke-static {v3, v1, v0, v2}, Landroidx/compose/ui/node/l0;->T1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V

    .line 73
    :cond_4
    return p2
.end method

.method private final i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-virtual {p1, p2}, Landroidx/compose/ui/node/l0;->M1(Landroidx/compose/ui/unit/c;)Z

    .line 8
    move-result p2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1, v1, v0, v1}, Landroidx/compose/ui/node/l0;->N1(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;ILjava/lang/Object;)Z

    .line 13
    move-result p2

    .line 14
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v2

    .line 18
    if-eqz p2, :cond_2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->A0()Landroidx/compose/ui/node/l0$g;

    .line 25
    move-result-object v3

    .line 26
    sget-object v4, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 28
    if-ne v3, v4, :cond_1

    .line 30
    const/4 v6, 0x3

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/node/l0;->Z1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 38
    return p2

    .line 39
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->A0()Landroidx/compose/ui/node/l0$g;

    .line 42
    move-result-object p1

    .line 43
    sget-object v3, Landroidx/compose/ui/node/l0$g;->InLayoutBlock:Landroidx/compose/ui/node/l0$g;

    .line 45
    if-ne p1, v3, :cond_2

    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/ui/node/l0;->X1(Landroidx/compose/ui/node/l0;ZILjava/lang/Object;)V

    .line 51
    :cond_2
    return p2
.end method

.method private final j()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/node/y0;->h:Landroidx/compose/runtime/collection/d;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_3

    .line 11
    iget-object v1, v0, Landroidx/compose/ui/node/y0;->h:Landroidx/compose/runtime/collection/d;

    .line 13
    iget-object v2, v1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 15
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 18
    move-result v1

    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v1, :cond_2

    .line 22
    aget-object v4, v2, v3

    .line 24
    check-cast v4, Landroidx/compose/ui/node/y0$a;

    .line 26
    invoke-virtual {v4}, Landroidx/compose/ui/node/y0$a;->a()Landroidx/compose/ui/node/l0;

    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->z()Z

    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 36
    invoke-virtual {v4}, Landroidx/compose/ui/node/y0$a;->c()Z

    .line 39
    move-result v5

    .line 40
    if-nez v5, :cond_0

    .line 42
    invoke-virtual {v4}, Landroidx/compose/ui/node/y0$a;->a()Landroidx/compose/ui/node/l0;

    .line 45
    move-result-object v6

    .line 46
    invoke-virtual {v4}, Landroidx/compose/ui/node/y0$a;->b()Z

    .line 49
    move-result v7

    .line 50
    const/4 v10, 0x2

    .line 51
    const/4 v11, 0x0

    .line 52
    const/4 v8, 0x0

    .line 53
    const/4 v9, 0x0

    .line 54
    invoke-static/range {v6 .. v11}, Landroidx/compose/ui/node/l0;->Z1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    invoke-virtual {v4}, Landroidx/compose/ui/node/y0$a;->a()Landroidx/compose/ui/node/l0;

    .line 61
    move-result-object v12

    .line 62
    invoke-virtual {v4}, Landroidx/compose/ui/node/y0$a;->b()Z

    .line 65
    move-result v13

    .line 66
    const/16 v16, 0x2

    .line 68
    const/16 v17, 0x0

    .line 70
    const/4 v14, 0x0

    .line 71
    const/4 v15, 0x0

    .line 72
    invoke-static/range {v12 .. v17}, Landroidx/compose/ui/node/l0;->V1(Landroidx/compose/ui/node/l0;ZZZILjava/lang/Object;)V

    .line 75
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v1, v0, Landroidx/compose/ui/node/y0;->h:Landroidx/compose/runtime/collection/d;

    .line 80
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 83
    :cond_3
    return-void
.end method

.method private final k(Landroidx/compose/ui/node/l0;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 10
    move-result p1

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, p1, :cond_2

    .line 14
    aget-object v2, v0, v1

    .line 16
    check-cast v2, Landroidx/compose/ui/node/l0;

    .line 18
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->n1()Ljava/lang/Boolean;

    .line 21
    move-result-object v3

    .line 22
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 24
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 30
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 33
    move-result v3

    .line 34
    if-nez v3, :cond_1

    .line 36
    iget-object v3, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-virtual {v3, v2, v4}, Landroidx/compose/ui/node/p;->f(Landroidx/compose/ui/node/l0;Z)Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->s1()V

    .line 48
    :cond_0
    invoke-direct {p0, v2}, Landroidx/compose/ui/node/y0;->k(Landroidx/compose/ui/node/l0;)V

    .line 51
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    return-void
.end method

.method private final m(Landroidx/compose/ui/node/l0;Z)V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_7

    .line 14
    aget-object v3, v1, v2

    .line 16
    move-object v5, v3

    .line 17
    check-cast v5, Landroidx/compose/ui/node/l0;

    .line 19
    if-nez p2, :cond_0

    .line 21
    invoke-direct {p0, v5}, Landroidx/compose/ui/node/y0;->v(Landroidx/compose/ui/node/l0;)Z

    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_1

    .line 27
    :cond_0
    if-eqz p2, :cond_5

    .line 29
    invoke-direct {p0, v5}, Landroidx/compose/ui/node/y0;->s(Landroidx/compose/ui/node/l0;)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_5

    .line 35
    :cond_1
    invoke-static {v5}, Landroidx/compose/ui/node/r0;->a(Landroidx/compose/ui/node/l0;)Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 41
    if-nez p2, :cond_3

    .line 43
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 46
    move-result v3

    .line 47
    const/4 v4, 0x1

    .line 48
    if-eqz v3, :cond_2

    .line 50
    iget-object v3, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 52
    invoke-virtual {v3, v5, v4}, Landroidx/compose/ui/node/p;->f(Landroidx/compose/ui/node/l0;Z)Z

    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_2

    .line 58
    const/4 v8, 0x4

    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v6, 0x1

    .line 61
    const/4 v7, 0x0

    .line 62
    move-object v4, p0

    .line 63
    invoke-static/range {v4 .. v9}, Landroidx/compose/ui/node/y0;->K(Landroidx/compose/ui/node/y0;Landroidx/compose/ui/node/l0;ZZILjava/lang/Object;)Z

    .line 66
    move-object v3, v4

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    move-object v3, p0

    .line 69
    invoke-virtual {p0, v5, v4}, Landroidx/compose/ui/node/y0;->l(Landroidx/compose/ui/node/l0;Z)V

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    move-object v3, p0

    .line 74
    :goto_1
    invoke-direct {p0, v5, p2}, Landroidx/compose/ui/node/y0;->E(Landroidx/compose/ui/node/l0;Z)V

    .line 77
    if-eqz p2, :cond_4

    .line 79
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 82
    move-result v4

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 87
    move-result v4

    .line 88
    :goto_2
    if-nez v4, :cond_6

    .line 90
    invoke-direct {p0, v5, p2}, Landroidx/compose/ui/node/y0;->m(Landroidx/compose/ui/node/l0;Z)V

    .line 93
    goto :goto_3

    .line 94
    :cond_5
    move-object v3, p0

    .line 95
    :cond_6
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 97
    goto :goto_0

    .line 98
    :cond_7
    move-object v3, p0

    .line 99
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->E(Landroidx/compose/ui/node/l0;Z)V

    .line 102
    return-void
.end method

.method private final n(Landroidx/compose/ui/node/l0;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->B0()Landroidx/compose/ui/node/l0$g;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->o()Landroidx/compose/ui/node/b;

    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_1

    .line 26
    check-cast p1, Landroidx/compose/ui/node/x0;

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/node/x0;->w()Landroidx/compose/ui/node/a;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/node/a;->l()Z

    .line 37
    move-result p1

    .line 38
    if-ne p1, v2, :cond_1

    .line 40
    :cond_0
    return v2

    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method private final o(Landroidx/compose/ui/node/l0;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->u(Landroidx/compose/ui/node/l0;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method private final s(Landroidx/compose/ui/node/l0;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->B0()Landroidx/compose/ui/node/l0$g;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->o()Landroidx/compose/ui/node/b;

    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    check-cast p1, Landroidx/compose/ui/node/x0;

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/node/x0;->w()Landroidx/compose/ui/node/a;

    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/node/a;->l()Z

    .line 31
    move-result p1

    .line 32
    if-ne p1, v2, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1

    .line 37
    :cond_1
    :goto_0
    return v2
.end method

.method private final u(Landroidx/compose/ui/node/l0;)Z
    .locals 3

    .prologue
    .line 1
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->A0()Landroidx/compose/ui/node/l0$g;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/l0$g;->NotUsed:Landroidx/compose/ui/node/l0$g;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_3

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/node/q0;->b()Landroidx/compose/ui/node/b;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroidx/compose/ui/node/b1;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->w()Landroidx/compose/ui/node/a;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/compose/ui/node/a;->l()Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_3

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v0, 0x0

    .line 42
    :goto_0
    sget-object v1, Landroidx/compose/ui/node/l0$e;->Measuring:Landroidx/compose/ui/node/l0$e;

    .line 44
    if-ne v0, v1, :cond_2

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    return v2

    .line 48
    :cond_3
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_4

    .line 54
    return v2

    .line 55
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_0

    .line 61
    const/4 p1, 0x1

    .line 62
    return p1
.end method

.method private final v(Landroidx/compose/ui/node/l0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->A0()Landroidx/compose/ui/node/l0$g;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/l0$g;->InMeasureBlock:Landroidx/compose/ui/node/l0$g;

    .line 7
    if-eq v0, v1, :cond_1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n0()Landroidx/compose/ui/node/q0;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/node/q0;->b()Landroidx/compose/ui/node/b;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Landroidx/compose/ui/node/b1;

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->w()Landroidx/compose/ui/node/a;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/node/a;->l()Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 33
    return p1
.end method

.method private final x(Landroidx/compose/ui/node/l0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->m1()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->o(Landroidx/compose/ui/node/l0;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n1()Ljava/lang/Boolean;

    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->n(Landroidx/compose/ui/node/l0;)Z

    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 37
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Q()Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    return p1

    .line 46
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 47
    return p1
.end method

.method public static synthetic z(Landroidx/compose/ui/node/y0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/y0;->y(Lkotlin/jvm/functions/Function0;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public final A(Landroidx/compose/ui/node/l0;J)V
    .locals 3
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    const-string v0, "measureAndLayout called on root"

    .line 18
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 21
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 29
    const-string v0, "performMeasureAndLayout called with unattached root"

    .line 31
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 34
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_3

    .line 42
    const-string v0, "performMeasureAndLayout called with unplaced root"

    .line 44
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 47
    :cond_3
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 49
    if-eqz v0, :cond_4

    .line 51
    const-string v0, "performMeasureAndLayout called during measure layout"

    .line 53
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 56
    :cond_4
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 58
    if-eqz v0, :cond_9

    .line 60
    const/4 v0, 0x1

    .line 61
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 63
    const/4 v0, 0x0

    .line 64
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 66
    :try_start_0
    iget-object v1, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 68
    invoke-virtual {v1, p1}, Landroidx/compose/ui/node/p;->k(Landroidx/compose/ui/node/l0;)Z

    .line 71
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 74
    move-result-object v1

    .line 75
    invoke-direct {p0, p1, v1}, Landroidx/compose/ui/node/y0;->h(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_5

    .line 81
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->q0()Z

    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_6

    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_2

    .line 90
    :cond_5
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n1()Ljava/lang/Boolean;

    .line 93
    move-result-object v1

    .line 94
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 96
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_6

    .line 102
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->s1()V

    .line 105
    :cond_6
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->k(Landroidx/compose/ui/node/l0;)V

    .line 108
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 111
    move-result-object p2

    .line 112
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->i(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z

    .line 115
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->o0()Z

    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_7

    .line 121
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 124
    move-result p2

    .line 125
    if-eqz p2, :cond_7

    .line 127
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Q1()V

    .line 130
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 132
    invoke-virtual {p2, p1}, Landroidx/compose/ui/node/v1;->d(Landroidx/compose/ui/node/l0;)V

    .line 135
    :cond_7
    invoke-direct {p0}, Landroidx/compose/ui/node/y0;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 138
    :goto_1
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 140
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 142
    goto :goto_3

    .line 143
    :goto_2
    :try_start_1
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->j:Landroidx/compose/ui/node/i2$a;

    .line 145
    if-eqz p2, :cond_8

    .line 147
    invoke-interface {p2, p1}, Landroidx/compose/ui/node/i2$a;->a(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 150
    goto :goto_1

    .line 151
    :goto_3
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 153
    if-eqz p1, :cond_9

    .line 155
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 158
    goto :goto_5

    .line 159
    :catchall_1
    move-exception p1

    .line 160
    goto :goto_4

    .line 161
    :cond_8
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 162
    :goto_4
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 164
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 166
    throw p1

    .line 167
    :cond_9
    :goto_5
    invoke-direct {p0}, Landroidx/compose/ui/node/y0;->e()V

    .line 170
    return-void
.end method

.method public final B()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/p;->i()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_a

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    const-string v0, "performMeasureAndLayout called with unattached root"

    .line 19
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 30
    const-string v0, "performMeasureAndLayout called with unplaced root"

    .line 32
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 35
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 37
    if-eqz v0, :cond_2

    .line 39
    const-string v0, "performMeasureAndLayout called during measure layout"

    .line 41
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 44
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 46
    if-eqz v0, :cond_a

    .line 48
    const/4 v0, 0x1

    .line 49
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 51
    const/4 v1, 0x0

    .line 52
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 54
    :try_start_0
    const-string v2, "Compose:lookaheadRemeasure"

    .line 56
    sget-boolean v3, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 58
    if-eqz v3, :cond_5

    .line 60
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 63
    :try_start_1
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 65
    invoke-virtual {v2}, Landroidx/compose/ui/node/p;->g()Z

    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_4

    .line 71
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 73
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 76
    move-result-object v2

    .line 77
    if-eqz v2, :cond_3

    .line 79
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 81
    invoke-direct {p0, v2, v0}, Landroidx/compose/ui/node/y0;->M(Landroidx/compose/ui/node/l0;Z)V

    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 89
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/y0;->L(Landroidx/compose/ui/node/l0;)V

    .line 92
    :cond_4
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 97
    goto :goto_2

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    goto :goto_4

    .line 100
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 103
    throw v0

    .line 104
    :cond_5
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 106
    invoke-virtual {v2}, Landroidx/compose/ui/node/p;->g()Z

    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_7

    .line 112
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 114
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 117
    move-result-object v2

    .line 118
    if-eqz v2, :cond_6

    .line 120
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 122
    invoke-direct {p0, v2, v0}, Landroidx/compose/ui/node/y0;->M(Landroidx/compose/ui/node/l0;Z)V

    .line 125
    goto :goto_2

    .line 126
    :cond_6
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 128
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/y0;->L(Landroidx/compose/ui/node/l0;)V

    .line 131
    :cond_7
    :goto_2
    const-string v0, "Compose:remeasure"

    .line 133
    sget-boolean v2, Landroidx/compose/runtime/tooling/h;->b:Z

    .line 135
    if-eqz v2, :cond_8

    .line 137
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 140
    :try_start_3
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 142
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/node/y0;->M(Landroidx/compose/ui/node/l0;Z)V

    .line 145
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 147
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 150
    goto :goto_3

    .line 151
    :catchall_2
    move-exception v0

    .line 152
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 155
    throw v0

    .line 156
    :cond_8
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 158
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/node/y0;->M(Landroidx/compose/ui/node/l0;Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 161
    :goto_3
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 163
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 165
    goto :goto_5

    .line 166
    :goto_4
    :try_start_5
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->j:Landroidx/compose/ui/node/i2$a;

    .line 168
    if-eqz v2, :cond_9

    .line 170
    invoke-interface {v2, v0}, Landroidx/compose/ui/node/i2$a;->a(Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 173
    goto :goto_3

    .line 174
    :goto_5
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 176
    if-eqz v0, :cond_a

    .line 178
    invoke-virtual {v0}, Landroidx/compose/ui/node/s0;->a()V

    .line 181
    goto :goto_7

    .line 182
    :catchall_3
    move-exception v0

    .line 183
    goto :goto_6

    .line 184
    :cond_9
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 185
    :goto_6
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 187
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 189
    throw v0

    .line 190
    :cond_a
    :goto_7
    return-void
.end method

.method public final D(Landroidx/compose/ui/node/l0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/p;->k(Landroidx/compose/ui/node/l0;)Z

    .line 6
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v1;->f(Landroidx/compose/ui/node/l0;)V

    .line 11
    return-void
.end method

.method public final G(Landroidx/compose/ui/node/z1$b;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/z1$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->f:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public final N(Landroidx/compose/ui/node/l0;Z)Z
    .locals 4
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/y0$b;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq v0, v2, :cond_d

    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v0, v3, :cond_1

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_d

    .line 23
    const/4 v3, 0x4

    .line 24
    if-eq v0, v3, :cond_1

    .line 26
    const/4 v3, 0x5

    .line 27
    if-ne v0, v3, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 32
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 35
    throw p1

    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 42
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->q0()Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_4

    .line 48
    :cond_2
    if-nez p2, :cond_4

    .line 50
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 52
    if-eqz p1, :cond_3

    .line 54
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 57
    :cond_3
    return v1

    .line 58
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->u1()V

    .line 61
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t1()V

    .line 64
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_5

    .line 70
    return v1

    .line 71
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n1()Ljava/lang/Boolean;

    .line 78
    move-result-object v0

    .line 79
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 81
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_8

    .line 87
    if-eqz p2, :cond_6

    .line 89
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 92
    move-result v0

    .line 93
    if-ne v0, v2, :cond_6

    .line 95
    goto :goto_1

    .line 96
    :cond_6
    if-eqz p2, :cond_7

    .line 98
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->q0()Z

    .line 101
    move-result v0

    .line 102
    if-ne v0, v2, :cond_7

    .line 104
    goto :goto_1

    .line 105
    :cond_7
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 107
    sget-object v0, Landroidx/compose/ui/node/d0;->LookaheadPlacement:Landroidx/compose/ui/node/d0;

    .line 109
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 112
    goto :goto_2

    .line 113
    :cond_8
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_b

    .line 119
    if-eqz p2, :cond_9

    .line 121
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->o0()Z

    .line 124
    move-result v0

    .line 125
    if-ne v0, v2, :cond_9

    .line 127
    goto :goto_2

    .line 128
    :cond_9
    if-eqz p2, :cond_a

    .line 130
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 133
    move-result p2

    .line 134
    if-ne p2, v2, :cond_a

    .line 136
    goto :goto_2

    .line 137
    :cond_a
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 139
    sget-object v0, Landroidx/compose/ui/node/d0;->Placement:Landroidx/compose/ui/node/d0;

    .line 141
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 144
    :cond_b
    :goto_2
    iget-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 146
    if-nez p1, :cond_c

    .line 148
    return v2

    .line 149
    :cond_c
    return v1

    .line 150
    :cond_d
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 152
    if-eqz p1, :cond_e

    .line 154
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 157
    :cond_e
    return v1
.end method

.method public final P(Landroidx/compose/ui/node/l0;Z)Z
    .locals 4
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_1

    .line 14
    const-string v0, "Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope"

    .line 16
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 19
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 22
    move-result-object v0

    .line 23
    sget-object v3, Landroidx/compose/ui/node/y0$b;->a:[I

    .line 25
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 28
    move-result v0

    .line 29
    aget v0, v3, v0

    .line 31
    if-eq v0, v2, :cond_d

    .line 33
    const/4 v3, 0x2

    .line 34
    if-eq v0, v3, :cond_c

    .line 36
    const/4 v3, 0x3

    .line 37
    if-eq v0, v3, :cond_c

    .line 39
    const/4 v3, 0x4

    .line 40
    if-eq v0, v3, :cond_c

    .line 42
    const/4 v3, 0x5

    .line 43
    if-ne v0, v3, :cond_b

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 51
    if-nez p2, :cond_2

    .line 53
    return v1

    .line 54
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->v1()V

    .line 57
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w1()V

    .line 60
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 63
    move-result p2

    .line 64
    if-eqz p2, :cond_3

    .line 66
    return v1

    .line 67
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->n1()Ljava/lang/Boolean;

    .line 70
    move-result-object p2

    .line 71
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 73
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_4

    .line 79
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->n(Landroidx/compose/ui/node/l0;)Z

    .line 82
    move-result p2

    .line 83
    if-eqz p2, :cond_5

    .line 85
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 88
    move-result-object p2

    .line 89
    if-eqz p2, :cond_8

    .line 91
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->r0()Z

    .line 94
    move-result p2

    .line 95
    if-ne p2, v2, :cond_8

    .line 97
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 100
    move-result p2

    .line 101
    if-nez p2, :cond_6

    .line 103
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->o(Landroidx/compose/ui/node/l0;)Z

    .line 106
    move-result p2

    .line 107
    if-eqz p2, :cond_9

    .line 109
    :cond_6
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 112
    move-result-object p2

    .line 113
    if-eqz p2, :cond_7

    .line 115
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 118
    move-result p2

    .line 119
    if-ne p2, v2, :cond_7

    .line 121
    goto :goto_1

    .line 122
    :cond_7
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 124
    sget-object v0, Landroidx/compose/ui/node/d0;->Measurement:Landroidx/compose/ui/node/d0;

    .line 126
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 129
    goto :goto_1

    .line 130
    :cond_8
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 132
    sget-object v0, Landroidx/compose/ui/node/d0;->LookaheadMeasurement:Landroidx/compose/ui/node/d0;

    .line 134
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 137
    :cond_9
    :goto_1
    iget-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 139
    if-nez p1, :cond_a

    .line 141
    return v2

    .line 142
    :cond_a
    return v1

    .line 143
    :cond_b
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 145
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 148
    throw p1

    .line 149
    :cond_c
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->h:Landroidx/compose/runtime/collection/d;

    .line 151
    new-instance v3, Landroidx/compose/ui/node/y0$a;

    .line 153
    invoke-direct {v3, p1, v2, p2}, Landroidx/compose/ui/node/y0$a;-><init>(Landroidx/compose/ui/node/l0;ZZ)V

    .line 156
    invoke-virtual {v0, v3}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 159
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 161
    if-eqz p1, :cond_d

    .line 163
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 166
    :cond_d
    return v1
.end method

.method public final R(Landroidx/compose/ui/node/l0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/v1;->d(Landroidx/compose/ui/node/l0;)V

    .line 6
    return-void
.end method

.method public final S(Landroidx/compose/ui/node/l0;Z)Z
    .locals 5
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/y0$b;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eq v0, v1, :cond_a

    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v0, v3, :cond_a

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_a

    .line 23
    const/4 v3, 0x4

    .line 24
    if-eq v0, v3, :cond_a

    .line 26
    const/4 v3, 0x5

    .line 27
    if-ne v0, v3, :cond_9

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v3, v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    move v3, v1

    .line 45
    :goto_1
    if-nez p2, :cond_4

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 50
    move-result p2

    .line 51
    if-nez p2, :cond_2

    .line 53
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->o0()Z

    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_4

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 62
    move-result p2

    .line 63
    if-ne p2, v3, :cond_4

    .line 65
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 68
    move-result p2

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->m1()Z

    .line 72
    move-result v4

    .line 73
    if-ne p2, v4, :cond_4

    .line 75
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 77
    if-eqz p1, :cond_3

    .line 79
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 82
    :cond_3
    return v2

    .line 83
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t1()V

    .line 86
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_5

    .line 92
    return v2

    .line 93
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->m1()Z

    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_8

    .line 99
    if-eqz v3, :cond_8

    .line 101
    if-eqz v0, :cond_6

    .line 103
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->o0()Z

    .line 106
    move-result p2

    .line 107
    if-ne p2, v1, :cond_6

    .line 109
    goto :goto_2

    .line 110
    :cond_6
    if-eqz v0, :cond_7

    .line 112
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 115
    move-result p2

    .line 116
    if-ne p2, v1, :cond_7

    .line 118
    goto :goto_2

    .line 119
    :cond_7
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 121
    sget-object v0, Landroidx/compose/ui/node/d0;->Placement:Landroidx/compose/ui/node/d0;

    .line 123
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 126
    :goto_2
    iget-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 128
    if-nez p1, :cond_8

    .line 130
    return v1

    .line 131
    :cond_8
    return v2

    .line 132
    :cond_9
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 134
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 137
    throw p1

    .line 138
    :cond_a
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 140
    if-eqz p1, :cond_b

    .line 142
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 145
    :cond_b
    return v2
.end method

.method public final U(Landroidx/compose/ui/node/l0;Z)Z
    .locals 4
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/node/y0$b;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eq v0, v1, :cond_8

    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v0, v3, :cond_8

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_7

    .line 23
    const/4 v3, 0x4

    .line 24
    if-eq v0, v3, :cond_7

    .line 26
    const/4 v3, 0x5

    .line 27
    if-ne v0, v3, :cond_6

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 35
    if-nez p2, :cond_0

    .line 37
    return v2

    .line 38
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w1()V

    .line 41
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->c0()Z

    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_1

    .line 47
    return v2

    .line 48
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_3

    .line 54
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/y0;->o(Landroidx/compose/ui/node/l0;)Z

    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_2

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return v2

    .line 62
    :cond_3
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_4

    .line 68
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->w0()Z

    .line 71
    move-result p2

    .line 72
    if-ne p2, v1, :cond_4

    .line 74
    goto :goto_1

    .line 75
    :cond_4
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 77
    sget-object v0, Landroidx/compose/ui/node/d0;->Measurement:Landroidx/compose/ui/node/d0;

    .line 79
    invoke-virtual {p2, p1, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 82
    :goto_1
    iget-boolean p1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 84
    if-nez p1, :cond_5

    .line 86
    return v1

    .line 87
    :cond_5
    return v2

    .line 88
    :cond_6
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 90
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 93
    throw p1

    .line 94
    :cond_7
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->h:Landroidx/compose/runtime/collection/d;

    .line 96
    new-instance v1, Landroidx/compose/ui/node/y0$a;

    .line 98
    invoke-direct {v1, p1, v2, p2}, Landroidx/compose/ui/node/y0$a;-><init>(Landroidx/compose/ui/node/l0;ZZ)V

    .line 101
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 104
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 106
    if-eqz p1, :cond_8

    .line 108
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 111
    :cond_8
    return v2
.end method

.method public final W(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 3
    return-void
.end method

.method public final X(Landroidx/compose/ui/node/i2$a;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/i2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/y0;->j:Landroidx/compose/ui/node/i2$a;

    .line 3
    return-void
.end method

.method public final Y(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/unit/c;->x()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/unit/c;->g(JJ)Z

    .line 14
    move-result v0

    .line 15
    :goto_0
    if-nez v0, :cond_4

    .line 17
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 19
    if-eqz v0, :cond_1

    .line 21
    const-string v0, "updateRootConstraints called while measuring"

    .line 23
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 26
    :cond_1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 32
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_2

    .line 40
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 42
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->v1()V

    .line 45
    :cond_2
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->w1()V

    .line 50
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 52
    iget-object p2, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 54
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_3

    .line 60
    sget-object v0, Landroidx/compose/ui/node/d0;->LookaheadMeasurement:Landroidx/compose/ui/node/d0;

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    sget-object v0, Landroidx/compose/ui/node/d0;->Measurement:Landroidx/compose/ui/node/d0;

    .line 65
    :goto_1
    invoke-virtual {p1, p2, v0}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 68
    :cond_4
    return-void
.end method

.method public final f(Z)V
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 7
    invoke-virtual {p1, v0}, Landroidx/compose/ui/node/v1;->e(Landroidx/compose/ui/node/l0;)V

    .line 10
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/node/v1;->c()Z

    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    const-string p1, "Compose:onPositionedCallbacks"

    .line 20
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 23
    :try_start_0
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/node/v1;->a()V

    .line 28
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 38
    throw p1

    .line 39
    :cond_1
    return-void
.end method

.method public final l(Landroidx/compose/ui/node/l0;Z)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-string v0, "forceMeasureTheSubtree should be executed during the measureAndLayout pass"

    .line 7
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 10
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->C(Landroidx/compose/ui/node/l0;Z)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    const-string v0, "node not yet measured"

    .line 18
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 21
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/y0;->m(Landroidx/compose/ui/node/l0;Z)V

    .line 24
    return-void
.end method

.method public final p()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 3
    return v0
.end method

.method public final q()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/p;->i()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final r()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->e:Landroidx/compose/ui/node/v1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v1;->c()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final t()J
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-string v0, "measureIteration should be only used during the measure/layout pass"

    .line 7
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 10
    :cond_0
    iget-wide v0, p0, Landroidx/compose/ui/node/y0;->g:J

    .line 12
    return-wide v0
.end method

.method public final w()Landroidx/compose/ui/node/i2$a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->j:Landroidx/compose/ui/node/i2$a;

    .line 3
    return-object v0
.end method

.method public final y(Lkotlin/jvm/functions/Function0;)Z
    .locals 8
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->z()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-string v0, "performMeasureAndLayout called with unattached root"

    .line 11
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    const-string v0, "performMeasureAndLayout called with unplaced root"

    .line 24
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 27
    :cond_1
    iget-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 29
    if-eqz v0, :cond_2

    .line 31
    const-string v0, "performMeasureAndLayout called during measure layout"

    .line 33
    invoke-static {v0}, Lu0/a;->g(Ljava/lang/String;)V

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->i:Landroidx/compose/ui/unit/c;

    .line 38
    const/4 v1, 0x0

    .line 39
    if-eqz v0, :cond_f

    .line 41
    const/4 v0, 0x1

    .line 42
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 44
    iput-boolean v0, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 46
    :try_start_0
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 48
    invoke-virtual {v2}, Landroidx/compose/ui/node/p;->i()Z

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_c

    .line 54
    iget-object v2, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 56
    move v3, v1

    .line 57
    :cond_3
    :goto_0
    :try_start_1
    invoke-static {v2}, Landroidx/compose/ui/node/p;->b(Landroidx/compose/ui/node/p;)Landroidx/compose/ui/node/n;

    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v4}, Landroidx/compose/ui/node/n;->c()Z

    .line 64
    move-result v4

    .line 65
    if-nez v4, :cond_5

    .line 67
    invoke-static {v2}, Landroidx/compose/ui/node/p;->b(Landroidx/compose/ui/node/p;)Landroidx/compose/ui/node/n;

    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4}, Landroidx/compose/ui/node/n;->e()Landroidx/compose/ui/node/l0;

    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 78
    move-result-object v5

    .line 79
    if-eqz v5, :cond_4

    .line 81
    move v5, v0

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    move v5, v1

    .line 84
    :goto_1
    move v6, v1

    .line 85
    goto :goto_3

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    goto/16 :goto_6

    .line 89
    :cond_5
    invoke-static {v2}, Landroidx/compose/ui/node/p;->c(Landroidx/compose/ui/node/p;)Landroidx/compose/ui/node/n;

    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {v4}, Landroidx/compose/ui/node/n;->c()Z

    .line 96
    move-result v4

    .line 97
    if-nez v4, :cond_7

    .line 99
    invoke-static {v2}, Landroidx/compose/ui/node/p;->c(Landroidx/compose/ui/node/p;)Landroidx/compose/ui/node/n;

    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {v4}, Landroidx/compose/ui/node/n;->e()Landroidx/compose/ui/node/l0;

    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->t0()Landroidx/compose/ui/node/l0;

    .line 110
    move-result-object v5

    .line 111
    if-eqz v5, :cond_6

    .line 113
    move v5, v0

    .line 114
    goto :goto_2

    .line 115
    :cond_6
    move v5, v1

    .line 116
    :goto_2
    move v6, v0

    .line 117
    goto :goto_3

    .line 118
    :cond_7
    invoke-static {v2}, Landroidx/compose/ui/node/p;->a(Landroidx/compose/ui/node/p;)Landroidx/compose/ui/node/n;

    .line 121
    move-result-object v4

    .line 122
    invoke-virtual {v4}, Landroidx/compose/ui/node/n;->c()Z

    .line 125
    move-result v4

    .line 126
    if-nez v4, :cond_b

    .line 128
    invoke-static {v2}, Landroidx/compose/ui/node/p;->a(Landroidx/compose/ui/node/p;)Landroidx/compose/ui/node/n;

    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v4}, Landroidx/compose/ui/node/n;->e()Landroidx/compose/ui/node/l0;

    .line 135
    move-result-object v4

    .line 136
    move v6, v0

    .line 137
    move v5, v1

    .line 138
    :goto_3
    if-eqz v6, :cond_8

    .line 140
    invoke-direct {p0, v4, v5}, Landroidx/compose/ui/node/y0;->H(Landroidx/compose/ui/node/l0;Z)Z

    .line 143
    move-result v5

    .line 144
    goto :goto_4

    .line 145
    :cond_8
    invoke-direct {p0, v4, v5, v0}, Landroidx/compose/ui/node/y0;->J(Landroidx/compose/ui/node/l0;ZZ)Z

    .line 148
    move-result v5

    .line 149
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->q0()Z

    .line 152
    move-result v6

    .line 153
    if-eqz v6, :cond_9

    .line 155
    iget-object v6, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 157
    sget-object v7, Landroidx/compose/ui/node/d0;->LookaheadPlacement:Landroidx/compose/ui/node/d0;

    .line 159
    invoke-virtual {v6, v4, v7}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 162
    :cond_9
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->o0()Z

    .line 165
    move-result v6

    .line 166
    if-eqz v6, :cond_a

    .line 168
    iget-object v6, p0, Landroidx/compose/ui/node/y0;->b:Landroidx/compose/ui/node/p;

    .line 170
    sget-object v7, Landroidx/compose/ui/node/d0;->Placement:Landroidx/compose/ui/node/d0;

    .line 172
    invoke-virtual {v6, v4, v7}, Landroidx/compose/ui/node/p;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/d0;)V

    .line 175
    :cond_a
    :goto_4
    iget-object v6, p0, Landroidx/compose/ui/node/y0;->a:Landroidx/compose/ui/node/l0;

    .line 177
    if-ne v4, v6, :cond_3

    .line 179
    if-eqz v5, :cond_3

    .line 181
    move v3, v0

    .line 182
    goto :goto_0

    .line 183
    :cond_b
    if-eqz p1, :cond_d

    .line 185
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 188
    goto :goto_5

    .line 189
    :catchall_1
    move-exception p1

    .line 190
    move v3, v1

    .line 191
    goto :goto_6

    .line 192
    :cond_c
    move v3, v1

    .line 193
    :cond_d
    :goto_5
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 195
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 197
    move v1, v3

    .line 198
    goto :goto_7

    .line 199
    :goto_6
    :try_start_2
    iget-object v0, p0, Landroidx/compose/ui/node/y0;->j:Landroidx/compose/ui/node/i2$a;

    .line 201
    if-eqz v0, :cond_e

    .line 203
    invoke-interface {v0, p1}, Landroidx/compose/ui/node/i2$a;->a(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 206
    goto :goto_5

    .line 207
    :goto_7
    iget-object p1, p0, Landroidx/compose/ui/node/y0;->k:Landroidx/compose/ui/node/s0;

    .line 209
    if-eqz p1, :cond_f

    .line 211
    invoke-virtual {p1}, Landroidx/compose/ui/node/s0;->a()V

    .line 214
    goto :goto_9

    .line 215
    :catchall_2
    move-exception p1

    .line 216
    goto :goto_8

    .line 217
    :cond_e
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 218
    :goto_8
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->c:Z

    .line 220
    iput-boolean v1, p0, Landroidx/compose/ui/node/y0;->d:Z

    .line 222
    throw p1

    .line 223
    :cond_f
    :goto_9
    invoke-direct {p0}, Landroidx/compose/ui/node/y0;->e()V

    .line 226
    return v1
.end method
