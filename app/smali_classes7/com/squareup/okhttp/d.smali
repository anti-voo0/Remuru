.class public final Lcom/squareup/okhttp/d;
.super Ljava/lang/Object;
.source "CacheControl.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/okhttp/d$b;
    }
.end annotation


# static fields
.field public static final m:Lcom/squareup/okhttp/d;

.field public static final n:Lcom/squareup/okhttp/d;


# instance fields
.field private final a:Z

.field private final b:Z

.field private final c:I

.field private final d:I

.field private final e:Z

.field private final f:Z

.field private final g:Z

.field private final h:I

.field private final i:I

.field private final j:Z

.field private final k:Z

.field l:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/squareup/okhttp/d$b;

    .line 3
    invoke-direct {v0}, Lcom/squareup/okhttp/d$b;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lcom/squareup/okhttp/d$b;->a:Z

    .line 9
    invoke-virtual {v0}, Lcom/squareup/okhttp/d$b;->a()Lcom/squareup/okhttp/d;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/squareup/okhttp/d;->m:Lcom/squareup/okhttp/d;

    .line 15
    new-instance v0, Lcom/squareup/okhttp/d$b;

    .line 17
    invoke-direct {v0}, Lcom/squareup/okhttp/d$b;-><init>()V

    .line 20
    iput-boolean v1, v0, Lcom/squareup/okhttp/d$b;->f:Z

    .line 22
    const v1, 0x7fffffff

    .line 25
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 27
    invoke-virtual {v0, v1, v2}, Lcom/squareup/okhttp/d$b;->c(ILjava/util/concurrent/TimeUnit;)Lcom/squareup/okhttp/d$b;

    .line 30
    invoke-virtual {v0}, Lcom/squareup/okhttp/d$b;->a()Lcom/squareup/okhttp/d;

    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/squareup/okhttp/d;->n:Lcom/squareup/okhttp/d;

    .line 36
    return-void
.end method

.method private constructor <init>(Lcom/squareup/okhttp/d$b;)V
    .locals 1

    .prologue
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iget-boolean v0, p1, Lcom/squareup/okhttp/d$b;->a:Z

    iput-boolean v0, p0, Lcom/squareup/okhttp/d;->a:Z

    .line 17
    iget-boolean v0, p1, Lcom/squareup/okhttp/d$b;->b:Z

    iput-boolean v0, p0, Lcom/squareup/okhttp/d;->b:Z

    .line 18
    iget v0, p1, Lcom/squareup/okhttp/d$b;->c:I

    iput v0, p0, Lcom/squareup/okhttp/d;->c:I

    const/4 v0, -0x1

    .line 19
    iput v0, p0, Lcom/squareup/okhttp/d;->d:I

    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lcom/squareup/okhttp/d;->e:Z

    .line 21
    iput-boolean v0, p0, Lcom/squareup/okhttp/d;->f:Z

    .line 22
    iput-boolean v0, p0, Lcom/squareup/okhttp/d;->g:Z

    .line 23
    iget v0, p1, Lcom/squareup/okhttp/d$b;->d:I

    iput v0, p0, Lcom/squareup/okhttp/d;->h:I

    .line 24
    iget v0, p1, Lcom/squareup/okhttp/d$b;->e:I

    iput v0, p0, Lcom/squareup/okhttp/d;->i:I

    .line 25
    iget-boolean v0, p1, Lcom/squareup/okhttp/d$b;->f:Z

    iput-boolean v0, p0, Lcom/squareup/okhttp/d;->j:Z

    .line 26
    iget-boolean p1, p1, Lcom/squareup/okhttp/d$b;->g:Z

    iput-boolean p1, p0, Lcom/squareup/okhttp/d;->k:Z

    return-void
.end method

