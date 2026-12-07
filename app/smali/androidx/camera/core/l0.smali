.class public final Landroidx/camera/core/l0;
.super Landroidx/camera/core/o2;
.source "DisplayOrientedMeteringPointFactory.java"


# instance fields
.field private final b:F

.field private final c:F

.field private final d:Landroid/view/Display;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final e:Landroidx/camera/core/v;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/Display;Landroidx/camera/core/v;FF)V
    .locals 1
    .param p1    # Landroid/view/Display;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/v;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/camera/core/o2;-><init>(Landroid/util/Rational;)V

    .line 5
    iput p3, p0, Landroidx/camera/core/l0;->b:F

    .line 7
    iput p4, p0, Landroidx/camera/core/l0;->c:F

    .line 9
    iput-object p1, p0, Landroidx/camera/core/l0;->d:Landroid/view/Display;

    .line 11
    iput-object p2, p0, Landroidx/camera/core/l0;->e:Landroidx/camera/core/v;

    .line 13
    return-void
.end method

.method private f(Z)I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/camera/core/l0;->d:Landroid/view/Display;

    .line 3
    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/camera/core/l0;->e:Landroidx/camera/core/v;

    .line 9
    invoke-interface {v1, v0}, Landroidx/camera/core/v;->p(I)I

    .line 12
    move-result v0

    .line 13
    if-eqz p1, :cond_0

    .line 15
    rsub-int p1, v0, 0x168

    .line 17
    rem-int/lit16 p1, p1, 0x168
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    return p1

    .line 20
    :cond_0
    return v0

    .line 21
    :catch_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method


# virtual methods
.method protected a(FF)Landroid/graphics/PointF;
    .locals 7
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/camera/core/l0;->b:F

    .line 3
    iget v1, p0, Landroidx/camera/core/l0;->c:F

    .line 5
    iget-object v2, p0, Landroidx/camera/core/l0;->e:Landroidx/camera/core/v;

    .line 7
    invoke-interface {v2}, Landroidx/camera/core/v;->l()I

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 13
    const/4 v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-direct {p0, v2}, Landroidx/camera/core/l0;->f(Z)I

    .line 19
    move-result v3

    .line 20
    const/16 v4, 0x10e

    .line 22
    const/16 v5, 0x5a

    .line 24
    if-eq v3, v5, :cond_2

    .line 26
    if-ne v3, v4, :cond_1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v6, p2

    .line 30
    move p2, p1

    .line 31
    move p1, v6

    .line 32
    move v6, v1

    .line 33
    move v1, v0

    .line 34
    move v0, v6

    .line 35
    :cond_2
    :goto_1
    if-eq v3, v5, :cond_5

    .line 37
    const/16 v5, 0xb4

    .line 39
    if-eq v3, v5, :cond_4

    .line 41
    if-eq v3, v4, :cond_3

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    sub-float p2, v1, p2

    .line 46
    goto :goto_2

    .line 47
    :cond_4
    sub-float p2, v1, p2

    .line 49
    :cond_5
    sub-float p1, v0, p1

    .line 51
    :goto_2
    if-eqz v2, :cond_6

    .line 53
    sub-float p2, v1, p2

    .line 55
    :cond_6
    div-float/2addr p2, v1

    .line 56
    div-float/2addr p1, v0

    .line 57
    new-instance v0, Landroid/graphics/PointF;

    .line 59
    invoke-direct {v0, p2, p1}, Landroid/graphics/PointF;-><init>(FF)V

    .line 62
    return-object v0
.end method
