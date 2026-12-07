.class public Landroidx/constraintlayout/compose/carousel/b;
.super Ljava/lang/Object;
.source "CarouselSwipeable.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/compose/carousel/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,850:1\n21#2:851\n23#2:855\n50#3:852\n55#3:854\n107#4:853\n81#5:856\n107#5,2:857\n81#5:859\n107#5,2:860\n81#5:862\n107#5,2:863\n81#5:894\n107#5,2:895\n81#5:900\n107#5,2:901\n1#6:865\n2333#7,14:866\n2333#7,14:880\n79#8:897\n112#8,2:898\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n*L\n123#1:851\n123#1:855\n123#1:852\n123#1:854\n123#1:853\n89#1:856\n89#1:857,2\n93#1:859\n93#1:860,2\n120#1:862\n120#1:863,2\n183#1:894\n183#1:895,2\n187#1:900\n187#1:901,2\n162#1:866,14\n168#1:880,14\n185#1:897\n185#1:898,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0011\u0018\u0000 x*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0001,BD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\u0008\u0002\u0010\u000c\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u0000H\u0086@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\u0008\u0002\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@\u00a2\u0006\u0004\u0008!\u0010\"J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008$\u0010\u0012J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005\u00a2\u0006\u0004\u0008&\u0010\'R \u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R5\u0010\u000c\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R+\u00107\u001a\u00028\u00002\u0006\u00100\u001a\u00028\u00008F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R+\u0010=\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00088\u00102\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010@R\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010@R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050F8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u00102RC\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0014\u00102\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010\u0019R&\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010NR\"\u0010U\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010K\u001a\u0004\u0008Q\u0010R\"\u0004\u0008S\u0010TR\"\u0010X\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010K\u001a\u0004\u0008V\u0010R\"\u0004\u0008W\u0010TRO\u0010^\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Y2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Y8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008I\u00102\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010]R+\u0010a\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008*\u0010@\u001a\u0004\u0008_\u0010R\"\u0004\u0008`\u0010TR/\u0010g\u001a\u0004\u0018\u00010b2\u0008\u00100\u001a\u0004\u0018\u00010b8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008.\u00102\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR\u001a\u0010l\u001a\u00020h8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00083\u0010i\u001a\u0004\u0008j\u0010kR\u0011\u0010p\u001a\u00020m8F\u00a2\u0006\u0006\u001a\u0004\u0008n\u0010oR\u0011\u0010r\u001a\u00020m8F\u00a2\u0006\u0006\u001a\u0004\u0008q\u0010oR\u0011\u0010\u001d\u001a\u00028\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008s\u00104R\u0017\u0010w\u001a\u0008\u0012\u0004\u0012\u00028\u00000t8F\u00a2\u0006\u0006\u001a\u0004\u0008u\u0010vR\u0011\u0010y\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008x\u0010R\u00a8\u0006z"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/carousel/b;",
        "T",
        "",
        "initialValue",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpec",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "newValue",
        "",
        "confirmStateChange",
        "<init>",
        "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V",
        "target",
        "",
        "N",
        "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "spec",
        "i",
        "(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "newAnchors",
        "l",
        "(Ljava/util/Map;)V",
        "oldAnchors",
        "E",
        "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "targetValue",
        "O",
        "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "anim",
        "j",
        "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "velocity",
        "D",
        "delta",
        "C",
        "(F)F",
        "a",
        "Landroidx/compose/animation/core/n;",
        "n",
        "()Landroidx/compose/animation/core/n;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "o",
        "()Lkotlin/jvm/functions/Function1;",
        "<set-?>",
        "c",
        "Landroidx/compose/runtime/e5;",
        "p",
        "()Ljava/lang/Object;",
        "H",
        "(Ljava/lang/Object;)V",
        "currentValue",
        "d",
        "B",
        "()Z",
        "G",
        "(Z)V",
        "isAnimationRunning",
        "Landroidx/compose/runtime/b5;",
        "e",
        "Landroidx/compose/runtime/b5;",
        "offsetState",
        "f",
        "overflowState",
        "g",
        "absoluteOffset",
        "Landroidx/compose/runtime/e5;",
        "h",
        "animationTarget",
        "m",
        "()Ljava/util/Map;",
        "F",
        "anchors",
        "Lkotlinx/coroutines/flow/i;",
        "Lkotlinx/coroutines/flow/i;",
        "latestNonEmptyAnchorsFlow",
        "k",
        "t",
        "()F",
        "J",
        "(F)V",
        "minBound",
        "s",
        "I",
        "maxBound",
        "Lkotlin/Function2;",
        "z",
        "()Lkotlin/jvm/functions/Function2;",
        "L",
        "(Lkotlin/jvm/functions/Function2;)V",
        "thresholds",
        "A",
        "M",
        "velocityThreshold",
        "Landroidx/constraintlayout/compose/carousel/e;",
        "x",
        "()Landroidx/constraintlayout/compose/carousel/e;",
        "K",
        "(Landroidx/constraintlayout/compose/carousel/e;)V",
        "resistance",
        "Landroidx/compose/foundation/gestures/x2;",
        "Landroidx/compose/foundation/gestures/x2;",
        "r",
        "()Landroidx/compose/foundation/gestures/x2;",
        "draggableState",
        "Landroidx/compose/runtime/d2;",
        "u",
        "()Landroidx/compose/runtime/d2;",
        "offset",
        "v",
        "overflow",
        "y",
        "Landroidx/constraintlayout/compose/carousel/f;",
        "w",
        "()Landroidx/constraintlayout/compose/carousel/f;",
        "progress",
        "q",
        "direction",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,850:1\n21#2:851\n23#2:855\n50#3:852\n55#3:854\n107#4:853\n81#5:856\n107#5,2:857\n81#5:859\n107#5,2:860\n81#5:862\n107#5,2:863\n81#5:894\n107#5,2:895\n81#5:900\n107#5,2:901\n1#6:865\n2333#7,14:866\n2333#7,14:880\n79#8:897\n112#8,2:898\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n*L\n123#1:851\n123#1:855\n123#1:852\n123#1:854\n123#1:853\n89#1:856\n89#1:857,2\n93#1:859\n93#1:860,2\n120#1:862\n120#1:863,2\n183#1:894\n183#1:895,2\n187#1:900\n187#1:901,2\n162#1:866,14\n168#1:880,14\n185#1:897\n185#1:898,2\n*E\n"
    }
