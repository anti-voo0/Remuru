.class Landroidx/core/view/r2$e;
.super Ljava/lang/Object;
.source "WindowInsetsAnimationCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/r2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
.end annotation


# instance fields
.field private final a:I

.field private b:F

.field private final c:Landroid/view/animation/Interpolator;

.field private final d:J

.field private e:F


# direct methods
.method constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    iput v0, p0, Landroidx/core/view/r2$e;->e:F

    .line 8
    iput p1, p0, Landroidx/core/view/r2$e;->a:I

    .line 10
    iput-object p2, p0, Landroidx/core/view/r2$e;->c:Landroid/view/animation/Interpolator;

    .line 12
    iput-wide p3, p0, Landroidx/core/view/r2$e;->d:J

    .line 14
    return-void
.end method


# virtual methods
.method public a()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/view/r2$e;->e:F

    .line 3
    return v0
.end method

.method public b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/core/view/r2$e;->d:J

    .line 3
    return-wide v0
.end method

.method public c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/view/r2$e;->b:F

    .line 3
    return v0
.end method

.method public d()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r2$e;->c:Landroid/view/animation/Interpolator;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v1, p0, Landroidx/core/view/r2$e;->b:F

    .line 7
    invoke-interface {v0, v1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 10
    move-result v0

    .line 11
    return v0

    .line 12
    :cond_0
    iget v0, p0, Landroidx/core/view/r2$e;->b:F

    .line 14
    return v0
.end method

.method public e()Landroid/view/animation/Interpolator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/r2$e;->c:Landroid/view/animation/Interpolator;

    .line 3
    return-object v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/view/r2$e;->a:I

    .line 3
    return v0
.end method

.method public g(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/r2$e;->e:F

    .line 3
    return-void
.end method

.method public h(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/view/r2$e;->b:F

    .line 3
    return-void
.end method
