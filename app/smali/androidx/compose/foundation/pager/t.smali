.class final Landroidx/compose/foundation/pager/t;
.super Ljava/lang/Object;
.source "LazyLayoutPager.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/k0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0013\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000cJ\'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u0018\u0010 \u001a\u00020\u001d*\u00020\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\u001fR\u0015\u0010$\u001a\u00020!*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/t;",
        "Landroidx/compose/foundation/gestures/k0;",
        "Landroidx/compose/foundation/pager/o1;",
        "pagerState",
        "defaultBringIntoViewSpec",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "<init>",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;Landroidx/compose/ui/unit/x;)V",
        "",
        "containerSize",
        "j",
        "(F)F",
        "proposedOffsetMove",
        "i",
        "offset",
        "size",
        "b",
        "(FFF)F",
        "Landroidx/compose/foundation/pager/o1;",
        "g",
        "()Landroidx/compose/foundation/pager/o1;",
        "c",
        "Landroidx/compose/foundation/gestures/k0;",
        "d",
        "()Landroidx/compose/foundation/gestures/k0;",
        "Landroidx/compose/ui/unit/x;",
        "f",
        "()Landroidx/compose/ui/unit/x;",
        "",
        "h",
        "(Landroidx/compose/foundation/pager/o1;)Z",
        "shouldChangeScrollDirection",
        "",
        "e",
        "(Landroidx/compose/foundation/pager/o1;)I",
        "layoutAwareFirstOffset",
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


# instance fields
.field private final b:Landroidx/compose/foundation/pager/o1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/gestures/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/pager/t;->c:Landroidx/compose/foundation/gestures/k0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/pager/t;->d:Landroidx/compose/ui/unit/x;

    .line 10
    return-void
.end method

.method private final h(Landroidx/compose/foundation/pager/o1;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->d:Landroidx/compose/ui/unit/x;

    .line 3
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Landroidx/compose/foundation/pager/l0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 17
    if-ne p1, v0, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method private final i(F)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/pager/t;->e(Landroidx/compose/foundation/pager/o1;)I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    const/4 v1, -0x1

    .line 9
    int-to-float v1, v1

    .line 10
    mul-float/2addr v0, v1

    .line 11
    :goto_0
    const/4 v1, 0x0

    .line 12
    cmpl-float v2, p1, v1

    .line 14
    if-lez v2, :cond_0

    .line 16
    cmpg-float v2, v0, p1

    .line 18
    if-gez v2, :cond_0

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 22
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 25
    move-result v1

    .line 26
    int-to-float v1, v1

    .line 27
    add-float/2addr v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :goto_1
    cmpg-float v2, p1, v1

    .line 31
    if-gez v2, :cond_1

    .line 33
    cmpl-float v2, v0, p1

    .line 35
    if-lez v2, :cond_1

    .line 37
    iget-object v2, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 39
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 42
    move-result v2

    .line 43
    int-to-float v2, v2

    .line 44
    sub-float/2addr v0, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    return v0
.end method

.method private final j(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/pager/t;->e(Landroidx/compose/foundation/pager/o1;)I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    const/high16 v1, -0x40800000    # -1.0f

    .line 10
    mul-float/2addr v0, v1

    .line 11
    iget-object v1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 13
    invoke-direct {p0, v1}, Landroidx/compose/foundation/pager/t;->h(Landroidx/compose/foundation/pager/o1;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->k()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 30
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 33
    move-result v1

    .line 34
    :goto_0
    int-to-float v1, v1

    .line 35
    add-float/2addr v0, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 39
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->k()Z

    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 45
    iget-object v1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 47
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 50
    move-result v1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    :goto_1
    neg-float v1, p1

    .line 53
    invoke-static {v0, v1, p1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 56
    move-result p1

    .line 57
    return p1
.end method


# virtual methods
.method public b(FFF)F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->c:Landroidx/compose/foundation/gestures/k0;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/gestures/k0;->b(FFF)F

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    cmpl-float v2, p1, v1

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    if-lez v2, :cond_0

    .line 14
    add-float/2addr p1, p2

    .line 15
    cmpl-float p1, p1, p3

    .line 17
    if-lez p1, :cond_1

    .line 19
    :goto_0
    move v3, v4

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-float/2addr p1, p2

    .line 22
    sget-object p2, Lkotlin/jvm/internal/IntCompanionObject;->a:Lkotlin/jvm/internal/IntCompanionObject;

    .line 24
    invoke-static {p2}, Landroidx/compose/animation/core/l5;->b(Lkotlin/jvm/internal/IntCompanionObject;)I

    .line 27
    int-to-float p2, v4

    .line 28
    cmpg-float p1, p1, p2

    .line 30
    if-gtz p1, :cond_1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 36
    move-result p1

    .line 37
    cmpg-float p1, p1, v1

    .line 39
    if-nez p1, :cond_2

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    if-eqz v3, :cond_3

    .line 44
    invoke-direct {p0, v0}, Landroidx/compose/foundation/pager/t;->i(F)F

    .line 47
    move-result p1

    .line 48
    return p1

    .line 49
    :cond_3
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 51
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->P()I

    .line 54
    move-result p1

    .line 55
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 58
    move-result p1

    .line 59
    int-to-double p1, p1

    .line 60
    const-wide v2, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    .line 65
    cmpg-double p1, p1, v2

    .line 67
    if-gez p1, :cond_4

    .line 69
    return v1

    .line 70
    :cond_4
    invoke-direct {p0, p3}, Landroidx/compose/foundation/pager/t;->j(F)F

    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public final d()Landroidx/compose/foundation/gestures/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->c:Landroidx/compose/foundation/gestures/k0;

    .line 3
    return-object v0
.end method

.method public final e(Landroidx/compose/foundation/pager/o1;)I
    .locals 1
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/pager/t;->h(Landroidx/compose/foundation/pager/o1;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->P()I

    .line 10
    move-result v0

    .line 11
    neg-int v0, v0

    .line 12
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 15
    move-result p1

    .line 16
    add-int/2addr p1, v0

    .line 17
    return p1

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->P()I

    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public final f()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->d:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/foundation/pager/o1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/t;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    return-object v0
.end method
