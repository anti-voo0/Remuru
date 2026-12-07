.class Landroidx/recyclerview/widget/j$a;
.super Ljava/lang/Object;
.source "DefaultItemAnimator.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/j;->runPendingAnimations()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/util/ArrayList;

.field final synthetic b:Landroidx/recyclerview/widget/j;


# direct methods
.method constructor <init>(Landroidx/recyclerview/widget/j;Ljava/util/ArrayList;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/j$a;->b:Landroidx/recyclerview/widget/j;

    .line 3
    iput-object p2, p0, Landroidx/recyclerview/widget/j$a;->a:Ljava/util/ArrayList;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/j$a;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    check-cast v3, Landroidx/recyclerview/widget/j$j;

    .line 18
    iget-object v4, p0, Landroidx/recyclerview/widget/j$a;->b:Landroidx/recyclerview/widget/j;

    .line 20
    iget-object v5, v3, Landroidx/recyclerview/widget/j$j;->a:Landroidx/recyclerview/widget/RecyclerView$e0;

    .line 22
    iget v6, v3, Landroidx/recyclerview/widget/j$j;->b:I

    .line 24
    iget v7, v3, Landroidx/recyclerview/widget/j$j;->c:I

    .line 26
    iget v8, v3, Landroidx/recyclerview/widget/j$j;->d:I

    .line 28
    iget v9, v3, Landroidx/recyclerview/widget/j$j;->e:I

    .line 30
    invoke-virtual/range {v4 .. v9}, Landroidx/recyclerview/widget/j;->animateMoveImpl(Landroidx/recyclerview/widget/RecyclerView$e0;IIII)V

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/j$a;->a:Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 39
    iget-object v0, p0, Landroidx/recyclerview/widget/j$a;->b:Landroidx/recyclerview/widget/j;

    .line 41
    iget-object v0, v0, Landroidx/recyclerview/widget/j;->mMovesList:Ljava/util/ArrayList;

    .line 43
    iget-object v1, p0, Landroidx/recyclerview/widget/j$a;->a:Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 48
    return-void
.end method
