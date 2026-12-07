.class Lcom/qiniu/android/http/request/a;
.super Ljava/lang/Object;
.source "HttpRegionRequest.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/http/request/a$b;
    }
.end annotation


# instance fields
.field private final a:Lcom/qiniu/android/storage/c;

.field private final b:Lcom/qiniu/android/storage/a0;

.field private final c:Lcom/qiniu/android/storage/t;

.field private final d:Lcom/qiniu/android/http/request/d;

.field private final e:Lcom/qiniu/android/http/request/h;

.field private f:Lcom/qiniu/android/http/request/i;

.field private g:Lcom/qiniu/android/http/request/b;

.field private h:Lcom/qiniu/android/http/request/e;

.field private i:Lcom/qiniu/android/http/metrics/b;


# direct methods
.method constructor <init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/storage/t;Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/h;Lcom/qiniu/android/http/request/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/qiniu/android/http/request/a;->a:Lcom/qiniu/android/storage/c;

    .line 6
    iput-object p2, p0, Lcom/qiniu/android/http/request/a;->b:Lcom/qiniu/android/storage/a0;

    .line 8
    iput-object p3, p0, Lcom/qiniu/android/http/request/a;->c:Lcom/qiniu/android/storage/t;

    .line 10
    iput-object p4, p0, Lcom/qiniu/android/http/request/a;->d:Lcom/qiniu/android/http/request/d;

    .line 12
    iput-object p5, p0, Lcom/qiniu/android/http/request/a;->e:Lcom/qiniu/android/http/request/h;

    .line 14
    iput-object p6, p0, Lcom/qiniu/android/http/request/a;->f:Lcom/qiniu/android/http/request/i;

    .line 16
    move-object p4, p3

    .line 17
    move-object p3, p2

    .line 18
    move-object p2, p1

    .line 19
    new-instance p1, Lcom/qiniu/android/http/request/b;

    .line 21
    invoke-direct/range {p1 .. p6}, Lcom/qiniu/android/http/request/b;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/storage/t;Lcom/qiniu/android/http/request/h;Lcom/qiniu/android/http/request/i;)V

    .line 24
    iput-object p1, p0, Lcom/qiniu/android/http/request/a;->g:Lcom/qiniu/android/http/request/b;

    .line 26
    return-void
.end method

.method static bridge synthetic a(Lcom/qiniu/android/http/request/a;)Lcom/qiniu/android/storage/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/a;->a:Lcom/qiniu/android/storage/c;

    .line 3
    return-object p0
.end method

.method static bridge synthetic b(Lcom/qiniu/android/http/request/a;)Lcom/qiniu/android/http/request/d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/a;->d:Lcom/qiniu/android/http/request/d;

    .line 3
    return-object p0
.end method

.method static bridge synthetic c(Lcom/qiniu/android/http/request/a;)Lcom/qiniu/android/http/metrics/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/qiniu/android/http/request/a;->i:Lcom/qiniu/android/http/metrics/b;

    .line 3
    return-object p0
.end method

