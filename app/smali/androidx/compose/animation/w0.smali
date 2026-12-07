.class public final Landroidx/compose/animation/w0;
.super Ljava/lang/Object;
.source "FlingCalculator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/w0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0008B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0016\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/animation/w0;",
        "",
        "",
        "friction",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(FLandroidx/compose/ui/unit/e;)V",
        "a",
        "(Landroidx/compose/ui/unit/e;)F",
        "velocity",
        "",
        "f",
        "(F)D",
        "",
        "c",
        "(F)J",
        "b",
        "(F)F",
        "Landroidx/compose/animation/w0$a;",
        "d",
        "(F)Landroidx/compose/animation/w0$a;",
        "F",
        "Landroidx/compose/ui/unit/e;",
        "e",
        "()Landroidx/compose/ui/unit/e;",
        "magicPhysicalCoefficient",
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


# static fields
.field public static final d:I


# instance fields
.field private final a:F

.field private final b:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(FLandroidx/compose/ui/unit/e;)V
    .locals 0
    .param p2    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/animation/w0;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/w0;->b:Landroidx/compose/ui/unit/e;

    .line 8
    invoke-direct {p0, p2}, Landroidx/compose/animation/w0;->a(Landroidx/compose/ui/unit/e;)F

    .line 11
    move-result p1

    .line 12
    iput p1, p0, Landroidx/compose/animation/w0;->c:F

    .line 14
    return-void
.end method

.method private final a(Landroidx/compose/ui/unit/e;)F
    .locals 1

    .prologue
    .line 1
    const v0, 0x3f570a3d    # 0.84f

    .line 4
    invoke-interface {p1}, Landroidx/compose/ui/unit/e;->a()F

    .line 7
    move-result p1

    .line 8
    invoke-static {v0, p1}, Landroidx/compose/animation/x0;->a(FF)F

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method private final f(F)D
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/f;->a:Landroidx/compose/animation/f;

    .line 3
    iget v1, p0, Landroidx/compose/animation/w0;->a:F

    .line 5
    iget v2, p0, Landroidx/compose/animation/w0;->c:F

    .line 7
    mul-float/2addr v1, v2

    .line 8
    invoke-virtual {v0, p1, v1}, Landroidx/compose/animation/f;->a(FF)D

    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method


# virtual methods
.method public final b(F)F
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/w0;->f(F)D

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, Landroidx/compose/animation/x0;->b()F

    .line 8
    move-result p1

    .line 9
    float-to-double v2, p1

    .line 10
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 12
    sub-double/2addr v2, v4

    .line 13
    iget p1, p0, Landroidx/compose/animation/w0;->a:F

    .line 15
    iget v4, p0, Landroidx/compose/animation/w0;->c:F

    .line 17
    mul-float/2addr p1, v4

    .line 18
    float-to-double v4, p1

    .line 19
    invoke-static {}, Landroidx/compose/animation/x0;->b()F

    .line 22
    move-result p1

    .line 23
    float-to-double v6, p1

    .line 24
    div-double/2addr v6, v2

    .line 25
    mul-double/2addr v6, v0

    .line 26
    invoke-static {v6, v7}, Ljava/lang/Math;->exp(D)D

    .line 29
    move-result-wide v0

    .line 30
    mul-double/2addr v0, v4

    .line 31
    double-to-float p1, v0

    .line 32
    return p1
.end method

.method public final c(F)J
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/w0;->f(F)D

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, Landroidx/compose/animation/x0;->b()F

    .line 8
    move-result p1

    .line 9
    float-to-double v2, p1

    .line 10
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 12
    sub-double/2addr v2, v4

    .line 13
    div-double/2addr v0, v2

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->exp(D)D

    .line 17
    move-result-wide v0

    .line 18
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 23
    mul-double/2addr v0, v2

    .line 24
    double-to-long v0, v0

    .line 25
    return-wide v0
.end method

.method public final d(F)Landroidx/compose/animation/w0$a;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/w0;->f(F)D

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, Landroidx/compose/animation/x0;->b()F

    .line 8
    move-result v2

    .line 9
    float-to-double v2, v2

    .line 10
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 12
    sub-double/2addr v2, v4

    .line 13
    new-instance v4, Landroidx/compose/animation/w0$a;

    .line 15
    iget v5, p0, Landroidx/compose/animation/w0;->a:F

    .line 17
    iget v6, p0, Landroidx/compose/animation/w0;->c:F

    .line 19
    mul-float/2addr v5, v6

    .line 20
    float-to-double v5, v5

    .line 21
    invoke-static {}, Landroidx/compose/animation/x0;->b()F

    .line 24
    move-result v7

    .line 25
    float-to-double v7, v7

    .line 26
    div-double/2addr v7, v2

    .line 27
    mul-double/2addr v7, v0

    .line 28
    invoke-static {v7, v8}, Ljava/lang/Math;->exp(D)D

    .line 31
    move-result-wide v7

    .line 32
    mul-double/2addr v7, v5

    .line 33
    double-to-float v5, v7

    .line 34
    div-double/2addr v0, v2

    .line 35
    invoke-static {v0, v1}, Ljava/lang/Math;->exp(D)D

    .line 38
    move-result-wide v0

    .line 39
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 44
    mul-double/2addr v0, v2

    .line 45
    double-to-long v0, v0

    .line 46
    invoke-direct {v4, p1, v5, v0, v1}, Landroidx/compose/animation/w0$a;-><init>(FFJ)V

    .line 49
    return-object v4
.end method

.method public final e()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w0;->b:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method
