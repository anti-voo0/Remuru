.class public final Landroidx/camera/core/impl/utils/b$a;
.super Ljava/lang/Object;
.source "AspectRatioUtil.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/utils/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Landroid/util/Rational;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Landroid/util/Rational;

.field private final b:Landroid/graphics/RectF;

.field private final c:Landroid/util/Rational;


# direct methods
.method public constructor <init>(Landroid/util/Rational;Landroid/util/Rational;)V
    .locals 2
    .param p1    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/impl/utils/b$a;->a:Landroid/util/Rational;

    .line 6
    if-eqz p2, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p2, Landroid/util/Rational;

    .line 11
    const/4 v0, 0x4

    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-direct {p2, v0, v1}, Landroid/util/Rational;-><init>(II)V

    .line 16
    :goto_0
    iput-object p2, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 18
    invoke-direct {p0, p1}, Landroidx/camera/core/impl/utils/b$a;->h(Landroid/util/Rational;)Landroid/graphics/RectF;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Landroidx/camera/core/impl/utils/b$a;->b:Landroid/graphics/RectF;

    .line 24
    return-void
.end method

.method private d(Landroid/graphics/RectF;)F
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 8
    move-result p1

    .line 9
    mul-float/2addr p1, v0

    .line 10
    return p1
.end method

.method private g(Landroid/graphics/RectF;Landroid/graphics/RectF;)F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 8
    move-result v1

    .line 9
    cmpg-float v0, v0, v1

    .line 11
    if-gez v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 21
    move-result v0

    .line 22
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 29
    move-result v2

    .line 30
    cmpg-float v1, v1, v2

    .line 32
    if-gez v1, :cond_1

    .line 34
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 37
    move-result p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 42
    move-result p1

    .line 43
    :goto_1
    mul-float/2addr v0, p1

    .line 44
    return v0
.end method

