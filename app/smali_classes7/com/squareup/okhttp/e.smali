.class public Lcom/squareup/okhttp/e;
.super Ljava/lang/Object;
.source "Call.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/okhttp/e$b;,
        Lcom/squareup/okhttp/e$c;
    }
.end annotation


# instance fields
.field private final a:Lcom/squareup/okhttp/w;

.field private b:Z

.field volatile c:Z

.field d:Lcom/squareup/okhttp/y;

.field e:Lcom/squareup/okhttp/internal/http/h;


# direct methods
.method protected constructor <init>(Lcom/squareup/okhttp/w;Lcom/squareup/okhttp/y;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Lcom/squareup/okhttp/w;->c()Lcom/squareup/okhttp/w;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 10
    iput-object p2, p0, Lcom/squareup/okhttp/e;->d:Lcom/squareup/okhttp/y;

    .line 12
    return-void
.end method

.method static synthetic a(Lcom/squareup/okhttp/e;Z)Lcom/squareup/okhttp/a0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/squareup/okhttp/e;->i(Z)Lcom/squareup/okhttp/a0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic b(Lcom/squareup/okhttp/e;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/squareup/okhttp/e;->m()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic c(Lcom/squareup/okhttp/e;)Lcom/squareup/okhttp/w;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 3
    return-object p0
.end method

.method private i(Z)Lcom/squareup/okhttp/a0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/squareup/okhttp/e$b;

    .line 3
    iget-object v1, p0, Lcom/squareup/okhttp/e;->d:Lcom/squareup/okhttp/y;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p0, v2, v1, p1}, Lcom/squareup/okhttp/e$b;-><init>(Lcom/squareup/okhttp/e;ILcom/squareup/okhttp/y;Z)V

    .line 9
    invoke-virtual {v0, v1}, Lcom/squareup/okhttp/e$b;->B(Lcom/squareup/okhttp/y;)Lcom/squareup/okhttp/a0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method private m()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/e;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "canceled call"

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "call"

    .line 10
    :goto_0
    iget-object v1, p0, Lcom/squareup/okhttp/e;->d:Lcom/squareup/okhttp/y;

    .line 12
    invoke-virtual {v1}, Lcom/squareup/okhttp/y;->k()Lcom/squareup/okhttp/s;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "/..."

    .line 18
    invoke-virtual {v1, v2}, Lcom/squareup/okhttp/s;->Q(Ljava/lang/String;)Lcom/squareup/okhttp/s;

    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    const-string v0, " to "

    .line 32
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method


# virtual methods
.method public d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/squareup/okhttp/e;->c:Z

    .line 4
    iget-object v0, p0, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->e()V

    .line 11
    :cond_0
    return-void
.end method

.method public e(Lcom/squareup/okhttp/f;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/squareup/okhttp/e;->f(Lcom/squareup/okhttp/f;Z)V

    .line 5
    return-void
.end method

.method f(Lcom/squareup/okhttp/f;Z)V
    .locals 3

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/squareup/okhttp/e;->b:Z

    .line 4
    if-nez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/squareup/okhttp/e;->b:Z

    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object v0, p0, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 12
    invoke-virtual {v0}, Lcom/squareup/okhttp/w;->l()Lcom/squareup/okhttp/n;

    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/squareup/okhttp/e$c;

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/squareup/okhttp/e$c;-><init>(Lcom/squareup/okhttp/e;Lcom/squareup/okhttp/f;ZLcom/squareup/okhttp/e$a;)V

    .line 22
    invoke-virtual {v0, v1}, Lcom/squareup/okhttp/n;->b(Lcom/squareup/okhttp/e$c;)V

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    const-string p2, "Already Executed"

    .line 32
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1

    .line 36
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw p1
.end method

.method public g()Lcom/squareup/okhttp/a0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/squareup/okhttp/e;->b:Z

    .line 4
    if-nez v0, :cond_1

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/squareup/okhttp/e;->b:Z

    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    :try_start_1
    iget-object v0, p0, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 12
    invoke-virtual {v0}, Lcom/squareup/okhttp/w;->l()Lcom/squareup/okhttp/n;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p0}, Lcom/squareup/okhttp/n;->c(Lcom/squareup/okhttp/e;)V

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-direct {p0, v0}, Lcom/squareup/okhttp/e;->i(Z)Lcom/squareup/okhttp/a0;

    .line 23
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    iget-object v1, p0, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 28
    invoke-virtual {v1}, Lcom/squareup/okhttp/w;->l()Lcom/squareup/okhttp/n;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1, p0}, Lcom/squareup/okhttp/n;->e(Lcom/squareup/okhttp/e;)V

    .line 35
    return-object v0

    .line 36
    :cond_0
    :try_start_2
    new-instance v0, Ljava/io/IOException;

    .line 38
    const-string v1, "Canceled"

    .line 40
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 43
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    iget-object v1, p0, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 47
    invoke-virtual {v1}, Lcom/squareup/okhttp/w;->l()Lcom/squareup/okhttp/n;

    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, p0}, Lcom/squareup/okhttp/n;->e(Lcom/squareup/okhttp/e;)V

    .line 54
    throw v0

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    :try_start_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    const-string v1, "Already Executed"

    .line 61
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    throw v0

    .line 65
    :goto_0
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 66
    throw v0
