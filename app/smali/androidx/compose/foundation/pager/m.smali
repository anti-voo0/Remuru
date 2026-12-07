.class final Landroidx/compose/foundation/pager/m;
.super Ljava/lang/Object;
.source "LazyLayoutPager.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/k0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0010\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/m;",
        "Landroidx/compose/foundation/gestures/k0;",
        "Landroidx/compose/foundation/pager/o1;",
        "pagerState",
        "defaultBringIntoViewSpec",
        "<init>",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;)V",
        "",
        "proposedOffsetMove",
        "f",
        "(F)F",
        "offset",
        "size",
        "containerSize",
        "b",
        "(FFF)F",
        "Landroidx/compose/foundation/pager/o1;",
        "e",
        "()Landroidx/compose/foundation/pager/o1;",
        "c",
        "Landroidx/compose/foundation/gestures/k0;",
        "d",
        "()Landroidx/compose/foundation/gestures/k0;",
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


# direct methods
.method public constructor <init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/pager/m;->c:Landroidx/compose/foundation/gestures/k0;

    .line 8
    return-void
.end method

.method private final f(F)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->P()I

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
    iget-object v1, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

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
    iget-object v2, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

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


# virtual methods
.method public b(FFF)F
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/m;->c:Landroidx/compose/foundation/gestures/k0;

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
    cmpg-float p1, p1, v1

    .line 24
    if-gtz p1, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 30
    move-result p1

    .line 31
    cmpg-float p1, p1, v1

    .line 33
    if-nez p1, :cond_2

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    if-eqz v3, :cond_3

    .line 38
    invoke-direct {p0, v0}, Landroidx/compose/foundation/pager/m;->f(F)F

    .line 41
    move-result p1

    .line 42
    return p1

    .line 43
    :cond_3
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 45
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->P()I

    .line 48
    move-result p1

    .line 49
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 52
    move-result p1

    .line 53
    int-to-double p1, p1

    .line 54
    const-wide v2, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    .line 59
    cmpg-double p1, p1, v2

    .line 61
    if-gez p1, :cond_4

    .line 63
    return v1

    .line 64
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 66
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->P()I

    .line 69
    move-result p1

    .line 70
    int-to-float p1, p1

    .line 71
    const/high16 p2, -0x40800000    # -1.0f

    .line 73
    mul-float/2addr p1, p2

    .line 74
    iget-object p2, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 76
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/o1;->k()Z

    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_5

    .line 82
    iget-object p2, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 84
    invoke-virtual {p2}, Landroidx/compose/foundation/pager/o1;->f0()I

    .line 87
    move-result p2

    .line 88
    int-to-float p2, p2

    .line 89
    add-float/2addr p1, p2

    .line 90
    :cond_5
    neg-float p2, p3

    .line 91
    invoke-static {p1, p2, p3}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 94
    move-result p1

    .line 95
    return p1
.end method

.method public final d()Landroidx/compose/foundation/gestures/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/m;->c:Landroidx/compose/foundation/gestures/k0;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/compose/foundation/pager/o1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/m;->b:Landroidx/compose/foundation/pager/o1;

    .line 3
    return-object v0
.end method
