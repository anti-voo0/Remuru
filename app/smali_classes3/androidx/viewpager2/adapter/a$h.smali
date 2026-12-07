.class Landroidx/viewpager2/adapter/a$h;
.super Ljava/lang/Object;
.source "FragmentStateAdapter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/adapter/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "h"
.end annotation


# instance fields
.field private a:Landroidx/viewpager2/widget/ViewPager2$j;

.field private b:Landroidx/recyclerview/widget/RecyclerView$j;

.field private c:Landroidx/lifecycle/j0;

.field private d:Landroidx/viewpager2/widget/ViewPager2;

.field private e:J

.field final synthetic f:Landroidx/viewpager2/adapter/a;


# direct methods
.method constructor <init>(Landroidx/viewpager2/adapter/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-wide/16 v0, -0x1

    .line 8
    iput-wide v0, p0, Landroidx/viewpager2/adapter/a$h;->e:J

    .line 10
    return-void
.end method

.method private a(Landroidx/recyclerview/widget/RecyclerView;)Landroidx/viewpager2/widget/ViewPager2;
    .locals 3
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Landroidx/viewpager2/widget/ViewPager2;

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    const-string v2, "Expected ViewPager2 instance. Got: "

    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
.end method


# virtual methods
.method b(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/viewpager2/adapter/a$h;->a(Landroidx/recyclerview/widget/RecyclerView;)Landroidx/viewpager2/widget/ViewPager2;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/viewpager2/adapter/a$h;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    new-instance p1, Landroidx/viewpager2/adapter/a$h$a;

    .line 9
    invoke-direct {p1, p0}, Landroidx/viewpager2/adapter/a$h$a;-><init>(Landroidx/viewpager2/adapter/a$h;)V

    .line 12
    iput-object p1, p0, Landroidx/viewpager2/adapter/a$h;->a:Landroidx/viewpager2/widget/ViewPager2$j;

    .line 14
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/viewpager2/widget/ViewPager2;->u(Landroidx/viewpager2/widget/ViewPager2$j;)V

    .line 19
    new-instance p1, Landroidx/viewpager2/adapter/a$h$b;

    .line 21
    invoke-direct {p1, p0}, Landroidx/viewpager2/adapter/a$h$b;-><init>(Landroidx/viewpager2/adapter/a$h;)V

    .line 24
    iput-object p1, p0, Landroidx/viewpager2/adapter/a$h;->b:Landroidx/recyclerview/widget/RecyclerView$j;

    .line 26
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 28
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$h;->registerAdapterDataObserver(Landroidx/recyclerview/widget/RecyclerView$j;)V

    .line 31
    new-instance p1, Landroidx/viewpager2/adapter/a$h$c;

    .line 33
    invoke-direct {p1, p0}, Landroidx/viewpager2/adapter/a$h$c;-><init>(Landroidx/viewpager2/adapter/a$h;)V

    .line 36
    iput-object p1, p0, Landroidx/viewpager2/adapter/a$h;->c:Landroidx/lifecycle/j0;

    .line 38
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 40
    iget-object v0, v0, Landroidx/viewpager2/adapter/a;->mLifecycle:Landroidx/lifecycle/d0;

    .line 42
    invoke-virtual {v0, p1}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 45
    return-void
.end method

.method c(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1
    .param p1    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/viewpager2/adapter/a$h;->a(Landroidx/recyclerview/widget/RecyclerView;)Landroidx/viewpager2/widget/ViewPager2;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->a:Landroidx/viewpager2/widget/ViewPager2$j;

    .line 7
    invoke-virtual {p1, v0}, Landroidx/viewpager2/widget/ViewPager2;->K(Landroidx/viewpager2/widget/ViewPager2$j;)V

    .line 10
    iget-object p1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 12
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->b:Landroidx/recyclerview/widget/RecyclerView$j;

    .line 14
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$h;->unregisterAdapterDataObserver(Landroidx/recyclerview/widget/RecyclerView$j;)V

    .line 17
    iget-object p1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 19
    iget-object p1, p1, Landroidx/viewpager2/adapter/a;->mLifecycle:Landroidx/lifecycle/d0;

    .line 21
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->c:Landroidx/lifecycle/j0;

    .line 23
    invoke-virtual {p1, v0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    iput-object p1, p0, Landroidx/viewpager2/adapter/a$h;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 29
    return-void
.end method

.method d(Z)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 3
    invoke-virtual {v0}, Landroidx/viewpager2/adapter/a;->shouldDelayFragmentTransactions()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto/16 :goto_5

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 13
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->n()I

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    goto/16 :goto_5

    .line 21
    :cond_1
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 23
    iget-object v0, v0, Landroidx/viewpager2/adapter/a;->mFragments:Landroidx/collection/i1;

    .line 25
    invoke-virtual {v0}, Landroidx/collection/i1;->k()Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_b

    .line 31
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 33
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 39
    goto/16 :goto_5

    .line 41
    :cond_2
    iget-object v0, p0, Landroidx/viewpager2/adapter/a$h;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 43
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->h()I

    .line 46
    move-result v0

    .line 47
    iget-object v1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 49
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$h;->getItemCount()I

    .line 52
    move-result v1

    .line 53
    if-lt v0, v1, :cond_3

    .line 55
    goto/16 :goto_5

    .line 57
    :cond_3
    iget-object v1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 59
    invoke-virtual {v1, v0}, Landroidx/viewpager2/adapter/a;->getItemId(I)J

    .line 62
    move-result-wide v0

    .line 63
    iget-wide v2, p0, Landroidx/viewpager2/adapter/a$h;->e:J

    .line 65
    cmp-long v2, v0, v2

    .line 67
    if-nez v2, :cond_4

    .line 69
    if-nez p1, :cond_4

    .line 71
    goto/16 :goto_5

    .line 73
    :cond_4
    iget-object p1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 75
    iget-object p1, p1, Landroidx/viewpager2/adapter/a;->mFragments:Landroidx/collection/i1;

    .line 77
    invoke-virtual {p1, v0, v1}, Landroidx/collection/i1;->g(J)Ljava/lang/Object;

    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 83
    if-eqz p1, :cond_b

    .line 85
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_5

    .line 91
    goto/16 :goto_5

    .line 93
    :cond_5
    iput-wide v0, p0, Landroidx/viewpager2/adapter/a$h;->e:J

    .line 95
    iget-object p1, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 97
    iget-object p1, p1, Landroidx/viewpager2/adapter/a;->mFragmentManager:Landroidx/fragment/app/FragmentManager;

    .line 99
    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 102
    move-result-object p1

    .line 103
    new-instance v0, Ljava/util/ArrayList;

    .line 105
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 108
    const/4 v1, 0x0

    .line 109
    const/4 v2, 0x0

    .line 110
    move v3, v1

    .line 111
    :goto_0
    iget-object v4, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 113
    iget-object v4, v4, Landroidx/viewpager2/adapter/a;->mFragments:Landroidx/collection/i1;

    .line 115
    invoke-virtual {v4}, Landroidx/collection/i1;->v()I

    .line 118
    move-result v4

    .line 119
    if-ge v3, v4, :cond_9

    .line 121
    iget-object v4, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 123
    iget-object v4, v4, Landroidx/viewpager2/adapter/a;->mFragments:Landroidx/collection/i1;

    .line 125
    invoke-virtual {v4, v3}, Landroidx/collection/i1;->l(I)J

    .line 128
    move-result-wide v4

    .line 129
    iget-object v6, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 131
    iget-object v6, v6, Landroidx/viewpager2/adapter/a;->mFragments:Landroidx/collection/i1;

    .line 133
    invoke-virtual {v6, v3}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 136
    move-result-object v6

    .line 137
    check-cast v6, Landroidx/fragment/app/Fragment;

    .line 139
    invoke-virtual {v6}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 142
    move-result v7

    .line 143
    if-nez v7, :cond_6

    .line 145
    goto :goto_3

    .line 146
    :cond_6
    iget-wide v7, p0, Landroidx/viewpager2/adapter/a$h;->e:J

    .line 148
    cmp-long v7, v4, v7

    .line 150
    if-eqz v7, :cond_7

    .line 152
    sget-object v7, Landroidx/lifecycle/d0$b;->STARTED:Landroidx/lifecycle/d0$b;

    .line 154
    invoke-virtual {p1, v6, v7}, Landroidx/fragment/app/w0;->P(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Landroidx/fragment/app/w0;

    .line 157
    iget-object v8, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 159
    iget-object v8, v8, Landroidx/viewpager2/adapter/a;->mFragmentEventDispatcher:Landroidx/viewpager2/adapter/a$g;

    .line 161
    invoke-virtual {v8, v6, v7}, Landroidx/viewpager2/adapter/a$g;->a(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Ljava/util/List;

    .line 164
    move-result-object v7

    .line 165
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    goto :goto_1

    .line 169
    :cond_7
    move-object v2, v6

    .line 170
    :goto_1
    iget-wide v7, p0, Landroidx/viewpager2/adapter/a$h;->e:J

    .line 172
    cmp-long v4, v4, v7

    .line 174
    if-nez v4, :cond_8

    .line 176
    const/4 v4, 0x1

    .line 177
    goto :goto_2

    .line 178
    :cond_8
    move v4, v1

    .line 179
    :goto_2
    invoke-virtual {v6, v4}, Landroidx/fragment/app/Fragment;->setMenuVisibility(Z)V

    .line 182
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 184
    goto :goto_0

    .line 185
    :cond_9
    if-eqz v2, :cond_a

    .line 187
    sget-object v3, Landroidx/lifecycle/d0$b;->RESUMED:Landroidx/lifecycle/d0$b;

    .line 189
    invoke-virtual {p1, v2, v3}, Landroidx/fragment/app/w0;->P(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Landroidx/fragment/app/w0;

    .line 192
    iget-object v4, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 194
    iget-object v4, v4, Landroidx/viewpager2/adapter/a;->mFragmentEventDispatcher:Landroidx/viewpager2/adapter/a$g;

    .line 196
    invoke-virtual {v4, v2, v3}, Landroidx/viewpager2/adapter/a$g;->a(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/d0$b;)Ljava/util/List;

    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 203
    :cond_a
    invoke-virtual {p1}, Landroidx/fragment/app/w0;->A()Z

    .line 206
    move-result v2

    .line 207
    if-nez v2, :cond_b

    .line 209
    invoke-virtual {p1}, Landroidx/fragment/app/w0;->s()V

    .line 212
    invoke-static {v0}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 215
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 218
    move-result p1

    .line 219
    :goto_4
    if-ge v1, p1, :cond_b

    .line 221
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 224
    move-result-object v2

    .line 225
    add-int/lit8 v1, v1, 0x1

    .line 227
    check-cast v2, Ljava/util/List;

    .line 229
    iget-object v3, p0, Landroidx/viewpager2/adapter/a$h;->f:Landroidx/viewpager2/adapter/a;

    .line 231
    iget-object v3, v3, Landroidx/viewpager2/adapter/a;->mFragmentEventDispatcher:Landroidx/viewpager2/adapter/a$g;

    .line 233
    invoke-virtual {v3, v2}, Landroidx/viewpager2/adapter/a$g;->b(Ljava/util/List;)V

    .line 236
    goto :goto_4

    .line 237
    :cond_b
    :goto_5
    return-void
.end method
