.class public final Landroidx/compose/animation/core/g5;
.super Ljava/lang/Object;
.source "VectorizedMonoSplineKeyframesSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/z4;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Landroidx/compose/animation/core/v;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/z4<",
        "TV;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVectorizedMonoSplineKeyframesSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,190:1\n65#2:191\n65#2:192\n70#2:195\n425#3:193\n425#3:194\n*S KotlinDebug\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n*L\n50#1:191\n67#1:192\n161#1:195\n82#1:193\n86#1:194\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0010\t\n\u0002\u0008\u0013\n\u0002\u0010\u0014\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0007\u0008\u0001\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00082\u0006\u0010\u0017\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ/\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J/\u0010#\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008#\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R&\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008$\u0010*R\u001a\u0010\u000c\u001a\u00020\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010)\u001a\u0004\u0008,\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0018\u00102\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u00100R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u00108R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010:8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u00100R\u0018\u0010@\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008?\u00100\u00a8\u0006A"
    }
    d2 = {
        "Landroidx/compose/animation/core/g5;",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/z4;",
        "Landroidx/collection/m0;",
        "timestamps",
        "Landroidx/collection/q0;",
        "Lkotlin/Pair;",
        "Landroidx/compose/animation/core/l0;",
        "keyframes",
        "",
        "durationMillis",
        "delayMillis",
        "",
        "periodicBias",
        "<init>",
        "(Landroidx/collection/m0;Landroidx/collection/q0;IIF)V",
        "initialValue",
        "targetValue",
        "initialVelocity",
        "",
        "q",
        "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V",
        "index",
        "p",
        "(I)Landroidx/compose/animation/core/l0;",
        "timeMillis",
        "o",
        "(II)F",
        "n",
        "(I)I",
        "",
        "playTimeNanos",
        "i",
        "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;",
        "g",
        "a",
        "Landroidx/collection/m0;",
        "b",
        "Landroidx/collection/q0;",
        "c",
        "I",
        "()I",
        "d",
        "k",
        "e",
        "F",
        "f",
        "Landroidx/compose/animation/core/v;",
        "valueVector",
        "velocityVector",
        "",
        "h",
        "[F",
        "times",
        "Landroidx/compose/animation/core/v1;",
        "Landroidx/compose/animation/core/v1;",
        "monoSpline",
        "",
        "j",
        "[[F",
        "values",
        "lastInitialValue",
        "l",
        "lastTargetValue",
        "animation-core"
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
        "SMAP\nVectorizedMonoSplineKeyframesSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,190:1\n65#2:191\n65#2:192\n70#2:195\n425#3:193\n425#3:194\n*S KotlinDebug\n*F\n+ 1 VectorizedMonoSplineKeyframesSpec.kt\nandroidx/compose/animation/core/VectorizedMonoSplineKeyframesSpec\n*L\n50#1:191\n67#1:192\n161#1:195\n82#1:193\n86#1:194\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private final a:Landroidx/collection/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q0<",
            "Lkotlin/Pair<",
            "TV;",
            "Landroidx/compose/animation/core/l0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private final d:I

.field private final e:F

.field private f:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:[F

.field private i:Landroidx/compose/animation/core/v1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:[[F
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/collection/m0;Landroidx/collection/q0;IIF)V
    .locals 0
    .param p1    # Landroidx/collection/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/collection/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/m0;",
            "Landroidx/collection/q0<",
            "Lkotlin/Pair<",
            "TV;",
            "Landroidx/compose/animation/core/l0;",
            ">;>;IIF)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/core/g5;->b:Landroidx/collection/q0;

    .line 8
    iput p3, p0, Landroidx/compose/animation/core/g5;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/animation/core/g5;->d:I

    .line 12
    iput p5, p0, Landroidx/compose/animation/core/g5;->e:F

    .line 14
    return-void
.end method

.method private final n(I)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move v1, p1

    .line 8
    invoke-static/range {v0 .. v5}, Landroidx/collection/m0;->f(Landroidx/collection/m0;IIIILjava/lang/Object;)I

    .line 11
    move-result p1

    .line 12
    const/4 v0, -0x1

    .line 13
    if-ge p1, v0, :cond_0

    .line 15
    add-int/lit8 p1, p1, 0x2

    .line 17
    neg-int p1, p1

    .line 18
    :cond_0
    return p1
.end method

.method private final o(II)F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 3
    iget v1, v0, Landroidx/collection/m0;->b:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    const-wide/16 v2, 0x3e8

    .line 9
    if-lt p1, v1, :cond_0

    .line 11
    int-to-float p1, p2

    .line 12
    :goto_0
    long-to-float p2, v2

    .line 13
    div-float/2addr p1, p2

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/collection/m0;->w(I)I

    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 21
    add-int/lit8 v4, p1, 0x1

    .line 23
    invoke-virtual {v1, v4}, Landroidx/collection/m0;->w(I)I

    .line 26
    move-result v1

    .line 27
    if-ne p2, v0, :cond_1

    .line 29
    int-to-float p1, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sub-int/2addr v1, v0

    .line 32
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/g5;->p(I)Landroidx/compose/animation/core/l0;

    .line 35
    move-result-object p1

    .line 36
    sub-int/2addr p2, v0

    .line 37
    int-to-float p2, p2

    .line 38
    int-to-float v1, v1

    .line 39
    div-float/2addr p2, v1

    .line 40
    invoke-interface {p1, p2}, Landroidx/compose/animation/core/l0;->a(F)F

    .line 43
    move-result p1

    .line 44
    mul-float/2addr p1, v1

    .line 45
    int-to-float p2, v0

    .line 46
    add-float/2addr p1, p2

    .line 47
    goto :goto_0
.end method

.method private final p(I)Landroidx/compose/animation/core/l0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/m0;->w(I)I

    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Landroidx/compose/animation/core/g5;->b:Landroidx/collection/q0;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lkotlin/Pair;

    .line 15
    if-eqz p1, :cond_1

    .line 17
    invoke-virtual {p1}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroidx/compose/animation/core/l0;

    .line 23
    if-nez p1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object p1

    .line 27
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method private final q(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TV;TV;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/g5;->f:Landroidx/compose/animation/core/v;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 6
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/compose/animation/core/g5;->f:Landroidx/compose/animation/core/v;

    .line 12
    invoke-virtual {p3}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 15
    move-result-object p3

    .line 16
    iput-object p3, p0, Landroidx/compose/animation/core/g5;->g:Landroidx/compose/animation/core/v;

    .line 18
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 20
    iget p3, p3, Landroidx/collection/m0;->b:I

    .line 22
    new-array v0, p3, [F

    .line 24
    move v2, v1

    .line 25
    :goto_0
    if-ge v2, p3, :cond_0

    .line 27
    iget-object v3, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 29
    invoke-virtual {v3, v2}, Landroidx/collection/m0;->w(I)I

    .line 32
    move-result v3

    .line 33
    int-to-float v3, v3

    .line 34
    const-wide/16 v4, 0x3e8

    .line 36
    long-to-float v4, v4

    .line 37
    div-float/2addr v3, v4

    .line 38
    aput v3, v0, v2

    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iput-object v0, p0, Landroidx/compose/animation/core/g5;->h:[F

    .line 45
    :cond_1
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->i:Landroidx/compose/animation/core/v1;

    .line 47
    if-eqz p3, :cond_3

    .line 49
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->k:Landroidx/compose/animation/core/v;

    .line 51
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result p3

    .line 55
    if-eqz p3, :cond_3

    .line 57
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->l:Landroidx/compose/animation/core/v;

    .line 59
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result p3

    .line 63
    if-nez p3, :cond_2

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    return-void

    .line 67
    :cond_3
    :goto_1
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->k:Landroidx/compose/animation/core/v;

    .line 69
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    move-result p3

    .line 73
    iget-object v0, p0, Landroidx/compose/animation/core/g5;->l:Landroidx/compose/animation/core/v;

    .line 75
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    iput-object p1, p0, Landroidx/compose/animation/core/g5;->k:Landroidx/compose/animation/core/v;

    .line 81
    iput-object p2, p0, Landroidx/compose/animation/core/g5;->l:Landroidx/compose/animation/core/v;

    .line 83
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->b()I

    .line 86
    move-result v2

    .line 87
    iget-object v3, p0, Landroidx/compose/animation/core/g5;->j:[[F

    .line 89
    if-nez v3, :cond_9

    .line 91
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 93
    iget p3, p3, Landroidx/collection/m0;->b:I

    .line 95
    new-array v3, p3, [[F

    .line 97
    move v0, v1

    .line 98
    :goto_2
    if-ge v0, p3, :cond_8

    .line 100
    iget-object v4, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 102
    invoke-virtual {v4, v0}, Landroidx/collection/m0;->w(I)I

    .line 105
    move-result v4

    .line 106
    iget-object v5, p0, Landroidx/compose/animation/core/g5;->b:Landroidx/collection/q0;

    .line 108
    invoke-virtual {v5, v4}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 111
    move-result-object v5

    .line 112
    check-cast v5, Lkotlin/Pair;

    .line 114
    if-nez v4, :cond_4

    .line 116
    if-nez v5, :cond_4

    .line 118
    new-array v4, v2, [F

    .line 120
    move v5, v1

    .line 121
    :goto_3
    if-ge v5, v2, :cond_7

    .line 123
    invoke-virtual {p1, v5}, Landroidx/compose/animation/core/v;->a(I)F

    .line 126
    move-result v6

    .line 127
    aput v6, v4, v5

    .line 129
    add-int/lit8 v5, v5, 0x1

    .line 131
    goto :goto_3

    .line 132
    :cond_4
    iget v6, p0, Landroidx/compose/animation/core/g5;->c:I

    .line 134
    if-ne v4, v6, :cond_5

    .line 136
    if-nez v5, :cond_5

    .line 138
    new-array v4, v2, [F

    .line 140
    move v5, v1

    .line 141
    :goto_4
    if-ge v5, v2, :cond_7

    .line 143
    invoke-virtual {p2, v5}, Landroidx/compose/animation/core/v;->a(I)F

    .line 146
    move-result v6

    .line 147
    aput v6, v4, v5

    .line 149
    add-int/lit8 v5, v5, 0x1

    .line 151
    goto :goto_4

    .line 152
    :cond_5
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 155
    invoke-virtual {v5}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 158
    move-result-object v4

    .line 159
    check-cast v4, Landroidx/compose/animation/core/v;

    .line 161
    new-array v5, v2, [F

    .line 163
    move v6, v1

    .line 164
    :goto_5
    if-ge v6, v2, :cond_6

    .line 166
    invoke-virtual {v4, v6}, Landroidx/compose/animation/core/v;->a(I)F

    .line 169
    move-result v7

    .line 170
    aput v7, v5, v6

    .line 172
    add-int/lit8 v6, v6, 0x1

    .line 174
    goto :goto_5

    .line 175
    :cond_6
    move-object v4, v5

    .line 176
    :cond_7
    aput-object v4, v3, v0

    .line 178
    add-int/lit8 v0, v0, 0x1

    .line 180
    goto :goto_2

    .line 181
    :cond_8
    iput-object v3, p0, Landroidx/compose/animation/core/g5;->j:[[F

    .line 183
    goto :goto_8

    .line 184
    :cond_9
    if-nez p3, :cond_b

    .line 186
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->b:Landroidx/collection/q0;

    .line 188
    invoke-virtual {p3, v1}, Landroidx/collection/q0;->e(I)Z

    .line 191
    move-result p3

    .line 192
    if-nez p3, :cond_b

    .line 194
    iget-object v4, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 196
    const/4 v6, 0x0

    .line 197
    const/4 v7, 0x0

    .line 198
    const/4 v5, 0x0

    .line 199
    const/4 v8, 0x6

    .line 200
    const/4 v9, 0x0

    .line 201
    invoke-static/range {v4 .. v9}, Landroidx/collection/m0;->f(Landroidx/collection/m0;IIIILjava/lang/Object;)I

    .line 204
    move-result p3

    .line 205
    new-array v4, v2, [F

    .line 207
    move v5, v1

    .line 208
    :goto_6
    if-ge v5, v2, :cond_a

    .line 210
    invoke-virtual {p1, v5}, Landroidx/compose/animation/core/v;->a(I)F

    .line 213
    move-result v6

    .line 214
    aput v6, v4, v5

    .line 216
    add-int/lit8 v5, v5, 0x1

    .line 218
    goto :goto_6

    .line 219
    :cond_a
    aput-object v4, v3, p3

    .line 221
    :cond_b
    if-nez v0, :cond_d

    .line 223
    iget-object p1, p0, Landroidx/compose/animation/core/g5;->b:Landroidx/collection/q0;

    .line 225
    iget p3, p0, Landroidx/compose/animation/core/g5;->c:I

    .line 227
    invoke-virtual {p1, p3}, Landroidx/collection/q0;->e(I)Z

    .line 230
    move-result p1

    .line 231
    if-nez p1, :cond_d

    .line 233
    iget-object v4, p0, Landroidx/compose/animation/core/g5;->a:Landroidx/collection/m0;

    .line 235
    iget v5, p0, Landroidx/compose/animation/core/g5;->c:I

    .line 237
    const/4 v6, 0x0

    .line 238
    const/4 v7, 0x0

    .line 239
    const/4 v8, 0x6

    .line 240
    const/4 v9, 0x0

    .line 241
    invoke-static/range {v4 .. v9}, Landroidx/collection/m0;->f(Landroidx/collection/m0;IIIILjava/lang/Object;)I

    .line 244
    move-result p1

    .line 245
    new-array p3, v2, [F

    .line 247
    :goto_7
    if-ge v1, v2, :cond_c

    .line 249
    invoke-virtual {p2, v1}, Landroidx/compose/animation/core/v;->a(I)F

    .line 252
    move-result v0

    .line 253
    aput v0, p3, v1

    .line 255
    add-int/lit8 v1, v1, 0x1

    .line 257
    goto :goto_7

    .line 258
    :cond_c
    aput-object p3, v3, p1

    .line 260
    :cond_d
    :goto_8
    new-instance p1, Landroidx/compose/animation/core/v1;

    .line 262
    iget-object p2, p0, Landroidx/compose/animation/core/g5;->h:[F

    .line 264
    if-eqz p2, :cond_e

    .line 266
    iget p3, p0, Landroidx/compose/animation/core/g5;->e:F

    .line 268
    invoke-direct {p1, p2, v3, p3}, Landroidx/compose/animation/core/v1;-><init>([F[[FF)V

    .line 271
    iput-object p1, p0, Landroidx/compose/animation/core/g5;->i:Landroidx/compose/animation/core/v1;

    .line 273
    return-void

    .line 274
    :cond_e
    const-string p1, "times"

    .line 276
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 279
    const/4 p1, 0x0

    .line 280
    throw p1
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/g5;->c:I

    .line 3
    return v0
.end method

.method public g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 2
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/32 v0, 0xf4240

    .line 4
    div-long/2addr p1, v0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/x4;->e(Landroidx/compose/animation/core/z4;J)J

    .line 8
    move-result-wide p1

    .line 9
    long-to-int p1, p1

    .line 10
    invoke-direct {p0, p3, p4, p5}, Landroidx/compose/animation/core/g5;->q(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V

    .line 13
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/g5;->n(I)I

    .line 16
    move-result p2

    .line 17
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->g:Landroidx/compose/animation/core/v;

    .line 19
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    iget-object p4, p0, Landroidx/compose/animation/core/g5;->i:Landroidx/compose/animation/core/v1;

    .line 24
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-direct {p0, p2, p1}, Landroidx/compose/animation/core/g5;->o(II)F

    .line 30
    move-result p1

    .line 31
    invoke-virtual {p4, p1, p3, p2}, Landroidx/compose/animation/core/v1;->e(FLandroidx/compose/animation/core/v;I)V

    .line 34
    return-object p3
.end method

.method public i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 2
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTV;TV;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/32 v0, 0xf4240

    .line 4
    div-long/2addr p1, v0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/x4;->e(Landroidx/compose/animation/core/z4;J)J

    .line 8
    move-result-wide p1

    .line 9
    long-to-int p1, p1

    .line 10
    iget-object p2, p0, Landroidx/compose/animation/core/g5;->b:Landroidx/collection/q0;

    .line 12
    invoke-virtual {p2, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lkotlin/Pair;

    .line 18
    if-eqz p2, :cond_0

    .line 20
    invoke-virtual {p2}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroidx/compose/animation/core/v;

    .line 26
    return-object p1

    .line 27
    :cond_0
    iget p2, p0, Landroidx/compose/animation/core/g5;->c:I

    .line 29
    if-lt p1, p2, :cond_1

    .line 31
    return-object p4

    .line 32
    :cond_1
    if-gtz p1, :cond_2

    .line 34
    return-object p3

    .line 35
    :cond_2
    invoke-direct {p0, p3, p4, p5}, Landroidx/compose/animation/core/g5;->q(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)V

    .line 38
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/g5;->n(I)I

    .line 41
    move-result p2

    .line 42
    iget-object p3, p0, Landroidx/compose/animation/core/g5;->f:Landroidx/compose/animation/core/v;

    .line 44
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 47
    iget-object p4, p0, Landroidx/compose/animation/core/g5;->i:Landroidx/compose/animation/core/v1;

    .line 49
    invoke-static {p4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 52
    invoke-direct {p0, p2, p1}, Landroidx/compose/animation/core/g5;->o(II)F

    .line 55
    move-result p1

    .line 56
    invoke-virtual {p4, p1, p3, p2}, Landroidx/compose/animation/core/v1;->b(FLandroidx/compose/animation/core/v;I)V

    .line 59
    return-object p3
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/g5;->d:I

    .line 3
    return v0
.end method
