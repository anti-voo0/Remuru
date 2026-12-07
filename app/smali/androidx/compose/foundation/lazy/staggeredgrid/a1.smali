.class public final Landroidx/compose/foundation/lazy/staggeredgrid/a1;
.super Ljava/lang/Object;
.source "LazyStaggeredGridState.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/b5;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/staggeredgrid/a1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,687:1\n85#2:688\n117#2,2:689\n85#2:691\n117#2,2:692\n85#2:694\n51#3,4:695\n97#3,4:756\n425#4:699\n354#4,6:701\n364#4,3:708\n367#4,2:712\n370#4,6:718\n397#4,3:725\n354#4,6:728\n364#4,3:735\n367#4,9:739\n400#4:748\n747#5:700\n749#5,4:714\n753#5:724\n1399#6:707\n1270#6:711\n1399#6:734\n1270#6:738\n614#7,7:749\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n*L\n184#1:688\n184#1:689,2\n187#1:691\n187#1:692,2\n265#1:694\n299#1:695,4\n646#1:756,4\n517#1:699\n555#1:701,6\n555#1:708,3\n555#1:712,2\n555#1:718,6\n567#1:725,3\n567#1:728,6\n567#1:735,3\n567#1:739,9\n567#1:748\n555#1:700\n555#1:714,4\n555#1:724\n555#1:707\n555#1:711\n567#1:734\n567#1:738\n582#1:749,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n*\u0001X\u0008\u0007\u0018\u0000 C2\u00020\u0001:\u0001FB#\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B\u001d\u0008\u0016\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0007\u0010\u000cJ\u000f\u0010\r\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0000\u00a2\u0006\u0004\u0008&\u0010\'JA\u00100\u001a\u00020\u00162\u0006\u0010)\u001a\u00020(2\'\u0010/\u001a#\u0008\u0001\u0012\u0004\u0012\u00020+\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160,\u0012\u0006\u0012\u0004\u0018\u00010-0*\u00a2\u0006\u0002\u0008.H\u0096@\u00a2\u0006\u0004\u00080\u00101J\"\u00104\u001a\u00020\u00162\u0006\u00102\u001a\u00020\t2\u0008\u0008\u0002\u00103\u001a\u00020\tH\u0086@\u00a2\u0006\u0004\u00084\u00105J\"\u00106\u001a\u00020\u00162\u0006\u00102\u001a\u00020\t2\u0008\u0008\u0002\u00103\u001a\u00020\tH\u0086@\u00a2\u0006\u0004\u00086\u00105J!\u00107\u001a\u00020\u00162\u0008\u0008\u0001\u00102\u001a\u00020\t2\u0008\u0008\u0002\u00103\u001a\u00020\t\u00a2\u0006\u0004\u00087\u0010\u000cJ\'\u00109\u001a\u00020\u00162\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\t2\u0006\u00108\u001a\u00020$H\u0000\u00a2\u0006\u0004\u00089\u0010:J\u001f\u0010>\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008@\u0010\u0012J)\u0010C\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$2\u0008\u0008\u0002\u0010B\u001a\u00020$H\u0000\u00a2\u0006\u0004\u0008C\u0010DR$\u0010J\u001a\u00020$2\u0006\u0010E\u001a\u00020$8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008F\u0010G\u001a\u0004\u0008H\u0010IR(\u0010N\u001a\u0004\u0018\u00010\u00142\u0008\u0010E\u001a\u0004\u0018\u00010\u00148\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008@\u0010K\u001a\u0004\u0008L\u0010MR\u001a\u0010S\u001a\u00020O8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00080\u0010P\u001a\u0004\u0008Q\u0010RR\u001a\u0010W\u001a\u0008\u0012\u0004\u0012\u00020\u00140T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR\u001a\u0010a\u001a\u00020\\8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008]\u0010^\u001a\u0004\u0008_\u0010`R+\u0010f\u001a\u00020$2\u0006\u0010b\u001a\u00020$8V@RX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008c\u0010V\u001a\u0004\u0008c\u0010I\"\u0004\u0008d\u0010eR+\u0010j\u001a\u00020$2\u0006\u0010b\u001a\u00020$8V@RX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008g\u0010V\u001a\u0004\u0008h\u0010I\"\u0004\u0008i\u0010eR(\u0010o\u001a\u0004\u0018\u00010k2\u0008\u0010E\u001a\u0004\u0018\u00010k8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008l\u0010m\u001a\u0004\u0008G\u0010nR\u001a\u0010u\u001a\u00020p8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008q\u0010r\u001a\u0004\u0008s\u0010tR\u001a\u0010{\u001a\u00020v8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008w\u0010x\u001a\u0004\u0008y\u0010zR\u001b\u0010\u0080\u0001\u001a\u00020|8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008h\u0010}\u001a\u0004\u0008~\u0010\u007fR&\u0010\u0084\u0001\u001a\u00020$8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0015\n\u0005\u0008\u0081\u0001\u0010G\u001a\u0005\u0008\u0082\u0001\u0010I\"\u0005\u0008\u0083\u0001\u0010eR \u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u008e\u0001\u0010LR(\u0010\u0095\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001\u001a\u0005\u0008\u0092\u0001\u0010\u000e\"\u0006\u0008\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0096\u0001\u0010\u0091\u0001R\u001f\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001R \u0010\u00a2\u0001\u001a\u00030\u009d\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001R \u0010\u00a8\u0001\u001a\u00030\u00a3\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001\u001a\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001R\'\u0010\u00af\u0001\u001a\n\u0012\u0005\u0012\u00030\u00aa\u00010\u00a9\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001\u001a\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001R\u001f\u0010\u00b4\u0001\u001a\u00030\u00b0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u00b1\u0001\u0010V\u001a\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R\u001e\u0010\u00b6\u0001\u001a\u00030\u00b0\u00018\u0000X\u0080\u0004\u00a2\u0006\u000e\n\u0004\u00086\u0010V\u001a\u0006\u0008\u00b5\u0001\u0010\u00b3\u0001R\u0018\u0010\u00ba\u0001\u001a\u00030\u00b7\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R\u0013\u0010\u00bb\u0001\u001a\u00020\t8F\u00a2\u0006\u0007\u001a\u0005\u0008\u0091\u0001\u0010\u000eR\u0013\u0010\u00bd\u0001\u001a\u00020\t8F\u00a2\u0006\u0007\u001a\u0005\u0008\u00bc\u0001\u0010\u000eR\u0014\u0010\u00c0\u0001\u001a\u00020\u001d8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00be\u0001\u0010\u00bf\u0001R\u0015\u0010\u00c1\u0001\u001a\u00020$8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010IR\u0015\u0010\u00c2\u0001\u001a\u00020$8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010IR\u001a\u0010\u00c5\u0001\u001a\u0005\u0018\u00010\u00c3\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u0086\u0001\u0010\u00c4\u0001R\u0015\u0010!\u001a\u00020\t8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00c6\u0001\u0010\u000eR\u0015\u0010\u00ca\u0001\u001a\u00030\u00c7\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001R!\u0010\u00d0\u0001\u001a\u00030\u00cb\u00018@X\u0080\u0084\u0002\u00a2\u0006\u0010\u001a\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001*\u0006\u0008\u00ce\u0001\u0010\u00cf\u0001R\u0015\u0010\u00d1\u0001\u001a\u00020$8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010IR\u0017\u0010\u00d4\u0001\u001a\u00020\u000f8@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001\u00a8\u0006\u00d5\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "Landroidx/compose/foundation/gestures/b5;",
        "",
        "initialFirstVisibleItems",
        "initialFirstVisibleOffsets",
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "prefetchScheduler",
        "<init>",
        "([I[ILandroidx/compose/foundation/lazy/layout/h3;)V",
        "",
        "initialFirstVisibleItemIndex",
        "initialFirstVisibleItemOffset",
        "(II)V",
        "B",
        "()I",
        "",
        "distance",
        "f0",
        "(F)F",
        "delta",
        "Landroidx/compose/foundation/lazy/staggeredgrid/k0;",
        "info",
        "",
        "d0",
        "(FLandroidx/compose/foundation/lazy/staggeredgrid/k0;)V",
        "Landroidx/collection/s0;",
        "prefetchHandlesUsed",
        "D",
        "(Landroidx/collection/s0;)V",
        "Landroidx/compose/foundation/lazy/staggeredgrid/c0;",
        "C",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)V",
        "itemIndex",
        "laneCount",
        "E",
        "(II)[I",
        "",
        "isLookingAhead",
        "i0",
        "(Z)F",
        "Landroidx/compose/foundation/z4;",
        "scrollPriority",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/gestures/d4;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "c",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "index",
        "scrollOffset",
        "j0",
        "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "x",
        "g0",
        "forceRemeasure",
        "q0",
        "(IIZ)V",
        "Landroidx/compose/foundation/lazy/layout/t0;",
        "itemProvider",
        "firstItemIndex",
        "r0",
        "(Landroidx/compose/foundation/lazy/layout/t0;[I)[I",
        "b",
        "result",
        "visibleItemsStayedTheSame",
        "z",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/k0;ZZ)V",
        "value",
        "a",
        "Z",
        "K",
        "()Z",
        "hasLookaheadOccurred",
        "Landroidx/compose/foundation/lazy/staggeredgrid/k0;",
        "F",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/k0;",
        "approachLayoutInfo",
        "Landroidx/compose/foundation/lazy/staggeredgrid/q0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/q0;",
        "c0",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/q0;",
        "scrollPosition",
        "Landroidx/compose/runtime/e5;",
        "d",
        "Landroidx/compose/runtime/e5;",
        "layoutInfoState",
        "androidx/compose/foundation/lazy/staggeredgrid/a1$b",
        "e",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;",
        "_scrollIndicatorState",
        "Landroidx/compose/foundation/lazy/staggeredgrid/b0;",
        "f",
        "Landroidx/compose/foundation/lazy/staggeredgrid/b0;",
        "O",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/b0;",
        "laneInfo",
        "<set-?>",
        "g",
        "n0",
        "(Z)V",
        "canScrollForward",
        "h",
        "l",
        "m0",
        "canScrollBackward",
        "Landroidx/compose/ui/layout/a3;",
        "i",
        "Landroidx/compose/ui/layout/a3;",
        "()Landroidx/compose/ui/layout/a3;",
        "remeasurement",
        "Landroidx/compose/ui/layout/b3;",
        "j",
        "Landroidx/compose/ui/layout/b3;",
        "a0",
        "()Landroidx/compose/ui/layout/b3;",
        "remeasurementModifier",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "k",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "G",
        "()Landroidx/compose/foundation/lazy/layout/e;",
        "awaitLayoutModifier",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "H",
        "()Landroidx/compose/foundation/lazy/layout/u;",
        "beyondBoundsInfo",
        "m",
        "Y",
        "p0",
        "prefetchingEnabled",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "n",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "X",
        "()Landroidx/compose/foundation/lazy/layout/t1;",
        "prefetchState",
        "o",
        "Landroidx/compose/foundation/gestures/b5;",
        "scrollableState",
        "p",
        "scrollToBeConsumed",
        "q",
        "I",
        "Q",
        "o0",
        "(I)V",
        "measurePassCount",
        "r",
        "prefetchBaseIndex",
        "Landroidx/collection/a2;",
        "Landroidx/compose/foundation/lazy/layout/t1$b;",
        "s",
        "Landroidx/collection/a2;",
        "currentItemPrefetchHandles",
        "Landroidx/compose/foundation/interaction/j;",
        "t",
        "Landroidx/compose/foundation/interaction/j;",
        "S",
        "()Landroidx/compose/foundation/interaction/j;",
        "mutableInteractionSource",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "u",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "V",
        "()Landroidx/compose/foundation/lazy/layout/s1;",
        "pinnedItems",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
        "v",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "M",
        "()Landroidx/compose/foundation/lazy/layout/k0;",
        "itemAnimator",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "w",
        "W",
        "()Landroidx/compose/runtime/e5;",
        "placementScopeInvalidator",
        "R",
        "measurementScopeInvalidator",
        "Landroidx/compose/foundation/lazy/layout/v1;",
        "y",
        "Landroidx/compose/foundation/lazy/layout/v1;",
        "_lazyLayoutScrollDeltaBetweenPasses",
        "firstVisibleItemIndex",
        "J",
        "firstVisibleItemScrollOffset",
        "P",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/c0;",
        "layoutInfo",
        "lastScrolledForward",
        "lastScrolledBackward",
        "Landroidx/compose/foundation/z5;",
        "()Landroidx/compose/foundation/z5;",
        "scrollIndicatorState",
        "N",
        "Landroidx/compose/foundation/interaction/h;",
        "L",
        "()Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Lkotlin/ranges/IntRange;",
        "T",
        "()Lkotlin/ranges/IntRange;",
        "getNearestRange$foundation$delegate",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Ljava/lang/Object;",
        "nearestRange",
        "isScrollInProgress",
        "b0",
        "()F",
        "scrollDeltaBetweenPasses",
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
        "SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,687:1\n85#2:688\n117#2,2:689\n85#2:691\n117#2,2:692\n85#2:694\n51#3,4:695\n97#3,4:756\n425#4:699\n354#4,6:701\n364#4,3:708\n367#4,2:712\n370#4,6:718\n397#4,3:725\n354#4,6:728\n364#4,3:735\n367#4,9:739\n400#4:748\n747#5:700\n749#5,4:714\n753#5:724\n1399#6:707\n1270#6:711\n1399#6:734\n1270#6:738\n614#7,7:749\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n*L\n184#1:688\n184#1:689,2\n187#1:691\n187#1:692,2\n265#1:694\n299#1:695,4\n646#1:756,4\n517#1:699\n555#1:701,6\n555#1:708,3\n555#1:712,2\n555#1:718,6\n567#1:725,3\n567#1:728,6\n567#1:735,3\n567#1:739,9\n567#1:748\n555#1:700\n555#1:714,4\n555#1:724\n555#1:707\n555#1:711\n567#1:734\n567#1:738\n582#1:749,7\n*E\n"
    }
