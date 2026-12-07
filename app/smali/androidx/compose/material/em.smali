.class public Landroidx/compose/material/em;
.super Ljava/lang/Object;
.source "Swipeable.kt"


# annotations
.annotation build Landroidx/compose/material/ga;
.end annotation

.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material/em$a;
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
    value = "SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,881:1\n17#2:882\n19#2:886\n46#3:883\n51#3:885\n105#4:884\n85#5:887\n117#5,2:888\n85#5:890\n117#5,2:891\n85#5:893\n117#5,2:894\n85#5:925\n117#5,2:926\n85#5:931\n117#5,2:932\n1#6:896\n2423#7,14:897\n2423#7,14:911\n80#8:928\n113#8,2:929\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n*L\n131#1:882\n131#1:886\n131#1:883\n131#1:885\n131#1:884\n97#1:887\n97#1:888,2\n101#1:890\n101#1:891,2\n128#1:893\n128#1:894,2\n191#1:925\n191#1:926,2\n195#1:931\n195#1:932,2\n170#1:897,14\n176#1:911,14\n193#1:928\n193#1:929,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Material\'s Swipeable has been replaced by Foundation\'s AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide."
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0008\'\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0017\u0018\u0000 J*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0001(BD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\u0008\u0002\u0010\u000c\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u0000H\u0087@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\u0008\u0002\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0087@\u00a2\u0006\u0004\u0008!\u0010\"J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008$\u0010\u0012J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005\u00a2\u0006\u0004\u0008&\u0010\'R \u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R5\u0010\u000c\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R+\u00107\u001a\u00028\u00002\u0006\u00100\u001a\u00028\u00008F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R+\u0010=\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00088\u00102\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010@R\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010@R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050F8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u00102RC\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008I\u00102\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010\u0019R&\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160N8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\"\u0010X\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010S\u001a\u0004\u0008T\u0010U\"\u0004\u0008V\u0010WR\"\u0010[\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010S\u001a\u0004\u0008Y\u0010U\"\u0004\u0008Z\u0010WRO\u0010`\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\\2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\\8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008!\u00102\u001a\u0004\u0008]\u0010^\"\u0004\u0008\u0001\u0010_R+\u0010d\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008a\u0010@\u001a\u0004\u0008b\u0010U\"\u0004\u0008c\u0010WR/\u0010k\u001a\u0004\u0018\u00010e2\u0008\u00100\u001a\u0004\u0018\u00010e8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008f\u00102\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR\u001a\u0010p\u001a\u00020l8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010m\u001a\u0004\u0008n\u0010oR\u001a\u0010\u001d\u001a\u00028\u00008FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008S\u0010r\u001a\u0004\u0008q\u00104R \u0010w\u001a\u0008\u0012\u0004\u0012\u00028\u00000s8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008v\u0010r\u001a\u0004\u0008t\u0010uR\u001a\u0010z\u001a\u00020\u00058FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008y\u0010r\u001a\u0004\u0008x\u0010UR\u0017\u0010~\u001a\u0008\u0012\u0004\u0012\u00020\u00050{8F\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010}R\u0018\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00050{8F\u00a2\u0006\u0006\u001a\u0004\u0008\u007f\u0010}\u00a8\u0006\u0081\u0001"
    }
    d2 = {
        "Landroidx/compose/material/em;",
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
        "V",
        "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "spec",
        "l",
        "(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "newAnchors",
        "p",
        "(Ljava/util/Map;)V",
        "oldAnchors",
        "M",
        "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "targetValue",
        "W",
        "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "anim",
        "m",
        "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "velocity",
        "L",
        "delta",
        "K",
        "(F)F",
        "a",
        "Landroidx/compose/animation/core/n;",
        "r",
        "()Landroidx/compose/animation/core/n;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "s",
        "()Lkotlin/jvm/functions/Function1;",
        "<set-?>",
        "c",
        "Landroidx/compose/runtime/e5;",
        "t",
        "()Ljava/lang/Object;",
        "P",
        "(Ljava/lang/Object;)V",
        "currentValue",
        "d",
        "I",
        "()Z",
        "O",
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
        "i",
        "q",
        "()Ljava/util/Map;",
        "N",
        "anchors",
        "Lkotlinx/coroutines/flow/i;",
        "j",
        "Lkotlinx/coroutines/flow/i;",
        "latestNonEmptyAnchorsFlow",
        "k",
        "F",
        "y",
        "()F",
        "R",
        "(F)V",
        "minBound",
        "x",
        "Q",
        "maxBound",
        "Lkotlin/Function2;",
        "G",
        "()Lkotlin/jvm/functions/Function2;",
        "(Lkotlin/jvm/functions/Function2;)V",
        "thresholds",
        "n",
        "H",
        "U",
        "velocityThreshold",
        "Landroidx/compose/material/fh;",
        "o",
        "D",
        "()Landroidx/compose/material/fh;",
        "S",
        "(Landroidx/compose/material/fh;)V",
        "resistance",
        "Landroidx/compose/foundation/gestures/x2;",
        "Landroidx/compose/foundation/gestures/x2;",
        "w",
        "()Landroidx/compose/foundation/gestures/x2;",
        "draggableState",
        "E",
        "()V",
        "Landroidx/compose/material/jl;",
        "B",
        "()Landroidx/compose/material/jl;",
        "C",
        "progress",
        "u",
        "v",
        "direction",
        "Landroidx/compose/runtime/d9;",
        "z",
        "()Landroidx/compose/runtime/d9;",
        "offset",
        "A",
        "overflow",
        "material"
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
        "SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,881:1\n17#2:882\n19#2:886\n46#3:883\n51#3:885\n105#4:884\n85#5:887\n117#5,2:888\n85#5:890\n117#5,2:891\n85#5:893\n117#5,2:894\n85#5:925\n117#5,2:926\n85#5:931\n117#5,2:932\n1#6:896\n2423#7,14:897\n2423#7,14:911\n80#8:928\n113#8,2:929\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n*L\n131#1:882\n131#1:886\n131#1:883\n131#1:885\n131#1:884\n97#1:887\n97#1:888,2\n101#1:890\n101#1:891,2\n128#1:893\n128#1:894,2\n191#1:925\n191#1:926,2\n195#1:931\n195#1:932,2\n170#1:897,14\n176#1:911,14\n193#1:928\n193#1:929,2\n*E\n"
    }
