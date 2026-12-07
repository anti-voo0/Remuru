.class public final Lcom/bumptech/glide/c;
.super Ljava/lang/Object;
.source "GlideBuilder.java"


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/bumptech/glide/l<",
            "**>;>;"
        }
    .end annotation
.end field

.field private b:Lcom/bumptech/glide/load/engine/k;

.field private c:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

.field private d:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

.field private e:Lcom/bumptech/glide/load/engine/cache/j;

.field private f:Lcom/bumptech/glide/load/engine/executor/a;

.field private g:Lcom/bumptech/glide/load/engine/executor/a;

.field private h:Lcom/bumptech/glide/load/engine/cache/a$a;

.field private i:Lcom/bumptech/glide/load/engine/cache/l;

.field private j:Lcom/bumptech/glide/manager/d;

.field private k:I

.field private l:Lcom/bumptech/glide/b$a;

.field private m:Lcom/bumptech/glide/manager/l$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:Lcom/bumptech/glide/load/engine/executor/a;

.field private o:Z

.field private p:Ljava/util/List;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/request/g<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private q:Z

.field private r:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/collection/a;

    .line 6
    invoke-direct {v0}, Landroidx/collection/a;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/bumptech/glide/c;->a:Ljava/util/Map;

    .line 11
    const/4 v0, 0x4

    .line 12
    iput v0, p0, Lcom/bumptech/glide/c;->k:I

    .line 14
    new-instance v0, Lcom/bumptech/glide/c$a;

    .line 16
    invoke-direct {v0, p0}, Lcom/bumptech/glide/c$a;-><init>(Lcom/bumptech/glide/c;)V

    .line 19
    iput-object v0, p0, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/b$a;

    .line 21
    return-void
.end method


# virtual methods
.method public a(Lcom/bumptech/glide/request/g;)Lcom/bumptech/glide/c;
    .locals 1
    .param p1    # Lcom/bumptech/glide/request/g;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/g<",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/bumptech/glide/c;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iput-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    return-object p0
.end method

