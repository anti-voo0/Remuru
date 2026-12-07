.class public final Landroidx/compose/animation/core/b5;
.super Ljava/lang/Object;
.source "VectorizedAnimationSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/a5;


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
        "Landroidx/compose/animation/core/a5<",
        "TV;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0014\u0008\u0007\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0008\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B\u0011\u0008\u0016\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0006\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00028\u00008\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001aR\u0016\u0010\u001e\u001a\u00028\u00008\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001a\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/compose/animation/core/b5;",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/a5;",
        "Landroidx/compose/animation/core/x;",
        "anims",
        "<init>",
        "(Landroidx/compose/animation/core/x;)V",
        "Landroidx/compose/animation/core/a1;",
        "anim",
        "(Landroidx/compose/animation/core/a1;)V",
        "",
        "playTimeNanos",
        "initialValue",
        "targetValue",
        "initialVelocity",
        "i",
        "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;",
        "g",
        "e",
        "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;",
        "c",
        "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J",
        "a",
        "Landroidx/compose/animation/core/x;",
        "b",
        "Landroidx/compose/animation/core/v;",
        "valueVector",
        "velocityVector",
        "d",
        "endVelocityVector",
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


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroidx/compose/animation/core/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field private c:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field private d:Landroidx/compose/animation/core/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/animation/core/a1;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/core/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 3
    new-instance v0, Landroidx/compose/animation/core/b5$a;

    invoke-direct {v0, p1}, Landroidx/compose/animation/core/b5$a;-><init>(Landroidx/compose/animation/core/a1;)V

    .line 4
    invoke-direct {p0, v0}, Landroidx/compose/animation/core/b5;-><init>(Landroidx/compose/animation/core/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/animation/core/x;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/animation/core/b5;->a:Landroidx/compose/animation/core/x;

    return-void
.end method


# virtual methods
.method public c(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J
    .locals 8
    .param p1    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TV;TV;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->b()I

    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v3, v0, :cond_0

    .line 10
    iget-object v4, p0, Landroidx/compose/animation/core/b5;->a:Landroidx/compose/animation/core/x;

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/animation/core/x;->get(I)Landroidx/compose/animation/core/a1;

    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {p1, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 19
    move-result v5

    .line 20
    invoke-virtual {p2, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 23
    move-result v6

    .line 24
    invoke-virtual {p3, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 27
    move-result v7

    .line 28
    invoke-interface {v4, v5, v6, v7}, Landroidx/compose/animation/core/a1;->c(FFF)J

    .line 31
    move-result-wide v4

    .line 32
    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 35
    move-result-wide v1

    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-wide v1
.end method

.method public e(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 9
    .param p1    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;TV;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->d:Landroidx/compose/animation/core/v;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p3}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/animation/core/b5;->d:Landroidx/compose/animation/core/v;

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->d:Landroidx/compose/animation/core/v;

    .line 13
    const/4 v1, 0x0

    .line 14
    const-string v2, "endVelocityVector"

    .line 16
    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {v0}, Landroidx/compose/animation/core/v;->b()I

    .line 21
    move-result v0

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v0, :cond_2

    .line 25
    iget-object v4, p0, Landroidx/compose/animation/core/b5;->d:Landroidx/compose/animation/core/v;

    .line 27
    if-eqz v4, :cond_1

    .line 29
    iget-object v5, p0, Landroidx/compose/animation/core/b5;->a:Landroidx/compose/animation/core/x;

    .line 31
    invoke-interface {v5, v3}, Landroidx/compose/animation/core/x;->get(I)Landroidx/compose/animation/core/a1;

    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {p1, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 38
    move-result v6

    .line 39
    invoke-virtual {p2, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 42
    move-result v7

    .line 43
    invoke-virtual {p3, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 46
    move-result v8

    .line 47
    invoke-interface {v5, v6, v7, v8}, Landroidx/compose/animation/core/a1;->f(FFF)F

    .line 50
    move-result v5

    .line 51
    invoke-virtual {v4, v3, v5}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 60
    throw v1

    .line 61
    :cond_2
    iget-object p1, p0, Landroidx/compose/animation/core/b5;->d:Landroidx/compose/animation/core/v;

    .line 63
    if-eqz p1, :cond_3

    .line 65
    return-object p1

    .line 66
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 69
    throw v1

    .line 70
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 73
    throw v1
.end method

.method public g(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 14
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
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->c:Landroidx/compose/animation/core/v;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual/range {p5 .. p5}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/animation/core/b5;->c:Landroidx/compose/animation/core/v;

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->c:Landroidx/compose/animation/core/v;

    .line 13
    const/4 v1, 0x0

    .line 14
    const-string v2, "velocityVector"

    .line 16
    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {v0}, Landroidx/compose/animation/core/v;->b()I

    .line 21
    move-result v0

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v0, :cond_2

    .line 25
    iget-object v4, p0, Landroidx/compose/animation/core/b5;->c:Landroidx/compose/animation/core/v;

    .line 27
    if-eqz v4, :cond_1

    .line 29
    iget-object v5, p0, Landroidx/compose/animation/core/b5;->a:Landroidx/compose/animation/core/x;

    .line 31
    invoke-interface {v5, v3}, Landroidx/compose/animation/core/x;->get(I)Landroidx/compose/animation/core/a1;

    .line 34
    move-result-object v6

    .line 35
    move-object/from16 v5, p3

    .line 37
    invoke-virtual {v5, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 40
    move-result v9

    .line 41
    move-object/from16 v12, p4

    .line 43
    invoke-virtual {v12, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 46
    move-result v10

    .line 47
    move-object/from16 v13, p5

    .line 49
    invoke-virtual {v13, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 52
    move-result v11

    .line 53
    move-wide v7, p1

    .line 54
    invoke-interface/range {v6 .. v11}, Landroidx/compose/animation/core/a1;->b(JFFF)F

    .line 57
    move-result v6

    .line 58
    invoke-virtual {v4, v3, v6}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 67
    throw v1

    .line 68
    :cond_2
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->c:Landroidx/compose/animation/core/v;

    .line 70
    if-eqz v0, :cond_3

    .line 72
    return-object v0

    .line 73
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 76
    throw v1

    .line 77
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 80
    throw v1
.end method

.method public i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 14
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
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->b:Landroidx/compose/animation/core/v;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/animation/core/v;->c()Landroidx/compose/animation/core/v;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/animation/core/b5;->b:Landroidx/compose/animation/core/v;

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->b:Landroidx/compose/animation/core/v;

    .line 13
    const/4 v1, 0x0

    .line 14
    const-string v2, "valueVector"

    .line 16
    if-eqz v0, :cond_4

    .line 18
    invoke-virtual {v0}, Landroidx/compose/animation/core/v;->b()I

    .line 21
    move-result v0

    .line 22
    const/4 v3, 0x0

    .line 23
    :goto_0
    if-ge v3, v0, :cond_2

    .line 25
    iget-object v4, p0, Landroidx/compose/animation/core/b5;->b:Landroidx/compose/animation/core/v;

    .line 27
    if-eqz v4, :cond_1

    .line 29
    iget-object v5, p0, Landroidx/compose/animation/core/b5;->a:Landroidx/compose/animation/core/x;

    .line 31
    invoke-interface {v5, v3}, Landroidx/compose/animation/core/x;->get(I)Landroidx/compose/animation/core/a1;

    .line 34
    move-result-object v6

    .line 35
    move-object/from16 v5, p3

    .line 37
    invoke-virtual {v5, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 40
    move-result v9

    .line 41
    move-object/from16 v12, p4

    .line 43
    invoke-virtual {v12, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 46
    move-result v10

    .line 47
    move-object/from16 v13, p5

    .line 49
    invoke-virtual {v13, v3}, Landroidx/compose/animation/core/v;->a(I)F

    .line 52
    move-result v11

    .line 53
    move-wide v7, p1

    .line 54
    invoke-interface/range {v6 .. v11}, Landroidx/compose/animation/core/a1;->g(JFFF)F

    .line 57
    move-result v6

    .line 58
    invoke-virtual {v4, v3, v6}, Landroidx/compose/animation/core/v;->e(IF)V

    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 67
    throw v1

    .line 68
    :cond_2
    iget-object v0, p0, Landroidx/compose/animation/core/b5;->b:Landroidx/compose/animation/core/v;

    .line 70
    if-eqz v0, :cond_3

    .line 72
    return-object v0

    .line 73
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 76
    throw v1

    .line 77
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 80
    throw v1
.end method
