.class public final Landroidx/media3/ui/AspectRatioFrameLayout;
.super Landroid/widget/FrameLayout;
.source "AspectRatioFrameLayout.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/ui/AspectRatioFrameLayout$b;,
        Landroidx/media3/ui/AspectRatioFrameLayout$c;,
        Landroidx/media3/ui/AspectRatioFrameLayout$d;
    }
.end annotation


# static fields
.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field public static final g:I = 0x2

.field public static final h:I = 0x3

.field public static final i:I = 0x4

.field private static final j:F = 0.01f


# instance fields
.field private final a:Landroidx/media3/ui/AspectRatioFrameLayout$c;

.field private b:Landroidx/media3/ui/AspectRatioFrameLayout$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:F

.field private d:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/media3/ui/AspectRatioFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I

    if-eqz p2, :cond_0

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    sget-object v1, Landroidx/media3/ui/u0$m;->a:[I

    .line 5
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 6
    :try_start_0
    sget p2, Landroidx/media3/ui/u0$m;->b:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 8
    throw p2

    .line 9
    :cond_0
    :goto_0
    new-instance p1, Landroidx/media3/ui/AspectRatioFrameLayout$c;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Landroidx/media3/ui/AspectRatioFrameLayout$c;-><init>(Landroidx/media3/ui/AspectRatioFrameLayout;Landroidx/media3/ui/AspectRatioFrameLayout$a;)V

    iput-object p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->a:Landroidx/media3/ui/AspectRatioFrameLayout$c;

    return-void
.end method

.method static synthetic a(Landroidx/media3/ui/AspectRatioFrameLayout;)Landroidx/media3/ui/AspectRatioFrameLayout$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->b:Landroidx/media3/ui/AspectRatioFrameLayout$b;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I

    .line 3
    return v0
.end method

.method public c(F)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 3
    cmpl-float v0, v0, p1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 12
    :cond_0
    return-void
.end method

.method public d(Landroidx/media3/ui/AspectRatioFrameLayout$b;)V
    .locals 0
    .param p1    # Landroidx/media3/ui/AspectRatioFrameLayout$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->b:Landroidx/media3/ui/AspectRatioFrameLayout$b;

    .line 3
    return-void
.end method

.method public e(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 10
    :cond_0
    return-void
.end method

.method protected onMeasure(II)V
    .locals 8

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 4
    iget p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 6
    const/4 p2, 0x0

    .line 7
    cmpg-float p1, p1, p2

    .line 9
    if-gtz p1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    move-result v0

    .line 20
    int-to-float v1, p1

    .line 21
    int-to-float v2, v0

    .line 22
    div-float v3, v1, v2

    .line 24
    iget v4, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 26
    div-float/2addr v4, v3

    .line 27
    const/high16 v5, 0x3f800000    # 1.0f

    .line 29
    sub-float/2addr v4, v5

    .line 30
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 33
    move-result v5

    .line 34
    const v6, 0x3c23d70a    # 0.01f

    .line 37
    cmpg-float v5, v5, v6

    .line 39
    if-gtz v5, :cond_1

    .line 41
    iget-object p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->a:Landroidx/media3/ui/AspectRatioFrameLayout$c;

    .line 43
    iget p2, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-virtual {p1, p2, v3, v0}, Landroidx/media3/ui/AspectRatioFrameLayout$c;->a(FFZ)V

    .line 49
    return-void

    .line 50
    :cond_1
    iget v5, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->d:I

    .line 52
    const/4 v6, 0x1

    .line 53
    if-eqz v5, :cond_6

    .line 55
    if-eq v5, v6, :cond_5

    .line 57
    const/4 v7, 0x2

    .line 58
    if-eq v5, v7, :cond_4

    .line 60
    const/4 v7, 0x4

    .line 61
    if-eq v5, v7, :cond_2

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    cmpl-float p2, v4, p2

    .line 66
    if-lez p2, :cond_3

    .line 68
    iget p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 70
    :goto_0
    mul-float/2addr v2, p1

    .line 71
    float-to-int p1, v2

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    iget p2, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 75
    :goto_1
    div-float/2addr v1, p2

    .line 76
    float-to-int v0, v1

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    iget p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 80
    goto :goto_0

    .line 81
    :cond_5
    iget p2, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 83
    goto :goto_1

    .line 84
    :cond_6
    cmpl-float p2, v4, p2

    .line 86
    if-lez p2, :cond_7

    .line 88
    iget p2, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 90
    goto :goto_1

    .line 91
    :cond_7
    iget p1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 93
    goto :goto_0

    .line 94
    :goto_2
    iget-object p2, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->a:Landroidx/media3/ui/AspectRatioFrameLayout$c;

    .line 96
    iget v1, p0, Landroidx/media3/ui/AspectRatioFrameLayout;->c:F

    .line 98
    invoke-virtual {p2, v1, v3, v6}, Landroidx/media3/ui/AspectRatioFrameLayout$c;->a(FFZ)V

    .line 101
    const/high16 p2, 0x40000000    # 2.0f

    .line 103
    invoke-static {p1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 106
    move-result p1

    .line 107
    invoke-static {v0, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 110
    move-result p2

    .line 111
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 114
    return-void
.end method
