.class public final Landroidx/compose/foundation/lazy/o1;
.super Ljava/lang/Object;
.source "LazyListState.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/b5;


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/o1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,749:1\n85#2:750\n85#2:751\n117#2,2:752\n85#2:754\n117#2,2:755\n51#3,4:757\n27#4:761\n1#5:762\n614#6,7:763\n614#6,7:770\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n*L\n380#1:750\n474#1:751\n474#1:752,2\n477#1:754\n477#1:755,2\n500#1:757,4\n511#1:761\n607#1:763,7\n322#1:770,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00fe\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0002\u0097\u0001\u0008\u0007\u0018\u0000 \u00cc\u00012\u00020\u0001:\u0001<B\'\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B%\u0008\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u000bB\u001d\u0008\u0016\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u001a\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u001a\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u000cJ\'\u0010!\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0000\u00a2\u0006\u0004\u0008!\u0010\"JA\u0010+\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\'\u0010*\u001a#\u0008\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00130\'\u0012\u0006\u0012\u0004\u0018\u00010(0%\u00a2\u0006\u0002\u0008)H\u0096@\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u00080\u0010.J$\u00101\u001a\u00020\u00132\u0008\u0008\u0001\u0010\u001a\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u00081\u0010\u001dJ)\u00105\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u001f2\u0008\u0008\u0002\u00104\u001a\u00020\u001fH\u0000\u00a2\u0006\u0004\u00085\u00106J\u001f\u0010:\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008:\u0010;R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?R$\u0010D\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008-\u0010A\u001a\u0004\u0008B\u0010CR(\u0010H\u001a\u0004\u0018\u00010\u00162\u0008\u0010@\u001a\u0004\u0018\u00010\u00168\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008+\u0010E\u001a\u0004\u0008F\u0010GR\u0016\u0010J\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010AR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u001a\u0010R\u001a\u0008\u0012\u0004\u0012\u00020\u00160O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u001a\u0010X\u001a\u00020S8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010WR$\u0010]\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u000f8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u0008[\u0010\\R\"\u0010b\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010A\u001a\u0004\u0008_\u0010C\"\u0004\u0008`\u0010aR\u0014\u0010e\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008c\u0010dR$\u0010i\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00028\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008f\u0010g\u001a\u0004\u0008h\u0010\u000eR\"\u0010m\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008j\u0010A\u001a\u0004\u0008k\u0010C\"\u0004\u0008l\u0010aR(\u0010r\u001a\u0004\u0018\u00010n2\u0008\u0010@\u001a\u0004\u0018\u00010n8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008o\u0010p\u001a\u0004\u0008A\u0010qR\u001a\u0010x\u001a\u00020s8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008t\u0010u\u001a\u0004\u0008v\u0010wR\u001a\u0010}\u001a\u00020y8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008z\u0010{\u001a\u0004\u0008Z\u0010|R%\u0010\u0084\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u007f0~8\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u001a\u0006\u0008\u0082\u0001\u0010\u0083\u0001R \u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001R(\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000X\u0080\u0004\u00a2\u0006\u0018\n\u0006\u0008\u008c\u0001\u0010\u008d\u0001\u0012\u0006\u0008\u0090\u0001\u0010\u0091\u0001\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0098\u0001\u0010\u0099\u0001R \u0010\u00a0\u0001\u001a\u00030\u009b\u00018\u0000X\u0080\u0004\u00a2\u0006\u0010\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001\u001a\u0006\u0008\u009e\u0001\u0010\u009f\u0001R\u001f\u0010\u00a5\u0001\u001a\u00030\u00a1\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u00a2\u0001\u0010Q\u001a\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R/\u0010\u00a9\u0001\u001a\u00020\u001f2\u0007\u0010\u00a6\u0001\u001a\u00020\u001f8V@RX\u0096\u008e\u0002\u00a2\u0006\u0014\n\u0005\u0008\u00a7\u0001\u0010Q\u001a\u0004\u0008T\u0010C\"\u0005\u0008\u00a8\u0001\u0010aR/\u0010\u00ac\u0001\u001a\u00020\u001f2\u0007\u0010\u00a6\u0001\u001a\u00020\u001f8V@RX\u0096\u008e\u0002\u00a2\u0006\u0014\n\u0005\u0008\u00aa\u0001\u0010Q\u001a\u0004\u0008j\u0010C\"\u0005\u0008\u00ab\u0001\u0010aR\u001f\u0010\u00af\u0001\u001a\u00030\u00a1\u00018\u0000X\u0080\u0004\u00a2\u0006\u000f\n\u0005\u0008\u00ad\u0001\u0010Q\u001a\u0006\u0008\u00ae\u0001\u0010\u00a4\u0001R\u0017\u0010\u00b2\u0001\u001a\u00030\u00b0\u00018\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u00081\u0010\u00b1\u0001R\u0011\u0010\u0003\u001a\u00020\u00028G\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010\u000eR\u0012\u0010\u0004\u001a\u00020\u00028G\u00a2\u0006\u0007\u001a\u0005\u0008\u00b3\u0001\u0010\u000eR\u0013\u0010\u0012\u001a\u00020\u00118G\u00a2\u0006\u0008\u001a\u0006\u0008\u00b4\u0001\u0010\u00b5\u0001R\u0015\u0010\u00b9\u0001\u001a\u00030\u00b6\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001R\u0018\u0010\u00bd\u0001\u001a\u00030\u00ba\u00018@X\u0080\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001R!\u0010\u00c3\u0001\u001a\u00030\u00be\u00018@X\u0080\u0084\u0002\u00a2\u0006\u0010\u001a\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001*\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001R\u0015\u0010\u00c4\u0001\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010CR\u0015\u0010\u00c5\u0001\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010CR\u0015\u0010\u00c6\u0001\u001a\u00020\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Y\u0010CR\u0019\u0010\u00c9\u0001\u001a\u0005\u0018\u00010\u00c7\u00018VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008t\u0010\u00c8\u0001R\u0016\u0010\u00cb\u0001\u001a\u00020\u000f8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ca\u0001\u0010\\\u00a8\u0006\u00cd\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/o1;",
        "Landroidx/compose/foundation/gestures/b5;",
        "",
        "firstVisibleItemIndex",
        "firstVisibleItemScrollOffset",
        "Landroidx/compose/foundation/lazy/w0;",
        "prefetchStrategy",
        "<init>",
        "(IILandroidx/compose/foundation/lazy/w0;)V",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "cacheWindow",
        "(Landroidx/compose/foundation/lazy/layout/b0;II)V",
        "(II)V",
        "D",
        "()I",
        "",
        "delta",
        "Landroidx/compose/foundation/lazy/i0;",
        "layoutInfo",
        "",
        "e0",
        "(FLandroidx/compose/foundation/lazy/i0;)V",
        "Landroidx/compose/foundation/lazy/p0;",
        "measureResult",
        "r0",
        "(Landroidx/compose/foundation/lazy/p0;)V",
        "index",
        "scrollOffset",
        "j0",
        "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "h0",
        "",
        "forceRemeasure",
        "q0",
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
        "f0",
        "z",
        "result",
        "isLookingAhead",
        "visibleItemsStayedTheSame",
        "B",
        "(Landroidx/compose/foundation/lazy/p0;ZZ)V",
        "Landroidx/compose/foundation/lazy/y;",
        "itemProvider",
        "firstItemIndex",
        "s0",
        "(Landroidx/compose/foundation/lazy/y;I)I",
        "a",
        "Landroidx/compose/foundation/lazy/w0;",
        "X",
        "()Landroidx/compose/foundation/lazy/w0;",
        "value",
        "Z",
        "K",
        "()Z",
        "hasLookaheadOccurred",
        "Landroidx/compose/foundation/lazy/p0;",
        "E",
        "()Landroidx/compose/foundation/lazy/p0;",
        "approachLayoutInfo",
        "d",
        "executeRequestsInHighPriorityMode",
        "Landroidx/compose/foundation/lazy/c1;",
        "e",
        "Landroidx/compose/foundation/lazy/c1;",
        "scrollPosition",
        "Landroidx/compose/runtime/e5;",
        "f",
        "Landroidx/compose/runtime/e5;",
        "layoutInfoState",
        "Landroidx/compose/foundation/interaction/j;",
        "g",
        "Landroidx/compose/foundation/interaction/j;",
        "M",
        "()Landroidx/compose/foundation/interaction/j;",
        "internalInteractionSource",
        "h",
        "F",
        "c0",
        "()F",
        "scrollToBeConsumed",
        "i",
        "d0",
        "p0",
        "(Z)V",
        "skipItemPlacementAnimation",
        "j",
        "Landroidx/compose/foundation/gestures/b5;",
        "scrollableState",
        "k",
        "I",
        "S",
        "numMeasurePasses",
        "l",
        "Y",
        "o0",
        "prefetchingEnabled",
        "Landroidx/compose/ui/layout/a3;",
        "m",
        "Landroidx/compose/ui/layout/a3;",
        "()Landroidx/compose/ui/layout/a3;",
        "remeasurement",
        "Landroidx/compose/ui/layout/b3;",
        "n",
        "Landroidx/compose/ui/layout/b3;",
        "a0",
        "()Landroidx/compose/ui/layout/b3;",
        "remeasurementModifier",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "o",
        "Landroidx/compose/foundation/lazy/layout/e;",
        "()Landroidx/compose/foundation/lazy/layout/e;",
        "awaitLayoutModifier",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "Landroidx/compose/foundation/lazy/q0;",
        "p",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "N",
        "()Landroidx/compose/foundation/lazy/layout/k0;",
        "itemAnimator",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "q",
        "Landroidx/compose/foundation/lazy/layout/u;",
        "G",
        "()Landroidx/compose/foundation/lazy/layout/u;",
        "beyondBoundsInfo",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "r",
        "Landroidx/compose/foundation/lazy/layout/t1;",
        "V",
        "()Landroidx/compose/foundation/lazy/layout/t1;",
        "W",
        "()V",
        "prefetchState",
        "Landroidx/compose/foundation/lazy/v0;",
        "s",
        "Landroidx/compose/foundation/lazy/v0;",
        "prefetchScope",
        "androidx/compose/foundation/lazy/o1$b",
        "t",
        "Landroidx/compose/foundation/lazy/o1$b;",
        "_scrollIndicatorState",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "u",
        "Landroidx/compose/foundation/lazy/layout/s1;",
        "T",
        "()Landroidx/compose/foundation/lazy/layout/s1;",
        "pinnedItems",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "v",
        "P",
        "()Landroidx/compose/runtime/e5;",
        "measurementScopeInvalidator",
        "<set-?>",
        "w",
        "n0",
        "canScrollForward",
        "x",
        "m0",
        "canScrollBackward",
        "y",
        "U",
        "placementScopeInvalidator",
        "Landroidx/compose/foundation/lazy/layout/v1;",
        "Landroidx/compose/foundation/lazy/layout/v1;",
        "_lazyLayoutScrollDeltaBetweenPasses",
        "J",
        "O",
        "()Landroidx/compose/foundation/lazy/i0;",
        "Landroidx/compose/foundation/interaction/h;",
        "L",
        "()Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Landroidx/compose/ui/unit/e;",
        "H",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/ranges/IntRange;",
        "Q",
        "()Lkotlin/ranges/IntRange;",
        "getNearestRange$foundation$delegate",
        "(Landroidx/compose/foundation/lazy/o1;)Ljava/lang/Object;",
        "nearestRange",
        "isScrollInProgress",
        "lastScrolledForward",
        "lastScrolledBackward",
        "Landroidx/compose/foundation/z5;",
        "()Landroidx/compose/foundation/z5;",
        "scrollIndicatorState",
        "b0",
        "scrollDeltaBetweenPasses",
        "A",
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
        "SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,749:1\n85#2:750\n85#2:751\n117#2,2:752\n85#2:754\n117#2,2:755\n51#3,4:757\n27#4:761\n1#5:762\n614#6,7:763\n614#6,7:770\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n*L\n380#1:750\n474#1:751\n474#1:752,2\n477#1:754\n477#1:755,2\n500#1:757,4\n511#1:761\n607#1:763,7\n322#1:770,7\n*E\n"
    }
