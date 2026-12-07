.class public final Lcom/lzf/easyfloat/widget/DefaultAddView;
.super Lcom/lzf/easyfloat/widget/BaseSwitchView;
.source "DefaultAddView.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\'\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\n2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010%R\u0016\u0010*\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0016\u0010+\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010)R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010-R\u0014\u00100\u001a\u00020,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010-R\u0016\u00103\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0016\u00104\u001a\u00020\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010)R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106\u00a8\u00067"
    }
    d2 = {
        "Lcom/lzf/easyfloat/widget/DefaultAddView;",
        "Lcom/lzf/easyfloat/widget/BaseSwitchView;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "d",
        "()V",
        "Landroid/view/MotionEvent;",
        "event",
        "",
        "e",
        "(Landroid/view/MotionEvent;)Z",
        "w",
        "h",
        "oldw",
        "oldh",
        "onSizeChanged",
        "(IIII)V",
        "Landroid/graphics/Canvas;",
        "canvas",
        "onDraw",
        "(Landroid/graphics/Canvas;)V",
        "Lcom/lzf/easyfloat/interfaces/h;",
        "listener",
        "b",
        "(Landroid/view/MotionEvent;Lcom/lzf/easyfloat/interfaces/h;)V",
        "Landroid/graphics/Paint;",
        "a",
        "Landroid/graphics/Paint;",
        "paint",
        "Landroid/graphics/Path;",
        "Landroid/graphics/Path;",
        "path",
        "",
        "c",
        "F",
        "width",
        "height",
        "Landroid/graphics/Region;",
        "Landroid/graphics/Region;",
        "region",
        "f",
        "totalRegion",
        "g",
        "Z",
        "inRange",
        "zoomSize",
        "i",
        "Lcom/lzf/easyfloat/interfaces/h;",
        "easyfloat_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x5,
        0x1
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Landroid/graphics/Paint;

.field private b:Landroid/graphics/Path;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:F

.field private d:F

.field private e:Landroid/graphics/Region;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroid/graphics/Region;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Z

.field private h:F

.field private i:Lcom/lzf/easyfloat/interfaces/h;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/lzf/easyfloat/widget/DefaultAddView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/lzf/easyfloat/widget/DefaultAddView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lcom/lzf/easyfloat/widget/BaseSwitchView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->b:Landroid/graphics/Path;

    .line 6
    new-instance p1, Landroid/graphics/Region;

    invoke-direct {p1}, Landroid/graphics/Region;-><init>()V

    iput-object p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->e:Landroid/graphics/Region;

    .line 7
    new-instance p1, Landroid/graphics/Region;

    invoke-direct {p1}, Landroid/graphics/Region;-><init>()V

    iput-object p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->f:Landroid/graphics/Region;

    const/high16 p1, 0x41900000    # 18.0f

    .line 8
    iput p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->h:F

    .line 9
    invoke-direct {p0}, Lcom/lzf/easyfloat/widget/DefaultAddView;->d()V

    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 3
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/lzf/easyfloat/widget/DefaultAddView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private final d()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 6
    const-string v1, "#AA000000"

    .line 8
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 15
    const/high16 v1, 0x41200000    # 10.0f

    .line 17
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 20
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 22
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 29
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    iput-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->a:Landroid/graphics/Paint;

    .line 33
    return-void
.end method

.method private final e(Landroid/view/MotionEvent;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 7
    iget-object v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->e:Landroid/graphics/Region;

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 12
    move-result v2

    .line 13
    float-to-int v2, v2

    .line 14
    const/4 v3, 0x0

    .line 15
    aget v3, v0, v3

    .line 17
    sub-int/2addr v2, v3

    .line 18
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 21
    move-result v3

    .line 22
    float-to-int v3, v3

    .line 23
    const/4 v4, 0x1

    .line 24
    aget v0, v0, v4

    .line 26
    sub-int/2addr v3, v0

    .line 27
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Region;->contains(II)Z

    .line 30
    move-result v0

    .line 31
    iget-boolean v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->g:Z

    .line 33
    if-eq v0, v1, :cond_0

    .line 35
    iput-boolean v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->g:Z

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 40
    :cond_0
    iget-object v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->i:Lcom/lzf/easyfloat/interfaces/h;

    .line 42
    if-nez v1, :cond_1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {v1, v0, p0}, Lcom/lzf/easyfloat/interfaces/h;->a(ZLcom/lzf/easyfloat/widget/BaseSwitchView;)V

    .line 48
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 51
    move-result p1

    .line 52
    if-ne p1, v4, :cond_3

    .line 54
    if-eqz v0, :cond_3

    .line 56
    iget-object p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->i:Lcom/lzf/easyfloat/interfaces/h;

    .line 58
    if-nez p1, :cond_2

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {p1}, Lcom/lzf/easyfloat/interfaces/h;->b()V

    .line 64
    :cond_3
    :goto_1
    return v0
.end method


# virtual methods
.method public a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public b(Landroid/view/MotionEvent;Lcom/lzf/easyfloat/interfaces/h;)V
    .locals 1
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/lzf/easyfloat/interfaces/h;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p2, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->i:Lcom/lzf/easyfloat/interfaces/h;

    .line 8
    invoke-direct {p0, p1}, Lcom/lzf/easyfloat/widget/DefaultAddView;->e(Landroid/view/MotionEvent;)Z

    .line 11
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 5
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->b:Landroid/graphics/Path;

    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 6
    iget-boolean v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->g:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->b:Landroid/graphics/Path;

    .line 12
    iget v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->c:F

    .line 14
    iget v2, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->d:F

    .line 16
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 19
    move-result v3

    .line 20
    sget-object v4, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 22
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->b:Landroid/graphics/Path;

    .line 28
    iget v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->c:F

    .line 30
    iget v2, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->d:F

    .line 32
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 35
    move-result v3

    .line 36
    iget v4, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->h:F

    .line 38
    sub-float/2addr v3, v4

    .line 39
    sget-object v4, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 41
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    .line 44
    iget-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->f:Landroid/graphics/Region;

    .line 46
    iget v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->h:F

    .line 48
    float-to-int v2, v1

    .line 49
    float-to-int v1, v1

    .line 50
    iget v3, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->c:F

    .line 52
    float-to-int v3, v3

    .line 53
    iget v4, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->d:F

    .line 55
    float-to-int v4, v4

    .line 56
    invoke-virtual {v0, v2, v1, v3, v4}, Landroid/graphics/Region;->set(IIII)Z

    .line 59
    iget-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->e:Landroid/graphics/Region;

    .line 61
    iget-object v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->b:Landroid/graphics/Path;

    .line 63
    iget-object v2, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->f:Landroid/graphics/Region;

    .line 65
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 68
    :goto_0
    if-nez p1, :cond_1

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    iget-object v0, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->b:Landroid/graphics/Path;

    .line 73
    iget-object v1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->a:Landroid/graphics/Paint;

    .line 75
    if-eqz v1, :cond_2

    .line 77
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 80
    :goto_1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 83
    return-void

    .line 84
    :cond_2
    const-string p1, "paint"

    .line 86
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 89
    const/4 p1, 0x0

    .line 90
    throw p1
.end method

.method protected onSizeChanged(IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 4
    int-to-float p1, p1

    .line 5
    iput p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->c:F

    .line 7
    int-to-float p1, p2

    .line 8
    iput p1, p0, Lcom/lzf/easyfloat/widget/DefaultAddView;->d:F

    .line 10
    return-void
.end method
