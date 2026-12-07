.class public Lcom/google/android/material/listitem/d;
.super Landroidx/recyclerview/widget/RecyclerView$e0;
.source "ListItemViewHolder.java"


# instance fields
.field private final a:Lcom/google/android/material/listitem/ListItemLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$e0;-><init>(Landroid/view/View;)V

    .line 4
    invoke-direct {p0}, Lcom/google/android/material/listitem/d;->d()Lcom/google/android/material/listitem/ListItemLayout;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/google/android/material/listitem/d;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 10
    return-void
.end method

.method private d()Lcom/google/android/material/listitem/ListItemLayout;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 3
    instance-of v1, v0, Lcom/google/android/material/listitem/ListItemLayout;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Lcom/google/android/material/listitem/ListItemLayout;

    .line 9
    return-object v0

    .line 10
    :cond_0
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 12
    if-eqz v1, :cond_2

    .line 14
    check-cast v0, Landroid/view/ViewGroup;

    .line 16
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_2

    .line 23
    iget-object v2, p0, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 25
    check-cast v2, Landroid/view/ViewGroup;

    .line 27
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    move-result-object v2

    .line 31
    instance-of v3, v2, Lcom/google/android/material/listitem/ListItemLayout;

    .line 33
    if-eqz v3, :cond_1

    .line 35
    check-cast v2, Lcom/google/android/material/listitem/ListItemLayout;

    .line 37
    return-object v2

    .line 38
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 43
    const-string v1, "Didn\'t find ListItemLayout in root itemView or among itemView\'s children."

    .line 45
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    throw v0
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$e0;->getBindingAdapterPosition()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$e0;->getBindingAdapter()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/google/android/material/listitem/d;->c(II)V

    .line 16
    return-void
.end method

.method public b(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/listitem/d;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/listitem/ListItemLayout;->Q(I)V

    .line 6
    return-void
.end method

.method public c(II)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 4
    if-nez p2, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/listitem/d;->a:Lcom/google/android/material/listitem/ListItemLayout;

    .line 9
    invoke-virtual {v0, p1, p2}, Lcom/google/android/material/listitem/ListItemLayout;->R(II)V

    .line 12
    :cond_1
    :goto_0
    return-void
.end method
