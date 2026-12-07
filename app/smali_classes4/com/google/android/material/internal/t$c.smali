.class Lcom/google/android/material/internal/t$c;
.super Landroidx/recyclerview/widget/RecyclerView$h;
.source "NavigationMenuPresenter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/internal/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$h<",
        "Lcom/google/android/material/internal/t$l;",
        ">;"
    }
.end annotation


# static fields
.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:I = 0x0

.field private static final h:I = 0x1

.field private static final i:I = 0x2

.field private static final j:I = 0x3


# instance fields
.field private final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/google/android/material/internal/t$e;",
            ">;"
        }
    .end annotation
.end field

.field private b:Landroidx/appcompat/view/menu/k;

.field private c:Z

.field final synthetic d:Lcom/google/android/material/internal/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "android:menu:checked"

    sput-object v0, Lcom/google/android/material/internal/t$c;->e:Ljava/lang/String;

    const-string v0, "android:menu:action_views"

    sput-object v0, Lcom/google/android/material/internal/t$c;->f:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Lcom/google/android/material/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$h;-><init>()V

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    iput-object p1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 13
    invoke-direct {p0}, Lcom/google/android/material/internal/t$c;->m()V

    .line 16
    return-void
.end method

.method static synthetic a(Lcom/google/android/material/internal/t$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/internal/t$c;->u()V

    .line 4
    return-void
.end method

.method static synthetic b(Lcom/google/android/material/internal/t$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/internal/t$c;->t()V

    .line 4
    return-void
.end method

.method static synthetic c(Lcom/google/android/material/internal/t$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/internal/t$c;->s()V

    .line 4
    return-void
.end method

.method static synthetic d(Lcom/google/android/material/internal/t$c;I)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/internal/t$c;->e(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private e(I)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, p1

    .line 3
    :goto_0
    if-ge v0, p1, :cond_2

    .line 5
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 7
    iget-object v2, v2, Lcom/google/android/material/internal/t;->f:Lcom/google/android/material/internal/t$c;

    .line 9
    invoke-virtual {v2, v0}, Lcom/google/android/material/internal/t$c;->getItemViewType(I)I

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x2

    .line 14
    if-eq v2, v3, :cond_0

    .line 16
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 18
    iget-object v2, v2, Lcom/google/android/material/internal/t;->f:Lcom/google/android/material/internal/t$c;

    .line 20
    invoke-virtual {v2, v0}, Lcom/google/android/material/internal/t$c;->getItemViewType(I)I

    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x3

    .line 25
    if-ne v2, v3, :cond_1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 29
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return v1
.end method

.method private f(II)V
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/google/android/material/internal/t$g;

    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, v0, Lcom/google/android/material/internal/t$g;->b:Z

    .line 14
    add-int/lit8 p1, p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void
.end method

.method private m()V
    .locals 15

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/internal/t$c;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/google/android/material/internal/t$c;->c:Z

    .line 9
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 14
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 16
    new-instance v2, Lcom/google/android/material/internal/t$d;

    .line 18
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 26
    iget-object v1, v1, Lcom/google/android/material/internal/t;->d:Landroidx/appcompat/view/menu/h;

    .line 28
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/h;->H()Ljava/util/ArrayList;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, -0x1

    .line 38
    move v4, v2

    .line 39
    move v5, v4

    .line 40
    move v6, v5

    .line 41
    :goto_0
    if-ge v4, v1, :cond_e

    .line 43
    iget-object v7, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 45
    iget-object v7, v7, Lcom/google/android/material/internal/t;->d:Landroidx/appcompat/view/menu/h;

    .line 47
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/h;->H()Ljava/util/ArrayList;

    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v7

    .line 55
    check-cast v7, Landroidx/appcompat/view/menu/k;

    .line 57
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->isChecked()Z

    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_1

    .line 63
    invoke-virtual {p0, v7}, Lcom/google/android/material/internal/t$c;->p(Landroidx/appcompat/view/menu/k;)V

    .line 66
    :cond_1
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->isCheckable()Z

    .line 69
    move-result v8

    .line 70
    if-eqz v8, :cond_2

    .line 72
    invoke-virtual {v7, v2}, Landroidx/appcompat/view/menu/k;->w(Z)V

    .line 75
    :cond_2
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->hasSubMenu()Z

    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_9

    .line 81
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->getSubMenu()Landroid/view/SubMenu;

    .line 84
    move-result-object v8

    .line 85
    invoke-interface {v8}, Landroid/view/Menu;->hasVisibleItems()Z

    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_d

    .line 91
    if-eqz v4, :cond_3

    .line 93
    iget-object v9, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 95
    new-instance v10, Lcom/google/android/material/internal/t$f;

    .line 97
    iget-object v11, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 99
    iget v11, v11, Lcom/google/android/material/internal/t;->B:I

    .line 101
    invoke-direct {v10, v11, v2}, Lcom/google/android/material/internal/t$f;-><init>(II)V

    .line 104
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    :cond_3
    iget-object v9, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 109
    new-instance v10, Lcom/google/android/material/internal/t$g;

    .line 111
    invoke-direct {v10, v7}, Lcom/google/android/material/internal/t$g;-><init>(Landroidx/appcompat/view/menu/k;)V

    .line 114
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    iget-object v7, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 119
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 122
    move-result v7

    .line 123
    invoke-interface {v8}, Landroid/view/Menu;->size()I

    .line 126
    move-result v9

    .line 127
    move v10, v2

    .line 128
    move v11, v10

    .line 129
    :goto_1
    if-ge v10, v9, :cond_8

    .line 131
    invoke-interface {v8, v10}, Landroid/view/Menu;->getItem(I)Landroid/view/MenuItem;

    .line 134
    move-result-object v12

    .line 135
    check-cast v12, Landroidx/appcompat/view/menu/k;

    .line 137
    invoke-virtual {v12}, Landroidx/appcompat/view/menu/k;->isVisible()Z

    .line 140
    move-result v13

    .line 141
    if-eqz v13, :cond_7

    .line 143
    if-nez v11, :cond_4

    .line 145
    invoke-virtual {v12}, Landroidx/appcompat/view/menu/k;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 148
    move-result-object v13

    .line 149
    if-eqz v13, :cond_4

    .line 151
    move v11, v0

    .line 152
    :cond_4
    invoke-virtual {v12}, Landroidx/appcompat/view/menu/k;->isCheckable()Z

    .line 155
    move-result v13

    .line 156
    if-eqz v13, :cond_5

    .line 158
    invoke-virtual {v12, v2}, Landroidx/appcompat/view/menu/k;->w(Z)V

    .line 161
    :cond_5
    invoke-virtual {v12}, Landroidx/appcompat/view/menu/k;->isChecked()Z

    .line 164
    move-result v13

    .line 165
    if-eqz v13, :cond_6

    .line 167
    invoke-virtual {p0, v12}, Lcom/google/android/material/internal/t$c;->p(Landroidx/appcompat/view/menu/k;)V

    .line 170
    :cond_6
    iget-object v13, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 172
    new-instance v14, Lcom/google/android/material/internal/t$g;

    .line 174
    invoke-direct {v14, v12}, Lcom/google/android/material/internal/t$g;-><init>(Landroidx/appcompat/view/menu/k;)V

    .line 177
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 182
    goto :goto_1

    .line 183
    :cond_8
    if-eqz v11, :cond_d

    .line 185
    iget-object v8, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 187
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 190
    move-result v8

    .line 191
    invoke-direct {p0, v7, v8}, Lcom/google/android/material/internal/t$c;->f(II)V

    .line 194
    goto :goto_4

    .line 195
    :cond_9
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->getGroupId()I

    .line 198
    move-result v8

    .line 199
    if-eq v8, v3, :cond_b

    .line 201
    iget-object v3, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 203
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 206
    move-result v6

    .line 207
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 210
    move-result-object v3

    .line 211
    if-eqz v3, :cond_a

    .line 213
    move v5, v0

    .line 214
    goto :goto_2

    .line 215
    :cond_a
    move v5, v2

    .line 216
    :goto_2
    if-eqz v4, :cond_c

    .line 218
    add-int/lit8 v6, v6, 0x1

    .line 220
    iget-object v3, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 222
    new-instance v9, Lcom/google/android/material/internal/t$f;

    .line 224
    iget-object v10, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 226
    iget v10, v10, Lcom/google/android/material/internal/t;->B:I

    .line 228
    invoke-direct {v9, v10, v10}, Lcom/google/android/material/internal/t$f;-><init>(II)V

    .line 231
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    goto :goto_3

    .line 235
    :cond_b
    if-nez v5, :cond_c

    .line 237
    invoke-virtual {v7}, Landroidx/appcompat/view/menu/k;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 240
    move-result-object v3

    .line 241
    if-eqz v3, :cond_c

    .line 243
    iget-object v3, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 245
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 248
    move-result v3

    .line 249
    invoke-direct {p0, v6, v3}, Lcom/google/android/material/internal/t$c;->f(II)V

    .line 252
    move v5, v0

    .line 253
    :cond_c
    :goto_3
    new-instance v3, Lcom/google/android/material/internal/t$g;

    .line 255
    invoke-direct {v3, v7}, Lcom/google/android/material/internal/t$g;-><init>(Landroidx/appcompat/view/menu/k;)V

    .line 258
    iput-boolean v5, v3, Lcom/google/android/material/internal/t$g;->b:Z

    .line 260
    iget-object v7, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 262
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    move v3, v8

    .line 266
    :cond_d
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 268
    goto/16 :goto_0

    .line 270
    :cond_e
    iput-boolean v2, p0, Lcom/google/android/material/internal/t$c;->c:Z

    .line 272
    return-void
.end method

.method private o(Landroid/view/View;IZ)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/internal/t$c$a;

    .line 3
    invoke-direct {v0, p0, p2, p3}, Lcom/google/android/material/internal/t$c$a;-><init>(Lcom/google/android/material/internal/t$c;IZ)V

    .line 6
    invoke-static {p1, v0}, Landroidx/core/view/y1;->I1(Landroid/view/View;Landroidx/core/view/a;)V

    .line 9
    return-void
.end method

.method private s()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    instance-of v1, v1, Lcom/google/android/material/internal/t$f;

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemChanged(I)V

    .line 23
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method private t()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    instance-of v1, v1, Lcom/google/android/material/internal/t$g;

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-virtual {p0, v0}, Lcom/google/android/material/internal/t$c;->getItemViewType(I)I

    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x1

    .line 25
    if-ne v1, v2, :cond_0

    .line 27
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemChanged(I)V

    .line 30
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method private u()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 10
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    instance-of v1, v1, Lcom/google/android/material/internal/t$g;

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-virtual {p0, v0}, Lcom/google/android/material/internal/t$c;->getItemViewType(I)I

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 26
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemChanged(I)V

    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method


# virtual methods
.method public g()Landroid/os/Bundle;
    .locals 7
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->b:Landroidx/appcompat/view/menu/k;

    .line 8
    if-eqz v1, :cond_0

    .line 10
    const-string v2, "android:menu:checked"

    .line 12
    invoke-virtual {v1}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    :cond_0
    new-instance v1, Landroid/util/SparseArray;

    .line 21
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 24
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 26
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 29
    move-result v2

    .line 30
    const/4 v3, 0x0

    .line 31
    :goto_0
    if-ge v3, v2, :cond_3

    .line 33
    iget-object v4, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 35
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Lcom/google/android/material/internal/t$e;

    .line 41
    instance-of v5, v4, Lcom/google/android/material/internal/t$g;

    .line 43
    if-eqz v5, :cond_2

    .line 45
    check-cast v4, Lcom/google/android/material/internal/t$g;

    .line 47
    invoke-virtual {v4}, Lcom/google/android/material/internal/t$g;->a()Landroidx/appcompat/view/menu/k;

    .line 50
    move-result-object v4

    .line 51
    if-eqz v4, :cond_1

    .line 53
    invoke-virtual {v4}, Landroidx/appcompat/view/menu/k;->getActionView()Landroid/view/View;

    .line 56
    move-result-object v5

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v5, 0x0

    .line 59
    :goto_1
    if-eqz v5, :cond_2

    .line 61
    new-instance v6, Lcom/google/android/material/internal/ParcelableSparseArray;

    .line 63
    invoke-direct {v6}, Lcom/google/android/material/internal/ParcelableSparseArray;-><init>()V

    .line 66
    invoke-virtual {v5, v6}, Landroid/view/View;->saveHierarchyState(Landroid/util/SparseArray;)V

    .line 69
    invoke-virtual {v4}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 72
    move-result v4

    .line 73
    invoke-virtual {v1, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 76
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    const-string v2, "android:menu:action_views"

    .line 81
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSparseParcelableArray(Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 84
    return-object v0
.end method

.method public getItemCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItemId(I)J
    .locals 2

    .prologue
    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public getItemViewType(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/google/android/material/internal/t$e;

    .line 9
    instance-of v0, p1, Lcom/google/android/material/internal/t$f;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 p1, 0x2

    .line 14
    return p1

    .line 15
    :cond_0
    instance-of v0, p1, Lcom/google/android/material/internal/t$d;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    const/4 p1, 0x3

    .line 20
    return p1

    .line 21
    :cond_1
    instance-of v0, p1, Lcom/google/android/material/internal/t$g;

    .line 23
    if-eqz v0, :cond_3

    .line 25
    check-cast p1, Lcom/google/android/material/internal/t$g;

    .line 27
    invoke-virtual {p1}, Lcom/google/android/material/internal/t$g;->a()Landroidx/appcompat/view/menu/k;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->hasSubMenu()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_2

    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_2
    const/4 p1, 0x0

    .line 40
    return p1

    .line 41
    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    .line 43
    const-string v0, "Unknown item type."

    .line 45
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p1
.end method

.method public h()Landroidx/appcompat/view/menu/k;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->b:Landroidx/appcompat/view/menu/k;

    .line 3
    return-object v0
.end method

.method i()I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 5
    iget-object v2, v2, Lcom/google/android/material/internal/t;->f:Lcom/google/android/material/internal/t$c;

    .line 7
    invoke-virtual {v2}, Lcom/google/android/material/internal/t$c;->getItemCount()I

    .line 10
    move-result v2

    .line 11
    if-ge v0, v2, :cond_2

    .line 13
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 15
    iget-object v2, v2, Lcom/google/android/material/internal/t;->f:Lcom/google/android/material/internal/t$c;

    .line 17
    invoke-virtual {v2, v0}, Lcom/google/android/material/internal/t$c;->getItemViewType(I)I

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    const/4 v3, 0x1

    .line 24
    if-ne v2, v3, :cond_1

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return v1
.end method

.method public j(Lcom/google/android/material/internal/t$l;I)V
    .locals 5
    .param p1    # Lcom/google/android/material/internal/t$l;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/google/android/material/internal/t$c;->getItemViewType(I)I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lcom/google/android/material/internal/t$f;

    .line 22
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 24
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 26
    iget v0, v0, Lcom/google/android/material/internal/t;->t:I

    .line 28
    invoke-virtual {p2}, Lcom/google/android/material/internal/t$f;->b()I

    .line 31
    move-result v1

    .line 32
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 34
    iget v2, v2, Lcom/google/android/material/internal/t;->u:I

    .line 36
    invoke-virtual {p2}, Lcom/google/android/material/internal/t$f;->a()I

    .line 39
    move-result p2

    .line 40
    invoke-virtual {p1, v0, v1, v2, p2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 43
    return-void

    .line 44
    :cond_1
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 46
    check-cast p1, Landroid/widget/TextView;

    .line 48
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 50
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lcom/google/android/material/internal/t$g;

    .line 56
    invoke-virtual {v0}, Lcom/google/android/material/internal/t$g;->a()Landroidx/appcompat/view/menu/k;

    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroidx/appcompat/view/menu/k;->getTitle()Ljava/lang/CharSequence;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 69
    iget v0, v0, Lcom/google/android/material/internal/t;->h:I

    .line 71
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 74
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 76
    iget v0, v0, Lcom/google/android/material/internal/t;->v:I

    .line 78
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 81
    move-result v2

    .line 82
    iget-object v3, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 84
    iget v3, v3, Lcom/google/android/material/internal/t;->w:I

    .line 86
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 89
    move-result v4

    .line 90
    invoke-virtual {p1, v0, v2, v3, v4}, Landroid/widget/TextView;->setPaddingRelative(IIII)V

    .line 93
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 95
    iget-object v0, v0, Lcom/google/android/material/internal/t;->i:Landroid/content/res/ColorStateList;

    .line 97
    if-eqz v0, :cond_2

    .line 99
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(Landroid/content/res/ColorStateList;)V

    .line 102
    :cond_2
    invoke-direct {p0, p1, p2, v1}, Lcom/google/android/material/internal/t$c;->o(Landroid/view/View;IZ)V

    .line 105
    return-void

    .line 106
    :cond_3
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 108
    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 110
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 112
    iget-object v0, v0, Lcom/google/android/material/internal/t;->m:Landroid/content/res/ColorStateList;

    .line 114
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->n0(Landroid/content/res/ColorStateList;)V

    .line 117
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 119
    iget v0, v0, Lcom/google/android/material/internal/t;->j:I

    .line 121
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->q0(I)V

    .line 124
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 126
    iget-object v0, v0, Lcom/google/android/material/internal/t;->l:Landroid/content/res/ColorStateList;

    .line 128
    if-eqz v0, :cond_4

    .line 130
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/NavigationMenuItemView;->r0(Landroid/content/res/ColorStateList;)V

    .line 133
    :cond_4
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 135
    iget-object v0, v0, Lcom/google/android/material/internal/t;->n:Landroid/graphics/drawable/Drawable;

    .line 137
    if-eqz v0, :cond_5

    .line 139
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 146
    move-result-object v0

    .line 147
    goto :goto_0

    .line 148
    :cond_5
    const/4 v0, 0x0

    .line 149
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 152
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 154
    iget-object v0, v0, Lcom/google/android/material/internal/t;->o:Landroid/graphics/drawable/RippleDrawable;

    .line 156
    if-eqz v0, :cond_6

    .line 158
    invoke-virtual {v0}, Landroid/graphics/drawable/RippleDrawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p1, v0}, Lcom/google/android/material/internal/ForegroundLinearLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 169
    :cond_6
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 171
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Lcom/google/android/material/internal/t$g;

    .line 177
    iget-boolean v1, v0, Lcom/google/android/material/internal/t$g;->b:Z

    .line 179
    invoke-virtual {p1, v1}, Lcom/google/android/material/internal/NavigationMenuItemView;->p0(Z)V

    .line 182
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 184
    iget v2, v1, Lcom/google/android/material/internal/t;->p:I

    .line 186
    iget v1, v1, Lcom/google/android/material/internal/t;->q:I

    .line 188
    invoke-virtual {p1, v2, v1, v2, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 191
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 193
    iget v1, v1, Lcom/google/android/material/internal/t;->r:I

    .line 195
    invoke-virtual {p1, v1}, Lcom/google/android/material/internal/NavigationMenuItemView;->l0(I)V

    .line 198
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 200
    iget-boolean v2, v1, Lcom/google/android/material/internal/t;->x:Z

    .line 202
    if-eqz v2, :cond_7

    .line 204
    iget v1, v1, Lcom/google/android/material/internal/t;->s:I

    .line 206
    invoke-virtual {p1, v1}, Lcom/google/android/material/internal/NavigationMenuItemView;->m0(I)V

    .line 209
    :cond_7
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 211
    invoke-static {v1}, Lcom/google/android/material/internal/t;->a(Lcom/google/android/material/internal/t;)I

    .line 214
    move-result v1

    .line 215
    invoke-virtual {p1, v1}, Lcom/google/android/material/internal/NavigationMenuItemView;->o0(I)V

    .line 218
    invoke-virtual {v0}, Lcom/google/android/material/internal/t$g;->a()Landroidx/appcompat/view/menu/k;

    .line 221
    move-result-object v0

    .line 222
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 224
    iget-boolean v1, v1, Lcom/google/android/material/internal/t;->k:Z

    .line 226
    invoke-virtual {p1, v0, v1}, Lcom/google/android/material/internal/NavigationMenuItemView;->h0(Landroidx/appcompat/view/menu/k;Z)V

    .line 229
    const/4 v0, 0x0

    .line 230
    invoke-direct {p0, p1, p2, v0}, Lcom/google/android/material/internal/t$c;->o(Landroid/view/View;IZ)V

    .line 233
    return-void
.end method

.method public k(Landroid/view/ViewGroup;I)Lcom/google/android/material/internal/t$l;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_3

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p2, v0, :cond_2

    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p2, v0, :cond_1

    .line 9
    const/4 p1, 0x3

    .line 10
    if-eq p2, p1, :cond_0

    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lcom/google/android/material/internal/t$b;

    .line 16
    iget-object p2, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 18
    iget-object p2, p2, Lcom/google/android/material/internal/t;->b:Landroid/widget/LinearLayout;

    .line 20
    invoke-direct {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$e0;-><init>(Landroid/view/View;)V

    .line 23
    return-object p1

    .line 24
    :cond_1
    new-instance p2, Lcom/google/android/material/internal/t$j;

    .line 26
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 28
    iget-object v0, v0, Lcom/google/android/material/internal/t;->g:Landroid/view/LayoutInflater;

    .line 30
    invoke-direct {p2, v0, p1}, Lcom/google/android/material/internal/t$j;-><init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V

    .line 33
    return-object p2

    .line 34
    :cond_2
    new-instance p2, Lcom/google/android/material/internal/t$k;

    .line 36
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 38
    iget-object v0, v0, Lcom/google/android/material/internal/t;->g:Landroid/view/LayoutInflater;

    .line 40
    invoke-direct {p2, v0, p1}, Lcom/google/android/material/internal/t$k;-><init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V

    .line 43
    return-object p2

    .line 44
    :cond_3
    new-instance p2, Lcom/google/android/material/internal/t$i;

    .line 46
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->d:Lcom/google/android/material/internal/t;

    .line 48
    iget-object v1, v0, Lcom/google/android/material/internal/t;->g:Landroid/view/LayoutInflater;

    .line 50
    iget-object v0, v0, Lcom/google/android/material/internal/t;->D:Landroid/view/View$OnClickListener;

    .line 52
    invoke-direct {p2, v1, p1, v0}, Lcom/google/android/material/internal/t$i;-><init>(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;)V

    .line 55
    return-object p2
.end method

.method public l(Lcom/google/android/material/internal/t$l;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/material/internal/t$i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e0;->itemView:Landroid/view/View;

    .line 7
    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 9
    invoke-virtual {p1}, Lcom/google/android/material/internal/NavigationMenuItemView;->i0()V

    .line 12
    :cond_0
    return-void
.end method

.method public n(Landroid/os/Bundle;)V
    .locals 6
    .param p1    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "android:menu:checked"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    const/4 v2, 0x1

    .line 11
    iput-boolean v2, p0, Lcom/google/android/material/internal/t$c;->c:Z

    .line 13
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v2

    .line 19
    move v3, v1

    .line 20
    :goto_0
    if-ge v3, v2, :cond_1

    .line 22
    iget-object v4, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/google/android/material/internal/t$e;

    .line 30
    instance-of v5, v4, Lcom/google/android/material/internal/t$g;

    .line 32
    if-eqz v5, :cond_0

    .line 34
    check-cast v4, Lcom/google/android/material/internal/t$g;

    .line 36
    invoke-virtual {v4}, Lcom/google/android/material/internal/t$g;->a()Landroidx/appcompat/view/menu/k;

    .line 39
    move-result-object v4

    .line 40
    if-eqz v4, :cond_0

    .line 42
    invoke-virtual {v4}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 45
    move-result v5

    .line 46
    if-ne v5, v0, :cond_0

    .line 48
    invoke-virtual {p0, v4}, Lcom/google/android/material/internal/t$c;->p(Landroidx/appcompat/view/menu/k;)V

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    :goto_1
    iput-boolean v1, p0, Lcom/google/android/material/internal/t$c;->c:Z

    .line 57
    invoke-direct {p0}, Lcom/google/android/material/internal/t$c;->m()V

    .line 60
    :cond_2
    const-string v0, "android:menu:action_views"

    .line 62
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_7

    .line 68
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 70
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 73
    move-result v0

    .line 74
    :goto_2
    if-ge v1, v0, :cond_7

    .line 76
    iget-object v2, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 78
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Lcom/google/android/material/internal/t$e;

    .line 84
    instance-of v3, v2, Lcom/google/android/material/internal/t$g;

    .line 86
    if-nez v3, :cond_3

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    check-cast v2, Lcom/google/android/material/internal/t$g;

    .line 91
    invoke-virtual {v2}, Lcom/google/android/material/internal/t$g;->a()Landroidx/appcompat/view/menu/k;

    .line 94
    move-result-object v2

    .line 95
    if-nez v2, :cond_4

    .line 97
    goto :goto_3

    .line 98
    :cond_4
    invoke-virtual {v2}, Landroidx/appcompat/view/menu/k;->getActionView()Landroid/view/View;

    .line 101
    move-result-object v3

    .line 102
    if-nez v3, :cond_5

    .line 104
    goto :goto_3

    .line 105
    :cond_5
    invoke-virtual {v2}, Landroidx/appcompat/view/menu/k;->getItemId()I

    .line 108
    move-result v2

    .line 109
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Lcom/google/android/material/internal/ParcelableSparseArray;

    .line 115
    if-nez v2, :cond_6

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    invoke-virtual {v3, v2}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    .line 121
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 123
    goto :goto_2

    .line 124
    :cond_7
    return-void
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$e0;I)V
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/RecyclerView$e0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/material/internal/t$l;

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/internal/t$c;->j(Lcom/google/android/material/internal/t$l;I)V

    .line 6
    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/internal/t$c;->k(Landroid/view/ViewGroup;I)Lcom/google/android/material/internal/t$l;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic onViewRecycled(Landroidx/recyclerview/widget/RecyclerView$e0;)V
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
    check-cast p1, Lcom/google/android/material/internal/t$l;

    .line 3
    invoke-virtual {p0, p1}, Lcom/google/android/material/internal/t$c;->l(Lcom/google/android/material/internal/t$l;)V

    .line 6
    return-void
.end method

.method public p(Landroidx/appcompat/view/menu/k;)V
    .locals 2
    .param p1    # Landroidx/appcompat/view/menu/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->b:Landroidx/appcompat/view/menu/k;

    .line 3
    if-eq v0, p1, :cond_2

    .line 5
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/k;->isCheckable()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->b:Landroidx/appcompat/view/menu/k;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroidx/appcompat/view/menu/k;->setChecked(Z)Landroid/view/MenuItem;

    .line 20
    :cond_1
    iput-object p1, p0, Lcom/google/android/material/internal/t$c;->b:Landroidx/appcompat/view/menu/k;

    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-virtual {p1, v0}, Landroidx/appcompat/view/menu/k;->setChecked(Z)Landroid/view/MenuItem;

    .line 26
    :cond_2
    :goto_0
    return-void
.end method

.method public q(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/internal/t$c;->c:Z

    .line 3
    return-void
.end method

.method public r()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v0

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/internal/t$c;->m()V

    .line 10
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyDataSetChanged()V

    .line 13
    iget-object v1, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 18
    move-result v1

    .line 19
    if-ne v0, v1, :cond_0

    .line 21
    iget-object v0, p0, Lcom/google/android/material/internal/t$c;->a:Ljava/util/ArrayList;

    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {p0, v1, v0}, Landroidx/recyclerview/widget/RecyclerView$h;->notifyItemRangeChanged(II)V

    .line 31
    :cond_0
    return-void
.end method
