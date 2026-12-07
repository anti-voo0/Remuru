.class public final Landroidx/compose/foundation/lazy/grid/y1;
.super Ljava/lang/Object;
.source "LazyGridState.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/b5;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/grid/y1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,772:1\n85#2:773\n85#2:774\n117#2,2:775\n85#2:777\n117#2,2:778\n51#3,4:780\n1#4:784\n614#5,7:785\n614#5,7:792\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n*L\n415#1:773\n506#1:774\n506#1:775,2\n509#1:777\n509#1:778,2\n530#1:780,4\n632#1:785,7\n319#1:792,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00fe\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0002\u0090\u0001\u0008\u0007\u0018\u0000 \u00ca\u00012\u00020\u0001:\u00019B\'\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B%\u0008\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u000bB\u001d\u0008\u0016\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J$\u0010\u0018\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u000cJ\'\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJA\u0010\'\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\'\u0010&\u001a#\u0008\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130#\u0012\u0006\u0012\u0004\u0018\u00010$0!\u00a2\u0006\u0002\u0008%H\u0096@\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008,\u0010*J$\u0010-\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u0008-\u0010\u0019J)\u00102\u001a\u00020\u00132\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001b2\u0008\u0008\u0002\u00101\u001a\u00020\u001bH\u0000\u00a2\u0006\u0004\u00082\u00103J\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u00087\u00108R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<R$\u0010@\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001b8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008)\u0010;\u001a\u0004\u0008>\u0010?R(\u0010D\u001a\u0004\u0018\u00010.2\u0008\u0010=\u001a\u0004\u0018\u00010.8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008\'\u0010A\u001a\u0004\u0008B\u0010CR\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010;R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u001a\u0010N\u001a\u0008\u0012\u0004\u0012\u00020.0K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u001a\u0010T\u001a\u00020O8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010SR$\u0010X\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u000f8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008U\u0010B\u001a\u0004\u0008V\u0010WR\u0014\u0010[\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010ZR$\u0010_\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00028\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008\\\u0010]\u001a\u0004\u0008^\u0010\u000eR\"\u0010d\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010;\u001a\u0004\u0008a\u0010?\"\u0004\u0008b\u0010cR(\u0010j\u001a\u0004\u0018\u00010e2\u0008\u0010=\u001a\u0004\u0018\u00010e8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008f\u0010g\u001a\u0004\u0008h\u0010iR\u001a\u0010p\u001a\u00020k8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008l\u0010m\u001a\u0004\u0008n\u0010oR\u001a\u0010v\u001a\u00020q8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008r\u0010s\u001a\u0004\u0008t\u0010uR \u0010}\u001a\u0008\u0012\u0004\u0012\u00020x0w8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008y\u0010z\u001a\u0004\u0008{\u0010|R\u001e\u0010\u0083\u0001\u001a\u00020~8\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u007f\u0010\u0080\u0001\u001a\u0006\u0008\u0081\u0001\u0010\u0082\u0001R(\u0010\u008b\u0001\u001a\u00030\u0084\u00018\u0000X\u0080\u0004\u00a2\u0006\u0018\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001\u0012\u0006\u0008\u0089\u0001\u0010\u008a\u0001\u001a\u0006\u0008\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0091\u0001\u0010\u0092\u0001R \u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001R\u001f\u0010\u009e\u0001\u001a\u00030\u009a\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u009b\u0001\u0010M\u001a\u0006\u0008\u009c\u0001\u0010\u009d\u0001R\u001f\u0010\u00a1\u0001\u001a\u00030\u009a\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u009f\u0001\u0010M\u001a\u0006\u0008\u00a0\u0001\u0010\u009d\u0001R/\u0010\u00a5\u0001\u001a\u00020\u001b2\u0007\u0010\u00a2\u0001\u001a\u00020\u001b8V@RX\u0096\u008e\u0002\u00a2\u0006\u0014\n\u0005\u0008\u00a3\u0001\u0010M\u001a\u0004\u0008P\u0010?\"\u0005\u0008\u00a4\u0001\u0010cR/\u0010\u00a8\u0001\u001a\u00020\u001b2\u0007\u0010\u00a2\u0001\u001a\u00020\u001b8V@RX\u0096\u008e\u0002\u00a2\u0006\u0014\n\u0005\u0008\u00a6\u0001\u0010M\u001a\u0004\u0008f\u0010?\"\u0005\u0008\u00a7\u0001\u0010cR\u0018\u0010\u00ac\u0001\u001a\u00030\u00a9\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R\u0016\u0010\u00ae\u0001\u001a\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ad\u0001\u0010\u000eR\u0012\u0010\u0003\u001a\u00020\u00028G\u00a2\u0006\u0007\u001a\u0005\u0008\u00af\u0001\u0010\u000eR\u0012\u0010\u0004\u001a\u00020\u00028G\u00a2\u0006\u0007\u001a\u0005\u0008\u00b0\u0001\u0010\u000eR\u0013\u0010\u0012\u001a\u00020\u00118G\u00a2\u0006\u0008\u001a\u0006\u0008\u00b1\u0001\u0010\u00b2\u0001R\u0015\u0010\u00b6\u0001\u001a\u00030\u00b3\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001R\u0016\u0010\u00b8\u0001\u001a\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b7\u0001\u0010\u000eR\u0017\u0010\u00bb\u0001\u001a\u00030\u00b9\u00018@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008]\u0010\u00ba\u0001R!\u0010\u00c1\u0001\u001a\u00030\u00bc\u00018@X\u0080\u0084\u0002\u00a2\u0006\u0010\u001a\u0006\u0008\u00bd\u0001\u0010\u00be\u0001*\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001R\u0015\u0010\u00c2\u0001\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010?R\u0015\u0010\u00c3\u0001\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008`\u0010?R\u0015\u0010\u00c4\u0001\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010?R\u0019\u0010\u00c7\u0001\u001a\u0005\u0018\u00010\u00c5\u00018VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008r\u0010\u00c6\u0001R\u0016\u0010\u00c9\u0001\u001a\u00020\u000f8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00c8\u0001\u0010W\u00a8\u0006\u00cb\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/y1;",
        "Landroidx/compose/foundation/gestures/b5;",
        "",
        "firstVisibleItemIndex",
        "firstVisibleItemScrollOffset",
        "Landroidx/compose/foundation/lazy/grid/e1;",
        "prefetchStrategy",
        "<init>",
        "(IILandroidx/compose/foundation/lazy/grid/e1;)V",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "cacheWindow",
        "(Landroidx/compose/foundation/lazy/layout/b0;II)V",
        "(II)V",
        "E",
        "()I",
        "",
        "delta",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "layoutInfo",
        "",
        "g0",
        "(FLandroidx/compose/foundation/lazy/grid/o0;)V",
        "index",
        "scrollOffset",
        "l0",
        "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "j0",
        "",
        "forceRemeasure",
        "r0",
        "(IIZ)V",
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
        "b",
        "(F)F",
        "distance",
        "h0",
        "A",
        "Landroidx/compose/foundation/lazy/grid/v0;",
        "result",
        "isLookingAhead",
        "visibleItemsStayedTheSame",
        "C",
        "(Landroidx/compose/foundation/lazy/grid/v0;ZZ)V",
        "Landroidx/compose/foundation/lazy/grid/z;",
        "itemProvider",
        "firstItemIndex",
        "s0",
        "(Landroidx/compose/foundation/lazy/grid/z;I)I",
        "a",
        "Landroidx/compose/foundation/lazy/grid/e1;",
        "Z",
        "()Landroidx/compose/foundation/lazy/grid/e1;",
        "value",
        "L",
        "()Z",
        "hasLookaheadOccurred",
        "Landroidx/compose/foundation/lazy/grid/v0;",
        "F",
        "()Landroidx/compose/foundation/lazy/grid/v0;",
        "approachLayoutInfo",
        "d",
        "executeRequestsInHighPriorityMode",
        "Landroidx/compose/foundation/lazy/grid/i1;",
        "e",
        "Landroidx/compose/foundation/lazy/grid/i1;",
        "scrollPosition",
        "Landroidx/compose/runtime/e5;",
        "f",
        "Landroidx/compose/runtime/e5;",
        "layoutInfoState",
        "Landroidx/compose/foundation/interaction/j;",
        "g",
        "Landroidx/compose/foundation/interaction/j;",
        "N",
        "()Landroidx/compose/foundation/interaction/j;",
        "internalInteractionSource",
        "h",
        "e0",
        "()F",
        "scrollToBeConsumed",
        "i",
        "Landroidx/compose/foundation/gestures/b5;",
        "scrollableState",
        "j",
        "I",
        "T",
        "numMeasurePasses",
        "k",
        "a0",
        "q0",
        "(Z)V",
        "prefetchingEnabled",
        "Landroidx/compose/ui/layout/a3;",
        "l",
        "Landroidx/compose/ui/layout/a3;",
        "b0",
        "()Landroidx/compose/ui/layout/a3;",
        "remeasurement",
        "Landroidx/compose/ui/layout/b3;",
        "m",
        "Landroidx/compose/ui/layout/b3;",
        "c0",
        "()Landroidx/compose/ui/layout/b3;",
        "remeasurementModifier",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "n",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "G",
        "()Landroidx/compose/foundation/lazy/layout/e;",
        "awaitLayoutModifier",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "Landroidx/compose/foundation/lazy/grid/w0;",
        "o",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "O",
        "()Landroidx/compose/foundation/lazy/layout/k0;",
        "itemAnimator",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "p",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "H",
        "()Landroidx/compose/foundation/lazy/layout/u;",
        "beyondBoundsInfo",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "q",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "X",
        "()Landroidx/compose/foundation/lazy/layout/t1;",
        "Y",
        "()V",
        "prefetchState",
        "Landroidx/compose/foundation/lazy/grid/d1;",
        "r",
        "Landroidx/compose/foundation/lazy/grid/d1;",
        "prefetchScope",
        "androidx/compose/foundation/lazy/grid/y1$b",
        "s",
        "Landroidx/compose/foundation/lazy/grid/y1$b;",
        "_scrollIndicatorState",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "t",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "V",
        "()Landroidx/compose/foundation/lazy/layout/s1;",
        "pinnedItems",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "u",
        "W",
        "()Landroidx/compose/runtime/e5;",
        "placementScopeInvalidator",
        "v",
        "Q",
        "measurementScopeInvalidator",
        "<set-?>",
        "w",
        "p0",
        "canScrollForward",
        "x",
        "o0",
        "canScrollBackward",
        "Landroidx/compose/foundation/lazy/layout/v1;",
        "y",
        "Landroidx/compose/foundation/lazy/layout/v1;",
        "_lazyLayoutScrollDeltaBetweenPasses",
        "U",
        "numOfItemsToTeleport",
        "J",
        "K",
        "P",
        "()Landroidx/compose/foundation/lazy/grid/o0;",
        "Landroidx/compose/foundation/interaction/h;",
        "M",
        "()Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "f0",
        "slotsPerLine",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/ranges/IntRange;",
        "R",
        "()Lkotlin/ranges/IntRange;",
        "getNearestRange$foundation$delegate",
        "(Landroidx/compose/foundation/lazy/grid/y1;)Ljava/lang/Object;",
        "nearestRange",
        "isScrollInProgress",
        "lastScrolledForward",
        "lastScrolledBackward",
        "Landroidx/compose/foundation/z5;",
        "()Landroidx/compose/foundation/z5;",
        "scrollIndicatorState",
        "d0",
        "scrollDeltaBetweenPasses",
        "z",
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
        "SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,772:1\n85#2:773\n85#2:774\n117#2,2:775\n85#2:777\n117#2,2:778\n51#3,4:780\n1#4:784\n614#5,7:785\n614#5,7:792\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n*L\n415#1:773\n506#1:774\n506#1:775,2\n509#1:777\n509#1:778,2\n530#1:780,4\n632#1:785,7\n319#1:792,7\n*E\n"
    }