.end annotation


# static fields
.field public static final A:I

.field private static final B:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final z:Landroidx/compose/foundation/lazy/staggeredgrid/a1$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private a:Z

.field private b:Landroidx/compose/foundation/lazy/staggeredgrid/k0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/layout/a3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/ui/layout/b3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/foundation/lazy/layout/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/foundation/lazy/layout/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Z

.field private final n:Landroidx/compose/foundation/lazy/layout/t1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/foundation/gestures/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:F

.field private q:I

.field private r:I

.field private final s:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/foundation/lazy/layout/t1$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/foundation/lazy/layout/s1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final v:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final y:Landroidx/compose/foundation/lazy/layout/v1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->z:Landroidx/compose/foundation/lazy/staggeredgrid/a1$a;

    .line 8
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/x0;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/y0;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->B:Landroidx/compose/runtime/saveable/d0;

    .line 24
    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    .prologue
    .line 25
    filled-new-array {p1}, [I

    move-result-object p1

    .line 26
    filled-new-array {p2}, [I

    move-result-object p2

    const/4 v0, 0x0

    .line 27
    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>([I[ILandroidx/compose/foundation/lazy/layout/h3;)V

    return-void
.end method

.method public synthetic constructor <init>(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move p2, v0

    .line 24
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>(II)V

    return-void
.end method

.method public constructor <init>([I[ILandroidx/compose/foundation/lazy/layout/h3;)V
    .locals 2
    .param p1    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/lazy/layout/h3;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/staggeredgrid/a1$g;

    invoke-direct {v1, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$g;-><init>(Ljava/lang/Object;)V

    .line 4
    invoke-direct {v0, p1, p2, v1}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;-><init>([I[ILkotlin/jvm/functions/Function2;)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 5
    invoke-static {}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->e()Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    move-result-object p1

    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    move-result-object p2

    invoke-static {p1, p2}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 6
    new-instance p1, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->e:Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;

    .line 7
    new-instance p1, Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 8
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p2, 0x0

    const/4 v0, 0x2

    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->g:Landroidx/compose/runtime/e5;

    .line 9
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->h:Landroidx/compose/runtime/e5;

    .line 10
    new-instance p1, Landroidx/compose/foundation/lazy/staggeredgrid/a1$d;

    invoke-direct {p1, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$d;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->j:Landroidx/compose/ui/layout/b3;

    .line 11
    new-instance p1, Landroidx/compose/foundation/lazy/layout/e;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/e;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->k:Landroidx/compose/foundation/lazy/layout/e;

    .line 12
    new-instance p1, Landroidx/compose/foundation/lazy/layout/u;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/u;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->l:Landroidx/compose/foundation/lazy/layout/u;

    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->m:Z

    .line 14
    new-instance v1, Landroidx/compose/foundation/lazy/layout/t1;

    invoke-direct {v1, p3, p2, v0, p2}, Landroidx/compose/foundation/lazy/layout/t1;-><init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->n:Landroidx/compose/foundation/lazy/layout/t1;

    .line 15
    new-instance p3, Landroidx/compose/foundation/lazy/staggeredgrid/z0;

    invoke-direct {p3, p0}, Landroidx/compose/foundation/lazy/staggeredgrid/z0;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V

    invoke-static {p3}, Landroidx/compose/foundation/gestures/d5;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/b5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    const/4 p3, -0x1

    .line 16
    iput p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r:I

    .line 17
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s:Landroidx/collection/a2;

    .line 18
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->t:Landroidx/compose/foundation/interaction/j;

    .line 19
    new-instance p3, Landroidx/compose/foundation/lazy/layout/s1;

    invoke-direct {p3}, Landroidx/compose/foundation/lazy/layout/s1;-><init>()V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->u:Landroidx/compose/foundation/lazy/layout/s1;

    .line 20
    new-instance p3, Landroidx/compose/foundation/lazy/layout/k0;

    invoke-direct {p3}, Landroidx/compose/foundation/lazy/layout/k0;-><init>()V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->v:Landroidx/compose/foundation/lazy/layout/k0;

    .line 21
    invoke-static {p2, p1, p2}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->w:Landroidx/compose/runtime/e5;

    .line 22
    invoke-static {p2, p1, p2}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->x:Landroidx/compose/runtime/e5;

    .line 23
    new-instance p1, Landroidx/compose/foundation/lazy/layout/v1;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/v1;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    return-void
.end method

.method public static synthetic A(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/lazy/staggeredgrid/k0;ZZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->z(Landroidx/compose/foundation/lazy/staggeredgrid/k0;ZZ)V

    .line 9
    return-void
.end method

.method private final B()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->d()I

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-static {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->g(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)I

    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->c()I

    .line 22
    move-result v1

    .line 23
    mul-int/2addr v1, v0

    .line 24
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->N()I

    .line 27
    move-result v0

    .line 28
    div-int/2addr v1, v0

    .line 29
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->f()I

    .line 34
    move-result v0

    .line 35
    add-int/2addr v0, v1

    .line 36
    return v0
.end method

.method private final C(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)V
    .locals 13

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

    .line 4
    move-result-object p1

    .line 5
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r:I

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_5

    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Ljava/util/Collection;

    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_5

    .line 19
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 25
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->getIndex()I

    .line 28
    move-result v0

    .line 29
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 35
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->getIndex()I

    .line 38
    move-result p1

    .line 39
    iget v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r:I

    .line 41
    if-gt v0, v2, :cond_0

    .line 43
    if-gt v2, p1, :cond_0

    .line 45
    goto :goto_2

    .line 46
    :cond_0
    iput v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r:I

    .line 48
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s:Landroidx/collection/a2;

    .line 50
    iget-object v0, p1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 52
    iget-object p1, p1, Landroidx/collection/q0;->a:[J

    .line 54
    array-length v1, p1

    .line 55
    add-int/lit8 v1, v1, -0x2

    .line 57
    if-ltz v1, :cond_4

    .line 59
    const/4 v2, 0x0

    .line 60
    move v3, v2

    .line 61
    :goto_0
    aget-wide v4, p1, v3

    .line 63
    not-long v6, v4

    .line 64
    const/4 v8, 0x7

    .line 65
    shl-long/2addr v6, v8

    .line 66
    and-long/2addr v6, v4

    .line 67
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 72
    and-long/2addr v6, v8

    .line 73
    cmp-long v6, v6, v8

    .line 75
    if-eqz v6, :cond_3

    .line 77
    sub-int v6, v3, v1

    .line 79
    not-int v6, v6

    .line 80
    ushr-int/lit8 v6, v6, 0x1f

    .line 82
    const/16 v7, 0x8

    .line 84
    rsub-int/lit8 v6, v6, 0x8

    .line 86
    move v8, v2

    .line 87
    :goto_1
    if-ge v8, v6, :cond_2

    .line 89
    const-wide/16 v9, 0xff

    .line 91
    and-long/2addr v9, v4

    .line 92
    const-wide/16 v11, 0x80

    .line 94
    cmp-long v9, v9, v11

    .line 96
    if-gez v9, :cond_1

    .line 98
    shl-int/lit8 v9, v3, 0x3

    .line 100
    add-int/2addr v9, v8

    .line 101
    aget-object v9, v0, v9

    .line 103
    check-cast v9, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 105
    invoke-interface {v9}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 108
    :cond_1
    shr-long/2addr v4, v7

    .line 109
    add-int/lit8 v8, v8, 0x1

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    if-ne v6, v7, :cond_4

    .line 114
    :cond_3
    if-eq v3, v1, :cond_4

    .line 116
    add-int/lit8 v3, v3, 0x1

    .line 118
    goto :goto_0

    .line 119
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s:Landroidx/collection/a2;

    .line 121
    invoke-virtual {p1}, Landroidx/collection/a2;->P()V

    .line 124
    :cond_5
    :goto_2
    return-void
.end method

.method private final D(Landroidx/collection/s0;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s:Landroidx/collection/a2;

    .line 3
    iget-object v1, v0, Landroidx/collection/q0;->a:[J

    .line 5
    array-length v2, v1

    .line 6
    add-int/lit8 v2, v2, -0x2

    .line 8
    if-ltz v2, :cond_4

    .line 10
    const/4 v3, 0x0

    .line 11
    move v4, v3

    .line 12
    :goto_0
    aget-wide v5, v1, v4

    .line 14
    not-long v7, v5

    .line 15
    const/4 v9, 0x7

    .line 16
    shl-long/2addr v7, v9

    .line 17
    and-long/2addr v7, v5

    .line 18
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 23
    and-long/2addr v7, v9

    .line 24
    cmp-long v7, v7, v9

    .line 26
    if-eqz v7, :cond_3

    .line 28
    sub-int v7, v4, v2

    .line 30
    not-int v7, v7

    .line 31
    ushr-int/lit8 v7, v7, 0x1f

    .line 33
    const/16 v8, 0x8

    .line 35
    rsub-int/lit8 v7, v7, 0x8

    .line 37
    move v9, v3

    .line 38
    :goto_1
    if-ge v9, v7, :cond_2

    .line 40
    const-wide/16 v10, 0xff

    .line 42
    and-long/2addr v10, v5

    .line 43
    const-wide/16 v12, 0x80

    .line 45
    cmp-long v10, v10, v12

    .line 47
    if-gez v10, :cond_1

    .line 49
    shl-int/lit8 v10, v4, 0x3

    .line 51
    add-int/2addr v10, v9

    .line 52
    iget-object v11, v0, Landroidx/collection/q0;->b:[I

    .line 54
    aget v11, v11, v10

    .line 56
    iget-object v12, v0, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 58
    aget-object v12, v12, v10

    .line 60
    check-cast v12, Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 62
    invoke-virtual {p1, v11}, Landroidx/collection/s0;->d(I)Z

    .line 65
    move-result v11

    .line 66
    if-nez v11, :cond_0

    .line 68
    invoke-interface {v12}, Landroidx/compose/foundation/lazy/layout/t1$b;->cancel()V

    .line 71
    :cond_0
    if-nez v11, :cond_1

    .line 73
    invoke-virtual {v0, v10}, Landroidx/collection/a2;->h0(I)Ljava/lang/Object;

    .line 76
    :cond_1
    shr-long/2addr v5, v8

    .line 77
    add-int/lit8 v9, v9, 0x1

    .line 79
    goto :goto_1

    .line 80
    :cond_2
    if-ne v7, v8, :cond_4

    .line 82
    :cond_3
    if-eq v4, v2, :cond_4

    .line 84
    add-int/lit8 v4, v4, 0x1

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    return-void
.end method

.method private final E(II)[I
    .locals 7

    .prologue
    .line 1
    new-array v0, p2, [I

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 5
    invoke-interface {v1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->v()Landroidx/compose/foundation/lazy/staggeredgrid/w0;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->b(I)Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x6

    .line 24
    const/4 v5, 0x0

    .line 25
    move v1, p1

    .line 26
    invoke-static/range {v0 .. v5}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 32
    add-int v2, p1, p2

    .line 34
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;->d(I)V

    .line 37
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 39
    invoke-virtual {v1, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;->h(I)I

    .line 42
    move-result v1

    .line 43
    const/4 v2, -0x1

    .line 44
    const/4 v3, -0x2

    .line 45
    if-eq v1, v3, :cond_2

    .line 47
    if-eq v1, v2, :cond_2

    .line 49
    if-ltz v1, :cond_1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    const-string v4, "Expected positive lane number, got "

    .line 56
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    const-string v4, " instead."

    .line 64
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object v3

    .line 71
    invoke-static {v3}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 74
    :goto_0
    invoke-static {v1, p2}, Ljava/lang/Math;->min(II)I

    .line 77
    move-result v1

    .line 78
    :goto_1
    move v6, v1

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    const/4 v1, 0x0

    .line 81
    goto :goto_1

    .line 82
    :goto_2
    add-int/lit8 v1, v6, -0x1

    .line 84
    move v3, v1

    .line 85
    move v1, p1

    .line 86
    :goto_3
    if-ge v2, v3, :cond_4

    .line 88
    iget-object v4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 90
    invoke-virtual {v4, v1, v3}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;->f(II)I

    .line 93
    move-result v1

    .line 94
    aput v1, v0, v3

    .line 96
    if-ne v1, v2, :cond_3

    .line 98
    const/4 v1, -0x1

    .line 99
    const/4 v2, 0x0

    .line 100
    const/4 v4, 0x2

    .line 101
    const/4 v5, 0x0

    .line 102
    invoke-static/range {v0 .. v5}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    .line 105
    goto :goto_4

    .line 106
    :cond_3
    add-int/lit8 v3, v3, -0x1

    .line 108
    goto :goto_3

    .line 109
    :cond_4
    :goto_4
    aput p1, v0, v6

    .line 111
    :goto_5
    add-int/lit8 v6, v6, 0x1

    .line 113
    if-ge v6, p2, :cond_5

    .line 115
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 117
    invoke-virtual {v1, p1, v6}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;->e(II)I

    .line 120
    move-result p1

    .line 121
    aput p1, v0, v6

    .line 123
    goto :goto_5

    .line 124
    :cond_5
    return-object v0
.end method

.method private static U(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->e()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final d0(FLandroidx/compose/foundation/lazy/staggeredgrid/k0;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->m:Z

    .line 5
    if-eqz v1, :cond_b

    .line 7
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->i()Ljava/util/List;

    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_b

    .line 19
    const/4 v1, 0x0

    .line 20
    cmpg-float v1, p1, v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-gez v1, :cond_0

    .line 26
    move v1, v3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v1, v2

    .line 29
    :goto_0
    if-eqz v1, :cond_1

    .line 31
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->i()Ljava/util/List;

    .line 34
    move-result-object v4

    .line 35
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Landroidx/compose/foundation/lazy/staggeredgrid/n0;

    .line 41
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->getIndex()I

    .line 44
    move-result v4

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->i()Ljava/util/List;

    .line 49
    move-result-object v4

    .line 50
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Landroidx/compose/foundation/lazy/staggeredgrid/n0;

    .line 56
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/staggeredgrid/n0;->getIndex()I

    .line 59
    move-result v4

    .line 60
    :goto_1
    iget v5, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r:I

    .line 62
    if-ne v4, v5, :cond_2

    .line 64
    goto/16 :goto_b

    .line 66
    :cond_2
    iput v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r:I

    .line 68
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    .line 71
    move-result-object v5

    .line 72
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->u()Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->b()[I

    .line 79
    move-result-object v7

    .line 80
    array-length v7, v7

    .line 81
    move v8, v2

    .line 82
    :goto_2
    if-ge v8, v7, :cond_a

    .line 84
    if-eqz v1, :cond_3

    .line 86
    iget-object v9, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 88
    invoke-virtual {v9, v4, v8}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;->e(II)I

    .line 91
    move-result v4

    .line 92
    :goto_3
    move v10, v4

    .line 93
    goto :goto_4

    .line 94
    :cond_3
    iget-object v9, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 96
    invoke-virtual {v9, v4, v8}, Landroidx/compose/foundation/lazy/staggeredgrid/b0;->f(II)I

    .line 99
    move-result v4

    .line 100
    goto :goto_3

    .line 101
    :goto_4
    if-ltz v10, :cond_a

    .line 103
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->d()I

    .line 106
    move-result v4

    .line 107
    if-ge v10, v4, :cond_a

    .line 109
    invoke-virtual {v5, v10}, Landroidx/collection/s0;->d(I)Z

    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_4

    .line 115
    goto/16 :goto_a

    .line 117
    :cond_4
    invoke-virtual {v5, v10}, Landroidx/collection/b2;->U(I)V

    .line 120
    iget-object v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s:Landroidx/collection/a2;

    .line 122
    invoke-virtual {v4, v10}, Landroidx/collection/q0;->e(I)Z

    .line 125
    move-result v4

    .line 126
    if-eqz v4, :cond_5

    .line 128
    goto :goto_9

    .line 129
    :cond_5
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->v()Landroidx/compose/foundation/lazy/staggeredgrid/w0;

    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v4, v10}, Landroidx/compose/foundation/lazy/staggeredgrid/w0;->b(I)Z

    .line 136
    move-result v4

    .line 137
    if-eqz v4, :cond_6

    .line 139
    move v9, v2

    .line 140
    goto :goto_5

    .line 141
    :cond_6
    move v9, v8

    .line 142
    :goto_5
    if-eqz v4, :cond_7

    .line 144
    move v4, v7

    .line 145
    goto :goto_6

    .line 146
    :cond_7
    move v4, v3

    .line 147
    :goto_6
    if-ne v4, v3, :cond_8

    .line 149
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->b()[I

    .line 152
    move-result-object v4

    .line 153
    aget v4, v4, v9

    .line 155
    goto :goto_7

    .line 156
    :cond_8
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->a()[I

    .line 159
    move-result-object v11

    .line 160
    aget v11, v11, v9

    .line 162
    add-int/2addr v9, v4

    .line 163
    sub-int/2addr v9, v3

    .line 164
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->a()[I

    .line 167
    move-result-object v4

    .line 168
    aget v4, v4, v9

    .line 170
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->b()[I

    .line 173
    move-result-object v12

    .line 174
    aget v9, v12, v9

    .line 176
    add-int/2addr v4, v9

    .line 177
    sub-int/2addr v4, v11

    .line 178
    :goto_7
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 181
    move-result-object v9

    .line 182
    sget-object v11, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 184
    if-ne v9, v11, :cond_9

    .line 186
    sget-object v9, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 188
    invoke-virtual {v9, v4}, Landroidx/compose/ui/unit/c$a;->e(I)J

    .line 191
    move-result-wide v11

    .line 192
    goto :goto_8

    .line 193
    :cond_9
    sget-object v9, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 195
    invoke-virtual {v9, v4}, Landroidx/compose/ui/unit/c$a;->d(I)J

    .line 198
    move-result-wide v11

    .line 199
    :goto_8
    iget-object v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s:Landroidx/collection/a2;

    .line 201
    iget-object v9, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->n:Landroidx/compose/foundation/lazy/layout/t1;

    .line 203
    const/4 v14, 0x4

    .line 204
    const/4 v15, 0x0

    .line 205
    const/4 v13, 0x0

    .line 206
    invoke-static/range {v9 .. v15}, Landroidx/compose/foundation/lazy/layout/t1;->n(Landroidx/compose/foundation/lazy/layout/t1;IJLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t1$b;

    .line 209
    move-result-object v9

    .line 210
    invoke-virtual {v4, v10, v9}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 213
    :goto_9
    add-int/lit8 v8, v8, 0x1

    .line 215
    move v4, v10

    .line 216
    goto/16 :goto_2

    .line 218
    :cond_a
    :goto_a
    invoke-direct {v0, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->D(Landroidx/collection/s0;)V

    .line 221
    :cond_b
    :goto_b
    return-void
.end method

.method static synthetic e0(Landroidx/compose/foundation/lazy/staggeredgrid/a1;FLandroidx/compose/foundation/lazy/staggeredgrid/k0;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {p2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 13
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d0(FLandroidx/compose/foundation/lazy/staggeredgrid/k0;)V

    .line 16
    return-void
.end method

.method private final f0(F)F
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->g()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 12
    :cond_0
    cmpl-float v1, p1, v0

    .line 14
    if-lez v1, :cond_2

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->l()Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 22
    :cond_1
    return v0

    .line 23
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 25
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 28
    move-result v1

    .line 29
    const/high16 v2, 0x3f000000    # 0.5f

    .line 31
    cmpg-float v1, v1, v2

    .line 33
    if-gtz v1, :cond_3

    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string v1, "entered drag with non-zero pending scroll"

    .line 38
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 41
    :goto_0
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 43
    add-float/2addr v1, p1

    .line 44
    iput v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 46
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 49
    move-result v1

    .line 50
    cmpl-float v1, v1, v2

    .line 52
    if-lez v1, :cond_8

    .line 54
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 56
    invoke-static {v1}, Lkotlin/math/MathKt;->L0(F)I

    .line 59
    move-result v3

    .line 60
    iget-object v4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 62
    invoke-interface {v4}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 68
    iget-boolean v5, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->a:Z

    .line 70
    const/4 v6, 0x1

    .line 71
    xor-int/2addr v5, v6

    .line 72
    invoke-virtual {v4, v3, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->j(IZ)Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 75
    move-result-object v4

    .line 76
    const/4 v5, 0x0

    .line 77
    if-eqz v4, :cond_5

    .line 79
    iget-object v7, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->b:Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 81
    if-eqz v7, :cond_5

    .line 83
    invoke-virtual {v7, v3, v6}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->j(IZ)Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 86
    move-result-object v3

    .line 87
    if-eqz v3, :cond_4

    .line 89
    iput-object v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->b:Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    move-object v4, v5

    .line 93
    :cond_5
    :goto_1
    if-eqz v4, :cond_6

    .line 95
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->a:Z

    .line 97
    invoke-virtual {p0, v4, v3, v6}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->z(Landroidx/compose/foundation/lazy/staggeredgrid/k0;ZZ)V

    .line 100
    iget-object v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->w:Landroidx/compose/runtime/e5;

    .line 102
    invoke-static {v3}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 105
    iget v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 107
    sub-float/2addr v1, v3

    .line 108
    invoke-direct {p0, v1, v4}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d0(FLandroidx/compose/foundation/lazy/staggeredgrid/k0;)V

    .line 111
    goto :goto_2

    .line 112
    :cond_6
    iget-object v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->i:Landroidx/compose/ui/layout/a3;

    .line 114
    if-eqz v3, :cond_7

    .line 116
    invoke-interface {v3}, Landroidx/compose/ui/layout/a3;->j()V

    .line 119
    :cond_7
    iget v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 121
    sub-float/2addr v1, v3

    .line 122
    const/4 v3, 0x2

    .line 123
    invoke-static {p0, v1, v5, v3, v5}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->e0(Landroidx/compose/foundation/lazy/staggeredgrid/a1;FLandroidx/compose/foundation/lazy/staggeredgrid/k0;ILjava/lang/Object;)V

    .line 126
    :cond_8
    :goto_2
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 128
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 131
    move-result v1

    .line 132
    cmpg-float v1, v1, v2

    .line 134
    if-gtz v1, :cond_9

    .line 136
    return p1

    .line 137
    :cond_9
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 139
    sub-float/2addr p1, v1

    .line 140
    iput v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 142
    return p1
.end method

.method public static synthetic h0(Landroidx/compose/foundation/lazy/staggeredgrid/a1;IIILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->g0(II)V

    .line 9
    return-void
.end method

.method public static synthetic k0(Landroidx/compose/foundation/lazy/staggeredgrid/a1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->j0(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final l0(Landroidx/compose/foundation/lazy/staggeredgrid/a1;F)F
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f0(F)F

    .line 5
    move-result p0

    .line 6
    neg-float p0, p0

    .line 7
    return p0
.end method

.method private m0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private n0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static synthetic o(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->r(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Ljava/util/List;)Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->s(Ljava/util/List;)Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static q(Landroidx/compose/foundation/lazy/staggeredgrid/a1;F)F
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f0(F)F

    .line 5
    move-result p0

    .line 6
    neg-float p0, p0

    .line 7
    return p0
.end method

.method private static final r(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->d()[I

    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p1, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->g()[I

    .line 12
    move-result-object p1

    .line 13
    filled-new-array {p0, p1}, [[I

    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private static final s(Ljava/util/List;)Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v1

    .line 8
    check-cast v1, [I

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, [I

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, v1, p0, v2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>([I[ILandroidx/compose/foundation/lazy/layout/h3;)V

    .line 21
    return-object v0
.end method

.method public static final synthetic t(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->B()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic u(Landroidx/compose/foundation/lazy/staggeredgrid/a1;II)[I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->E(II)[I

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic v()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->B:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method

.method public static final synthetic w(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/ui/layout/a3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->i:Landroidx/compose/ui/layout/a3;

    .line 3
    return-void
.end method

.method public static synthetic y(Landroidx/compose/foundation/lazy/staggeredgrid/a1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->x(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final F()Landroidx/compose/foundation/lazy/staggeredgrid/k0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->b:Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 3
    return-object v0
.end method

.method public final G()Landroidx/compose/foundation/lazy/layout/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->k:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    return-object v0
.end method

.method public final H()Landroidx/compose/foundation/lazy/layout/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->l:Landroidx/compose/foundation/lazy/layout/u;

    .line 3
    return-object v0
.end method

.method public final I()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final J()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->f()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final K()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->a:Z

    .line 3
    return v0
.end method

.method public final L()Landroidx/compose/foundation/interaction/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->t:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final M()Landroidx/compose/foundation/lazy/layout/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/staggeredgrid/n0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->v:Landroidx/compose/foundation/lazy/layout/k0;

    .line 3
    return-object v0
.end method

.method public final N()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->u()Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->b()[I

    .line 16
    move-result-object v0

    .line 17
    array-length v0, v0

    .line 18
    return v0
.end method

.method public final O()Landroidx/compose/foundation/lazy/staggeredgrid/b0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->f:Landroidx/compose/foundation/lazy/staggeredgrid/b0;

    .line 3
    return-object v0
.end method

.method public final P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 9
    return-object v0
.end method

.method public final Q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->q:I

    .line 3
    return v0
.end method

.method public final R()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->x:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final S()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->t:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final T()Lkotlin/ranges/IntRange;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->e()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/n1;->c()Lkotlin/ranges/IntRange;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final V()Landroidx/compose/foundation/lazy/layout/s1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->u:Landroidx/compose/foundation/lazy/layout/s1;

    .line 3
    return-object v0
.end method

.method public final W()Landroidx/compose/runtime/e5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->w:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final X()Landroidx/compose/foundation/lazy/layout/t1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->n:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    return-object v0
.end method

.method public final Y()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->m:Z

    .line 3
    return v0
.end method

.method public final Z()Landroidx/compose/ui/layout/a3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->i:Landroidx/compose/ui/layout/a3;

    .line 3
    return-object v0
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a0()Landroidx/compose/ui/layout/b3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->j:Landroidx/compose/ui/layout/b3;

    .line 3
    return-object v0
.end method

.method public b(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/b5;->b(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final b0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/v1;->c()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/foundation/gestures/d4;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->e:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    iget-object p1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->b:Ljava/lang/Object;

    .line 53
    move-object p2, p1

    .line 54
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 56
    iget-object p1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->a:Ljava/lang/Object;

    .line 58
    check-cast p1, Landroidx/compose/foundation/z4;

    .line 60
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    iget-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 69
    invoke-interface {p3}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object p3

    .line 73
    invoke-static {}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->e()Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 76
    move-result-object v2

    .line 77
    if-ne p3, v2, :cond_4

    .line 79
    iget-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->k:Landroidx/compose/foundation/lazy/layout/e;

    .line 81
    iput-object p1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->a:Ljava/lang/Object;

    .line 83
    iput-object p2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->b:Ljava/lang/Object;

    .line 85
    iput v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->e:I

    .line 87
    invoke-virtual {p3, v0}, Landroidx/compose/foundation/lazy/layout/e;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    move-result-object p3

    .line 91
    if-ne p3, v1, :cond_4

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    :goto_1
    iget-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    .line 96
    const/4 v2, 0x0

    .line 97
    iput-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->a:Ljava/lang/Object;

    .line 99
    iput-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->b:Ljava/lang/Object;

    .line 101
    iput v3, v0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$f;->e:I

    .line 103
    invoke-interface {p3, p1, p2, v0}, Landroidx/compose/foundation/gestures/b5;->c(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v1, :cond_5

    .line 109
    :goto_2
    return-object v1

    .line 110
    :cond_5
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    return-object p1
.end method

.method public final c0()Landroidx/compose/foundation/lazy/staggeredgrid/q0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    return-object v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->g:Landroidx/compose/runtime/e5;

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

.method public final g0(II)V
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->n()Lkotlinx/coroutines/r0;

    .line 20
    move-result-object v1

    .line 21
    new-instance v4, Landroidx/compose/foundation/lazy/staggeredgrid/a1$e;

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$e;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Lkotlin/coroutines/Continuation;)V

    .line 27
    const/4 v2, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v5, 0x3

    .line 30
    const/4 v6, 0x0

    .line 31
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->q0(IIZ)V

    .line 38
    return-void
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final i0(Z)F
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_1

    .line 3
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->a:Z

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/v1;->c()F

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    iget p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 17
    return p1
.end method

.method public final j0(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/a1$h;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$h;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;IILkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v3, p3

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/b5;->i(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 18
    if-ne p1, p2, :cond_0

    .line 20
    return-object p1

    .line 21
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p1
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->o:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->k()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->h:Landroidx/compose/runtime/e5;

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

.method public n()Landroidx/compose/foundation/z5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->e:Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;

    .line 3
    return-object v0
.end method

.method public final o0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->q:I

    .line 3
    return-void
.end method

.method public final p0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->m:Z

    .line 3
    return-void
.end method

.method public final q0(IIZ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->c()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-ne v0, p1, :cond_1

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->f()I

    .line 15
    move-result v0

    .line 16
    if-eq v0, p2, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 22
    :goto_1
    if-eqz v0, :cond_2

    .line 24
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->v:Landroidx/compose/foundation/lazy/layout/k0;

    .line 26
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/k0;->p()V

    .line 29
    :cond_2
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 31
    invoke-interface {v2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 37
    invoke-static {v2, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->c(Landroidx/compose/foundation/lazy/staggeredgrid/c0;I)Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_5

    .line 43
    if-eqz v0, :cond_5

    .line 45
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 48
    move-result-object p1

    .line 49
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 51
    if-ne p1, v0, :cond_3

    .line 53
    invoke-interface {v3}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->c()J

    .line 56
    move-result-wide v3

    .line 57
    const-wide v5, 0xffffffffL

    .line 62
    and-long/2addr v3, v5

    .line 63
    :goto_2
    long-to-int p1, v3

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-interface {v3}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->c()J

    .line 68
    move-result-wide v3

    .line 69
    const/16 p1, 0x20

    .line 71
    shr-long/2addr v3, p1

    .line 72
    goto :goto_2

    .line 73
    :goto_3
    add-int/2addr p1, p2

    .line 74
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q()[I

    .line 77
    move-result-object p2

    .line 78
    array-length p2, p2

    .line 79
    new-array v0, p2, [I

    .line 81
    :goto_4
    if-ge v1, p2, :cond_4

    .line 83
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q()[I

    .line 86
    move-result-object v3

    .line 87
    aget v3, v3, v1

    .line 89
    add-int/2addr v3, p1

    .line 90
    aput v3, v0, v1

    .line 92
    add-int/lit8 v1, v1, 0x1

    .line 94
    goto :goto_4

    .line 95
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 97
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->m([I)V

    .line 100
    goto :goto_5

    .line 101
    :cond_5
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 103
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->h(II)V

    .line 106
    :goto_5
    if-eqz p3, :cond_7

    .line 108
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->i:Landroidx/compose/ui/layout/a3;

    .line 110
    if-eqz p1, :cond_6

    .line 112
    invoke-interface {p1}, Landroidx/compose/ui/layout/a3;->j()V

    .line 115
    :cond_6
    return-void

    .line 116
    :cond_7
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->x:Landroidx/compose/runtime/e5;

    .line 118
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 121
    return-void
.end method

.method public final r0(Landroidx/compose/foundation/lazy/layout/t0;[I)[I
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/layout/t0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->n(Landroidx/compose/foundation/lazy/layout/t0;[I)[I

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final x(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    move-object v5, v1

    .line 8
    check-cast v5, Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 10
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->u()Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/v0;->b()[I

    .line 17
    move-result-object v1

    .line 18
    array-length v1, v1

    .line 19
    mul-int/lit8 v4, v1, 0x64

    .line 21
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/a1$c;

    .line 23
    const/4 v6, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move v3, p2

    .line 26
    move-object v0, v2

    .line 27
    move v2, p1

    .line 28
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/lazy/staggeredgrid/a1$c;-><init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;IIILandroidx/compose/foundation/lazy/staggeredgrid/k0;Lkotlin/coroutines/Continuation;)V

    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v1, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    move-object v3, p3

    .line 35
    move-object v2, v0

    .line 36
    move-object v0, p0

    .line 37
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/b5;->i(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object v1

    .line 41
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 43
    if-ne v1, v0, :cond_0

    .line 45
    return-object v1

    .line 46
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object v0
.end method

.method public final z(Landroidx/compose/foundation/lazy/staggeredgrid/k0;ZZ)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/lazy/staggeredgrid/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p2, :cond_2

    .line 3
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->a:Z

    .line 5
    if-eqz v0, :cond_2

    .line 7
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->b:Landroidx/compose/foundation/lazy/staggeredgrid/k0;

    .line 9
    sget-object p2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 11
    invoke-virtual {p2}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 14
    move-result-object p3

    .line 15
    if-eqz p3, :cond_0

    .line 17
    invoke-virtual {p3}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-virtual {p2, p3}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 26
    move-result-object v1

    .line 27
    :try_start_0
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 29
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/v1;->d()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->p()[I

    .line 38
    move-result-object v2

    .line 39
    iget-object v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 41
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->d()[I

    .line 44
    move-result-object v3

    .line 45
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([I[I)Z

    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_1

    .line 51
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q()[I

    .line 54
    move-result-object p1

    .line 55
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 57
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->g()[I

    .line 60
    move-result-object v2

    .line 61
    invoke-static {p1, v2}, Ljava/util/Arrays;->equals([I[I)Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_1

    .line 67
    iget-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 69
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/v1;->f()V

    .line 72
    goto :goto_1

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    goto :goto_2

    .line 75
    :cond_1
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    invoke-virtual {p2, p3, v1, v0}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 80
    return-void

    .line 81
    :goto_2
    invoke-virtual {p2, p3, v1, v0}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 84
    throw p1

    .line 85
    :cond_2
    const/4 v0, 0x1

    .line 86
    if-eqz p2, :cond_3

    .line 88
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->a:Z

    .line 90
    :cond_3
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 92
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->m()F

    .line 95
    move-result v2

    .line 96
    sub-float/2addr v1, v2

    .line 97
    iput v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->p:F

    .line 99
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->d:Landroidx/compose/runtime/e5;

    .line 101
    invoke-interface {v1, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 104
    if-eqz p3, :cond_4

    .line 106
    iget-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 108
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->q()[I

    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {p3, v1}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->m([I)V

    .line 115
    goto :goto_3

    .line 116
    :cond_4
    iget-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->c:Landroidx/compose/foundation/lazy/staggeredgrid/q0;

    .line 118
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/q0;->l(Landroidx/compose/foundation/lazy/staggeredgrid/k0;)V

    .line 121
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->C(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)V

    .line 124
    :goto_3
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->k()Z

    .line 127
    move-result p3

    .line 128
    invoke-direct {p0, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->m0(Z)V

    .line 131
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->l()Z

    .line 134
    move-result p3

    .line 135
    invoke-direct {p0, p3}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->n0(Z)V

    .line 138
    if-eqz p2, :cond_5

    .line 140
    iget-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 142
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->t()F

    .line 145
    move-result p3

    .line 146
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->o()Landroidx/compose/ui/unit/e;

    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/staggeredgrid/k0;->n()Lkotlinx/coroutines/r0;

    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p2, p3, v1, p1}, Landroidx/compose/foundation/lazy/layout/v1;->g(FLandroidx/compose/ui/unit/e;Lkotlinx/coroutines/r0;)V

    .line 157
    :cond_5
    iget p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->q:I

    .line 159
    add-int/2addr p1, v0

    .line 160
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->q:I

    .line 162
    return-void
.end method