.method static bridge synthetic d(Lcom/qiniu/android/http/request/a;Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/a$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qiniu/android/http/request/a;->g(Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/a$b;)V

    .line 4
    return-void
.end method

.method static bridge synthetic e(Lcom/qiniu/android/http/request/a;Lcom/qiniu/android/http/e;)Lcom/qiniu/android/http/request/e;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/qiniu/android/http/request/a;->i(Lcom/qiniu/android/http/e;)Lcom/qiniu/android/http/request/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static bridge synthetic f(Lcom/qiniu/android/http/request/a;Lcom/qiniu/android/http/request/e;Ljava/lang/String;Z[BLjava/util/Map;Ljava/lang/String;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Lcom/qiniu/android/http/request/a;->j(Lcom/qiniu/android/http/request/e;Ljava/lang/String;Z[BLjava/util/Map;Ljava/lang/String;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 4
    return-void
.end method

.method private g(Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/a$b;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/a;->i:Lcom/qiniu/android/http/metrics/b;

    .line 3
    invoke-virtual {v0}, Lcom/qiniu/android/http/metrics/a;->a()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lcom/qiniu/android/http/request/a;->g:Lcom/qiniu/android/http/request/b;

    .line 9
    if-eqz p3, :cond_0

    .line 11
    iget-object v0, p0, Lcom/qiniu/android/http/request/a;->i:Lcom/qiniu/android/http/metrics/b;

    .line 13
    invoke-interface {p3, p1, v0, p2}, Lcom/qiniu/android/http/request/a$b;->a(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;)V

    .line 16
    :cond_0
    return-void
.end method

.method private i(Lcom/qiniu/android/http/e;)Lcom/qiniu/android/http/request/e;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/a;->f:Lcom/qiniu/android/http/request/i;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/qiniu/android/http/e;->w()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/qiniu/android/http/request/a;->f:Lcom/qiniu/android/http/request/i;

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, v1}, Lcom/qiniu/android/http/request/i;->f(Z)V

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/http/request/a;->d:Lcom/qiniu/android/http/request/d;

    .line 21
    iget-object v1, p0, Lcom/qiniu/android/http/request/a;->f:Lcom/qiniu/android/http/request/i;

    .line 23
    iget-object v2, p0, Lcom/qiniu/android/http/request/a;->h:Lcom/qiniu/android/http/request/e;

    .line 25
    invoke-interface {v0, v1, p1, v2}, Lcom/qiniu/android/http/request/d;->e(Lcom/qiniu/android/http/request/i;Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/request/e;)Lcom/qiniu/android/http/request/e;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method private j(Lcom/qiniu/android/http/request/e;Ljava/lang/String;Z[BLjava/util/Map;Ljava/lang/String;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/qiniu/android/http/request/e;",
            "Ljava/lang/String;",
            "Z[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Li8/c;",
            "Li8/b;",
            "Lcom/qiniu/android/http/request/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_3

    .line 3
    invoke-virtual {p1}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/qiniu/android/utils/w;->d(Ljava/lang/String;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto/16 :goto_1

    .line 15
    :cond_0
    iput-object p1, p0, Lcom/qiniu/android/http/request/a;->h:Lcom/qiniu/android/http/request/e;

    .line 17
    invoke-virtual {p1}, Lcom/qiniu/android/http/request/e;->a()Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    iget-object v3, p0, Lcom/qiniu/android/http/request/a;->a:Lcom/qiniu/android/storage/c;

    .line 23
    iget-object v3, v3, Lcom/qiniu/android/storage/c;->r:Lcom/qiniu/android/http/f;

    .line 25
    if-eqz v3, :cond_1

    .line 27
    invoke-interface {v3, v0}, Lcom/qiniu/android/http/f;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    move-result-object v0

    .line 31
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 33
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    iget-object v4, p0, Lcom/qiniu/android/http/request/a;->a:Lcom/qiniu/android/storage/c;

    .line 38
    iget-boolean v4, v4, Lcom/qiniu/android/storage/c;->i:Z

    .line 40
    invoke-static {v0, v4}, Lcom/qiniu/android/utils/y;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    if-eqz p2, :cond_2

    .line 49
    move-object v4, p2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const-string v4, ""

    .line 53
    :goto_0
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object v6

    .line 60
    new-instance v5, Lcom/qiniu/android/http/request/f;

    .line 62
    iget-object v3, p0, Lcom/qiniu/android/http/request/a;->a:Lcom/qiniu/android/storage/c;

    .line 64
    iget v10, v3, Lcom/qiniu/android/storage/c;->f:I

    .line 66
    iget v11, v3, Lcom/qiniu/android/storage/c;->g:I

    .line 68
    iget v12, v3, Lcom/qiniu/android/storage/c;->h:I

    .line 70
    move-object/from16 v9, p4

    .line 72
    move-object/from16 v8, p5

    .line 74
    move-object/from16 v7, p6

    .line 76
    invoke-direct/range {v5 .. v12}, Lcom/qiniu/android/http/request/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[BIII)V

    .line 79
    invoke-virtual {v5, v0}, Lcom/qiniu/android/http/request/f;->d(Ljava/lang/String;)V

    .line 82
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    const-string v3, "key:"

    .line 86
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    iget-object v4, p0, Lcom/qiniu/android/http/request/a;->e:Lcom/qiniu/android/http/request/h;

    .line 91
    iget-object v4, v4, Lcom/qiniu/android/http/request/h;->c:Ljava/lang/String;

    .line 93
    invoke-static {v4}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    const-string v4, " url:"

    .line 102
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    invoke-static {v6}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0}, Lcom/qiniu/android/utils/q;->k(Ljava/lang/String;)I

    .line 119
    new-instance v0, Ljava/lang/StringBuilder;

    .line 121
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    iget-object v3, p0, Lcom/qiniu/android/http/request/a;->e:Lcom/qiniu/android/http/request/h;

    .line 126
    iget-object v3, v3, Lcom/qiniu/android/http/request/h;->c:Ljava/lang/String;

    .line 128
    invoke-static {v3}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    const-string v3, " headers:"

    .line 137
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    iget-object v3, v5, Lcom/qiniu/android/http/request/f;->c:Ljava/util/Map;

    .line 142
    invoke-static {v3}, Lcom/qiniu/android/utils/w;->k(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    move-result-object v0

    .line 153
    invoke-static {v0}, Lcom/qiniu/android/utils/q;->k(Ljava/lang/String;)I

    .line 156
    iget-object v11, p0, Lcom/qiniu/android/http/request/a;->g:Lcom/qiniu/android/http/request/b;

    .line 158
    new-instance v6, Lcom/qiniu/android/http/request/a$a;

    .line 160
    move-object v1, p0

    .line 161
    move-object v2, p1

    .line 162
    move-object v4, p2

    .line 163
    move-object/from16 v7, p5

    .line 165
    move-object/from16 v8, p6

    .line 167
    move-object/from16 v3, p7

    .line 169
    move-object/from16 v9, p8

    .line 171
    move-object/from16 v10, p9

    .line 173
    move-object v0, v6

    .line 174
    move-object v6, v5

    .line 175
    move/from16 v5, p3

    .line 177
    invoke-direct/range {v0 .. v10}, Lcom/qiniu/android/http/request/a$a;-><init>(Lcom/qiniu/android/http/request/a;Lcom/qiniu/android/http/request/e;Li8/c;Ljava/lang/String;ZLcom/qiniu/android/http/request/f;Ljava/util/Map;Ljava/lang/String;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 180
    move-object v4, v3

    .line 181
    move v3, v5

    .line 182
    move-object v1, v6

    .line 183
    move-object v5, v9

    .line 184
    move-object v6, v0

    .line 185
    move-object v0, v11

    .line 186
    invoke-virtual/range {v0 .. v6}, Lcom/qiniu/android/http/request/b;->p(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V

    .line 189
    return-void

    .line 190
    :cond_3
    :goto_1
    const/16 v0, -0x9

    .line 192
    const-string v1, "server error"

    .line 194
    invoke-static {v0, v1}, Lcom/qiniu/android/http/e;->i(ILjava/lang/String;)Lcom/qiniu/android/http/e;

    .line 197
    move-result-object v0

    .line 198
    const/4 v1, 0x0

    .line 199
    move-object/from16 v10, p9

    .line 201
    invoke-direct {p0, v0, v1, v10}, Lcom/qiniu/android/http/request/a;->g(Lcom/qiniu/android/http/e;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/a$b;)V

    .line 204
    return-void
.end method


# virtual methods
.method h(Ljava/lang/String;ZLjava/util/Map;Li8/c;Lcom/qiniu/android/http/request/a$b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Li8/c;",
            "Lcom/qiniu/android/http/request/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lcom/qiniu/android/http/metrics/b;

    .line 3
    iget-object v2, p0, Lcom/qiniu/android/http/request/a;->d:Lcom/qiniu/android/http/request/d;

    .line 5
    invoke-direct {v1, v2}, Lcom/qiniu/android/http/metrics/b;-><init>(Lcom/qiniu/android/http/request/d;)V

    .line 8
    iput-object v1, p0, Lcom/qiniu/android/http/request/a;->i:Lcom/qiniu/android/http/metrics/b;

    .line 10
    invoke-virtual {v1}, Lcom/qiniu/android/http/metrics/a;->c()V

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {p0, v1}, Lcom/qiniu/android/http/request/a;->i(Lcom/qiniu/android/http/e;)Lcom/qiniu/android/http/request/e;

    .line 17
    move-result-object v1

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const-string v6, "GET"

    .line 22
    move-object v0, p0

    .line 23
    move-object v2, p1

    .line 24
    move v3, p2

    .line 25
    move-object v5, p3

    .line 26
    move-object v7, p4

    .line 27
    move-object v9, p5

    .line 28
    invoke-direct/range {v0 .. v9}, Lcom/qiniu/android/http/request/a;->j(Lcom/qiniu/android/http/request/e;Ljava/lang/String;Z[BLjava/util/Map;Ljava/lang/String;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 31
    return-void
.end method

.method k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Li8/c;",
            "Li8/b;",
            "Lcom/qiniu/android/http/request/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lcom/qiniu/android/http/metrics/b;

    .line 3
    iget-object v2, p0, Lcom/qiniu/android/http/request/a;->d:Lcom/qiniu/android/http/request/d;

    .line 5
    invoke-direct {v1, v2}, Lcom/qiniu/android/http/metrics/b;-><init>(Lcom/qiniu/android/http/request/d;)V

    .line 8
    iput-object v1, p0, Lcom/qiniu/android/http/request/a;->i:Lcom/qiniu/android/http/metrics/b;

    .line 10
    invoke-virtual {v1}, Lcom/qiniu/android/http/metrics/a;->c()V

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {p0, v1}, Lcom/qiniu/android/http/request/a;->i(Lcom/qiniu/android/http/e;)Lcom/qiniu/android/http/request/e;

    .line 17
    move-result-object v1

    .line 18
    const-string v6, "POST"

    .line 20
    move-object v0, p0

    .line 21
    move-object v2, p1

    .line 22
    move v3, p2

    .line 23
    move-object v4, p3

    .line 24
    move-object v5, p4

    .line 25
    move-object v7, p5

    .line 26
    move-object/from16 v8, p6

    .line 28
    move-object/from16 v9, p7

    .line 30
    invoke-direct/range {v0 .. v9}, Lcom/qiniu/android/http/request/a;->j(Lcom/qiniu/android/http/request/e;Ljava/lang/String;Z[BLjava/util/Map;Ljava/lang/String;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 33
    return-void
.end method

.method l(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Li8/c;",
            "Li8/b;",
            "Lcom/qiniu/android/http/request/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lcom/qiniu/android/http/metrics/b;

    .line 3
    iget-object v2, p0, Lcom/qiniu/android/http/request/a;->d:Lcom/qiniu/android/http/request/d;

    .line 5
    invoke-direct {v1, v2}, Lcom/qiniu/android/http/metrics/b;-><init>(Lcom/qiniu/android/http/request/d;)V

    .line 8
    iput-object v1, p0, Lcom/qiniu/android/http/request/a;->i:Lcom/qiniu/android/http/metrics/b;

    .line 10
    invoke-virtual {v1}, Lcom/qiniu/android/http/metrics/a;->c()V

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {p0, v1}, Lcom/qiniu/android/http/request/a;->i(Lcom/qiniu/android/http/e;)Lcom/qiniu/android/http/request/e;

    .line 17
    move-result-object v1

    .line 18
    const-string v6, "PUT"

    .line 20
    move-object v0, p0

    .line 21
    move-object v2, p1

    .line 22
    move v3, p2

    .line 23
    move-object v4, p3

    .line 24
    move-object v5, p4

    .line 25
    move-object v7, p5

    .line 26
    move-object/from16 v8, p6

    .line 28
    move-object/from16 v9, p7

    .line 30
    invoke-direct/range {v0 .. v9}, Lcom/qiniu/android/http/request/a;->j(Lcom/qiniu/android/http/request/e;Ljava/lang/String;Z[BLjava/util/Map;Ljava/lang/String;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 33
    return-void
.end method