.end annotation


# static fields
.field public static final A:I

.field private static final B:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/foundation/lazy/grid/y1;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final z:Landroidx/compose/foundation/lazy/grid/y1$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/grid/e1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z

.field private c:Landroidx/compose/foundation/lazy/grid/v0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Z

.field private final e:Landroidx/compose/foundation/lazy/grid/i1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/lazy/grid/v0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:F

.field private final i:Landroidx/compose/foundation/gestures/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:I

.field private k:Z

.field private l:Landroidx/compose/ui/layout/a3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final m:Landroidx/compose/ui/layout/b3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/foundation/lazy/layout/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/foundation/lazy/layout/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/compose/foundation/lazy/layout/t1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/foundation/lazy/grid/d1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/foundation/lazy/grid/y1$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/lazy/layout/s1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/runtime/e5;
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

.field private final v:Landroidx/compose/runtime/e5;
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

.field private final w:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final x:Landroidx/compose/runtime/e5;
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
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/grid/y1;->z:Landroidx/compose/foundation/lazy/grid/y1$a;

    .line 8
    new-instance v0, Landroidx/compose/foundation/lazy/grid/s1;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/foundation/lazy/grid/t1;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/foundation/lazy/grid/y1;->B:Landroidx/compose/runtime/saveable/d0;

    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 6
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 3

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/lazy/grid/f1;->b(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/grid/e1;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V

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

    .line 27
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(II)V

    return-void
.end method

.method public constructor <init>(IILandroidx/compose/foundation/lazy/grid/e1;)V
    .locals 1
    .param p3    # Landroidx/compose/foundation/lazy/grid/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->a:Landroidx/compose/foundation/lazy/grid/e1;

    .line 4
    new-instance v0, Landroidx/compose/foundation/lazy/grid/i1;

    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/lazy/grid/i1;-><init>(II)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 5
    invoke-static {}, Landroidx/compose/foundation/lazy/grid/f2;->h()Landroidx/compose/foundation/lazy/grid/v0;

    move-result-object p2

    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    move-result-object v0

    invoke-static {p2, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/y1;->g:Landroidx/compose/foundation/interaction/j;

    .line 7
    new-instance p2, Landroidx/compose/foundation/lazy/grid/q1;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/lazy/grid/q1;-><init>(Landroidx/compose/foundation/lazy/grid/y1;)V

    invoke-static {p2}, Landroidx/compose/foundation/gestures/d5;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/grid/y1;->k:Z

    .line 9
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1$e;

    invoke-direct {v0, p0}, Landroidx/compose/foundation/lazy/grid/y1$e;-><init>(Landroidx/compose/foundation/lazy/grid/y1;)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->m:Landroidx/compose/ui/layout/b3;

    .line 10
    new-instance v0, Landroidx/compose/foundation/lazy/layout/e;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/e;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->n:Landroidx/compose/foundation/lazy/layout/e;

    .line 11
    new-instance v0, Landroidx/compose/foundation/lazy/layout/k0;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/k0;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->o:Landroidx/compose/foundation/lazy/layout/k0;

    .line 12
    new-instance v0, Landroidx/compose/foundation/lazy/layout/u;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/u;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->p:Landroidx/compose/foundation/lazy/layout/u;

    .line 13
    new-instance v0, Landroidx/compose/foundation/lazy/layout/t1;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, Landroidx/compose/foundation/lazy/grid/r1;

    invoke-direct {p3, p0, p1}, Landroidx/compose/foundation/lazy/grid/r1;-><init>(Landroidx/compose/foundation/lazy/grid/y1;I)V

    const/4 p1, 0x0

    invoke-direct {v0, p1, p3}, Landroidx/compose/foundation/lazy/layout/t1;-><init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->q:Landroidx/compose/foundation/lazy/layout/t1;

    .line 14
    new-instance p3, Landroidx/compose/foundation/lazy/grid/y1$d;

    invoke-direct {p3, p0}, Landroidx/compose/foundation/lazy/grid/y1$d;-><init>(Landroidx/compose/foundation/lazy/grid/y1;)V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->r:Landroidx/compose/foundation/lazy/grid/d1;

    .line 15
    new-instance p3, Landroidx/compose/foundation/lazy/grid/y1$b;

    invoke-direct {p3, p0}, Landroidx/compose/foundation/lazy/grid/y1$b;-><init>(Landroidx/compose/foundation/lazy/grid/y1;)V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->s:Landroidx/compose/foundation/lazy/grid/y1$b;

    .line 16
    new-instance p3, Landroidx/compose/foundation/lazy/layout/s1;

    invoke-direct {p3}, Landroidx/compose/foundation/lazy/layout/s1;-><init>()V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->t:Landroidx/compose/foundation/lazy/layout/s1;

    .line 17
    invoke-static {p1, p2, p1}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->u:Landroidx/compose/runtime/e5;

    .line 18
    invoke-static {p1, p2, p1}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/y1;->v:Landroidx/compose/runtime/e5;

    .line 19
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 p3, 0x2

    invoke-static {p2, p1, p3, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->w:Landroidx/compose/runtime/e5;

    .line 20
    invoke-static {p2, p1, p3, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->x:Landroidx/compose/runtime/e5;

    .line 21
    new-instance p1, Landroidx/compose/foundation/lazy/layout/v1;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/v1;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    return-void
.end method

.method public synthetic constructor <init>(IILandroidx/compose/foundation/lazy/grid/e1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    const/4 p3, 0x0

    const/4 p4, 0x1

    .line 22
    invoke-static {v0, p4, p3}, Landroidx/compose/foundation/lazy/grid/f1;->b(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/grid/e1;

    move-result-object p3

    .line 23
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/b0;II)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 25
    new-instance v0, Landroidx/compose/foundation/lazy/grid/g;

    invoke-direct {v0, p1}, Landroidx/compose/foundation/lazy/grid/g;-><init>(Landroidx/compose/foundation/lazy/layout/b0;)V

    .line 26
    invoke-direct {p0, p2, p3, v0}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/b0;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move p3, v0

    .line 24
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(Landroidx/compose/foundation/lazy/layout/b0;II)V

    return-void
.end method

.method public static synthetic B(Landroidx/compose/foundation/lazy/grid/y1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/y1;->A(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic D(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/lazy/grid/v0;ZZILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/y1;->C(Landroidx/compose/foundation/lazy/grid/v0;ZZ)V

    .line 9
    return-void
.end method

.method private final E()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/p0;->d(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/p0;->b(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 12
    move-result v0

    .line 13
    mul-int/2addr v0, v1

    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 16
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/i1;->c()I

    .line 19
    move-result v1

    .line 20
    add-int/2addr v1, v0

    .line 21
    return v1
.end method

.method private static S(Landroidx/compose/foundation/lazy/grid/y1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i1;->b()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final U()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/y1;->f0()I

    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x64

    .line 7
    return v0
.end method

.method public static synthetic Y()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final g0(FLandroidx/compose/foundation/lazy/grid/o0;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->k:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->a:Landroidx/compose/foundation/lazy/grid/e1;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->r:Landroidx/compose/foundation/lazy/grid/d1;

    .line 9
    invoke-interface {v0, v1, p1, p2}, Landroidx/compose/foundation/lazy/grid/e1;->d(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V

    .line 12
    :cond_0
    return-void
.end method

.method private static final i0(Landroidx/compose/foundation/lazy/grid/y1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/grid/y1;->a:Landroidx/compose/foundation/lazy/grid/e1;

    .line 3
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 14
    move-result-object v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 24
    invoke-interface {p0, p2, p1}, Landroidx/compose/foundation/lazy/grid/e1;->a(Landroidx/compose/foundation/lazy/layout/z2;I)V

    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p0
.end method

.method public static synthetic k0(Landroidx/compose/foundation/lazy/grid/y1;IIILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;->j0(II)V

    .line 9
    return-void
.end method

.method public static synthetic m0(Landroidx/compose/foundation/lazy/grid/y1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/y1;->l0(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final n0(Landroidx/compose/foundation/lazy/grid/y1;F)F
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/lazy/grid/y1;->h0(F)F

    .line 5
    move-result p0

    .line 6
    neg-float p0, p0

    .line 7
    return p0
.end method

.method public static synthetic o(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/grid/y1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/grid/y1;->s(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/grid/y1;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private o0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->x:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static synthetic p(Landroidx/compose/foundation/lazy/grid/y1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1;->i0(Landroidx/compose/foundation/lazy/grid/y1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private p0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->w:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static q(Landroidx/compose/foundation/lazy/grid/y1;F)F
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/lazy/grid/y1;->h0(F)F

    .line 5
    move-result p0

    .line 6
    neg-float p0, p0

    .line 7
    return p0
.end method

.method public static synthetic r(Ljava/util/List;)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/lazy/grid/y1;->t(Ljava/util/List;)Landroidx/compose/foundation/lazy/grid/y1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final s(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/grid/y1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/i1;->a()I

    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p0

    .line 11
    iget-object p1, p1, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/i1;->c()I

    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    move-result-object p1

    .line 21
    filled-new-array {p0, p1}, [Ljava/lang/Integer;

    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static final t(Ljava/util/List;)Landroidx/compose/foundation/lazy/grid/y1;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljava/lang/Number;

    .line 10
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/Number;

    .line 21
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 24
    move-result p0

    .line 25
    invoke-direct {v0, v1, p0}, Landroidx/compose/foundation/lazy/grid/y1;-><init>(II)V

    .line 28
    return-object v0
.end method

.method public static final synthetic u(Landroidx/compose/foundation/lazy/grid/y1;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/y1;->E()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic v(Landroidx/compose/foundation/lazy/grid/y1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/lazy/grid/y1;->d:Z

    .line 3
    return p0
.end method

.method public static final synthetic w(Landroidx/compose/foundation/lazy/grid/y1;)Landroidx/compose/runtime/e5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 3
    return-object p0
.end method

.method public static final synthetic x(Landroidx/compose/foundation/lazy/grid/y1;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/grid/y1;->U()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic y()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/lazy/grid/y1;->B:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method

.method public static final synthetic z(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/ui/layout/a3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->l:Landroidx/compose/ui/layout/a3;

    .line 3
    return-void
.end method


# virtual methods
.method public final A(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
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
    new-instance v2, Landroidx/compose/foundation/lazy/grid/y1$c;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/grid/y1$c;-><init>(Landroidx/compose/foundation/lazy/grid/y1;IILkotlin/coroutines/Continuation;)V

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

.method public final C(Landroidx/compose/foundation/lazy/grid/v0;ZZ)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/lazy/grid/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->q:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->i()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/lazy/layout/t1;->q(I)V

    .line 14
    if-nez p2, :cond_2

    .line 16
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->b:Z

    .line 18
    if-eqz v0, :cond_2

    .line 20
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->c:Landroidx/compose/foundation/lazy/grid/v0;

    .line 22
    sget-object p2, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 24
    invoke-virtual {p2}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 27
    move-result-object p3

    .line 28
    if-eqz p3, :cond_0

    .line 30
    invoke-virtual {p3}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :goto_0
    invoke-virtual {p2, p3}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 39
    move-result-object v1

    .line 40
    :try_start_0
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/y1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 42
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/v1;->d()Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->s()I

    .line 51
    move-result v2

    .line 52
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 54
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/grid/i1;->c()I

    .line 57
    move-result v3

    .line 58
    if-ne v2, v3, :cond_1

    .line 60
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->r()Landroidx/compose/foundation/lazy/grid/z0;

    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_1

    .line 66
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_1

    .line 72
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->Fc([Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroidx/compose/foundation/lazy/grid/w0;

    .line 78
    if-eqz p1, :cond_1

    .line 80
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/w0;->getIndex()I

    .line 83
    move-result p1

    .line 84
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 86
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/grid/i1;->a()I

    .line 89
    move-result v2

    .line 90
    if-ne p1, v2, :cond_1

    .line 92
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 94
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/v1;->f()V

    .line 97
    goto :goto_1

    .line 98
    :catchall_0
    move-exception p1

    .line 99
    goto :goto_2

    .line 100
    :cond_1
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    invoke-virtual {p2, p3, v1, v0}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 105
    return-void

    .line 106
    :goto_2
    invoke-virtual {p2, p3, v1, v0}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 109
    throw p1

    .line 110
    :cond_2
    const/4 v0, 0x1

    .line 111
    if-eqz p2, :cond_3

    .line 113
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->b:Z

    .line 115
    :cond_3
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 117
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->o()F

    .line 120
    move-result v2

    .line 121
    sub-float/2addr v1, v2

    .line 122
    iput v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 124
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 126
    invoke-interface {v1, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 129
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->m()Z

    .line 132
    move-result v1

    .line 133
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/grid/y1;->o0(Z)V

    .line 136
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->n()Z

    .line 139
    move-result v1

    .line 140
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/grid/y1;->p0(Z)V

    .line 143
    if-eqz p3, :cond_4

    .line 145
    iget-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 147
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->s()I

    .line 150
    move-result v1

    .line 151
    invoke-virtual {p3, v1}, Landroidx/compose/foundation/lazy/grid/i1;->i(I)V

    .line 154
    goto :goto_3

    .line 155
    :cond_4
    iget-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 157
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/lazy/grid/i1;->h(Landroidx/compose/foundation/lazy/grid/v0;)V

    .line 160
    iget-boolean p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->k:Z

    .line 162
    if-eqz p3, :cond_5

    .line 164
    iget-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->a:Landroidx/compose/foundation/lazy/grid/e1;

    .line 166
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->r:Landroidx/compose/foundation/lazy/grid/d1;

    .line 168
    invoke-interface {p3, v1, p1}, Landroidx/compose/foundation/lazy/grid/e1;->f(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V

    .line 171
    :cond_5
    :goto_3
    if-eqz p2, :cond_6

    .line 173
    iget-object p2, p0, Landroidx/compose/foundation/lazy/grid/y1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 175
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->z()F

    .line 178
    move-result p3

    .line 179
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->q()Landroidx/compose/ui/unit/e;

    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/v0;->p()Lkotlinx/coroutines/r0;

    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p2, p3, v1, p1}, Landroidx/compose/foundation/lazy/layout/v1;->g(FLandroidx/compose/ui/unit/e;Lkotlinx/coroutines/r0;)V

    .line 190
    :cond_6
    iget p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->j:I

    .line 192
    add-int/2addr p1, v0

    .line 193
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->j:I

    .line 195
    return-void
.end method

.method public final F()Landroidx/compose/foundation/lazy/grid/v0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->c:Landroidx/compose/foundation/lazy/grid/v0;

    .line 3
    return-object v0
.end method

.method public final G()Landroidx/compose/foundation/lazy/layout/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->n:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    return-object v0
.end method

.method public final H()Landroidx/compose/foundation/lazy/layout/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->p:Landroidx/compose/foundation/lazy/layout/u;

    .line 3
    return-object v0
.end method

.method public final I()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/v0;->q()Landroidx/compose/ui/unit/e;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final J()I
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/i1;->a()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final K()I
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/i1;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final L()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->b:Z

    .line 3
    return v0
.end method

.method public final M()Landroidx/compose/foundation/interaction/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->g:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final N()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->g:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final O()Landroidx/compose/foundation/lazy/layout/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->o:Landroidx/compose/foundation/lazy/layout/k0;

    .line 3
    return-object v0
.end method

.method public final P()Landroidx/compose/foundation/lazy/grid/o0;
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/grid/o0;

    .line 9
    return-object v0
.end method

.method public final Q()Landroidx/compose/runtime/e5;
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->v:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final R()Lkotlin/ranges/IntRange;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/i1;->b()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/n1;->c()Lkotlin/ranges/IntRange;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final T()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->j:I

    .line 3
    return v0
.end method

.method public final V()Landroidx/compose/foundation/lazy/layout/s1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->t:Landroidx/compose/foundation/lazy/layout/s1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->u:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final X()Landroidx/compose/foundation/lazy/layout/t1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->q:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    return-object v0
.end method

.method public final Z()Landroidx/compose/foundation/lazy/grid/e1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->a:Landroidx/compose/foundation/lazy/grid/e1;

    .line 3
    return-object v0
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->k:Z

    .line 3
    return v0
.end method

.method public b(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/b5;->b(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final b0()Landroidx/compose/ui/layout/a3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->l:Landroidx/compose/ui/layout/a3;

    .line 3
    return-object v0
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
    instance-of v0, p3, Landroidx/compose/foundation/lazy/grid/y1$g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/lazy/grid/y1$g;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1$g;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/lazy/grid/y1$g;-><init>(Landroidx/compose/foundation/lazy/grid/y1;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->e:I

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
    iget-object p1, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->b:Ljava/lang/Object;

    .line 53
    move-object p2, p1

    .line 54
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 56
    iget-object p1, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->a:Ljava/lang/Object;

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
    iget-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 69
    invoke-interface {p3}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object p3

    .line 73
    invoke-static {}, Landroidx/compose/foundation/lazy/grid/f2;->h()Landroidx/compose/foundation/lazy/grid/v0;

    .line 76
    move-result-object v2

    .line 77
    if-ne p3, v2, :cond_4

    .line 79
    iget-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->n:Landroidx/compose/foundation/lazy/layout/e;

    .line 81
    iput-object p1, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->a:Ljava/lang/Object;

    .line 83
    iput-object p2, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->b:Ljava/lang/Object;

    .line 85
    iput v4, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->e:I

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
    iget-object p3, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

    .line 96
    const/4 v2, 0x0

    .line 97
    iput-object v2, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->a:Ljava/lang/Object;

    .line 99
    iput-object v2, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->b:Ljava/lang/Object;

    .line 101
    iput v3, v0, Landroidx/compose/foundation/lazy/grid/y1$g;->e:I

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

.method public final c0()Landroidx/compose/ui/layout/b3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->m:Landroidx/compose/ui/layout/b3;

    .line 3
    return-object v0
.end method

.method public final d0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->y:Landroidx/compose/foundation/lazy/layout/v1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/v1;->c()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 3
    return v0
.end method

.method public final f0()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/v0;->A()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->w:Landroidx/compose/runtime/e5;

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

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h0(F)F
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/y1;->g()Z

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
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/y1;->l()Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 22
    :cond_1
    return v0

    .line 23
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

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
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 43
    add-float/2addr v1, p1

    .line 44
    iput v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 46
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 49
    move-result v1

    .line 50
    cmpl-float v1, v1, v2

    .line 52
    if-lez v1, :cond_8

    .line 54
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 56
    invoke-static {v1}, Lkotlin/math/MathKt;->L0(F)I

    .line 59
    move-result v3

    .line 60
    iget-object v4, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 62
    invoke-interface {v4}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Landroidx/compose/foundation/lazy/grid/v0;

    .line 68
    iget-boolean v5, p0, Landroidx/compose/foundation/lazy/grid/y1;->b:Z

    .line 70
    const/4 v6, 0x1

    .line 71
    xor-int/2addr v5, v6

    .line 72
    invoke-virtual {v4, v3, v5}, Landroidx/compose/foundation/lazy/grid/v0;->l(IZ)Landroidx/compose/foundation/lazy/grid/v0;

    .line 75
    move-result-object v4

    .line 76
    if-eqz v4, :cond_5

    .line 78
    iget-object v5, p0, Landroidx/compose/foundation/lazy/grid/y1;->c:Landroidx/compose/foundation/lazy/grid/v0;

    .line 80
    if-eqz v5, :cond_5

    .line 82
    invoke-virtual {v5, v3, v6}, Landroidx/compose/foundation/lazy/grid/v0;->l(IZ)Landroidx/compose/foundation/lazy/grid/v0;

    .line 85
    move-result-object v3

    .line 86
    if-eqz v3, :cond_4

    .line 88
    iput-object v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->c:Landroidx/compose/foundation/lazy/grid/v0;

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    const/4 v4, 0x0

    .line 92
    :cond_5
    :goto_1
    if-eqz v4, :cond_6

    .line 94
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->b:Z

    .line 96
    invoke-virtual {p0, v4, v3, v6}, Landroidx/compose/foundation/lazy/grid/y1;->C(Landroidx/compose/foundation/lazy/grid/v0;ZZ)V

    .line 99
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->u:Landroidx/compose/runtime/e5;

    .line 101
    invoke-static {v3}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 104
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 106
    sub-float/2addr v1, v3

    .line 107
    invoke-direct {p0, v1, v4}, Landroidx/compose/foundation/lazy/grid/y1;->g0(FLandroidx/compose/foundation/lazy/grid/o0;)V

    .line 110
    goto :goto_2

    .line 111
    :cond_6
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->l:Landroidx/compose/ui/layout/a3;

    .line 113
    if-eqz v3, :cond_7

    .line 115
    invoke-interface {v3}, Landroidx/compose/ui/layout/a3;->j()V

    .line 118
    :cond_7
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 120
    sub-float/2addr v1, v3

    .line 121
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 124
    move-result-object v3

    .line 125
    invoke-direct {p0, v1, v3}, Landroidx/compose/foundation/lazy/grid/y1;->g0(FLandroidx/compose/foundation/lazy/grid/o0;)V

    .line 128
    :cond_8
    :goto_2
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 130
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 133
    move-result v1

    .line 134
    cmpg-float v1, v1, v2

    .line 136
    if-gtz v1, :cond_9

    .line 138
    return p1

    .line 139
    :cond_9
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 141
    sub-float/2addr p1, v1

    .line 142
    iput v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->h:F

    .line 144
    return p1
.end method

.method public final j0(II)V
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->f:Landroidx/compose/runtime/e5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/grid/v0;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/v0;->p()Lkotlinx/coroutines/r0;

    .line 20
    move-result-object v1

    .line 21
    new-instance v4, Landroidx/compose/foundation/lazy/grid/y1$f;

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/lazy/grid/y1$f;-><init>(Landroidx/compose/foundation/lazy/grid/y1;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/grid/y1;->r0(IIZ)V

    .line 38
    return-void
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->i:Landroidx/compose/foundation/gestures/b5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->x:Landroidx/compose/runtime/e5;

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

.method public final l0(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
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
    new-instance v2, Landroidx/compose/foundation/lazy/grid/y1$h;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/grid/y1$h;-><init>(Landroidx/compose/foundation/lazy/grid/y1;IILkotlin/coroutines/Continuation;)V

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

.method public n()Landroidx/compose/foundation/z5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->s:Landroidx/compose/foundation/lazy/grid/y1$b;

    .line 3
    return-object v0
.end method

.method public final q0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->k:Z

    .line 3
    return-void
.end method

.method public final r0(IIZ)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/i1;->a()I

    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/i1;->c()I

    .line 14
    move-result v0

    .line 15
    if-eq v0, p2, :cond_2

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->o:Landroidx/compose/foundation/lazy/layout/k0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/k0;->p()V

    .line 22
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->a:Landroidx/compose/foundation/lazy/grid/e1;

    .line 24
    instance-of v1, v0, Landroidx/compose/foundation/lazy/layout/i;

    .line 26
    if-eqz v1, :cond_1

    .line 28
    check-cast v0, Landroidx/compose/foundation/lazy/layout/i;

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :goto_0
    if-eqz v0, :cond_2

    .line 34
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/i;->E()V

    .line 37
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 39
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/lazy/grid/i1;->d(II)V

    .line 42
    if-eqz p3, :cond_4

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->l:Landroidx/compose/ui/layout/a3;

    .line 46
    if-eqz p1, :cond_3

    .line 48
    invoke-interface {p1}, Landroidx/compose/ui/layout/a3;->j()V

    .line 51
    :cond_3
    return-void

    .line 52
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1;->v:Landroidx/compose/runtime/e5;

    .line 54
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 57
    return-void
.end method

.method public final s0(Landroidx/compose/foundation/lazy/grid/z;I)I
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/grid/z;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1;->e:Landroidx/compose/foundation/lazy/grid/i1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/lazy/grid/i1;->j(Landroidx/compose/foundation/lazy/grid/z;I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
