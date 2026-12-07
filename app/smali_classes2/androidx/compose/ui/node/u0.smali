.class public abstract Landroidx/compose/ui/node/u0;
.super Landroidx/compose/ui/layout/t2;
.source "LookaheadDelegate.kt"

# interfaces
.implements Landroidx/compose/ui/node/c1;
.implements Landroidx/compose/ui/node/h1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/node/u0$b;,
        Landroidx/compose/ui/node/u0$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 8 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 10 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,686:1\n1#2:687\n1#2:766\n372#3,3:688\n329#3,6:691\n339#3,3:698\n342#3,2:702\n345#3,6:733\n375#3:739\n329#3,6:741\n339#3,3:748\n342#3,2:752\n345#3,6:758\n372#3,3:774\n329#3,6:777\n339#3,3:784\n342#3,9:788\n375#3:797\n372#3,3:798\n329#3,6:801\n339#3,3:808\n342#3,9:812\n375#3:821\n372#3,3:824\n329#3,6:827\n339#3,3:834\n342#3,9:838\n375#3:847\n1399#4:697\n1270#4:701\n1399#4:747\n1270#4:751\n1399#4:783\n1270#4:787\n1399#4:807\n1270#4:811\n1399#4:833\n1270#4:837\n1399#4:858\n1270#4:862\n809#5,2:704\n812#5,4:722\n816#5:732\n200#6,16:706\n217#6,6:726\n231#6,3:848\n200#6,7:851\n211#6,3:859\n214#6,9:863\n234#6:872\n842#7:740\n844#7,4:754\n848#7:764\n683#7:765\n394#8:767\n395#8,2:770\n398#8:773\n57#9,2:768\n60#9:772\n138#10,2:822\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n*L\n177#1:766\n170#1:688,3\n170#1:691,6\n170#1:698,3\n170#1:702,2\n170#1:733,6\n170#1:739\n171#1:741,6\n171#1:748,3\n171#1:752,2\n171#1:758,6\n245#1:774,3\n245#1:777,6\n245#1:784,3\n245#1:788,9\n245#1:797\n271#1:798,3\n271#1:801,6\n271#1:808,3\n271#1:812,9\n271#1:821\n304#1:824,3\n304#1:827,6\n304#1:834,3\n304#1:838,9\n304#1:847\n170#1:697\n170#1:701\n171#1:747\n171#1:751\n245#1:783\n245#1:787\n271#1:807\n271#1:811\n304#1:833\n304#1:837\n314#1:858\n314#1:862\n170#1:704,2\n170#1:722,4\n170#1:732\n170#1:706,16\n170#1:726,6\n314#1:848,3\n314#1:851,7\n314#1:859,3\n314#1:863,9\n314#1:872\n171#1:740\n171#1:754,4\n171#1:764\n177#1:765\n215#1:767\n215#1:770,2\n215#1:773\n215#1:768,2\n215#1:772\n285#1:822,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008!\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u008b\u0001\u008c\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010 \u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u001e0\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0018\u0010(\u001a\u00020\'2\u0006\u0010&\u001a\u00020%H\u0086\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\'2\u0006\u0010&\u001a\u00020%H&\u00a2\u0006\u0004\u0008*\u0010)J\u000f\u0010+\u001a\u00020\nH \u00a2\u0006\u0004\u0008+\u0010\u0005J\u0013\u0010-\u001a\u00020\n*\u00020,H\u0004\u00a2\u0006\u0004\u0008-\u0010.J\u001d\u00101\u001a\u00020/2\u0006\u0010\t\u001a\u00020\u00082\u0006\u00100\u001a\u00020/\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u00083\u00104Jg\u0010@\u001a\u00020?2\u0006\u00105\u001a\u00020\'2\u0006\u00106\u001a\u00020\'2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\'072\u0019\u0010<\u001a\u0015\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n\u0018\u000109\u00a2\u0006\u0002\u0008;2\u0017\u0010>\u001a\u0013\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n09\u00a2\u0006\u0002\u0008;H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u0019\u0010C\u001a\u00020\n2\u0008\u0010B\u001a\u0004\u0018\u00010?H\u0000\u00a2\u0006\u0004\u0008C\u0010DJ\u001d\u0010F\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010E\u001a\u00020/\u00a2\u0006\u0004\u0008F\u0010GJ\u001d\u0010H\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010E\u001a\u00020/\u00a2\u0006\u0004\u0008H\u0010GR\u001c\u0010L\u001a\u0008\u0018\u00010IR\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR)\u0010O\u001a\u0015\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n\u0018\u000109\u00a2\u0006\u0002\u0008;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\"\u0010X\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010$R\"\u0010\\\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008Y\u0010T\u001a\u0004\u0008Z\u0010V\"\u0004\u0008[\u0010$R\"\u0010`\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010T\u001a\u0004\u0008^\u0010V\"\u0004\u0008_\u0010$R\u0017\u0010e\u001a\u00020=8\u0006\u00a2\u0006\u000c\n\u0004\u0008a\u0010b\u001a\u0004\u0008c\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR0\u0010m\u001a\u001c\u0012\u0004\u0012\u00020\u0008\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u001e0\u001d\u0018\u00010j8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0018\u0010p\u001a\u00060IR\u00020\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010oR\u0014\u0010s\u001a\u00020\u00158&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010rR\u0016\u0010v\u001a\u0004\u0018\u00010\u00008&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008t\u0010uR\u0016\u0010x\u001a\u0004\u0018\u00010\u00008&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010uR\u0014\u0010z\u001a\u00020\u00108&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008y\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008{\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020}8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010\u007fR\u0017\u0010\u0083\u0001\u001a\u00020?8 X\u00a0\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018&X\u00a6\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0089\u0001\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u0088\u0001\u0010V\u00a8\u0006\u008d\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/node/u0;",
        "Landroidx/compose/ui/layout/t2;",
        "Landroidx/compose/ui/node/c1;",
        "Landroidx/compose/ui/node/h1;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "Landroidx/compose/ui/layout/d3;",
        "ruler",
        "",
        "P1",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/d3;)V",
        "j2",
        "(Landroidx/compose/ui/layout/d3;)Landroidx/compose/ui/node/u0;",
        "ancestor",
        "",
        "m3",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z",
        "Landroidx/compose/ui/node/e2;",
        "placeableResult",
        "Landroidx/compose/ui/unit/r;",
        "positionOnScreen",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "S1",
        "(Landroidx/compose/ui/node/e2;JJ)V",
        "c2",
        "(Landroidx/compose/ui/node/e2;)V",
        "Landroidx/collection/s2;",
        "Landroidx/compose/ui/node/x2;",
        "layoutNodes",
        "u3",
        "(Landroidx/collection/s2;)V",
        "newMFR",
        "Y",
        "(Z)V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "",
        "L",
        "(Landroidx/compose/ui/layout/a;)I",
        "R1",
        "C3",
        "Landroidx/compose/ui/node/m1;",
        "g3",
        "(Landroidx/compose/ui/node/m1;)V",
        "",
        "defaultValue",
        "k2",
        "(Landroidx/compose/ui/layout/d3;F)F",
        "k3",
        "(Landroidx/compose/ui/layout/d3;)V",
        "width",
        "height",
        "",
        "alignmentLines",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/f3;",
        "Lkotlin/ExtensionFunctionType;",
        "rulers",
        "Landroidx/compose/ui/layout/t2$a;",
        "placementBlock",
        "Landroidx/compose/ui/layout/g1;",
        "Ma",
        "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;",
        "result",
        "g2",
        "(Landroidx/compose/ui/layout/g1;)V",
        "value",
        "w3",
        "(Landroidx/compose/ui/layout/d3;F)V",
        "v3",
        "Landroidx/compose/ui/node/u0$c;",
        "g",
        "Landroidx/compose/ui/node/u0$c;",
        "_rulerScope",
        "h",
        "Lkotlin/jvm/functions/Function1;",
        "rulersLambda",
        "i",
        "Landroidx/compose/ui/node/e2;",
        "cachedRulerPlaceableResult",
        "j",
        "Z",
        "M0",
        "()Z",
        "H3",
        "isPlacedUnderMotionFrameOfReference",
        "k",
        "p3",
        "W3",
        "isShallowPlacing",
        "l",
        "n3",
        "L3",
        "isPlacingForAlignment",
        "m",
        "Landroidx/compose/ui/layout/t2$a;",
        "F2",
        "()Landroidx/compose/ui/layout/t2$a;",
        "placementScope",
        "Landroidx/compose/ui/node/j2;",
        "n",
        "Landroidx/compose/ui/node/j2;",
        "rulerValues",
        "Landroidx/collection/r2;",
        "o",
        "Landroidx/collection/r2;",
        "rulerReaders",
        "b3",
        "()Landroidx/compose/ui/node/u0$c;",
        "rulerScope",
        "L2",
        "()J",
        "position",
        "q2",
        "()Landroidx/compose/ui/node/u0;",
        "child",
        "A2",
        "parent",
        "y2",
        "hasMeasureResult",
        "C5",
        "()Landroidx/compose/ui/node/l0;",
        "Landroidx/compose/ui/layout/j0;",
        "X",
        "()Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "z2",
        "()Landroidx/compose/ui/layout/g1;",
        "measureResult",
        "Landroidx/compose/ui/node/b;",
        "l2",
        "()Landroidx/compose/ui/node/b;",
        "alignmentLinesOwner",
        "M7",
        "isLookingAhead",
        "p",
        "c",
        "b",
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
        "SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 8 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 10 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,686:1\n1#2:687\n1#2:766\n372#3,3:688\n329#3,6:691\n339#3,3:698\n342#3,2:702\n345#3,6:733\n375#3:739\n329#3,6:741\n339#3,3:748\n342#3,2:752\n345#3,6:758\n372#3,3:774\n329#3,6:777\n339#3,3:784\n342#3,9:788\n375#3:797\n372#3,3:798\n329#3,6:801\n339#3,3:808\n342#3,9:812\n375#3:821\n372#3,3:824\n329#3,6:827\n339#3,3:834\n342#3,9:838\n375#3:847\n1399#4:697\n1270#4:701\n1399#4:747\n1270#4:751\n1399#4:783\n1270#4:787\n1399#4:807\n1270#4:811\n1399#4:833\n1270#4:837\n1399#4:858\n1270#4:862\n809#5,2:704\n812#5,4:722\n816#5:732\n200#6,16:706\n217#6,6:726\n231#6,3:848\n200#6,7:851\n211#6,3:859\n214#6,9:863\n234#6:872\n842#7:740\n844#7,4:754\n848#7:764\n683#7:765\n394#8:767\n395#8,2:770\n398#8:773\n57#9,2:768\n60#9:772\n138#10,2:822\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n*L\n177#1:766\n170#1:688,3\n170#1:691,6\n170#1:698,3\n170#1:702,2\n170#1:733,6\n170#1:739\n171#1:741,6\n171#1:748,3\n171#1:752,2\n171#1:758,6\n245#1:774,3\n245#1:777,6\n245#1:784,3\n245#1:788,9\n245#1:797\n271#1:798,3\n271#1:801,6\n271#1:808,3\n271#1:812,9\n271#1:821\n304#1:824,3\n304#1:827,6\n304#1:834,3\n304#1:838,9\n304#1:847\n170#1:697\n170#1:701\n171#1:747\n171#1:751\n245#1:783\n245#1:787\n271#1:807\n271#1:811\n304#1:833\n304#1:837\n314#1:858\n314#1:862\n170#1:704,2\n170#1:722,4\n170#1:732\n170#1:706,16\n170#1:726,6\n314#1:848,3\n314#1:851,7\n314#1:859,3\n314#1:863,9\n314#1:872\n171#1:740\n171#1:754,4\n171#1:764\n177#1:765\n215#1:767\n215#1:770,2\n215#1:773\n215#1:768,2\n215#1:772\n285#1:822,2\n*E\n"
    }
