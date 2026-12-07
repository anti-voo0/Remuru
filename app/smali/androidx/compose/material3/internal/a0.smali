.class public final Landroidx/compose/material3/internal/a0;
.super Ljava/lang/Object;
.source "AnchoredDraggable.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/internal/a0$a;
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
    value = "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,868:1\n85#2:869\n117#2,2:870\n85#2:872\n85#2:873\n85#2:877\n85#2:881\n117#2,2:882\n85#2:884\n117#2,2:885\n81#3:874\n114#3,2:875\n81#3:878\n114#3,2:879\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n*L\n287#1:869\n287#1:870,2\n295#1:872\n310#1:873\n355#1:877\n374#1:881\n374#1:882,2\n376#1:884\n376#1:885,2\n328#1:874\n328#1:875,2\n371#1:878\n371#1:879,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008-\u0008\u0001\u0018\u0000 u*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u00019By\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\n\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u000c0\n\u0012#\u0008\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\u0004\u0008\u0011\u0010\u0012B\u0089\u0001\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0013\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\n\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u000c0\n\u0012#\u0008\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\u0004\u0008\u0011\u0010\u0015J\'\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0005\u00a2\u0006\u0004\u0008 \u0010!J%\u0010%\u001a\u00020$2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00132\u0008\u0008\u0002\u0010#\u001a\u00028\u0000\u00a2\u0006\u0004\u0008%\u0010&J\u0018\u0010\'\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0004\u0008\'\u0010(J^\u00100\u001a\u00020$2\u0008\u0008\u0002\u0010*\u001a\u00020)2B\u0010/\u001a>\u0008\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u00020+\u00a2\u0006\u0002\u0008.H\u0086@\u00a2\u0006\u0004\u00080\u00101J{\u00103\u001a\u00020$2\u0006\u0010\u001d\u001a\u00028\u00002\u0008\u0008\u0002\u0010*\u001a\u00020)2W\u0010/\u001aS\u0008\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0014\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u001d\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u000202\u00a2\u0006\u0002\u0008.H\u0086@\u00a2\u0006\u0004\u00083\u00104J\u0017\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u00086\u00107J\u0015\u00108\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005\u00a2\u0006\u0004\u00088\u00107R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<R \u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010>\u001a\u0004\u0008?\u0010@R#\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u000c0\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010>\u001a\u0004\u0008B\u0010@R5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008C\u0010:\u001a\u0004\u0008D\u0010<R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u001a\u0010N\u001a\u00020I8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010O\u001a\u00028\u00008F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010UR\u001b\u0010\u001d\u001a\u00028\u00008FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008V\u0010W\u001a\u0004\u0008X\u0010SR\u001b\u0010[\u001a\u00028\u00008@X\u0080\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008Y\u0010W\u001a\u0004\u0008Z\u0010SR+\u0010\u0016\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00058F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\\\u0010]\u001a\u0004\u0008^\u0010!\"\u0004\u0008_\u0010`R\u001b\u0010c\u001a\u00020\u00058GX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008a\u0010W\u001a\u0004\u0008b\u0010!R+\u0010g\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00058F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008d\u0010]\u001a\u0004\u0008e\u0010!\"\u0004\u0008f\u0010`R/\u0010j\u001a\u0004\u0018\u00018\u00002\u0008\u0010O\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00080\u0010Q\u001a\u0004\u0008h\u0010S\"\u0004\u0008i\u0010UR7\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00132\u000c\u0010O\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00138F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00083\u0010Q\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010nR\u0014\u0010q\u001a\u00020,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008o\u0010pR\u0011\u0010t\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010s\u00a8\u0006v"
    }
    d2 = {
        "Landroidx/compose/material3/internal/a0;",
        "T",
        "",
        "initialValue",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "totalDistance",
        "positionalThreshold",
        "Lkotlin/Function0;",
        "velocityThreshold",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "newValue",
        "",
        "confirmValueChange",
        "<init>",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/material3/internal/z1;",
        "anchors",
        "(Ljava/lang/Object;Landroidx/compose/material3/internal/z1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V",
        "offset",
        "currentValue",
        "velocity",
        "r",
        "(FLjava/lang/Object;F)Ljava/lang/Object;",
        "s",
        "(FLjava/lang/Object;)Ljava/lang/Object;",
        "targetValue",
        "S",
        "(Ljava/lang/Object;)Z",
        "K",
        "()F",
        "newAnchors",
        "newTarget",
        "",
        "U",
        "(Landroidx/compose/material3/internal/z1;Ljava/lang/Object;)V",
        "Q",
        "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/z4;",
        "dragPriority",
        "Lkotlin/Function3;",
        "Landroidx/compose/material3/internal/q;",
        "Lkotlin/coroutines/Continuation;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "m",
        "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function4;",
        "n",
        "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "delta",
        "I",
        "(F)F",
        "t",
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "D",
        "()Lkotlin/jvm/functions/Function1;",
        "b",
        "Lkotlin/jvm/functions/Function0;",
        "G",
        "()Lkotlin/jvm/functions/Function0;",
        "c",
        "v",
        "d",
        "x",
        "Landroidx/compose/material3/internal/s2;",
        "e",
        "Landroidx/compose/material3/internal/s2;",
        "dragMutex",
        "Landroidx/compose/foundation/gestures/x2;",
        "f",
        "Landroidx/compose/foundation/gestures/x2;",
        "A",
        "()Landroidx/compose/foundation/gestures/x2;",
        "draggableState",
        "<set-?>",
        "g",
        "Landroidx/compose/runtime/e5;",
        "y",
        "()Ljava/lang/Object;",
        "M",
        "(Ljava/lang/Object;)V",
        "h",
        "Landroidx/compose/runtime/d9;",
        "F",
        "i",
        "w",
        "closestValue",
        "j",
        "Landroidx/compose/runtime/b5;",
        "C",
        "P",
        "(F)V",
        "k",
        "E",
        "progress",
        "l",
        "B",
        "O",
        "lastVelocity",
        "z",
        "N",
        "dragTarget",
        "u",
        "()Landroidx/compose/material3/internal/z1;",
        "L",
        "(Landroidx/compose/material3/internal/z1;)V",
        "o",
        "Landroidx/compose/material3/internal/q;",
        "anchoredDragScope",
        "H",
        "()Z",
        "isAnimationRunning",
        "p",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,868:1\n85#2:869\n117#2,2:870\n85#2:872\n85#2:873\n85#2:877\n85#2:881\n117#2,2:882\n85#2:884\n117#2,2:885\n81#3:874\n114#3,2:875\n81#3:878\n114#3,2:879\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n*L\n287#1:869\n287#1:870,2\n295#1:872\n310#1:873\n355#1:877\n374#1:881\n374#1:882,2\n376#1:884\n376#1:885,2\n328#1:874\n328#1:875,2\n371#1:878\n371#1:879,2\n*E\n"
    }