.end annotation


# static fields
.field public static final q:Landroidx/compose/material/em$a;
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
    new-instance v0, Landroidx/compose/material/em$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/em;->q:Landroidx/compose/material/em$a;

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
    iput-object p2, p0, Landroidx/compose/material/em;->a:Landroidx/compose/animation/core/n;

    .line 3
    iput-object p3, p0, Landroidx/compose/material/em;->b:Lkotlin/jvm/functions/Function1;

    const/4 p2, 0x0

    const/4 p3, 0x2

    .line 4
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 5
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/em;->d:Landroidx/compose/runtime/e5;

    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 7
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->f:Landroidx/compose/runtime/b5;

    .line 8
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

    .line 9
    invoke-static {p2, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->h:Landroidx/compose/runtime/e5;

    .line 10
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->i:Landroidx/compose/runtime/e5;

    .line 11
    new-instance v0, Landroidx/compose/material/zl;

    invoke-direct {v0, p0}, Landroidx/compose/material/zl;-><init>(Landroidx/compose/material/em;)V

    invoke-static {v0}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    move-result-object v0

    .line 12
    new-instance v1, Landroidx/compose/material/em$h;

    invoke-direct {v1, v0}, Landroidx/compose/material/em$h;-><init>(Lkotlinx/coroutines/flow/i;)V

    const/4 v0, 0x1

    .line 13
    invoke-static {v1, v0}, Lkotlinx/coroutines/flow/k;->T1(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->j:Lkotlinx/coroutines/flow/i;

    const/high16 v0, -0x800000    # Float.NEGATIVE_INFINITY

    .line 14
    iput v0, p0, Landroidx/compose/material/em;->k:F

    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 15
    iput v0, p0, Landroidx/compose/material/em;->l:F

    .line 16
    new-instance v0, Landroidx/compose/material/am;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {v0, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v0

    iput-object v0, p0, Landroidx/compose/material/em;->m:Landroidx/compose/runtime/e5;

    .line 17
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/em;->n:Landroidx/compose/runtime/b5;

    .line 18
    invoke-static {p2, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/em;->o:Landroidx/compose/runtime/e5;

    .line 19
    new-instance p1, Landroidx/compose/material/bm;

    invoke-direct {p1, p0}, Landroidx/compose/material/bm;-><init>(Landroidx/compose/material/em;)V

    invoke-static {p1}, Landroidx/compose/foundation/gestures/u2;->b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/x2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/em;->p:Landroidx/compose/foundation/gestures/x2;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 20
    sget-object p2, Landroidx/compose/material/sl;->a:Landroidx/compose/material/sl;

    invoke-virtual {p2}, Landroidx/compose/material/sl;->a()Landroidx/compose/animation/core/s2;

    move-result-object p2

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 21
    new-instance p3, Landroidx/compose/foundation/gestures/p;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 22
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/material/em;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static synthetic C()V
    .locals 0
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic F()V
    .locals 0
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final J(Landroidx/compose/material/em;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final O(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final P(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final V(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    iget-object v0, p0, Landroidx/compose/material/em;->p:Landroidx/compose/foundation/gestures/x2;

    .line 3
    new-instance v2, Landroidx/compose/material/em$f;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p1, p0, v1}, Landroidx/compose/material/em$f;-><init>(FLandroidx/compose/material/em;Lkotlin/coroutines/Continuation;)V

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

.method private static final X(FF)F
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public static a(Landroidx/compose/material/em;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(FF)F
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public static synthetic c(Landroidx/compose/material/em;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/em;->o(Landroidx/compose/material/em;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final e(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final synthetic f(Landroidx/compose/material/em;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/material/em;->l(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/material/em;)Landroidx/compose/runtime/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

    .line 3
    return-object p0
.end method

.method public static final synthetic h(Landroidx/compose/material/em;)Landroidx/compose/runtime/e5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/em;->h:Landroidx/compose/runtime/e5;

    .line 3
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/material/em;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material/em;->O(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic j(Landroidx/compose/material/em;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material/em;->P(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final synthetic k(Landroidx/compose/material/em;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/material/em;->V(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final l(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    iget-object v0, p0, Landroidx/compose/material/em;->p:Landroidx/compose/foundation/gestures/x2;

    .line 3
    new-instance v2, Landroidx/compose/material/em$b;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v2, p0, p1, p2, v1}, Landroidx/compose/material/em$b;-><init>(Landroidx/compose/material/em;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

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

.method public static synthetic n(Landroidx/compose/material/em;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/compose/material/em;->a:Landroidx/compose/animation/core/n;

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material/em;->m(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

.method private static final o(Landroidx/compose/material/em;F)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b5;->d()F

    .line 6
    move-result v0

    .line 7
    add-float/2addr v0, p1

    .line 8
    iget p1, p0, Landroidx/compose/material/em;->k:F

    .line 10
    iget v1, p0, Landroidx/compose/material/em;->l:F

    .line 12
    invoke-static {v0, p1, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 15
    move-result p1

    .line 16
    sub-float v1, v0, p1

    .line 18
    invoke-virtual {p0}, Landroidx/compose/material/em;->D()Landroidx/compose/material/fh;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    invoke-virtual {v2, v1}, Landroidx/compose/material/fh;->a(F)F

    .line 27
    move-result v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    :goto_0
    iget-object v3, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 32
    add-float/2addr p1, v2

    .line 33
    invoke-interface {v3, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 36
    iget-object p1, p0, Landroidx/compose/material/em;->f:Landroidx/compose/runtime/b5;

    .line 38
    invoke-interface {p1, v1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 41
    iget-object p0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

    .line 43
    invoke-interface {p0, v0}, Landroidx/compose/runtime/b5;->A(F)V

    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object p0
.end method

.method public static synthetic v()V
    .locals 0
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final A()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->f:Landroidx/compose/runtime/b5;

    .line 3
    return-object v0
.end method

.method public final B()Landroidx/compose/material/jl;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/material/jl<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Landroidx/compose/material/xl;->h(FLjava/util/Set;)Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    move-result v1

    .line 29
    const/high16 v2, 0x3f800000    # 1.0f

    .line 31
    if-eqz v1, :cond_2

    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eq v1, v3, :cond_1

    .line 37
    invoke-virtual {p0}, Landroidx/compose/material/em;->u()F

    .line 40
    move-result v1

    .line 41
    const/4 v2, 0x0

    .line 42
    cmpl-float v1, v1, v2

    .line 44
    if-lez v1, :cond_0

    .line 46
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v0

    .line 54
    new-instance v2, Lkotlin/Pair;

    .line 56
    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v0

    .line 68
    new-instance v2, Lkotlin/Pair;

    .line 70
    invoke-direct {v2, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    :goto_0
    invoke-virtual {v2}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Ljava/lang/Number;

    .line 79
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 82
    move-result v0

    .line 83
    invoke-virtual {v2}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Ljava/lang/Number;

    .line 89
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 92
    move-result v1

    .line 93
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 96
    move-result-object v2

    .line 97
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 100
    move-result-object v3

    .line 101
    invoke-static {v2, v3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 108
    move-result-object v3

    .line 109
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 112
    move-result-object v4

    .line 113
    invoke-static {v3, v4}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    move-result-object v3

    .line 117
    iget-object v4, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 119
    invoke-interface {v4}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 122
    move-result-object v4

    .line 123
    check-cast v4, Ljava/lang/Number;

    .line 125
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 128
    move-result v4

    .line 129
    sub-float/2addr v4, v0

    .line 130
    sub-float/2addr v1, v0

    .line 131
    div-float v0, v4, v1

    .line 133
    goto :goto_1

    .line 134
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 137
    move-result-object v1

    .line 138
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    move-result-object v3

    .line 142
    invoke-static {v1, v3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 149
    move-result-object v3

    .line 150
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    move-result-object v0

    .line 154
    invoke-static {v3, v0}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    move-result-object v3

    .line 158
    move v0, v2

    .line 159
    move-object v2, v1

    .line 160
    goto :goto_1

    .line 161
    :cond_2
    iget-object v0, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 163
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 166
    move-result-object v0

    .line 167
    iget-object v1, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 169
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 172
    move-result-object v3

    .line 173
    move v5, v2

    .line 174
    move-object v2, v0

    .line 175
    move v0, v5

    .line 176
    :goto_1
    new-instance v1, Landroidx/compose/material/jl;

    .line 178
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/material/jl;-><init>(Ljava/lang/Object;Ljava/lang/Object;F)V

    .line 181
    return-object v1
.end method

.method public final D()Landroidx/compose/material/fh;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material/fh;

    .line 9
    return-object v0
.end method

.method public final E()Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->h:Landroidx/compose/runtime/e5;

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
    iget-object v0, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 18
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Number;

    .line 24
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 27
    move-result v1

    .line 28
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 34
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    invoke-static {v0, v2}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 47
    move-result v0

    .line 48
    :goto_0
    move v2, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget-object v0, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 52
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Ljava/lang/Number;

    .line 58
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 61
    move-result v0

    .line 62
    goto :goto_0

    .line 63
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {p0}, Landroidx/compose/material/em;->G()Lkotlin/jvm/functions/Function2;

    .line 74
    move-result-object v4

    .line 75
    const/4 v5, 0x0

    .line 76
    const/high16 v6, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 78
    invoke-static/range {v1 .. v6}, Landroidx/compose/material/xl;->g(FFLjava/util/Set;Lkotlin/jvm/functions/Function2;FF)F

    .line 81
    move-result v0

    .line 82
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 85
    move-result-object v1

    .line 86
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 89
    move-result-object v0

    .line 90
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    move-result-object v0

    .line 94
    if-nez v0, :cond_2

    .line 96
    iget-object v0, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 98
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 101
    move-result-object v0

    .line 102
    :cond_2
    return-object v0
.end method

.method public final G()Lkotlin/jvm/functions/Function2;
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
    iget-object v0, p0, Landroidx/compose/material/em;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 9
    return-object v0
.end method

.method public final H()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->n:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final I()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->d:Landroidx/compose/runtime/e5;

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

.method public final K(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b5;->d()F

    .line 6
    move-result v0

    .line 7
    add-float/2addr v0, p1

    .line 8
    iget p1, p0, Landroidx/compose/material/em;->k:F

    .line 10
    iget v1, p0, Landroidx/compose/material/em;->l:F

    .line 12
    invoke-static {v0, p1, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 15
    move-result p1

    .line 16
    iget-object v0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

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
    iget-object v0, p0, Landroidx/compose/material/em;->p:Landroidx/compose/foundation/gestures/x2;

    .line 34
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/x2;->b(F)V

    .line 37
    :cond_0
    return p1
.end method

.method public final L(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    iget-object v0, p0, Landroidx/compose/material/em;->j:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/compose/material/em$d;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/compose/material/em$d;-><init>(Landroidx/compose/material/em;F)V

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

.method public final M(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    instance-of v0, p3, Landroidx/compose/material/em$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/material/em$e;

    .line 8
    iget v1, v0, Landroidx/compose/material/em$e;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material/em$e;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material/em$e;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/material/em$e;-><init>(Landroidx/compose/material/em;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/material/em$e;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material/em$e;->e:I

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
    iget p1, v0, Landroidx/compose/material/em$e;->b:F

    .line 44
    iget-object p2, v0, Landroidx/compose/material/em$e;->a:Ljava/lang/Object;

    .line 46
    check-cast p2, Ljava/util/Map;

    .line 48
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    goto/16 :goto_8

    .line 53
    :catchall_0
    move-exception p3

    .line 54
    goto/16 :goto_9

    .line 56
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 58
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_2
    iget p1, v0, Landroidx/compose/material/em$e;->b:F

    .line 66
    iget-object p2, v0, Landroidx/compose/material/em$e;->a:Ljava/lang/Object;

    .line 68
    check-cast p2, Ljava/util/Map;

    .line 70
    :try_start_1
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    goto/16 :goto_5

    .line 75
    :cond_3
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 78
    goto :goto_1

    .line 79
    :cond_4
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 82
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 85
    move-result p3

    .line 86
    if-eqz p3, :cond_7

    .line 88
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ljava/lang/Iterable;

    .line 94
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 101
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 104
    move-result p1

    .line 105
    iput p1, p0, Landroidx/compose/material/em;->k:F

    .line 107
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Ljava/lang/Iterable;

    .line 113
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 116
    move-result-object p1

    .line 117
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 120
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 123
    move-result p1

    .line 124
    iput p1, p0, Landroidx/compose/material/em;->l:F

    .line 126
    iget-object p1, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 128
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 131
    move-result-object p1

    .line 132
    invoke-static {p2, p1}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 135
    move-result-object p1

    .line 136
    if-eqz p1, :cond_6

    .line 138
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 141
    move-result p1

    .line 142
    iput v5, v0, Landroidx/compose/material/em$e;->e:I

    .line 144
    invoke-direct {p0, p1, v0}, Landroidx/compose/material/em;->V(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 147
    move-result-object p1

    .line 148
    if-ne p1, v1, :cond_5

    .line 150
    goto/16 :goto_7

    .line 152
    :cond_5
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    return-object p1

    .line 155
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 157
    const-string p2, "The initial value must have an associated anchor."

    .line 159
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 162
    throw p1

    .line 163
    :cond_7
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    move-result p3

    .line 167
    if-nez p3, :cond_16

    .line 169
    const/high16 p3, -0x800000    # Float.NEGATIVE_INFINITY

    .line 171
    iput p3, p0, Landroidx/compose/material/em;->k:F

    .line 173
    const/high16 p3, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 175
    iput p3, p0, Landroidx/compose/material/em;->l:F

    .line 177
    iget-object p3, p0, Landroidx/compose/material/em;->h:Landroidx/compose/runtime/e5;

    .line 179
    invoke-interface {p3}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 182
    move-result-object p3

    .line 183
    check-cast p3, Ljava/lang/Float;

    .line 185
    const/4 v2, 0x0

    .line 186
    if-eqz p3, :cond_d

    .line 188
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    move-result-object p1

    .line 192
    invoke-static {p2, p1}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 195
    move-result-object p1

    .line 196
    if-eqz p1, :cond_8

    .line 198
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 201
    move-result p1

    .line 202
    goto/16 :goto_4

    .line 204
    :cond_8
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 207
    move-result-object p1

    .line 208
    check-cast p1, Ljava/lang/Iterable;

    .line 210
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 213
    move-result-object v5

    .line 214
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 217
    move-result p1

    .line 218
    if-nez p1, :cond_9

    .line 220
    goto :goto_2

    .line 221
    :cond_9
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 224
    move-result-object v2

    .line 225
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 228
    move-result p1

    .line 229
    if-nez p1, :cond_a

    .line 231
    goto :goto_2

    .line 232
    :cond_a
    move-object p1, v2

    .line 233
    check-cast p1, Ljava/lang/Number;

    .line 235
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 238
    move-result p1

    .line 239
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 242
    move-result v6

    .line 243
    sub-float/2addr p1, v6

    .line 244
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 247
    move-result p1

    .line 248
    :cond_b
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    move-result-object v6

    .line 252
    move-object v7, v6

    .line 253
    check-cast v7, Ljava/lang/Number;

    .line 255
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 258
    move-result v7

    .line 259
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 262
    move-result v8

    .line 263
    sub-float/2addr v7, v8

    .line 264
    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    .line 267
    move-result v7

    .line 268
    invoke-static {p1, v7}, Ljava/lang/Float;->compare(FF)I

    .line 271
    move-result v8

    .line 272
    if-lez v8, :cond_c

    .line 274
    move-object v2, v6

    .line 275
    move p1, v7

    .line 276
    :cond_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 279
    move-result v6

    .line 280
    if-nez v6, :cond_b

    .line 282
    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 285
    check-cast v2, Ljava/lang/Number;

    .line 287
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 290
    move-result p1

    .line 291
    goto/16 :goto_4

    .line 293
    :cond_d
    iget-object p3, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 295
    invoke-interface {p3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 298
    move-result-object p3

    .line 299
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    move-result-object p1

    .line 303
    iget-object p3, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 305
    invoke-interface {p3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 308
    move-result-object p3

    .line 309
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 312
    move-result p3

    .line 313
    if-eqz p3, :cond_e

    .line 315
    iget-object p1, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 317
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 320
    move-result-object p1

    .line 321
    :cond_e
    invoke-static {p2, p1}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 324
    move-result-object p1

    .line 325
    if-eqz p1, :cond_f

    .line 327
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 330
    move-result p1

    .line 331
    goto :goto_4

    .line 332
    :cond_f
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 335
    move-result-object p1

    .line 336
    check-cast p1, Ljava/lang/Iterable;

    .line 338
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 341
    move-result-object p1

    .line 342
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 345
    move-result p3

    .line 346
    if-nez p3, :cond_10

    .line 348
    goto :goto_3

    .line 349
    :cond_10
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 352
    move-result-object v2

    .line 353
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 356
    move-result p3

    .line 357
    if-nez p3, :cond_11

    .line 359
    goto :goto_3

    .line 360
    :cond_11
    move-object p3, v2

    .line 361
    check-cast p3, Ljava/lang/Number;

    .line 363
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 366
    move-result p3

    .line 367
    iget-object v5, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 369
    invoke-interface {v5}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 372
    move-result-object v5

    .line 373
    check-cast v5, Ljava/lang/Number;

    .line 375
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 378
    move-result v5

    .line 379
    sub-float/2addr p3, v5

    .line 380
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 383
    move-result p3

    .line 384
    :cond_12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 387
    move-result-object v5

    .line 388
    move-object v6, v5

    .line 389
    check-cast v6, Ljava/lang/Number;

    .line 391
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 394
    move-result v6

    .line 395
    iget-object v7, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 397
    invoke-interface {v7}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 400
    move-result-object v7

    .line 401
    check-cast v7, Ljava/lang/Number;

    .line 403
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 406
    move-result v7

    .line 407
    sub-float/2addr v6, v7

    .line 408
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 411
    move-result v6

    .line 412
    invoke-static {p3, v6}, Ljava/lang/Float;->compare(FF)I

    .line 415
    move-result v7

    .line 416
    if-lez v7, :cond_13

    .line 418
    move-object v2, v5

    .line 419
    move p3, v6

    .line 420
    :cond_13
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 423
    move-result v5

    .line 424
    if-nez v5, :cond_12

    .line 426
    :goto_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 429
    check-cast v2, Ljava/lang/Number;

    .line 431
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 434
    move-result p1

    .line 435
    :goto_4
    :try_start_2
    iget-object p3, p0, Landroidx/compose/material/em;->a:Landroidx/compose/animation/core/n;

    .line 437
    iput-object p2, v0, Landroidx/compose/material/em$e;->a:Ljava/lang/Object;

    .line 439
    iput p1, v0, Landroidx/compose/material/em$e;->b:F

    .line 441
    iput v4, v0, Landroidx/compose/material/em$e;->e:I

    .line 443
    invoke-direct {p0, p1, p3, v0}, Landroidx/compose/material/em;->l(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 446
    move-result-object p3
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 447
    if-ne p3, v1, :cond_14

    .line 449
    goto :goto_7

    .line 450
    :cond_14
    :goto_5
    new-instance p3, Ljava/lang/Float;

    .line 452
    invoke-direct {p3, p1}, Ljava/lang/Float;-><init>(F)V

    .line 455
    :goto_6
    invoke-static {p2, p3}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 458
    move-result-object p1

    .line 459
    invoke-direct {p0, p1}, Landroidx/compose/material/em;->P(Ljava/lang/Object;)V

    .line 462
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 465
    move-result-object p1

    .line 466
    check-cast p1, Ljava/lang/Iterable;

    .line 468
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 471
    move-result-object p1

    .line 472
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 475
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 478
    move-result p1

    .line 479
    iput p1, p0, Landroidx/compose/material/em;->k:F

    .line 481
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 484
    move-result-object p1

    .line 485
    check-cast p1, Ljava/lang/Iterable;

    .line 487
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 490
    move-result-object p1

    .line 491
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 494
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 497
    move-result p1

    .line 498
    iput p1, p0, Landroidx/compose/material/em;->l:F

    .line 500
    goto :goto_a

    .line 501
    :catch_0
    :try_start_3
    iput-object p2, v0, Landroidx/compose/material/em$e;->a:Ljava/lang/Object;

    .line 503
    iput p1, v0, Landroidx/compose/material/em$e;->b:F

    .line 505
    iput v3, v0, Landroidx/compose/material/em$e;->e:I

    .line 507
    invoke-direct {p0, p1, v0}, Landroidx/compose/material/em;->V(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 510
    move-result-object p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 511
    if-ne p3, v1, :cond_15

    .line 513
    :goto_7
    return-object v1

    .line 514
    :cond_15
    :goto_8
    new-instance p3, Ljava/lang/Float;

    .line 516
    invoke-direct {p3, p1}, Ljava/lang/Float;-><init>(F)V

    .line 519
    goto :goto_6

    .line 520
    :goto_9
    new-instance v0, Ljava/lang/Float;

    .line 522
    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    .line 525
    invoke-static {p2, v0}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 528
    move-result-object p1

    .line 529
    invoke-direct {p0, p1}, Landroidx/compose/material/em;->P(Ljava/lang/Object;)V

    .line 532
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 535
    move-result-object p1

    .line 536
    check-cast p1, Ljava/lang/Iterable;

    .line 538
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->o4(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 541
    move-result-object p1

    .line 542
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 545
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 548
    move-result p1

    .line 549
    iput p1, p0, Landroidx/compose/material/em;->k:F

    .line 551
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 554
    move-result-object p1

    .line 555
    check-cast p1, Ljava/lang/Iterable;

    .line 557
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->W3(Ljava/lang/Iterable;)Ljava/lang/Float;

    .line 560
    move-result-object p1

    .line 561
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 564
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 567
    move-result p1

    .line 568
    iput p1, p0, Landroidx/compose/material/em;->l:F

    .line 570
    throw p3

    .line 571
    :cond_16
    :goto_a
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 573
    return-object p1
.end method

.method public final N(Ljava/util/Map;)V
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
    iget-object v0, p0, Landroidx/compose/material/em;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final Q(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material/em;->l:F

    .line 3
    return-void
.end method

.method public final R(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material/em;->k:F

    .line 3
    return-void
.end method

.method public final S(Landroidx/compose/material/fh;)V
    .locals 1
    .param p1    # Landroidx/compose/material/fh;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final T(Lkotlin/jvm/functions/Function2;)V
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
    iget-object v0, p0, Landroidx/compose/material/em;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final U(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->n:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final W(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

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
    iget-object v0, p0, Landroidx/compose/material/em;->j:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/compose/material/em$g;

    .line 5
    invoke-direct {v1, p1, p0}, Landroidx/compose/material/em$g;-><init>(Ljava/lang/Object;Landroidx/compose/material/em;)V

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

.method public final m(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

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
    iget-object v0, p0, Landroidx/compose/material/em;->j:Lkotlinx/coroutines/flow/i;

    .line 3
    new-instance v1, Landroidx/compose/material/em$c;

    .line 5
    invoke-direct {v1, p1, p0, p2}, Landroidx/compose/material/em$c;-><init>(Ljava/lang/Object;Landroidx/compose/material/em;Landroidx/compose/animation/core/n;)V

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

.method public final p(Ljava/util/Map;)V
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
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 13
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 25
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 28
    move-result v1

    .line 29
    invoke-interface {v0, v1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 32
    iget-object v0, p0, Landroidx/compose/material/em;->g:Landroidx/compose/runtime/b5;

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

.method public final q()Ljava/util/Map;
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
    iget-object v0, p0, Landroidx/compose/material/em;->i:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    return-object v0
.end method

.method public final r()Landroidx/compose/animation/core/n;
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
    iget-object v0, p0, Landroidx/compose/material/em;->a:Landroidx/compose/animation/core/n;

    .line 3
    return-object v0
.end method

.method public final s()Lkotlin/jvm/functions/Function1;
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
    iget-object v0, p0, Landroidx/compose/material/em;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final t()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u()F
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/em;->q()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/material/em;->c:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/material/xl;->i(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 23
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Number;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 32
    move-result v1

    .line 33
    sub-float/2addr v1, v0

    .line 34
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 37
    move-result v0

    .line 38
    return v0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    return v0
.end method

.method public final w()Landroidx/compose/foundation/gestures/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->p:Landroidx/compose/foundation/gestures/x2;

    .line 3
    return-object v0
.end method

.method public final x()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/em;->l:F

    .line 3
    return v0
.end method

.method public final y()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/em;->k:F

    .line 3
    return v0
.end method

.method public final z()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/em;->e:Landroidx/compose/runtime/b5;

    .line 3
    return-object v0
.end method
