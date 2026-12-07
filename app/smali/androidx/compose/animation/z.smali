.class public final Landroidx/compose/animation/z;
.super Ljava/lang/Object;
.source "AnimateBoundsModifier.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsTransformDeferredAnimation\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,555:1\n136#2:556\n141#2:557\n136#2:561\n136#2:567\n273#3:558\n278#3:559\n273#3:560\n273#3:566\n85#4:562\n117#4,2:563\n150#5:565\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsTransformDeferredAnimation\n*L\n396#1:556\n402#1:557\n430#1:561\n512#1:567\n412#1:558\n417#1:559\n430#1:560\n512#1:566\n445#1:562\n445#1:563,2\n506#1:565\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0008J\u001d\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J=\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010!R$\u0010(\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00108\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R$\u0010+\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00048\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008)\u0010%\u001a\u0004\u0008*\u0010\'R\u0016\u0010.\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R$\u00105\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00080\u00101\u001a\u0004\u00080\u00102\"\u0004\u00083\u00104R\u0016\u00106\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010%R\"\u00108\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010%\u001a\u0004\u0008,\u0010\'\"\u0004\u00087\u0010\u0008R/\u0010?\u001a\u0004\u0018\u00010\r2\u0008\u00109\u001a\u0004\u0018\u00010\r8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u001a\u0004\u0008$\u0010<\"\u0004\u0008=\u0010>R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010%R\u0013\u0010F\u001a\u0004\u0018\u00010\r8F\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010<R\u0011\u0010H\u001a\u00020\u001a8F\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010GR\u0013\u0010#\u001a\u0004\u0018\u00010\r8F\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010<\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/animation/z;",
        "",
        "<init>",
        "()V",
        "Lo0/g;",
        "offset",
        "",
        "n",
        "(J)V",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/animation/y;",
        "boundsTransform",
        "Lo0/j;",
        "a",
        "(Lkotlinx/coroutines/r0;Landroidx/compose/animation/y;)Lo0/j;",
        "Lo0/n;",
        "size",
        "p",
        "position",
        "m",
        "(JJ)V",
        "Landroidx/compose/ui/layout/b1;",
        "lookaheadScope",
        "Landroidx/compose/ui/layout/t2$a;",
        "placementScope",
        "",
        "directManipulationParentsDirty",
        "includeMotionFrameOfReference",
        "o",
        "(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/t2$a;Lkotlinx/coroutines/r0;ZZLandroidx/compose/animation/y;)V",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/animation/core/u;",
        "Landroidx/compose/animation/core/c;",
        "animatable",
        "value",
        "b",
        "J",
        "g",
        "()J",
        "targetSize",
        "c",
        "f",
        "targetOffset",
        "d",
        "Z",
        "isPending",
        "Landroidx/compose/animation/g1;",
        "e",
        "Landroidx/compose/animation/g1;",
        "()Landroidx/compose/animation/g1;",
        "l",
        "(Landroidx/compose/animation/g1;)V",
        "lookaheadAnimationVisualDebugHelper",
        "currentPosition",
        "k",
        "currentSize",
        "<set-?>",
        "h",
        "Landroidx/compose/runtime/e5;",
        "()Lo0/j;",
        "j",
        "(Lo0/j;)V",
        "animatedValue",
        "",
        "Landroidx/compose/ui/layout/j0;",
        "i",
        "Ljava/util/List;",
        "directManipulationParents",
        "additionalOffset",
        "currentBounds",
        "()Z",
        "isIdle",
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
        "SMAP\nAnimateBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsTransformDeferredAnimation\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,555:1\n136#2:556\n141#2:557\n136#2:561\n136#2:567\n273#3:558\n278#3:559\n273#3:560\n273#3:566\n85#4:562\n117#4,2:563\n150#5:565\n*S KotlinDebug\n*F\n+ 1 AnimateBoundsModifier.kt\nandroidx/compose/animation/BoundsTransformDeferredAnimation\n*L\n396#1:556\n402#1:557\n430#1:561\n512#1:567\n412#1:558\n417#1:559\n430#1:560\n512#1:566\n445#1:562\n445#1:563,2\n506#1:565\n*E\n"
    }
.end annotation


# static fields
.field public static final k:I = 0x8


# instance fields
.field private a:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:J

.field private c:J

.field private d:Z

.field private e:Landroidx/compose/animation/g1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:J