.end annotation


# static fields
.field public static final A:Landroidx/compose/foundation/lazy/o1$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final B:I

.field private static final C:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/foundation/lazy/o1;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/w0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z

.field private c:Landroidx/compose/foundation/lazy/p0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Z

.field private final e:Landroidx/compose/foundation/lazy/c1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/lazy/p0;",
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

.field private i:Z

.field private final j:Landroidx/compose/foundation/gestures/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:I

.field private l:Z

.field private m:Landroidx/compose/ui/layout/a3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final n:Landroidx/compose/ui/layout/b3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/foundation/lazy/layout/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/foundation/lazy/layout/k0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/compose/foundation/lazy/layout/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/foundation/lazy/layout/t1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/foundation/lazy/v0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/lazy/o1$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/foundation/lazy/layout/s1;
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

.field private final y:Landroidx/compose/runtime/e5;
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

.field private final z:Landroidx/compose/foundation/lazy/layout/v1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/o1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/o1;->A:Landroidx/compose/foundation/lazy/o1$a;

    .line 8
    new-instance v0, Landroidx/compose/foundation/lazy/g1;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/foundation/lazy/h1;

    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/b;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/foundation/lazy/o1;->C:Landroidx/compose/runtime/saveable/d0;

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

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/o1;-><init>(IILandroidx/compose/foundation/lazy/w0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 3

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 28
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/lazy/x0;->b(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/w0;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/o1;-><init>(IILandroidx/compose/foundation/lazy/w0;)V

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
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/o1;-><init>(II)V

    return-void
.end method

.method public constructor <init>(IILandroidx/compose/foundation/lazy/w0;)V
    .locals 2
    .param p3    # Landroidx/compose/foundation/lazy/w0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p3, p0, Landroidx/compose/foundation/lazy/o1;->a:Landroidx/compose/foundation/lazy/w0;

    .line 4
    new-instance v0, Landroidx/compose/foundation/lazy/c1;

    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/lazy/c1;-><init>(II)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 5
    invoke-static {}, Landroidx/compose/foundation/lazy/t1;->d()Landroidx/compose/foundation/lazy/p0;

    move-result-object p2

    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    move-result-object v0

    invoke-static {p2, v0}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 6
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/o1;->g:Landroidx/compose/foundation/interaction/j;

    .line 7
    new-instance p2, Landroidx/compose/foundation/lazy/i1;

    invoke-direct {p2, p0}, Landroidx/compose/foundation/lazy/i1;-><init>(Landroidx/compose/foundation/lazy/o1;)V

    invoke-static {p2}, Landroidx/compose/foundation/gestures/d5;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/b5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/o1;->l:Z

    .line 9
    new-instance v0, Landroidx/compose/foundation/lazy/o1$f;

    invoke-direct {v0, p0}, Landroidx/compose/foundation/lazy/o1$f;-><init>(Landroidx/compose/foundation/lazy/o1;)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/o1;->n:Landroidx/compose/ui/layout/b3;

    .line 10
    new-instance v0, Landroidx/compose/foundation/lazy/layout/e;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/e;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/o1;->o:Landroidx/compose/foundation/lazy/layout/e;

    .line 11
    new-instance v0, Landroidx/compose/foundation/lazy/layout/k0;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/k0;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/o1;->p:Landroidx/compose/foundation/lazy/layout/k0;

    .line 12
    new-instance v0, Landroidx/compose/foundation/lazy/layout/u;

    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/u;-><init>()V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/o1;->q:Landroidx/compose/foundation/lazy/layout/u;

    .line 13
    new-instance v0, Landroidx/compose/foundation/lazy/layout/t1;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, Landroidx/compose/foundation/lazy/j1;

    invoke-direct {p3, p0, p1}, Landroidx/compose/foundation/lazy/j1;-><init>(Landroidx/compose/foundation/lazy/o1;I)V

    const/4 p1, 0x0

    invoke-direct {v0, p1, p3}, Landroidx/compose/foundation/lazy/layout/t1;-><init>(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V

    iput-object v0, p0, Landroidx/compose/foundation/lazy/o1;->r:Landroidx/compose/foundation/lazy/layout/t1;

    .line 14
    new-instance p3, Landroidx/compose/foundation/lazy/o1$e;

    invoke-direct {p3, p0}, Landroidx/compose/foundation/lazy/o1$e;-><init>(Landroidx/compose/foundation/lazy/o1;)V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/o1;->s:Landroidx/compose/foundation/lazy/v0;

    .line 15
    new-instance p3, Landroidx/compose/foundation/lazy/o1$b;

    invoke-direct {p3, p0}, Landroidx/compose/foundation/lazy/o1$b;-><init>(Landroidx/compose/foundation/lazy/o1;)V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/o1;->t:Landroidx/compose/foundation/lazy/o1$b;

    .line 16
    new-instance p3, Landroidx/compose/foundation/lazy/layout/s1;

    invoke-direct {p3}, Landroidx/compose/foundation/lazy/layout/s1;-><init>()V

    iput-object p3, p0, Landroidx/compose/foundation/lazy/o1;->u:Landroidx/compose/foundation/lazy/layout/s1;

    .line 17
    invoke-static {p1, p2, p1}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/o1;->v:Landroidx/compose/runtime/e5;

    .line 18
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v0, 0x2

    invoke-static {p3, p1, v0, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/foundation/lazy/o1;->w:Landroidx/compose/runtime/e5;

    .line 19
    invoke-static {p3, p1, v0, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/foundation/lazy/o1;->x:Landroidx/compose/runtime/e5;

    .line 20
    invoke-static {p1, p2, p1}, Landroidx/compose/foundation/lazy/layout/a3;->d(Landroidx/compose/runtime/e5;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/o1;->y:Landroidx/compose/runtime/e5;

    .line 21
    new-instance p1, Landroidx/compose/foundation/lazy/layout/v1;

    invoke-direct {p1}, Landroidx/compose/foundation/lazy/layout/v1;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/lazy/o1;->z:Landroidx/compose/foundation/lazy/layout/v1;

    return-void
.end method

.method public synthetic constructor <init>(IILandroidx/compose/foundation/lazy/w0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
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
    invoke-static {v0, p4, p3}, Landroidx/compose/foundation/lazy/x0;->b(IILjava/lang/Object;)Landroidx/compose/foundation/lazy/w0;

    move-result-object p3

    .line 23
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o1;-><init>(IILandroidx/compose/foundation/lazy/w0;)V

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
    new-instance v0, Landroidx/compose/foundation/lazy/q;

    invoke-direct {v0, p1}, Landroidx/compose/foundation/lazy/q;-><init>(Landroidx/compose/foundation/lazy/layout/b0;)V

    .line 26
    invoke-direct {p0, p2, p3, v0}, Landroidx/compose/foundation/lazy/o1;-><init>(IILandroidx/compose/foundation/lazy/w0;)V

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
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o1;-><init>(Landroidx/compose/foundation/lazy/layout/b0;II)V

    return-void
.end method

.method public static synthetic A(Landroidx/compose/foundation/lazy/o1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o1;->z(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic C(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/lazy/p0;ZZILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o1;->B(Landroidx/compose/foundation/lazy/p0;ZZ)V

    .line 9
    return-void
.end method

.method private final D()I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/lazy/j0;->c(Landroidx/compose/foundation/lazy/i0;)I

    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/c1;->a()I

    .line 14
    move-result v1

    .line 15
    mul-int/2addr v1, v0

    .line 16
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/c1;->c()I

    .line 21
    move-result v0

    .line 22
    add-int/2addr v0, v1

    .line 23
    return v0
.end method

.method private static R(Landroidx/compose/foundation/lazy/o1;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/c1;->b()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic W()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final e0(FLandroidx/compose/foundation/lazy/i0;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/o1;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->a:Landroidx/compose/foundation/lazy/w0;

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/o1;->s:Landroidx/compose/foundation/lazy/v0;

    .line 9
    invoke-interface {v0, v1, p1, p2}, Landroidx/compose/foundation/lazy/w0;->e(Landroidx/compose/foundation/lazy/v0;FLandroidx/compose/foundation/lazy/i0;)V

    .line 12
    :cond_0
    return-void
.end method

.method private static final g0(Landroidx/compose/foundation/lazy/o1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/o1;->a:Landroidx/compose/foundation/lazy/w0;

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
    invoke-interface {p0, p2, p1}, Landroidx/compose/foundation/lazy/w0;->a(Landroidx/compose/foundation/lazy/layout/z2;I)V

    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p0
.end method

.method public static synthetic i0(Landroidx/compose/foundation/lazy/o1;IIILjava/lang/Object;)V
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/o1;->h0(II)V

    .line 9
    return-void
.end method

.method public static synthetic k0(Landroidx/compose/foundation/lazy/o1;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o1;->j0(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final l0(Landroidx/compose/foundation/lazy/o1;F)F
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/lazy/o1;->f0(F)F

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->x:Landroidx/compose/runtime/e5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->w:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public static synthetic o(Ljava/util/List;)Landroidx/compose/foundation/lazy/o1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/lazy/o1;->t(Ljava/util/List;)Landroidx/compose/foundation/lazy/o1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/o1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/o1;->s(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/o1;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static q(Landroidx/compose/foundation/lazy/o1;F)F
    .locals 0

    .prologue
    .line 1
    neg-float p1, p1

    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/lazy/o1;->f0(F)F

    .line 5
    move-result p0

    .line 6
    neg-float p0, p0

    .line 7
    return p0
.end method

.method public static synthetic r(Landroidx/compose/foundation/lazy/o1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/o1;->g0(Landroidx/compose/foundation/lazy/o1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final r0(Landroidx/compose/foundation/lazy/p0;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->i()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->i()Ljava/util/List;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroidx/compose/foundation/lazy/q0;

    .line 21
    const-wide/16 v1, -0x1

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 28
    move-result v0

    .line 29
    int-to-long v3, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-wide v3, v1

    .line 32
    :goto_0
    const-string v0, "firstVisibleItem:index"

    .line 34
    invoke-static {v0, v3, v4}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 37
    if-eqz p1, :cond_1

    .line 39
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 42
    move-result p1

    .line 43
    int-to-long v1, p1

    .line 44
    :cond_1
    const-string p1, "lastVisibleItem:index"

    .line 46
    invoke-static {p1, v1, v2}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 49
    return-void
.end method

.method private static final s(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/o1;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p1, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/c1;->a()I

    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object p0

    .line 11
    iget-object p1, p1, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/c1;->c()I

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

.method private static final t(Ljava/util/List;)Landroidx/compose/foundation/lazy/o1;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/o1;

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
    invoke-direct {v0, v1, p0}, Landroidx/compose/foundation/lazy/o1;-><init>(II)V

    .line 28
    return-object v0
.end method

.method public static final synthetic u(Landroidx/compose/foundation/lazy/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/o1;->D()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic v(Landroidx/compose/foundation/lazy/o1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/foundation/lazy/o1;->d:Z

    .line 3
    return p0
.end method

.method public static final synthetic w(Landroidx/compose/foundation/lazy/o1;)Landroidx/compose/runtime/e5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 3
    return-object p0
.end method

.method public static final synthetic x()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/lazy/o1;->C:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method

.method public static final synthetic y(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/ui/layout/a3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/o1;->m:Landroidx/compose/ui/layout/a3;

    .line 3
    return-void
.end method


# virtual methods
.method public final B(Landroidx/compose/foundation/lazy/p0;ZZ)V
    .locals 4
    .param p1    # Landroidx/compose/foundation/lazy/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->r:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->i()Ljava/util/List;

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
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/o1;->b:Z

    .line 18
    if-eqz v0, :cond_2

    .line 20
    iput-object p1, p0, Landroidx/compose/foundation/lazy/o1;->c:Landroidx/compose/foundation/lazy/p0;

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
    iget-object v2, p0, Landroidx/compose/foundation/lazy/o1;->z:Landroidx/compose/foundation/lazy/layout/v1;

    .line 42
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/v1;->d()Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_1

    .line 48
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->A()Landroidx/compose/foundation/lazy/q0;

    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_1

    .line 54
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 57
    move-result v2

    .line 58
    iget-object v3, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 60
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/c1;->a()I

    .line 63
    move-result v3

    .line 64
    if-ne v2, v3, :cond_1

    .line 66
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->B()I

    .line 69
    move-result p1

    .line 70
    iget-object v2, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 72
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/c1;->c()I

    .line 75
    move-result v2

    .line 76
    if-ne p1, v2, :cond_1

    .line 78
    iget-object p1, p0, Landroidx/compose/foundation/lazy/o1;->z:Landroidx/compose/foundation/lazy/layout/v1;

    .line 80
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/v1;->f()V

    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_2

    .line 86
    :cond_1
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    invoke-virtual {p2, p3, v1, v0}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 91
    return-void

    .line 92
    :goto_2
    invoke-virtual {p2, p3, v1, v0}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 95
    throw p1

    .line 96
    :cond_2
    const/4 v0, 0x1

    .line 97
    if-eqz p2, :cond_3

    .line 99
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/o1;->b:Z

    .line 101
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->r()Z

    .line 104
    move-result v1

    .line 105
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/o1;->m0(Z)V

    .line 108
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->s()Z

    .line 111
    move-result v1

    .line 112
    invoke-direct {p0, v1}, Landroidx/compose/foundation/lazy/o1;->n0(Z)V

    .line 115
    iget v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 117
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->u()F

    .line 120
    move-result v2

    .line 121
    sub-float/2addr v1, v2

    .line 122
    iput v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 124
    iget-object v1, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 126
    invoke-interface {v1, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 129
    if-eqz p3, :cond_4

    .line 131
    iget-object p3, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 133
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->B()I

    .line 136
    move-result v1

    .line 137
    invoke-virtual {p3, v1}, Landroidx/compose/foundation/lazy/c1;->i(I)V

    .line 140
    goto :goto_3

    .line 141
    :cond_4
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/o1;->r0(Landroidx/compose/foundation/lazy/p0;)V

    .line 144
    iget-object p3, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 146
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/lazy/c1;->h(Landroidx/compose/foundation/lazy/p0;)V

    .line 149
    iget-boolean p3, p0, Landroidx/compose/foundation/lazy/o1;->l:Z

    .line 151
    if-eqz p3, :cond_5

    .line 153
    iget-object p3, p0, Landroidx/compose/foundation/lazy/o1;->a:Landroidx/compose/foundation/lazy/w0;

    .line 155
    iget-object v1, p0, Landroidx/compose/foundation/lazy/o1;->s:Landroidx/compose/foundation/lazy/v0;

    .line 157
    invoke-interface {p3, v1, p1}, Landroidx/compose/foundation/lazy/w0;->g(Landroidx/compose/foundation/lazy/v0;Landroidx/compose/foundation/lazy/i0;)V

    .line 160
    :cond_5
    :goto_3
    if-eqz p2, :cond_6

    .line 162
    iget-object p2, p0, Landroidx/compose/foundation/lazy/o1;->z:Landroidx/compose/foundation/lazy/layout/v1;

    .line 164
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->D()F

    .line 167
    move-result p3

    .line 168
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->z()Landroidx/compose/ui/unit/e;

    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/p0;->v()Lkotlinx/coroutines/r0;

    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p2, p3, v1, p1}, Landroidx/compose/foundation/lazy/layout/v1;->g(FLandroidx/compose/ui/unit/e;Lkotlinx/coroutines/r0;)V

    .line 179
    :cond_6
    iget p1, p0, Landroidx/compose/foundation/lazy/o1;->k:I

    .line 181
    add-int/2addr p1, v0

    .line 182
    iput p1, p0, Landroidx/compose/foundation/lazy/o1;->k:I

    .line 184
    return-void
.end method

.method public final E()Landroidx/compose/foundation/lazy/p0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->c:Landroidx/compose/foundation/lazy/p0;

    .line 3
    return-object v0
.end method

.method public final F()Landroidx/compose/foundation/lazy/layout/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->o:Landroidx/compose/foundation/lazy/layout/e;

    .line 3
    return-object v0
.end method

.method public final G()Landroidx/compose/foundation/lazy/layout/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->q:Landroidx/compose/foundation/lazy/layout/u;

    .line 3
    return-object v0
.end method

.method public final H()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/p0;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/p0;->z()Landroidx/compose/ui/unit/e;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final I()I
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/c1;->a()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final J()I
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/c1;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final K()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/o1;->b:Z

    .line 3
    return v0
.end method

.method public final L()Landroidx/compose/foundation/interaction/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->g:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final M()Landroidx/compose/foundation/interaction/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->g:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method public final N()Landroidx/compose/foundation/lazy/layout/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->p:Landroidx/compose/foundation/lazy/layout/k0;

    .line 3
    return-object v0
.end method

.method public final O()Landroidx/compose/foundation/lazy/i0;
    .locals 1
    .annotation build Ld0/b;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/i0;

    .line 9
    return-object v0
.end method

.method public final P()Landroidx/compose/runtime/e5;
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->v:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final Q()Lkotlin/ranges/IntRange;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/c1;->b()Landroidx/compose/foundation/lazy/layout/n1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/n1;->c()Lkotlin/ranges/IntRange;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final S()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/o1;->k:I

    .line 3
    return v0
.end method

.method public final T()Landroidx/compose/foundation/lazy/layout/s1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->u:Landroidx/compose/foundation/lazy/layout/s1;

    .line 3
    return-object v0
.end method

.method public final U()Landroidx/compose/runtime/e5;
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->y:Landroidx/compose/runtime/e5;

    .line 3
    return-object v0
.end method

.method public final V()Landroidx/compose/foundation/lazy/layout/t1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->r:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    return-object v0
.end method

.method public final X()Landroidx/compose/foundation/lazy/w0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->a:Landroidx/compose/foundation/lazy/w0;

    .line 3
    return-object v0
.end method

.method public final Y()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/o1;->l:Z

    .line 3
    return v0
.end method

.method public final Z()Landroidx/compose/ui/layout/a3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->m:Landroidx/compose/ui/layout/a3;

    .line 3
    return-object v0
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->n:Landroidx/compose/ui/layout/b3;

    .line 3
    return-object v0
.end method

.method public b(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->z:Landroidx/compose/foundation/lazy/layout/v1;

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
    instance-of v0, p3, Landroidx/compose/foundation/lazy/o1$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/lazy/o1$h;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/lazy/o1$h;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/lazy/o1$h;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/lazy/o1$h;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/lazy/o1$h;-><init>(Landroidx/compose/foundation/lazy/o1;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/lazy/o1$h;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/lazy/o1$h;->e:I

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
    iget-object p1, v0, Landroidx/compose/foundation/lazy/o1$h;->b:Ljava/lang/Object;

    .line 53
    move-object p2, p1

    .line 54
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 56
    iget-object p1, v0, Landroidx/compose/foundation/lazy/o1$h;->a:Ljava/lang/Object;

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
    iget-object p3, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 69
    invoke-interface {p3}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 72
    move-result-object p3

    .line 73
    invoke-static {}, Landroidx/compose/foundation/lazy/t1;->d()Landroidx/compose/foundation/lazy/p0;

    .line 76
    move-result-object v2

    .line 77
    if-ne p3, v2, :cond_4

    .line 79
    iget-object p3, p0, Landroidx/compose/foundation/lazy/o1;->o:Landroidx/compose/foundation/lazy/layout/e;

    .line 81
    iput-object p1, v0, Landroidx/compose/foundation/lazy/o1$h;->a:Ljava/lang/Object;

    .line 83
    iput-object p2, v0, Landroidx/compose/foundation/lazy/o1$h;->b:Ljava/lang/Object;

    .line 85
    iput v4, v0, Landroidx/compose/foundation/lazy/o1$h;->e:I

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
    iget-object p3, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

    .line 96
    const/4 v2, 0x0

    .line 97
    iput-object v2, v0, Landroidx/compose/foundation/lazy/o1$h;->a:Ljava/lang/Object;

    .line 99
    iput-object v2, v0, Landroidx/compose/foundation/lazy/o1$h;->b:Ljava/lang/Object;

    .line 101
    iput v3, v0, Landroidx/compose/foundation/lazy/o1$h;->e:I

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

.method public final c0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 3
    return v0
.end method

.method public final d0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/o1;->i:Z

    .line 3
    return v0
.end method

.method public final f0(F)F
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/o1;->g()Z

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
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/o1;->l()Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_2

    .line 22
    :cond_1
    return v0

    .line 23
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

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
    const/4 v1, 0x1

    .line 42
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/o1;->d:Z

    .line 44
    iget v3, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 46
    add-float/2addr v3, p1

    .line 47
    iput v3, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 49
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 52
    move-result v3

    .line 53
    cmpl-float v3, v3, v2

    .line 55
    if-lez v3, :cond_8

    .line 57
    iget v3, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 59
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 62
    move-result v4

    .line 63
    iget-object v5, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 65
    invoke-interface {v5}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 68
    move-result-object v5

    .line 69
    check-cast v5, Landroidx/compose/foundation/lazy/p0;

    .line 71
    iget-boolean v6, p0, Landroidx/compose/foundation/lazy/o1;->b:Z

    .line 73
    xor-int/2addr v6, v1

    .line 74
    invoke-virtual {v5, v4, v6}, Landroidx/compose/foundation/lazy/p0;->q(IZ)Landroidx/compose/foundation/lazy/p0;

    .line 77
    move-result-object v5

    .line 78
    if-eqz v5, :cond_5

    .line 80
    iget-object v6, p0, Landroidx/compose/foundation/lazy/o1;->c:Landroidx/compose/foundation/lazy/p0;

    .line 82
    if-eqz v6, :cond_5

    .line 84
    invoke-virtual {v6, v4, v1}, Landroidx/compose/foundation/lazy/p0;->q(IZ)Landroidx/compose/foundation/lazy/p0;

    .line 87
    move-result-object v4

    .line 88
    if-eqz v4, :cond_4

    .line 90
    iput-object v4, p0, Landroidx/compose/foundation/lazy/o1;->c:Landroidx/compose/foundation/lazy/p0;

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    const/4 v5, 0x0

    .line 94
    :cond_5
    :goto_1
    if-eqz v5, :cond_6

    .line 96
    iget-boolean v4, p0, Landroidx/compose/foundation/lazy/o1;->b:Z

    .line 98
    invoke-virtual {p0, v5, v4, v1}, Landroidx/compose/foundation/lazy/o1;->B(Landroidx/compose/foundation/lazy/p0;ZZ)V

    .line 101
    iget-object v1, p0, Landroidx/compose/foundation/lazy/o1;->y:Landroidx/compose/runtime/e5;

    .line 103
    invoke-static {v1}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 106
    iget v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 108
    sub-float/2addr v3, v1

    .line 109
    invoke-direct {p0, v3, v5}, Landroidx/compose/foundation/lazy/o1;->e0(FLandroidx/compose/foundation/lazy/i0;)V

    .line 112
    goto :goto_2

    .line 113
    :cond_6
    iget-object v1, p0, Landroidx/compose/foundation/lazy/o1;->m:Landroidx/compose/ui/layout/a3;

    .line 115
    if-eqz v1, :cond_7

    .line 117
    invoke-interface {v1}, Landroidx/compose/ui/layout/a3;->j()V

    .line 120
    :cond_7
    iget v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 122
    sub-float/2addr v3, v1

    .line 123
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 126
    move-result-object v1

    .line 127
    invoke-direct {p0, v3, v1}, Landroidx/compose/foundation/lazy/o1;->e0(FLandroidx/compose/foundation/lazy/i0;)V

    .line 130
    :cond_8
    :goto_2
    iget v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 132
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 135
    move-result v1

    .line 136
    cmpg-float v1, v1, v2

    .line 138
    if-gtz v1, :cond_9

    .line 140
    return p1

    .line 141
    :cond_9
    iget v1, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 143
    sub-float/2addr p1, v1

    .line 144
    iput v0, p0, Landroidx/compose/foundation/lazy/o1;->h:F

    .line 146
    return p1
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->w:Landroidx/compose/runtime/e5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h0(II)V
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/gestures/b5;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->f:Landroidx/compose/runtime/e5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/p0;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/p0;->v()Lkotlinx/coroutines/r0;

    .line 20
    move-result-object v1

    .line 21
    new-instance v4, Landroidx/compose/foundation/lazy/o1$g;

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/lazy/o1$g;-><init>(Landroidx/compose/foundation/lazy/o1;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/o1;->q0(IIZ)V

    .line 38
    return-void
.end method

.method public final j0(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    new-instance v2, Landroidx/compose/foundation/lazy/o1$i;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v2, p0, p1, p2, v0}, Landroidx/compose/foundation/lazy/o1$i;-><init>(Landroidx/compose/foundation/lazy/o1;IILkotlin/coroutines/Continuation;)V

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->j:Landroidx/compose/foundation/gestures/b5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->x:Landroidx/compose/runtime/e5;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->t:Landroidx/compose/foundation/lazy/o1$b;

    .line 3
    return-object v0
.end method

.method public final o0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/o1;->l:Z

    .line 3
    return-void
.end method

.method public final p0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/o1;->i:Z

    .line 3
    return-void
.end method

.method public final q0(IIZ)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/c1;->a()I

    .line 6
    move-result v0

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/c1;->c()I

    .line 14
    move-result v0

    .line 15
    if-eq v0, p2, :cond_2

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->p:Landroidx/compose/foundation/lazy/layout/k0;

    .line 19
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/k0;->p()V

    .line 22
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->a:Landroidx/compose/foundation/lazy/w0;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 39
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/lazy/c1;->d(II)V

    .line 42
    if-eqz p3, :cond_4

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/lazy/o1;->m:Landroidx/compose/ui/layout/a3;

    .line 46
    if-eqz p1, :cond_3

    .line 48
    invoke-interface {p1}, Landroidx/compose/ui/layout/a3;->j()V

    .line 51
    :cond_3
    return-void

    .line 52
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/o1;->v:Landroidx/compose/runtime/e5;

    .line 54
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/a3;->h(Landroidx/compose/runtime/e5;)V

    .line 57
    return-void
.end method

.method public final s0(Landroidx/compose/foundation/lazy/y;I)I
    .locals 1
    .param p1    # Landroidx/compose/foundation/lazy/y;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/o1;->e:Landroidx/compose/foundation/lazy/c1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/lazy/c1;->j(Landroidx/compose/foundation/lazy/y;I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final z(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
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
    instance-of v0, p3, Landroidx/compose/foundation/lazy/o1$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/lazy/o1$c;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/lazy/o1$c;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/lazy/o1$c;->c:I

    .line 19
    :goto_0
    move-object v4, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Landroidx/compose/foundation/lazy/o1$c;

    .line 23
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/lazy/o1$c;-><init>(Landroidx/compose/foundation/lazy/o1;Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p3, v4, Landroidx/compose/foundation/lazy/o1$c;->a:Ljava/lang/Object;

    .line 29
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v4, Landroidx/compose/foundation/lazy/o1$c;->c:I

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 37
    if-ne v1, v2, :cond_1

    .line 39
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    move-object v1, p0

    .line 43
    goto :goto_2

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    move-object v1, p0

    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    :try_start_1
    iput-boolean v2, p0, Landroidx/compose/foundation/lazy/o1;->i:Z

    .line 61
    new-instance v3, Landroidx/compose/foundation/lazy/o1$d;

    .line 63
    const/4 p3, 0x0

    .line 64
    invoke-direct {v3, p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o1$d;-><init>(Landroidx/compose/foundation/lazy/o1;IILkotlin/coroutines/Continuation;)V

    .line 67
    iput v2, v4, Landroidx/compose/foundation/lazy/o1$c;->c:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 69
    const/4 v2, 0x0

    .line 70
    const/4 v5, 0x1

    .line 71
    const/4 v6, 0x0

    .line 72
    move-object v1, p0

    .line 73
    :try_start_2
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/gestures/b5;->i(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 76
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 77
    if-ne p1, v0, :cond_3

    .line 79
    return-object v0

    .line 80
    :cond_3
    :goto_2
    iput-boolean v7, v1, Landroidx/compose/foundation/lazy/o1;->i:Z

    .line 82
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    return-object p1

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    :goto_3
    move-object p1, v0

    .line 87
    goto :goto_4

    .line 88
    :catchall_2
    move-exception v0

    .line 89
    move-object v1, p0

    .line 90
    goto :goto_3

    .line 91
    :goto_4
    iput-boolean v7, v1, Landroidx/compose/foundation/lazy/o1;->i:Z

    .line 93
    throw p1
.end method