.end method

.method h(Lcom/squareup/okhttp/y;Z)Lcom/squareup/okhttp/a0;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/okhttp/y;->f()Lcom/squareup/okhttp/z;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/okhttp/y;->n()Lcom/squareup/okhttp/y$b;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Lcom/squareup/okhttp/z;->b()Lcom/squareup/okhttp/u;

    .line 16
    move-result-object v3

    .line 17
    if-eqz v3, :cond_0

    .line 19
    const-string v4, "Content-Type"

    .line 21
    invoke-virtual {v3}, Lcom/squareup/okhttp/u;->toString()Ljava/lang/String;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v4, v3}, Lcom/squareup/okhttp/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 28
    :cond_0
    invoke-virtual {v0}, Lcom/squareup/okhttp/z;->a()J

    .line 31
    move-result-wide v3

    .line 32
    const-wide/16 v5, -0x1

    .line 34
    cmp-long v0, v3, v5

    .line 36
    const-string v5, "Transfer-Encoding"

    .line 38
    const-string v6, "Content-Length"

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v2, v6, v0}, Lcom/squareup/okhttp/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 49
    invoke-virtual {v2, v5}, Lcom/squareup/okhttp/y$b;->s(Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const-string v0, "chunked"

    .line 55
    invoke-virtual {v2, v5, v0}, Lcom/squareup/okhttp/y$b;->m(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 58
    invoke-virtual {v2, v6}, Lcom/squareup/okhttp/y$b;->s(Ljava/lang/String;)Lcom/squareup/okhttp/y$b;

    .line 61
    :goto_0
    invoke-virtual {v2}, Lcom/squareup/okhttp/y$b;->g()Lcom/squareup/okhttp/y;

    .line 64
    move-result-object v0

    .line 65
    move-object v4, v0

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object/from16 v4, p1

    .line 69
    :goto_1
    new-instance v2, Lcom/squareup/okhttp/internal/http/h;

    .line 71
    iget-object v3, v1, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 73
    const/4 v6, 0x0

    .line 74
    const/4 v8, 0x0

    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v9, 0x0

    .line 77
    const/4 v10, 0x0

    .line 78
    move/from16 v7, p2

    .line 80
    invoke-direct/range {v2 .. v10}, Lcom/squareup/okhttp/internal/http/h;-><init>(Lcom/squareup/okhttp/w;Lcom/squareup/okhttp/y;ZZZLcom/squareup/okhttp/internal/http/q;Lcom/squareup/okhttp/internal/http/n;Lcom/squareup/okhttp/a0;)V

    .line 83
    iput-object v2, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 85
    const/4 v2, 0x0

    .line 86
    move v3, v2

    .line 87
    :goto_2
    iget-boolean v0, v1, Lcom/squareup/okhttp/e;->c:Z

    .line 89
    if-nez v0, :cond_a

    .line 91
    const/4 v4, 0x1

    .line 92
    const/4 v5, 0x0

    .line 93
    :try_start_0
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 95
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->C()V

    .line 98
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 100
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->v()V
    :try_end_0
    .catch Lcom/squareup/okhttp/internal/http/RequestException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/squareup/okhttp/internal/http/RouteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 105
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->o()Lcom/squareup/okhttp/a0;

    .line 108
    move-result-object v19

    .line 109
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 111
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->j()Lcom/squareup/okhttp/y;

    .line 114
    move-result-object v13

    .line 115
    if-nez v13, :cond_4

    .line 117
    if-nez p2, :cond_3

    .line 119
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 121
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->A()V

    .line 124
    :cond_3
    return-object v19

    .line 125
    :cond_4
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 127
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->f()Lcom/squareup/okhttp/internal/http/q;

    .line 130
    move-result-object v0

    .line 131
    add-int/lit8 v3, v3, 0x1

    .line 133
    const/16 v4, 0x14

    .line 135
    if-gt v3, v4, :cond_6

    .line 137
    iget-object v4, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 139
    invoke-virtual {v13}, Lcom/squareup/okhttp/y;->k()Lcom/squareup/okhttp/s;

    .line 142
    move-result-object v6

    .line 143
    invoke-virtual {v4, v6}, Lcom/squareup/okhttp/internal/http/h;->B(Lcom/squareup/okhttp/s;)Z

    .line 146
    move-result v4

    .line 147
    if-nez v4, :cond_5

    .line 149
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/q;->o()V

    .line 152
    move-object/from16 v17, v5

    .line 154
    goto :goto_3

    .line 155
    :cond_5
    move-object/from16 v17, v0

    .line 157
    :goto_3
    new-instance v11, Lcom/squareup/okhttp/internal/http/h;

    .line 159
    iget-object v12, v1, Lcom/squareup/okhttp/e;->a:Lcom/squareup/okhttp/w;

    .line 161
    const/16 v18, 0x0

    .line 163
    const/4 v14, 0x0

    .line 164
    const/4 v15, 0x0

    .line 165
    move/from16 v16, p2

    .line 167
    invoke-direct/range {v11 .. v19}, Lcom/squareup/okhttp/internal/http/h;-><init>(Lcom/squareup/okhttp/w;Lcom/squareup/okhttp/y;ZZZLcom/squareup/okhttp/internal/http/q;Lcom/squareup/okhttp/internal/http/n;Lcom/squareup/okhttp/a0;)V

    .line 170
    iput-object v11, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 172
    goto :goto_2

    .line 173
    :cond_6
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/q;->o()V

    .line 176
    new-instance v0, Ljava/net/ProtocolException;

    .line 178
    const-string v2, "Too many follow-up requests: "

    .line 180
    invoke-static {v2, v3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 183
    move-result-object v2

    .line 184
    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 187
    throw v0

    .line 188
    :catchall_0
    move-exception v0

    .line 189
    move v2, v4

    .line 190
    goto :goto_7

    .line 191
    :catch_0
    move-exception v0

    .line 192
    goto :goto_4

    .line 193
    :catch_1
    move-exception v0

    .line 194
    goto :goto_5

    .line 195
    :catch_2
    move-exception v0

    .line 196
    goto :goto_6

    .line 197
    :goto_4
    :try_start_1
    iget-object v6, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 199
    invoke-virtual {v6, v0, v5}, Lcom/squareup/okhttp/internal/http/h;->z(Ljava/io/IOException;Lokio/a1;)Lcom/squareup/okhttp/internal/http/h;

    .line 202
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 203
    if-eqz v5, :cond_7

    .line 205
    :try_start_2
    iput-object v5, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 207
    goto :goto_2

    .line 208
    :catchall_1
    move-exception v0

    .line 209
    goto :goto_7

    .line 210
    :cond_7
    :try_start_3
    throw v0

    .line 211
    :goto_5
    iget-object v5, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 213
    invoke-virtual {v5, v0}, Lcom/squareup/okhttp/internal/http/h;->x(Lcom/squareup/okhttp/internal/http/RouteException;)Lcom/squareup/okhttp/internal/http/h;

    .line 216
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 217
    if-eqz v5, :cond_8

    .line 219
    :try_start_4
    iput-object v5, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 221
    goto/16 :goto_2

    .line 223
    :cond_8
    :try_start_5
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/RouteException;->c()Ljava/io/IOException;

    .line 226
    move-result-object v0

    .line 227
    throw v0

    .line 228
    :goto_6
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/RequestException;->a()Ljava/io/IOException;

    .line 231
    move-result-object v0

    .line 232
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 233
    :goto_7
    if-eqz v2, :cond_9

    .line 235
    iget-object v2, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 237
    invoke-virtual {v2}, Lcom/squareup/okhttp/internal/http/h;->f()Lcom/squareup/okhttp/internal/http/q;

    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {v2}, Lcom/squareup/okhttp/internal/http/q;->o()V

    .line 244
    :cond_9
    throw v0

    .line 245
    :cond_a
    iget-object v0, v1, Lcom/squareup/okhttp/e;->e:Lcom/squareup/okhttp/internal/http/h;

    .line 247
    invoke-virtual {v0}, Lcom/squareup/okhttp/internal/http/h;->A()V

    .line 250
    new-instance v0, Ljava/io/IOException;

    .line 252
    const-string v2, "Canceled"

    .line 254
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 257
    throw v0
.end method

.method public j()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/e;->c:Z

    .line 3
    return v0
.end method

.method public declared-synchronized k()Z
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/squareup/okhttp/e;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method l()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/e;->d:Lcom/squareup/okhttp/y;

    .line 3
    invoke-virtual {v0}, Lcom/squareup/okhttp/y;->o()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
