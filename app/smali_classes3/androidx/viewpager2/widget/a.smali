.class final Landroidx/viewpager2/widget/a;
.super Ljava/lang/Object;
.source "AnimateLayoutChangeDetector.java"


# static fields
.field private static final b:Landroid/view/ViewGroup$MarginLayoutParams;


# instance fields
.field private a:Landroidx/recyclerview/widget/LinearLayoutManager;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V

    .line 7
    sput-object v0, Landroidx/viewpager2/widget/a;->b:Landroid/view/ViewGroup$MarginLayoutParams;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 13
    return-void
.end method

.method constructor <init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/LinearLayoutManager;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 6
    return-void
.end method

.method private a()Z
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 10
    goto/16 :goto_8

    .line 12
    :cond_0
    iget-object v2, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->Q2()I

    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    if-nez v2, :cond_1

    .line 21
    move v2, v1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v2, v3

    .line 24
    :goto_0
    const/4 v4, 0x2

    .line 25
    new-array v5, v4, [I

    .line 27
    aput v4, v5, v1

    .line 29
    aput v0, v5, v3

    .line 31
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 33
    invoke-static {v4, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 36
    move-result-object v4

    .line 37
    check-cast v4, [[I

    .line 39
    move v5, v3

    .line 40
    :goto_1
    if-ge v5, v0, :cond_6

    .line 42
    iget-object v6, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 44
    invoke-virtual {v6, v5}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->U(I)Landroid/view/View;

    .line 47
    move-result-object v6

    .line 48
    if-eqz v6, :cond_5

    .line 50
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    move-result-object v7

    .line 54
    instance-of v8, v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 56
    if-eqz v8, :cond_2

    .line 58
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 60
    goto :goto_2

    .line 61
    :cond_2
    sget-object v7, Landroidx/viewpager2/widget/a;->b:Landroid/view/ViewGroup$MarginLayoutParams;

    .line 63
    :goto_2
    aget-object v8, v4, v5

    .line 65
    if-eqz v2, :cond_3

    .line 67
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 70
    move-result v9

    .line 71
    iget v10, v7, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 73
    :goto_3
    sub-int/2addr v9, v10

    .line 74
    goto :goto_4

    .line 75
    :cond_3
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 78
    move-result v9

    .line 79
    iget v10, v7, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 81
    goto :goto_3

    .line 82
    :goto_4
    aput v9, v8, v3

    .line 84
    aget-object v8, v4, v5

    .line 86
    if-eqz v2, :cond_4

    .line 88
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 91
    move-result v6

    .line 92
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 94
    :goto_5
    add-int/2addr v6, v7

    .line 95
    goto :goto_6

    .line 96
    :cond_4
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 99
    move-result v6

    .line 100
    iget v7, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 102
    goto :goto_5

    .line 103
    :goto_6
    aput v6, v8, v1

    .line 105
    add-int/lit8 v5, v5, 0x1

    .line 107
    goto :goto_1

    .line 108
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 110
    const-string v1, "null view contained in the view hierarchy"

    .line 112
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    throw v0

    .line 116
    :cond_6
    new-instance v2, Landroidx/viewpager2/widget/a$a;

    .line 118
    invoke-direct {v2, p0}, Landroidx/viewpager2/widget/a$a;-><init>(Landroidx/viewpager2/widget/a;)V

    .line 121
    invoke-static {v4, v2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 124
    move v2, v1

    .line 125
    :goto_7
    if-ge v2, v0, :cond_8

    .line 127
    add-int/lit8 v5, v2, -0x1

    .line 129
    aget-object v5, v4, v5

    .line 131
    aget v5, v5, v1

    .line 133
    aget-object v6, v4, v2

    .line 135
    aget v6, v6, v3

    .line 137
    if-eq v5, v6, :cond_7

    .line 139
    goto :goto_9

    .line 140
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 142
    goto :goto_7

    .line 143
    :cond_8
    aget-object v2, v4, v3

    .line 145
    aget v5, v2, v1

    .line 147
    aget v2, v2, v3

    .line 149
    sub-int/2addr v5, v2

    .line 150
    if-gtz v2, :cond_a

    .line 152
    sub-int/2addr v0, v1

    .line 153
    aget-object v0, v4, v0

    .line 155
    aget v0, v0, v1

    .line 157
    if-ge v0, v5, :cond_9

    .line 159
    goto :goto_9

    .line 160
    :cond_9
    :goto_8
    return v1

    .line 161
    :cond_a
    :goto_9
    return v3
.end method

.method private b()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    iget-object v3, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 13
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->U(I)Landroid/view/View;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v3}, Landroidx/viewpager2/widget/a;->c(Landroid/view/View;)Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return v1
.end method

.method private static c(Landroid/view/View;)Z
    .locals 5

    .prologue
    .line 1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    check-cast p0, Landroid/view/ViewGroup;

    .line 8
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getLayoutTransition()Landroid/animation/LayoutTransition;

    .line 11
    move-result-object v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {v0}, Landroid/animation/LayoutTransition;->isChangingLayout()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    return v2

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    move-result v0

    .line 26
    move v3, v1

    .line 27
    :goto_0
    if-ge v3, v0, :cond_2

    .line 29
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    move-result-object v4

    .line 33
    invoke-static {v4}, Landroidx/viewpager2/widget/a;->c(Landroid/view/View;)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 39
    return v2

    .line 40
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    return v1
.end method


# virtual methods
.method d()Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/viewpager2/widget/a;->a()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p0, Landroidx/viewpager2/widget/a;->a:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 10
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->V()I

    .line 13
    move-result v0

    .line 14
    if-gt v0, v1, :cond_1

    .line 16
    :cond_0
    invoke-direct {p0}, Landroidx/viewpager2/widget/a;->b()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    return v1

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method
