.class public Lcom/google/android/material/navigation/f;
.super Ljava/lang/Object;
.source "NavigationBarMenuBuilder.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private final a:Landroidx/appcompat/view/menu/h;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/MenuItem;",
            ">;"
        }
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:I


# direct methods
.method constructor <init>(Landroidx/appcompat/view/menu/h;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 7
    iput v0, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 9
    iput v0, p0, Lcom/google/android/material/navigation/f;->e:I

    .line 11
    iput-object p1, p0, Lcom/google/android/material/navigation/f;->a:Landroidx/appcompat/view/menu/h;

    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 15
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    iput-object p1, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 20
    invoke-virtual {p0}, Lcom/google/android/material/navigation/f;->f()V

    .line 23
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 3
    return v0
.end method

.method public b(I)Landroid/view/MenuItem;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/MenuItem;

    .line 9
    return-object p1
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/navigation/f;->e:I

    .line 3
    return v0
.end method

.method public e(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/o;I)Z
    .locals 1
    .param p1    # Landroid/view/MenuItem;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/o;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->a:Landroidx/appcompat/view/menu/h;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/appcompat/view/menu/h;->Q(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/o;I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public f()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 9
    iput v0, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 11
    iput v0, p0, Lcom/google/android/material/navigation/f;->e:I

    .line 13
    move v1, v0

    .line 14
    :goto_0
    iget-object v2, p0, Lcom/google/android/material/navigation/f;->a:Landroidx/appcompat/view/menu/h;

    .line 16
    invoke-virtual {v2}, Landroidx/appcompat/view/menu/h;->size()I

    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-ge v1, v2, :cond_6

    .line 23
    iget-object v2, p0, Lcom/google/android/material/navigation/f;->a:Landroidx/appcompat/view/menu/h;

    .line 25
    invoke-virtual {v2, v1}, Landroidx/appcompat/view/menu/h;->getItem(I)Landroid/view/MenuItem;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Landroid/view/MenuItem;->hasSubMenu()Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_4

    .line 35
    iget-object v4, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 37
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_0

    .line 43
    iget-object v4, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 45
    invoke-static {v4, v3}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 48
    move-result-object v4

    .line 49
    instance-of v4, v4, Lcom/google/android/material/navigation/a;

    .line 51
    if-nez v4, :cond_0

    .line 53
    invoke-interface {v2}, Landroid/view/MenuItem;->isVisible()Z

    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_0

    .line 59
    iget-object v4, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 61
    new-instance v5, Lcom/google/android/material/navigation/a;

    .line 63
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 66
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    :cond_0
    iget-object v4, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 71
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    invoke-interface {v2}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    .line 77
    move-result-object v4

    .line 78
    move v5, v0

    .line 79
    :goto_1
    invoke-interface {v4}, Landroid/view/Menu;->size()I

    .line 82
    move-result v6

    .line 83
    if-ge v5, v6, :cond_3

    .line 85
    invoke-interface {v4, v5}, Landroid/view/Menu;->getItem(I)Landroid/view/MenuItem;

    .line 88
    move-result-object v6

    .line 89
    invoke-interface {v2}, Landroid/view/MenuItem;->isVisible()Z

    .line 92
    move-result v7

    .line 93
    if-nez v7, :cond_1

    .line 95
    invoke-interface {v6, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 98
    :cond_1
    iget-object v7, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 100
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    iget v7, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 105
    add-int/2addr v7, v3

    .line 106
    iput v7, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 108
    invoke-interface {v6}, Landroid/view/MenuItem;->isVisible()Z

    .line 111
    move-result v6

    .line 112
    if-eqz v6, :cond_2

    .line 114
    iget v6, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 116
    add-int/2addr v6, v3

    .line 117
    iput v6, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 119
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 121
    goto :goto_1

    .line 122
    :cond_3
    iget-object v2, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 124
    new-instance v3, Lcom/google/android/material/navigation/a;

    .line 126
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 129
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    iget-object v4, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 135
    invoke-interface {v4, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    iget v4, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 140
    add-int/2addr v4, v3

    .line 141
    iput v4, p0, Lcom/google/android/material/navigation/f;->c:I

    .line 143
    invoke-interface {v2}, Landroid/view/MenuItem;->isVisible()Z

    .line 146
    move-result v2

    .line 147
    if-eqz v2, :cond_5

    .line 149
    iget v2, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 151
    add-int/2addr v2, v3

    .line 152
    iput v2, p0, Lcom/google/android/material/navigation/f;->d:I

    .line 154
    iget v2, p0, Lcom/google/android/material/navigation/f;->e:I

    .line 156
    add-int/2addr v2, v3

    .line 157
    iput v2, p0, Lcom/google/android/material/navigation/f;->e:I

    .line 159
    :cond_5
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 161
    goto/16 :goto_0

    .line 163
    :cond_6
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 165
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 168
    move-result v0

    .line 169
    if-nez v0, :cond_7

    .line 171
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 173
    invoke-static {v0, v3}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 176
    move-result-object v0

    .line 177
    instance-of v0, v0, Lcom/google/android/material/navigation/a;

    .line 179
    if-eqz v0, :cond_7

    .line 181
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 183
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 186
    move-result v1

    .line 187
    sub-int/2addr v1, v3

    .line 188
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 191
    :cond_7
    return-void
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/f;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
