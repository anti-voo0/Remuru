.class public final Landroidx/compose/animation/c2;
.super Ljava/lang/Object;
.source "SharedTransitionScope.kt"

# interfaces
.implements Landroidx/compose/animation/b2;
.implements Landroidx/compose/ui/layout/b1;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/c2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,1622:1\n1443#1:1626\n85#2:1623\n117#2,2:1624\n1869#3,2:1627\n1869#3,2:1629\n1011#3,2:1638\n360#3,7:1649\n1047#4,6:1631\n1#5:1637\n35#6,5:1640\n33#7,4:1645\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1231#1:1626\n1021#1:1623\n1021#1:1624,2\n1233#1:1627,2\n1246#1:1629,2\n1451#1:1638,2\n1489#1:1649,7\n1369#1:1631,6\n1457#1:1640,5\n1461#1:1645,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u001e\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0097\u0001B\u0019\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJw\u0010\u001f\u001a\u00020\r\"\u0004\u0008\u0000\u0010\u000c*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 JO\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0013H\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008*\u0010+J!\u0010.\u001a\u00020\r*\u00020\r2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u00130,H\u0016\u00a2\u0006\u0004\u0008.\u0010/J)\u00101\u001a\u00020\r*\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u000c\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u00130,H\u0016\u00a2\u0006\u0004\u00081\u00102JK\u00105\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u00085\u00106Jc\u0010=\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u0002032\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008=\u0010>JK\u0010?\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008?\u0010@JU\u0010A\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001dH\u0000\u00a2\u0006\u0004\u0008A\u0010@J\u0017\u0010D\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020BH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u000f\u0010F\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008F\u0010\nJ\u0017\u0010I\u001a\u00020\u00082\u0006\u0010H\u001a\u00020GH\u0000\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u00020\u00082\u0006\u0010K\u001a\u00020%H\u0000\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010N\u001a\u00020\u00082\u0006\u0010K\u001a\u00020%H\u0000\u00a2\u0006\u0004\u0008N\u0010MJ\u0017\u0010Q\u001a\u00020\u00082\u0006\u0010P\u001a\u00020OH\u0000\u00a2\u0006\u0004\u0008Q\u0010RJ\u0017\u0010S\u001a\u00020\u00082\u0006\u0010P\u001a\u00020OH\u0000\u00a2\u0006\u0004\u0008S\u0010RJ\u0014\u0010U\u001a\u00020T*\u00020TH\u0096\u0001\u00a2\u0006\u0004\u0008U\u0010VJ,\u0010[\u001a\u00020X*\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u0013H\u0096\u0001\u00a2\u0006\u0004\u0008[\u0010\\R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008]\u0010^\u001a\u0004\u0008_\u0010`R*\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008a\u0010b\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR+\u0010n\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u00138V@RX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\t\u0010i\u001a\u0004\u0008j\u0010k\"\u0004\u0008l\u0010mR$\u0010u\u001a\u0004\u0018\u00010o8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010p\u001a\u0004\u0008q\u0010r\"\u0004\u0008s\u0010tR0\u0010y\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010,8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008I\u0010b\u0012\u0004\u0008x\u0010\n\u001a\u0004\u0008v\u0010d\"\u0004\u0008w\u0010fR \u0010{\u001a\u0008\u0012\u0004\u0012\u00020\u00080,8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008_\u0010b\u001a\u0004\u0008z\u0010dR)\u0010\u0080\u0001\u001a\u0004\u0018\u00010T2\u0008\u0010|\u001a\u0004\u0018\u00010T8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008c\u0010}\u001a\u0004\u0008~\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0081\u0001\u0010}R\u001d\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020O0\u0083\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008q\u0010\u0084\u0001R$\u0010\u0089\u0001\u001a\u000f\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0\u0086\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020!0\u008a\u00018\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u008b\u0001\u0010\u008c\u0001R(\u0010\u0091\u0001\u001a\u00020T2\u0006\u0010|\u001a\u00020T8@@@X\u0080\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008e\u0001\u0010\u007f\"\u0006\u0008\u008f\u0001\u0010\u0090\u0001R(\u0010\u0093\u0001\u001a\u00020T2\u0006\u0010|\u001a\u00020T8@@@X\u0080\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0087\u0001\u0010\u007f\"\u0006\u0008\u0092\u0001\u0010\u0090\u0001R\u001b\u0010\u0096\u0001\u001a\u00020T*\u00030\u0094\u00018\u0016X\u0096\u0005\u00a2\u0006\u0007\u001a\u0005\u0008\u000c\u0010\u0095\u0001\u00a8\u0006\u0098\u0001"
    }
    d2 = {
        "Landroidx/compose/animation/c2;",
        "Landroidx/compose/animation/b2;",
        "Landroidx/compose/ui/layout/b1;",
        "lookaheadScope",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "<init>",
        "(Landroidx/compose/ui/layout/b1;Lkotlinx/coroutines/r0;)V",
        "",
        "d",
        "()V",
        "e",
        "T",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/b2$e;",
        "sharedContentState",
        "Landroidx/compose/animation/core/n3;",
        "parentTransition",
        "Lkotlin/Function1;",
        "",
        "visible",
        "Landroidx/compose/animation/y;",
        "boundsTransform",
        "Landroidx/compose/animation/b2$b;",
        "placeholderSize",
        "renderOnlyWhenVisible",
        "renderInOverlayDuringTransition",
        "",
        "zIndexInOverlay",
        "Landroidx/compose/animation/b2$a;",
        "clipInOverlayDuringTransition",
        "F",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/w1;",
        "sharedElement",
        "Landroidx/compose/animation/t;",
        "boundsAnimation",
        "Landroidx/compose/animation/x1;",
        "x",
        "(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$a;FZLandroidx/compose/runtime/h0;I)Landroidx/compose/animation/x1;",
        "",
        "key",
        "K",
        "(Ljava/lang/Object;)Landroidx/compose/animation/w1;",
        "Lkotlin/Function0;",
        "enabled",
        "z",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "renderInOverlay",
        "e0",
        "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/q;",
        "animatedVisibilityScope",
        "b0",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/n0;",
        "enter",
        "Landroidx/compose/animation/p0;",
        "exit",
        "Landroidx/compose/animation/b2$c;",
        "resizeMode",
        "l0",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "P",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;",
        "I",
        "Landroidx/compose/ui/graphics/j5;",
        "clipShape",
        "q0",
        "(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/animation/b2$a;",
        "N",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "scope",
        "f",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "sharedElementState",
        "t",
        "(Landroidx/compose/animation/x1;)V",
        "s",
        "Landroidx/compose/animation/a1;",
        "renderer",
        "u",
        "(Landroidx/compose/animation/a1;)V",
        "v",
        "Landroidx/compose/ui/layout/j0;",
        "O",
        "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;",
        "sourceCoordinates",
        "Lo0/g;",
        "relativeToSource",
        "includeMotionFrameOfReference",
        "Z",
        "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZ)J",
        "b",
        "Lkotlinx/coroutines/r0;",
        "g",
        "()Lkotlinx/coroutines/r0;",
        "c",
        "Lkotlin/jvm/functions/Function0;",
        "h",
        "()Lkotlin/jvm/functions/Function0;",
        "y",
        "(Lkotlin/jvm/functions/Function0;)V",
        "invalidateOverlay",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "o",
        "()Z",
        "E",
        "(Z)V",
        "isTransitionActive",
        "Landroidx/compose/animation/g1;",
        "Landroidx/compose/animation/g1;",
        "j",
        "()Landroidx/compose/animation/g1;",
        "A",
        "(Landroidx/compose/animation/g1;)V",
        "lookaheadAnimationVisualDebugHelper",
        "q",
        "D",
        "r",
        "testBlockToRun",
        "m",
        "observeAnimatingBlock",
        "value",
        "Landroidx/compose/ui/layout/j0;",
        "l",
        "()Landroidx/compose/ui/layout/j0;",
        "nullableRoot",
        "i",
        "_nullableLookaheadRoot",
        "Landroidx/compose/runtime/snapshots/SnapshotStateList;",
        "Landroidx/compose/runtime/snapshots/SnapshotStateList;",
        "renderers",
        "Landroidx/compose/runtime/snapshots/k0;",
        "k",
        "Landroidx/compose/runtime/snapshots/k0;",
        "sharedElements",
        "",
        "p",
        "()Ljava/util/Collection;",
        "sharedElementsIterator",
        "n",
        "C",
        "(Landroidx/compose/ui/layout/j0;)V",
        "root",
        "B",
        "lookaheadRoot",
        "Landroidx/compose/ui/layout/t2$a;",
        "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;",
        "lookaheadScopeCoordinates",
        "a",
        "animation"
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
        "SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,1622:1\n1443#1:1626\n85#2:1623\n117#2,2:1624\n1869#3,2:1627\n1869#3,2:1629\n1011#3,2:1638\n360#3,7:1649\n1047#4,6:1631\n1#5:1637\n35#6,5:1640\n33#7,4:1645\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1231#1:1626\n1021#1:1623\n1021#1:1624,2\n1233#1:1627,2\n1246#1:1629,2\n1451#1:1638,2\n1489#1:1649,7\n1369#1:1631,6\n1457#1:1640,5\n1461#1:1645,4\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I


# instance fields
.field private final synthetic a:Landroidx/compose/ui/layout/b1;

.field private final b:Lkotlinx/coroutines/r0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Lkotlin/jvm/functions/Function0;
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

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/animation/g1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Lkotlin/jvm/functions/Function0;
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

.field private final g:Lkotlin/jvm/functions/Function0;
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

.field private h:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/snapshots/SnapshotStateList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/snapshots/SnapshotStateList<",
            "Landroidx/compose/animation/a1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/snapshots/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/snapshots/k0<",
            "Ljava/lang/Object;",
            "Landroidx/compose/animation/w1;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/ui/layout/b1;Lkotlinx/coroutines/r0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/c2;->a:Landroidx/compose/ui/layout/b1;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/c2;->b:Lkotlinx/coroutines/r0;

    .line 8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 10
    const/4 p2, 0x0

    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Landroidx/compose/animation/c2;->d:Landroidx/compose/runtime/e5;

    .line 18
    new-instance p1, Landroidx/compose/animation/c2$c;

    .line 20
    invoke-direct {p1, p0}, Landroidx/compose/animation/c2$c;-><init>(Landroidx/compose/animation/c2;)V

    .line 23
    iput-object p1, p0, Landroidx/compose/animation/c2;->g:Lkotlin/jvm/functions/Function0;

    .line 25
    new-instance p1, Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 27
    invoke-direct {p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;-><init>()V

    .line 30
    iput-object p1, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 32
    new-instance p1, Landroidx/compose/runtime/snapshots/k0;

    .line 34
    invoke-direct {p1}, Landroidx/compose/runtime/snapshots/k0;-><init>()V

    .line 37
    iput-object p1, p0, Landroidx/compose/animation/c2;->k:Landroidx/compose/runtime/snapshots/k0;

    .line 39
    return-void
.end method

.method private E(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final F(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/b2$e;",
            "Landroidx/compose/animation/core/n3<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/y;",
            "Landroidx/compose/animation/b2$b;",
            "ZZF",
            "Landroidx/compose/animation/b2$a;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/c2$g;

    .line 3
    move-object v4, p0

    .line 4
    move-object v1, p2

    .line 5
    move-object v2, p3

    .line 6
    move-object v3, p4

    .line 7
    move-object/from16 v10, p5

    .line 9
    move-object/from16 v5, p6

    .line 11
    move/from16 v6, p7

    .line 13
    move/from16 v9, p8

    .line 15
    move/from16 v8, p9

    .line 17
    move-object/from16 v7, p10

    .line 19
    invoke-direct/range {v0 .. v10}, Landroidx/compose/animation/c2$g;-><init>(Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/c2;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$a;FZLandroidx/compose/animation/y;)V

    .line 22
    const/4 p2, 0x1

    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-static {p1, p3, v0, p2, p3}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method static synthetic H(Landroidx/compose/animation/c2;Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 12

    .prologue
    .line 1
    and-int/lit8 v0, p11, 0x10

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/animation/b2$b;->a:Landroidx/compose/animation/b2$b$a;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/b2$b$a;->b()Landroidx/compose/animation/b2$b;

    .line 10
    move-result-object v0

    .line 11
    move-object v7, v0

    .line 12
    :goto_0
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    move-object v3, p2

    .line 15
    move-object v4, p3

    .line 16
    move-object/from16 v5, p4

    .line 18
    move-object/from16 v6, p5

    .line 20
    move/from16 v8, p7

    .line 22
    move/from16 v9, p8

    .line 24
    move/from16 v10, p9

    .line 26
    move-object/from16 v11, p10

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    move-object/from16 v7, p6

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-direct/range {v1 .. v11}, Landroidx/compose/animation/c2;->F(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static synthetic J(Landroidx/compose/animation/c2;Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 9

    .prologue
    .line 1
    and-int/lit8 v0, p9, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p4, Landroidx/compose/animation/a2;->a:Landroidx/compose/animation/a2;

    .line 7
    invoke-virtual {p4}, Landroidx/compose/animation/a2;->c()Landroidx/compose/animation/y;

    .line 10
    move-result-object p4

    .line 11
    :cond_0
    move-object v4, p4

    .line 12
    and-int/lit8 p4, p9, 0x8

    .line 14
    if-eqz p4, :cond_1

    .line 16
    sget-object p4, Landroidx/compose/animation/b2$b;->a:Landroidx/compose/animation/b2$b$a;

    .line 18
    invoke-virtual {p4}, Landroidx/compose/animation/b2$b$a;->b()Landroidx/compose/animation/b2$b;

    .line 21
    move-result-object p5

    .line 22
    :cond_1
    move-object v5, p5

    .line 23
    and-int/lit8 p4, p9, 0x10

    .line 25
    if-eqz p4, :cond_2

    .line 27
    const/4 p4, 0x1

    .line 28
    move v6, p4

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    move v6, p6

    .line 31
    :goto_0
    and-int/lit8 p4, p9, 0x20

    .line 33
    if-eqz p4, :cond_3

    .line 35
    const/4 p4, 0x0

    .line 36
    move v7, p4

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    move/from16 v7, p7

    .line 40
    :goto_1
    and-int/lit8 p4, p9, 0x40

    .line 42
    if-eqz p4, :cond_4

    .line 44
    invoke-static {}, Landroidx/compose/animation/d2;->f()Landroidx/compose/animation/b2$a;

    .line 47
    move-result-object p4

    .line 48
    move-object v8, p4

    .line 49
    :goto_2
    move-object v0, p0

    .line 50
    move-object v1, p1

    .line 51
    move-object v2, p2

    .line 52
    move v3, p3

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    move-object/from16 v8, p8

    .line 56
    goto :goto_2

    .line 57
    :goto_3
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/animation/c2;->I(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method private final K(Ljava/lang/Object;)Landroidx/compose/animation/w1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->k:Landroidx/compose/runtime/snapshots/k0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/snapshots/k0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/w1;

    .line 9
    if-nez v0, :cond_0

    .line 11
    new-instance v0, Landroidx/compose/animation/w1;

    .line 13
    invoke-direct {v0, p1, p0}, Landroidx/compose/animation/w1;-><init>(Ljava/lang/Object;Landroidx/compose/animation/c2;)V

    .line 16
    iget-object v1, p0, Landroidx/compose/animation/c2;->k:Landroidx/compose/runtime/snapshots/k0;

    .line 18
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    :cond_0
    return-object v0
.end method

.method public static final synthetic a(Landroidx/compose/animation/c2;)Landroidx/compose/runtime/snapshots/k0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/c2;->k:Landroidx/compose/runtime/snapshots/k0;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/animation/c2;Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$a;FZLandroidx/compose/runtime/h0;I)Landroidx/compose/animation/x1;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p10}, Landroidx/compose/animation/c2;->x(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$a;FZLandroidx/compose/runtime/h0;I)Landroidx/compose/animation/x1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/animation/c2;Ljava/lang/Object;)Landroidx/compose/animation/w1;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/c2;->K(Ljava/lang/Object;)Landroidx/compose/animation/w1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final p()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Landroidx/compose/animation/w1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->k:Landroidx/compose/runtime/snapshots/k0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/k0;->u()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static synthetic r()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final x(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$a;FZLandroidx/compose/runtime/h0;I)Landroidx/compose/animation/x1;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x129bd
        key = 0x3385b7b6
        startOffset = 0x123c3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1368)"

    .line 9
    const v1, 0x3385b7b6

    .line 12
    const/4 v2, -0x1

    .line 13
    move/from16 v3, p10

    .line 15
    invoke-static {v1, v3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 18
    :cond_0
    invoke-interface/range {p9 .. p9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 24
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    if-ne v0, v1, :cond_1

    .line 30
    new-instance v0, Landroidx/compose/animation/x1;

    .line 32
    move-object v1, p1

    .line 33
    move-object v2, p2

    .line 34
    move-object v3, p3

    .line 35
    move v4, p4

    .line 36
    move-object v7, p5

    .line 37
    move-object v5, p6

    .line 38
    move/from16 v8, p7

    .line 40
    move/from16 v6, p8

    .line 42
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/x1;-><init>(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$a;ZLandroidx/compose/animation/b2$e;F)V

    .line 45
    move-object/from16 v1, p9

    .line 47
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 50
    :cond_1
    check-cast v0, Landroidx/compose/animation/x1;

    .line 52
    invoke-virtual {p5, v0}, Landroidx/compose/animation/b2$e;->l(Landroidx/compose/animation/x1;)V

    .line 55
    invoke-virtual {v0, p1}, Landroidx/compose/animation/x1;->G(Landroidx/compose/animation/w1;)V

    .line 58
    invoke-virtual {v0, p4}, Landroidx/compose/animation/x1;->F(Z)V

    .line 61
    invoke-virtual {v0, p2}, Landroidx/compose/animation/x1;->x(Landroidx/compose/animation/t;)V

    .line 64
    invoke-virtual {v0, p3}, Landroidx/compose/animation/x1;->D(Landroidx/compose/animation/b2$b;)V

    .line 67
    invoke-virtual {v0, p6}, Landroidx/compose/animation/x1;->B(Landroidx/compose/animation/b2$a;)V

    .line 70
    move/from16 v8, p7

    .line 72
    invoke-virtual {v0, v8}, Landroidx/compose/animation/x1;->I(F)V

    .line 75
    move/from16 v6, p8

    .line 77
    invoke-virtual {v0, v6}, Landroidx/compose/animation/x1;->E(Z)V

    .line 80
    invoke-virtual {v0, p5}, Landroidx/compose/animation/x1;->H(Landroidx/compose/animation/b2$e;)V

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 92
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final A(Landroidx/compose/animation/g1;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/g1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/c2;->e:Landroidx/compose/animation/g1;

    .line 3
    return-void
.end method

.method public final B(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/c2;->i:Landroidx/compose/ui/layout/j0;

    .line 3
    return-void
.end method

.method public final C(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/c2;->h:Landroidx/compose/ui/layout/j0;

    .line 3
    return-void
.end method

.method public final D(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/c2;->f:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final I(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .locals 11
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v4, Landroidx/compose/animation/c2$h;

    .line 3
    invoke-direct {v4, p3}, Landroidx/compose/animation/c2$h;-><init>(Z)V

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move/from16 v8, p6

    .line 16
    move/from16 v9, p7

    .line 18
    move-object/from16 v10, p8

    .line 20
    invoke-direct/range {v0 .. v10}, Landroidx/compose/animation/c2;->F(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final N()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->k:Landroidx/compose/runtime/snapshots/k0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/k0;->u()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Iterable;

    .line 13
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    move v3, v2

    .line 19
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_2

    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Landroidx/compose/animation/w1;

    .line 31
    if-nez v3, :cond_1

    .line 33
    invoke-virtual {v4}, Landroidx/compose/animation/w1;->h()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    invoke-virtual {v4}, Landroidx/compose/animation/w1;->q()Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    move v3, v2

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    :goto_1
    const/4 v3, 0x1

    .line 49
    :goto_2
    invoke-virtual {v4}, Landroidx/compose/animation/w1;->y()V

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/animation/c2;->o()Z

    .line 56
    move-result v1

    .line 57
    if-eq v3, v1, :cond_3

    .line 59
    invoke-direct {p0, v3}, Landroidx/compose/animation/c2;->E(Z)V

    .line 62
    if-nez v3, :cond_3

    .line 64
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 67
    move-result-object v0

    .line 68
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_3

    .line 74
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroidx/compose/animation/w1;

    .line 80
    invoke-virtual {v1}, Landroidx/compose/animation/w1;->s()V

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    return-void
.end method

.method public O(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->a:Landroidx/compose/ui/layout/b1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/layout/b1;->O(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public P(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .locals 11
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v4, Landroidx/compose/animation/c2$j;

    .line 3
    invoke-direct {v4, p3}, Landroidx/compose/animation/c2$j;-><init>(Z)V

    .line 6
    const/4 v7, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move/from16 v8, p6

    .line 16
    move/from16 v9, p7

    .line 18
    move-object/from16 v10, p8

    .line 20
    invoke-direct/range {v0 .. v10}, Landroidx/compose/animation/c2;->F(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->a:Landroidx/compose/ui/layout/b1;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Z(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZ)J
    .locals 6
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->a:Landroidx/compose/ui/layout/b1;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-wide v3, p3

    .line 6
    move v5, p5

    .line 7
    invoke-interface/range {v0 .. v5}, Landroidx/compose/ui/layout/b1;->Z(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZ)J

    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method

.method public b0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .locals 11
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p3}, Landroidx/compose/animation/q;->b()Landroidx/compose/animation/core/n3;

    .line 4
    move-result-object v3

    .line 5
    sget-object v4, Landroidx/compose/animation/c2$i;->b:Landroidx/compose/animation/c2$i;

    .line 7
    const/4 v7, 0x1

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move/from16 v8, p6

    .line 16
    move/from16 v9, p7

    .line 18
    move-object/from16 v10, p8

    .line 20
    invoke-direct/range {v0 .. v10}, Landroidx/compose/animation/c2;->F(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public e0(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 1
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "F",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/o1;

    .line 3
    invoke-direct {v0, p0, p3, p2}, Landroidx/compose/animation/o1;-><init>(Landroidx/compose/animation/c2;Lkotlin/jvm/functions/Function0;F)V

    .line 6
    invoke-interface {p1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final f(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-le v1, v2, :cond_0

    .line 10
    new-instance v1, Landroidx/compose/animation/c2$b;

    .line 12
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->r0(Ljava/util/List;Ljava/util/Comparator;)V

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 20
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v1, :cond_1

    .line 27
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Landroidx/compose/animation/a1;

    .line 33
    invoke-interface {v3, p1}, Landroidx/compose/animation/a1;->b(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-void
.end method

.method public final g()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->b:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final h()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/animation/g1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->e:Landroidx/compose/animation/g1;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/ui/layout/j0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->i:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public final l()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->h:Landroidx/compose/ui/layout/j0;

    .line 3
    return-object v0
.end method

.method public l0(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;
    .locals 11
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/b2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/animation/b2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/animation/b2$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/animation/b2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p3}, Landroidx/compose/animation/q;->b()Landroidx/compose/animation/core/n3;

    .line 4
    move-result-object v3

    .line 5
    sget-object v4, Landroidx/compose/animation/c2$e;->b:Landroidx/compose/animation/c2$e;

    .line 7
    const/4 v7, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move-object/from16 v5, p6

    .line 13
    move-object/from16 v6, p8

    .line 15
    move/from16 v8, p9

    .line 17
    move/from16 v9, p10

    .line 19
    move-object/from16 v10, p11

    .line 21
    invoke-direct/range {v0 .. v10}, Landroidx/compose/animation/c2;->F(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;

    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Landroidx/compose/animation/c2$f;

    .line 27
    move-object v4, p2

    .line 28
    move-object v1, p3

    .line 29
    move-object v2, p4

    .line 30
    move-object/from16 v3, p5

    .line 32
    move-object/from16 v5, p7

    .line 34
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/c2$f;-><init>(Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$c;)V

    .line 37
    const/4 p2, 0x1

    .line 38
    const/4 p3, 0x0

    .line 39
    invoke-static {p1, p3, v0, p2, p3}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public final m()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->g:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final n()Landroidx/compose/ui/layout/j0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->h:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string v1, "Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final q()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->f:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public q0(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/animation/b2$a;
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/c2$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/animation/c2$a;-><init>(Landroidx/compose/ui/graphics/j5;)V

    .line 6
    return-object v0
.end method

.method public final s(Landroidx/compose/animation/x1;)V
    .locals 6
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/animation/w1;->d(Landroidx/compose/animation/x1;)V

    .line 8
    invoke-virtual {p0}, Landroidx/compose/animation/c2;->N()V

    .line 11
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v2

    .line 22
    const/4 v3, -0x1

    .line 23
    if-eqz v2, :cond_3

    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/compose/animation/a1;

    .line 31
    instance-of v4, v2, Landroidx/compose/animation/x1;

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v4, :cond_0

    .line 36
    check-cast v2, Landroidx/compose/animation/x1;

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    move-object v2, v5

    .line 40
    :goto_1
    if-eqz v2, :cond_1

    .line 42
    invoke-virtual {v2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 45
    move-result-object v5

    .line 46
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 49
    move-result-object v2

    .line 50
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    move v1, v3

    .line 61
    :goto_2
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 63
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->m()I

    .line 66
    move-result v0

    .line 67
    add-int/lit8 v0, v0, -0x1

    .line 69
    if-eq v1, v0, :cond_5

    .line 71
    if-ne v1, v3, :cond_4

    .line 73
    goto :goto_3

    .line 74
    :cond_4
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 76
    add-int/lit8 v1, v1, 0x1

    .line 78
    invoke-virtual {v0, v1, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->add(ILjava/lang/Object;)V

    .line 81
    return-void

    .line 82
    :cond_5
    :goto_3
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 84
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->add(Ljava/lang/Object;)Z

    .line 87
    return-void
.end method

.method public final t(Landroidx/compose/animation/x1;)V
    .locals 8
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/animation/w1;->t(Landroidx/compose/animation/x1;)V

    .line 8
    invoke-virtual {p0}, Landroidx/compose/animation/c2;->N()V

    .line 11
    iget-object v1, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 13
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->remove(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->e()Ljava/util/List;

    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, v1, Landroidx/compose/animation/c2;->b:Lkotlinx/coroutines/r0;

    .line 32
    new-instance v5, Landroidx/compose/animation/c2$d;

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v5, v0, p1, v1}, Landroidx/compose/animation/c2$d;-><init>(Landroidx/compose/animation/w1;Landroidx/compose/animation/x1;Lkotlin/coroutines/Continuation;)V

    .line 38
    const/4 v6, 0x3

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 45
    :cond_0
    return-void
.end method

.method public final u(Landroidx/compose/animation/a1;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public final v(Landroidx/compose/animation/a1;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/c2;->j:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public final y(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/c2;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public z(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 3
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/n2;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, p2, v2, v1}, Landroidx/compose/animation/n2;-><init>(Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    invoke-interface {p1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