.method synthetic constructor <init>(Lcom/squareup/okhttp/d$b;Lcom/squareup/okhttp/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/squareup/okhttp/d;-><init>(Lcom/squareup/okhttp/d$b;)V

    return-void
.end method

.method private constructor <init>(ZZIIZZZIIZZLjava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/squareup/okhttp/d;->a:Z

    .line 4
    iput-boolean p2, p0, Lcom/squareup/okhttp/d;->b:Z

    .line 5
    iput p3, p0, Lcom/squareup/okhttp/d;->c:I

    .line 6
    iput p4, p0, Lcom/squareup/okhttp/d;->d:I

    .line 7
    iput-boolean p5, p0, Lcom/squareup/okhttp/d;->e:Z

    .line 8
    iput-boolean p6, p0, Lcom/squareup/okhttp/d;->f:Z

    .line 9
    iput-boolean p7, p0, Lcom/squareup/okhttp/d;->g:Z

    .line 10
    iput p8, p0, Lcom/squareup/okhttp/d;->h:I

    .line 11
    iput p9, p0, Lcom/squareup/okhttp/d;->i:I

    .line 12
    iput-boolean p10, p0, Lcom/squareup/okhttp/d;->j:Z

    .line 13
    iput-boolean p11, p0, Lcom/squareup/okhttp/d;->k:Z

    .line 14
    iput-object p12, p0, Lcom/squareup/okhttp/d;->l:Ljava/lang/String;

    return-void
.end method

.method private a()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->a:Z

    .line 8
    if-eqz v1, :cond_0

    .line 10
    const-string v1, "no-cache, "

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    :cond_0
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->b:Z

    .line 17
    if-eqz v1, :cond_1

    .line 19
    const-string v1, "no-store, "

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    :cond_1
    iget v1, p0, Lcom/squareup/okhttp/d;->c:I

    .line 26
    const-string v2, ", "

    .line 28
    const/4 v3, -0x1

    .line 29
    if-eq v1, v3, :cond_2

    .line 31
    const-string v1, "max-age="

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    iget v1, p0, Lcom/squareup/okhttp/d;->c:I

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    :cond_2
    iget v1, p0, Lcom/squareup/okhttp/d;->d:I

    .line 46
    if-eq v1, v3, :cond_3

    .line 48
    const-string v1, "s-maxage="

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    iget v1, p0, Lcom/squareup/okhttp/d;->d:I

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    :cond_3
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->e:Z

    .line 63
    if-eqz v1, :cond_4

    .line 65
    const-string v1, "private, "

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    :cond_4
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->f:Z

    .line 72
    if-eqz v1, :cond_5

    .line 74
    const-string v1, "public, "

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    :cond_5
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->g:Z

    .line 81
    if-eqz v1, :cond_6

    .line 83
    const-string v1, "must-revalidate, "

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    :cond_6
    iget v1, p0, Lcom/squareup/okhttp/d;->h:I

    .line 90
    if-eq v1, v3, :cond_7

    .line 92
    const-string v1, "max-stale="

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    iget v1, p0, Lcom/squareup/okhttp/d;->h:I

    .line 99
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    :cond_7
    iget v1, p0, Lcom/squareup/okhttp/d;->i:I

    .line 107
    if-eq v1, v3, :cond_8

    .line 109
    const-string v1, "min-fresh="

    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    iget v1, p0, Lcom/squareup/okhttp/d;->i:I

    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    :cond_8
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->j:Z

    .line 124
    if-eqz v1, :cond_9

    .line 126
    const-string v1, "only-if-cached, "

    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    :cond_9
    iget-boolean v1, p0, Lcom/squareup/okhttp/d;->k:Z

    .line 133
    if-eqz v1, :cond_a

    .line 135
    const-string v1, "no-transform, "

    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    :cond_a
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 143
    move-result v1

    .line 144
    if-nez v1, :cond_b

    .line 146
    const-string v0, ""

    .line 148
    return-object v0

    .line 149
    :cond_b
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 152
    move-result v1

    .line 153
    add-int/lit8 v1, v1, -0x2

    .line 155
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 158
    move-result v2

    .line 159
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    .line 162
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    move-result-object v0

    .line 166
    return-object v0
.end method

.method public static l(Lcom/squareup/okhttp/r;)Lcom/squareup/okhttp/d;
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Lcom/squareup/okhttp/r;->i()I

    .line 6
    move-result v1

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v7, 0x1

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v9, 0x0

    .line 11
    const/4 v10, 0x0

    .line 12
    const/4 v11, -0x1

    .line 13
    const/4 v12, -0x1

    .line 14
    const/4 v13, 0x0

    .line 15
    const/4 v14, 0x0

    .line 16
    const/4 v15, 0x0

    .line 17
    const/16 v16, -0x1

    .line 19
    const/16 v17, -0x1

    .line 21
    const/16 v18, 0x0

    .line 23
    const/16 v19, 0x0

    .line 25
    :goto_0
    if-ge v6, v1, :cond_11

    .line 27
    invoke-virtual {v0, v6}, Lcom/squareup/okhttp/r;->d(I)Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    const/16 v21, 0x1

    .line 33
    invoke-virtual {v0, v6}, Lcom/squareup/okhttp/r;->k(I)Ljava/lang/String;

    .line 36
    move-result-object v4

    .line 37
    const-string v5, "Cache-Control"

    .line 39
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_1

    .line 45
    if-eqz v8, :cond_0

    .line 47
    :goto_1
    const/4 v7, 0x0

    .line 48
    goto :goto_2

    .line 49
    :cond_0
    move-object v8, v4

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    const-string v5, "Pragma"

    .line 53
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_10

    .line 59
    goto :goto_1

    .line 60
    :goto_2
    const/4 v2, 0x0

    .line 61
    :goto_3
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 64
    move-result v5

    .line 65
    if-ge v2, v5, :cond_10

    .line 67
    const-string v5, "=,;"

    .line 69
    invoke-static {v4, v2, v5}, Lcom/squareup/okhttp/internal/http/d;->b(Ljava/lang/String;ILjava/lang/String;)I

    .line 72
    move-result v5

    .line 73
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 84
    move-result v3

    .line 85
    if-eq v5, v3, :cond_4

    .line 87
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 90
    move-result v3

    .line 91
    const/16 v0, 0x2c

    .line 93
    if-eq v3, v0, :cond_4

    .line 95
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 98
    move-result v0

    .line 99
    const/16 v3, 0x3b

    .line 101
    if-ne v0, v3, :cond_2

    .line 103
    goto :goto_4

    .line 104
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 106
    invoke-static {v4, v5}, Lcom/squareup/okhttp/internal/http/d;->c(Ljava/lang/String;I)I

    .line 109
    move-result v0

    .line 110
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 113
    move-result v3

    .line 114
    if-ge v0, v3, :cond_3

    .line 116
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 119
    move-result v3

    .line 120
    const/16 v5, 0x22

    .line 122
    if-ne v3, v5, :cond_3

    .line 124
    add-int/lit8 v0, v0, 0x1

    .line 126
    const-string v3, "\""

    .line 128
    invoke-static {v4, v0, v3}, Lcom/squareup/okhttp/internal/http/d;->b(Ljava/lang/String;ILjava/lang/String;)I

    .line 131
    move-result v3

    .line 132
    invoke-virtual {v4, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 135
    move-result-object v0

    .line 136
    add-int/lit8 v3, v3, 0x1

    .line 138
    goto :goto_5

    .line 139
    :cond_3
    const-string v3, ",;"

    .line 141
    invoke-static {v4, v0, v3}, Lcom/squareup/okhttp/internal/http/d;->b(Ljava/lang/String;ILjava/lang/String;)I

    .line 144
    move-result v3

    .line 145
    invoke-virtual {v4, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 152
    move-result-object v0

    .line 153
    goto :goto_5

    .line 154
    :cond_4
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 156
    move v3, v5

    .line 157
    const/4 v0, 0x0

    .line 158
    :goto_5
    const-string v5, "no-cache"

    .line 160
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 163
    move-result v5

    .line 164
    if-eqz v5, :cond_5

    .line 166
    move/from16 v9, v21

    .line 168
    :goto_6
    const/4 v5, -0x1

    .line 169
    goto/16 :goto_7

    .line 171
    :cond_5
    const-string v5, "no-store"

    .line 173
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 176
    move-result v5

    .line 177
    if-eqz v5, :cond_6

    .line 179
    move/from16 v10, v21

    .line 181
    goto :goto_6

    .line 182
    :cond_6
    const-string v5, "max-age"

    .line 184
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_7

    .line 190
    const/4 v5, -0x1

    .line 191
    invoke-static {v0, v5}, Lcom/squareup/okhttp/internal/http/d;->a(Ljava/lang/String;I)I

    .line 194
    move-result v0

    .line 195
    move v11, v0

    .line 196
    goto/16 :goto_7

    .line 198
    :cond_7
    const-string v5, "s-maxage"

    .line 200
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 203
    move-result v5

    .line 204
    if-eqz v5, :cond_8

    .line 206
    const/4 v5, -0x1

    .line 207
    invoke-static {v0, v5}, Lcom/squareup/okhttp/internal/http/d;->a(Ljava/lang/String;I)I

    .line 210
    move-result v0

    .line 211
    move v12, v0

    .line 212
    goto :goto_7

    .line 213
    :cond_8
    const-string v5, "private"

    .line 215
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 218
    move-result v5

    .line 219
    if-eqz v5, :cond_9

    .line 221
    move/from16 v13, v21

    .line 223
    goto :goto_6

    .line 224
    :cond_9
    const-string v5, "public"

    .line 226
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 229
    move-result v5

    .line 230
    if-eqz v5, :cond_a

    .line 232
    move/from16 v14, v21

    .line 234
    goto :goto_6

    .line 235
    :cond_a
    const-string v5, "must-revalidate"

    .line 237
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 240
    move-result v5

    .line 241
    if-eqz v5, :cond_b

    .line 243
    move/from16 v15, v21

    .line 245
    goto :goto_6

    .line 246
    :cond_b
    const-string v5, "max-stale"

    .line 248
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 251
    move-result v5

    .line 252
    if-eqz v5, :cond_c

    .line 254
    const v2, 0x7fffffff

    .line 257
    invoke-static {v0, v2}, Lcom/squareup/okhttp/internal/http/d;->a(Ljava/lang/String;I)I

    .line 260
    move-result v0

    .line 261
    move/from16 v16, v0

    .line 263
    goto :goto_6

    .line 264
    :cond_c
    const-string v5, "min-fresh"

    .line 266
    invoke-virtual {v5, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 269
    move-result v5

    .line 270
    if-eqz v5, :cond_d

    .line 272
    const/4 v5, -0x1

    .line 273
    invoke-static {v0, v5}, Lcom/squareup/okhttp/internal/http/d;->a(Ljava/lang/String;I)I

    .line 276
    move-result v0

    .line 277
    move/from16 v17, v0

    .line 279
    goto :goto_7

    .line 280
    :cond_d
    const/4 v5, -0x1

    .line 281
    const-string v0, "only-if-cached"

    .line 283
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_e

    .line 289
    move/from16 v18, v21

    .line 291
    goto :goto_7

    .line 292
    :cond_e
    const-string v0, "no-transform"

    .line 294
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_f

    .line 300
    move/from16 v19, v21

    .line 302
    :cond_f
    :goto_7
    move-object/from16 v0, p0

    .line 304
    move v2, v3

    .line 305
    goto/16 :goto_3

    .line 307
    :cond_10
    const/4 v5, -0x1

    .line 308
    add-int/lit8 v6, v6, 0x1

    .line 310
    move-object/from16 v0, p0

    .line 312
    goto/16 :goto_0

    .line 314
    :cond_11
    if-nez v7, :cond_12

    .line 316
    const/16 v20, 0x0

    .line 318
    goto :goto_8

    .line 319
    :cond_12
    move-object/from16 v20, v8

    .line 321
    :goto_8
    new-instance v8, Lcom/squareup/okhttp/d;

    .line 323
    invoke-direct/range {v8 .. v20}, Lcom/squareup/okhttp/d;-><init>(ZZIIZZZIIZZLjava/lang/String;)V

    .line 326
    return-object v8
.end method


# virtual methods
.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->e:Z

    .line 3
    return v0
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->f:Z

    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/squareup/okhttp/d;->c:I

    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/squareup/okhttp/d;->h:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/squareup/okhttp/d;->i:I

    .line 3
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->g:Z

    .line 3
    return v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->a:Z

    .line 3
    return v0
.end method

.method public i()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->b:Z

    .line 3
    return v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->k:Z

    .line 3
    return v0
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/d;->j:Z

    .line 3
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/squareup/okhttp/d;->d:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/d;->l:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/squareup/okhttp/d;->a()Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/squareup/okhttp/d;->l:Ljava/lang/String;

    .line 12
    return-object v0
.end method
