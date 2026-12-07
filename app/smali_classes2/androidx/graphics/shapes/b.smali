.class public final Landroidx/graphics/shapes/b;
.super Ljava/lang/Object;
.source "PolygonMeasure.kt"

# interfaces
.implements Landroidx/graphics/shapes/m;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000e\u001a\u0004\u0008\u0011\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/graphics/shapes/b;",
        "Landroidx/graphics/shapes/m;",
        "",
        "centerX",
        "centerY",
        "<init>",
        "(FF)V",
        "Landroidx/graphics/shapes/d;",
        "c",
        "b",
        "(Landroidx/graphics/shapes/d;)F",
        "m",
        "a",
        "(Landroidx/graphics/shapes/d;F)F",
        "F",
        "e",
        "()F",
        "f",
        "graphics-shapes_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:F

.field private final b:F


# direct methods
.method public constructor <init>(FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/graphics/shapes/b;->a:F

    .line 6
    iput p2, p0, Landroidx/graphics/shapes/b;->b:F

    .line 8
    return-void
.end method

.method public static synthetic c(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/b;FFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/graphics/shapes/b;->d(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/b;FFF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/b;FFF)F
    .locals 2

    .prologue
    .line 1
    const-string v0, "$c"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "this$0"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p4}, Landroidx/graphics/shapes/d;->p(F)J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {v0, v1}, Landroidx/graphics/shapes/r;->j(J)F

    .line 18
    move-result p0

    .line 19
    iget p4, p1, Landroidx/graphics/shapes/b;->a:F

    .line 21
    sub-float/2addr p0, p4

    .line 22
    invoke-static {v0, v1}, Landroidx/graphics/shapes/r;->k(J)F

    .line 25
    move-result p4

    .line 26
    iget p1, p1, Landroidx/graphics/shapes/b;->b:F

    .line 28
    sub-float/2addr p4, p1

    .line 29
    invoke-static {p0, p4}, Landroidx/graphics/shapes/b0;->a(FF)F

    .line 32
    move-result p0

    .line 33
    sub-float/2addr p0, p2

    .line 34
    invoke-static {}, Landroidx/graphics/shapes/b0;->j()F

    .line 37
    move-result p1

    .line 38
    invoke-static {p0, p1}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 41
    move-result p0

    .line 42
    sub-float/2addr p0, p3

    .line 43
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 46
    move-result p0

    .line 47
    return p0
.end method


# virtual methods
.method public a(Landroidx/graphics/shapes/d;F)F
    .locals 3
    .param p1    # Landroidx/graphics/shapes/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "c"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/graphics/shapes/d;->f()F

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Landroidx/graphics/shapes/b;->a:F

    .line 12
    sub-float/2addr v0, v1

    .line 13
    invoke-virtual {p1}, Landroidx/graphics/shapes/d;->g()F

    .line 16
    move-result v1

    .line 17
    iget v2, p0, Landroidx/graphics/shapes/b;->b:F

    .line 19
    sub-float/2addr v1, v2

    .line 20
    invoke-static {v0, v1}, Landroidx/graphics/shapes/b0;->a(FF)F

    .line 23
    move-result v0

    .line 24
    new-instance v1, Landroidx/graphics/shapes/a;

    .line 26
    invoke-direct {v1, p1, p0, v0, p2}, Landroidx/graphics/shapes/a;-><init>(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/b;FF)V

    .line 29
    const/4 p1, 0x0

    .line 30
    const/high16 p2, 0x3f800000    # 1.0f

    .line 32
    const v0, 0x3727c5ac    # 1.0E-5f

    .line 35
    invoke-static {p1, p2, v0, v1}, Landroidx/graphics/shapes/b0;->g(FFFLandroidx/graphics/shapes/i;)F

    .line 38
    move-result p1

    .line 39
    return p1
.end method

.method public b(Landroidx/graphics/shapes/d;)F
    .locals 3
    .param p1    # Landroidx/graphics/shapes/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "c"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/graphics/shapes/d;->h()F

    .line 9
    move-result v0

    .line 10
    iget v1, p0, Landroidx/graphics/shapes/b;->a:F

    .line 12
    sub-float/2addr v0, v1

    .line 13
    invoke-virtual {p1}, Landroidx/graphics/shapes/d;->i()F

    .line 16
    move-result v1

    .line 17
    iget v2, p0, Landroidx/graphics/shapes/b;->b:F

    .line 19
    sub-float/2addr v1, v2

    .line 20
    invoke-static {v0, v1}, Landroidx/graphics/shapes/b0;->a(FF)F

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p1}, Landroidx/graphics/shapes/d;->f()F

    .line 27
    move-result v1

    .line 28
    iget v2, p0, Landroidx/graphics/shapes/b;->a:F

    .line 30
    sub-float/2addr v1, v2

    .line 31
    invoke-virtual {p1}, Landroidx/graphics/shapes/d;->g()F

    .line 34
    move-result p1

    .line 35
    iget v2, p0, Landroidx/graphics/shapes/b;->b:F

    .line 37
    sub-float/2addr p1, v2

    .line 38
    invoke-static {v1, p1}, Landroidx/graphics/shapes/b0;->a(FF)F

    .line 41
    move-result p1

    .line 42
    sub-float/2addr v0, p1

    .line 43
    invoke-static {}, Landroidx/graphics/shapes/b0;->j()F

    .line 46
    move-result p1

    .line 47
    invoke-static {v0, p1}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 50
    move-result p1

    .line 51
    invoke-static {}, Landroidx/graphics/shapes/b0;->j()F

    .line 54
    move-result v0

    .line 55
    const v1, 0x38d1b717    # 1.0E-4f

    .line 58
    sub-float/2addr v0, v1

    .line 59
    cmpl-float v0, p1, v0

    .line 61
    if-lez v0, :cond_0

    .line 63
    const/4 p1, 0x0

    .line 64
    :cond_0
    return p1
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/b;->a:F

    .line 3
    return v0
.end method

.method public final f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/b;->b:F

    .line 3
    return v0
.end method
