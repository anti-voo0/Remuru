.class Lcom/google/android/material/carousel/CarouselLayoutManager$c;
.super Landroidx/recyclerview/widget/RecyclerView$o;
.source "CarouselLayoutManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/carousel/CarouselLayoutManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# instance fields
.field private final a:Landroid/graphics/Paint;

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$o;-><init>()V

    .line 4
    new-instance v0, Landroid/graphics/Paint;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Landroid/graphics/Paint;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Ljava/util/List;

    .line 22
    const/high16 v1, 0x40a00000    # 5.0f

    .line 24
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 27
    const v1, -0xff01

    .line 30
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 33
    return-void
.end method


# virtual methods
.method f(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/k$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Ljava/util/List;

    .line 7
    return-void
.end method

.method public onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V
    .locals 16
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$a0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-super/range {p0 .. p3}, Landroidx/recyclerview/widget/RecyclerView$o;->onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V

    .line 6
    iget-object v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Landroid/graphics/Paint;

    .line 8
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 11
    move-result-object v2

    .line 12
    sget v3, Lk5/a$f;->G1:I

    .line 14
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 17
    move-result v2

    .line 18
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 21
    iget-object v1, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->b:Ljava/util/List;

    .line 23
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Lcom/google/android/material/carousel/k$c;

    .line 39
    iget-object v3, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Landroid/graphics/Paint;

    .line 41
    iget v4, v2, Lcom/google/android/material/carousel/k$c;->c:F

    .line 43
    const v5, -0xff01

    .line 46
    const v6, -0xffff01

    .line 49
    invoke-static {v5, v6, v4}, Landroidx/core/graphics/h;->j(IIF)I

    .line 52
    move-result v4

    .line 53
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 56
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 62
    invoke-virtual {v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->i()Z

    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_0

    .line 68
    iget v5, v2, Lcom/google/android/material/carousel/k$c;->b:F

    .line 70
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 76
    invoke-static {v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->r2(Lcom/google/android/material/carousel/CarouselLayoutManager;)I

    .line 79
    move-result v3

    .line 80
    int-to-float v6, v3

    .line 81
    iget v7, v2, Lcom/google/android/material/carousel/k$c;->b:F

    .line 83
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 89
    invoke-static {v2}, Lcom/google/android/material/carousel/CarouselLayoutManager;->s2(Lcom/google/android/material/carousel/CarouselLayoutManager;)I

    .line 92
    move-result v2

    .line 93
    int-to-float v8, v2

    .line 94
    iget-object v9, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Landroid/graphics/Paint;

    .line 96
    move-object/from16 v4, p1

    .line 98
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 101
    goto :goto_0

    .line 102
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 108
    invoke-static {v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->t2(Lcom/google/android/material/carousel/CarouselLayoutManager;)I

    .line 111
    move-result v3

    .line 112
    int-to-float v11, v3

    .line 113
    iget v12, v2, Lcom/google/android/material/carousel/k$c;->b:F

    .line 115
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 118
    move-result-object v3

    .line 119
    check-cast v3, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 121
    invoke-static {v3}, Lcom/google/android/material/carousel/CarouselLayoutManager;->u2(Lcom/google/android/material/carousel/CarouselLayoutManager;)I

    .line 124
    move-result v3

    .line 125
    int-to-float v13, v3

    .line 126
    iget v14, v2, Lcom/google/android/material/carousel/k$c;->b:F

    .line 128
    iget-object v15, v0, Lcom/google/android/material/carousel/CarouselLayoutManager$c;->a:Landroid/graphics/Paint;

    .line 130
    move-object/from16 v10, p1

    .line 132
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 135
    goto :goto_0

    .line 136
    :cond_1
    return-void
.end method