.field private g:J

.field private final h:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Lo0/n;->a()J

    .line 12
    move-result-wide v1

    .line 13
    iput-wide v1, p0, Landroidx/compose/animation/z;->b:J

    .line 15
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Lo0/g;->b()J

    .line 23
    move-result-wide v2

    .line 24
    iput-wide v2, p0, Landroidx/compose/animation/z;->c:J

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Lo0/g;->b()J

    .line 32
    move-result-wide v2

    .line 33
    iput-wide v2, p0, Landroidx/compose/animation/z;->f:J

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Lo0/n;->a()J

    .line 41
    move-result-wide v2

    .line 42
    iput-wide v2, p0, Landroidx/compose/animation/z;->g:J

    .line 44
    const/4 v0, 0x2

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-static {v2, v2, v0, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Landroidx/compose/animation/z;->h:Landroidx/compose/runtime/e5;

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Lo0/g;->c()J

    .line 58
    move-result-wide v0

    .line 59
    iput-wide v0, p0, Landroidx/compose/animation/z;->j:J

    .line 61
    return-void
.end method

.method private final a(Lkotlinx/coroutines/r0;Landroidx/compose/animation/y;)Lo0/j;
    .locals 13

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->c:J

    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v2, v0

    .line 9
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v2, v2, v4

    .line 16
    if-eqz v2, :cond_1

    .line 18
    iget-wide v2, p0, Landroidx/compose/animation/z;->b:J

    .line 20
    cmp-long v4, v2, v4

    .line 22
    if-eqz v4, :cond_1

    .line 24
    invoke-static {v0, v1, v2, v3}, Lo0/k;->c(JJ)Lo0/j;

    .line 27
    move-result-object v6

    .line 28
    iget-object v0, p0, Landroidx/compose/animation/z;->a:Landroidx/compose/animation/core/c;

    .line 30
    if-nez v0, :cond_0

    .line 32
    new-instance v5, Landroidx/compose/animation/core/c;

    .line 34
    sget-object v0, Lo0/j;->e:Lo0/j$a;

    .line 36
    invoke-static {v0}, Landroidx/compose/animation/core/v4;->S(Lo0/j$a;)Landroidx/compose/animation/core/b4;

    .line 39
    move-result-object v7

    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    const/16 v10, 0xc

    .line 44
    const/4 v11, 0x0

    .line 45
    invoke-direct/range {v5 .. v11}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 48
    move-object v0, v5

    .line 49
    :cond_0
    iput-object v0, p0, Landroidx/compose/animation/z;->a:Landroidx/compose/animation/core/c;

    .line 51
    iget-boolean v1, p0, Landroidx/compose/animation/z;->d:Z

    .line 53
    if-eqz v1, :cond_1

    .line 55
    const/4 v1, 0x0

    .line 56
    iput-boolean v1, p0, Landroidx/compose/animation/z;->d:Z

    .line 58
    sget-object v1, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 60
    new-instance v5, Landroidx/compose/animation/z$a;

    .line 62
    const/4 v10, 0x0

    .line 63
    move-object v9, p0

    .line 64
    move-object v8, p2

    .line 65
    move-object v7, v6

    .line 66
    move-object v6, v0

    .line 67
    invoke-direct/range {v5 .. v10}, Landroidx/compose/animation/z$a;-><init>(Landroidx/compose/animation/core/c;Lo0/j;Landroidx/compose/animation/y;Landroidx/compose/animation/z;Lkotlin/coroutines/Continuation;)V

    .line 70
    move-object p2, v9

    .line 71
    const/4 v12, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v11, 0x1

    .line 74
    move-object v7, p1

    .line 75
    move-object v9, v1

    .line 76
    move-object v10, v5

    .line 77
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    move-object p2, p0

    .line 82
    :goto_0
    iget-object p1, p2, Landroidx/compose/animation/z;->a:Landroidx/compose/animation/core/c;

    .line 84
    if-eqz p1, :cond_3

    .line 86
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lo0/j;

    .line 92
    if-nez p1, :cond_2

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    return-object p1

    .line 96
    :cond_3
    :goto_1
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

.method private final b()Lo0/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/z;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/j;

    .line 9
    return-object v0
.end method

.method private final j(Lo0/j;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/z;->h:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final n(J)V
    .locals 8

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->c:J

    .line 3
    const-wide v2, 0x7fffffff7fffffffL

    .line 8
    and-long/2addr v0, v2

    .line 9
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 14
    cmp-long v0, v0, v4

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 21
    move-result-wide v0

    .line 22
    iget-wide v6, p0, Landroidx/compose/animation/z;->c:J

    .line 24
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 27
    move-result-wide v6

    .line 28
    invoke-static {v0, v1, v6, v7}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, Landroidx/compose/animation/z;->d:Z

    .line 37
    :cond_0
    iput-wide p1, p0, Landroidx/compose/animation/z;->c:J

    .line 39
    iget-wide v0, p0, Landroidx/compose/animation/z;->f:J

    .line 41
    and-long/2addr v0, v2

    .line 42
    cmp-long v0, v0, v4

    .line 44
    if-nez v0, :cond_1

    .line 46
    iput-wide p1, p0, Landroidx/compose/animation/z;->f:J

    .line 48
    :cond_1
    return-void
.end method


# virtual methods
.method public final c()Lo0/j;
    .locals 8
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->g:J

    .line 3
    iget-wide v2, p0, Landroidx/compose/animation/z;->f:J

    .line 5
    const-wide v4, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v4, v2

    .line 11
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long v4, v4, v6

    .line 18
    if-eqz v4, :cond_0

    .line 20
    cmp-long v4, v0, v6

    .line 22
    if-eqz v4, :cond_0

    .line 24
    invoke-static {v2, v3, v0, v1}, Lo0/k;->c(JJ)Lo0/j;

    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return-object v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->g:J

    .line 3
    return-wide v0
.end method

.method public final e()Landroidx/compose/animation/g1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/z;->e:Landroidx/compose/animation/g1;

    .line 3
    return-object v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->c:J

    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->b:J

    .line 3
    return-wide v0
.end method

.method public final h()Lo0/j;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/z;->i()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-direct {p0}, Landroidx/compose/animation/z;->b()Lo0/j;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final i()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/z;->d:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/animation/z;->a:Landroidx/compose/animation/core/c;

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->y()Z

    .line 13
    move-result v0

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public final k(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/animation/z;->g:J

    .line 3
    return-void
.end method

.method public final l(Landroidx/compose/animation/g1;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/g1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/z;->e:Landroidx/compose/animation/g1;

    .line 3
    return-void
.end method

.method public final m(JJ)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/animation/z;->f:J

    .line 3
    iput-wide p3, p0, Landroidx/compose/animation/z;->g:J

    .line 5
    return-void
.end method

.method public final o(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/t2$a;Lkotlinx/coroutines/r0;ZZLandroidx/compose/animation/y;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/layout/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v2

    .line 5
    if-eqz v2, :cond_8

    .line 7
    invoke-interface {p1, p2}, Landroidx/compose/ui/layout/b1;->T(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;

    .line 10
    move-result-object v1

    .line 11
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Lo0/g;->c()J

    .line 19
    move-result-wide v3

    .line 20
    if-nez p5, :cond_7

    .line 22
    if-eqz p4, :cond_7

    .line 24
    iget-object p2, p0, Landroidx/compose/animation/z;->i:Ljava/util/List;

    .line 26
    if-nez p2, :cond_0

    .line 28
    new-instance p2, Ljava/util/ArrayList;

    .line 30
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 33
    :cond_0
    const/4 p4, 0x0

    .line 34
    move-object v0, v2

    .line 35
    :cond_1
    invoke-interface {p1, v0}, Landroidx/compose/ui/layout/b1;->O(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 38
    move-result-object v5

    .line 39
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_5

    .line 45
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->P()Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_4

    .line 51
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 54
    move-result v5

    .line 55
    if-ne v5, p4, :cond_2

    .line 57
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->g(Landroidx/compose/ui/layout/j0;)J

    .line 63
    move-result-wide v5

    .line 64
    invoke-static {v3, v4, v5, v6}, Lo0/g;->w(JJ)J

    .line 67
    move-result-wide v3

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v5

    .line 73
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_3

    .line 79
    invoke-interface {p2, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Landroidx/compose/ui/layout/j0;

    .line 85
    invoke-static {v5}, Landroidx/compose/ui/layout/k0;->g(Landroidx/compose/ui/layout/j0;)J

    .line 88
    move-result-wide v5

    .line 89
    invoke-static {v3, v4, v5, v6}, Lo0/g;->v(JJ)J

    .line 92
    move-result-wide v3

    .line 93
    invoke-interface {p2, p4, v0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 96
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->g(Landroidx/compose/ui/layout/j0;)J

    .line 99
    move-result-wide v5

    .line 100
    invoke-static {v3, v4, v5, v6}, Lo0/g;->w(JJ)J

    .line 103
    move-result-wide v3

    .line 104
    :cond_3
    :goto_0
    add-int/lit8 p4, p4, 0x1

    .line 106
    :cond_4
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->x0()Landroidx/compose/ui/layout/j0;

    .line 109
    move-result-object v0

    .line 110
    if-nez v0, :cond_1

    .line 112
    :cond_5
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 115
    move-result v0

    .line 116
    add-int/lit8 v0, v0, -0x1

    .line 118
    if-gt p4, v0, :cond_6

    .line 120
    :goto_1
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    move-result-object v5

    .line 124
    check-cast v5, Landroidx/compose/ui/layout/j0;

    .line 126
    invoke-static {v5}, Landroidx/compose/ui/layout/k0;->g(Landroidx/compose/ui/layout/j0;)J

    .line 129
    move-result-wide v5

    .line 130
    invoke-static {v3, v4, v5, v6}, Lo0/g;->v(JJ)J

    .line 133
    move-result-wide v3

    .line 134
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 137
    move-result v5

    .line 138
    add-int/lit8 v5, v5, -0x1

    .line 140
    invoke-interface {p2, v5}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 143
    if-eq v0, p4, :cond_6

    .line 145
    add-int/lit8 v0, v0, -0x1

    .line 147
    goto :goto_1

    .line 148
    :cond_6
    iput-object p2, p0, Landroidx/compose/animation/z;->i:Ljava/util/List;

    .line 150
    :cond_7
    iget-wide v5, p0, Landroidx/compose/animation/z;->j:J

    .line 152
    invoke-static {v5, v6, v3, v4}, Lo0/g;->w(JJ)J

    .line 155
    move-result-wide v3

    .line 156
    iput-wide v3, p0, Landroidx/compose/animation/z;->j:J

    .line 158
    const/4 v7, 0x0

    .line 159
    const-wide/16 v3, 0x0

    .line 161
    const/4 v6, 0x2

    .line 162
    move-object v0, p1

    .line 163
    move v5, p5

    .line 164
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/layout/b1;->Y(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 167
    move-result-wide p1

    .line 168
    iget-wide p4, p0, Landroidx/compose/animation/z;->j:J

    .line 170
    invoke-static {p1, p2, p4, p5}, Lo0/g;->w(JJ)J

    .line 173
    move-result-wide p1

    .line 174
    invoke-direct {p0, p1, p2}, Landroidx/compose/animation/z;->n(J)V

    .line 177
    invoke-direct {p0, p3, p6}, Landroidx/compose/animation/z;->a(Lkotlinx/coroutines/r0;Landroidx/compose/animation/y;)Lo0/j;

    .line 180
    move-result-object p1

    .line 181
    iget-wide p2, p0, Landroidx/compose/animation/z;->j:J

    .line 183
    const-wide p4, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 188
    xor-long/2addr p2, p4

    .line 189
    invoke-virtual {p1, p2, p3}, Lo0/j;->T(J)Lo0/j;

    .line 192
    move-result-object p1

    .line 193
    invoke-direct {p0, p1}, Landroidx/compose/animation/z;->j(Lo0/j;)V

    .line 196
    :cond_8
    return-void
.end method

.method public final p(J)V
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/z;->b:J

    .line 3
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/w;->d(J)J

    .line 15
    move-result-wide v0

    .line 16
    iget-wide v4, p0, Landroidx/compose/animation/z;->b:J

    .line 18
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/w;->d(J)J

    .line 21
    move-result-wide v4

    .line 22
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 28
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p0, Landroidx/compose/animation/z;->d:Z

    .line 31
    :cond_0
    iput-wide p1, p0, Landroidx/compose/animation/z;->b:J

    .line 33
    iget-wide v0, p0, Landroidx/compose/animation/z;->g:J

    .line 35
    cmp-long v0, v0, v2

    .line 37
    if-nez v0, :cond_1

    .line 39
    iput-wide p1, p0, Landroidx/compose/animation/z;->g:J

    .line 41
    :cond_1
    return-void
.end method