.method b(Landroid/content/Context;)Lcom/bumptech/glide/b;
    .locals 14
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    move-object v1, p1

    .line 2
    iget-object v0, p0, Lcom/bumptech/glide/c;->f:Lcom/bumptech/glide/load/engine/executor/a;

    .line 4
    if-nez v0, :cond_0

    .line 6
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->k()Lcom/bumptech/glide/load/engine/executor/a;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/bumptech/glide/c;->f:Lcom/bumptech/glide/load/engine/executor/a;

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/c;->g:Lcom/bumptech/glide/load/engine/executor/a;

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->f()Lcom/bumptech/glide/load/engine/executor/a;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/bumptech/glide/c;->g:Lcom/bumptech/glide/load/engine/executor/a;

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/bumptech/glide/c;->n:Lcom/bumptech/glide/load/engine/executor/a;

    .line 24
    if-nez v0, :cond_2

    .line 26
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->c()Lcom/bumptech/glide/load/engine/executor/a;

    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/bumptech/glide/c;->n:Lcom/bumptech/glide/load/engine/executor/a;

    .line 32
    :cond_2
    iget-object v0, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 34
    if-nez v0, :cond_3

    .line 36
    new-instance v0, Lcom/bumptech/glide/load/engine/cache/l$a;

    .line 38
    invoke-direct {v0, p1}, Lcom/bumptech/glide/load/engine/cache/l$a;-><init>(Landroid/content/Context;)V

    .line 41
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/cache/l$a;->a()Lcom/bumptech/glide/load/engine/cache/l;

    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 47
    :cond_3
    iget-object v0, p0, Lcom/bumptech/glide/c;->j:Lcom/bumptech/glide/manager/d;

    .line 49
    if-nez v0, :cond_4

    .line 51
    new-instance v0, Lcom/bumptech/glide/manager/f;

    .line 53
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 56
    iput-object v0, p0, Lcom/bumptech/glide/c;->j:Lcom/bumptech/glide/manager/d;

    .line 58
    :cond_4
    iget-object v0, p0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 60
    if-nez v0, :cond_6

    .line 62
    iget-object v0, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 64
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/cache/l;->b()I

    .line 67
    move-result v0

    .line 68
    if-lez v0, :cond_5

    .line 70
    new-instance v2, Lcom/bumptech/glide/load/engine/bitmap_recycle/k;

    .line 72
    int-to-long v3, v0

    .line 73
    invoke-direct {v2, v3, v4}, Lcom/bumptech/glide/load/engine/bitmap_recycle/k;-><init>(J)V

    .line 76
    iput-object v2, p0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 78
    goto :goto_0

    .line 79
    :cond_5
    new-instance v0, Lcom/bumptech/glide/load/engine/bitmap_recycle/f;

    .line 81
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 84
    iput-object v0, p0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 86
    :cond_6
    :goto_0
    iget-object v0, p0, Lcom/bumptech/glide/c;->d:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 88
    if-nez v0, :cond_7

    .line 90
    new-instance v0, Lcom/bumptech/glide/load/engine/bitmap_recycle/j;

    .line 92
    iget-object v2, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 94
    invoke-virtual {v2}, Lcom/bumptech/glide/load/engine/cache/l;->a()I

    .line 97
    move-result v2

    .line 98
    invoke-direct {v0, v2}, Lcom/bumptech/glide/load/engine/bitmap_recycle/j;-><init>(I)V

    .line 101
    iput-object v0, p0, Lcom/bumptech/glide/c;->d:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 103
    :cond_7
    iget-object v0, p0, Lcom/bumptech/glide/c;->e:Lcom/bumptech/glide/load/engine/cache/j;

    .line 105
    if-nez v0, :cond_8

    .line 107
    new-instance v0, Lcom/bumptech/glide/load/engine/cache/i;

    .line 109
    iget-object v2, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 111
    invoke-virtual {v2}, Lcom/bumptech/glide/load/engine/cache/l;->d()I

    .line 114
    move-result v2

    .line 115
    int-to-long v2, v2

    .line 116
    invoke-direct {v0, v2, v3}, Lcom/bumptech/glide/util/h;-><init>(J)V

    .line 119
    iput-object v0, p0, Lcom/bumptech/glide/c;->e:Lcom/bumptech/glide/load/engine/cache/j;

    .line 121
    :cond_8
    iget-object v0, p0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/load/engine/cache/a$a;

    .line 123
    if-nez v0, :cond_9

    .line 125
    new-instance v0, Lcom/bumptech/glide/load/engine/cache/h;

    .line 127
    invoke-direct {v0, p1}, Lcom/bumptech/glide/load/engine/cache/h;-><init>(Landroid/content/Context;)V

    .line 130
    iput-object v0, p0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/load/engine/cache/a$a;

    .line 132
    :cond_9
    iget-object v0, p0, Lcom/bumptech/glide/c;->b:Lcom/bumptech/glide/load/engine/k;

    .line 134
    if-nez v0, :cond_a

    .line 136
    new-instance v2, Lcom/bumptech/glide/load/engine/k;

    .line 138
    iget-object v3, p0, Lcom/bumptech/glide/c;->e:Lcom/bumptech/glide/load/engine/cache/j;

    .line 140
    iget-object v4, p0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/load/engine/cache/a$a;

    .line 142
    iget-object v5, p0, Lcom/bumptech/glide/c;->g:Lcom/bumptech/glide/load/engine/executor/a;

    .line 144
    iget-object v6, p0, Lcom/bumptech/glide/c;->f:Lcom/bumptech/glide/load/engine/executor/a;

    .line 146
    invoke-static {}, Lcom/bumptech/glide/load/engine/executor/a;->r()Lcom/bumptech/glide/load/engine/executor/a;

    .line 149
    move-result-object v7

    .line 150
    iget-object v8, p0, Lcom/bumptech/glide/c;->n:Lcom/bumptech/glide/load/engine/executor/a;

    .line 152
    iget-boolean v9, p0, Lcom/bumptech/glide/c;->o:Z

    .line 154
    invoke-direct/range {v2 .. v9}, Lcom/bumptech/glide/load/engine/k;-><init>(Lcom/bumptech/glide/load/engine/cache/j;Lcom/bumptech/glide/load/engine/cache/a$a;Lcom/bumptech/glide/load/engine/executor/a;Lcom/bumptech/glide/load/engine/executor/a;Lcom/bumptech/glide/load/engine/executor/a;Lcom/bumptech/glide/load/engine/executor/a;Z)V

    .line 157
    iput-object v2, p0, Lcom/bumptech/glide/c;->b:Lcom/bumptech/glide/load/engine/k;

    .line 159
    :cond_a
    iget-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 161
    if-nez v0, :cond_b

    .line 163
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 165
    iput-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 167
    goto :goto_1

    .line 168
    :cond_b
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 171
    move-result-object v0

    .line 172
    iput-object v0, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 174
    :goto_1
    new-instance v6, Lcom/bumptech/glide/manager/l;

    .line 176
    iget-object v0, p0, Lcom/bumptech/glide/c;->m:Lcom/bumptech/glide/manager/l$b;

    .line 178
    invoke-direct {v6, v0}, Lcom/bumptech/glide/manager/l;-><init>(Lcom/bumptech/glide/manager/l$b;)V

    .line 181
    new-instance v0, Lcom/bumptech/glide/b;

    .line 183
    iget-object v2, p0, Lcom/bumptech/glide/c;->b:Lcom/bumptech/glide/load/engine/k;

    .line 185
    iget-object v3, p0, Lcom/bumptech/glide/c;->e:Lcom/bumptech/glide/load/engine/cache/j;

    .line 187
    iget-object v4, p0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 189
    iget-object v5, p0, Lcom/bumptech/glide/c;->d:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 191
    iget-object v7, p0, Lcom/bumptech/glide/c;->j:Lcom/bumptech/glide/manager/d;

    .line 193
    iget v8, p0, Lcom/bumptech/glide/c;->k:I

    .line 195
    iget-object v9, p0, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/b$a;

    .line 197
    iget-object v10, p0, Lcom/bumptech/glide/c;->a:Ljava/util/Map;

    .line 199
    iget-object v11, p0, Lcom/bumptech/glide/c;->p:Ljava/util/List;

    .line 201
    iget-boolean v12, p0, Lcom/bumptech/glide/c;->q:Z

    .line 203
    iget-boolean v13, p0, Lcom/bumptech/glide/c;->r:Z

    .line 205
    invoke-direct/range {v0 .. v13}, Lcom/bumptech/glide/b;-><init>(Landroid/content/Context;Lcom/bumptech/glide/load/engine/k;Lcom/bumptech/glide/load/engine/cache/j;Lcom/bumptech/glide/load/engine/bitmap_recycle/e;Lcom/bumptech/glide/load/engine/bitmap_recycle/b;Lcom/bumptech/glide/manager/l;Lcom/bumptech/glide/manager/d;ILcom/bumptech/glide/b$a;Ljava/util/Map;Ljava/util/List;ZZ)V

    .line 208
    return-object v0