.end annotation


# static fields
.field public static final q:Landroidx/constraintlayout/compose/carousel/b$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final r:I


# instance fields
.field private final a:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i<",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:F

.field private l:F

.field private final m:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/foundation/gestures/x2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/carousel/b$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/compose/carousel/b;->q:Landroidx/constraintlayout/compose/carousel/b$b;

    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/constraintlayout/compose/carousel/b;->a:Landroidx/compose/animation/core/n;

    .line 3
    iput-object p3, p0, Landroidx/constraintlayout/compose/carousel/b;->b:Lkotlin/jvm/functions/Function1;

    const/4 p2, 0x0

    const/4 p3, 0x2

    .line 4
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->d:Landroidx/compose/runtime/e5;

    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 7
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->f:Landroidx/compose/runtime/b5;

    .line 8
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->g:Landroidx/compose/runtime/b5;

    .line 9
    invoke-static {p2, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->h:Landroidx/compose/runtime/e5;

    .line 10
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->i:Landroidx/compose/runtime/e5;

    .line 11
    new-instance v0, Landroidx/constraintlayout/compose/carousel/b$f;

    invoke-direct {v0, p0}, Landroidx/constraintlayout/compose/carousel/b$f;-><init>(Landroidx/constraintlayout/compose/carousel/b;)V

    invoke-static {v0}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    move-result-object v0

    .line 12
    new-instance v1, Landroidx/constraintlayout/compose/carousel/b$k;

    invoke-direct {v1, v0}, Landroidx/constraintlayout/compose/carousel/b$k;-><init>(Lkotlinx/coroutines/flow/i;)V

    const/4 v0, 0x1

    .line 13
    invoke-static {v1, v0}, Lkotlinx/coroutines/flow/k;->T1(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->j:Lkotlinx/coroutines/flow/i;

    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 14
    iput v0, p0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 15
    iput v0, p0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 16
    sget-object v0, Landroidx/constraintlayout/compose/carousel/b$l;->b:Landroidx/constraintlayout/compose/carousel/b$l;

    invoke-static {v0, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->m:Landroidx/compose/runtime/e5;

    .line 17
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->n:Landroidx/compose/runtime/b5;

    .line 18
    invoke-static {p2, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->o:Landroidx/compose/runtime/e5;

    .line 19
    new-instance p1, Landroidx/constraintlayout/compose/carousel/b$e;

    invoke-direct {p1, p0}, Landroidx/constraintlayout/compose/carousel/b$e;-><init>(Landroidx/constraintlayout/compose/carousel/b;)V

    invoke-static {p1}, Landroidx/compose/foundation/gestures/u2;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/x2;

    move-result-object p1

    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->p:Landroidx/compose/foundation/gestures/x2;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 20
    sget-object p2, Landroidx/constraintlayout/compose/carousel/g;->a:Landroidx/constraintlayout/compose/carousel/g;

    invoke-virtual {p2}, Landroidx/constraintlayout/compose/carousel/g;->a()Landroidx/compose/animation/core/s2;

    move-result-object p2

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 21
    sget-object p3, Landroidx/constraintlayout/compose/carousel/b$a;->b:Landroidx/constraintlayout/compose/carousel/b$a;

    .line 22
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/carousel/b;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final G(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final H(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final N(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->p:Landroidx/compose/foundation/gestures/x2;

    .line 3
    new-instance v2, Landroidx/constraintlayout/compose/carousel/b$i;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p1, p0, v1}, Landroidx/constraintlayout/compose/carousel/b$i;-><init>(FLandroidx/constraintlayout/compose/carousel/b;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v3, p2

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/x2;->c(Landroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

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

.method public static final synthetic a(Landroidx/constraintlayout/compose/carousel/b;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/carousel/b;->i(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/carousel/b;->g:Landroidx/compose/runtime/b5;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/e5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/carousel/b;->h:Landroidx/compose/runtime/e5;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/compose/carousel/b;->f:Landroidx/compose/runtime/b5;

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/constraintlayout/compose/carousel/b;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/carousel/b;->G(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic g(Landroidx/constraintlayout/compose/carousel/b;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/carousel/b;->H(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final synthetic h(Landroidx/constraintlayout/compose/carousel/b;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/compose/carousel/b;->N(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->p:Landroidx/compose/foundation/gestures/x2;

    .line 3
    new-instance v2, Landroidx/constraintlayout/compose/carousel/b$c;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p0, p1, p2, v1}, Landroidx/constraintlayout/compose/carousel/b$c;-><init>(Landroidx/constraintlayout/compose/carousel/b;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v3, p3

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/x2;->c(Landroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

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

.method public static synthetic k(Landroidx/constraintlayout/compose/carousel/b;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/constraintlayout/compose/carousel/b;->a:Landroidx/compose/animation/core/n;

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/carousel/b;->j(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: animateTo"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method


# virtual methods
.method public final A()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->n:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final B()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->d:Landroidx/compose/runtime/e5;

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

.method public final C(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->g:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b5;->d()F

    .line 6
    move-result v0

    .line 7
    add-float/2addr v0, p1

    .line 8
    iget p1, p0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 10
    iget v1, p0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 12
    invoke-static {v0, p1, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->g:Landroidx/compose/runtime/b5;

    .line 18
    invoke-interface {v0}, Landroidx/compose/runtime/b5;->d()F

    .line 21
    move-result v0

    .line 22
    sub-float/2addr p1, v0

    .line 23
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    cmpl-float v0, v0, v1

    .line 30
    if-lez v0, :cond_0

    .line 32
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->p:Landroidx/compose/foundation/gestures/x2;

    .line 34
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/x2;->b(F)V

    .line 37
    :cond_0
    return p1
.end method

.method public final D(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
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
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->j:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/constraintlayout/compose/carousel/b$g;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/constraintlayout/compose/carousel/b$g;-><init>(Landroidx/constraintlayout/compose/carousel/b;F)V

    .line 8
    invoke-interface {v0, v1, p2}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p1
.end method

.method public final E(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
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
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;",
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
    instance-of v0, p3, Landroidx/constraintlayout/compose/carousel/b$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/constraintlayout/compose/carousel/b$h;

    .line 8
    iget v1, v0, Landroidx/constraintlayout/compose/carousel/b$h;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/constraintlayout/compose/carousel/b$h;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/constraintlayout/compose/carousel/b$h;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/constraintlayout/compose/carousel/b$h;-><init>(Landroidx/constraintlayout/compose/carousel/b;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/constraintlayout/compose/carousel/b$h;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->f:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 36
    if-eq v2, v5, :cond_3

    .line 38
    if-eq v2, v4, :cond_2

    .line 40
    if-ne v2, v3, :cond_1

    .line 42
    iget p1, v0, Landroidx/constraintlayout/compose/carousel/b$h;->c:F

    .line 44
    iget-object p2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->b:Ljava/lang/Object;

    .line 46
    check-cast p2, Ljava/util/Map;

    .line 48
    iget-object v0, v0, Landroidx/constraintlayout/compose/carousel/b$h;->a:Ljava/lang/Object;

    .line 50
    check-cast v0, Landroidx/constraintlayout/compose/carousel/b;

    .line 52
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    goto/16 :goto_7

    .line 57
    :catchall_0
    move-exception p3

    .line 58
    goto/16 :goto_8

    .line 60
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 62
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    throw p1

    .line 68
    :cond_2
    iget p1, v0, Landroidx/constraintlayout/compose/carousel/b$h;->c:F

    .line 70
    iget-object p2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->b:Ljava/lang/Object;

    .line 72
    check-cast p2, Ljava/util/Map;

    .line 74
    iget-object v2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->a:Ljava/lang/Object;

    .line 76
    check-cast v2, Landroidx/constraintlayout/compose/carousel/b;

    .line 78
    :try_start_1
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 81
    goto/16 :goto_5

    .line 83
    :catchall_1
    move-exception p3

    .line 84
    move-object v0, v2

    .line 85
    goto/16 :goto_8

    .line 87
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 94
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 97
    move-result p3

    .line 98
    if-eqz p3, :cond_7

    .line 100
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/lang/Iterable;

    .line 106
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 109
    move-result-object p1

    .line 110
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 113
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 116
    move-result p1

    .line 117
    iput p1, p0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 119
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Ljava/lang/Iterable;

    .line 125
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 128
    move-result-object p1

    .line 129
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 132
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 135
    move-result p1

    .line 136
    iput p1, p0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 138
    iget-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 140
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 143
    move-result-object p1

    .line 144
    invoke-static {p2, p1}, Landroidx/constraintlayout/compose/carousel/a;->c(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 147
    move-result-object p1

    .line 148
    if-eqz p1, :cond_6

    .line 150
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 153
    move-result p1

    .line 154
    iput v5, v0, Landroidx/constraintlayout/compose/carousel/b$h;->f:I

    .line 156
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/compose/carousel/b;->N(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    move-result-object p1

    .line 160
    if-ne p1, v1, :cond_5

    .line 162
    goto/16 :goto_6

    .line 164
    :cond_5
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    return-object p1

    .line 167
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 169
    const-string p2, "The initial value must have an associated anchor."

    .line 171
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 174
    throw p1

    .line 175
    :cond_7
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    move-result p3

    .line 179
    if-nez p3, :cond_16

    .line 181
    const/high16 p3, -0x800000    # Float.NEGATIVE_INFINITY

    .line 183
    iput p3, p0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 185
    const/high16 p3, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 187
    iput p3, p0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 189
    iget-object p3, p0, Landroidx/constraintlayout/compose/carousel/b;->h:Landroidx/compose/runtime/e5;

    .line 191
    invoke-interface {p3}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 194
    move-result-object p3

    .line 195
    check-cast p3, Ljava/lang/Float;

    .line 197
    const/4 v2, 0x0

    .line 198
    if-eqz p3, :cond_d

    .line 200
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    move-result-object p1

    .line 204
    invoke-static {p2, p1}, Landroidx/constraintlayout/compose/carousel/a;->c(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 207
    move-result-object p1

    .line 208
    if-eqz p1, :cond_8

    .line 210
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 213
    move-result p1

    .line 214
    goto/16 :goto_4

    .line 216
    :cond_8
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Ljava/lang/Iterable;

    .line 222
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 225
    move-result-object v5

    .line 226
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    move-result p1

    .line 230
    if-nez p1, :cond_9

    .line 232
    goto :goto_2

    .line 233
    :cond_9
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 236
    move-result-object v2

    .line 237
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    move-result p1

    .line 241
    if-nez p1, :cond_a

    .line 243
    goto :goto_2

    .line 244
    :cond_a
    move-object p1, v2

    .line 245
    check-cast p1, Ljava/lang/Number;

    .line 247
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 250
    move-result p1

    .line 251
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 254
    move-result v6

    .line 255
    sub-float/2addr p1, v6

    .line 256
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 259
    move-result p1

    .line 260
    :cond_b
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 263
    move-result-object v6

    .line 264
    move-object v7, v6

    .line 265
    check-cast v7, Ljava/lang/Number;

    .line 267
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 270
    move-result v7

    .line 271
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 274
    move-result v8

    .line 275
    sub-float/2addr v7, v8

    .line 276
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 279
    move-result v7

    .line 280
    invoke-static {p1, v7}, Ljava/lang/Float;->compare(FF)I

    .line 283
    move-result v8

    .line 284
    if-lez v8, :cond_c

    .line 286
    move-object v2, v6

    .line 287
    move p1, v7

    .line 288
    :cond_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 291
    move-result v6

    .line 292
    if-nez v6, :cond_b

    .line 294
    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 297
    check-cast v2, Ljava/lang/Number;

    .line 299
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 302
    move-result p1

    .line 303
    goto/16 :goto_4

    .line 305
    :cond_d
    iget-object p3, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 307
    invoke-interface {p3}, Landroidx/compose/runtime/d2;->d()F

    .line 310
    move-result p3

    .line 311
    new-instance v5, Ljava/lang/Float;

    .line 313
    invoke-direct {v5, p3}, Ljava/lang/Float;-><init>(F)V

    .line 316
    invoke-interface {p1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    move-result-object p1

    .line 320
    iget-object p3, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 322
    invoke-interface {p3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 325
    move-result-object p3

    .line 326
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 329
    move-result p3

    .line 330
    if-eqz p3, :cond_e

    .line 332
    iget-object p1, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 334
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 337
    move-result-object p1

    .line 338
    :cond_e
    invoke-static {p2, p1}, Landroidx/constraintlayout/compose/carousel/a;->c(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 341
    move-result-object p1

    .line 342
    if-eqz p1, :cond_f

    .line 344
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 347
    move-result p1

    .line 348
    goto :goto_4

    .line 349
    :cond_f
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 352
    move-result-object p1

    .line 353
    check-cast p1, Ljava/lang/Iterable;

    .line 355
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 358
    move-result-object p1

    .line 359
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 362
    move-result p3

    .line 363
    if-nez p3, :cond_10

    .line 365
    goto :goto_3

    .line 366
    :cond_10
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 369
    move-result-object v2

    .line 370
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 373
    move-result p3

    .line 374
    if-nez p3, :cond_11

    .line 376
    goto :goto_3

    .line 377
    :cond_11
    move-object p3, v2

    .line 378
    check-cast p3, Ljava/lang/Number;

    .line 380
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 383
    move-result p3

    .line 384
    iget-object v5, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 386
    invoke-interface {v5}, Landroidx/compose/runtime/d2;->d()F

    .line 389
    move-result v5

    .line 390
    sub-float/2addr p3, v5

    .line 391
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 394
    move-result p3

    .line 395
    :cond_12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 398
    move-result-object v5

    .line 399
    move-object v6, v5

    .line 400
    check-cast v6, Ljava/lang/Number;

    .line 402
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 405
    move-result v6

    .line 406
    iget-object v7, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 408
    invoke-interface {v7}, Landroidx/compose/runtime/d2;->d()F

    .line 411
    move-result v7

    .line 412
    sub-float/2addr v6, v7

    .line 413
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 416
    move-result v6

    .line 417
    invoke-static {p3, v6}, Ljava/lang/Float;->compare(FF)I

    .line 420
    move-result v7

    .line 421
    if-lez v7, :cond_13

    .line 423
    move-object v2, v5

    .line 424
    move p3, v6

    .line 425
    :cond_13
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 428
    move-result v5

    .line 429
    if-nez v5, :cond_12

    .line 431
    :goto_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 434
    check-cast v2, Ljava/lang/Number;

    .line 436
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 439
    move-result p1

    .line 440
    :goto_4
    :try_start_2
    iget-object p3, p0, Landroidx/constraintlayout/compose/carousel/b;->a:Landroidx/compose/animation/core/n;

    .line 442
    iput-object p0, v0, Landroidx/constraintlayout/compose/carousel/b$h;->a:Ljava/lang/Object;

    .line 444
    iput-object p2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->b:Ljava/lang/Object;

    .line 446
    iput p1, v0, Landroidx/constraintlayout/compose/carousel/b$h;->c:F

    .line 448
    iput v4, v0, Landroidx/constraintlayout/compose/carousel/b$h;->f:I

    .line 450
    invoke-direct {p0, p1, p3, v0}, Landroidx/constraintlayout/compose/carousel/b;->i(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 453
    move-result-object p3
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 454
    if-ne p3, v1, :cond_14

    .line 456
    goto :goto_6

    .line 457
    :cond_14
    move-object v2, p0

    .line 458
    :goto_5
    new-instance p3, Ljava/lang/Float;

    .line 460
    invoke-direct {p3, p1}, Ljava/lang/Float;-><init>(F)V

    .line 463
    invoke-static {p2, p3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    move-result-object p1

    .line 467
    invoke-direct {v2, p1}, Landroidx/constraintlayout/compose/carousel/b;->H(Ljava/lang/Object;)V

    .line 470
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 473
    move-result-object p1

    .line 474
    check-cast p1, Ljava/lang/Iterable;

    .line 476
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 479
    move-result-object p1

    .line 480
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 483
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 486
    move-result p1

    .line 487
    iput p1, v2, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 489
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 492
    move-result-object p1

    .line 493
    check-cast p1, Ljava/lang/Iterable;

    .line 495
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 498
    move-result-object p1

    .line 499
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 502
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 505
    move-result p1

    .line 506
    iput p1, v2, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 508
    goto/16 :goto_9

    .line 510
    :catchall_2
    move-exception p3

    .line 511
    move-object v0, p0

    .line 512
    goto :goto_8

    .line 513
    :catch_0
    move-object v2, p0

    .line 514
    :catch_1
    :try_start_3
    iput-object v2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->a:Ljava/lang/Object;

    .line 516
    iput-object p2, v0, Landroidx/constraintlayout/compose/carousel/b$h;->b:Ljava/lang/Object;

    .line 518
    iput p1, v0, Landroidx/constraintlayout/compose/carousel/b$h;->c:F

    .line 520
    iput v3, v0, Landroidx/constraintlayout/compose/carousel/b$h;->f:I

    .line 522
    invoke-direct {v2, p1, v0}, Landroidx/constraintlayout/compose/carousel/b;->N(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 525
    move-result-object p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 526
    if-ne p3, v1, :cond_15

    .line 528
    :goto_6
    return-object v1

    .line 529
    :cond_15
    move-object v0, v2

    .line 530
    :goto_7
    new-instance p3, Ljava/lang/Float;

    .line 532
    invoke-direct {p3, p1}, Ljava/lang/Float;-><init>(F)V

    .line 535
    invoke-static {p2, p3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 538
    move-result-object p1

    .line 539
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/carousel/b;->H(Ljava/lang/Object;)V

    .line 542
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 545
    move-result-object p1

    .line 546
    check-cast p1, Ljava/lang/Iterable;

    .line 548
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 551
    move-result-object p1

    .line 552
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 555
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 558
    move-result p1

    .line 559
    iput p1, v0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 561
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 564
    move-result-object p1

    .line 565
    check-cast p1, Ljava/lang/Iterable;

    .line 567
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 570
    move-result-object p1

    .line 571
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 574
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 577
    move-result p1

    .line 578
    iput p1, v0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 580
    goto :goto_9

    .line 581
    :goto_8
    new-instance v1, Ljava/lang/Float;

    .line 583
    invoke-direct {v1, p1}, Ljava/lang/Float;-><init>(F)V

    .line 586
    invoke-static {p2, v1}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 589
    move-result-object p1

    .line 590
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/carousel/b;->H(Ljava/lang/Object;)V

    .line 593
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 596
    move-result-object p1

    .line 597
    check-cast p1, Ljava/lang/Iterable;

    .line 599
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 602
    move-result-object p1

    .line 603
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 606
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 609
    move-result p1

    .line 610
    iput p1, v0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 612
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 615
    move-result-object p1

    .line 616
    check-cast p1, Ljava/lang/Iterable;

    .line 618
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 621
    move-result-object p1

    .line 622
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 625
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 628
    move-result p1

    .line 629
    iput p1, v0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 631
    throw p3

    .line 632
    :cond_16
    :goto_9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 634
    return-object p1
.end method

.method public final F(Ljava/util/Map;)V
    .locals 1
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final I(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 3
    return-void
.end method

.method public final J(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 3
    return-void
.end method

.method public final K(Landroidx/constraintlayout/compose/carousel/e;)V
    .locals 1
    .param p1    # Landroidx/constraintlayout/compose/carousel/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final L(Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final M(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->n:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final O(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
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
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->j:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/constraintlayout/compose/carousel/b$j;

    .line 5
    invoke-direct {v1, p1, p0}, Landroidx/constraintlayout/compose/carousel/b$j;-><init>(Ljava/lang/Object;Landroidx/constraintlayout/compose/carousel/b;)V

    .line 8
    invoke-interface {v0, v1, p2}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p1
.end method

.method public final j(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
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
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->j:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/constraintlayout/compose/carousel/b$d;

    .line 5
    invoke-direct {v1, p1, p0, p2}, Landroidx/constraintlayout/compose/carousel/b$d;-><init>(Ljava/lang/Object;Landroidx/constraintlayout/compose/carousel/b;Landroidx/compose/animation/core/n;)V

    .line 8
    invoke-interface {v0, v1, p3}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p1
.end method

.method public final l(Ljava/util/Map;)V
    .locals 2
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 13
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Landroidx/constraintlayout/compose/carousel/a;->c(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 28
    move-result v1

    .line 29
    invoke-interface {v0, v1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 32
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->g:Landroidx/compose/runtime/b5;

    .line 34
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 37
    move-result p1

    .line 38
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    const-string v0, "The initial value must have an associated anchor."

    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1

    .line 50
    :cond_1
    return-void
.end method

.method public final m()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Float;",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    return-object v0
.end method

.method public final n()Landroidx/compose/animation/core/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->a:Landroidx/compose/animation/core/n;

    .line 3
    return-object v0
.end method

.method public final o()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final q()F
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Landroidx/constraintlayout/compose/carousel/a;->c(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 23
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 26
    move-result v1

    .line 27
    sub-float/2addr v1, v0

    .line 28
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 31
    move-result v0

    .line 32
    return v0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    return v0
.end method

.method public final r()Landroidx/compose/foundation/gestures/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->p:Landroidx/compose/foundation/gestures/x2;

    .line 3
    return-object v0
.end method

.method public final s()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/carousel/b;->l:F

    .line 3
    return v0
.end method

.method public final t()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/carousel/b;->k:F

    .line 3
    return v0
.end method

.method public final u()Landroidx/compose/runtime/d2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 3
    return-object v0
.end method

.method public final v()Landroidx/compose/runtime/d2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->f:Landroidx/compose/runtime/b5;

    .line 3
    return-object v0
.end method

.method public final w()Landroidx/constraintlayout/compose/carousel/f;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/constraintlayout/compose/carousel/f<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Landroidx/constraintlayout/compose/carousel/a;->b(FLjava/util/Set;)Ljava/util/List;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    move-result v1

    .line 23
    const/high16 v2, 0x3f800000    # 1.0f

    .line 25
    if-eqz v1, :cond_2

    .line 27
    const/4 v3, 0x1

    .line 28
    const/4 v4, 0x0

    .line 29
    if-eq v1, v3, :cond_1

    .line 31
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->q()F

    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x0

    .line 36
    cmpl-float v1, v1, v2

    .line 38
    if-lez v1, :cond_0

    .line 40
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    move-result-object v0

    .line 48
    new-instance v2, Lkotlin/Pair;

    .line 50
    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    new-instance v2, Lkotlin/Pair;

    .line 64
    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    :goto_0
    invoke-virtual {v2}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/Number;

    .line 73
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 76
    move-result v0

    .line 77
    invoke-virtual {v2}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Ljava/lang/Number;

    .line 83
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 86
    move-result v1

    .line 87
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 90
    move-result-object v2

    .line 91
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 94
    move-result-object v3

    .line 95
    invoke-static {v2, v3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 102
    move-result-object v3

    .line 103
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 106
    move-result-object v4

    .line 107
    invoke-static {v3, v4}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object v3

    .line 111
    iget-object v4, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 113
    invoke-interface {v4}, Landroidx/compose/runtime/d2;->d()F

    .line 116
    move-result v4

    .line 117
    sub-float/2addr v4, v0

    .line 118
    sub-float/2addr v1, v0

    .line 119
    div-float v0, v4, v1

    .line 121
    goto :goto_1

    .line 122
    :cond_1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 125
    move-result-object v1

    .line 126
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 129
    move-result-object v3

    .line 130
    invoke-static {v1, v3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 137
    move-result-object v3

    .line 138
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    move-result-object v0

    .line 142
    invoke-static {v3, v0}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    move-result-object v3

    .line 146
    move v0, v2

    .line 147
    move-object v2, v1

    .line 148
    goto :goto_1

    .line 149
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 151
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 154
    move-result-object v0

    .line 155
    iget-object v1, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 157
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 160
    move-result-object v3

    .line 161
    move v5, v2

    .line 162
    move-object v2, v0

    .line 163
    move v0, v5

    .line 164
    :goto_1
    new-instance v1, Landroidx/constraintlayout/compose/carousel/f;

    .line 166
    invoke-direct {v1, v2, v3, v0}, Landroidx/constraintlayout/compose/carousel/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;F)V

    .line 169
    return-object v1
.end method

.method public final x()Landroidx/constraintlayout/compose/carousel/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/constraintlayout/compose/carousel/e;

    .line 9
    return-object v0
.end method

.method public final y()Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Float;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 14
    move-result v0

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 18
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 25
    move-result-object v0

    .line 26
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 28
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    invoke-static {v0, v2}, Landroidx/constraintlayout/compose/carousel/a;->c(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 41
    move-result v0

    .line 42
    :goto_0
    move v2, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->e:Landroidx/compose/runtime/b5;

    .line 46
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 49
    move-result v0

    .line 50
    goto :goto_0

    .line 51
    :goto_1
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->z()Lkotlin/jvm/functions/Function2;

    .line 62
    move-result-object v4

    .line 63
    const/4 v5, 0x0

    .line 64
    const/high16 v6, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 66
    invoke-static/range {v1 .. v6}, Landroidx/constraintlayout/compose/carousel/a;->a(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F

    .line 69
    move-result v0

    .line 70
    :goto_2
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/carousel/b;->m()Ljava/util/Map;

    .line 73
    move-result-object v1

    .line 74
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 77
    move-result-object v0

    .line 78
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    move-result-object v0

    .line 82
    if-nez v0, :cond_2

    .line 84
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->c:Landroidx/compose/runtime/e5;

    .line 86
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 89
    move-result-object v0

    .line 90
    :cond_2
    return-object v0
.end method

.method public final z()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 9
    return-object v0
.end method