.end annotation


# static fields
.field public static final p:Landroidx/compose/ui/node/u0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final q:I

.field private static final r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/node/e2;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private g:Landroidx/compose/ui/node/u0$c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/node/e2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Z

.field private k:Z

.field private l:Z

.field private final m:Landroidx/compose/ui/layout/t2$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:Landroidx/compose/ui/node/j2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private o:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/layout/d3;",
            "Landroidx/collection/s2<",
            "Landroidx/compose/ui/node/x2<",
            "Landroidx/compose/ui/node/l0;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/u0$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/node/u0;->p:Landroidx/compose/ui/node/u0$b;

    .line 8
    sget-object v0, Landroidx/compose/ui/node/u0$a;->b:Landroidx/compose/ui/node/u0$a;

    .line 10
    sput-object v0, Landroidx/compose/ui/node/u0;->r:Lkotlin/jvm/functions/Function1;

    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/layout/t2;-><init>()V

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/layout/u2;->a(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/layout/t2$a;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/ui/node/u0;->m:Landroidx/compose/ui/layout/t2$a;

    .line 10
    return-void
.end method

.method public static final synthetic L1(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/node/e2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/u0;->c2(Landroidx/compose/ui/node/e2;)V

    .line 4
    return-void
.end method

.method public static final synthetic N1(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/node/u0$c;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/u0;->b3()Landroidx/compose/ui/node/u0$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final P1(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/d3;)V
    .locals 31

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    iget-object v2, v0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 7
    const/4 v7, 0x7

    .line 8
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 13
    const/16 v10, 0x8

    .line 15
    if-eqz v2, :cond_b

    .line 17
    iget-object v13, v2, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 19
    iget-object v2, v2, Landroidx/collection/h3;->a:[J

    .line 21
    array-length v14, v2

    .line 22
    add-int/lit8 v14, v14, -0x2

    .line 24
    if-ltz v14, :cond_b

    .line 26
    const/4 v15, 0x0

    .line 27
    const-wide/16 v16, 0x80

    .line 29
    :goto_0
    aget-wide v3, v2, v15

    .line 31
    const-wide/16 v18, 0xff

    .line 33
    not-long v5, v3

    .line 34
    shl-long/2addr v5, v7

    .line 35
    and-long/2addr v5, v3

    .line 36
    and-long/2addr v5, v8

    .line 37
    cmp-long v5, v5, v8

    .line 39
    if-eqz v5, :cond_a

    .line 41
    sub-int v5, v15, v14

    .line 43
    not-int v5, v5

    .line 44
    ushr-int/lit8 v5, v5, 0x1f

    .line 46
    rsub-int/lit8 v5, v5, 0x8

    .line 48
    const/4 v6, 0x0

    .line 49
    :goto_1
    if-ge v6, v5, :cond_9

    .line 51
    and-long v20, v3, v18

    .line 53
    cmp-long v20, v20, v16

    .line 55
    if-gez v20, :cond_8

    .line 57
    shl-int/lit8 v20, v15, 0x3

    .line 59
    add-int v20, v20, v6

    .line 61
    aget-object v20, v13, v20

    .line 63
    move/from16 v21, v7

    .line 65
    move-object/from16 v7, v20

    .line 67
    check-cast v7, Landroidx/collection/s2;

    .line 69
    move-wide/from16 v22, v8

    .line 71
    iget-object v8, v7, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 73
    iget-object v9, v7, Landroidx/collection/j3;->a:[J

    .line 75
    array-length v12, v9

    .line 76
    add-int/lit8 v12, v12, -0x2

    .line 78
    if-ltz v12, :cond_6

    .line 80
    move/from16 v24, v10

    .line 82
    const/4 v10, 0x0

    .line 83
    :goto_2
    move/from16 v25, v12

    .line 85
    aget-wide v11, v9, v10

    .line 87
    move-object/from16 v26, v2

    .line 89
    move-wide/from16 v27, v3

    .line 91
    not-long v2, v11

    .line 92
    shl-long v2, v2, v21

    .line 94
    and-long/2addr v2, v11

    .line 95
    and-long v2, v2, v22

    .line 97
    cmp-long v2, v2, v22

    .line 99
    if-eqz v2, :cond_5

    .line 101
    sub-int v2, v10, v25

    .line 103
    not-int v2, v2

    .line 104
    ushr-int/lit8 v2, v2, 0x1f

    .line 106
    rsub-int/lit8 v2, v2, 0x8

    .line 108
    const/4 v3, 0x0

    .line 109
    :goto_3
    if-ge v3, v2, :cond_4

    .line 111
    and-long v29, v11, v18

    .line 113
    cmp-long v4, v29, v16

    .line 115
    if-gez v4, :cond_2

    .line 117
    shl-int/lit8 v4, v10, 0x3

    .line 119
    add-int/2addr v4, v3

    .line 120
    aget-object v29, v8, v4

    .line 122
    check-cast v29, Landroidx/compose/ui/node/x2;

    .line 124
    invoke-virtual/range {v29 .. v29}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 127
    move-result-object v29

    .line 128
    check-cast v29, Landroidx/compose/ui/node/l0;

    .line 130
    move/from16 v30, v3

    .line 132
    if-eqz v29, :cond_1

    .line 134
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/node/l0;->z()Z

    .line 137
    move-result v3

    .line 138
    move/from16 v29, v6

    .line 140
    const/4 v6, 0x1

    .line 141
    if-ne v3, v6, :cond_0

    .line 143
    const/4 v6, 0x1

    .line 144
    goto :goto_5

    .line 145
    :cond_0
    :goto_4
    const/4 v6, 0x0

    .line 146
    goto :goto_5

    .line 147
    :cond_1
    move/from16 v29, v6

    .line 149
    goto :goto_4

    .line 150
    :goto_5
    if-nez v6, :cond_3

    .line 152
    invoke-virtual {v7, v4}, Landroidx/collection/s2;->n0(I)V

    .line 155
    goto :goto_6

    .line 156
    :cond_2
    move/from16 v30, v3

    .line 158
    move/from16 v29, v6

    .line 160
    :cond_3
    :goto_6
    shr-long v11, v11, v24

    .line 162
    add-int/lit8 v3, v30, 0x1

    .line 164
    move/from16 v6, v29

    .line 166
    goto :goto_3

    .line 167
    :cond_4
    move/from16 v29, v6

    .line 169
    move/from16 v3, v24

    .line 171
    if-ne v2, v3, :cond_7

    .line 173
    :goto_7
    move/from16 v12, v25

    .line 175
    goto :goto_8

    .line 176
    :cond_5
    move/from16 v29, v6

    .line 178
    goto :goto_7

    .line 179
    :goto_8
    if-eq v10, v12, :cond_7

    .line 181
    add-int/lit8 v10, v10, 0x1

    .line 183
    move-object/from16 v2, v26

    .line 185
    move-wide/from16 v3, v27

    .line 187
    move/from16 v6, v29

    .line 189
    const/16 v24, 0x8

    .line 191
    goto :goto_2

    .line 192
    :cond_6
    move-object/from16 v26, v2

    .line 194
    move-wide/from16 v27, v3

    .line 196
    move/from16 v29, v6

    .line 198
    :cond_7
    const/16 v3, 0x8

    .line 200
    goto :goto_9

    .line 201
    :cond_8
    move-object/from16 v26, v2

    .line 203
    move-wide/from16 v27, v3

    .line 205
    move/from16 v29, v6

    .line 207
    move/from16 v21, v7

    .line 209
    move-wide/from16 v22, v8

    .line 211
    move v3, v10

    .line 212
    :goto_9
    shr-long v6, v27, v3

    .line 214
    add-int/lit8 v2, v29, 0x1

    .line 216
    move v10, v3

    .line 217
    move-wide v3, v6

    .line 218
    move/from16 v7, v21

    .line 220
    move-wide/from16 v8, v22

    .line 222
    move v6, v2

    .line 223
    move-object/from16 v2, v26

    .line 225
    goto/16 :goto_1

    .line 227
    :cond_9
    move-object/from16 v26, v2

    .line 229
    move/from16 v21, v7

    .line 231
    move-wide/from16 v22, v8

    .line 233
    move v3, v10

    .line 234
    if-ne v5, v3, :cond_c

    .line 236
    goto :goto_a

    .line 237
    :cond_a
    move-object/from16 v26, v2

    .line 239
    move/from16 v21, v7

    .line 241
    move-wide/from16 v22, v8

    .line 243
    :goto_a
    if-eq v15, v14, :cond_c

    .line 245
    add-int/lit8 v15, v15, 0x1

    .line 247
    move/from16 v7, v21

    .line 249
    move-wide/from16 v8, v22

    .line 251
    move-object/from16 v2, v26

    .line 253
    const/16 v10, 0x8

    .line 255
    goto/16 :goto_0

    .line 257
    :cond_b
    move/from16 v21, v7

    .line 259
    move-wide/from16 v22, v8

    .line 261
    const-wide/16 v16, 0x80

    .line 263
    const-wide/16 v18, 0xff

    .line 265
    :cond_c
    iget-object v2, v0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 267
    if-eqz v2, :cond_10

    .line 269
    iget-object v3, v2, Landroidx/collection/h3;->a:[J

    .line 271
    array-length v4, v3

    .line 272
    add-int/lit8 v4, v4, -0x2

    .line 274
    if-ltz v4, :cond_10

    .line 276
    const/4 v5, 0x0

    .line 277
    :goto_b
    aget-wide v6, v3, v5

    .line 279
    not-long v8, v6

    .line 280
    shl-long v8, v8, v21

    .line 282
    and-long/2addr v8, v6

    .line 283
    and-long v8, v8, v22

    .line 285
    cmp-long v8, v8, v22

    .line 287
    if-eqz v8, :cond_f

    .line 289
    sub-int v8, v5, v4

    .line 291
    not-int v8, v8

    .line 292
    ushr-int/lit8 v8, v8, 0x1f

    .line 294
    const/16 v24, 0x8

    .line 296
    rsub-int/lit8 v10, v8, 0x8

    .line 298
    const/4 v8, 0x0

    .line 299
    :goto_c
    if-ge v8, v10, :cond_e

    .line 301
    and-long v11, v6, v18

    .line 303
    cmp-long v9, v11, v16

    .line 305
    if-gez v9, :cond_d

    .line 307
    shl-int/lit8 v9, v5, 0x3

    .line 309
    add-int/2addr v9, v8

    .line 310
    iget-object v11, v2, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 312
    aget-object v11, v11, v9

    .line 314
    iget-object v12, v2, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 316
    aget-object v12, v12, v9

    .line 318
    check-cast v12, Landroidx/collection/s2;

    .line 320
    check-cast v11, Landroidx/compose/ui/layout/d3;

    .line 322
    invoke-virtual {v12}, Landroidx/collection/j3;->r()Z

    .line 325
    move-result v11

    .line 326
    if-eqz v11, :cond_d

    .line 328
    invoke-virtual {v2, v9}, Landroidx/collection/r2;->o0(I)Ljava/lang/Object;

    .line 331
    :cond_d
    const/16 v9, 0x8

    .line 333
    shr-long/2addr v6, v9

    .line 334
    add-int/lit8 v8, v8, 0x1

    .line 336
    goto :goto_c

    .line 337
    :cond_e
    const/16 v9, 0x8

    .line 339
    if-ne v10, v9, :cond_10

    .line 341
    goto :goto_d

    .line 342
    :cond_f
    const/16 v9, 0x8

    .line 344
    :goto_d
    if-eq v5, v4, :cond_10

    .line 346
    add-int/lit8 v5, v5, 0x1

    .line 348
    goto :goto_b

    .line 349
    :cond_10
    iget-object v2, v0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 351
    const/4 v3, 0x0

    .line 352
    if-nez v2, :cond_11

    .line 354
    new-instance v2, Landroidx/collection/r2;

    .line 356
    const/4 v4, 0x0

    .line 357
    const/4 v6, 0x1

    .line 358
    invoke-direct {v2, v4, v6, v3}, Landroidx/collection/r2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 361
    iput-object v2, v0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 363
    goto :goto_e

    .line 364
    :cond_11
    const/4 v4, 0x0

    .line 365
    const/4 v6, 0x1

    .line 366
    :goto_e
    invoke-virtual {v2, v1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    move-result-object v5

    .line 370
    if-nez v5, :cond_12

    .line 372
    new-instance v5, Landroidx/collection/s2;

    .line 374
    invoke-direct {v5, v4, v6, v3}, Landroidx/collection/s2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 377
    invoke-virtual {v2, v1, v5}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 380
    :cond_12
    check-cast v5, Landroidx/collection/s2;

    .line 382
    new-instance v1, Landroidx/compose/ui/node/x2;

    .line 384
    move-object/from16 v2, p1

    .line 386
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 389
    invoke-virtual {v5, v1}, Landroidx/collection/s2;->d0(Ljava/lang/Object;)V

    .line 392
    return-void
.end method

.method private final S1(Landroidx/compose/ui/node/e2;JJ)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 5
    if-nez v1, :cond_0

    .line 7
    new-instance v1, Landroidx/compose/ui/node/j2;

    .line 9
    invoke-direct {v1}, Landroidx/compose/ui/node/j2;-><init>()V

    .line 12
    iput-object v1, p0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-interface {v2}, Landroidx/compose/ui/node/z1;->B()Landroidx/compose/ui/node/b2;

    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    sget-object v3, Landroidx/compose/ui/node/u0;->r:Lkotlin/jvm/functions/Function1;

    .line 32
    new-instance v4, Landroidx/compose/ui/node/u0$d;

    .line 34
    move-object v5, p0

    .line 35
    move-object v10, p1

    .line 36
    move-wide v6, p2

    .line 37
    move-wide v8, p4

    .line 38
    invoke-direct/range {v4 .. v10}, Landroidx/compose/ui/node/u0$d;-><init>(Landroidx/compose/ui/node/u0;JJLandroidx/compose/ui/node/e2;)V

    .line 41
    invoke-static {v2}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2, p1, v3, v4}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->M7()Z

    .line 51
    move-result p1

    .line 52
    invoke-virtual {v1, p1, p0, v0}, Landroidx/compose/ui/node/j2;->d(ZLandroidx/compose/ui/node/u0;Landroidx/collection/r2;)V

    .line 55
    return-void
.end method

.method static V1(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/node/e2;JJILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    if-nez p7, :cond_2

    .line 3
    and-int/lit8 p7, p6, 0x2

    .line 5
    if-eqz p7, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 15
    move-result-wide p2

    .line 16
    :cond_0
    move-wide v2, p2

    .line 17
    and-int/lit8 p2, p6, 0x4

    .line 19
    if-eqz p2, :cond_1

    .line 21
    sget-object p2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 29
    move-result-wide p4

    .line 30
    :cond_1
    move-object v0, p0

    .line 31
    move-object v1, p1

    .line 32
    move-wide v4, p4

    .line 33
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/u0;->S1(Landroidx/compose/ui/node/e2;JJ)V

    .line 36
    return-void

    .line 37
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 39
    const-string p1, "Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4"

    .line 41
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p0
.end method

.method private final b3()Landroidx/compose/ui/node/u0$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0;->g:Landroidx/compose/ui/node/u0$c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/u0$c;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/ui/node/u0$c;-><init>(Landroidx/compose/ui/node/u0;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/u0;->g:Landroidx/compose/ui/node/u0$c;

    .line 12
    :cond_0
    return-object v0
.end method

.method private final c2(Landroidx/compose/ui/node/e2;)V
    .locals 14

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/u0;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/e2;->b()Landroidx/compose/ui/layout/g1;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->x()Lkotlin/jvm/functions/Function1;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 16
    if-nez v0, :cond_6

    .line 18
    if-eqz v1, :cond_5

    .line 20
    iget-object p1, v1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 22
    iget-object v0, v1, Landroidx/collection/h3;->a:[J

    .line 24
    array-length v2, v0

    .line 25
    add-int/lit8 v2, v2, -0x2

    .line 27
    if-ltz v2, :cond_4

    .line 29
    const/4 v3, 0x0

    .line 30
    move v4, v3

    .line 31
    :goto_0
    aget-wide v5, v0, v4

    .line 33
    not-long v7, v5

    .line 34
    const/4 v9, 0x7

    .line 35
    shl-long/2addr v7, v9

    .line 36
    and-long/2addr v7, v5

    .line 37
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 42
    and-long/2addr v7, v9

    .line 43
    cmp-long v7, v7, v9

    .line 45
    if-eqz v7, :cond_3

    .line 47
    sub-int v7, v4, v2

    .line 49
    not-int v7, v7

    .line 50
    ushr-int/lit8 v7, v7, 0x1f

    .line 52
    const/16 v8, 0x8

    .line 54
    rsub-int/lit8 v7, v7, 0x8

    .line 56
    move v9, v3

    .line 57
    :goto_1
    if-ge v9, v7, :cond_2

    .line 59
    const-wide/16 v10, 0xff

    .line 61
    and-long/2addr v10, v5

    .line 62
    const-wide/16 v12, 0x80

    .line 64
    cmp-long v10, v10, v12

    .line 66
    if-gez v10, :cond_1

    .line 68
    shl-int/lit8 v10, v4, 0x3

    .line 70
    add-int/2addr v10, v9

    .line 71
    aget-object v10, p1, v10

    .line 73
    check-cast v10, Landroidx/collection/s2;

    .line 75
    invoke-direct {p0, v10}, Landroidx/compose/ui/node/u0;->u3(Landroidx/collection/s2;)V

    .line 78
    :cond_1
    shr-long/2addr v5, v8

    .line 79
    add-int/lit8 v9, v9, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    if-ne v7, v8, :cond_4

    .line 84
    :cond_3
    if-eq v4, v2, :cond_4

    .line 86
    add-int/lit8 v4, v4, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_4
    invoke-virtual {v1}, Landroidx/collection/r2;->K()V

    .line 92
    :cond_5
    :goto_2
    return-void

    .line 93
    :cond_6
    const/4 v11, 0x6

    .line 94
    const/4 v12, 0x0

    .line 95
    const-wide/16 v7, 0x0

    .line 97
    const-wide/16 v9, 0x0

    .line 99
    move-object v5, p0

    .line 100
    move-object v6, p1

    .line 101
    invoke-static/range {v5 .. v12}, Landroidx/compose/ui/node/u0;->V1(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/node/e2;JJILjava/lang/Object;)V

    .line 104
    iput-object v0, v5, Landroidx/compose/ui/node/u0;->h:Lkotlin/jvm/functions/Function1;

    .line 106
    return-void
.end method

.method private final j2(Landroidx/compose/ui/layout/d3;)Landroidx/compose/ui/node/u0;
    .locals 3

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    iget-object v1, v0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 4
    if-eqz v1, :cond_0

    .line 6
    invoke-virtual {v1, p1}, Landroidx/compose/ui/node/j2;->b(Landroidx/compose/ui/layout/d3;)Z

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->A2()Landroidx/compose/ui/node/u0;

    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 20
    :goto_1
    return-object v0

    .line 21
    :cond_1
    move-object v0, v1

    .line 22
    goto :goto_0
.end method

.method private final m3(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z
    .locals 0

    .prologue
    .line 1
    if-ne p1, p2, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_1

    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/node/u0;->m3(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private final u3(Landroidx/collection/s2;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/s2<",
            "Landroidx/compose/ui/node/x2<",
            "Landroidx/compose/ui/node/l0;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 3
    iget-object p1, p1, Landroidx/collection/j3;->a:[J

    .line 5
    array-length v1, p1

    .line 6
    add-int/lit8 v1, v1, -0x2

    .line 8
    if-ltz v1, :cond_4

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    aget-wide v4, p1, v3

    .line 14
    not-long v6, v4

    .line 15
    const/4 v8, 0x7

    .line 16
    shl-long/2addr v6, v8

    .line 17
    and-long/2addr v6, v4

    .line 18
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 23
    and-long/2addr v6, v8

    .line 24
    cmp-long v6, v6, v8

    .line 26
    if-eqz v6, :cond_3

    .line 28
    sub-int v6, v3, v1

    .line 30
    not-int v6, v6

    .line 31
    ushr-int/lit8 v6, v6, 0x1f

    .line 33
    const/16 v7, 0x8

    .line 35
    rsub-int/lit8 v6, v6, 0x8

    .line 37
    move v8, v2

    .line 38
    :goto_1
    if-ge v8, v6, :cond_2

    .line 40
    const-wide/16 v9, 0xff

    .line 42
    and-long/2addr v9, v4

    .line 43
    const-wide/16 v11, 0x80

    .line 45
    cmp-long v9, v9, v11

    .line 47
    if-gez v9, :cond_1

    .line 49
    shl-int/lit8 v9, v3, 0x3

    .line 51
    add-int/2addr v9, v8

    .line 52
    aget-object v9, v0, v9

    .line 54
    check-cast v9, Landroidx/compose/ui/node/x2;

    .line 56
    invoke-virtual {v9}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 59
    move-result-object v9

    .line 60
    check-cast v9, Landroidx/compose/ui/node/l0;

    .line 62
    if-eqz v9, :cond_1

    .line 64
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->M7()Z

    .line 67
    move-result v10

    .line 68
    if-eqz v10, :cond_0

    .line 70
    invoke-virtual {v9, v2}, Landroidx/compose/ui/node/l0;->S1(Z)V

    .line 73
    goto :goto_2

    .line 74
    :cond_0
    invoke-virtual {v9, v2}, Landroidx/compose/ui/node/l0;->W1(Z)V

    .line 77
    :cond_1
    :goto_2
    shr-long/2addr v4, v7

    .line 78
    add-int/lit8 v8, v8, 0x1

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    if-ne v6, v7, :cond_4

    .line 83
    :cond_3
    if-eq v3, v1, :cond_4

    .line 85
    add-int/lit8 v3, v3, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_4
    return-void
.end method


# virtual methods
.method public abstract A2()Landroidx/compose/ui/node/u0;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract C3()V
.end method

.method public abstract C5()Landroidx/compose/ui/node/l0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final F2()Landroidx/compose/ui/layout/t2$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0;->m:Landroidx/compose/ui/layout/t2$a;

    .line 3
    return-object v0
.end method

.method public H3(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/u0;->j:Z

    .line 3
    return-void
.end method

.method public final L(Landroidx/compose/ui/layout/a;)I
    .locals 5
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->y2()Z

    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/u0;->R1(Landroidx/compose/ui/layout/a;)I

    .line 13
    move-result v0

    .line 14
    if-ne v0, v1, :cond_1

    .line 16
    :goto_0
    return v1

    .line 17
    :cond_1
    instance-of p1, p1, Landroidx/compose/ui/layout/t3;

    .line 19
    if-eqz p1, :cond_2

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->q1()J

    .line 24
    move-result-wide v1

    .line 25
    const/16 p1, 0x20

    .line 27
    shr-long/2addr v1, p1

    .line 28
    :goto_1
    long-to-int p1, v1

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->q1()J

    .line 33
    move-result-wide v1

    .line 34
    const-wide v3, 0xffffffffL

    .line 39
    and-long/2addr v1, v3

    .line 40
    goto :goto_1

    .line 41
    :goto_2
    add-int/2addr v0, p1

    .line 42
    return v0
.end method

.method public abstract L2()J
.end method

.method public final L3(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/u0;->l:Z

    .line 3
    return-void
.end method

.method public M0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/u0;->j:Z

    .line 3
    return v0
.end method

.method public M7()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Ma(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;
    .locals 8
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/t2$a;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/high16 v0, -0x1000000

    .line 3
    and-int v1, p1, v0

    .line 5
    if-nez v1, :cond_0

    .line 7
    and-int/2addr v0, p2

    .line 8
    if-nez v0, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    const-string v1, "Size("

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, " x "

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ") is out of range. Each dimension must be between 0 and 16777215."

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 45
    :cond_1
    new-instance v1, Landroidx/compose/ui/node/u0$e;

    .line 47
    move-object v7, p0

    .line 48
    move v2, p1

    .line 49
    move v3, p2

    .line 50
    move-object v4, p3

    .line 51
    move-object v5, p4

    .line 52
    move-object v6, p5

    .line 53
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/node/u0$e;-><init>(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/node/u0;)V

    .line 56
    return-object v1
.end method

.method public abstract R1(Landroidx/compose/ui/layout/a;)I
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public final W3(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/node/u0;->k:Z

    .line 3
    return-void
.end method

.method public abstract X()Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public Y(Z)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->A2()Landroidx/compose/ui/node/u0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 17
    move-result-object v2

    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/u0;->H3(Z)V

    .line 27
    return-void

    .line 28
    :cond_1
    if-eqz v0, :cond_2

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 33
    move-result-object v2

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move-object v2, v1

    .line 36
    :goto_1
    sget-object v3, Landroidx/compose/ui/node/l0$e;->LayingOut:Landroidx/compose/ui/node/l0$e;

    .line 38
    if-eq v2, v3, :cond_5

    .line 40
    if-eqz v0, :cond_3

    .line 42
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->p0()Landroidx/compose/ui/node/l0$e;

    .line 45
    move-result-object v1

    .line 46
    :cond_3
    sget-object v0, Landroidx/compose/ui/node/l0$e;->LookaheadLayingOut:Landroidx/compose/ui/node/l0$e;

    .line 48
    if-ne v1, v0, :cond_4

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    return-void

    .line 52
    :cond_5
    :goto_2
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/u0;->H3(Z)V

    .line 55
    return-void
.end method

.method public final g2(Landroidx/compose/ui/layout/g1;)V
    .locals 23
    .param p1    # Landroidx/compose/ui/layout/g1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v6, p1

    .line 5
    iget-object v1, v0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 7
    const/4 v7, 0x7

    .line 8
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 13
    const/16 v10, 0x8

    .line 15
    const/4 v11, 0x0

    .line 16
    if-eqz v6, :cond_b

    .line 18
    iget-boolean v12, v0, Landroidx/compose/ui/node/u0;->l:Z

    .line 20
    if-eqz v12, :cond_0

    .line 22
    goto/16 :goto_8

    .line 24
    :cond_0
    invoke-interface {v6}, Landroidx/compose/ui/layout/g1;->x()Lkotlin/jvm/functions/Function1;

    .line 27
    move-result-object v12

    .line 28
    if-nez v12, :cond_5

    .line 30
    if-eqz v1, :cond_11

    .line 32
    iget-object v6, v1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 34
    iget-object v12, v1, Landroidx/collection/h3;->a:[J

    .line 36
    array-length v13, v12

    .line 37
    add-int/lit8 v13, v13, -0x2

    .line 39
    if-ltz v13, :cond_4

    .line 41
    move v14, v11

    .line 42
    const-wide/16 v15, 0x80

    .line 44
    :goto_0
    aget-wide v2, v12, v14

    .line 46
    const-wide/16 v17, 0xff

    .line 48
    not-long v4, v2

    .line 49
    shl-long/2addr v4, v7

    .line 50
    and-long/2addr v4, v2

    .line 51
    and-long/2addr v4, v8

    .line 52
    cmp-long v4, v4, v8

    .line 54
    if-eqz v4, :cond_3

    .line 56
    sub-int v4, v14, v13

    .line 58
    not-int v4, v4

    .line 59
    ushr-int/lit8 v4, v4, 0x1f

    .line 61
    rsub-int/lit8 v4, v4, 0x8

    .line 63
    move v5, v11

    .line 64
    :goto_1
    if-ge v5, v4, :cond_2

    .line 66
    and-long v19, v2, v17

    .line 68
    cmp-long v19, v19, v15

    .line 70
    if-gez v19, :cond_1

    .line 72
    shl-int/lit8 v19, v14, 0x3

    .line 74
    add-int v19, v19, v5

    .line 76
    aget-object v19, v6, v19

    .line 78
    move/from16 v20, v7

    .line 80
    move-object/from16 v7, v19

    .line 82
    check-cast v7, Landroidx/collection/s2;

    .line 84
    invoke-direct {v0, v7}, Landroidx/compose/ui/node/u0;->u3(Landroidx/collection/s2;)V

    .line 87
    goto :goto_2

    .line 88
    :cond_1
    move/from16 v20, v7

    .line 90
    :goto_2
    shr-long/2addr v2, v10

    .line 91
    add-int/lit8 v5, v5, 0x1

    .line 93
    move/from16 v7, v20

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move/from16 v20, v7

    .line 98
    if-ne v4, v10, :cond_4

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    move/from16 v20, v7

    .line 103
    :goto_3
    if-eq v14, v13, :cond_4

    .line 105
    add-int/lit8 v14, v14, 0x1

    .line 107
    move/from16 v7, v20

    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {v1}, Landroidx/collection/r2;->K()V

    .line 113
    return-void

    .line 114
    :cond_5
    iget-object v1, v0, Landroidx/compose/ui/node/u0;->h:Lkotlin/jvm/functions/Function1;

    .line 116
    const/4 v2, 0x1

    .line 117
    if-eq v1, v12, :cond_6

    .line 119
    move v1, v2

    .line 120
    goto :goto_4

    .line 121
    :cond_6
    move v1, v11

    .line 122
    :goto_4
    sget-object v3, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 124
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    invoke-static {}, Landroidx/compose/ui/unit/r;->a()J

    .line 130
    move-result-wide v3

    .line 131
    sget-object v5, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 133
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 139
    move-result-wide v7

    .line 140
    if-nez v1, :cond_9

    .line 142
    invoke-direct {v0}, Landroidx/compose/ui/node/u0;->b3()Landroidx/compose/ui/node/u0$c;

    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v5}, Landroidx/compose/ui/node/u0$c;->i()Z

    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_9

    .line 152
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->X()Landroidx/compose/ui/layout/j0;

    .line 155
    move-result-object v1

    .line 156
    invoke-static {v1}, Landroidx/compose/ui/layout/k0;->j(Landroidx/compose/ui/layout/j0;)J

    .line 159
    move-result-wide v3

    .line 160
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 163
    move-result-wide v3

    .line 164
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 167
    move-result-wide v7

    .line 168
    invoke-direct {v0}, Landroidx/compose/ui/node/u0;->b3()Landroidx/compose/ui/node/u0$c;

    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {v1}, Landroidx/compose/ui/node/u0$c;->o()J

    .line 175
    move-result-wide v9

    .line 176
    invoke-static {v3, v4, v9, v10}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 179
    move-result v1

    .line 180
    if-eqz v1, :cond_7

    .line 182
    invoke-direct {v0}, Landroidx/compose/ui/node/u0;->b3()Landroidx/compose/ui/node/u0$c;

    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v1}, Landroidx/compose/ui/node/u0$c;->b()J

    .line 189
    move-result-wide v9

    .line 190
    invoke-static {v7, v8, v9, v10}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 193
    move-result v1

    .line 194
    if-nez v1, :cond_8

    .line 196
    :cond_7
    move v11, v2

    .line 197
    :cond_8
    move v1, v11

    .line 198
    :cond_9
    move-wide v2, v3

    .line 199
    move-wide v4, v7

    .line 200
    if-eqz v1, :cond_11

    .line 202
    iget-object v1, v0, Landroidx/compose/ui/node/u0;->i:Landroidx/compose/ui/node/e2;

    .line 204
    if-eqz v1, :cond_a

    .line 206
    invoke-virtual {v1, v6}, Landroidx/compose/ui/node/e2;->c(Landroidx/compose/ui/layout/g1;)V

    .line 209
    goto :goto_5

    .line 210
    :cond_a
    new-instance v1, Landroidx/compose/ui/node/e2;

    .line 212
    invoke-direct {v1, v6, v0}, Landroidx/compose/ui/node/e2;-><init>(Landroidx/compose/ui/layout/g1;Landroidx/compose/ui/node/u0;)V

    .line 215
    iput-object v1, v0, Landroidx/compose/ui/node/u0;->i:Landroidx/compose/ui/node/e2;

    .line 217
    :goto_5
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/node/u0;->S1(Landroidx/compose/ui/node/e2;JJ)V

    .line 220
    invoke-interface {v6}, Landroidx/compose/ui/layout/g1;->x()Lkotlin/jvm/functions/Function1;

    .line 223
    move-result-object v1

    .line 224
    iput-object v1, v0, Landroidx/compose/ui/node/u0;->h:Lkotlin/jvm/functions/Function1;

    .line 226
    return-void

    .line 227
    :cond_b
    move/from16 v20, v7

    .line 229
    const-wide/16 v15, 0x80

    .line 231
    const-wide/16 v17, 0xff

    .line 233
    if-eqz v1, :cond_f

    .line 235
    iget-object v2, v1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 237
    iget-object v3, v1, Landroidx/collection/h3;->a:[J

    .line 239
    array-length v4, v3

    .line 240
    add-int/lit8 v4, v4, -0x2

    .line 242
    if-ltz v4, :cond_f

    .line 244
    move v5, v11

    .line 245
    :goto_6
    aget-wide v6, v3, v5

    .line 247
    not-long v12, v6

    .line 248
    shl-long v12, v12, v20

    .line 250
    and-long/2addr v12, v6

    .line 251
    and-long/2addr v12, v8

    .line 252
    cmp-long v12, v12, v8

    .line 254
    if-eqz v12, :cond_e

    .line 256
    sub-int v12, v5, v4

    .line 258
    not-int v12, v12

    .line 259
    ushr-int/lit8 v12, v12, 0x1f

    .line 261
    rsub-int/lit8 v12, v12, 0x8

    .line 263
    move v13, v11

    .line 264
    :goto_7
    if-ge v13, v12, :cond_d

    .line 266
    and-long v21, v6, v17

    .line 268
    cmp-long v14, v21, v15

    .line 270
    if-gez v14, :cond_c

    .line 272
    shl-int/lit8 v14, v5, 0x3

    .line 274
    add-int/2addr v14, v13

    .line 275
    aget-object v14, v2, v14

    .line 277
    check-cast v14, Landroidx/collection/s2;

    .line 279
    invoke-direct {v0, v14}, Landroidx/compose/ui/node/u0;->u3(Landroidx/collection/s2;)V

    .line 282
    :cond_c
    shr-long/2addr v6, v10

    .line 283
    add-int/lit8 v13, v13, 0x1

    .line 285
    goto :goto_7

    .line 286
    :cond_d
    if-ne v12, v10, :cond_f

    .line 288
    :cond_e
    if-eq v5, v4, :cond_f

    .line 290
    add-int/lit8 v5, v5, 0x1

    .line 292
    goto :goto_6

    .line 293
    :cond_f
    if-eqz v1, :cond_10

    .line 295
    invoke-virtual {v1}, Landroidx/collection/r2;->K()V

    .line 298
    :cond_10
    iget-object v1, v0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 300
    if-eqz v1, :cond_11

    .line 302
    invoke-virtual {v1}, Landroidx/compose/ui/node/j2;->a()V

    .line 305
    :cond_11
    :goto_8
    return-void
.end method

.method protected final g3(Landroidx/compose/ui/node/m1;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->v6()Landroidx/compose/ui/node/m1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->l2()Landroidx/compose/ui/node/b;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroidx/compose/ui/node/b1;

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->w()Landroidx/compose/ui/node/a;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/node/a;->q()V

    .line 36
    return-void

    .line 37
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/m1;->l2()Landroidx/compose/ui/node/b;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroidx/compose/ui/node/b1;

    .line 43
    invoke-virtual {p1}, Landroidx/compose/ui/node/b1;->y0()Landroidx/compose/ui/node/b;

    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_2

    .line 49
    invoke-interface {p1}, Landroidx/compose/ui/node/b;->w()Landroidx/compose/ui/node/a;

    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_2

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/node/a;->q()V

    .line 58
    :cond_2
    return-void
.end method

.method public final k2(Landroidx/compose/ui/layout/d3;F)F
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/u0;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return p2

    .line 6
    :cond_0
    move-object v0, p0

    .line 7
    :goto_0
    iget-object v1, v0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 9
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-virtual {v1, p1, v2}, Landroidx/compose/ui/node/j2;->c(Landroidx/compose/ui/layout/d3;F)F

    .line 16
    move-result v2

    .line 17
    :cond_1
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 26
    move-result-object p2

    .line 27
    invoke-direct {v0, p2, p1}, Landroidx/compose/ui/node/u0;->P1(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/d3;)V

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->X()Landroidx/compose/ui/layout/j0;

    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->X()Landroidx/compose/ui/layout/j0;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v2, p2, v0}, Landroidx/compose/ui/layout/d3;->a(FLandroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)F

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->A2()Landroidx/compose/ui/node/u0;

    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_3

    .line 49
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->C5()Landroidx/compose/ui/node/l0;

    .line 52
    move-result-object v1

    .line 53
    invoke-direct {v0, v1, p1}, Landroidx/compose/ui/node/u0;->P1(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/d3;)V

    .line 56
    return p2

    .line 57
    :cond_3
    move-object v0, v1

    .line 58
    goto :goto_0
.end method

.method public final k3(Landroidx/compose/ui/layout/d3;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/u0;->j2(Landroidx/compose/ui/layout/d3;)Landroidx/compose/ui/node/u0;

    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Landroidx/compose/ui/node/u0;->o:Landroidx/collection/r2;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroidx/collection/s2;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    invoke-direct {p0, p1}, Landroidx/compose/ui/node/u0;->u3(Landroidx/collection/s2;)V

    .line 22
    :cond_1
    return-void
.end method

.method public abstract l2()Landroidx/compose/ui/node/b;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final n3()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/u0;->l:Z

    .line 3
    return v0
.end method

.method public final p3()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/node/u0;->k:Z

    .line 3
    return v0
.end method

.method public abstract q2()Landroidx/compose/ui/node/u0;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public final v3(Landroidx/compose/ui/layout/d3;F)V
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/j2;

    .line 7
    invoke-direct {v0}, Landroidx/compose/ui/node/j2;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 12
    :cond_0
    invoke-interface {p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 15
    move-result-object v1

    .line 16
    sget-object v2, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 18
    if-ne v1, v2, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 24
    move-result v1

    .line 25
    int-to-float v1, v1

    .line 26
    sub-float p2, v1, p2

    .line 28
    :goto_0
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/j2;->e(Landroidx/compose/ui/layout/d3;F)V

    .line 31
    return-void
.end method

.method public final w3(Landroidx/compose/ui/layout/d3;F)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/node/j2;

    .line 7
    invoke-direct {v0}, Landroidx/compose/ui/node/j2;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/node/u0;->n:Landroidx/compose/ui/node/j2;

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/j2;->e(Landroidx/compose/ui/layout/d3;F)V

    .line 15
    return-void
.end method

.method public abstract y2()Z
.end method

.method public abstract z2()Landroidx/compose/ui/layout/g1;
    .annotation build Lqd/l;
    .end annotation
.end method