.end method

.method public c(Lcom/bumptech/glide/load/engine/executor/a;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/executor/a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->n:Lcom/bumptech/glide/load/engine/executor/a;

    .line 3
    return-object p0
.end method

.method public d(Lcom/bumptech/glide/load/engine/bitmap_recycle/b;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/bitmap_recycle/b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->d:Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 3
    return-object p0
.end method

.method public e(Lcom/bumptech/glide/load/engine/bitmap_recycle/e;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/bitmap_recycle/e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/load/engine/bitmap_recycle/e;

    .line 3
    return-object p0
.end method

.method public f(Lcom/bumptech/glide/manager/d;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/manager/d;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->j:Lcom/bumptech/glide/manager/d;

    .line 3
    return-object p0
.end method

.method public g(Lcom/bumptech/glide/b$a;)Lcom/bumptech/glide/c;
    .locals 1
    .param p1    # Lcom/bumptech/glide/b$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Argument must not be null"

    .line 3
    invoke-static {p1, v0}, Lcom/bumptech/glide/util/k;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/b$a;

    .line 8
    return-object p0
.end method

.method public h(Lcom/bumptech/glide/request/h;)Lcom/bumptech/glide/c;
    .locals 1
    .param p1    # Lcom/bumptech/glide/request/h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/c$b;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/bumptech/glide/c$b;-><init>(Lcom/bumptech/glide/c;Lcom/bumptech/glide/request/h;)V

    .line 6
    iput-object v0, p0, Lcom/bumptech/glide/c;->l:Lcom/bumptech/glide/b$a;

    .line 8
    return-object p0
.end method

.method public i(Ljava/lang/Class;Lcom/bumptech/glide/l;)Lcom/bumptech/glide/c;
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/l;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/bumptech/glide/l<",
            "*TT;>;)",
            "Lcom/bumptech/glide/c;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/c;->a:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    return-object p0
.end method

.method public j(Lcom/bumptech/glide/load/engine/cache/a$a;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/cache/a$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->h:Lcom/bumptech/glide/load/engine/cache/a$a;

    .line 3
    return-object p0
.end method

.method public k(Lcom/bumptech/glide/load/engine/executor/a;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/executor/a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->g:Lcom/bumptech/glide/load/engine/executor/a;

    .line 3
    return-object p0
.end method

.method l(Lcom/bumptech/glide/load/engine/k;)Lcom/bumptech/glide/c;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->b:Lcom/bumptech/glide/load/engine/k;

    .line 3
    return-object p0
.end method

.method public m(Z)Lcom/bumptech/glide/c;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/os/b;->i()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    iput-boolean p1, p0, Lcom/bumptech/glide/c;->r:Z

    .line 10
    return-object p0
.end method

.method public n(Z)Lcom/bumptech/glide/c;
    .locals 0
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/bumptech/glide/c;->o:Z

    .line 3
    return-object p0
.end method

.method public o(I)Lcom/bumptech/glide/c;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    if-lt p1, v0, :cond_0

    .line 4
    const/4 v0, 0x6

    .line 5
    if-gt p1, v0, :cond_0

    .line 7
    iput p1, p0, Lcom/bumptech/glide/c;->k:I

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    const-string v0, "Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR"

    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    throw p1
.end method

.method public p(Z)Lcom/bumptech/glide/c;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/bumptech/glide/c;->q:Z

    .line 3
    return-object p0
.end method

.method public q(Lcom/bumptech/glide/load/engine/cache/j;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/cache/j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->e:Lcom/bumptech/glide/load/engine/cache/j;

    .line 3
    return-object p0
.end method

.method public r(Lcom/bumptech/glide/load/engine/cache/l$a;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/cache/l$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/bumptech/glide/load/engine/cache/l$a;->a()Lcom/bumptech/glide/load/engine/cache/l;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 7
    return-object p0
.end method

.method public s(Lcom/bumptech/glide/load/engine/cache/l;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/cache/l;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->i:Lcom/bumptech/glide/load/engine/cache/l;

    .line 3
    return-object p0
.end method

.method t(Lcom/bumptech/glide/manager/l$b;)V
    .locals 0
    .param p1    # Lcom/bumptech/glide/manager/l$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->m:Lcom/bumptech/glide/manager/l$b;

    .line 3
    return-void
.end method

.method public u(Lcom/bumptech/glide/load/engine/executor/a;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/executor/a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->f:Lcom/bumptech/glide/load/engine/executor/a;

    .line 3
    return-object p0
.end method

.method public v(Lcom/bumptech/glide/load/engine/executor/a;)Lcom/bumptech/glide/c;
    .locals 0
    .param p1    # Lcom/bumptech/glide/load/engine/executor/a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/c;->f:Lcom/bumptech/glide/load/engine/executor/a;

    .line 3
    return-object p0
.end method
