.class final Landroidx/compose/material3/internal/j2;
.super Landroidx/compose/ui/g0$d;
.source "DraggableAnchors.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDraggableAnchors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DraggableAnchors.kt\nandroidx/compose/material3/internal/DraggableAnchorsNodeV2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,159:1\n30#2:160\n80#3:161\n*S KotlinDebug\n*F\n+ 1 DraggableAnchors.kt\nandroidx/compose/material3/internal/DraggableAnchorsNodeV2\n*L\n126#1:160\n126#1:161\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0002\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u00022\u00020\u0003Bg\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u0012H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\u000c\u0012\u0016\u0012\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR(\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"Rd\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\u000c\u0012\u0016\u0012\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u00105\u001a\u00020/8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u00104\u00a8\u00066"
    }
    d2 = {
        "Landroidx/compose/material3/internal/j2;",
        "T",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/foundation/gestures/y;",
        "state",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/v;",
        "Lkotlin/ParameterName;",
        "name",
        "size",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Lkotlin/Pair;",
        "Landroidx/compose/foundation/gestures/p2;",
        "anchors",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "<init>",
        "(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/u3;)V",
        "",
        "Qb",
        "()V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "p",
        "Landroidx/compose/foundation/gestures/y;",
        "kc",
        "()Landroidx/compose/foundation/gestures/y;",
        "qc",
        "(Landroidx/compose/foundation/gestures/y;)V",
        "q",
        "Lkotlin/jvm/functions/Function2;",
        "ic",
        "()Lkotlin/jvm/functions/Function2;",
        "oc",
        "(Lkotlin/jvm/functions/Function2;)V",
        "r",
        "Landroidx/compose/foundation/gestures/u3;",
        "jc",
        "()Landroidx/compose/foundation/gestures/u3;",
        "pc",
        "(Landroidx/compose/foundation/gestures/u3;)V",
        "",
        "s",
        "Z",
        "didLookahead",
        "lc",
        "()Z",
        "isReverseDirection",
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
        "SMAP\nDraggableAnchors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DraggableAnchors.kt\nandroidx/compose/material3/internal/DraggableAnchorsNodeV2\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,159:1\n30#2:160\n80#3:161\n*S KotlinDebug\n*F\n+ 1 DraggableAnchors.kt\nandroidx/compose/material3/internal/DraggableAnchorsNodeV2\n*L\n126#1:160\n126#1:161\n*E\n"
    }
.end annotation


