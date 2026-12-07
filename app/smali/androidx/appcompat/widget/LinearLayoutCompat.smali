.class public Landroidx/appcompat/widget/LinearLayoutCompat;
.super Landroid/view/ViewGroup;
.source "LinearLayoutCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;,
        Landroidx/appcompat/widget/LinearLayoutCompat$a;,
        Landroidx/appcompat/widget/LinearLayoutCompat$b;
    }
.end annotation


# static fields
.field private static final A:Ljava/lang/String;

.field public static final p:I = 0x0

.field public static final q:I = 0x1

.field public static final r:I = 0x0

.field public static final s:I = 0x1

.field public static final t:I = 0x2

.field public static final u:I = 0x4

.field private static final v:I = 0x4

.field private static final w:I = 0x0

.field private static final x:I = 0x1

.field private static final y:I = 0x2

.field private static final z:I = 0x3


# instance fields
.field private a:Z

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private g:F

.field private h:Z

.field private i:[I

.field private j:[I

.field private k:Landroid/graphics/drawable/Drawable;

.field private l:I

.field private m:I

.field private n:I

.field private o:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    sput-object v0, Landroidx/appcompat/widget/LinearLayoutCompat;->A:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 11
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->a:Z

    const/4 v1, -0x1

    .line 5
    iput v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    const/4 v2, 0x0

    .line 6
    iput v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->c:I

    const v3, 0x800033

    .line 7
    iput v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 8
    sget-object v3, Ld/a$m;->L3:[I

    invoke-static {p1, p2, v3, p3, v2}, Landroidx/appcompat/widget/w1;->G(Landroid/content/Context;Landroid/util/AttributeSet;[III)Landroidx/appcompat/widget/w1;

    move-result-object v3

    .line 9
    sget-object v6, Ld/a$m;->L3:[I

    .line 10
    invoke-virtual {v3}, Landroidx/appcompat/widget/w1;->B()Landroid/content/res/TypedArray;

    move-result-object v8

    const/4 v10, 0x0

    move-object v4, p0

    move-object v5, p1

    move-object v7, p2

    move v9, p3

    .line 11
    invoke-static/range {v4 .. v10}, Landroidx/core/view/y1;->G1(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 12
    sget p1, Ld/a$m;->N3:I

    invoke-virtual {v3, p1, v1}, Landroidx/appcompat/widget/w1;->o(II)I

    move-result p1

    if-ltz p1, :cond_0

    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->b0(I)V

    .line 14
    :cond_0
    sget p1, Ld/a$m;->M3:I

    invoke-virtual {v3, p1, v1}, Landroidx/appcompat/widget/w1;->o(II)I

    move-result p1

    if-ltz p1, :cond_1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->Y(I)V

    .line 16
    :cond_1
    sget p1, Ld/a$m;->O3:I

    invoke-virtual {v3, p1, v0}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p1

    if-nez p1, :cond_2

    .line 17
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->T(Z)V

    .line 18
    :cond_2
    sget p1, Ld/a$m;->Q3:I

    const/high16 p2, -0x40800000    # -1.0f

    invoke-virtual {v3, p1, p2}, Landroidx/appcompat/widget/w1;->j(IF)F

    move-result p1

    iput p1, v4, Landroidx/appcompat/widget/LinearLayoutCompat;->g:F

    .line 19
    sget p1, Ld/a$m;->P3:I

    .line 20
    invoke-virtual {v3, p1, v1}, Landroidx/appcompat/widget/w1;->o(II)I

    move-result p1

    iput p1, v4, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 21
    sget p1, Ld/a$m;->T3:I

    invoke-virtual {v3, p1, v2}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    move-result p1

    iput-boolean p1, v4, Landroidx/appcompat/widget/LinearLayoutCompat;->h:Z

    .line 22
    sget p1, Ld/a$m;->R3:I

    invoke-virtual {v3, p1}, Landroidx/appcompat/widget/w1;->h(I)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->W(Landroid/graphics/drawable/Drawable;)V

    .line 23
    sget p1, Ld/a$m;->U3:I

    invoke-virtual {v3, p1, v2}, Landroidx/appcompat/widget/w1;->o(II)I

    move-result p1

    iput p1, v4, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 24
    sget p1, Ld/a$m;->S3:I

    invoke-virtual {v3, p1, v2}, Landroidx/appcompat/widget/w1;->g(II)I

    move-result p1

    iput p1, v4, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 25
    invoke-virtual {v3}, Landroidx/appcompat/widget/w1;->I()V

    return-void
.end method

.method private V(Landroid/view/View;IIII)V
    .locals 0

    .prologue
    .line 1
    add-int/2addr p4, p2

    .line 2
    add-int/2addr p5, p3

    .line 3
    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/View;->layout(IIII)V

    .line 6
    return-void
.end method

.method private p(II)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 10
    move-result v6

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-ge v0, p1, :cond_1

    .line 14
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x8

    .line 24
    if-eq v1, v2, :cond_0

    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 32
    iget v2, v1, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 34
    const/4 v4, -0x1

    .line 35
    if-ne v2, v4, :cond_0

    .line 37
    iget v8, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 39
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 42
    move-result v2

    .line 43
    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    move-object v2, p0

    .line 48
    move v4, p2

    .line 49
    invoke-virtual/range {v2 .. v7}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 52
    iput v8, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    move v4, p2

    .line 56
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 58
    move p2, v4

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-void
.end method

.method private s(II)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 10
    move-result v4

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    if-ge v0, p1, :cond_1

    .line 14
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x8

    .line 24
    if-eq v1, v2, :cond_0

    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 32
    iget v2, v1, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 34
    const/4 v5, -0x1

    .line 35
    if-ne v2, v5, :cond_0

    .line 37
    iget v8, v1, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 39
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredHeight()I

    .line 42
    move-result v2

    .line 43
    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    move-object v2, p0

    .line 48
    move v6, p2

    .line 49
    invoke-virtual/range {v2 .. v7}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 52
    iput v8, v1, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    move v6, p2

    .line 56
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 58
    move p2, v6

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-void
.end method


# virtual methods
.method public A()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 3
    return v0
.end method

.method public B()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 3
    return v0
.end method

.method public C()I
    .locals 1
    .annotation build Landroidx/annotation/a0;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 3
    return v0
.end method

.method D(Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method E(Landroid/view/View;)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 3
    return v0
.end method

.method public G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 3
    return v0
.end method

.method H(I)Landroid/view/View;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method I()I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public J()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->g:F

    .line 3
    return v0
.end method

.method protected K(I)Z
    .locals 4
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_1

    .line 5
    iget p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 7
    and-int/2addr p1, v1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    return v0

    .line 12
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 15
    move-result v2

    .line 16
    if-ne p1, v2, :cond_3

    .line 18
    iget p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 20
    and-int/lit8 p1, p1, 0x4

    .line 22
    if-eqz p1, :cond_2

    .line 24
    return v1

    .line 25
    :cond_2
    return v0

    .line 26
    :cond_3
    iget v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 28
    and-int/lit8 v2, v2, 0x2

    .line 30
    if-eqz v2, :cond_5

    .line 32
    sub-int/2addr p1, v1

    .line 33
    :goto_0
    if-ltz p1, :cond_5

    .line 35
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 42
    move-result v2

    .line 43
    const/16 v3, 0x8

    .line 45
    if-eq v2, v3, :cond_4

    .line 47
    return v1

    .line 48
    :cond_4
    add-int/lit8 p1, p1, -0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_5
    return v0
.end method

.method public L()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->a:Z

    .line 3
    return v0
.end method

.method public M()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->h:Z

    .line 3
    return v0
.end method

.method N(IIII)V
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static {v0}, Landroidx/appcompat/widget/k2;->b(Landroid/view/View;)Z

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 10
    move-result v2

    .line 11
    sub-int v3, p4, p2

    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 16
    move-result v4

    .line 17
    sub-int v4, v3, v4

    .line 19
    sub-int/2addr v3, v2

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 23
    move-result v5

    .line 24
    sub-int/2addr v3, v5

    .line 25
    invoke-virtual {v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->I()I

    .line 28
    move-result v5

    .line 29
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 31
    const v7, 0x800007

    .line 34
    and-int/2addr v7, v6

    .line 35
    and-int/lit8 v6, v6, 0x70

    .line 37
    iget-boolean v8, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->a:Z

    .line 39
    iget-object v9, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->i:[I

    .line 41
    iget-object v10, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->j:[I

    .line 43
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 46
    move-result v11

    .line 47
    invoke-static {v7, v11}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 50
    move-result v7

    .line 51
    const/4 v11, 0x1

    .line 52
    const/4 v12, 0x2

    .line 53
    if-eq v7, v11, :cond_1

    .line 55
    const/4 v13, 0x5

    .line 56
    if-eq v7, v13, :cond_0

    .line 58
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 61
    move-result v7

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 66
    move-result v7

    .line 67
    add-int v7, v7, p3

    .line 69
    sub-int v7, v7, p1

    .line 71
    iget v13, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 73
    sub-int/2addr v7, v13

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 78
    move-result v7

    .line 79
    sub-int v13, p3, p1

    .line 81
    iget v14, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 83
    invoke-static {v13, v14, v12, v7}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 86
    move-result v7

    .line 87
    :goto_0
    const/4 v13, 0x0

    .line 88
    if-eqz v1, :cond_2

    .line 90
    add-int/lit8 v1, v5, -0x1

    .line 92
    const/4 v15, -0x1

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    move v15, v11

    .line 95
    move v1, v13

    .line 96
    :goto_1
    if-ge v13, v5, :cond_d

    .line 98
    mul-int v16, v15, v13

    .line 100
    move/from16 p2, v11

    .line 102
    add-int v11, v16, v1

    .line 104
    move/from16 p4, v12

    .line 106
    invoke-virtual {v0, v11}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 109
    move-result-object v12

    .line 110
    if-nez v12, :cond_4

    .line 112
    move/from16 p3, v1

    .line 114
    :cond_3
    move/from16 v16, v4

    .line 116
    move/from16 v18, v5

    .line 118
    move/from16 v19, v6

    .line 120
    const/4 v6, -0x1

    .line 121
    goto/16 :goto_4

    .line 123
    :cond_4
    invoke-virtual {v12}, Landroid/view/View;->getVisibility()I

    .line 126
    move-result v14

    .line 127
    move/from16 p3, v1

    .line 129
    const/16 v1, 0x8

    .line 131
    if-eq v14, v1, :cond_3

    .line 133
    invoke-virtual {v12}, Landroid/view/View;->getMeasuredWidth()I

    .line 136
    move-result v1

    .line 137
    invoke-virtual {v12}, Landroid/view/View;->getMeasuredHeight()I

    .line 140
    move-result v14

    .line 141
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 144
    move-result-object v16

    .line 145
    move/from16 v17, v1

    .line 147
    move-object/from16 v1, v16

    .line 149
    check-cast v1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 151
    move/from16 v16, v4

    .line 153
    if-eqz v8, :cond_5

    .line 155
    iget v4, v1, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 157
    move/from16 v18, v5

    .line 159
    const/4 v5, -0x1

    .line 160
    if-eq v4, v5, :cond_6

    .line 162
    invoke-virtual {v12}, Landroid/view/View;->getBaseline()I

    .line 165
    move-result v5

    .line 166
    goto :goto_2

    .line 167
    :cond_5
    move/from16 v18, v5

    .line 169
    :cond_6
    const/4 v5, -0x1

    .line 170
    :goto_2
    iget v4, v1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 172
    if-gez v4, :cond_7

    .line 174
    move v4, v6

    .line 175
    :cond_7
    and-int/lit8 v4, v4, 0x70

    .line 177
    move/from16 v19, v6

    .line 179
    const/16 v6, 0x10

    .line 181
    if-eq v4, v6, :cond_a

    .line 183
    const/16 v6, 0x30

    .line 185
    if-eq v4, v6, :cond_9

    .line 187
    const/16 v6, 0x50

    .line 189
    if-eq v4, v6, :cond_8

    .line 191
    move v4, v2

    .line 192
    const/4 v6, -0x1

    .line 193
    goto :goto_3

    .line 194
    :cond_8
    sub-int v4, v16, v14

    .line 196
    iget v6, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 198
    sub-int/2addr v4, v6

    .line 199
    const/4 v6, -0x1

    .line 200
    if-eq v5, v6, :cond_b

    .line 202
    invoke-virtual {v12}, Landroid/view/View;->getMeasuredHeight()I

    .line 205
    move-result v20

    .line 206
    sub-int v20, v20, v5

    .line 208
    aget v5, v10, p4

    .line 210
    sub-int v5, v5, v20

    .line 212
    sub-int/2addr v4, v5

    .line 213
    goto :goto_3

    .line 214
    :cond_9
    const/4 v6, -0x1

    .line 215
    iget v4, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 217
    add-int/2addr v4, v2

    .line 218
    if-eq v5, v6, :cond_b

    .line 220
    aget v20, v9, p2

    .line 222
    sub-int v20, v20, v5

    .line 224
    add-int v4, v20, v4

    .line 226
    goto :goto_3

    .line 227
    :cond_a
    move/from16 v4, p4

    .line 229
    const/4 v6, -0x1

    .line 230
    invoke-static {v3, v14, v4, v2}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 233
    move-result v5

    .line 234
    iget v4, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 236
    add-int/2addr v5, v4

    .line 237
    iget v4, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 239
    sub-int v4, v5, v4

    .line 241
    :cond_b
    :goto_3
    invoke-virtual {v0, v11}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    .line 244
    move-result v5

    .line 245
    if-eqz v5, :cond_c

    .line 247
    iget v5, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 249
    add-int/2addr v7, v5

    .line 250
    :cond_c
    iget v5, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 252
    add-int/2addr v7, v5

    .line 253
    add-int v5, v7, v17

    .line 255
    add-int/2addr v14, v4

    .line 256
    invoke-virtual {v12, v7, v4, v5, v14}, Landroid/view/View;->layout(IIII)V

    .line 259
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 261
    add-int v1, v17, v1

    .line 263
    add-int/2addr v1, v7

    .line 264
    move v7, v1

    .line 265
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 267
    move/from16 v11, p2

    .line 269
    move/from16 v1, p3

    .line 271
    move/from16 v4, v16

    .line 273
    move/from16 v5, v18

    .line 275
    move/from16 v6, v19

    .line 277
    const/4 v12, 0x2

    .line 278
    goto/16 :goto_1

    .line 280
    :cond_d
    return-void
.end method

.method O(IIII)V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 4
    move-result v0

    .line 5
    sub-int/2addr p3, p1

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 9
    move-result p1

    .line 10
    sub-int p1, p3, p1

    .line 12
    sub-int/2addr p3, v0

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 16
    move-result v1

    .line 17
    sub-int/2addr p3, v1

    .line 18
    invoke-virtual {p0}, Landroidx/appcompat/widget/LinearLayoutCompat;->I()I

    .line 21
    move-result v1

    .line 22
    iget v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 24
    and-int/lit8 v3, v2, 0x70

    .line 26
    const v4, 0x800007

    .line 29
    and-int/2addr v2, v4

    .line 30
    const/16 v4, 0x10

    .line 32
    const/4 v5, 0x2

    .line 33
    if-eq v3, v4, :cond_1

    .line 35
    const/16 v4, 0x50

    .line 37
    if-eq v3, v4, :cond_0

    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 42
    move-result p2

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 47
    move-result v3

    .line 48
    add-int/2addr v3, p4

    .line 49
    sub-int/2addr v3, p2

    .line 50
    iget p2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 52
    sub-int p2, v3, p2

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 58
    move-result v3

    .line 59
    sub-int/2addr p4, p2

    .line 60
    iget p2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 62
    invoke-static {p4, p2, v5, v3}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 65
    move-result p2

    .line 66
    :goto_0
    const/4 p4, 0x0

    .line 67
    :goto_1
    if-ge p4, v1, :cond_8

    .line 69
    invoke-virtual {p0, p4}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 72
    move-result-object v3

    .line 73
    if-nez v3, :cond_2

    .line 75
    goto :goto_4

    .line 76
    :cond_2
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 79
    move-result v4

    .line 80
    const/16 v6, 0x8

    .line 82
    if-eq v4, v6, :cond_7

    .line 84
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 87
    move-result v4

    .line 88
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredHeight()I

    .line 91
    move-result v6

    .line 92
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 95
    move-result-object v7

    .line 96
    check-cast v7, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 98
    iget v8, v7, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 100
    if-gez v8, :cond_3

    .line 102
    move v8, v2

    .line 103
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 106
    move-result v9

    .line 107
    invoke-static {v8, v9}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 110
    move-result v8

    .line 111
    and-int/lit8 v8, v8, 0x7

    .line 113
    const/4 v9, 0x1

    .line 114
    if-eq v8, v9, :cond_5

    .line 116
    const/4 v9, 0x5

    .line 117
    if-eq v8, v9, :cond_4

    .line 119
    iget v8, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 121
    add-int/2addr v8, v0

    .line 122
    goto :goto_3

    .line 123
    :cond_4
    sub-int v8, p1, v4

    .line 125
    iget v9, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 127
    :goto_2
    sub-int/2addr v8, v9

    .line 128
    goto :goto_3

    .line 129
    :cond_5
    invoke-static {p3, v4, v5, v0}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 132
    move-result v8

    .line 133
    iget v9, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 135
    add-int/2addr v8, v9

    .line 136
    iget v9, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 138
    goto :goto_2

    .line 139
    :goto_3
    invoke-virtual {p0, p4}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    .line 142
    move-result v9

    .line 143
    if-eqz v9, :cond_6

    .line 145
    iget v9, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    .line 147
    add-int/2addr p2, v9

    .line 148
    :cond_6
    iget v9, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 150
    add-int/2addr p2, v9

    .line 151
    add-int/2addr v4, v8

    .line 152
    add-int v9, p2, v6

    .line 154
    invoke-virtual {v3, v8, p2, v4, v9}, Landroid/view/View;->layout(IIII)V

    .line 157
    iget v3, v7, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 159
    add-int/2addr v6, v3

    .line 160
    add-int/2addr v6, p2

    .line 161
    move p2, v6

    .line 162
    :cond_7
    :goto_4
    add-int/lit8 p4, p4, 0x1

    .line 164
    goto :goto_1

    .line 165
    :cond_8
    return-void
.end method

.method P(Landroid/view/View;IIIII)V
    .locals 0

    .prologue
    .line 1
    move-object p2, p1

    .line 2
    move-object p1, p0

    .line 3
    invoke-virtual/range {p1 .. p6}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 6
    return-void
.end method

.method Q(II)V
    .locals 37

    .prologue
    move-object/from16 v0, p0

    const/4 v7, 0x0

    .line 1
    iput v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 2
    invoke-virtual {v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->I()I

    move-result v8

    .line 3
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v9

    .line 4
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v10

    .line 5
    iget-object v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->i:[I

    const/4 v11, 0x4

    if-eqz v1, :cond_0

    iget-object v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->j:[I

    if-nez v1, :cond_1

    .line 6
    :cond_0
    new-array v1, v11, [I

    iput-object v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->i:[I

    .line 7
    new-array v1, v11, [I

    iput-object v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->j:[I

    .line 8
    :cond_1
    iget-object v12, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->i:[I

    .line 9
    iget-object v13, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->j:[I

    const/4 v14, 0x3

    const/4 v15, -0x1

    .line 10
    aput v15, v12, v14

    const/16 v16, 0x2

    aput v15, v12, v16

    const/16 v17, 0x1

    aput v15, v12, v17

    aput v15, v12, v7

    .line 11
    aput v15, v13, v14

    aput v15, v13, v16

    aput v15, v13, v17

    aput v15, v13, v7

    .line 12
    iget-boolean v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->a:Z

    .line 13
    iget-boolean v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->h:Z

    const/high16 v3, 0x40000000    # 2.0f

    if-ne v9, v3, :cond_2

    move/from16 v18, v17

    goto :goto_0

    :cond_2
    move/from16 v18, v7

    :goto_0
    const/16 v19, 0x0

    move v4, v2

    move v2, v7

    move v6, v2

    move v15, v6

    move/from16 v22, v15

    move/from16 v24, v22

    move/from16 v26, v24

    move/from16 v20, v11

    move/from16 v21, v14

    move/from16 v25, v17

    move/from16 v5, v19

    move/from16 v11, v26

    move v14, v11

    :goto_1
    move/from16 v27, v6

    const/16 v6, 0x8

    if-ge v2, v8, :cond_15

    move/from16 v30, v1

    .line 14
    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_3

    .line 15
    iget v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iput v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_2
    move/from16 v3, p1

    move/from16 v1, p2

    move/from16 v34, v9

    move-object/from16 v33, v12

    move-object/from16 v28, v13

    move/from16 v6, v27

    move/from16 v27, v4

    goto/16 :goto_c

    .line 16
    :cond_3
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v7

    if-ne v7, v6, :cond_4

    goto :goto_2

    .line 17
    :cond_4
    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    move-result v6

    if-eqz v6, :cond_5

    .line 18
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    add-int/2addr v6, v7

    iput v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 19
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 20
    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    add-float v32, v5, v6

    if-ne v9, v3, :cond_8

    .line 21
    iget v5, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    if-nez v5, :cond_8

    cmpl-float v5, v6, v19

    if-lez v5, :cond_8

    if-eqz v18, :cond_6

    .line 22
    iget v5, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    iget v3, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v6, v3

    add-int/2addr v6, v5

    iput v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_3

    .line 23
    :cond_6
    iget v3, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 24
    iget v5, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v5, v3

    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v5, v6

    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    move-result v3

    iput v3, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_3
    if-eqz v30, :cond_7

    const/4 v3, 0x0

    .line 25
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v5

    .line 26
    invoke-virtual {v1, v5, v5}, Landroid/view/View;->measure(II)V

    move/from16 v3, p1

    move/from16 v34, v9

    move-object/from16 v33, v12

    move-object/from16 v28, v13

    move/from16 v12, v27

    const/16 v29, -0x2

    move/from16 v27, v4

    move-object v4, v1

    move/from16 v1, p2

    goto/16 :goto_7

    :cond_7
    move/from16 v3, p1

    move/from16 v34, v9

    move-object/from16 v33, v12

    move-object/from16 v28, v13

    move/from16 v22, v17

    move/from16 v12, v27

    const/high16 v5, 0x40000000    # 2.0f

    const/16 v29, -0x2

    move/from16 v27, v4

    move-object v4, v1

    move/from16 v1, p2

    goto/16 :goto_8

    .line 27
    :cond_8
    iget v3, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    if-nez v3, :cond_9

    cmpl-float v3, v6, v19

    if-lez v3, :cond_9

    const/4 v3, -0x2

    .line 28
    iput v3, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    const/4 v5, 0x0

    goto :goto_4

    :cond_9
    const/4 v3, -0x2

    const/high16 v5, -0x80000000

    :goto_4
    cmpl-float v6, v32, v19

    if-nez v6, :cond_a

    .line 29
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move/from16 v36, v6

    move v6, v4

    move/from16 v4, v36

    goto :goto_5

    :cond_a
    move v6, v4

    const/4 v4, 0x0

    :goto_5
    const/16 v28, 0x0

    move/from16 v29, v3

    move/from16 v34, v9

    move-object/from16 v33, v12

    move/from16 v12, v27

    move/from16 v3, p1

    move v9, v5

    move/from16 v27, v6

    move/from16 v6, v28

    move/from16 v5, p2

    move-object/from16 v28, v13

    const/high16 v13, -0x80000000

    .line 30
    invoke-virtual/range {v0 .. v6}, Landroidx/appcompat/widget/LinearLayoutCompat;->P(Landroid/view/View;IIIII)V

    move-object v4, v1

    move v1, v5

    if-eq v9, v13, :cond_b

    .line 31
    iput v9, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 32
    :cond_b
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    move-result v5

    if-eqz v18, :cond_c

    .line 33
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v9, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v9, v5

    iget v13, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v9, v13

    add-int/2addr v9, v6

    .line 34
    iput v9, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_6

    .line 35
    :cond_c
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    add-int v9, v6, v5

    .line 36
    iget v13, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v9, v13

    iget v13, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v9, v13

    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    move-result v6

    iput v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_6
    if-eqz v27, :cond_d

    .line 37
    invoke-static {v5, v15}, Ljava/lang/Math;->max(II)I

    move-result v15

    :cond_d
    :goto_7
    const/high16 v5, 0x40000000    # 2.0f

    :goto_8
    if-eq v10, v5, :cond_e

    .line 38
    iget v5, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    const/4 v6, -0x1

    if-ne v5, v6, :cond_e

    move/from16 v5, v17

    move/from16 v26, v5

    goto :goto_9

    :cond_e
    const/4 v5, 0x0

    .line 39
    :goto_9
    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    iget v9, v7, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int/2addr v6, v9

    .line 40
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    move-result v9

    add-int/2addr v9, v6

    .line 41
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredState()I

    move-result v13

    move/from16 v35, v6

    move/from16 v6, v24

    invoke-static {v6, v13}, Landroid/view/View;->combineMeasuredStates(II)I

    move-result v24

    if-eqz v30, :cond_10

    .line 42
    invoke-virtual {v4}, Landroid/view/View;->getBaseline()I

    move-result v4

    const/4 v6, -0x1

    if-eq v4, v6, :cond_10

    .line 43
    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    if-gez v6, :cond_f

    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    :cond_f
    and-int/lit8 v6, v6, 0x70

    shr-int/lit8 v6, v6, 0x4

    and-int/lit8 v6, v6, -0x2

    shr-int/lit8 v6, v6, 0x1

    .line 44
    aget v13, v33, v6

    invoke-static {v13, v4}, Ljava/lang/Math;->max(II)I

    move-result v13

    aput v13, v33, v6

    .line 45
    aget v13, v28, v6

    sub-int v4, v9, v4

    invoke-static {v13, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    aput v4, v28, v6

    .line 46
    :cond_10
    invoke-static {v12, v9}, Ljava/lang/Math;->max(II)I

    move-result v6

    if-eqz v25, :cond_11

    .line 47
    iget v4, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    const/4 v12, -0x1

    if-ne v4, v12, :cond_11

    move/from16 v25, v17

    goto :goto_a

    :cond_11
    const/16 v25, 0x0

    .line 48
    :goto_a
    iget v4, v7, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v4, v4, v19

    if-lez v4, :cond_13

    if-eqz v5, :cond_12

    move/from16 v9, v35

    .line 49
    :cond_12
    invoke-static {v14, v9}, Ljava/lang/Math;->max(II)I

    move-result v14

    goto :goto_b

    :cond_13
    if-eqz v5, :cond_14

    move/from16 v9, v35

    .line 50
    :cond_14
    invoke-static {v11, v9}, Ljava/lang/Math;->max(II)I

    move-result v11

    :goto_b
    move/from16 v5, v32

    :goto_c
    add-int/lit8 v2, v2, 0x1

    move/from16 v4, v27

    move-object/from16 v13, v28

    move/from16 v1, v30

    move-object/from16 v12, v33

    move/from16 v9, v34

    const/high16 v3, 0x40000000    # 2.0f

    const/4 v7, 0x0

    goto/16 :goto_1

    :cond_15
    move/from16 v3, p1

    move/from16 v30, v1

    move v2, v6

    move/from16 v34, v9

    move-object/from16 v33, v12

    move-object/from16 v28, v13

    move/from16 v6, v24

    move/from16 v12, v27

    const/high16 v13, -0x80000000

    const/16 v29, -0x2

    move/from16 v1, p2

    move/from16 v27, v4

    .line 51
    iget v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    if-lez v4, :cond_16

    invoke-virtual {v0, v8}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    move-result v4

    if-eqz v4, :cond_16

    .line 52
    iget v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    add-int/2addr v4, v7

    iput v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 53
    :cond_16
    aget v4, v33, v17

    const/4 v7, -0x1

    if-ne v4, v7, :cond_18

    const/16 v31, 0x0

    aget v9, v33, v31

    if-ne v9, v7, :cond_18

    aget v9, v33, v16

    if-ne v9, v7, :cond_18

    aget v9, v33, v21

    if-eq v9, v7, :cond_17

    goto :goto_d

    :cond_17
    move v2, v12

    goto :goto_e

    .line 54
    :cond_18
    :goto_d
    aget v7, v33, v21

    const/16 v31, 0x0

    aget v9, v33, v31

    aget v2, v33, v16

    .line 55
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 56
    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 57
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 58
    aget v4, v28, v21

    aget v7, v28, v31

    aget v9, v28, v17

    aget v13, v28, v16

    .line 59
    invoke-static {v9, v13}, Ljava/lang/Math;->max(II)I

    move-result v9

    .line 60
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v7

    .line 61
    invoke-static {v4, v7}, Ljava/lang/Math;->max(II)I

    move-result v4

    add-int/2addr v4, v2

    .line 62
    invoke-static {v12, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    :goto_e
    if-eqz v27, :cond_1e

    move/from16 v4, v34

    const/high16 v13, -0x80000000

    if-eq v4, v13, :cond_19

    if-nez v4, :cond_1a

    :cond_19
    const/4 v7, 0x0

    goto :goto_f

    :cond_1a
    move/from16 v32, v2

    goto :goto_13

    .line 63
    :goto_f
    iput v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    const/4 v7, 0x0

    :goto_10
    if-ge v7, v8, :cond_1a

    .line 64
    invoke-virtual {v0, v7}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v9

    if-nez v9, :cond_1b

    .line 65
    iget v9, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iput v9, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_11

    .line 66
    :cond_1b
    invoke-virtual {v9}, Landroid/view/View;->getVisibility()I

    move-result v12

    const/16 v13, 0x8

    if-ne v12, v13, :cond_1c

    :goto_11
    move/from16 v32, v2

    goto :goto_12

    .line 67
    :cond_1c
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v9

    check-cast v9, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    if-eqz v18, :cond_1d

    .line 68
    iget v12, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v13, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v13, v15

    iget v9, v9, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v13, v9

    add-int/2addr v13, v12

    .line 69
    iput v13, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_11

    .line 70
    :cond_1d
    iget v12, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    add-int v13, v12, v15

    move/from16 v32, v2

    .line 71
    iget v2, v9, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v13, v2

    iget v2, v9, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v13, v2

    invoke-static {v12, v13}, Ljava/lang/Math;->max(II)I

    move-result v2

    iput v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_12
    add-int/lit8 v7, v7, 0x1

    move/from16 v2, v32

    goto :goto_10

    :cond_1e
    move/from16 v32, v2

    move/from16 v4, v34

    .line 72
    :goto_13
    iget v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v7

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v9

    add-int/2addr v9, v7

    add-int/2addr v9, v2

    iput v9, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 73
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    move-result v2

    invoke-static {v9, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    const/4 v7, 0x0

    .line 74
    invoke-static {v2, v3, v7}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v2

    const v7, 0xffffff

    and-int/2addr v7, v2

    .line 75
    iget v9, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    sub-int/2addr v7, v9

    if-nez v22, :cond_23

    if-eqz v7, :cond_1f

    cmpl-float v12, v5, v19

    if-lez v12, :cond_1f

    goto :goto_16

    .line 76
    :cond_1f
    invoke-static {v11, v14}, Ljava/lang/Math;->max(II)I

    move-result v5

    if-eqz v27, :cond_22

    const/high16 v7, 0x40000000    # 2.0f

    if-eq v4, v7, :cond_22

    const/4 v7, 0x0

    :goto_14
    if-ge v7, v8, :cond_22

    .line 77
    invoke-virtual {v0, v7}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_21

    .line 78
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    move-result v11

    const/16 v13, 0x8

    if-ne v11, v13, :cond_20

    goto :goto_15

    .line 79
    :cond_20
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v11

    check-cast v11, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 80
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v11, v11, v19

    if-lez v11, :cond_21

    const/high16 v11, 0x40000000    # 2.0f

    .line 81
    invoke-static {v15, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v12

    .line 82
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    move-result v13

    invoke-static {v13, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v13

    .line 83
    invoke-virtual {v4, v12, v13}, Landroid/view/View;->measure(II)V

    :cond_21
    :goto_15
    add-int/lit8 v7, v7, 0x1

    goto :goto_14

    :cond_22
    move/from16 v27, v2

    move/from16 v24, v6

    move/from16 v2, v32

    const/high16 v22, -0x1000000

    goto/16 :goto_26

    .line 84
    :cond_23
    :goto_16
    iget v12, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->g:F

    cmpl-float v13, v12, v19

    if-lez v13, :cond_24

    move v5, v12

    :cond_24
    const/16 v23, -0x1

    .line 85
    aput v23, v33, v21

    aput v23, v33, v16

    aput v23, v33, v17

    const/4 v12, 0x0

    aput v23, v33, v12

    .line 86
    aput v23, v28, v21

    aput v23, v28, v16

    aput v23, v28, v17

    aput v23, v28, v12

    .line 87
    iput v12, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move v12, v6

    const/4 v6, -0x1

    const/4 v13, 0x0

    :goto_17
    if-ge v13, v8, :cond_33

    .line 88
    invoke-virtual {v0, v13}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v14

    if-eqz v14, :cond_32

    .line 89
    invoke-virtual {v14}, Landroid/view/View;->getVisibility()I

    move-result v15

    const/16 v9, 0x8

    const/high16 v22, -0x1000000

    if-ne v15, v9, :cond_25

    :goto_18
    move/from16 v27, v2

    move/from16 v34, v4

    goto/16 :goto_23

    .line 90
    :cond_25
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v15

    check-cast v15, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 91
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v27, v9, v19

    if-lez v27, :cond_2a

    move/from16 v27, v2

    int-to-float v2, v7

    mul-float/2addr v2, v9

    div-float/2addr v2, v5

    float-to-int v2, v2

    sub-float/2addr v5, v9

    sub-int/2addr v7, v2

    .line 92
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v9

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v32

    add-int v32, v32, v9

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    add-int v32, v32, v9

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int v9, v32, v9

    move/from16 v32, v2

    iget v2, v15, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 93
    invoke-static {v1, v9, v2}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v2

    .line 94
    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->width:I

    if-nez v9, :cond_28

    const/high16 v9, 0x40000000    # 2.0f

    if-eq v4, v9, :cond_26

    :goto_19
    move/from16 v34, v4

    goto :goto_1b

    :cond_26
    move/from16 v34, v4

    if-lez v32, :cond_27

    move/from16 v4, v32

    goto :goto_1a

    :cond_27
    const/4 v4, 0x0

    .line 95
    :goto_1a
    invoke-static {v4, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v4

    invoke-virtual {v14, v4, v2}, Landroid/view/View;->measure(II)V

    goto :goto_1c

    :cond_28
    const/high16 v9, 0x40000000    # 2.0f

    goto :goto_19

    .line 96
    :goto_1b
    invoke-virtual {v14}, Landroid/view/View;->getMeasuredWidth()I

    move-result v4

    add-int v4, v4, v32

    if-gez v4, :cond_29

    const/4 v4, 0x0

    .line 97
    :cond_29
    invoke-static {v4, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v4

    .line 98
    invoke-virtual {v14, v4, v2}, Landroid/view/View;->measure(II)V

    .line 99
    :goto_1c
    invoke-virtual {v14}, Landroid/view/View;->getMeasuredState()I

    move-result v2

    and-int v2, v2, v22

    .line 100
    invoke-static {v12, v2}, Landroid/view/View;->combineMeasuredStates(II)I

    move-result v12

    goto :goto_1d

    :cond_2a
    move/from16 v27, v2

    move/from16 v34, v4

    :goto_1d
    if-eqz v18, :cond_2b

    .line 101
    iget v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    invoke-virtual {v14}, Landroid/view/View;->getMeasuredWidth()I

    move-result v4

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v4, v9

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v4, v9

    add-int/2addr v4, v2

    .line 102
    iput v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_1e
    const/high16 v9, 0x40000000    # 2.0f

    goto :goto_1f

    .line 103
    :cond_2b
    iget v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 104
    invoke-virtual {v14}, Landroid/view/View;->getMeasuredWidth()I

    move-result v4

    add-int/2addr v4, v2

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int/2addr v4, v9

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v4, v9

    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    iput v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_1e

    :goto_1f
    if-eq v10, v9, :cond_2c

    .line 105
    iget v2, v15, Landroid/widget/LinearLayout$LayoutParams;->height:I

    const/4 v4, -0x1

    if-ne v2, v4, :cond_2c

    move/from16 v2, v17

    goto :goto_20

    :cond_2c
    const/4 v2, 0x0

    .line 106
    :goto_20
    iget v4, v15, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    iget v9, v15, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int/2addr v4, v9

    .line 107
    invoke-virtual {v14}, Landroid/view/View;->getMeasuredHeight()I

    move-result v9

    add-int/2addr v9, v4

    .line 108
    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    move-result v6

    if-eqz v2, :cond_2d

    goto :goto_21

    :cond_2d
    move v4, v9

    .line 109
    :goto_21
    invoke-static {v11, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    if-eqz v25, :cond_2e

    .line 110
    iget v4, v15, Landroid/widget/LinearLayout$LayoutParams;->height:I

    const/4 v11, -0x1

    if-ne v4, v11, :cond_2f

    move/from16 v4, v17

    goto :goto_22

    :cond_2e
    const/4 v11, -0x1

    :cond_2f
    const/4 v4, 0x0

    :goto_22
    if-eqz v30, :cond_31

    .line 111
    invoke-virtual {v14}, Landroid/view/View;->getBaseline()I

    move-result v14

    if-eq v14, v11, :cond_31

    .line 112
    iget v11, v15, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    if-gez v11, :cond_30

    iget v11, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    :cond_30
    and-int/lit8 v11, v11, 0x70

    shr-int/lit8 v11, v11, 0x4

    and-int/lit8 v11, v11, -0x2

    shr-int/lit8 v11, v11, 0x1

    .line 113
    aget v15, v33, v11

    invoke-static {v15, v14}, Ljava/lang/Math;->max(II)I

    move-result v15

    aput v15, v33, v11

    .line 114
    aget v15, v28, v11

    sub-int/2addr v9, v14

    invoke-static {v15, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    aput v9, v28, v11

    :cond_31
    move v11, v2

    move/from16 v25, v4

    goto :goto_23

    :cond_32
    const/high16 v22, -0x1000000

    goto/16 :goto_18

    :goto_23
    add-int/lit8 v13, v13, 0x1

    move/from16 v2, v27

    move/from16 v4, v34

    goto/16 :goto_17

    :cond_33
    move/from16 v27, v2

    const/high16 v22, -0x1000000

    .line 115
    iget v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v5

    add-int/2addr v5, v4

    add-int/2addr v5, v2

    iput v5, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 116
    aget v2, v33, v17

    const/4 v4, -0x1

    if-ne v2, v4, :cond_35

    const/16 v31, 0x0

    aget v5, v33, v31

    if-ne v5, v4, :cond_35

    aget v5, v33, v16

    if-ne v5, v4, :cond_35

    aget v5, v33, v21

    if-eq v5, v4, :cond_34

    goto :goto_24

    :cond_34
    move v2, v6

    goto :goto_25

    .line 117
    :cond_35
    :goto_24
    aget v4, v33, v21

    const/16 v31, 0x0

    aget v5, v33, v31

    aget v7, v33, v16

    .line 118
    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 119
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 120
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 121
    aget v4, v28, v21

    aget v5, v28, v31

    aget v7, v28, v17

    aget v9, v28, v16

    .line 122
    invoke-static {v7, v9}, Ljava/lang/Math;->max(II)I

    move-result v7

    .line 123
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 124
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    add-int/2addr v4, v2

    .line 125
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    :goto_25
    move v5, v11

    move/from16 v24, v12

    :goto_26
    if-nez v25, :cond_36

    const/high16 v9, 0x40000000    # 2.0f

    if-eq v10, v9, :cond_36

    move v2, v5

    .line 126
    :cond_36
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v5

    add-int/2addr v5, v4

    add-int/2addr v5, v2

    .line 127
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v2

    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    and-int v4, v24, v22

    or-int v4, v27, v4

    shl-int/lit8 v5, v24, 0x10

    .line 128
    invoke-static {v2, v1, v5}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v1

    .line 129
    invoke-virtual {v0, v4, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    if-eqz v26, :cond_37

    .line 130
    invoke-direct {v0, v8, v3}, Landroidx/appcompat/widget/LinearLayoutCompat;->p(II)V

    :cond_37
    return-void
.end method

.method R(I)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method S(II)V
    .locals 25

    .prologue
    move-object/from16 v0, p0

    const/4 v7, 0x0

    .line 1
    iput v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 2
    invoke-virtual {v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->I()I

    move-result v8

    .line 3
    invoke-static/range {p1 .. p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v9

    .line 4
    invoke-static/range {p2 .. p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v10

    .line 5
    iget v11, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 6
    iget-boolean v12, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->h:Z

    move v2, v7

    move v3, v2

    move v4, v3

    move v5, v4

    move v6, v5

    move v15, v6

    move/from16 v16, v15

    move/from16 v18, v16

    const/4 v1, 0x0

    const/16 v17, 0x1

    :goto_0
    const/16 v19, 0x0

    const/16 v7, 0x8

    const/high16 v14, 0x40000000    # 2.0f

    if-ge v2, v8, :cond_11

    move/from16 v20, v1

    .line 7
    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_0

    .line 8
    iget v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iput v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_1
    move v14, v3

    move/from16 v24, v8

    move/from16 v23, v10

    move/from16 v22, v12

    move/from16 v1, v20

    move/from16 v3, p1

    move v10, v5

    move/from16 v5, p2

    goto/16 :goto_c

    .line 9
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    move-result v13

    if-ne v13, v7, :cond_1

    goto :goto_1

    .line 10
    :cond_1
    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    move-result v7

    if-eqz v7, :cond_2

    .line 11
    iget v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v13, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    add-int/2addr v7, v13

    iput v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 12
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v7

    check-cast v7, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 13
    iget v13, v7, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    add-float v20, v20, v13

    if-ne v10, v14, :cond_3

    .line 14
    iget v14, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    if-nez v14, :cond_3

    cmpl-float v14, v13, v19

    if-lez v14, :cond_3

    .line 15
    iget v13, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 16
    iget v14, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    add-int/2addr v14, v13

    move-object/from16 v22, v1

    iget v1, v7, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int/2addr v14, v1

    invoke-static {v13, v14}, Ljava/lang/Math;->max(II)I

    move-result v1

    iput v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move v14, v3

    move/from16 v24, v8

    move/from16 v23, v10

    move-object/from16 v21, v22

    const/16 v16, 0x1

    move/from16 v3, p1

    move v10, v5

    move v8, v6

    move/from16 v22, v12

    move/from16 v5, p2

    goto/16 :goto_5

    :cond_3
    move-object/from16 v22, v1

    .line 17
    iget v1, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    if-nez v1, :cond_4

    cmpl-float v1, v13, v19

    if-lez v1, :cond_4

    const/4 v1, -0x2

    .line 18
    iput v1, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    const/4 v13, 0x0

    goto :goto_2

    :cond_4
    const/high16 v13, -0x80000000

    :goto_2
    cmpl-float v1, v20, v19

    if-nez v1, :cond_5

    .line 19
    iget v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move v14, v6

    move v6, v1

    move v1, v14

    :goto_3
    move v14, v4

    goto :goto_4

    :cond_5
    move v1, v6

    const/4 v6, 0x0

    goto :goto_3

    :goto_4
    const/4 v4, 0x0

    move/from16 v24, v8

    move/from16 v23, v10

    move v8, v1

    move v10, v5

    move-object/from16 v1, v22

    move/from16 v5, p2

    move/from16 v22, v12

    move v12, v14

    move v14, v3

    move/from16 v3, p1

    .line 20
    invoke-virtual/range {v0 .. v6}, Landroidx/appcompat/widget/LinearLayoutCompat;->P(Landroid/view/View;IIIII)V

    move-object v4, v1

    const/high16 v1, -0x80000000

    if-eq v13, v1, :cond_6

    .line 21
    iput v13, v7, Landroid/widget/LinearLayout$LayoutParams;->height:I

    .line 22
    :cond_6
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    .line 23
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    add-int v13, v6, v1

    move-object/from16 v21, v4

    .line 24
    iget v4, v7, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    add-int/2addr v13, v4

    iget v4, v7, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int/2addr v13, v4

    invoke-static {v6, v13}, Ljava/lang/Math;->max(II)I

    move-result v4

    iput v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    if-eqz v22, :cond_7

    .line 25
    invoke-static {v1, v12}, Ljava/lang/Math;->max(II)I

    move-result v4

    goto :goto_5

    :cond_7
    move v4, v12

    :goto_5
    if-ltz v11, :cond_8

    add-int/lit8 v1, v2, 0x1

    if-ne v11, v1, :cond_8

    .line 26
    iget v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iput v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->c:I

    :cond_8
    if-ge v2, v11, :cond_9

    .line 27
    iget v1, v7, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v1, v1, v19

    if-gtz v1, :cond_a

    :cond_9
    const/high16 v1, 0x40000000    # 2.0f

    goto :goto_6

    .line 28
    :cond_a
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won\'t work.  Either remove the weight, or don\'t set mBaselineAlignedChildIndex."

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    :goto_6
    if-eq v9, v1, :cond_b

    .line 29
    iget v1, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    const/4 v6, -0x1

    if-ne v1, v6, :cond_b

    const/4 v1, 0x1

    const/16 v18, 0x1

    goto :goto_7

    :cond_b
    const/4 v1, 0x0

    .line 30
    :goto_7
    iget v6, v7, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    iget v12, v7, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v6, v12

    .line 31
    invoke-virtual/range {v21 .. v21}, Landroid/view/View;->getMeasuredWidth()I

    move-result v12

    add-int/2addr v12, v6

    .line 32
    invoke-static {v10, v12}, Ljava/lang/Math;->max(II)I

    move-result v10

    .line 33
    invoke-virtual/range {v21 .. v21}, Landroid/view/View;->getMeasuredState()I

    move-result v13

    .line 34
    invoke-static {v8, v13}, Landroid/view/View;->combineMeasuredStates(II)I

    move-result v8

    if-eqz v17, :cond_c

    .line 35
    iget v13, v7, Landroid/widget/LinearLayout$LayoutParams;->width:I

    move/from16 v21, v1

    const/4 v1, -0x1

    if-ne v13, v1, :cond_d

    const/16 v17, 0x1

    goto :goto_8

    :cond_c
    move/from16 v21, v1

    :cond_d
    const/16 v17, 0x0

    .line 36
    :goto_8
    iget v1, v7, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v1, v1, v19

    if-lez v1, :cond_f

    if-eqz v21, :cond_e

    goto :goto_9

    :cond_e
    move v6, v12

    .line 37
    :goto_9
    invoke-static {v14, v6}, Ljava/lang/Math;->max(II)I

    move-result v1

    move v14, v1

    goto :goto_b

    :cond_f
    if-eqz v21, :cond_10

    goto :goto_a

    :cond_10
    move v6, v12

    .line 38
    :goto_a
    invoke-static {v15, v6}, Ljava/lang/Math;->max(II)I

    move-result v15

    :goto_b
    move v6, v8

    move/from16 v1, v20

    :goto_c
    add-int/lit8 v2, v2, 0x1

    move v5, v10

    move v3, v14

    move/from16 v12, v22

    move/from16 v10, v23

    move/from16 v8, v24

    const/4 v7, 0x0

    goto/16 :goto_0

    :cond_11
    move/from16 v20, v1

    move v14, v3

    move/from16 v24, v8

    move/from16 v23, v10

    move/from16 v22, v12

    move/from16 v3, p1

    move v12, v4

    move v10, v5

    move v8, v6

    move/from16 v5, p2

    .line 39
    iget v1, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    if-lez v1, :cond_12

    move/from16 v1, v24

    invoke-virtual {v0, v1}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    move-result v2

    if-eqz v2, :cond_13

    .line 40
    iget v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iget v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    add-int/2addr v2, v4

    iput v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_d

    :cond_12
    move/from16 v1, v24

    :cond_13
    :goto_d
    move/from16 v2, v23

    if-eqz v22, :cond_17

    const/high16 v4, -0x80000000

    if-eq v2, v4, :cond_14

    if-nez v2, :cond_17

    :cond_14
    const/4 v4, 0x0

    .line 41
    iput v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    const/4 v4, 0x0

    :goto_e
    if-ge v4, v1, :cond_17

    .line 42
    invoke-virtual {v0, v4}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v6

    if-nez v6, :cond_15

    .line 43
    iget v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    iput v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    goto :goto_f

    .line 44
    :cond_15
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    move-result v11

    if-ne v11, v7, :cond_16

    goto :goto_f

    .line 45
    :cond_16
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v6

    check-cast v6, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 46
    iget v11, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    add-int v13, v11, v12

    .line 47
    iget v7, v6, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    add-int/2addr v13, v7

    iget v6, v6, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int/2addr v13, v6

    invoke-static {v11, v13}, Ljava/lang/Math;->max(II)I

    move-result v6

    iput v6, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    :goto_f
    add-int/lit8 v4, v4, 0x1

    const/16 v7, 0x8

    goto :goto_e

    .line 48
    :cond_17
    iget v4, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v6

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v7

    add-int/2addr v7, v6

    add-int/2addr v7, v4

    iput v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    move-result v4

    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    const/4 v6, 0x0

    .line 50
    invoke-static {v4, v5, v6}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v4

    const v6, 0xffffff

    and-int/2addr v6, v4

    .line 51
    iget v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    sub-int/2addr v6, v7

    if-nez v16, :cond_1b

    if-eqz v6, :cond_18

    cmpl-float v7, v20, v19

    if-lez v7, :cond_18

    goto :goto_12

    .line 52
    :cond_18
    invoke-static {v15, v14}, Ljava/lang/Math;->max(II)I

    move-result v6

    if-eqz v22, :cond_27

    const/high16 v7, 0x40000000    # 2.0f

    if-eq v2, v7, :cond_27

    const/4 v7, 0x0

    :goto_10
    if-ge v7, v1, :cond_27

    .line 53
    invoke-virtual {v0, v7}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_1a

    .line 54
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    move-result v11

    const/16 v13, 0x8

    if-ne v11, v13, :cond_19

    goto :goto_11

    .line 55
    :cond_19
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v11

    check-cast v11, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 56
    iget v11, v11, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v11, v11, v19

    if-lez v11, :cond_1a

    .line 57
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    move-result v11

    const/high16 v13, 0x40000000    # 2.0f

    invoke-static {v11, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v11

    .line 58
    invoke-static {v12, v13}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v14

    .line 59
    invoke-virtual {v2, v11, v14}, Landroid/view/View;->measure(II)V

    :cond_1a
    :goto_11
    add-int/lit8 v7, v7, 0x1

    goto :goto_10

    .line 60
    :cond_1b
    :goto_12
    iget v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->g:F

    cmpl-float v11, v7, v19

    if-lez v11, :cond_1c

    :goto_13
    const/4 v11, 0x0

    goto :goto_14

    :cond_1c
    move/from16 v7, v20

    goto :goto_13

    .line 61
    :goto_14
    iput v11, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move v12, v7

    move v7, v6

    move v6, v11

    :goto_15
    if-ge v6, v1, :cond_26

    .line 62
    invoke-virtual {v0, v6}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    move-result-object v13

    .line 63
    invoke-virtual {v13}, Landroid/view/View;->getVisibility()I

    move-result v14

    const/16 v11, 0x8

    if-ne v14, v11, :cond_1d

    move/from16 v23, v2

    move/from16 v16, v6

    goto/16 :goto_1d

    .line 64
    :cond_1d
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v14

    check-cast v14, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 65
    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->weight:F

    cmpl-float v16, v11, v19

    if-lez v16, :cond_22

    move/from16 v16, v6

    int-to-float v6, v7

    mul-float/2addr v6, v11

    div-float/2addr v6, v12

    float-to-int v6, v6

    sub-float/2addr v12, v11

    sub-int/2addr v7, v6

    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v11

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v20

    add-int v20, v20, v11

    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    add-int v20, v20, v11

    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int v11, v20, v11

    move/from16 v20, v6

    iget v6, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    .line 67
    invoke-static {v3, v11, v6}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    move-result v6

    .line 68
    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->height:I

    if-nez v11, :cond_20

    const/high16 v11, 0x40000000    # 2.0f

    if-eq v2, v11, :cond_1e

    :goto_16
    move/from16 v23, v2

    goto :goto_18

    :cond_1e
    move/from16 v23, v2

    if-lez v20, :cond_1f

    move/from16 v2, v20

    goto :goto_17

    :cond_1f
    const/4 v2, 0x0

    .line 69
    :goto_17
    invoke-static {v2, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    .line 70
    invoke-virtual {v13, v6, v2}, Landroid/view/View;->measure(II)V

    goto :goto_19

    :cond_20
    const/high16 v11, 0x40000000    # 2.0f

    goto :goto_16

    .line 71
    :goto_18
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    move-result v2

    add-int v2, v2, v20

    if-gez v2, :cond_21

    const/4 v2, 0x0

    .line 72
    :cond_21
    invoke-static {v2, v11}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    .line 73
    invoke-virtual {v13, v6, v2}, Landroid/view/View;->measure(II)V

    .line 74
    :goto_19
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredState()I

    move-result v2

    and-int/lit16 v2, v2, -0x100

    .line 75
    invoke-static {v8, v2}, Landroid/view/View;->combineMeasuredStates(II)I

    move-result v8

    goto :goto_1a

    :cond_22
    move/from16 v23, v2

    move/from16 v16, v6

    .line 76
    :goto_1a
    iget v2, v14, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    iget v6, v14, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    add-int/2addr v2, v6

    .line 77
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredWidth()I

    move-result v6

    add-int/2addr v6, v2

    .line 78
    invoke-static {v10, v6}, Ljava/lang/Math;->max(II)I

    move-result v10

    const/high16 v11, 0x40000000    # 2.0f

    if-eq v9, v11, :cond_23

    .line 79
    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    move/from16 v20, v2

    const/4 v2, -0x1

    if-ne v11, v2, :cond_24

    move/from16 v6, v20

    goto :goto_1b

    :cond_23
    const/4 v2, -0x1

    .line 80
    :cond_24
    :goto_1b
    invoke-static {v15, v6}, Ljava/lang/Math;->max(II)I

    move-result v6

    if-eqz v17, :cond_25

    .line 81
    iget v11, v14, Landroid/widget/LinearLayout$LayoutParams;->width:I

    if-ne v11, v2, :cond_25

    const/4 v11, 0x1

    goto :goto_1c

    :cond_25
    const/4 v11, 0x0

    .line 82
    :goto_1c
    iget v15, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 83
    invoke-virtual {v13}, Landroid/view/View;->getMeasuredHeight()I

    move-result v13

    add-int/2addr v13, v15

    iget v2, v14, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    add-int/2addr v13, v2

    iget v2, v14, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    add-int/2addr v13, v2

    invoke-static {v15, v13}, Ljava/lang/Math;->max(II)I

    move-result v2

    iput v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move v15, v6

    move/from16 v17, v11

    :goto_1d
    add-int/lit8 v6, v16, 0x1

    move/from16 v2, v23

    const/4 v11, 0x0

    goto/16 :goto_15

    .line 84
    :cond_26
    iget v2, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    move-result v6

    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    move-result v7

    add-int/2addr v7, v6

    add-int/2addr v7, v2

    iput v7, v0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    move v6, v15

    :cond_27
    if-nez v17, :cond_28

    const/high16 v11, 0x40000000    # 2.0f

    if-eq v9, v11, :cond_28

    move v10, v6

    .line 85
    :cond_28
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    move-result v6

    add-int/2addr v6, v2

    add-int/2addr v6, v10

    .line 86
    invoke-virtual {v0}, Landroid/view/View;->getSuggestedMinimumWidth()I

    move-result v2

    invoke-static {v6, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 87
    invoke-static {v2, v3, v8}, Landroid/view/View;->resolveSizeAndState(III)I

    move-result v2

    invoke-virtual {v0, v2, v4}, Landroid/view/View;->setMeasuredDimension(II)V

    if-eqz v18, :cond_29

    .line 88
    invoke-direct {v0, v1, v5}, Landroidx/appcompat/widget/LinearLayoutCompat;->s(II)V

    :cond_29
    return-void
.end method

.method public T(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->a:Z

    .line 3
    return-void
.end method

.method public U(I)V
    .locals 2

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    const-string v1, "base aligned child index out of range (0, "

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    const-string v1, ")"

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    throw p1
.end method

.method public W(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_1

    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 14
    move-result v1

    .line 15
    iput v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 17
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 20
    move-result v1

    .line 21
    iput v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iput v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 26
    iput v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    .line 28
    :goto_0
    if-nez p1, :cond_2

    .line 30
    const/4 v0, 0x1

    .line 31
    :cond_2
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 37
    return-void
.end method

.method public X(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 3
    return-void
.end method

.method public Y(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/a0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 3
    if-eq v0, p1, :cond_2

    .line 5
    const v0, 0x800007

    .line 8
    and-int/2addr v0, p1

    .line 9
    if-nez v0, :cond_0

    .line 11
    const v0, 0x800003

    .line 14
    or-int/2addr p1, v0

    .line 15
    :cond_0
    and-int/lit8 v0, p1, 0x70

    .line 17
    if-nez v0, :cond_1

    .line 19
    or-int/lit8 p1, p1, 0x30

    .line 21
    :cond_1
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 26
    :cond_2
    return-void
.end method

.method public Z(I)V
    .locals 2

    .prologue
    .line 1
    const v0, 0x800007

    .line 4
    and-int/2addr p1, v0

    .line 5
    iget v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 7
    and-int/2addr v0, v1

    .line 8
    if-eq v0, p1, :cond_0

    .line 10
    const v0, -0x800008

    .line 13
    and-int/2addr v0, v1

    .line 14
    or-int/2addr p1, v0

    .line 15
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 20
    :cond_0
    return-void
.end method

.method public a0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->h:Z

    .line 3
    return-void
.end method

.method public b0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 10
    :cond_0
    return-void
.end method

.method public c0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 8
    :cond_0
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->n:I

    .line 10
    return-void
.end method

.method protected checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 3
    return p1
.end method

.method public d0(I)V
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p1, p1, 0x70

    .line 3
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 5
    and-int/lit8 v1, v0, 0x70

    .line 7
    if-eq v1, p1, :cond_0

    .line 9
    and-int/lit8 v0, v0, -0x71

    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 17
    :cond_0
    return-void
.end method

.method public e0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 5
    move-result p1

    .line 6
    iput p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->g:F

    .line 8
    return-void
.end method

.method protected bridge synthetic generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/LinearLayoutCompat;->t()Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->v(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->w(Landroid/view/ViewGroup$LayoutParams;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    move-result-object p1

    return-object p1
.end method

.method public getBaseline()I
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 3
    if-gez v0, :cond_0

    .line 5
    invoke-super {p0}, Landroid/view/View;->getBaseline()I

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    move-result v0

    .line 14
    iget v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 16
    if-le v0, v1, :cond_6

    .line 18
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getBaseline()I

    .line 25
    move-result v1

    .line 26
    const/4 v2, -0x1

    .line 27
    if-ne v1, v2, :cond_2

    .line 29
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 31
    if-nez v0, :cond_1

    .line 33
    return v2

    .line 34
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 36
    const-string v1, "mBaselineAlignedChildIndex of LinearLayout points to a View that doesn\'t know how to get its baseline."

    .line 38
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v0

    .line 42
    :cond_2
    iget v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->c:I

    .line 44
    iget v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 46
    const/4 v4, 0x1

    .line 47
    if-ne v3, v4, :cond_5

    .line 49
    iget v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->e:I

    .line 51
    and-int/lit8 v3, v3, 0x70

    .line 53
    const/16 v4, 0x30

    .line 55
    if-eq v3, v4, :cond_5

    .line 57
    const/16 v4, 0x10

    .line 59
    if-eq v3, v4, :cond_4

    .line 61
    const/16 v4, 0x50

    .line 63
    if-eq v3, v4, :cond_3

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 69
    move-result v2

    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 73
    move-result v3

    .line 74
    sub-int/2addr v2, v3

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 78
    move-result v3

    .line 79
    sub-int/2addr v2, v3

    .line 80
    iget v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 82
    sub-int/2addr v2, v3

    .line 83
    goto :goto_0

    .line 84
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 87
    move-result v3

    .line 88
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 91
    move-result v4

    .line 92
    sub-int/2addr v3, v4

    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 96
    move-result v4

    .line 97
    sub-int/2addr v3, v4

    .line 98
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 101
    move-result v4

    .line 102
    sub-int/2addr v3, v4

    .line 103
    iget v4, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->f:I

    .line 105
    const/4 v5, 0x2

    .line 106
    invoke-static {v3, v4, v5, v2}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 109
    move-result v2

    .line 110
    :cond_5
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 116
    iget v0, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 118
    add-int/2addr v2, v0

    .line 119
    add-int/2addr v2, v1

    .line 120
    return v2

    .line 121
    :cond_6
    new-instance v0, Ljava/lang/RuntimeException;

    .line 123
    const-string v1, "mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds."

    .line 125
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 128
    throw v0
.end method

.method j(Landroid/graphics/Canvas;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/LinearLayoutCompat;->I()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Landroidx/appcompat/widget/k2;->b(Landroid/view/View;)Z

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_2

    .line 12
    invoke-virtual {p0, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_1

    .line 18
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x8

    .line 24
    if-eq v4, v5, :cond_1

    .line 26
    invoke-virtual {p0, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 32
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 35
    move-result-object v4

    .line 36
    check-cast v4, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 38
    if-eqz v1, :cond_0

    .line 40
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 43
    move-result v3

    .line 44
    iget v4, v4, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 46
    add-int/2addr v3, v4

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 51
    move-result v3

    .line 52
    iget v4, v4, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 54
    sub-int/2addr v3, v4

    .line 55
    iget v4, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 57
    sub-int/2addr v3, v4

    .line 58
    :goto_1
    invoke-virtual {p0, p1, v3}, Landroidx/appcompat/widget/LinearLayoutCompat;->o(Landroid/graphics/Canvas;I)V

    .line 61
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_6

    .line 70
    add-int/lit8 v0, v0, -0x1

    .line 72
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 75
    move-result-object v0

    .line 76
    if-nez v0, :cond_4

    .line 78
    if-eqz v1, :cond_3

    .line 80
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 83
    move-result v0

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 88
    move-result v0

    .line 89
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 92
    move-result v1

    .line 93
    sub-int/2addr v0, v1

    .line 94
    iget v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 96
    :goto_2
    sub-int/2addr v0, v1

    .line 97
    goto :goto_3

    .line 98
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 104
    if-eqz v1, :cond_5

    .line 106
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 109
    move-result v0

    .line 110
    iget v1, v2, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 112
    sub-int/2addr v0, v1

    .line 113
    iget v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 119
    move-result v0

    .line 120
    iget v1, v2, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 122
    add-int/2addr v0, v1

    .line 123
    :goto_3
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->o(Landroid/graphics/Canvas;I)V

    .line 126
    :cond_6
    return-void
.end method

.method k(Landroid/graphics/Canvas;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/widget/LinearLayoutCompat;->I()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    invoke-virtual {p0, v1}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 17
    move-result v3

    .line 18
    const/16 v4, 0x8

    .line 20
    if-eq v3, v4, :cond_0

    .line 22
    invoke-virtual {p0, v1}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 28
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 34
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 37
    move-result v2

    .line 38
    iget v3, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 40
    sub-int/2addr v2, v3

    .line 41
    iget v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    .line 43
    sub-int/2addr v2, v3

    .line 44
    invoke-virtual {p0, p1, v2}, Landroidx/appcompat/widget/LinearLayoutCompat;->m(Landroid/graphics/Canvas;I)V

    .line 47
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->K(I)Z

    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 56
    add-int/lit8 v0, v0, -0x1

    .line 58
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->H(I)Landroid/view/View;

    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_2

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 67
    move-result v0

    .line 68
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 71
    move-result v1

    .line 72
    sub-int/2addr v0, v1

    .line 73
    iget v1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    .line 75
    sub-int/2addr v0, v1

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 83
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 86
    move-result v0

    .line 87
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 89
    add-int/2addr v0, v1

    .line 90
    :goto_1
    invoke-virtual {p0, p1, v0}, Landroidx/appcompat/widget/LinearLayoutCompat;->m(Landroid/graphics/Canvas;I)V

    .line 93
    :cond_3
    return-void
.end method

.method m(Landroid/graphics/Canvas;I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    move-result v1

    .line 7
    iget v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 9
    add-int/2addr v1, v2

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 13
    move-result v2

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 17
    move-result v3

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iget v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 21
    sub-int/2addr v2, v3

    .line 22
    iget v3, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->m:I

    .line 24
    add-int/2addr v3, p2

    .line 25
    invoke-virtual {v0, v1, p2, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 28
    iget-object p2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 30
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 33
    return-void
.end method

.method o(Landroid/graphics/Canvas;I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    move-result v1

    .line 7
    iget v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 9
    add-int/2addr v1, v2

    .line 10
    iget v2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->l:I

    .line 12
    add-int/2addr v2, p2

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 20
    move-result v4

    .line 21
    sub-int/2addr v3, v4

    .line 22
    iget v4, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->o:I

    .line 24
    sub-int/2addr v3, v4

    .line 25
    invoke-virtual {v0, p2, v1, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 28
    iget-object p2, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 30
    invoke-virtual {p2, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 33
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 2
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 8
    const/4 v1, 0x1

    .line 9
    if-ne v0, v1, :cond_1

    .line 11
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->k(Landroid/graphics/Canvas;)V

    .line 14
    return-void

    .line 15
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/LinearLayoutCompat;->j(Landroid/graphics/Canvas;)V

    .line 18
    return-void
.end method

.method public onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 4
    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 9
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 4
    const-string v0, "androidx.appcompat.widget.LinearLayoutCompat"

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 9
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 1

    .prologue
    .line 1
    iget p1, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    invoke-virtual {p0, p2, p3, p4, p5}, Landroidx/appcompat/widget/LinearLayoutCompat;->O(IIII)V

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0, p2, p3, p4, p5}, Landroidx/appcompat/widget/LinearLayoutCompat;->N(IIII)V

    .line 13
    return-void
.end method

.method protected onMeasure(II)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/widget/LinearLayoutCompat;->S(II)V

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/widget/LinearLayoutCompat;->Q(II)V

    .line 13
    return-void
.end method

.method public shouldDelayChildPressedState()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected t()Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->d:I

    .line 3
    const/4 v1, -0x2

    .line 4
    if-nez v0, :cond_0

    .line 6
    new-instance v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 8
    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_1

    .line 15
    new-instance v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 17
    const/4 v2, -0x1

    .line 18
    invoke-direct {v0, v2, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 21
    return-object v0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public v(Landroid/util/AttributeSet;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    return-object v0
.end method

.method protected w(Landroid/view/ViewGroup$LayoutParams;)Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 7
    check-cast p1, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 9
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    new-instance v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 19
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 21
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V

    .line 24
    return-object v0

    .line 25
    :cond_1
    new-instance v0, Landroidx/appcompat/widget/LinearLayoutCompat$LayoutParams;

    .line 27
    invoke-direct {v0, p1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    .line 30
    return-object v0
.end method

.method public x()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->b:I

    .line 3
    return v0
.end method

.method y(Landroid/view/View;I)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public z()Landroid/graphics/drawable/Drawable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/LinearLayoutCompat;->k:Landroid/graphics/drawable/Drawable;

    .line 3
    return-object v0
.end method
