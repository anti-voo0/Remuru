.class final Landroidx/media3/ui/CanvasSubtitleOutput;
.super Landroid/view/View;
.source "CanvasSubtitleOutput.java"

# interfaces
.implements Landroidx/media3/ui/SubtitleView$a;


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/ui/y0;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;"
        }
    .end annotation
.end field

.field private c:I

.field private d:F

.field private e:Landroidx/media3/ui/c;

.field private f:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/media3/ui/CanvasSubtitleOutput;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->a:Ljava/util/List;

    .line 4
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->b:Ljava/util/List;

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->c:I

    const p1, 0x3d5a511a    # 0.0533f

    .line 6
    iput p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->d:F

    .line 7
    sget-object p1, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    iput-object p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->e:Landroidx/media3/ui/c;

    const p1, 0x3da3d70a    # 0.08f

    .line 8
    iput p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->f:F

    return-void
.end method

.method private static b(Landroidx/media3/common/text/a;)Landroidx/media3/common/text/a;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/text/a;->a()Landroidx/media3/common/text/a$c;

    .line 4
    move-result-object v0

    .line 5
    const v1, -0x800001

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->x(F)Landroidx/media3/common/text/a$c;

    .line 11
    const/high16 v1, -0x80000000

    .line 13
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->y(I)Landroidx/media3/common/text/a$c;

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->C(Landroid/text/Layout$Alignment;)Landroidx/media3/common/text/a$c;

    .line 20
    iget v1, p0, Landroidx/media3/common/text/a;->f:I

    .line 22
    const/4 v2, 0x0

    .line 23
    const/high16 v3, 0x3f800000    # 1.0f

    .line 25
    if-nez v1, :cond_0

    .line 27
    iget v1, p0, Landroidx/media3/common/text/a;->e:F

    .line 29
    sub-float/2addr v3, v1

    .line 30
    invoke-virtual {v0, v3, v2}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget v1, p0, Landroidx/media3/common/text/a;->e:F

    .line 36
    neg-float v1, v1

    .line 37
    sub-float/2addr v1, v3

    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-virtual {v0, v1, v3}, Landroidx/media3/common/text/a$c;->u(FI)Landroidx/media3/common/text/a$c;

    .line 42
    :goto_0
    iget p0, p0, Landroidx/media3/common/text/a;->g:I

    .line 44
    const/4 v1, 0x2

    .line 45
    if-eqz p0, :cond_2

    .line 47
    if-eq p0, v1, :cond_1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {v0, v2}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-virtual {v0, v1}, Landroidx/media3/common/text/a$c;->v(I)Landroidx/media3/common/text/a$c;

    .line 57
    :goto_1
    invoke-virtual {v0}, Landroidx/media3/common/text/a$c;->a()Landroidx/media3/common/text/a;

    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method


# virtual methods
.method public a(Ljava/util/List;Landroidx/media3/ui/c;FIF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/text/a;",
            ">;",
            "Landroidx/media3/ui/c;",
            "FIF)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->b:Ljava/util/List;

    .line 3
    iput-object p2, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->e:Landroidx/media3/ui/c;

    .line 5
    iput p3, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->d:F

    .line 7
    iput p4, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->c:I

    .line 9
    iput p5, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->f:F

    .line 11
    :goto_0
    iget-object p2, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->a:Ljava/util/List;

    .line 13
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 16
    move-result p2

    .line 17
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    move-result p3

    .line 21
    if-ge p2, p3, :cond_0

    .line 23
    iget-object p2, p0, Landroidx/media3/ui/CanvasSubtitleOutput;->a:Ljava/util/List;

    .line 25
    new-instance p3, Landroidx/media3/ui/y0;

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    move-result-object p4

    .line 31
    invoke-direct {p3, p4}, Landroidx/media3/ui/y0;-><init>(Landroid/content/Context;)V

    .line 34
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 41
    return-void
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/media3/ui/CanvasSubtitleOutput;->b:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 19
    move-result v10

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 23
    move-result v11

    .line 24
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 27
    move-result v3

    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 31
    move-result v4

    .line 32
    sub-int v12, v3, v4

    .line 34
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 37
    move-result v3

    .line 38
    sub-int v13, v2, v3

    .line 40
    if-le v13, v11, :cond_4

    .line 42
    if-gt v12, v10, :cond_1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    sub-int v14, v13, v11

    .line 47
    iget v3, v0, Landroidx/media3/ui/CanvasSubtitleOutput;->c:I

    .line 49
    iget v4, v0, Landroidx/media3/ui/CanvasSubtitleOutput;->d:F

    .line 51
    invoke-static {v3, v4, v2, v14}, Landroidx/media3/ui/b1;->f(IFII)F

    .line 54
    move-result v6

    .line 55
    const/4 v3, 0x0

    .line 56
    cmpg-float v3, v6, v3

    .line 58
    if-gtz v3, :cond_2

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 64
    move-result v15

    .line 65
    const/4 v3, 0x0

    .line 66
    :goto_0
    if-ge v3, v15, :cond_4

    .line 68
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Landroidx/media3/common/text/a;

    .line 74
    iget v5, v4, Landroidx/media3/common/text/a;->p:I

    .line 76
    const/high16 v7, -0x80000000

    .line 78
    if-eq v5, v7, :cond_3

    .line 80
    invoke-static {v4}, Landroidx/media3/ui/CanvasSubtitleOutput;->b(Landroidx/media3/common/text/a;)Landroidx/media3/common/text/a;

    .line 83
    move-result-object v4

    .line 84
    :cond_3
    iget v5, v4, Landroidx/media3/common/text/a;->n:I

    .line 86
    iget v7, v4, Landroidx/media3/common/text/a;->o:F

    .line 88
    invoke-static {v5, v7, v2, v14}, Landroidx/media3/ui/b1;->f(IFII)F

    .line 91
    move-result v7

    .line 92
    iget-object v5, v0, Landroidx/media3/ui/CanvasSubtitleOutput;->a:Ljava/util/List;

    .line 94
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    move-result-object v5

    .line 98
    check-cast v5, Landroidx/media3/ui/y0;

    .line 100
    move v8, v3

    .line 101
    move-object v3, v5

    .line 102
    iget-object v5, v0, Landroidx/media3/ui/CanvasSubtitleOutput;->e:Landroidx/media3/ui/c;

    .line 104
    move v9, v8

    .line 105
    iget v8, v0, Landroidx/media3/ui/CanvasSubtitleOutput;->f:F

    .line 107
    move/from16 v16, v9

    .line 109
    move-object/from16 v9, p1

    .line 111
    invoke-virtual/range {v3 .. v13}, Landroidx/media3/ui/y0;->b(Landroidx/media3/common/text/a;Landroidx/media3/ui/c;FFFLandroid/graphics/Canvas;IIII)V

    .line 114
    add-int/lit8 v3, v16, 0x1

    .line 116
    goto :goto_0

    .line 117
    :cond_4
    :goto_1
    return-void
.end method
