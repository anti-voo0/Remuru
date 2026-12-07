.class public final Landroidx/compose/ui/spatial/j;
.super Ljava/lang/Object;
.source "RectManager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 6 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 12 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 15 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 16 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 17 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 18 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 20 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 21 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,730:1\n1516#2:731\n701#3:732\n287#4,6:733\n971#5,7:739\n978#5,3:747\n982#5,3:751\n712#5:792\n713#5,8:794\n721#5,4:803\n725#5:809\n728#5,3:887\n1117#6:746\n1072#6:750\n1137#6,3:757\n1051#6:793\n1111#6:802\n1160#6,2:807\n1072#6:810\n1#7:754\n119#8:755\n95#8:756\n119#8:780\n95#8:781\n119#8:811\n119#8:890\n32#9:760\n159#9:782\n159#9:787\n80#10:761\n53#10,3:784\n53#10,3:789\n60#10:892\n85#10:899\n70#10:901\n90#10:908\n213#11:762\n213#11:771\n424#12,8:763\n424#12,8:772\n30#13:783\n30#13:788\n698#14:812\n633#14,6:813\n654#14,3:819\n639#14,2:822\n699#14:831\n642#14,2:879\n657#14,3:881\n644#14:884\n634#14:885\n701#14:886\n573#15:824\n586#15,6:825\n594#15:832\n589#15,9:833\n602#15,2:843\n604#15,8:848\n612#15,9:859\n621#15,8:871\n247#16:842\n240#17,3:845\n243#17,3:868\n1107#18:856\n1085#18,2:857\n65#19:891\n69#19:900\n23#20,5:893\n23#20,5:902\n54#21:898\n59#21:907\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n*L\n53#1:731\n80#1:732\n112#1:733,6\n113#1:739,7\n113#1:747,3\n113#1:751,3\n583#1:792\n583#1:794,8\n583#1:803,4\n583#1:809\n583#1:887,3\n113#1:746\n113#1:750\n353#1:757,3\n583#1:793\n583#1:802\n583#1:807,2\n583#1:810\n295#1:755\n296#1:756\n416#1:780\n417#1:781\n592#1:811\n615#1:890\n353#1:760\n435#1:782\n447#1:787\n353#1:761\n435#1:784,3\n447#1:789,3\n630#1:892\n631#1:899\n632#1:901\n633#1:908\n369#1:762\n376#1:771\n369#1:763,8\n376#1:772,8\n435#1:783\n447#1:788\n592#1:812\n592#1:813,6\n592#1:819,3\n592#1:822,2\n592#1:831\n592#1:879,2\n592#1:881,3\n592#1:884\n592#1:885\n592#1:886\n592#1:824\n592#1:825,6\n592#1:832\n592#1:833,9\n592#1:843,2\n592#1:848,8\n592#1:859,9\n592#1:871,8\n592#1:842\n592#1:845,3\n592#1:868,3\n592#1:856\n592#1:857,2\n630#1:891\n632#1:900\n630#1:893,5\n632#1:902,5\n631#1:898\n633#1:907\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0001\u0018\u00002\u00020\u0001B!\u0012\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000bJ\u001b\u0010\u0012\u001a\u00020\t*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ5\u0010#\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 \u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\t\u00a2\u0006\u0004\u0008%\u0010\u001bJ\r\u0010&\u001a\u00020\t\u00a2\u0006\u0004\u0008&\u0010\u001bJ\u0015\u0010(\u001a\u00020\t2\u0006\u0010\'\u001a\u00020\u0014\u00a2\u0006\u0004\u0008(\u0010)J\r\u0010*\u001a\u00020\t\u00a2\u0006\u0004\u0008*\u0010\u001bJ\u001d\u0010-\u001a\u0004\u0018\u00010\u00012\u000c\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\t0+\u00a2\u0006\u0004\u0008-\u0010.JA\u00108\u001a\u0002072\u0006\u0010/\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00104\u001a\u0002032\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t05\u00a2\u0006\u0004\u00088\u00109JA\u0010:\u001a\u0002072\u0006\u0010/\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00104\u001a\u0002032\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t05\u00a2\u0006\u0004\u0008:\u00109J\u0017\u0010<\u001a\u00020\t2\u0008\u0010;\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008<\u0010=J\u0015\u0010>\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008>\u0010\u000bJ%\u0010A\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u0014\u00a2\u0006\u0004\u0008A\u0010BJ\u0015\u0010C\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008C\u0010\u000bJ\u0015\u0010D\u001a\u00020\u00172\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008D\u0010\u0019J\u0015\u0010E\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008E\u0010\u000bJ\u001f\u0010H\u001a\u00020\u00142\u0006\u0010F\u001a\u00020 2\u0006\u0010G\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008H\u0010IJ9\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020 2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020 2\u0006\u0010N\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008P\u0010QJ3\u0010R\u001a\u00020\u0014*\u0002032\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020 2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008R\u0010SJ\u001b\u0010U\u001a\u00020\u0014*\u00020\u00032\u0006\u0010T\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008U\u0010VJ\u0015\u0010W\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0003\u00a2\u0006\u0004\u0008W\u0010\u000bR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010ZR\u0017\u0010_\u001a\u00020[8\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010\\\u001a\u0004\u0008]\u0010^R \u0010e\u001a\u00020`8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008P\u0010a\u0012\u0004\u0008d\u0010\u001b\u001a\u0004\u0008b\u0010cR \u0010h\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0+0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010gR\u0016\u0010j\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010iR\u0016\u0010k\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010iR\u0016\u0010l\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010mR\u0016\u0010p\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010oR\u001a\u0010r\u001a\u0008\u0012\u0004\u0012\u00020\t0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010qR\u0014\u0010t\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008R\u0010s\u00a8\u0006u"
    }
    d2 = {
        "Landroidx/compose/ui/spatial/j;",
        "",
        "Landroidx/collection/q0;",
        "Landroidx/compose/ui/node/l0;",
        "layoutNodes",
        "Landroidx/compose/ui/spatial/c;",
        "executeDelayed",
        "<init>",
        "(Landroidx/collection/q0;Landroidx/compose/ui/spatial/c;)V",
        "",
        "x",
        "(Landroidx/compose/ui/node/l0;)V",
        "layoutNode",
        "k",
        "j",
        "Landroidx/compose/ui/node/m1;",
        "Lo0/e;",
        "rect",
        "b",
        "(Landroidx/compose/ui/node/m1;Lo0/e;)V",
        "",
        "i",
        "(Landroidx/compose/ui/node/m1;)Z",
        "Landroidx/compose/ui/unit/r;",
        "q",
        "(Landroidx/compose/ui/node/l0;)J",
        "m",
        "()V",
        "screenOffset",
        "windowOffset",
        "Landroidx/compose/ui/graphics/v3;",
        "viewToWindowMatrix",
        "",
        "windowWidth",
        "windowHeight",
        "D",
        "(JJ[FII)V",
        "y",
        "c",
        "ensureSomethingScheduled",
        "z",
        "(Z)V",
        "w",
        "Lkotlin/Function0;",
        "callback",
        "s",
        "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "id",
        "",
        "throttleMillis",
        "debounceMillis",
        "Landroidx/compose/ui/node/j;",
        "node",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/spatial/l;",
        "Landroidx/compose/ui/node/j$a;",
        "u",
        "(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;",
        "t",
        "token",
        "A",
        "(Ljava/lang/Object;)V",
        "n",
        "focusable",
        "gesturable",
        "C",
        "(Landroidx/compose/ui/node/l0;ZZ)V",
        "r",
        "e",
        "v",
        "targetId",
        "otherId",
        "p",
        "(II)Z",
        "left",
        "top",
        "right",
        "bottom",
        "containerId",
        "Landroidx/compose/ui/focus/x0;",
        "d",
        "(IIIII)Landroidx/compose/ui/focus/x0;",
        "l",
        "(Landroidx/compose/ui/node/j;IIII)Z",
        "container",
        "o",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z",
        "B",
        "a",
        "Landroidx/collection/q0;",
        "Landroidx/compose/ui/spatial/c;",
        "Landroidx/compose/ui/spatial/e;",
        "Landroidx/compose/ui/spatial/e;",
        "f",
        "()Landroidx/compose/ui/spatial/e;",
        "rects",
        "Landroidx/compose/ui/spatial/m;",
        "Landroidx/compose/ui/spatial/m;",
        "g",
        "()Landroidx/compose/ui/spatial/m;",
        "h",
        "throttledCallbacks",
        "Landroidx/collection/n2;",
        "Landroidx/collection/n2;",
        "callbacks",
        "Z",
        "isDirty",
        "isScreenOrWindowDirty",
        "isFragmented",
        "Ljava/lang/Object;",
        "dispatchToken",
        "J",
        "scheduledDispatchDeadline",
        "Lkotlin/jvm/functions/Function0;",
        "dispatchLambda",
        "Lo0/e;",
        "cachedRect",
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
        "SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 6 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 12 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 15 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 16 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 17 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 18 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 20 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 21 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,730:1\n1516#2:731\n701#3:732\n287#4,6:733\n971#5,7:739\n978#5,3:747\n982#5,3:751\n712#5:792\n713#5,8:794\n721#5,4:803\n725#5:809\n728#5,3:887\n1117#6:746\n1072#6:750\n1137#6,3:757\n1051#6:793\n1111#6:802\n1160#6,2:807\n1072#6:810\n1#7:754\n119#8:755\n95#8:756\n119#8:780\n95#8:781\n119#8:811\n119#8:890\n32#9:760\n159#9:782\n159#9:787\n80#10:761\n53#10,3:784\n53#10,3:789\n60#10:892\n85#10:899\n70#10:901\n90#10:908\n213#11:762\n213#11:771\n424#12,8:763\n424#12,8:772\n30#13:783\n30#13:788\n698#14:812\n633#14,6:813\n654#14,3:819\n639#14,2:822\n699#14:831\n642#14,2:879\n657#14,3:881\n644#14:884\n634#14:885\n701#14:886\n573#15:824\n586#15,6:825\n594#15:832\n589#15,9:833\n602#15,2:843\n604#15,8:848\n612#15,9:859\n621#15,8:871\n247#16:842\n240#17,3:845\n243#17,3:868\n1107#18:856\n1085#18,2:857\n65#19:891\n69#19:900\n23#20,5:893\n23#20,5:902\n54#21:898\n59#21:907\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n*L\n53#1:731\n80#1:732\n112#1:733,6\n113#1:739,7\n113#1:747,3\n113#1:751,3\n583#1:792\n583#1:794,8\n583#1:803,4\n583#1:809\n583#1:887,3\n113#1:746\n113#1:750\n353#1:757,3\n583#1:793\n583#1:802\n583#1:807,2\n583#1:810\n295#1:755\n296#1:756\n416#1:780\n417#1:781\n592#1:811\n615#1:890\n353#1:760\n435#1:782\n447#1:787\n353#1:761\n435#1:784,3\n447#1:789,3\n630#1:892\n631#1:899\n632#1:901\n633#1:908\n369#1:762\n376#1:771\n369#1:763,8\n376#1:772,8\n435#1:783\n447#1:788\n592#1:812\n592#1:813,6\n592#1:819,3\n592#1:822,2\n592#1:831\n592#1:879,2\n592#1:881,3\n592#1:884\n592#1:885\n592#1:886\n592#1:824\n592#1:825,6\n592#1:832\n592#1:833,9\n592#1:843,2\n592#1:848,8\n592#1:859,9\n592#1:871,8\n592#1:842\n592#1:845,3\n592#1:868,3\n592#1:856\n592#1:857,2\n630#1:891\n632#1:900\n630#1:893,5\n632#1:902,5\n631#1:898\n633#1:907\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private final a:Landroidx/collection/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/node/l0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/spatial/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/spatial/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/spatial/m;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Z

.field private g:Z

.field private h:Z

.field private i:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:J

.field private final k:Lkotlin/jvm/functions/Function0;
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

.field private final l:Lo0/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Landroidx/compose/ui/spatial/j;-><init>(Landroidx/collection/q0;Landroidx/compose/ui/spatial/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/collection/q0;Landroidx/compose/ui/spatial/c;)V
    .locals 2
    .param p1    # Landroidx/collection/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/spatial/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/node/l0;",
            ">;",
            "Landroidx/compose/ui/spatial/c;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->a:Landroidx/collection/q0;

    .line 4
    iput-object p2, p0, Landroidx/compose/ui/spatial/j;->b:Landroidx/compose/ui/spatial/c;

    .line 5
    new-instance p1, Landroidx/compose/ui/spatial/e;

    invoke-direct {p1}, Landroidx/compose/ui/spatial/e;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 6
    new-instance p1, Landroidx/compose/ui/spatial/m;

    invoke-direct {p1}, Landroidx/compose/ui/spatial/m;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 7
    new-instance p1, Landroidx/collection/n2;

    const/4 p2, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p1, v1, p2, v0}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->e:Landroidx/collection/n2;

    const-wide/16 p1, -0x1

    .line 9
    iput-wide p1, p0, Landroidx/compose/ui/spatial/j;->j:J

    .line 10
    new-instance p1, Landroidx/compose/ui/spatial/j$a;

    invoke-direct {p1, p0}, Landroidx/compose/ui/spatial/j$a;-><init>(Landroidx/compose/ui/spatial/j;)V

    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->k:Lkotlin/jvm/functions/Function0;

    .line 11
    new-instance p1, Lo0/e;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p2, p2, p2}, Lo0/e;-><init>(FFFF)V

    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->l:Lo0/e;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/collection/q0;Landroidx/compose/ui/spatial/c;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 12
    invoke-static {}, Landroidx/collection/r0;->d()Landroidx/collection/q0;

    move-result-object p1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    .line 13
    sget-object p2, Landroidx/compose/ui/spatial/b;->a:Landroidx/compose/ui/spatial/b;

    .line 14
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/spatial/j;-><init>(Landroidx/collection/q0;Landroidx/compose/ui/spatial/c;)V

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/spatial/j;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->i:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method private final b(Landroidx/compose/ui/node/m1;Lo0/e;)V
    .locals 7

    .prologue
    .line 1
    :goto_0
    if-eqz p1, :cond_2

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 10
    move-result-object v1

    .line 11
    const-wide v2, 0xffffffffL

    .line 16
    const/16 v4, 0x20

    .line 18
    if-ne p1, v1, :cond_0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->h0()Z

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 26
    invoke-virtual {p0, v0}, Landroidx/compose/ui/spatial/j;->e(Landroidx/compose/ui/node/l0;)J

    .line 29
    move-result-wide v0

    .line 30
    sget-object v5, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 32
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 38
    move-result-wide v5

    .line 39
    invoke-static {v0, v1, v5, v6}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_0

    .line 45
    shr-long v5, v0, v4

    .line 47
    long-to-int p1, v5

    .line 48
    int-to-float p1, p1

    .line 49
    and-long/2addr v0, v2

    .line 50
    long-to-int v0, v0

    .line 51
    int-to-float v0, v0

    .line 52
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 55
    move-result p1

    .line 56
    int-to-long v5, p1

    .line 57
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 60
    move-result p1

    .line 61
    int-to-long v0, p1

    .line 62
    shl-long v4, v5, v4

    .line 64
    and-long/2addr v0, v2

    .line 65
    or-long/2addr v0, v4

    .line 66
    invoke-virtual {p2, v0, v1}, Lo0/e;->H(J)V

    .line 69
    return-void

    .line 70
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->W5()Landroidx/compose/ui/node/y1;

    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 76
    invoke-interface {v0}, Landroidx/compose/ui/node/y1;->b()[F

    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0}, Landroidx/compose/ui/graphics/w3;->b([F)Z

    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_1

    .line 86
    invoke-static {v0, p2}, Landroidx/compose/ui/graphics/v3;->l([FLo0/e;)V

    .line 89
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->L2()J

    .line 92
    move-result-wide v0

    .line 93
    shr-long v5, v0, v4

    .line 95
    long-to-int v5, v5

    .line 96
    int-to-float v5, v5

    .line 97
    and-long/2addr v0, v2

    .line 98
    long-to-int v0, v0

    .line 99
    int-to-float v0, v0

    .line 100
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 103
    move-result v1

    .line 104
    int-to-long v5, v1

    .line 105
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 108
    move-result v0

    .line 109
    int-to-long v0, v0

    .line 110
    shl-long v4, v5, v4

    .line 112
    and-long/2addr v0, v2

    .line 113
    or-long/2addr v0, v4

    .line 114
    invoke-virtual {p2, v0, v1}, Lo0/e;->H(J)V

    .line 117
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 120
    move-result-object p1

    .line 121
    goto :goto_0

    .line 122
    :cond_2
    return-void
.end method

.method public static synthetic h()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final i(Landroidx/compose/ui/node/m1;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->W5()Landroidx/compose/ui/node/y1;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-interface {p1}, Landroidx/compose/ui/node/y1;->b()[F

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Landroidx/compose/ui/graphics/w3;->b([F)Z

    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :cond_0
    return v0
.end method

.method private final j(Landroidx/compose/ui/node/l0;)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v1, v2}, Landroidx/compose/ui/node/l0;->i2(Z)V

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v4}, Landroidx/compose/ui/node/b1;->Z()I

    .line 20
    move-result v5

    .line 21
    invoke-virtual {v4}, Landroidx/compose/ui/node/b1;->t0()I

    .line 24
    move-result v4

    .line 25
    iget-object v6, v0, Landroidx/compose/ui/spatial/j;->l:Lo0/e;

    .line 27
    int-to-float v5, v5

    .line 28
    int-to-float v4, v4

    .line 29
    const/4 v7, 0x0

    .line 30
    invoke-virtual {v6, v7, v7, v5, v4}, Lo0/e;->B(FFFF)V

    .line 33
    invoke-direct {v0, v3, v6}, Landroidx/compose/ui/spatial/j;->b(Landroidx/compose/ui/node/m1;Lo0/e;)V

    .line 36
    invoke-virtual {v6}, Lo0/e;->k()F

    .line 39
    move-result v3

    .line 40
    float-to-int v9, v3

    .line 41
    invoke-virtual {v6}, Lo0/e;->p()F

    .line 44
    move-result v3

    .line 45
    float-to-int v10, v3

    .line 46
    invoke-virtual {v6}, Lo0/e;->n()F

    .line 49
    move-result v3

    .line 50
    float-to-int v11, v3

    .line 51
    invoke-virtual {v6}, Lo0/e;->c()F

    .line 54
    move-result v3

    .line 55
    float-to-int v12, v3

    .line 56
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 59
    move-result v8

    .line 60
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->P()Z

    .line 63
    move-result v3

    .line 64
    invoke-virtual {v1, v2}, Landroidx/compose/ui/node/l0;->e2(Z)V

    .line 67
    if-eqz v3, :cond_0

    .line 69
    iget-object v7, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 71
    invoke-virtual/range {v7 .. v12}, Landroidx/compose/ui/spatial/e;->B(IIIII)Z

    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_2

    .line 77
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_1

    .line 83
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->Z()I

    .line 86
    move-result v3

    .line 87
    :goto_0
    move v13, v3

    .line 88
    goto :goto_1

    .line 89
    :cond_1
    const/4 v3, -0x1

    .line 90
    goto :goto_0

    .line 91
    :goto_1
    iget-object v7, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 93
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 96
    move-result-object v3

    .line 97
    const/16 v4, 0x400

    .line 99
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 102
    move-result v14

    .line 103
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 106
    move-result-object v3

    .line 107
    const/16 v4, 0x10

    .line 109
    invoke-virtual {v3, v4}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 112
    move-result v15

    .line 113
    iget-object v3, v0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 115
    invoke-virtual {v3}, Landroidx/compose/ui/spatial/m;->m()Landroidx/collection/a2;

    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v3, v8}, Landroidx/collection/q0;->e(I)Z

    .line 122
    move-result v16

    .line 123
    const/16 v18, 0x200

    .line 125
    const/16 v19, 0x0

    .line 127
    const/16 v17, 0x0

    .line 129
    invoke-static/range {v7 .. v19}, Landroidx/compose/ui/spatial/e;->s(Landroidx/compose/ui/spatial/e;IIIIIIZZZIILjava/lang/Object;)V

    .line 132
    :cond_2
    const/4 v3, 0x0

    .line 133
    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/l0;->s2(Z)V

    .line 136
    iput-boolean v2, v0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 138
    return-void
.end method

.method private final k(Landroidx/compose/ui/node/l0;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/spatial/j;->j(Landroidx/compose/ui/node/l0;)V

    .line 4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 13
    move-result p1

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    if-ge v1, p1, :cond_1

    .line 17
    aget-object v2, v0, v1

    .line 19
    check-cast v2, Landroidx/compose/ui/node/l0;

    .line 21
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 27
    invoke-direct {p0, v2}, Landroidx/compose/ui/spatial/j;->k(Landroidx/compose/ui/node/l0;)V

    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method private final q(Landroidx/compose/ui/node/l0;)J
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 13
    move-result-wide v1

    .line 14
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i0()Landroidx/compose/ui/node/m1;

    .line 17
    move-result-object p1

    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    if-eq p1, v0, :cond_1

    .line 22
    invoke-direct {p0, p1}, Landroidx/compose/ui/spatial/j;->i(Landroidx/compose/ui/node/m1;)Z

    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 28
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 36
    move-result-wide v0

    .line 37
    return-wide v0

    .line 38
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->L2()J

    .line 41
    move-result-wide v3

    .line 42
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 45
    move-result-wide v1

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-wide v1
.end method

.method private final x(Landroidx/compose/ui/node/l0;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->h0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Landroidx/compose/ui/spatial/j;->i(Landroidx/compose/ui/node/m1;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, Landroidx/compose/ui/node/l0;->i2(Z)V

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->J0()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    invoke-direct {p0, p1}, Landroidx/compose/ui/spatial/j;->q(Landroidx/compose/ui/node/l0;)J

    .line 30
    move-result-wide v1

    .line 31
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/node/l0;->q2(J)V

    .line 34
    invoke-virtual {p1, v0}, Landroidx/compose/ui/node/l0;->r2(Z)V

    .line 37
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->I0()J

    .line 40
    move-result-wide v1

    .line 41
    sget-object v3, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 43
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 49
    move-result-wide v3

    .line 50
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_1

    .line 56
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->T0()Landroidx/compose/runtime/collection/d;

    .line 59
    move-result-object p1

    .line 60
    iget-object v1, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 62
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 65
    move-result p1

    .line 66
    :goto_0
    if-ge v0, p1, :cond_1

    .line 68
    aget-object v2, v1, v0

    .line 70
    check-cast v2, Landroidx/compose/ui/node/l0;

    .line 72
    invoke-direct {p0, v2}, Landroidx/compose/ui/spatial/j;->x(Landroidx/compose/ui/node/l0;)V

    .line 75
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Lkotlin/jvm/internal/TypeIntrinsics;->B(Ljava/lang/Object;I)Z

    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->e:Landroidx/collection/n2;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->C0(Ljava/lang/Object;)Z

    .line 21
    return-void
.end method

.method public final B(Landroidx/compose/ui/node/l0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 6
    move-result p1

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, p1, v1}, Landroidx/compose/ui/spatial/e;->D(IZ)Z

    .line 11
    return-void
.end method

.method public final C(Landroidx/compose/ui/node/l0;ZZ)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->z()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1, p2, p3}, Landroidx/compose/ui/spatial/e;->C(IZZ)Z

    .line 16
    :cond_0
    return-void
.end method

.method public final D(JJ[FII)V
    .locals 9
    .param p5    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p5}, Landroidx/compose/ui/spatial/k;->a([F)I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 9
    if-nez v0, :cond_0

    .line 11
    :goto_0
    move-wide v2, p1

    .line 12
    move-wide v4, p3

    .line 13
    move-object v6, p5

    .line 14
    move v7, p6

    .line 15
    move/from16 v8, p7

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 p5, 0x0

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    invoke-virtual/range {v1 .. v8}, Landroidx/compose/ui/spatial/m;->H(JJ[FII)Z

    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_2

    .line 26
    iget-boolean p1, p0, Landroidx/compose/ui/spatial/j;->g:Z

    .line 28
    if-eqz p1, :cond_1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    goto :goto_3

    .line 33
    :cond_2
    :goto_2
    const/4 p1, 0x1

    .line 34
    :goto_3
    iput-boolean p1, p0, Landroidx/compose/ui/spatial/j;->g:Z

    .line 36
    return-void
.end method

.method public final c()V
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/spatial/j;->w()V

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    move-result-wide v6

    .line 8
    iget-boolean v0, p0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 10
    const/4 v8, 0x1

    .line 11
    const/4 v9, 0x0

    .line 12
    if-nez v0, :cond_1

    .line 14
    iget-boolean v1, p0, Landroidx/compose/ui/spatial/j;->g:Z

    .line 16
    if-eqz v1, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v10, v9

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    move v10, v8

    .line 22
    :goto_1
    if-eqz v0, :cond_5

    .line 24
    iput-boolean v9, p0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 26
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->e:Landroidx/collection/n2;

    .line 28
    iget-object v1, v0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 30
    iget v0, v0, Landroidx/collection/z2;->b:I

    .line 32
    move v2, v9

    .line 33
    :goto_2
    if-ge v2, v0, :cond_2

    .line 35
    aget-object v3, v1, v2

    .line 37
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 39
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 42
    add-int/lit8 v2, v2, 0x1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 47
    iget-object v11, v0, Landroidx/compose/ui/spatial/e;->a:[J

    .line 49
    iget v12, v0, Landroidx/compose/ui/spatial/e;->c:I

    .line 51
    move v13, v9

    .line 52
    :goto_3
    array-length v0, v11

    .line 53
    add-int/lit8 v0, v0, -0x2

    .line 55
    if-ge v13, v0, :cond_4

    .line 57
    if-ge v13, v12, :cond_4

    .line 59
    add-int/lit8 v0, v13, 0x2

    .line 61
    aget-wide v0, v11, v0

    .line 63
    const/16 v2, 0x3c

    .line 65
    shr-long v2, v0, v2

    .line 67
    long-to-int v2, v2

    .line 68
    and-int/2addr v2, v8

    .line 69
    if-eqz v2, :cond_3

    .line 71
    aget-wide v2, v11, v13

    .line 73
    add-int/lit8 v4, v13, 0x1

    .line 75
    aget-wide v4, v11, v4

    .line 77
    long-to-int v0, v0

    .line 78
    const v1, 0x1ffffff

    .line 81
    and-int/2addr v1, v0

    .line 82
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 84
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/spatial/m;->h(IJJJ)V

    .line 87
    :cond_3
    add-int/lit8 v13, v13, 0x3

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 92
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/e;->b()V

    .line 95
    :cond_5
    iget-boolean v0, p0, Landroidx/compose/ui/spatial/j;->g:Z

    .line 97
    if-eqz v0, :cond_6

    .line 99
    iput-boolean v9, p0, Landroidx/compose/ui/spatial/j;->g:Z

    .line 101
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 103
    invoke-virtual {v0, v6, v7}, Landroidx/compose/ui/spatial/m;->g(J)V

    .line 106
    :cond_6
    if-eqz v10, :cond_7

    .line 108
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 110
    invoke-virtual {v0, v6, v7}, Landroidx/compose/ui/spatial/m;->f(J)V

    .line 113
    :cond_7
    iget-boolean v0, p0, Landroidx/compose/ui/spatial/j;->h:Z

    .line 115
    if-eqz v0, :cond_8

    .line 117
    iput-boolean v9, p0, Landroidx/compose/ui/spatial/j;->h:Z

    .line 119
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 121
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/e;->e()V

    .line 124
    :cond_8
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 126
    invoke-virtual {v0, v6, v7}, Landroidx/compose/ui/spatial/m;->G(J)V

    .line 129
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 131
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m;->l()J

    .line 134
    move-result-wide v0

    .line 135
    const-wide/16 v2, 0x0

    .line 137
    cmp-long v0, v0, v2

    .line 139
    if-lez v0, :cond_9

    .line 141
    invoke-virtual {p0, v8}, Landroidx/compose/ui/spatial/j;->z(Z)V

    .line 144
    :cond_9
    return-void
.end method

.method public final d(IIIII)Landroidx/compose/ui/focus/x0;
    .locals 25
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/spatial/j;->a:Landroidx/collection/q0;

    .line 5
    move/from16 v2, p5

    .line 7
    invoke-virtual {v1, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    move-object v6, v1

    .line 12
    check-cast v6, Landroidx/compose/ui/node/l0;

    .line 14
    if-nez v6, :cond_0

    .line 16
    const/16 p5, 0x0

    .line 18
    goto/16 :goto_2

    .line 20
    :cond_0
    invoke-static {v6}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_1

    .line 34
    invoke-static {v1}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_1

    .line 40
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 43
    move-result v1

    .line 44
    move v9, v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v9, -0x1

    .line 47
    :goto_0
    iget-object v1, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 49
    move/from16 v2, p1

    .line 51
    int-to-long v3, v2

    .line 52
    const/16 v5, 0x20

    .line 54
    shl-long/2addr v3, v5

    .line 55
    move/from16 v10, p2

    .line 57
    int-to-long v11, v10

    .line 58
    const-wide v13, 0xffffffffL

    .line 63
    and-long/2addr v11, v13

    .line 64
    or-long/2addr v11, v3

    .line 65
    move/from16 v4, p3

    .line 67
    move-wide v15, v13

    .line 68
    int-to-long v13, v4

    .line 69
    shl-long/2addr v13, v5

    .line 70
    move/from16 v5, p4

    .line 72
    const/16 p5, 0x0

    .line 74
    int-to-long v7, v5

    .line 75
    and-long/2addr v7, v15

    .line 76
    or-long/2addr v7, v13

    .line 77
    iget-object v13, v1, Landroidx/compose/ui/spatial/e;->a:[J

    .line 79
    iget v14, v1, Landroidx/compose/ui/spatial/e;->c:I

    .line 81
    const v1, 0x7fffffff

    .line 84
    move-object/from16 v16, p5

    .line 86
    const/4 v3, 0x0

    .line 87
    :goto_1
    array-length v15, v13

    .line 88
    add-int/lit8 v15, v15, -0x2

    .line 90
    if-ge v3, v15, :cond_14

    .line 92
    if-ge v3, v14, :cond_14

    .line 94
    add-int/lit8 v15, v3, 0x2

    .line 96
    move/from16 v18, v3

    .line 98
    aget-wide v2, v13, v15

    .line 100
    const/16 v15, 0x3d

    .line 102
    shr-long v4, v2, v15

    .line 104
    long-to-int v4, v4

    .line 105
    const/4 v5, 0x1

    .line 106
    and-int/2addr v4, v5

    .line 107
    if-eqz v4, :cond_11

    .line 109
    aget-wide v19, v13, v18

    .line 111
    add-int/lit8 v4, v18, 0x1

    .line 113
    aget-wide v21, v13, v4

    .line 115
    sub-long v19, v7, v19

    .line 117
    const-wide v23, 0x100000001L

    .line 122
    sub-long v19, v19, v23

    .line 124
    sub-long v21, v21, v11

    .line 126
    sub-long v21, v21, v23

    .line 128
    or-long v19, v19, v21

    .line 130
    const-wide v21, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 135
    and-long v19, v19, v21

    .line 137
    const-wide/16 v21, 0x0

    .line 139
    cmp-long v4, v19, v21

    .line 141
    if-nez v4, :cond_11

    .line 143
    long-to-int v2, v2

    .line 144
    const v3, 0x1ffffff

    .line 147
    and-int/2addr v2, v3

    .line 148
    iget-object v3, v0, Landroidx/compose/ui/spatial/j;->a:Landroidx/collection/q0;

    .line 150
    invoke-virtual {v3, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 153
    move-result-object v3

    .line 154
    move-object v15, v3

    .line 155
    check-cast v15, Landroidx/compose/ui/node/l0;

    .line 157
    if-eqz v15, :cond_10

    .line 159
    if-ne v9, v2, :cond_2

    .line 161
    const/4 v2, -0x1

    .line 162
    if-eq v9, v2, :cond_3

    .line 164
    :goto_2
    return-object p5

    .line 165
    :cond_2
    const/4 v2, -0x1

    .line 166
    :cond_3
    invoke-virtual {v15}, Landroidx/compose/ui/node/l0;->d0()I

    .line 169
    move-result v3

    .line 170
    if-ge v3, v1, :cond_f

    .line 172
    invoke-virtual {v0, v15, v6}, Landroidx/compose/ui/spatial/j;->o(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z

    .line 175
    move-result v3

    .line 176
    if-eqz v3, :cond_f

    .line 178
    invoke-virtual {v15}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 181
    move-result-object v3

    .line 182
    invoke-static {v3}, Landroidx/compose/ui/node/k1;->c(Landroidx/compose/ui/node/k1;)I

    .line 185
    move-result v4

    .line 186
    and-int/lit16 v4, v4, 0x400

    .line 188
    if-eqz v4, :cond_d

    .line 190
    invoke-virtual {v3}, Landroidx/compose/ui/node/k1;->l()Landroidx/compose/ui/g0$d;

    .line 193
    move-result-object v3

    .line 194
    :goto_3
    if-eqz v3, :cond_d

    .line 196
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 199
    move-result v4

    .line 200
    and-int/lit16 v4, v4, 0x400

    .line 202
    if-eqz v4, :cond_c

    .line 204
    move-object/from16 v17, p5

    .line 206
    move-object v4, v3

    .line 207
    :goto_4
    if-eqz v4, :cond_c

    .line 209
    instance-of v2, v4, Landroidx/compose/ui/focus/z0;

    .line 211
    if-eqz v2, :cond_4

    .line 213
    move/from16 v21, v1

    .line 215
    move-object/from16 v22, v6

    .line 217
    const/4 v6, 0x0

    .line 218
    goto/16 :goto_a

    .line 220
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 223
    move-result v2

    .line 224
    and-int/lit16 v2, v2, 0x400

    .line 226
    if-eqz v2, :cond_a

    .line 228
    instance-of v2, v4, Landroidx/compose/ui/node/m;

    .line 230
    if-eqz v2, :cond_a

    .line 232
    move-object v2, v4

    .line 233
    check-cast v2, Landroidx/compose/ui/node/m;

    .line 235
    invoke-virtual {v2}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 238
    move-result-object v2

    .line 239
    const/4 v5, 0x0

    .line 240
    :goto_5
    if-eqz v2, :cond_9

    .line 242
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 245
    move-result v0

    .line 246
    and-int/lit16 v0, v0, 0x400

    .line 248
    if-eqz v0, :cond_8

    .line 250
    add-int/lit8 v5, v5, 0x1

    .line 252
    const/4 v0, 0x1

    .line 253
    if-ne v5, v0, :cond_5

    .line 255
    move/from16 v21, v1

    .line 257
    move-object v4, v2

    .line 258
    :goto_6
    move-object/from16 v22, v6

    .line 260
    const/4 v6, 0x0

    .line 261
    goto :goto_8

    .line 262
    :cond_5
    if-nez v17, :cond_6

    .line 264
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 266
    move/from16 v21, v1

    .line 268
    const/16 v1, 0x10

    .line 270
    new-array v1, v1, [Landroidx/compose/ui/g0$d;

    .line 272
    move-object/from16 v22, v6

    .line 274
    const/4 v6, 0x0

    .line 275
    invoke-direct {v0, v1, v6}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 278
    goto :goto_7

    .line 279
    :cond_6
    move/from16 v21, v1

    .line 281
    move-object/from16 v22, v6

    .line 283
    const/4 v6, 0x0

    .line 284
    move-object/from16 v0, v17

    .line 286
    :goto_7
    if-eqz v4, :cond_7

    .line 288
    invoke-virtual {v0, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 291
    move-object/from16 v4, p5

    .line 293
    :cond_7
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 296
    move-object/from16 v17, v0

    .line 298
    goto :goto_8

    .line 299
    :cond_8
    move/from16 v21, v1

    .line 301
    goto :goto_6

    .line 302
    :goto_8
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 305
    move-result-object v2

    .line 306
    move-object/from16 v0, p0

    .line 308
    move/from16 v1, v21

    .line 310
    move-object/from16 v6, v22

    .line 312
    goto :goto_5

    .line 313
    :cond_9
    move/from16 v21, v1

    .line 315
    move-object/from16 v22, v6

    .line 317
    const/4 v0, 0x1

    .line 318
    const/4 v6, 0x0

    .line 319
    if-ne v5, v0, :cond_b

    .line 321
    :goto_9
    const/4 v2, -0x1

    .line 322
    move v5, v0

    .line 323
    move/from16 v1, v21

    .line 325
    move-object/from16 v6, v22

    .line 327
    move-object/from16 v0, p0

    .line 329
    goto :goto_4

    .line 330
    :cond_a
    move/from16 v21, v1

    .line 332
    move v0, v5

    .line 333
    move-object/from16 v22, v6

    .line 335
    const/4 v6, 0x0

    .line 336
    :cond_b
    invoke-static/range {v17 .. v17}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 339
    move-result-object v4

    .line 340
    goto :goto_9

    .line 341
    :cond_c
    move/from16 v21, v1

    .line 343
    move v0, v5

    .line 344
    move-object/from16 v22, v6

    .line 346
    const/4 v6, 0x0

    .line 347
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->yb()I

    .line 350
    move-result v1

    .line 351
    and-int/lit16 v1, v1, 0x400

    .line 353
    if-eqz v1, :cond_e

    .line 355
    invoke-virtual {v3}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 358
    move-result-object v3

    .line 359
    const/4 v2, -0x1

    .line 360
    move v5, v0

    .line 361
    move/from16 v1, v21

    .line 363
    move-object/from16 v6, v22

    .line 365
    move-object/from16 v0, p0

    .line 367
    goto/16 :goto_3

    .line 369
    :cond_d
    move/from16 v21, v1

    .line 371
    move-object/from16 v22, v6

    .line 373
    const/4 v6, 0x0

    .line 374
    :cond_e
    move-object/from16 v4, p5

    .line 376
    :goto_a
    move-object v1, v4

    .line 377
    check-cast v1, Landroidx/compose/ui/focus/z0;

    .line 379
    if-eqz v1, :cond_12

    .line 381
    move-object/from16 v0, p0

    .line 383
    move/from16 v2, p1

    .line 385
    move/from16 v4, p3

    .line 387
    move/from16 v5, p4

    .line 389
    move v3, v10

    .line 390
    const/16 v17, -0x1

    .line 392
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/spatial/j;->l(Landroidx/compose/ui/node/j;IIII)Z

    .line 395
    move-result v10

    .line 396
    if-eqz v10, :cond_13

    .line 398
    invoke-virtual {v15}, Landroidx/compose/ui/node/l0;->d0()I

    .line 401
    move-result v0

    .line 402
    move-object/from16 v16, v1

    .line 404
    move v1, v0

    .line 405
    goto :goto_d

    .line 406
    :cond_f
    move/from16 v21, v1

    .line 408
    move/from16 v17, v2

    .line 410
    move-object/from16 v22, v6

    .line 412
    const/4 v6, 0x0

    .line 413
    goto :goto_c

    .line 414
    :cond_10
    move/from16 v21, v1

    .line 416
    move-object/from16 v22, v6

    .line 418
    const/4 v6, 0x0

    .line 419
    goto :goto_b

    .line 420
    :cond_11
    move/from16 v21, v1

    .line 422
    move-object/from16 v22, v6

    .line 424
    const/4 v6, 0x0

    .line 425
    :cond_12
    :goto_b
    const/16 v17, -0x1

    .line 427
    :cond_13
    :goto_c
    move/from16 v1, v21

    .line 429
    :goto_d
    add-int/lit8 v3, v18, 0x3

    .line 431
    move-object/from16 v0, p0

    .line 433
    move/from16 v2, p1

    .line 435
    move/from16 v10, p2

    .line 437
    move/from16 v4, p3

    .line 439
    move/from16 v5, p4

    .line 441
    move-object/from16 v6, v22

    .line 443
    goto/16 :goto_1

    .line 445
    :cond_14
    return-object v16
.end method

.method public final e(Landroidx/compose/ui/node/l0;)J
    .locals 7
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/spatial/e;->p(I)J

    .line 10
    move-result-wide v0

    .line 11
    const-wide v2, 0x7fffffffffffffffL

    .line 16
    cmp-long p1, v0, v2

    .line 18
    if-nez p1, :cond_0

    .line 20
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 28
    move-result-wide v0

    .line 29
    return-wide v0

    .line 30
    :cond_0
    const/16 p1, 0x20

    .line 32
    shr-long v2, v0, p1

    .line 34
    long-to-int v2, v2

    .line 35
    long-to-int v0, v0

    .line 36
    int-to-long v1, v2

    .line 37
    shl-long/2addr v1, p1

    .line 38
    int-to-long v3, v0

    .line 39
    const-wide v5, 0xffffffffL

    .line 44
    and-long/2addr v3, v5

    .line 45
    or-long v0, v1, v3

    .line 47
    return-wide v0
.end method

.method public final f()Landroidx/compose/ui/spatial/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/spatial/m;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 3
    return-object v0
.end method

.method public final l(Landroidx/compose/ui/node/j;IIII)Z
    .locals 8
    .param p1    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/16 v0, 0x400

    .line 3
    invoke-static {p1, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v2

    .line 7
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 25
    move-result-object v1

    .line 26
    const-wide/16 v3, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x6

    .line 30
    const/4 v7, 0x0

    .line 31
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/j0;->F0(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 34
    move-result-wide v0

    .line 35
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/node/m1;->j0(J)J

    .line 42
    move-result-wide v0

    .line 43
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->b()J

    .line 46
    move-result-wide v2

    .line 47
    const/16 p1, 0x20

    .line 49
    shr-long v4, v0, p1

    .line 51
    long-to-int v4, v4

    .line 52
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    move-result v4

    .line 56
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 59
    move-result v4

    .line 60
    shr-long v5, v2, p1

    .line 62
    long-to-int p1, v5

    .line 63
    add-int/2addr p1, v4

    .line 64
    const-wide v5, 0xffffffffL

    .line 69
    and-long/2addr v0, v5

    .line 70
    long-to-int v0, v0

    .line 71
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 74
    move-result v0

    .line 75
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 78
    move-result v0

    .line 79
    and-long v1, v2, v5

    .line 81
    long-to-int v1, v1

    .line 82
    add-int/2addr v1, v0

    .line 83
    if-ge p2, p1, :cond_1

    .line 85
    if-le p4, v4, :cond_1

    .line 87
    if-ge p3, v1, :cond_1

    .line 89
    if-le p5, v0, :cond_1

    .line 91
    :goto_0
    const/4 p1, 0x1

    .line 92
    return p1

    .line 93
    :cond_1
    const/4 p1, 0x0

    .line 94
    return p1
.end method

.method public final m()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 4
    return-void
.end method

.method public final n(Landroidx/compose/ui/node/l0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->P()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iput-boolean v1, p0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {v0, p1}, Landroidx/compose/ui/spatial/e;->u(I)V

    .line 19
    :cond_0
    invoke-virtual {p0, v1}, Landroidx/compose/ui/spatial/j;->z(Z)V

    .line 22
    return-void
.end method

.method public final o(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z
    .locals 3
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->d0()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->d0()I

    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    const/4 v1, 0x0

    .line 11
    if-gtz v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    move v2, v1

    .line 15
    :goto_0
    if-ge v2, v0, :cond_2

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    if-ne p1, p2, :cond_3

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_3
    return v1
.end method

.method public final p(II)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->a:Landroidx/collection/q0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/ui/node/l0;

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/spatial/j;->a:Landroidx/collection/q0;

    .line 15
    invoke-virtual {v1, p2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/compose/ui/node/l0;

    .line 21
    if-nez p2, :cond_1

    .line 23
    return v0

    .line 24
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->d0()I

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_c

    .line 30
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->d0()I

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_2

    .line 36
    goto/16 :goto_1

    .line 38
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->d0()I

    .line 41
    move-result v1

    .line 42
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->d0()I

    .line 45
    move-result v2

    .line 46
    if-le v1, v2, :cond_3

    .line 48
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 51
    move-result-object p1

    .line 52
    if-nez p1, :cond_2

    .line 54
    return v0

    .line 55
    :cond_3
    if-ne p1, p2, :cond_4

    .line 57
    return v0

    .line 58
    :cond_4
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->d0()I

    .line 61
    move-result v1

    .line 62
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->d0()I

    .line 65
    move-result v2

    .line 66
    if-le v1, v2, :cond_5

    .line 68
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 71
    move-result-object p2

    .line 72
    if-nez p2, :cond_4

    .line 74
    return v0

    .line 75
    :cond_5
    if-ne p1, p2, :cond_6

    .line 77
    return v0

    .line 78
    :cond_6
    move-object v1, p2

    .line 79
    move-object v2, v1

    .line 80
    move-object p2, p1

    .line 81
    :goto_0
    if-eq p1, v1, :cond_9

    .line 83
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 86
    move-result-object p2

    .line 87
    if-nez p2, :cond_7

    .line 89
    return v0

    .line 90
    :cond_7
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 93
    move-result-object v2

    .line 94
    if-nez v2, :cond_8

    .line 96
    return v0

    .line 97
    :cond_8
    move-object v3, p2

    .line 98
    move-object p2, p1

    .line 99
    move-object p1, v3

    .line 100
    move-object v3, v2

    .line 101
    move-object v2, v1

    .line 102
    move-object v1, v3

    .line 103
    goto :goto_0

    .line 104
    :cond_9
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->H3()F

    .line 111
    move-result p1

    .line 112
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v1}, Landroidx/compose/ui/node/b1;->H3()F

    .line 119
    move-result v1

    .line 120
    cmpg-float p1, p1, v1

    .line 122
    const/4 v1, 0x1

    .line 123
    if-nez p1, :cond_b

    .line 125
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->M0()I

    .line 128
    move-result p1

    .line 129
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->M0()I

    .line 132
    move-result p2

    .line 133
    if-ge p1, p2, :cond_a

    .line 135
    return v1

    .line 136
    :cond_a
    return v0

    .line 137
    :cond_b
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->H3()F

    .line 144
    move-result p1

    .line 145
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p2}, Landroidx/compose/ui/node/b1;->H3()F

    .line 152
    move-result p2

    .line 153
    cmpg-float p1, p1, p2

    .line 155
    if-gez p1, :cond_c

    .line 157
    return v1

    .line 158
    :cond_c
    :goto_1
    return v0
.end method

.method public final r(Landroidx/compose/ui/node/l0;)V
    .locals 29
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_9

    .line 11
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->N0()Z

    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    goto/16 :goto_2

    .line 19
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_2

    .line 26
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->h0()Z

    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_2

    .line 32
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->J0()Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 38
    invoke-virtual {v2, v3}, Landroidx/compose/ui/node/l0;->r2(Z)V

    .line 41
    invoke-direct {v0, v2}, Landroidx/compose/ui/spatial/j;->q(Landroidx/compose/ui/node/l0;)J

    .line 44
    move-result-wide v4

    .line 45
    invoke-virtual {v2, v4, v5}, Landroidx/compose/ui/node/l0;->q2(J)V

    .line 48
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->I0()J

    .line 51
    move-result-wide v4

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    if-nez v2, :cond_3

    .line 55
    sget-object v4, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 57
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 63
    move-result-wide v4

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    sget-object v4, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 67
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 73
    move-result-wide v4

    .line 74
    :goto_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 77
    move-result-object v6

    .line 78
    invoke-static {v4, v5}, Landroidx/compose/ui/spatial/k;->b(J)Z

    .line 81
    move-result v7

    .line 82
    const/4 v8, 0x1

    .line 83
    if-eqz v7, :cond_8

    .line 85
    invoke-direct {v0, v6}, Landroidx/compose/ui/spatial/j;->i(Landroidx/compose/ui/node/m1;)Z

    .line 88
    move-result v7

    .line 89
    if-nez v7, :cond_8

    .line 91
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->h0()Z

    .line 94
    move-result v7

    .line 95
    if-nez v7, :cond_7

    .line 97
    invoke-virtual {v6}, Landroidx/compose/ui/node/m1;->L2()J

    .line 100
    move-result-wide v6

    .line 101
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 104
    move-result-wide v4

    .line 105
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->v0()Landroidx/compose/ui/node/b1;

    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v6}, Landroidx/compose/ui/node/b1;->Z()I

    .line 112
    move-result v14

    .line 113
    invoke-virtual {v6}, Landroidx/compose/ui/node/b1;->t0()I

    .line 116
    move-result v15

    .line 117
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 120
    move-result v17

    .line 121
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->P()Z

    .line 124
    move-result v6

    .line 125
    const-wide v9, 0xffffffffL

    .line 130
    const/16 v7, 0x20

    .line 132
    if-eqz v6, :cond_5

    .line 134
    if-eqz v2, :cond_4

    .line 136
    move-wide v10, v9

    .line 137
    iget-object v9, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 139
    move-wide v12, v10

    .line 140
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->Z()I

    .line 143
    move-result v11

    .line 144
    shr-long v6, v4, v7

    .line 146
    long-to-int v2, v6

    .line 147
    and-long/2addr v4, v12

    .line 148
    long-to-int v13, v4

    .line 149
    move v12, v2

    .line 150
    move/from16 v10, v17

    .line 152
    invoke-virtual/range {v9 .. v15}, Landroidx/compose/ui/spatial/e;->x(IIIIII)V

    .line 155
    goto/16 :goto_1

    .line 157
    :cond_4
    move-wide v12, v9

    .line 158
    iget-object v2, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 160
    shr-long v6, v4, v7

    .line 162
    long-to-int v6, v6

    .line 163
    and-long/2addr v4, v12

    .line 164
    long-to-int v4, v4

    .line 165
    add-int v20, v6, v14

    .line 167
    add-int v21, v4, v15

    .line 169
    move-object/from16 v16, v2

    .line 171
    move/from16 v19, v4

    .line 173
    move/from16 v18, v6

    .line 175
    invoke-virtual/range {v16 .. v21}, Landroidx/compose/ui/spatial/e;->w(IIIII)V

    .line 178
    goto :goto_1

    .line 179
    :cond_5
    move-wide v12, v9

    .line 180
    move/from16 v10, v17

    .line 182
    invoke-virtual {v1, v8}, Landroidx/compose/ui/node/l0;->e2(Z)V

    .line 185
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 188
    move-result-object v6

    .line 189
    const/16 v9, 0x400

    .line 191
    invoke-virtual {v6, v9}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 194
    move-result v16

    .line 195
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 198
    move-result-object v6

    .line 199
    const/16 v9, 0x10

    .line 201
    invoke-virtual {v6, v9}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 204
    move-result v17

    .line 205
    iget-object v6, v0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 207
    invoke-virtual {v6}, Landroidx/compose/ui/spatial/m;->m()Landroidx/collection/a2;

    .line 210
    move-result-object v6

    .line 211
    invoke-virtual {v6, v10}, Landroidx/collection/q0;->e(I)Z

    .line 214
    move-result v18

    .line 215
    if-eqz v2, :cond_6

    .line 217
    iget-object v9, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 219
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->Z()I

    .line 222
    move-result v11

    .line 223
    shr-long v6, v4, v7

    .line 225
    long-to-int v2, v6

    .line 226
    and-long/2addr v4, v12

    .line 227
    long-to-int v13, v4

    .line 228
    move v12, v2

    .line 229
    invoke-virtual/range {v9 .. v18}, Landroidx/compose/ui/spatial/e;->t(IIIIIIZZZ)V

    .line 232
    goto :goto_1

    .line 233
    :cond_6
    move/from16 v24, v17

    .line 235
    move/from16 v17, v10

    .line 237
    iget-object v2, v0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 239
    shr-long v6, v4, v7

    .line 241
    long-to-int v6, v6

    .line 242
    and-long/2addr v4, v12

    .line 243
    long-to-int v4, v4

    .line 244
    add-int v20, v6, v14

    .line 246
    add-int v21, v4, v15

    .line 248
    const/16 v22, 0x0

    .line 250
    const/16 v26, 0x0

    .line 252
    const/16 v27, 0x220

    .line 254
    const/16 v28, 0x0

    .line 256
    move/from16 v19, v4

    .line 258
    move/from16 v23, v16

    .line 260
    move/from16 v25, v18

    .line 262
    move-object/from16 v16, v2

    .line 264
    move/from16 v18, v6

    .line 266
    invoke-static/range {v16 .. v28}, Landroidx/compose/ui/spatial/e;->s(Landroidx/compose/ui/spatial/e;IIIIIIZZZIILjava/lang/Object;)V

    .line 269
    goto :goto_1

    .line 270
    :cond_7
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/spatial/j;->k(Landroidx/compose/ui/node/l0;)V

    .line 273
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/spatial/j;->x(Landroidx/compose/ui/node/l0;)V

    .line 276
    goto :goto_1

    .line 277
    :cond_8
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/spatial/j;->k(Landroidx/compose/ui/node/l0;)V

    .line 280
    :goto_1
    invoke-virtual {v1, v3}, Landroidx/compose/ui/node/l0;->s2(Z)V

    .line 283
    iput-boolean v8, v0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 285
    invoke-virtual {v0, v8}, Landroidx/compose/ui/spatial/j;->z(Z)V

    .line 288
    :cond_9
    :goto_2
    return-void
.end method

.method public final s(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->e:Landroidx/collection/n2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 6
    return-object p1
.end method

.method public final t(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;
    .locals 8
    .param p6    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJJ",
            "Landroidx/compose/ui/node/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/node/j$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    move-object v6, p6

    .line 7
    move-object v7, p7

    .line 8
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/spatial/m;->v(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final u(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;
    .locals 8
    .param p6    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJJ",
            "Landroidx/compose/ui/node/j;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/spatial/l;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/node/j$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 3
    move v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    move-object v6, p6

    .line 7
    move-object v7, p7

    .line 8
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/spatial/m;->w(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {v6}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 15
    move-result-object p2

    .line 16
    invoke-static {p2}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->P()Z

    .line 23
    move-result p2

    .line 24
    const/4 p3, 0x1

    .line 25
    if-eqz p2, :cond_0

    .line 27
    iget-object p2, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 29
    invoke-virtual {p2, v1, p3}, Landroidx/compose/ui/spatial/e;->D(IZ)Z

    .line 32
    :cond_0
    iput-boolean p3, p0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 34
    invoke-virtual {p0, p3}, Landroidx/compose/ui/spatial/j;->z(Z)V

    .line 37
    return-object p1
.end method

.method public final v(Landroidx/compose/ui/node/l0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->P()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->c:Landroidx/compose/ui/spatial/e;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Landroidx/compose/ui/spatial/e;->z(I)Z

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Landroidx/compose/ui/node/l0;->e2(Z)V

    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p1, v0}, Landroidx/compose/ui/node/l0;->s2(Z)V

    .line 24
    iput-boolean v0, p0, Landroidx/compose/ui/spatial/j;->f:Z

    .line 26
    iput-boolean v0, p0, Landroidx/compose/ui/spatial/j;->h:Z

    .line 28
    :cond_0
    return-void
.end method

.method public final w()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->i:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/spatial/j;->b:Landroidx/compose/ui/spatial/c;

    .line 7
    invoke-interface {v1, v0}, Landroidx/compose/ui/spatial/c;->n(Ljava/lang/Object;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/spatial/j;->i:Ljava/lang/Object;

    .line 13
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 3
    sget-object v1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    move-object v3, v1

    .line 9
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 19
    move-result-wide v3

    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/ui/spatial/m;->H(JJ[FII)Z

    .line 26
    move-result v0

    .line 27
    iput-boolean v0, p0, Landroidx/compose/ui/spatial/j;->g:Z

    .line 29
    return-void
.end method

.method public final z(Z)V
    .locals 6

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object p1, p0, Landroidx/compose/ui/spatial/j;->i:Ljava/lang/Object;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 11
    :goto_1
    iget-object v0, p0, Landroidx/compose/ui/spatial/j;->d:Landroidx/compose/ui/spatial/m;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/spatial/m;->l()J

    .line 16
    move-result-wide v0

    .line 17
    const-wide/16 v2, 0x0

    .line 19
    cmp-long v2, v0, v2

    .line 21
    if-gez v2, :cond_2

    .line 23
    if-eqz p1, :cond_2

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    iget-wide v2, p0, Landroidx/compose/ui/spatial/j;->j:J

    .line 28
    cmp-long v2, v2, v0

    .line 30
    if-nez v2, :cond_3

    .line 32
    if-eqz p1, :cond_3

    .line 34
    :goto_2
    return-void

    .line 35
    :cond_3
    iget-object p1, p0, Landroidx/compose/ui/spatial/j;->i:Ljava/lang/Object;

    .line 37
    if-eqz p1, :cond_4

    .line 39
    iget-object v2, p0, Landroidx/compose/ui/spatial/j;->b:Landroidx/compose/ui/spatial/c;

    .line 41
    invoke-interface {v2, p1}, Landroidx/compose/ui/spatial/c;->n(Ljava/lang/Object;)V

    .line 44
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    move-result-wide v2

    .line 48
    const/16 p1, 0x10

    .line 50
    int-to-long v4, p1

    .line 51
    add-long/2addr v4, v2

    .line 52
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 55
    move-result-wide v0

    .line 56
    iput-wide v0, p0, Landroidx/compose/ui/spatial/j;->j:J

    .line 58
    sub-long/2addr v0, v2

    .line 59
    iget-object p1, p0, Landroidx/compose/ui/spatial/j;->b:Landroidx/compose/ui/spatial/c;

    .line 61
    iget-object v2, p0, Landroidx/compose/ui/spatial/j;->k:Lkotlin/jvm/functions/Function0;

    .line 63
    invoke-interface {p1, v0, v1, v2}, Landroidx/compose/ui/spatial/c;->N0(JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;

    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Landroidx/compose/ui/spatial/j;->i:Ljava/lang/Object;

    .line 69
    return-void
.end method
