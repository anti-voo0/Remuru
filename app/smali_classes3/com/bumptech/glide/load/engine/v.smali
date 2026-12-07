.class Lcom/bumptech/glide/load/engine/v;
.super Ljava/lang/Object;
.source "ResourceCacheGenerator.java"

# interfaces
.implements Lcom/bumptech/glide/load/engine/f;
.implements Lcom/bumptech/glide/load/data/d$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/load/engine/f;",
        "Lcom/bumptech/glide/load/data/d$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lcom/bumptech/glide/load/engine/f$a;

.field private final b:Lcom/bumptech/glide/load/engine/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/engine/g<",
            "*>;"
        }
    .end annotation
.end field

.field private c:I

.field private d:I

.field private e:Lcom/bumptech/glide/load/f;

.field private f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/bumptech/glide/load/model/n<",
            "Ljava/io/File;",
            "*>;>;"
        }
    .end annotation
.end field

.field private g:I

.field private volatile h:Lcom/bumptech/glide/load/model/n$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/load/model/n$a<",
            "*>;"
        }
    .end annotation
.end field

.field private i:Ljava/io/File;

.field private j:Lcom/bumptech/glide/load/engine/w;


# direct methods
.method constructor <init>(Lcom/bumptech/glide/load/engine/g;Lcom/bumptech/glide/load/engine/f$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/load/engine/g<",
            "*>;",
            "Lcom/bumptech/glide/load/engine/f$a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/bumptech/glide/load/engine/v;->d:I

    .line 7
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 9
    iput-object p2, p0, Lcom/bumptech/glide/load/engine/v;->a:Lcom/bumptech/glide/load/engine/f$a;

    .line 11
    return-void
.end method

.method private b()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/bumptech/glide/load/engine/v;->g:I

    .line 3
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->f:Ljava/util/List;

    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method


# virtual methods
.method public a()Z
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 3
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/g;->c()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto/16 :goto_3

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 18
    invoke-virtual {v1}, Lcom/bumptech/glide/load/engine/g;->m()Ljava/util/List;

    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_2

    .line 28
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 30
    invoke-virtual {v0}, Lcom/bumptech/glide/load/engine/g;->q()Ljava/lang/Class;

    .line 33
    move-result-object v0

    .line 34
    const-class v1, Ljava/io/File;

    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    goto/16 :goto_3

    .line 44
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    const-string v2, "Failed to find any load path from "

    .line 50
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    iget-object v2, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 55
    invoke-virtual {v2}, Lcom/bumptech/glide/load/engine/g;->i()Ljava/lang/Class;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    const-string v2, " to "

    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    iget-object v2, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 69
    invoke-virtual {v2}, Lcom/bumptech/glide/load/engine/g;->q()Ljava/lang/Class;

    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    move-result-object v1

    .line 80
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    throw v0

    .line 84
    :cond_2
    :goto_0
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->f:Ljava/util/List;

    .line 86
    const/4 v4, 0x1

    .line 87
    if-eqz v3, :cond_6

    .line 89
    invoke-direct {p0}, Lcom/bumptech/glide/load/engine/v;->b()Z

    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_3

    .line 95
    goto :goto_2

    .line 96
    :cond_3
    const/4 v0, 0x0

    .line 97
    iput-object v0, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 99
    :cond_4
    :goto_1
    if-nez v2, :cond_5

    .line 101
    invoke-direct {p0}, Lcom/bumptech/glide/load/engine/v;->b()Z

    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_5

    .line 107
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->f:Ljava/util/List;

    .line 109
    iget v1, p0, Lcom/bumptech/glide/load/engine/v;->g:I

    .line 111
    add-int/lit8 v3, v1, 0x1

    .line 113
    iput v3, p0, Lcom/bumptech/glide/load/engine/v;->g:I

    .line 115
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lcom/bumptech/glide/load/model/n;

    .line 121
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->i:Ljava/io/File;

    .line 123
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 125
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->s()I

    .line 128
    move-result v3

    .line 129
    iget-object v5, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 131
    invoke-virtual {v5}, Lcom/bumptech/glide/load/engine/g;->f()I

    .line 134
    move-result v5

    .line 135
    iget-object v6, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 137
    invoke-virtual {v6}, Lcom/bumptech/glide/load/engine/g;->k()Lcom/bumptech/glide/load/i;

    .line 140
    move-result-object v6

    .line 141
    invoke-interface {v0, v1, v3, v5, v6}, Lcom/bumptech/glide/load/model/n;->a(Ljava/lang/Object;IILcom/bumptech/glide/load/i;)Lcom/bumptech/glide/load/model/n$a;

    .line 144
    move-result-object v0

    .line 145
    iput-object v0, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 147
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 149
    if-eqz v0, :cond_4

    .line 151
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 153
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 155
    iget-object v1, v1, Lcom/bumptech/glide/load/model/n$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 157
    invoke-interface {v1}, Lcom/bumptech/glide/load/data/d;->a()Ljava/lang/Class;

    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/load/engine/g;->t(Ljava/lang/Class;)Z

    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_4

    .line 167
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 169
    iget-object v0, v0, Lcom/bumptech/glide/load/model/n$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 171
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 173
    invoke-virtual {v1}, Lcom/bumptech/glide/load/engine/g;->l()Lcom/bumptech/glide/h;

    .line 176
    move-result-object v1

    .line 177
    invoke-interface {v0, v1, p0}, Lcom/bumptech/glide/load/data/d;->d(Lcom/bumptech/glide/h;Lcom/bumptech/glide/load/data/d$a;)V

    .line 180
    move v2, v4

    .line 181
    goto :goto_1

    .line 182
    :cond_5
    return v2

    .line 183
    :cond_6
    :goto_2
    iget v3, p0, Lcom/bumptech/glide/load/engine/v;->d:I

    .line 185
    add-int/2addr v3, v4

    .line 186
    iput v3, p0, Lcom/bumptech/glide/load/engine/v;->d:I

    .line 188
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 191
    move-result v5

    .line 192
    if-lt v3, v5, :cond_8

    .line 194
    iget v3, p0, Lcom/bumptech/glide/load/engine/v;->c:I

    .line 196
    add-int/2addr v3, v4

    .line 197
    iput v3, p0, Lcom/bumptech/glide/load/engine/v;->c:I

    .line 199
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 202
    move-result v4

    .line 203
    if-lt v3, v4, :cond_7

    .line 205
    :goto_3
    return v2

    .line 206
    :cond_7
    iput v2, p0, Lcom/bumptech/glide/load/engine/v;->d:I

    .line 208
    :cond_8
    iget v3, p0, Lcom/bumptech/glide/load/engine/v;->c:I

    .line 210
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 213
    move-result-object v3

    .line 214
    move-object v6, v3

    .line 215
    check-cast v6, Lcom/bumptech/glide/load/f;

    .line 217
    iget v3, p0, Lcom/bumptech/glide/load/engine/v;->d:I

    .line 219
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    move-result-object v3

    .line 223
    move-object v11, v3

    .line 224
    check-cast v11, Ljava/lang/Class;

    .line 226
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 228
    invoke-virtual {v3, v11}, Lcom/bumptech/glide/load/engine/g;->r(Ljava/lang/Class;)Lcom/bumptech/glide/load/m;

    .line 231
    move-result-object v10

    .line 232
    new-instance v4, Lcom/bumptech/glide/load/engine/w;

    .line 234
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 236
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->b()Lcom/bumptech/glide/load/engine/bitmap_recycle/b;

    .line 239
    move-result-object v5

    .line 240
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 242
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->o()Lcom/bumptech/glide/load/f;

    .line 245
    move-result-object v7

    .line 246
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 248
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->s()I

    .line 251
    move-result v8

    .line 252
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 254
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->f()I

    .line 257
    move-result v9

    .line 258
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 260
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->k()Lcom/bumptech/glide/load/i;

    .line 263
    move-result-object v12

    .line 264
    invoke-direct/range {v4 .. v12}, Lcom/bumptech/glide/load/engine/w;-><init>(Lcom/bumptech/glide/load/engine/bitmap_recycle/b;Lcom/bumptech/glide/load/f;Lcom/bumptech/glide/load/f;IILcom/bumptech/glide/load/m;Ljava/lang/Class;Lcom/bumptech/glide/load/i;)V

    .line 267
    iput-object v4, p0, Lcom/bumptech/glide/load/engine/v;->j:Lcom/bumptech/glide/load/engine/w;

    .line 269
    iget-object v3, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 271
    invoke-virtual {v3}, Lcom/bumptech/glide/load/engine/g;->d()Lcom/bumptech/glide/load/engine/cache/a;

    .line 274
    move-result-object v3

    .line 275
    iget-object v4, p0, Lcom/bumptech/glide/load/engine/v;->j:Lcom/bumptech/glide/load/engine/w;

    .line 277
    invoke-interface {v3, v4}, Lcom/bumptech/glide/load/engine/cache/a;->b(Lcom/bumptech/glide/load/f;)Ljava/io/File;

    .line 280
    move-result-object v3

    .line 281
    iput-object v3, p0, Lcom/bumptech/glide/load/engine/v;->i:Ljava/io/File;

    .line 283
    if-eqz v3, :cond_2

    .line 285
    iput-object v6, p0, Lcom/bumptech/glide/load/engine/v;->e:Lcom/bumptech/glide/load/f;

    .line 287
    iget-object v4, p0, Lcom/bumptech/glide/load/engine/v;->b:Lcom/bumptech/glide/load/engine/g;

    .line 289
    invoke-virtual {v4, v3}, Lcom/bumptech/glide/load/engine/g;->j(Ljava/io/File;)Ljava/util/List;

    .line 292
    move-result-object v3

    .line 293
    iput-object v3, p0, Lcom/bumptech/glide/load/engine/v;->f:Ljava/util/List;

    .line 295
    iput v2, p0, Lcom/bumptech/glide/load/engine/v;->g:I

    .line 297
    goto/16 :goto_0
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Lcom/bumptech/glide/load/model/n$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 7
    invoke-interface {v0}, Lcom/bumptech/glide/load/data/d;->cancel()V

    .line 10
    :cond_0
    return-void
.end method

.method public e(Ljava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->a:Lcom/bumptech/glide/load/engine/f$a;

    .line 3
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->e:Lcom/bumptech/glide/load/f;

    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 7
    iget-object v3, v2, Lcom/bumptech/glide/load/model/n$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 9
    sget-object v4, Lcom/bumptech/glide/load/a;->RESOURCE_DISK_CACHE:Lcom/bumptech/glide/load/a;

    .line 11
    iget-object v5, p0, Lcom/bumptech/glide/load/engine/v;->j:Lcom/bumptech/glide/load/engine/w;

    .line 13
    move-object v2, p1

    .line 14
    invoke-interface/range {v0 .. v5}, Lcom/bumptech/glide/load/engine/f$a;->d(Lcom/bumptech/glide/load/f;Ljava/lang/Object;Lcom/bumptech/glide/load/data/d;Lcom/bumptech/glide/load/a;Lcom/bumptech/glide/load/f;)V

    .line 17
    return-void
.end method

.method public f(Ljava/lang/Exception;)V
    .locals 4
    .param p1    # Ljava/lang/Exception;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/engine/v;->a:Lcom/bumptech/glide/load/engine/f$a;

    .line 3
    iget-object v1, p0, Lcom/bumptech/glide/load/engine/v;->j:Lcom/bumptech/glide/load/engine/w;

    .line 5
    iget-object v2, p0, Lcom/bumptech/glide/load/engine/v;->h:Lcom/bumptech/glide/load/model/n$a;

    .line 7
    iget-object v2, v2, Lcom/bumptech/glide/load/model/n$a;->c:Lcom/bumptech/glide/load/data/d;

    .line 9
    sget-object v3, Lcom/bumptech/glide/load/a;->RESOURCE_DISK_CACHE:Lcom/bumptech/glide/load/a;

    .line 11
    invoke-interface {v0, v1, p1, v2, v3}, Lcom/bumptech/glide/load/engine/f$a;->b(Lcom/bumptech/glide/load/f;Ljava/lang/Exception;Lcom/bumptech/glide/load/data/d;Lcom/bumptech/glide/load/a;)V

    .line 14
    return-void
.end method
