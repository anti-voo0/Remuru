.class final Landroidx/media3/exoplayer/video/spherical/l;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "TouchTracker.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;
.implements Landroidx/media3/exoplayer/video/spherical/d$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/spherical/l$a;
    }
.end annotation


# static fields
.field static final g:F = 45.0f


# instance fields
.field private final a:Landroid/graphics/PointF;

.field private final b:Landroid/graphics/PointF;

.field private final c:Landroidx/media3/exoplayer/video/spherical/l$a;

.field private final d:F

.field private final e:Landroid/view/GestureDetector;

.field private volatile f:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/video/spherical/l$a;F)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/PointF;

    .line 6
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/video/spherical/l;->a:Landroid/graphics/PointF;

    .line 11
    new-instance v0, Landroid/graphics/PointF;

    .line 13
    invoke-direct {v0}, Landroid/graphics/PointF;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/media3/exoplayer/video/spherical/l;->b:Landroid/graphics/PointF;

    .line 18
    iput-object p2, p0, Landroidx/media3/exoplayer/video/spherical/l;->c:Landroidx/media3/exoplayer/video/spherical/l$a;

    .line 20
    iput p3, p0, Landroidx/media3/exoplayer/video/spherical/l;->d:F

    .line 22
    new-instance p2, Landroid/view/GestureDetector;

    .line 24
    invoke-direct {p2, p1, p0}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 27
    iput-object p2, p0, Landroidx/media3/exoplayer/video/spherical/l;->e:Landroid/view/GestureDetector;

    .line 29
    const p1, 0x40490fdb    # (float)Math.PI

    .line 32
    iput p1, p0, Landroidx/media3/exoplayer/video/spherical/l;->f:F

    .line 34
    return-void
.end method


# virtual methods
.method public a([FF)V
    .locals 0
    .annotation build Landroidx/annotation/g;
    .end annotation

    .prologue
    .line 1
    neg-float p1, p2

    .line 2
    iput p1, p0, Landroidx/media3/exoplayer/video/spherical/l;->f:F

    .line 4
    return-void
.end method

.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/l;->a:Landroid/graphics/PointF;

    .line 3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, v1, p1}, Landroid/graphics/PointF;->set(FF)V

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 4
    move-result p1

    .line 5
    iget-object p3, p0, Landroidx/media3/exoplayer/video/spherical/l;->a:Landroid/graphics/PointF;

    .line 7
    iget p3, p3, Landroid/graphics/PointF;->x:F

    .line 9
    sub-float/2addr p1, p3

    .line 10
    iget p3, p0, Landroidx/media3/exoplayer/video/spherical/l;->d:F

    .line 12
    div-float/2addr p1, p3

    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 16
    move-result p3

    .line 17
    iget-object p4, p0, Landroidx/media3/exoplayer/video/spherical/l;->a:Landroid/graphics/PointF;

    .line 19
    iget v0, p4, Landroid/graphics/PointF;->y:F

    .line 21
    sub-float/2addr p3, v0

    .line 22
    iget v0, p0, Landroidx/media3/exoplayer/video/spherical/l;->d:F

    .line 24
    div-float/2addr p3, v0

    .line 25
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 28
    move-result v0

    .line 29
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 32
    move-result p2

    .line 33
    invoke-virtual {p4, v0, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 36
    iget p2, p0, Landroidx/media3/exoplayer/video/spherical/l;->f:F

    .line 38
    float-to-double v0, p2

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 42
    move-result-wide v2

    .line 43
    double-to-float p2, v2

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 47
    move-result-wide v0

    .line 48
    double-to-float p4, v0

    .line 49
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/l;->b:Landroid/graphics/PointF;

    .line 51
    iget v1, v0, Landroid/graphics/PointF;->x:F

    .line 53
    mul-float v2, p2, p1

    .line 55
    mul-float v3, p4, p3

    .line 57
    sub-float/2addr v2, v3

    .line 58
    sub-float/2addr v1, v2

    .line 59
    iput v1, v0, Landroid/graphics/PointF;->x:F

    .line 61
    iget v1, v0, Landroid/graphics/PointF;->y:F

    .line 63
    mul-float/2addr p4, p1

    .line 64
    mul-float/2addr p2, p3

    .line 65
    add-float/2addr p2, p4

    .line 66
    add-float/2addr p2, v1

    .line 67
    iput p2, v0, Landroid/graphics/PointF;->y:F

    .line 69
    const/high16 p1, 0x42340000    # 45.0f

    .line 71
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 74
    move-result p1

    .line 75
    const/high16 p2, -0x3dcc0000    # -45.0f

    .line 77
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 80
    move-result p1

    .line 81
    iput p1, v0, Landroid/graphics/PointF;->y:F

    .line 83
    iget-object p1, p0, Landroidx/media3/exoplayer/video/spherical/l;->c:Landroidx/media3/exoplayer/video/spherical/l$a;

    .line 85
    iget-object p2, p0, Landroidx/media3/exoplayer/video/spherical/l;->b:Landroid/graphics/PointF;

    .line 87
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/video/spherical/l$a;->b(Landroid/graphics/PointF;)V

    .line 90
    const/4 p1, 0x1

    .line 91
    return p1
.end method

.method public onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/spherical/l;->c:Landroidx/media3/exoplayer/video/spherical/l$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/video/spherical/l$a;->onSingleTapUp(Landroid/view/MotionEvent;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/spherical/l;->e:Landroid/view/GestureDetector;

    .line 3
    invoke-virtual {p1, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