.method private h(Landroid/util/Rational;)Landroid/graphics/RectF;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/util/Rational;->floatValue()F

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 7
    invoke-virtual {v1}, Landroid/util/Rational;->floatValue()F

    .line 10
    move-result v1

    .line 11
    cmpl-float v0, v0, v1

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 16
    new-instance p1, Landroid/graphics/RectF;

    .line 18
    iget-object v0, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 20
    invoke-virtual {v0}, Landroid/util/Rational;->getNumerator()I

    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    iget-object v2, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 27
    invoke-virtual {v2}, Landroid/util/Rational;->getDenominator()I

    .line 30
    move-result v2

    .line 31
    int-to-float v2, v2

    .line 32
    invoke-direct {p1, v1, v1, v0, v2}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 35
    return-object p1

    .line 36
    :cond_0
    invoke-virtual {p1}, Landroid/util/Rational;->floatValue()F

    .line 39
    move-result v0

    .line 40
    iget-object v2, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 42
    invoke-virtual {v2}, Landroid/util/Rational;->floatValue()F

    .line 45
    move-result v2

    .line 46
    cmpl-float v0, v0, v2

    .line 48
    if-lez v0, :cond_1

    .line 50
    new-instance v0, Landroid/graphics/RectF;

    .line 52
    iget-object v2, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 54
    invoke-virtual {v2}, Landroid/util/Rational;->getNumerator()I

    .line 57
    move-result v2

    .line 58
    int-to-float v2, v2

    .line 59
    invoke-virtual {p1}, Landroid/util/Rational;->getDenominator()I

    .line 62
    move-result v3

    .line 63
    int-to-float v3, v3

    .line 64
    iget-object v4, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 66
    invoke-virtual {v4}, Landroid/util/Rational;->getNumerator()I

    .line 69
    move-result v4

    .line 70
    int-to-float v4, v4

    .line 71
    mul-float/2addr v3, v4

    .line 72
    invoke-virtual {p1}, Landroid/util/Rational;->getNumerator()I

    .line 75
    move-result p1

    .line 76
    int-to-float p1, p1

    .line 77
    div-float/2addr v3, p1

    .line 78
    invoke-direct {v0, v1, v1, v2, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 81
    return-object v0

    .line 82
    :cond_1
    new-instance v0, Landroid/graphics/RectF;

    .line 84
    invoke-virtual {p1}, Landroid/util/Rational;->getNumerator()I

    .line 87
    move-result v2

    .line 88
    int-to-float v2, v2

    .line 89
    iget-object v3, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 91
    invoke-virtual {v3}, Landroid/util/Rational;->getDenominator()I

    .line 94
    move-result v3

    .line 95
    int-to-float v3, v3

    .line 96
    mul-float/2addr v2, v3

    .line 97
    invoke-virtual {p1}, Landroid/util/Rational;->getDenominator()I

    .line 100
    move-result p1

    .line 101
    int-to-float p1, p1

    .line 102
    div-float/2addr v2, p1

    .line 103
    iget-object p1, p0, Landroidx/camera/core/impl/utils/b$a;->c:Landroid/util/Rational;

    .line 105
    invoke-virtual {p1}, Landroid/util/Rational;->getDenominator()I

    .line 108
    move-result p1

    .line 109
    int-to-float p1, p1

    .line 110
    invoke-direct {v0, v1, v1, v2, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 113
    return-object v0
.end method

.method private k(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 8
    move-result v1

    .line 9
    cmpl-float v0, v0, v1

    .line 11
    if-ltz v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 16
    move-result p1

    .line 17
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 20
    move-result p2

    .line 21
    cmpl-float p1, p1, p2

    .line 23
    if-ltz p1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method


# virtual methods
.method public a(Landroid/util/Rational;Landroid/util/Rational;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Landroidx/camera/core/impl/utils/b$a;->h(Landroid/util/Rational;)Landroid/graphics/RectF;

    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p2}, Landroidx/camera/core/impl/utils/b$a;->h(Landroid/util/Rational;)Landroid/graphics/RectF;

    .line 16
    move-result-object p2

    .line 17
    iget-object v0, p0, Landroidx/camera/core/impl/utils/b$a;->b:Landroid/graphics/RectF;

    .line 19
    invoke-direct {p0, p1, v0}, Landroidx/camera/core/impl/utils/b$a;->k(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Landroidx/camera/core/impl/utils/b$a;->b:Landroid/graphics/RectF;

    .line 25
    invoke-direct {p0, p2, v1}, Landroidx/camera/core/impl/utils/b$a;->k(Landroid/graphics/RectF;Landroid/graphics/RectF;)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v0, :cond_1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 40
    move-result p1

    .line 41
    mul-float/2addr p1, v0

    .line 42
    invoke-virtual {p2}, Landroid/graphics/RectF;->width()F

    .line 45
    move-result v0

    .line 46
    invoke-virtual {p2}, Landroid/graphics/RectF;->height()F

    .line 49
    move-result p2

    .line 50
    mul-float/2addr p2, v0

    .line 51
    sub-float/2addr p1, p2

    .line 52
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 55
    move-result p1

    .line 56
    float-to-int p1, p1

    .line 57
    return p1

    .line 58
    :cond_1
    if-eqz v0, :cond_2

    .line 60
    const/4 p1, -0x1

    .line 61
    return p1

    .line 62
    :cond_2
    if-eqz v1, :cond_3

    .line 64
    const/4 p1, 0x1

    .line 65
    return p1

    .line 66
    :cond_3
    iget-object v0, p0, Landroidx/camera/core/impl/utils/b$a;->b:Landroid/graphics/RectF;

    .line 68
    invoke-direct {p0, p1, v0}, Landroidx/camera/core/impl/utils/b$a;->g(Landroid/graphics/RectF;Landroid/graphics/RectF;)F

    .line 71
    move-result p1

    .line 72
    iget-object v0, p0, Landroidx/camera/core/impl/utils/b$a;->b:Landroid/graphics/RectF;

    .line 74
    invoke-direct {p0, p2, v0}, Landroidx/camera/core/impl/utils/b$a;->g(Landroid/graphics/RectF;Landroid/graphics/RectF;)F

    .line 77
    move-result p2

    .line 78
    sub-float/2addr p1, p2

    .line 79
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 82
    move-result p1

    .line 83
    float-to-int p1, p1

    .line 84
    neg-int p1, p1

    .line 85
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroid/util/Rational;

    .line 3
    check-cast p2, Landroid/util/Rational;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/camera/core/impl/utils/b$a;->a(Landroid/util/Rational;Landroid/util/Rational;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method
