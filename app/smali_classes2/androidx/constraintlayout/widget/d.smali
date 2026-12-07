.class public Landroidx/constraintlayout/widget/d;
.super Ljava/lang/Object;
.source "ConstraintProperties.java"


# static fields
.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x3

.field public static final f:I = 0x4

.field public static final g:I = 0x5

.field public static final h:I = 0x6

.field public static final i:I = 0x7

.field public static final j:I = -0x1

.field public static final k:I = 0x0

.field public static final l:I = 0x0

.field public static final m:I = -0x2

.field public static final n:I = 0x1

.field public static final o:I


# instance fields
.field a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

.field b:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 14
    iput-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 16
    iput-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 21
    const-string v0, "Only children of ConstraintLayout.LayoutParams supported"

    .line 23
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1
.end method

.method private K(I)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 4
    const-string p1, "undefined"

    .line 6
    return-object p1

    .line 7
    :pswitch_0
    const-string p1, "end"

    .line 9
    return-object p1

    .line 10
    :pswitch_1
    const-string p1, "start"

    .line 12
    return-object p1

    .line 13
    :pswitch_2
    const-string p1, "baseline"

    .line 15
    return-object p1

    .line 16
    :pswitch_3
    const-string p1, "bottom"

    .line 18
    return-object p1

    .line 19
    :pswitch_4
    const-string p1, "top"

    .line 21
    return-object p1

    .line 22
    :pswitch_5
    const-string p1, "right"

    .line 24
    return-object p1

    .line 25
    :pswitch_6
    const-string p1, "left"

    .line 27
    return-object p1

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public A(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->L:F

    .line 5
    return-object p0
.end method

.method public B(II)Landroidx/constraintlayout/widget/d;
    .locals 0

    .prologue
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 6
    const-string p2, "unknown constraint"

    .line 8
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    throw p1

    .line 12
    :pswitch_0
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 14
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 17
    return-object p0

    .line 18
    :pswitch_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 20
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 23
    return-object p0

    .line 24
    :pswitch_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    const-string p2, "baseline does not support margins"

    .line 28
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p1

    .line 32
    :pswitch_3
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 34
    iput p2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 36
    return-object p0

    .line 37
    :pswitch_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 39
    iput p2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 41
    return-object p0

    .line 42
    :pswitch_5
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 44
    iput p2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 46
    return-object p0

    .line 47
    :pswitch_6
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 49
    iput p2, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 51
    return-object p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public C(I)Landroidx/constraintlayout/widget/d;
    .locals 2

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    const/4 v1, -0x1

    .line 4
    packed-switch p1, :pswitch_data_0

    .line 7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    const-string v0, "unknown constraint"

    .line 11
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    throw p1

    .line 15
    :pswitch_0
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 17
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->u:I

    .line 19
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->v:I

    .line 21
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 24
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 26
    iput v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->B:I

    .line 28
    return-object p0

    .line 29
    :pswitch_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 31
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->s:I

    .line 33
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->t:I

    .line 35
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 38
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 40
    iput v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->A:I

    .line 42
    return-object p0

    .line 43
    :pswitch_2
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 45
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    .line 47
    return-object p0

    .line 48
    :pswitch_3
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 50
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 52
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 54
    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 56
    iput v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->z:I

    .line 58
    return-object p0

    .line 59
    :pswitch_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 61
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 63
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 65
    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 67
    iput v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->x:I

    .line 69
    return-object p0

    .line 70
    :pswitch_5
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 72
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 74
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g:I

    .line 76
    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 78
    iput v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->y:I

    .line 80
    return-object p0

    .line 81
    :pswitch_6
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 83
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->f:I

    .line 85
    iput v1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 87
    iput v1, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 89
    iput v0, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->w:I

    .line 91
    return-object p0

    .line 4
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public D()Landroidx/constraintlayout/widget/d;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->f:I

    .line 5
    iget v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g:I

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, -0x1

    .line 9
    if-ne v1, v4, :cond_6

    .line 11
    if-eq v2, v4, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v2, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->s:I

    .line 16
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->u:I

    .line 18
    const/4 v5, 0x6

    .line 19
    const/4 v6, 0x7

    .line 20
    if-ne v2, v4, :cond_1

    .line 22
    if-eq v0, v4, :cond_5

    .line 24
    :cond_1
    iget-object v7, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 26
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 29
    move-result-object v7

    .line 30
    check-cast v7, Landroid/view/ViewGroup;

    .line 32
    invoke-virtual {v7, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    move-result-object v7

    .line 36
    new-instance v8, Landroidx/constraintlayout/widget/d;

    .line 38
    invoke-direct {v8, v7}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 41
    iget-object v7, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 43
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 46
    move-result-object v7

    .line 47
    check-cast v7, Landroid/view/ViewGroup;

    .line 49
    invoke-virtual {v7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    move-result-object v7

    .line 53
    new-instance v9, Landroidx/constraintlayout/widget/d;

    .line 55
    invoke-direct {v9, v7}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 58
    iget-object v7, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 60
    if-eq v2, v4, :cond_2

    .line 62
    if-eq v0, v4, :cond_2

    .line 64
    invoke-virtual {v8, v6, v0, v5, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 67
    invoke-virtual {v9, v5, v1, v6, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    if-ne v1, v4, :cond_3

    .line 73
    if-eq v0, v4, :cond_5

    .line 75
    :cond_3
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 77
    if-eq v0, v4, :cond_4

    .line 79
    invoke-virtual {v8, v6, v0, v6, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 82
    goto :goto_0

    .line 83
    :cond_4
    iget v0, v7, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 85
    if-eq v0, v4, :cond_5

    .line 87
    invoke-virtual {v9, v5, v0, v5, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 90
    :cond_5
    :goto_0
    invoke-virtual {p0, v5}, Landroidx/constraintlayout/widget/d;->C(I)Landroidx/constraintlayout/widget/d;

    .line 93
    invoke-virtual {p0, v6}, Landroidx/constraintlayout/widget/d;->C(I)Landroidx/constraintlayout/widget/d;

    .line 96
    return-object p0

    .line 97
    :cond_6
    :goto_1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 99
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Landroid/view/ViewGroup;

    .line 105
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    move-result-object v0

    .line 109
    new-instance v5, Landroidx/constraintlayout/widget/d;

    .line 111
    invoke-direct {v5, v0}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 114
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 116
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Landroid/view/ViewGroup;

    .line 122
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 125
    move-result-object v0

    .line 126
    new-instance v6, Landroidx/constraintlayout/widget/d;

    .line 128
    invoke-direct {v6, v0}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 131
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 133
    const/4 v7, 0x1

    .line 134
    const/4 v8, 0x2

    .line 135
    if-eq v1, v4, :cond_7

    .line 137
    if-eq v2, v4, :cond_7

    .line 139
    invoke-virtual {v5, v8, v2, v7, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 142
    invoke-virtual {v6, v7, v1, v8, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 145
    goto :goto_2

    .line 146
    :cond_7
    if-ne v1, v4, :cond_8

    .line 148
    if-eq v2, v4, :cond_a

    .line 150
    :cond_8
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 152
    if-eq v1, v4, :cond_9

    .line 154
    invoke-virtual {v5, v8, v1, v8, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 157
    goto :goto_2

    .line 158
    :cond_9
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 160
    if-eq v0, v4, :cond_a

    .line 162
    invoke-virtual {v6, v7, v0, v7, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 165
    :cond_a
    :goto_2
    invoke-virtual {p0, v7}, Landroidx/constraintlayout/widget/d;->C(I)Landroidx/constraintlayout/widget/d;

    .line 168
    invoke-virtual {p0, v8}, Landroidx/constraintlayout/widget/d;->C(I)Landroidx/constraintlayout/widget/d;

    .line 171
    return-object p0
.end method

.method public E()Landroidx/constraintlayout/widget/d;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 5
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x4

    .line 9
    const/4 v4, -0x1

    .line 10
    if-ne v1, v4, :cond_0

    .line 12
    if-eq v0, v4, :cond_4

    .line 14
    :cond_0
    iget-object v5, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 16
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 19
    move-result-object v5

    .line 20
    check-cast v5, Landroid/view/ViewGroup;

    .line 22
    invoke-virtual {v5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    move-result-object v5

    .line 26
    new-instance v6, Landroidx/constraintlayout/widget/d;

    .line 28
    invoke-direct {v6, v5}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 31
    iget-object v5, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 33
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Landroid/view/ViewGroup;

    .line 39
    invoke-virtual {v5, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    move-result-object v5

    .line 43
    new-instance v7, Landroidx/constraintlayout/widget/d;

    .line 45
    invoke-direct {v7, v5}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 48
    iget-object v5, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 50
    const/4 v8, 0x0

    .line 51
    if-eq v1, v4, :cond_1

    .line 53
    if-eq v0, v4, :cond_1

    .line 55
    invoke-virtual {v6, v3, v0, v2, v8}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 58
    invoke-virtual {v7, v2, v1, v3, v8}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    if-ne v1, v4, :cond_2

    .line 64
    if-eq v0, v4, :cond_4

    .line 66
    :cond_2
    iget v0, v5, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 68
    if-eq v0, v4, :cond_3

    .line 70
    invoke-virtual {v6, v3, v0, v3, v8}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    iget v0, v5, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 76
    if-eq v0, v4, :cond_4

    .line 78
    invoke-virtual {v7, v2, v0, v2, v8}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 81
    :cond_4
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/widget/d;->C(I)Landroidx/constraintlayout/widget/d;

    .line 84
    invoke-virtual {p0, v3}, Landroidx/constraintlayout/widget/d;->C(I)Landroidx/constraintlayout/widget/d;

    .line 87
    return-object p0
.end method

.method public F(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotation(F)V

    .line 6
    return-object p0
.end method

.method public G(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotationX(F)V

    .line 6
    return-object p0
.end method

.method public H(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setRotationY(F)V

    .line 6
    return-object p0
.end method

.method public I(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleY(F)V

    .line 6
    return-object p0
.end method

.method public J(F)Landroidx/constraintlayout/widget/d;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public L(FF)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setPivotX(F)V

    .line 6
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->setPivotY(F)V

    .line 11
    return-object p0
.end method

.method public M(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setPivotX(F)V

    .line 6
    return-object p0
.end method

.method public N(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setPivotY(F)V

    .line 6
    return-object p0
.end method

.method public O(FF)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 6
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->setTranslationY(F)V

    .line 11
    return-object p0
.end method

.method public P(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 6
    return-object p0
.end method

.method public Q(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 6
    return-object p0
.end method

.method public R(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setTranslationZ(F)V

    .line 6
    return-object p0
.end method

.method public S(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->H:F

    .line 5
    return-object p0
.end method

.method public T(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->O:I

    .line 5
    return-object p0
.end method

.method public U(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->M:F

    .line 5
    return-object p0
.end method

.method public V(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    return-object p0
.end method

.method public a(II)Landroidx/constraintlayout/widget/d;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    const/4 v3, 0x0

    .line 9
    invoke-virtual {p0, v1, p1, v2, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 12
    if-nez p2, :cond_1

    .line 14
    move v2, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v2, v1

    .line 17
    :goto_1
    invoke-virtual {p0, v0, p2, v2, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 20
    if-eqz p1, :cond_2

    .line 22
    iget-object v2, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/view/ViewGroup;

    .line 30
    invoke-virtual {v2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    move-result-object p1

    .line 34
    new-instance v2, Landroidx/constraintlayout/widget/d;

    .line 36
    invoke-direct {v2, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 39
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {v2, v0, p1, v1, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 48
    :cond_2
    if-eqz p2, :cond_3

    .line 50
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroid/view/ViewGroup;

    .line 58
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    move-result-object p1

    .line 62
    new-instance p2, Landroidx/constraintlayout/widget/d;

    .line 64
    invoke-direct {p2, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 67
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 69
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 72
    move-result p1

    .line 73
    invoke-virtual {p2, v1, p1, v0, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 76
    :cond_3
    return-object p0
.end method

.method public b(II)Landroidx/constraintlayout/widget/d;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x7

    .line 2
    const/4 v1, 0x6

    .line 3
    if-nez p1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    const/4 v3, 0x0

    .line 9
    invoke-virtual {p0, v1, p1, v2, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 12
    if-nez p2, :cond_1

    .line 14
    move v2, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v2, v1

    .line 17
    :goto_1
    invoke-virtual {p0, v0, p2, v2, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 20
    if-eqz p1, :cond_2

    .line 22
    iget-object v2, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/view/ViewGroup;

    .line 30
    invoke-virtual {v2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    move-result-object p1

    .line 34
    new-instance v2, Landroidx/constraintlayout/widget/d;

    .line 36
    invoke-direct {v2, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 39
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {v2, v0, p1, v1, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 48
    :cond_2
    if-eqz p2, :cond_3

    .line 50
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroid/view/ViewGroup;

    .line 58
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    move-result-object p1

    .line 62
    new-instance p2, Landroidx/constraintlayout/widget/d;

    .line 64
    invoke-direct {p2, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 67
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 69
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 72
    move-result p1

    .line 73
    invoke-virtual {p2, v1, p1, v0, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 76
    :cond_3
    return-object p0
.end method

.method public c(II)Landroidx/constraintlayout/widget/d;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    if-nez p1, :cond_0

    .line 5
    move v2, v1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v2, v0

    .line 8
    :goto_0
    const/4 v3, 0x0

    .line 9
    invoke-virtual {p0, v1, p1, v2, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 12
    if-nez p2, :cond_1

    .line 14
    move v2, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v2, v1

    .line 17
    :goto_1
    invoke-virtual {p0, v0, p2, v2, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 20
    if-eqz p1, :cond_2

    .line 22
    iget-object v2, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 24
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/view/ViewGroup;

    .line 30
    invoke-virtual {v2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    move-result-object p1

    .line 34
    new-instance v2, Landroidx/constraintlayout/widget/d;

    .line 36
    invoke-direct {v2, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 39
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {v2, v0, p1, v1, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 48
    :cond_2
    if-eqz p2, :cond_3

    .line 50
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Landroid/view/ViewGroup;

    .line 58
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    move-result-object p1

    .line 62
    new-instance p2, Landroidx/constraintlayout/widget/d;

    .line 64
    invoke-direct {p2, p1}, Landroidx/constraintlayout/widget/d;-><init>(Landroid/view/View;)V

    .line 67
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 69
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 72
    move-result p1

    .line 73
    invoke-virtual {p2, v1, p1, v0, v3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 76
    :cond_3
    return-object p0
.end method

.method public d(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 6
    return-object p0
.end method

.method public e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f(IIIIIIF)Landroidx/constraintlayout/widget/d;
    .locals 2

    .prologue
    .line 1
    const-string v0, "margin must be > 0"

    .line 3
    if-ltz p3, :cond_6

    .line 5
    if-ltz p6, :cond_5

    .line 7
    const/4 v0, 0x0

    .line 8
    cmpg-float v0, p7, v0

    .line 10
    if-lez v0, :cond_4

    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 14
    cmpl-float v0, p7, v0

    .line 16
    if-gtz v0, :cond_4

    .line 18
    const/4 v0, 0x2

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq p2, v1, :cond_3

    .line 22
    if-ne p2, v0, :cond_0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 v0, 0x7

    .line 26
    const/4 v1, 0x6

    .line 27
    if-eq p2, v1, :cond_2

    .line 29
    if-ne p2, v0, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x3

    .line 33
    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 36
    const/4 p1, 0x4

    .line 37
    invoke-virtual {p0, p1, p4, p5, p6}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 40
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 42
    iput p7, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->H:F

    .line 44
    return-object p0

    .line 45
    :cond_2
    :goto_0
    invoke-virtual {p0, v1, p1, p2, p3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 48
    invoke-virtual {p0, v0, p4, p5, p6}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 51
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 53
    iput p7, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->G:F

    .line 55
    return-object p0

    .line 56
    :cond_3
    :goto_1
    invoke-virtual {p0, v1, p1, p2, p3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 59
    invoke-virtual {p0, v0, p4, p5, p6}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 62
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 64
    iput p7, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->G:F

    .line 66
    return-object p0

    .line 67
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 69
    const-string p2, "bias must be between 0 and 1 inclusive"

    .line 71
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    throw p1

    .line 75
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 77
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    throw p1

    .line 81
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 83
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    throw p1
.end method

.method public g(I)Landroidx/constraintlayout/widget/d;
    .locals 16

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x2

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/high16 v7, 0x3f000000    # 0.5f

    .line 11
    move-object/from16 v0, p0

    .line 13
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/widget/d;->f(IIIIIIF)Landroidx/constraintlayout/widget/d;

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 v11, 0x0

    .line 18
    const/4 v13, 0x1

    .line 19
    const/4 v10, 0x2

    .line 20
    const/4 v14, 0x0

    .line 21
    const/high16 v15, 0x3f000000    # 0.5f

    .line 23
    move/from16 v12, p1

    .line 25
    move-object/from16 v8, p0

    .line 27
    move/from16 v9, p1

    .line 29
    invoke-virtual/range {v8 .. v15}, Landroidx/constraintlayout/widget/d;->f(IIIIIIF)Landroidx/constraintlayout/widget/d;

    .line 32
    return-object p0
.end method

.method public h(IIIIIIF)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-virtual {p0, p1, p4, p5, p6}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 11
    iput p7, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->G:F

    .line 13
    return-object p0
.end method

.method public i(I)Landroidx/constraintlayout/widget/d;
    .locals 16

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x7

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x6

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/high16 v7, 0x3f000000    # 0.5f

    .line 11
    move-object/from16 v0, p0

    .line 13
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/widget/d;->f(IIIIIIF)Landroidx/constraintlayout/widget/d;

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 v11, 0x0

    .line 18
    const/4 v13, 0x6

    .line 19
    const/4 v10, 0x7

    .line 20
    const/4 v14, 0x0

    .line 21
    const/high16 v15, 0x3f000000    # 0.5f

    .line 23
    move/from16 v12, p1

    .line 25
    move-object/from16 v8, p0

    .line 27
    move/from16 v9, p1

    .line 29
    invoke-virtual/range {v8 .. v15}, Landroidx/constraintlayout/widget/d;->f(IIIIIIF)Landroidx/constraintlayout/widget/d;

    .line 32
    return-object p0
.end method

.method public j(IIIIIIF)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 5
    const/4 p1, 0x7

    .line 6
    invoke-virtual {p0, p1, p4, p5, p6}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 11
    iput p7, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->G:F

    .line 13
    return-object p0
.end method

.method public k(I)Landroidx/constraintlayout/widget/d;
    .locals 16

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x4

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x3

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/high16 v7, 0x3f000000    # 0.5f

    .line 11
    move-object/from16 v0, p0

    .line 13
    invoke-virtual/range {v0 .. v7}, Landroidx/constraintlayout/widget/d;->f(IIIIIIF)Landroidx/constraintlayout/widget/d;

    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 v11, 0x0

    .line 18
    const/4 v13, 0x3

    .line 19
    const/4 v10, 0x4

    .line 20
    const/4 v14, 0x0

    .line 21
    const/high16 v15, 0x3f000000    # 0.5f

    .line 23
    move/from16 v12, p1

    .line 25
    move-object/from16 v8, p0

    .line 27
    move/from16 v9, p1

    .line 29
    invoke-virtual/range {v8 .. v15}, Landroidx/constraintlayout/widget/d;->f(IIIIIIF)Landroidx/constraintlayout/widget/d;

    .line 32
    return-object p0
.end method

.method public l(IIIIIIF)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0, p1, p2, p3}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-virtual {p0, p1, p4, p5, p6}, Landroidx/constraintlayout/widget/d;->m(IIII)Landroidx/constraintlayout/widget/d;

    .line 9
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 11
    iput p7, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->H:F

    .line 13
    return-object p0
.end method

.method public m(IIII)Landroidx/constraintlayout/widget/d;
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x6

    .line 4
    const/4 v3, 0x7

    .line 5
    const/4 v4, 0x4

    .line 6
    const/4 v5, 0x3

    .line 7
    const-string v6, "right to "

    .line 9
    const-string v7, " undefined"

    .line 11
    const/4 v8, -0x1

    .line 12
    packed-switch p1, :pswitch_data_0

    .line 15
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 17
    new-instance p4, Ljava/lang/StringBuilder;

    .line 19
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    const-string p1, " to "

    .line 31
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    const-string p3, " unknown"

    .line 40
    invoke-static {p4, p1, p3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p2

    .line 48
    :pswitch_0
    if-ne p3, v3, :cond_0

    .line 50
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 52
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->v:I

    .line 54
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->u:I

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    if-ne p3, v2, :cond_1

    .line 59
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 61
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->u:I

    .line 63
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->v:I

    .line 65
    :goto_0
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 67
    invoke-virtual {p1, p4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 70
    return-object p0

    .line 71
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 73
    new-instance p2, Ljava/lang/StringBuilder;

    .line 75
    invoke-direct {p2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 81
    move-result-object p3

    .line 82
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    move-result-object p2

    .line 86
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    throw p1

    .line 90
    :pswitch_1
    if-ne p3, v2, :cond_2

    .line 92
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 94
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->t:I

    .line 96
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->s:I

    .line 98
    goto :goto_1

    .line 99
    :cond_2
    if-ne p3, v3, :cond_3

    .line 101
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 103
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->s:I

    .line 105
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->t:I

    .line 107
    :goto_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 109
    invoke-virtual {p1, p4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 112
    return-object p0

    .line 113
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 115
    new-instance p2, Ljava/lang/StringBuilder;

    .line 117
    invoke-direct {p2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 120
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 123
    move-result-object p3

    .line 124
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 127
    move-result-object p2

    .line 128
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    throw p1

    .line 132
    :pswitch_2
    const/4 p1, 0x5

    .line 133
    if-ne p3, p1, :cond_4

    .line 135
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 137
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    .line 139
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 141
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 143
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 145
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 147
    goto :goto_2

    .line 148
    :cond_4
    if-ne p3, v5, :cond_5

    .line 150
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 152
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->n:I

    .line 154
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 156
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 158
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 160
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 162
    goto :goto_2

    .line 163
    :cond_5
    if-ne p3, v4, :cond_6

    .line 165
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 167
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->o:I

    .line 169
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 171
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 173
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 175
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 177
    :goto_2
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 179
    iput p4, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->D:I

    .line 181
    return-object p0

    .line 182
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 184
    new-instance p2, Ljava/lang/StringBuilder;

    .line 186
    invoke-direct {p2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 192
    move-result-object p3

    .line 193
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 196
    move-result-object p2

    .line 197
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 200
    throw p1

    .line 201
    :pswitch_3
    if-ne p3, v4, :cond_7

    .line 203
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 205
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 207
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 209
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    .line 211
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->n:I

    .line 213
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->o:I

    .line 215
    goto :goto_3

    .line 216
    :cond_7
    if-ne p3, v5, :cond_8

    .line 218
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 220
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->k:I

    .line 222
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->l:I

    .line 224
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    .line 226
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->n:I

    .line 228
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->o:I

    .line 230
    :goto_3
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 232
    iput p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 234
    return-object p0

    .line 235
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 237
    new-instance p2, Ljava/lang/StringBuilder;

    .line 239
    invoke-direct {p2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 245
    move-result-object p3

    .line 246
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 249
    move-result-object p2

    .line 250
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 253
    throw p1

    .line 254
    :pswitch_4
    if-ne p3, v5, :cond_9

    .line 256
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 258
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 260
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 262
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    .line 264
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->n:I

    .line 266
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->o:I

    .line 268
    goto :goto_4

    .line 269
    :cond_9
    if-ne p3, v4, :cond_a

    .line 271
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 273
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->j:I

    .line 275
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->i:I

    .line 277
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->m:I

    .line 279
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->n:I

    .line 281
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->o:I

    .line 283
    :goto_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 285
    iput p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 287
    return-object p0

    .line 288
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 290
    new-instance p2, Ljava/lang/StringBuilder;

    .line 292
    invoke-direct {p2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 295
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 298
    move-result-object p3

    .line 299
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 302
    move-result-object p2

    .line 303
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 306
    throw p1

    .line 307
    :pswitch_5
    if-ne p3, v1, :cond_b

    .line 309
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 311
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g:I

    .line 313
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 315
    goto :goto_5

    .line 316
    :cond_b
    if-ne p3, v0, :cond_c

    .line 318
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 320
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->h:I

    .line 322
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->g:I

    .line 324
    :goto_5
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 326
    iput p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 328
    return-object p0

    .line 329
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 331
    new-instance p2, Ljava/lang/StringBuilder;

    .line 333
    invoke-direct {p2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 336
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 339
    move-result-object p3

    .line 340
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 343
    move-result-object p2

    .line 344
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 347
    throw p1

    .line 348
    :pswitch_6
    if-ne p3, v1, :cond_d

    .line 350
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 352
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 354
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->f:I

    .line 356
    goto :goto_6

    .line 357
    :cond_d
    if-ne p3, v0, :cond_e

    .line 359
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 361
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->f:I

    .line 363
    iput v8, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->e:I

    .line 365
    :goto_6
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 367
    iput p4, p1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 369
    return-object p0

    .line 370
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 372
    new-instance p2, Ljava/lang/StringBuilder;

    .line 374
    const-string p4, "Left to "

    .line 376
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 379
    invoke-direct {p0, p3}, Landroidx/constraintlayout/widget/d;->K(I)Ljava/lang/String;

    .line 382
    move-result-object p3

    .line 383
    invoke-static {p2, p3, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    move-result-object p2

    .line 387
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 390
    throw p1

    .line 12
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public n(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->Q:I

    .line 5
    return-object p0
.end method

.method public o(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->P:I

    .line 5
    return-object p0
.end method

.method public p(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 5
    return-object p0
.end method

.method public q(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->U:I

    .line 5
    return-object p0
.end method

.method public r(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->T:I

    .line 5
    return-object p0
.end method

.method public s(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->S:I

    .line 5
    return-object p0
.end method

.method public t(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->R:I

    .line 5
    return-object p0
.end method

.method public u(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 5
    return-object p0
.end method

.method public v(Ljava/lang/String;)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->I:Ljava/lang/String;

    .line 5
    return-object p0
.end method

.method public w(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setElevation(F)V

    .line 6
    return-object p0
.end method

.method public x(II)Landroidx/constraintlayout/widget/d;
    .locals 0

    .prologue
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 6
    const-string p2, "unknown constraint"

    .line 8
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    throw p1

    .line 12
    :pswitch_0
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 14
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->B:I

    .line 16
    return-object p0

    .line 17
    :pswitch_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 19
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->A:I

    .line 21
    return-object p0

    .line 22
    :pswitch_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 24
    const-string p2, "baseline does not support margins"

    .line 26
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :pswitch_3
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 32
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->z:I

    .line 34
    return-object p0

    .line 35
    :pswitch_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 37
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->x:I

    .line 39
    return-object p0

    .line 40
    :pswitch_5
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 42
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->y:I

    .line 44
    return-object p0

    .line 45
    :pswitch_6
    iget-object p1, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 47
    iput p2, p1, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->w:I

    .line 49
    return-object p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public y(F)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->G:F

    .line 5
    return-object p0
.end method

.method public z(I)Landroidx/constraintlayout/widget/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/d;->a:Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;

    .line 3
    iput p1, v0, Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;->N:I

    .line 5
    return-object p0
.end method
