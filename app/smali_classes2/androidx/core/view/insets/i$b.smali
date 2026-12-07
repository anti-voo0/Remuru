.class Landroidx/core/view/insets/i$b;
.super Landroidx/core/view/r2$b;
.source "SystemBarStateMonitor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/insets/i;-><init>(Landroid/view/ViewGroup;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private final e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroidx/core/view/r2;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/core/view/insets/i;


# direct methods
.method constructor <init>(Landroidx/core/view/insets/i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 3
    invoke-direct {p0, p2}, Landroidx/core/view/r2$b;-><init>(I)V

    .line 6
    new-instance p1, Ljava/util/HashMap;

    .line 8
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/core/view/insets/i$b;->e:Ljava/util/HashMap;

    .line 13
    return-void
.end method

.method private f(Landroidx/core/view/r2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/core/view/r2;->f()I

    .line 4
    move-result p1

    .line 5
    and-int/lit16 p1, p1, 0x207

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method


# virtual methods
.method public b(Landroidx/core/view/r2;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/view/insets/i$b;->f(Landroidx/core/view/r2;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/core/view/insets/i$b;->e:Ljava/util/HashMap;

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object p1, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 15
    invoke-static {p1}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 22
    move-result p1

    .line 23
    add-int/lit8 p1, p1, -0x1

    .line 25
    :goto_0
    if-ltz p1, :cond_1

    .line 27
    iget-object v0, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 29
    invoke-static {v0}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroidx/core/view/insets/i$c;

    .line 39
    invoke-interface {v0}, Landroidx/core/view/insets/i$c;->a()V

    .line 42
    add-int/lit8 p1, p1, -0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    :goto_1
    return-void
.end method

.method public c(Landroidx/core/view/r2;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/view/insets/i$b;->f(Landroidx/core/view/r2;)Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object p1, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 10
    invoke-static {p1}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result p1

    .line 18
    add-int/lit8 p1, p1, -0x1

    .line 20
    :goto_0
    if-ltz p1, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 24
    invoke-static {v0}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroidx/core/view/insets/i$c;

    .line 34
    invoke-interface {v0}, Landroidx/core/view/insets/i$c;->d()V

    .line 37
    add-int/lit8 p1, p1, -0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    return-void
.end method

.method public d(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/view/o3;",
            "Ljava/util/List<",
            "Landroidx/core/view/r2;",
            ">;)",
            "Landroidx/core/view/o3;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/RectF;

    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    invoke-direct {v0, v1, v1, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 8
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 11
    move-result v1

    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ltz v1, :cond_5

    .line 17
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroidx/core/view/r2;

    .line 23
    iget-object v4, p0, Landroidx/core/view/insets/i$b;->e:Ljava/util/HashMap;

    .line 25
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Ljava/lang/Integer;

    .line 31
    if-eqz v4, :cond_4

    .line 33
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v4

    .line 37
    invoke-virtual {v3}, Landroidx/core/view/r2;->a()F

    .line 40
    move-result v3

    .line 41
    and-int/lit8 v5, v4, 0x1

    .line 43
    if-eqz v5, :cond_0

    .line 45
    iput v3, v0, Landroid/graphics/RectF;->left:F

    .line 47
    :cond_0
    and-int/lit8 v5, v4, 0x2

    .line 49
    if-eqz v5, :cond_1

    .line 51
    iput v3, v0, Landroid/graphics/RectF;->top:F

    .line 53
    :cond_1
    and-int/lit8 v5, v4, 0x4

    .line 55
    if-eqz v5, :cond_2

    .line 57
    iput v3, v0, Landroid/graphics/RectF;->right:F

    .line 59
    :cond_2
    and-int/lit8 v5, v4, 0x8

    .line 61
    if-eqz v5, :cond_3

    .line 63
    iput v3, v0, Landroid/graphics/RectF;->bottom:F

    .line 65
    :cond_3
    or-int/2addr v2, v4

    .line 66
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_5
    iget-object p2, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 71
    invoke-static {p2, p1}, Landroidx/core/view/insets/i;->f(Landroidx/core/view/insets/i;Landroidx/core/view/o3;)Landroidx/core/graphics/m;

    .line 74
    move-result-object p2

    .line 75
    iget-object v1, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 77
    invoke-static {v1}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 84
    move-result v1

    .line 85
    add-int/lit8 v1, v1, -0x1

    .line 87
    :goto_1
    if-ltz v1, :cond_6

    .line 89
    iget-object v3, p0, Landroidx/core/view/insets/i$b;->f:Landroidx/core/view/insets/i;

    .line 91
    invoke-static {v3}, Landroidx/core/view/insets/i;->e(Landroidx/core/view/insets/i;)Ljava/util/ArrayList;

    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v3

    .line 99
    check-cast v3, Landroidx/core/view/insets/i$c;

    .line 101
    invoke-interface {v3, v2, p2, v0}, Landroidx/core/view/insets/i$c;->b(ILandroidx/core/graphics/m;Landroid/graphics/RectF;)V

    .line 104
    add-int/lit8 v1, v1, -0x1

    .line 106
    goto :goto_1

    .line 107
    :cond_6
    return-object p1
.end method

.method public e(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/core/view/insets/i$b;->f(Landroidx/core/view/r2;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p2

    .line 8
    :cond_0
    invoke-virtual {p2}, Landroidx/core/view/r2$a;->b()Landroidx/core/graphics/m;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p2}, Landroidx/core/view/r2$a;->a()Landroidx/core/graphics/m;

    .line 15
    move-result-object v1

    .line 16
    iget v2, v0, Landroidx/core/graphics/m;->a:I

    .line 18
    iget v3, v1, Landroidx/core/graphics/m;->a:I

    .line 20
    if-eq v2, v3, :cond_1

    .line 22
    const/4 v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    :goto_0
    iget v3, v0, Landroidx/core/graphics/m;->b:I

    .line 27
    iget v4, v1, Landroidx/core/graphics/m;->b:I

    .line 29
    if-eq v3, v4, :cond_2

    .line 31
    or-int/lit8 v2, v2, 0x2

    .line 33
    :cond_2
    iget v3, v0, Landroidx/core/graphics/m;->c:I

    .line 35
    iget v4, v1, Landroidx/core/graphics/m;->c:I

    .line 37
    if-eq v3, v4, :cond_3

    .line 39
    or-int/lit8 v2, v2, 0x4

    .line 41
    :cond_3
    iget v0, v0, Landroidx/core/graphics/m;->d:I

    .line 43
    iget v1, v1, Landroidx/core/graphics/m;->d:I

    .line 45
    if-eq v0, v1, :cond_4

    .line 47
    or-int/lit8 v2, v2, 0x8

    .line 49
    :cond_4
    iget-object v0, p0, Landroidx/core/view/insets/i$b;->e:Ljava/util/HashMap;

    .line 51
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    return-object p2
.end method
