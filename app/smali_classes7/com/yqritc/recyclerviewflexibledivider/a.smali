.class public abstract Lcom/yqritc/recyclerviewflexibledivider/a;
.super Landroidx/recyclerview/widget/RecyclerView$o;
.source "FlexibleDividerDecoration.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/yqritc/recyclerviewflexibledivider/a$f;,
        Lcom/yqritc/recyclerviewflexibledivider/a$d;,
        Lcom/yqritc/recyclerviewflexibledivider/a$h;,
        Lcom/yqritc/recyclerviewflexibledivider/a$e;,
        Lcom/yqritc/recyclerviewflexibledivider/a$g;,
        Lcom/yqritc/recyclerviewflexibledivider/a$i;,
        Lcom/yqritc/recyclerviewflexibledivider/a$j;
    }
.end annotation


# static fields
.field private static final j:I = 0x2

.field private static final k:[I


# instance fields
.field protected a:Lcom/yqritc/recyclerviewflexibledivider/a$f;

.field protected b:Lcom/yqritc/recyclerviewflexibledivider/a$j;

.field protected c:Lcom/yqritc/recyclerviewflexibledivider/a$h;

.field protected d:Lcom/yqritc/recyclerviewflexibledivider/a$e;

.field protected e:Lcom/yqritc/recyclerviewflexibledivider/a$g;

.field protected f:Lcom/yqritc/recyclerviewflexibledivider/a$i;

.field protected g:Z

.field protected h:Z

.field private i:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const v0, 0x1010214

    .line 4
    filled-new-array {v0}, [I

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/yqritc/recyclerviewflexibledivider/a;->k:[I

    .line 10
    return-void
.end method

.method protected constructor <init>(Lcom/yqritc/recyclerviewflexibledivider/a$d;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "builder"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$o;-><init>()V

    .line 4
    sget-object v0, Lcom/yqritc/recyclerviewflexibledivider/a$f;->DRAWABLE:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 6
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->a:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 8
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->d(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$h;

    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    sget-object v0, Lcom/yqritc/recyclerviewflexibledivider/a$f;->PAINT:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 16
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->a:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 18
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->d(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$h;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->c:Lcom/yqritc/recyclerviewflexibledivider/a$h;

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->a(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$e;

    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    sget-object v0, Lcom/yqritc/recyclerviewflexibledivider/a$f;->COLOR:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 33
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->a:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 35
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->a(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$e;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->d:Lcom/yqritc/recyclerviewflexibledivider/a$e;

    .line 41
    new-instance v0, Landroid/graphics/Paint;

    .line 43
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 46
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 48
    invoke-direct {p0, p1}, Lcom/yqritc/recyclerviewflexibledivider/a;->l(Lcom/yqritc/recyclerviewflexibledivider/a$d;)V

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->a:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 54
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->c(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$g;

    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_2

    .line 60
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->b(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Landroid/content/Context;

    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/yqritc/recyclerviewflexibledivider/a;->k:[I

    .line 66
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 78
    new-instance v0, Lcom/yqritc/recyclerviewflexibledivider/a$a;

    .line 80
    invoke-direct {v0, p0, v1}, Lcom/yqritc/recyclerviewflexibledivider/a$a;-><init>(Lcom/yqritc/recyclerviewflexibledivider/a;Landroid/graphics/drawable/Drawable;)V

    .line 83
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->e:Lcom/yqritc/recyclerviewflexibledivider/a$g;

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->c(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$g;

    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->e:Lcom/yqritc/recyclerviewflexibledivider/a$g;

    .line 92
    :goto_0
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->g(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$i;

    .line 95
    move-result-object v0

    .line 96
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->f:Lcom/yqritc/recyclerviewflexibledivider/a$i;

    .line 98
    :goto_1
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->h(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$j;

    .line 101
    move-result-object v0

    .line 102
    iput-object v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->b:Lcom/yqritc/recyclerviewflexibledivider/a$j;

    .line 104
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->f(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Z

    .line 107
    move-result v0

    .line 108
    iput-boolean v0, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->g:Z

    .line 110
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->e(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Z

    .line 113
    move-result p1

    .line 114
    iput-boolean p1, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->h:Z

    .line 116
    return-void
.end method

.method private h(ILandroidx/recyclerview/widget/RecyclerView;)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "position",
            "parent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 15
    invoke-virtual {p2}, Landroidx/recyclerview/widget/GridLayoutManager;->L3()Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p2}, Landroidx/recyclerview/widget/GridLayoutManager;->H3()I

    .line 22
    move-result p2

    .line 23
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/GridLayoutManager$b;->getSpanGroupIndex(II)I

    .line 26
    move-result p1

    .line 27
    :cond_0
    return p1
.end method

.method private i(Landroidx/recyclerview/widget/RecyclerView;)I
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 15
    invoke-virtual {v0}, Landroidx/recyclerview/widget/GridLayoutManager;->L3()Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0}, Landroidx/recyclerview/widget/GridLayoutManager;->H3()I

    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 30
    move-result p1

    .line 31
    add-int/lit8 v2, p1, -0x1

    .line 33
    :goto_0
    if-ltz v2, :cond_1

    .line 35
    invoke-virtual {v1, v2, v0}, Landroidx/recyclerview/widget/GridLayoutManager$b;->getSpanIndex(II)I

    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 41
    sub-int/2addr p1, v2

    .line 42
    return p1

    .line 43
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x1

    .line 47
    return p1
.end method

.method private l(Lcom/yqritc/recyclerviewflexibledivider/a$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "builder"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/yqritc/recyclerviewflexibledivider/a$d;->g(Lcom/yqritc/recyclerviewflexibledivider/a$d;)Lcom/yqritc/recyclerviewflexibledivider/a$i;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->f:Lcom/yqritc/recyclerviewflexibledivider/a$i;

    .line 7
    if-nez p1, :cond_0

    .line 9
    new-instance p1, Lcom/yqritc/recyclerviewflexibledivider/a$b;

    .line 11
    invoke-direct {p1, p0}, Lcom/yqritc/recyclerviewflexibledivider/a$b;-><init>(Lcom/yqritc/recyclerviewflexibledivider/a;)V

    .line 14
    iput-object p1, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->f:Lcom/yqritc/recyclerviewflexibledivider/a$i;

    .line 16
    :cond_0
    return-void
.end method

.method private m(ILandroidx/recyclerview/widget/RecyclerView;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "position",
            "parent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 15
    invoke-virtual {p2}, Landroidx/recyclerview/widget/GridLayoutManager;->L3()Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p2}, Landroidx/recyclerview/widget/GridLayoutManager;->H3()I

    .line 22
    move-result p2

    .line 23
    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/GridLayoutManager$b;->getSpanIndex(II)I

    .line 26
    move-result p1

    .line 27
    if-lez p1, :cond_0

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    return p1
.end method


# virtual methods
.method protected abstract f(ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Landroid/graphics/Rect;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "position",
            "parent",
            "child"
        }
    .end annotation
.end method

.method protected abstract g(ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Landroid/graphics/Rect;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "position",
            "parent",
            "child"
        }
    .end annotation
.end method

.method public getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "rect",
            "v",
            "parent",
            "state"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->w0(Landroid/view/View;)I

    .line 4
    move-result p2

    .line 5
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 8
    move-result-object p4

    .line 9
    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 12
    move-result p4

    .line 13
    invoke-direct {p0, p3}, Lcom/yqritc/recyclerviewflexibledivider/a;->i(Landroidx/recyclerview/widget/RecyclerView;)I

    .line 16
    move-result v0

    .line 17
    iget-boolean v1, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->g:Z

    .line 19
    if-nez v1, :cond_0

    .line 21
    sub-int/2addr p4, v0

    .line 22
    if-lt p2, p4, :cond_0

    .line 24
    return-void

    .line 25
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/yqritc/recyclerviewflexibledivider/a;->h(ILandroidx/recyclerview/widget/RecyclerView;)I

    .line 28
    move-result p2

    .line 29
    iget-object p4, p0, Lcom/yqritc/recyclerviewflexibledivider/a;->b:Lcom/yqritc/recyclerviewflexibledivider/a$j;

    .line 31
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-virtual {p0, p1, p2, p3}, Lcom/yqritc/recyclerviewflexibledivider/a;->k(Landroid/graphics/Rect;ILandroidx/recyclerview/widget/RecyclerView;)V

    .line 37
    return-void
.end method

.method protected j(Landroidx/recyclerview/widget/RecyclerView;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "parent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->S2()Z

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method protected abstract k(Landroid/graphics/Rect;ILandroidx/recyclerview/widget/RecyclerView;)V
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "outRect",
            "position",
            "parent"
        }
    .end annotation
.end method

.method public onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V
    .locals 22
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "c",
            "parent",
            "state"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    goto/16 :goto_4

    .line 13
    :cond_0
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 16
    move-result v2

    .line 17
    invoke-direct {v0, v1}, Lcom/yqritc/recyclerviewflexibledivider/a;->i(Landroidx/recyclerview/widget/RecyclerView;)I

    .line 20
    move-result v3

    .line 21
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 24
    move-result v4

    .line 25
    const/4 v5, -0x1

    .line 26
    const/4 v6, 0x0

    .line 27
    :goto_0
    if-ge v6, v4, :cond_8

    .line 29
    invoke-virtual {v1, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v1, v7}, Landroidx/recyclerview/widget/RecyclerView;->w0(Landroid/view/View;)I

    .line 36
    move-result v8

    .line 37
    if-ge v8, v5, :cond_1

    .line 39
    move-object/from16 v11, p1

    .line 41
    goto/16 :goto_3

    .line 43
    :cond_1
    iget-boolean v5, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->g:Z

    .line 45
    if-nez v5, :cond_2

    .line 47
    sub-int v5, v2, v3

    .line 49
    if-lt v8, v5, :cond_2

    .line 51
    :goto_1
    move-object/from16 v11, p1

    .line 53
    goto/16 :goto_2

    .line 55
    :cond_2
    invoke-direct {v0, v8, v1}, Lcom/yqritc/recyclerviewflexibledivider/a;->m(ILandroidx/recyclerview/widget/RecyclerView;)Z

    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_3

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-direct {v0, v8, v1}, Lcom/yqritc/recyclerviewflexibledivider/a;->h(ILandroidx/recyclerview/widget/RecyclerView;)I

    .line 65
    move-result v5

    .line 66
    iget-object v9, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->b:Lcom/yqritc/recyclerviewflexibledivider/a$j;

    .line 68
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-virtual {v0, v5, v1, v7}, Lcom/yqritc/recyclerviewflexibledivider/a;->g(ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Landroid/graphics/Rect;

    .line 74
    move-result-object v9

    .line 75
    sget-object v10, Lcom/yqritc/recyclerviewflexibledivider/a$c;->a:[I

    .line 77
    iget-object v11, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->a:Lcom/yqritc/recyclerviewflexibledivider/a$f;

    .line 79
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 82
    move-result v11

    .line 83
    aget v10, v10, v11

    .line 85
    const/4 v11, 0x1

    .line 86
    if-eq v10, v11, :cond_7

    .line 88
    const/4 v11, 0x2

    .line 89
    if-eq v10, v11, :cond_6

    .line 91
    const/4 v11, 0x3

    .line 92
    if-eq v10, v11, :cond_4

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget-object v10, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->d:Lcom/yqritc/recyclerviewflexibledivider/a$e;

    .line 97
    invoke-interface {v10, v5, v1}, Lcom/yqritc/recyclerviewflexibledivider/a$e;->b(ILandroidx/recyclerview/widget/RecyclerView;)Ljava/lang/Integer;

    .line 100
    move-result-object v10

    .line 101
    if-eqz v10, :cond_5

    .line 103
    invoke-virtual {v0, v5, v1, v7}, Lcom/yqritc/recyclerviewflexibledivider/a;->f(ILandroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)Landroid/graphics/Rect;

    .line 106
    move-result-object v7

    .line 107
    iget-object v11, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 109
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 112
    move-result v10

    .line 113
    invoke-virtual {v11, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 116
    iget v10, v7, Landroid/graphics/Rect;->left:I

    .line 118
    int-to-float v12, v10

    .line 119
    iget v10, v7, Landroid/graphics/Rect;->top:I

    .line 121
    int-to-float v13, v10

    .line 122
    iget v10, v7, Landroid/graphics/Rect;->right:I

    .line 124
    int-to-float v14, v10

    .line 125
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 127
    int-to-float v15, v7

    .line 128
    iget-object v7, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 130
    move-object/from16 v11, p1

    .line 132
    move-object/from16 v16, v7

    .line 134
    invoke-virtual/range {v11 .. v16}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 137
    :cond_5
    iget-object v7, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 139
    iget-object v10, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->d:Lcom/yqritc/recyclerviewflexibledivider/a$e;

    .line 141
    invoke-interface {v10, v5, v1}, Lcom/yqritc/recyclerviewflexibledivider/a$e;->a(ILandroidx/recyclerview/widget/RecyclerView;)I

    .line 144
    move-result v10

    .line 145
    invoke-virtual {v7, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 148
    iget-object v7, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 150
    iget-object v10, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->f:Lcom/yqritc/recyclerviewflexibledivider/a$i;

    .line 152
    invoke-interface {v10, v5, v1}, Lcom/yqritc/recyclerviewflexibledivider/a$i;->a(ILandroidx/recyclerview/widget/RecyclerView;)I

    .line 155
    move-result v5

    .line 156
    int-to-float v5, v5

    .line 157
    invoke-virtual {v7, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 160
    iget v5, v9, Landroid/graphics/Rect;->left:I

    .line 162
    int-to-float v5, v5

    .line 163
    iget v7, v9, Landroid/graphics/Rect;->top:I

    .line 165
    int-to-float v7, v7

    .line 166
    iget v10, v9, Landroid/graphics/Rect;->right:I

    .line 168
    int-to-float v10, v10

    .line 169
    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    .line 171
    int-to-float v9, v9

    .line 172
    iget-object v11, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 174
    move-object/from16 v16, p1

    .line 176
    move/from16 v17, v5

    .line 178
    move/from16 v18, v7

    .line 180
    move/from16 v20, v9

    .line 182
    move/from16 v19, v10

    .line 184
    move-object/from16 v21, v11

    .line 186
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 189
    goto/16 :goto_1

    .line 191
    :cond_6
    iget-object v7, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->c:Lcom/yqritc/recyclerviewflexibledivider/a$h;

    .line 193
    invoke-interface {v7, v5, v1}, Lcom/yqritc/recyclerviewflexibledivider/a$h;->a(ILandroidx/recyclerview/widget/RecyclerView;)Landroid/graphics/Paint;

    .line 196
    move-result-object v5

    .line 197
    iput-object v5, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->i:Landroid/graphics/Paint;

    .line 199
    iget v7, v9, Landroid/graphics/Rect;->left:I

    .line 201
    int-to-float v7, v7

    .line 202
    iget v10, v9, Landroid/graphics/Rect;->top:I

    .line 204
    int-to-float v10, v10

    .line 205
    iget v11, v9, Landroid/graphics/Rect;->right:I

    .line 207
    int-to-float v11, v11

    .line 208
    iget v9, v9, Landroid/graphics/Rect;->bottom:I

    .line 210
    int-to-float v9, v9

    .line 211
    move-object/from16 v16, p1

    .line 213
    move-object/from16 v21, v5

    .line 215
    move/from16 v17, v7

    .line 217
    move/from16 v20, v9

    .line 219
    move/from16 v18, v10

    .line 221
    move/from16 v19, v11

    .line 223
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 226
    goto/16 :goto_1

    .line 228
    :cond_7
    iget-object v7, v0, Lcom/yqritc/recyclerviewflexibledivider/a;->e:Lcom/yqritc/recyclerviewflexibledivider/a$g;

    .line 230
    invoke-interface {v7, v5, v1}, Lcom/yqritc/recyclerviewflexibledivider/a$g;->a(ILandroidx/recyclerview/widget/RecyclerView;)Landroid/graphics/drawable/Drawable;

    .line 233
    move-result-object v5

    .line 234
    invoke-virtual {v5, v9}, Landroid/graphics/drawable/Drawable;->setBounds(Landroid/graphics/Rect;)V

    .line 237
    move-object/from16 v11, p1

    .line 239
    invoke-virtual {v5, v11}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 242
    :goto_2
    move v5, v8

    .line 243
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 245
    goto/16 :goto_0

    .line 247
    :cond_8
    :goto_4
    return-void
.end method