.end annotation


# static fields
.field public static final p:Landroidx/compose/material3/internal/a0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final q:I


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlin/jvm/functions/Function1;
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

.field private final e:Landroidx/compose/material3/internal/s2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/gestures/x2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Landroidx/compose/material3/internal/q;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/a0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/internal/a0;->p:Landroidx/compose/material3/internal/a0$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/compose/material3/internal/z1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p2    # Landroidx/compose/material3/internal/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move-object v5, p6

    .line 21
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/a0;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V

    .line 22
    invoke-direct {p0, p2}, Landroidx/compose/material3/internal/a0;->L(Landroidx/compose/material3/internal/z1;)V

    .line 23
    invoke-direct {p0, v1}, Landroidx/compose/material3/internal/a0;->S(Ljava/lang/Object;)Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/compose/material3/internal/z1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    .prologue
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_0

    .line 19
    new-instance p6, Landroidx/compose/foundation/gestures/p;

    invoke-direct {p6}, Ljava/lang/Object;-><init>()V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 20
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/internal/a0;-><init>(Ljava/lang/Object;Landroidx/compose/material3/internal/z1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;>;",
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
    iput-object p2, p0, Landroidx/compose/material3/internal/a0;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    iput-object p3, p0, Landroidx/compose/material3/internal/a0;->b:Lkotlin/jvm/functions/Function0;

    .line 4
    iput-object p4, p0, Landroidx/compose/material3/internal/a0;->c:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p5, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 6
    new-instance p2, Landroidx/compose/material3/internal/s2;

    invoke-direct {p2}, Landroidx/compose/material3/internal/s2;-><init>()V

    iput-object p2, p0, Landroidx/compose/material3/internal/a0;->e:Landroidx/compose/material3/internal/s2;

    .line 7
    new-instance p2, Landroidx/compose/material3/internal/a0$g;

    invoke-direct {p2, p0}, Landroidx/compose/material3/internal/a0$g;-><init>(Landroidx/compose/material3/internal/a0;)V

    iput-object p2, p0, Landroidx/compose/material3/internal/a0;->f:Landroidx/compose/foundation/gestures/x2;

    const/4 p2, 0x0

    const/4 p3, 0x2

    .line 8
    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 9
    new-instance p1, Landroidx/compose/material3/internal/u;

    invoke-direct {p1, p0}, Landroidx/compose/material3/internal/u;-><init>(Landroidx/compose/material3/internal/a0;)V

    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->h:Landroidx/compose/runtime/d9;

    .line 10
    new-instance p1, Landroidx/compose/material3/internal/v;

    invoke-direct {p1, p0}, Landroidx/compose/material3/internal/v;-><init>(Landroidx/compose/material3/internal/a0;)V

    invoke-static {p1}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->i:Landroidx/compose/runtime/d9;

    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 11
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 12
    invoke-static {}, Landroidx/compose/runtime/t8;->A()Landroidx/compose/runtime/r8;

    move-result-object p1

    new-instance p4, Landroidx/compose/material3/internal/w;

    invoke-direct {p4, p0}, Landroidx/compose/material3/internal/w;-><init>(Landroidx/compose/material3/internal/a0;)V

    invoke-static {p1, p4}, Landroidx/compose/runtime/t8;->d(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->k:Landroidx/compose/runtime/d9;

    const/4 p1, 0x0

    .line 13
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->l:Landroidx/compose/runtime/b5;

    .line 14
    invoke-static {p2, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->m:Landroidx/compose/runtime/e5;

    .line 15
    invoke-static {}, Landroidx/compose/material3/internal/s;->b()Landroidx/compose/material3/internal/y2;

    move-result-object p1

    invoke-static {p1, p2, p3, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->n:Landroidx/compose/runtime/e5;

    .line 16
    new-instance p1, Landroidx/compose/material3/internal/a0$f;

    invoke-direct {p1, p0}, Landroidx/compose/material3/internal/a0$f;-><init>(Landroidx/compose/material3/internal/a0;)V

    iput-object p1, p0, Landroidx/compose/material3/internal/a0;->o:Landroidx/compose/material3/internal/q;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    .line 17
    new-instance p5, Landroidx/compose/foundation/gestures/p;

    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 18
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/a0;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private static final J(Landroidx/compose/material3/internal/a0;)F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Landroidx/compose/material3/internal/a0;->i:Landroidx/compose/runtime/d9;

    .line 21
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v1, v2}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 28
    move-result v1

    .line 29
    sub-float/2addr v1, v0

    .line 30
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 33
    move-result v2

    .line 34
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_2

    .line 40
    const v3, 0x358637bd    # 1.0E-6f

    .line 43
    cmpl-float v2, v2, v3

    .line 45
    if-lez v2, :cond_2

    .line 47
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->K()F

    .line 50
    move-result p0

    .line 51
    sub-float/2addr p0, v0

    .line 52
    div-float/2addr p0, v1

    .line 53
    cmpg-float v0, p0, v3

    .line 55
    if-gez v0, :cond_0

    .line 57
    const/4 p0, 0x0

    .line 58
    return p0

    .line 59
    :cond_0
    const v0, 0x3f7fffef    # 0.999999f

    .line 62
    cmpl-float v0, p0, v0

    .line 64
    if-lez v0, :cond_1

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return p0

    .line 68
    :cond_2
    :goto_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 70
    return p0
.end method

.method private final L(Landroidx/compose/material3/internal/z1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final M(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final N(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final O(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->l:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final P(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private static final R(Landroidx/compose/material3/internal/a0;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    iget-object v1, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 23
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {p0, v0, v1, v2}, Landroidx/compose/material3/internal/a0;->r(FLjava/lang/Object;F)Ljava/lang/Object;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    iget-object p0, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 35
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    return-object v0
.end method

.method private final S(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->e:Landroidx/compose/material3/internal/s2;

    .line 3
    new-instance v1, Landroidx/compose/material3/internal/x;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/compose/material3/internal/x;-><init>(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/compose/material3/internal/s2;->h(Lkotlin/jvm/functions/Function0;)Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method private static final T(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->o:Landroidx/compose/material3/internal/q;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1, p1}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 10
    move-result v1

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/material3/internal/q;->b(Landroidx/compose/material3/internal/q;FFILjava/lang/Object;)V

    .line 23
    invoke-direct {p0, v4}, Landroidx/compose/material3/internal/a0;->N(Ljava/lang/Object;)V

    .line 26
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->M(Ljava/lang/Object;)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static V(Landroidx/compose/material3/internal/a0;Landroidx/compose/material3/internal/z1;Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_1

    .line 5
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 7
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 10
    move-result p2

    .line 11
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 17
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 19
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 22
    move-result p2

    .line 23
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->b(F)Ljava/lang/Object;

    .line 26
    move-result-object p2

    .line 27
    if-nez p2, :cond_1

    .line 29
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->h:Landroidx/compose/runtime/d9;

    .line 31
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 34
    move-result-object p2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->h:Landroidx/compose/runtime/d9;

    .line 38
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/a0;->U(Landroidx/compose/material3/internal/z1;Ljava/lang/Object;)V

    .line 45
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material3/internal/a0;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/internal/a0;->R(Landroidx/compose/material3/internal/a0;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic c(Landroidx/compose/material3/internal/a0;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/internal/a0;->J(Landroidx/compose/material3/internal/a0;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic e(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/internal/a0;->T(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material3/internal/a0;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/internal/a0;->q(Landroidx/compose/material3/internal/a0;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final h(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final synthetic i(Landroidx/compose/material3/internal/a0;)Landroidx/compose/material3/internal/q;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/internal/a0;->o:Landroidx/compose/material3/internal/q;

    .line 3
    return-object p0
.end method

.method public static final synthetic j(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->N(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public static final synthetic k(Landroidx/compose/material3/internal/a0;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->O(F)V

    .line 4
    return-void
.end method

.method public static final synthetic l(Landroidx/compose/material3/internal/a0;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->P(F)V

    .line 4
    return-void
.end method

.method public static synthetic o(Landroidx/compose/material3/internal/a0;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/internal/a0;->m(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic p(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/material3/internal/a0;->n(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final q(Landroidx/compose/material3/internal/a0;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 11
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    iget-object v1, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 23
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p0, v0, v1}, Landroidx/compose/material3/internal/a0;->s(FLjava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    iget-object p0, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 34
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    return-object v0
.end method

.method private final r(FLjava/lang/Object;F)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FTT;F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p2}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Landroidx/compose/material3/internal/a0;->b:Lkotlin/jvm/functions/Function0;

    .line 11
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Ljava/lang/Number;

    .line 17
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result v2

    .line 21
    cmpg-float v3, v1, p1

    .line 23
    if-nez v3, :cond_0

    .line 25
    return-object p2

    .line 26
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 32
    goto/16 :goto_0

    .line 34
    :cond_1
    if-gez v3, :cond_4

    .line 36
    cmpl-float p3, p3, v2

    .line 38
    const/4 v2, 0x1

    .line 39
    if-ltz p3, :cond_2

    .line 41
    invoke-interface {v0, p1, v2}, Landroidx/compose/material3/internal/z1;->a(FZ)Ljava/lang/Object;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 48
    return-object p1

    .line 49
    :cond_2
    invoke-interface {v0, p1, v2}, Landroidx/compose/material3/internal/z1;->a(FZ)Ljava/lang/Object;

    .line 52
    move-result-object p3

    .line 53
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 56
    invoke-interface {v0, p3}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 59
    move-result v0

    .line 60
    sub-float/2addr v0, v1

    .line 61
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 64
    move-result v0

    .line 65
    iget-object v2, p0, Landroidx/compose/material3/internal/a0;->a:Lkotlin/jvm/functions/Function1;

    .line 67
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Ljava/lang/Number;

    .line 77
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 80
    move-result v0

    .line 81
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 84
    move-result v0

    .line 85
    add-float/2addr v0, v1

    .line 86
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 89
    move-result v0

    .line 90
    cmpg-float p1, p1, v0

    .line 92
    if-gez p1, :cond_3

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    return-object p3

    .line 96
    :cond_4
    neg-float v2, v2

    .line 97
    cmpg-float p3, p3, v2

    .line 99
    const/4 v2, 0x0

    .line 100
    if-gtz p3, :cond_5

    .line 102
    invoke-interface {v0, p1, v2}, Landroidx/compose/material3/internal/z1;->a(FZ)Ljava/lang/Object;

    .line 105
    move-result-object p1

    .line 106
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 109
    return-object p1

    .line 110
    :cond_5
    invoke-interface {v0, p1, v2}, Landroidx/compose/material3/internal/z1;->a(FZ)Ljava/lang/Object;

    .line 113
    move-result-object p3

    .line 114
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 117
    invoke-interface {v0, p3}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 120
    move-result v0

    .line 121
    sub-float v0, v1, v0

    .line 123
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 126
    move-result v0

    .line 127
    iget-object v2, p0, Landroidx/compose/material3/internal/a0;->a:Lkotlin/jvm/functions/Function1;

    .line 129
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 132
    move-result-object v0

    .line 133
    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Ljava/lang/Number;

    .line 139
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 142
    move-result v0

    .line 143
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 146
    move-result v0

    .line 147
    sub-float/2addr v1, v0

    .line 148
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 151
    move-result v0

    .line 152
    const/4 v1, 0x0

    .line 153
    cmpg-float v1, p1, v1

    .line 155
    if-gez v1, :cond_6

    .line 157
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 160
    move-result p1

    .line 161
    cmpg-float p1, p1, v0

    .line 163
    if-gez p1, :cond_7

    .line 165
    goto :goto_0

    .line 166
    :cond_6
    cmpl-float p1, p1, v0

    .line 168
    if-lez p1, :cond_7

    .line 170
    :goto_0
    return-object p2

    .line 171
    :cond_7
    return-object p3
.end method

.method private final s(FLjava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FTT;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p2}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 8
    move-result v1

    .line 9
    cmpg-float v2, v1, p1

    .line 11
    if-nez v2, :cond_0

    .line 13
    return-object p2

    .line 14
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    if-gez v2, :cond_3

    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-interface {v0, p1, v1}, Landroidx/compose/material3/internal/z1;->a(FZ)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_2

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return-object p1

    .line 32
    :cond_3
    const/4 v1, 0x0

    .line 33
    invoke-interface {v0, p1, v1}, Landroidx/compose/material3/internal/z1;->a(FZ)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    if-nez p1, :cond_4

    .line 39
    :goto_0
    return-object p2

    .line 40
    :cond_4
    return-object p1
.end method

.method private final z()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final A()Landroidx/compose/foundation/gestures/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->f:Landroidx/compose/foundation/gestures/x2;

    .line 3
    return-object v0
.end method

.method public final B()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->l:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final C()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final D()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final E()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->k:Landroidx/compose/runtime/d9;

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
    return v0
.end method

.method public final F()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->h:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final G()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final H()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->m:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final I(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 17
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 20
    move-result v0

    .line 21
    :goto_0
    add-float/2addr v0, p1

    .line 22
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Landroidx/compose/material3/internal/z1;->e()F

    .line 29
    move-result p1

    .line 30
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Landroidx/compose/material3/internal/z1;->f()F

    .line 37
    move-result v1

    .line 38
    invoke-static {v0, p1, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public final K()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 15
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    const-string v1, "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"

    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw v0
.end method

.method public final Q(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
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
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->K()F

    .line 10
    move-result v1

    .line 11
    invoke-direct {p0, v1, v0, p1}, Landroidx/compose/material3/internal/a0;->r(FLjava/lang/Object;F)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 17
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/lang/Boolean;

    .line 23
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-static {p0, v1, p1, p2}, Landroidx/compose/material3/internal/s;->f(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 35
    if-ne p1, p2, :cond_0

    .line 37
    return-object p1

    .line 38
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p1

    .line 41
    :cond_1
    invoke-static {p0, v0, p1, p2}, Landroidx/compose/material3/internal/s;->f(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 44
    move-result-object p1

    .line 45
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 47
    if-ne p1, p2, :cond_2

    .line 49
    return-object p1

    .line 50
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    return-object p1
.end method

.method public final U(Landroidx/compose/material3/internal/z1;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Landroidx/compose/material3/internal/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->L(Landroidx/compose/material3/internal/z1;)V

    .line 14
    invoke-direct {p0, p2}, Landroidx/compose/material3/internal/a0;->S(Ljava/lang/Object;)Z

    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-direct {p0, p2}, Landroidx/compose/material3/internal/a0;->N(Ljava/lang/Object;)V

    .line 23
    :cond_0
    return-void
.end method

.method public final m(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p1    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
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
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/internal/q;",
            "-",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;-",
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
    instance-of v0, p3, Landroidx/compose/material3/internal/a0$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/material3/internal/a0$b;

    .line 8
    iget v1, v0, Landroidx/compose/material3/internal/a0$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/internal/a0$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material3/internal/a0$b;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/material3/internal/a0$b;-><init>(Landroidx/compose/material3/internal/a0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/material3/internal/a0$b;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material3/internal/a0$b;->c:I

    .line 31
    const/high16 v3, 0x3f000000    # 0.5f

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 36
    if-ne v2, v4, :cond_1

    .line 38
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 46
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    :try_start_1
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->e:Landroidx/compose/material3/internal/s2;

    .line 57
    new-instance v2, Landroidx/compose/material3/internal/a0$c;

    .line 59
    const/4 v5, 0x0

    .line 60
    invoke-direct {v2, p0, p2, v5}, Landroidx/compose/material3/internal/a0$c;-><init>(Landroidx/compose/material3/internal/a0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)V

    .line 63
    iput v4, v0, Landroidx/compose/material3/internal/a0$b;->c:I

    .line 65
    invoke-virtual {p3, p1, v2, v0}, Landroidx/compose/material3/internal/s2;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    if-ne p1, v1, :cond_3

    .line 71
    return-object v1

    .line 72
    :cond_3
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 75
    move-result-object p1

    .line 76
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 78
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 81
    move-result p2

    .line 82
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->b(F)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_4

    .line 88
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 90
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 93
    move-result p2

    .line 94
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 97
    move-result-object p3

    .line 98
    invoke-interface {p3, p1}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 101
    move-result p3

    .line 102
    sub-float/2addr p2, p3

    .line 103
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 106
    move-result p2

    .line 107
    cmpg-float p2, p2, v3

    .line 109
    if-gtz p2, :cond_4

    .line 111
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 113
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Ljava/lang/Boolean;

    .line 119
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    move-result p2

    .line 123
    if-eqz p2, :cond_4

    .line 125
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->M(Ljava/lang/Object;)V

    .line 128
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    return-object p1

    .line 131
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 134
    move-result-object p2

    .line 135
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 137
    invoke-interface {p3}, Landroidx/compose/runtime/d2;->d()F

    .line 140
    move-result p3

    .line 141
    invoke-interface {p2, p3}, Landroidx/compose/material3/internal/z1;->b(F)Ljava/lang/Object;

    .line 144
    move-result-object p2

    .line 145
    if-eqz p2, :cond_5

    .line 147
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 149
    invoke-interface {p3}, Landroidx/compose/runtime/d2;->d()F

    .line 152
    move-result p3

    .line 153
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 156
    move-result-object v0

    .line 157
    invoke-interface {v0, p2}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 160
    move-result v0

    .line 161
    sub-float/2addr p3, v0

    .line 162
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 165
    move-result p3

    .line 166
    cmpg-float p3, p3, v3

    .line 168
    if-gtz p3, :cond_5

    .line 170
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 172
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    move-result-object p3

    .line 176
    check-cast p3, Ljava/lang/Boolean;

    .line 178
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 181
    move-result p3

    .line 182
    if-eqz p3, :cond_5

    .line 184
    invoke-direct {p0, p2}, Landroidx/compose/material3/internal/a0;->M(Ljava/lang/Object;)V

    .line 187
    :cond_5
    throw p1
.end method

.method public final n(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p2    # Landroidx/compose/foundation/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroidx/compose/foundation/z4;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/material3/internal/q;",
            "-",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;-TT;-",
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
    instance-of v0, p4, Landroidx/compose/material3/internal/a0$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Landroidx/compose/material3/internal/a0$d;

    .line 8
    iget v1, v0, Landroidx/compose/material3/internal/a0$d;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/material3/internal/a0$d;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/material3/internal/a0$d;

    .line 22
    invoke-direct {v0, p0, p4}, Landroidx/compose/material3/internal/a0$d;-><init>(Landroidx/compose/material3/internal/a0;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p4, v0, Landroidx/compose/material3/internal/a0$d;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/material3/internal/a0$d;->c:I

    .line 31
    const/high16 v3, 0x3f000000    # 0.5f

    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 37
    if-ne v2, v4, :cond_1

    .line 39
    :try_start_0
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p1

    .line 53
    :cond_2
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 56
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 59
    move-result-object p4

    .line 60
    invoke-interface {p4, p1}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 63
    move-result p4

    .line 64
    if-eqz p4, :cond_5

    .line 66
    :try_start_1
    iget-object p4, p0, Landroidx/compose/material3/internal/a0;->e:Landroidx/compose/material3/internal/s2;

    .line 68
    new-instance v2, Landroidx/compose/material3/internal/a0$e;

    .line 70
    invoke-direct {v2, p0, p1, p3, v5}, Landroidx/compose/material3/internal/a0$e;-><init>(Landroidx/compose/material3/internal/a0;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V

    .line 73
    iput v4, v0, Landroidx/compose/material3/internal/a0$d;->c:I

    .line 75
    invoke-virtual {p4, p2, v2, v0}, Landroidx/compose/material3/internal/s2;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    if-ne p1, v1, :cond_3

    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    invoke-direct {p0, v5}, Landroidx/compose/material3/internal/a0;->N(Ljava/lang/Object;)V

    .line 85
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 88
    move-result-object p1

    .line 89
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 91
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 94
    move-result p2

    .line 95
    invoke-interface {p1, p2}, Landroidx/compose/material3/internal/z1;->b(F)Ljava/lang/Object;

    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_6

    .line 101
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 103
    invoke-interface {p2}, Landroidx/compose/runtime/d2;->d()F

    .line 106
    move-result p2

    .line 107
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 110
    move-result-object p3

    .line 111
    invoke-interface {p3, p1}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 114
    move-result p3

    .line 115
    sub-float/2addr p2, p3

    .line 116
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 119
    move-result p2

    .line 120
    cmpg-float p2, p2, v3

    .line 122
    if-gtz p2, :cond_6

    .line 124
    iget-object p2, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 126
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    move-result-object p2

    .line 130
    check-cast p2, Ljava/lang/Boolean;

    .line 132
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 135
    move-result p2

    .line 136
    if-eqz p2, :cond_6

    .line 138
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->M(Ljava/lang/Object;)V

    .line 141
    goto :goto_3

    .line 142
    :goto_2
    invoke-direct {p0, v5}, Landroidx/compose/material3/internal/a0;->N(Ljava/lang/Object;)V

    .line 145
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 148
    move-result-object p2

    .line 149
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 151
    invoke-interface {p3}, Landroidx/compose/runtime/d2;->d()F

    .line 154
    move-result p3

    .line 155
    invoke-interface {p2, p3}, Landroidx/compose/material3/internal/z1;->b(F)Ljava/lang/Object;

    .line 158
    move-result-object p2

    .line 159
    if-eqz p2, :cond_4

    .line 161
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 163
    invoke-interface {p3}, Landroidx/compose/runtime/d2;->d()F

    .line 166
    move-result p3

    .line 167
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->u()Landroidx/compose/material3/internal/z1;

    .line 170
    move-result-object p4

    .line 171
    invoke-interface {p4, p2}, Landroidx/compose/material3/internal/z1;->c(Ljava/lang/Object;)F

    .line 174
    move-result p4

    .line 175
    sub-float/2addr p3, p4

    .line 176
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 179
    move-result p3

    .line 180
    cmpg-float p3, p3, v3

    .line 182
    if-gtz p3, :cond_4

    .line 184
    iget-object p3, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 186
    invoke-interface {p3, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    move-result-object p3

    .line 190
    check-cast p3, Ljava/lang/Boolean;

    .line 192
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 195
    move-result p3

    .line 196
    if-eqz p3, :cond_4

    .line 198
    invoke-direct {p0, p2}, Landroidx/compose/material3/internal/a0;->M(Ljava/lang/Object;)V

    .line 201
    :cond_4
    throw p1

    .line 202
    :cond_5
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->M(Ljava/lang/Object;)V

    .line 205
    :cond_6
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    return-object p1
.end method

.method public final t(F)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/internal/a0;->I(F)F

    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 7
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->j:Landroidx/compose/runtime/b5;

    .line 21
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 24
    move-result v0

    .line 25
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/material3/internal/a0;->P(F)V

    .line 28
    sub-float/2addr p1, v0

    .line 29
    return p1
.end method

.method public final u()Landroidx/compose/material3/internal/z1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/material3/internal/z1<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->n:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material3/internal/z1;

    .line 9
    return-object v0
.end method

.method public final v()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final w()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->i:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final x()Lkotlin/jvm/functions/Function1;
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
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->d:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final y()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/a0;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