# instance fields
.field private p:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;+TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Z


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/u3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;+TT;>;>;",
            "Landroidx/compose/foundation/gestures/u3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/j2;->q:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 10
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/ui/layout/t2;FFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/internal/j2;->nc(Landroidx/compose/ui/layout/t2;FFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic hc(Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/internal/j2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/internal/j2;->mc(Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/internal/j2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final lc()Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/material3/internal/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 15
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 17
    if-ne v0, v1, :cond_0

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method private static final mc(Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/internal/j2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    iget-object p0, p1, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 12
    move-result-object p0

    .line 13
    iget-object v0, p1, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->H()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {p0, v0}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 22
    move-result p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p0, p1, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 29
    move-result p0

    .line 30
    :goto_0
    invoke-direct {p1}, Landroidx/compose/material3/internal/j2;->lc()Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 36
    const/high16 v0, -0x40800000    # -1.0f

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 41
    :goto_1
    iget-object p1, p1, Landroidx/compose/material3/internal/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 43
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 45
    const/4 v2, 0x0

    .line 46
    if-ne p1, v1, :cond_2

    .line 48
    mul-float/2addr v0, p0

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move v0, v2

    .line 51
    :goto_2
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 53
    if-ne p1, v1, :cond_3

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move p0, v2

    .line 57
    :goto_3
    new-instance p1, Landroidx/compose/material3/internal/i2;

    .line 59
    invoke-direct {p1, p2, v0, p0}, Landroidx/compose/material3/internal/i2;-><init>(Landroidx/compose/ui/layout/t2;FF)V

    .line 62
    invoke-virtual {p3, p1}, Landroidx/compose/ui/layout/t2$a;->Q0(Lkotlin/jvm/functions/Function1;)V

    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    return-object p0
.end method

.method private static final nc(Landroidx/compose/ui/layout/t2;FFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 4
    move-result v2

    .line 5
    invoke-static {p2}, Lkotlin/math/MathKt;->L0(F)I

    .line 8
    move-result v3

    .line 9
    const/4 v5, 0x4

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v0, p3

    .line 14
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method


# virtual methods
.method public Qb()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/material3/internal/j2;->s:Z

    .line 4
    return-void
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-boolean v0, p0, Landroidx/compose/material3/internal/j2;->s:Z

    .line 13
    if-nez v0, :cond_1

    .line 15
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 22
    move-result v1

    .line 23
    int-to-long v2, v0

    .line 24
    const/16 v0, 0x20

    .line 26
    shl-long/2addr v2, v0

    .line 27
    int-to-long v0, v1

    .line 28
    const-wide v4, 0xffffffffL

    .line 33
    and-long/2addr v0, v4

    .line 34
    or-long/2addr v0, v2

    .line 35
    iget-object v2, p0, Landroidx/compose/material3/internal/j2;->q:Lkotlin/jvm/functions/Function2;

    .line 37
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 44
    move-result-object p3

    .line 45
    invoke-interface {v2, v0, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    move-result-object p3

    .line 49
    check-cast p3, Lkotlin/Pair;

    .line 51
    iget-object p4, p0, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 53
    invoke-virtual {p3}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroidx/compose/foundation/gestures/p2;

    .line 59
    invoke-virtual {p3}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 62
    move-result-object p3

    .line 63
    invoke-virtual {p4, v0, p3}, Landroidx/compose/foundation/gestures/y;->f0(Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;)V

    .line 66
    :cond_1
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 69
    move-result p3

    .line 70
    if-nez p3, :cond_3

    .line 72
    iget-boolean p3, p0, Landroidx/compose/material3/internal/j2;->s:Z

    .line 74
    if-eqz p3, :cond_2

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const/4 p3, 0x0

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    :goto_0
    const/4 p3, 0x1

    .line 80
    :goto_1
    iput-boolean p3, p0, Landroidx/compose/material3/internal/j2;->s:Z

    .line 82
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 85
    move-result v1

    .line 86
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 89
    move-result v2

    .line 90
    new-instance v4, Landroidx/compose/material3/internal/h2;

    .line 92
    invoke-direct {v4, p1, p0, p2}, Landroidx/compose/material3/internal/h2;-><init>(Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/internal/j2;Landroidx/compose/ui/layout/t2;)V

    .line 95
    const/4 v6, 0x0

    .line 96
    const/4 v3, 0x0

    .line 97
    const/4 v5, 0x4

    .line 98
    move-object v0, p1

    .line 99
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 102
    move-result-object p1

    .line 103
    return-object p1
.end method

.method public final ic()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/v;",
            "Landroidx/compose/ui/unit/c;",
            "Lkotlin/Pair<",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/j2;->q:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final jc()Landroidx/compose/foundation/gestures/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-object v0
.end method

.method public final kc()Landroidx/compose/foundation/gestures/y;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 3
    return-object v0
.end method

.method public final oc(Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "-",
            "Landroidx/compose/ui/unit/c;",
            "+",
            "Lkotlin/Pair<",
            "+",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;+TT;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/j2;->q:Lkotlin/jvm/functions/Function2;

    .line 3
    return-void
.end method

.method public final pc(Landroidx/compose/foundation/gestures/u3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 3
    return-void
.end method

.method public final qc(Landroidx/compose/foundation/gestures/y;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/j2;->p:Landroidx/compose/foundation/gestures/y;

    .line 3
    return-void
.end method
