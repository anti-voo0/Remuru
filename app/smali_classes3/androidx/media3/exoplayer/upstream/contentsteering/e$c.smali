.class Landroidx/media3/exoplayer/upstream/contentsteering/e$c;
.super Ljava/lang/Object;
.source "SteeringManifestTracker.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/Loader$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/contentsteering/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/upstream/Loader$b<",
        "Landroidx/media3/exoplayer/upstream/p<",
        "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/upstream/contentsteering/e;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/upstream/contentsteering/e;Landroidx/media3/exoplayer/upstream/contentsteering/e$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;-><init>(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->b(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->b(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V

    .line 4
    return-void
.end method


# virtual methods
.method public c(Landroidx/media3/exoplayer/upstream/p;JJZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
            ">;JJZ)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p6, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 3
    invoke-static {p6}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->a(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Z

    .line 6
    move-result p6

    .line 7
    if-nez p6, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {p1, p2, p3, p4, p5}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->c(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;

    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 16
    invoke-static {p2}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->d(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/source/a1$a;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    const/16 p3, 0x8

    .line 25
    invoke-virtual {p2, p1, p3}, Landroidx/media3/exoplayer/source/a1$a;->l(Landroidx/media3/exoplayer/source/c0;I)V

    .line 28
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/upstream/p;JJ)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
            ">;JJ)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->a(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->e()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 21
    invoke-static {v1, v0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->f(Landroidx/media3/exoplayer/upstream/contentsteering/e;Landroidx/media3/exoplayer/upstream/contentsteering/a;)Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 24
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 26
    invoke-static {v1}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->g(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/contentsteering/e$b;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/upstream/contentsteering/e$b;->a(Landroidx/media3/exoplayer/upstream/contentsteering/a;)V

    .line 36
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 38
    invoke-static {v1}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->h(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroid/net/Uri;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    iget-object v3, v0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->c:Landroid/net/Uri;

    .line 47
    invoke-static {v2, v3}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->j(Landroid/net/Uri;Landroid/net/Uri;)Landroid/net/Uri;

    .line 50
    move-result-object v2

    .line 51
    invoke-static {v1, v2}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->i(Landroidx/media3/exoplayer/upstream/contentsteering/e;Landroid/net/Uri;)Landroid/net/Uri;

    .line 54
    iget-wide v0, v0, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 56
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 61
    cmp-long v2, v0, v2

    .line 63
    if-eqz v2, :cond_1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const-wide/32 v0, 0x493e0

    .line 69
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 71
    invoke-static {v2}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/common/util/x;

    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    iget-object v3, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 80
    new-instance v4, Landroidx/media3/exoplayer/upstream/contentsteering/f;

    .line 82
    invoke-direct {v4, v3}, Landroidx/media3/exoplayer/upstream/contentsteering/f;-><init>(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V

    .line 85
    invoke-interface {v2, v4, v0, v1}, Landroidx/media3/common/util/x;->m(Ljava/lang/Runnable;J)Z

    .line 88
    invoke-static {p1, p2, p3, p4, p5}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->c(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;

    .line 91
    move-result-object p1

    .line 92
    iget-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 94
    invoke-static {p2}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->d(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/source/a1$a;

    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    const/16 p3, 0x8

    .line 103
    invoke-virtual {p2, p1, p3}, Landroidx/media3/exoplayer/source/a1$a;->o(Landroidx/media3/exoplayer/source/c0;I)V

    .line 106
    return-void
.end method

.method public e(Landroidx/media3/exoplayer/upstream/p;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
            ">;JJ",
            "Ljava/io/IOException;",
            "I)",
            "Landroidx/media3/exoplayer/upstream/Loader$c;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p7, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 3
    invoke-static {p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->a(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Z

    .line 6
    move-result p7

    .line 7
    if-nez p7, :cond_0

    .line 9
    sget-object p1, Landroidx/media3/exoplayer/upstream/Loader;->k:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of p7, p6, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 14
    if-eqz p7, :cond_1

    .line 16
    move-object p7, p6

    .line 17
    check-cast p7, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 19
    iget p7, p7, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->h:I

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const p7, 0x7fffffff

    .line 25
    :goto_0
    const/16 v0, 0x19a

    .line 27
    const/4 v1, 0x0

    .line 28
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    if-ne p7, v0, :cond_2

    .line 35
    iget-object p7, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 37
    invoke-static {p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->l(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/Loader;

    .line 40
    move-result-object p7

    .line 41
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    const/4 v0, 0x0

    .line 45
    invoke-virtual {p7, v0}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    .line 48
    iget-object p7, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 50
    invoke-static {p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/common/util/x;

    .line 53
    move-result-object p7

    .line 54
    invoke-virtual {p7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-interface {p7, v0}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 60
    move-wide v4, v2

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/16 v0, 0x1ad

    .line 64
    const-wide/32 v4, 0x493e0

    .line 67
    if-ne p7, v0, :cond_3

    .line 69
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/p;->d()Ljava/util/Map;

    .line 72
    move-result-object p7

    .line 73
    const-string v0, "Retry-After"

    .line 75
    invoke-interface {p7, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object p7

    .line 79
    check-cast p7, Ljava/util/List;

    .line 81
    if-eqz p7, :cond_4

    .line 83
    :try_start_0
    invoke-interface {p7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object p7

    .line 87
    check-cast p7, Ljava/lang/String;

    .line 89
    invoke-static {p7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 92
    move-result-wide v4
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    const-wide/16 v6, 0x3e8

    .line 95
    mul-long/2addr v4, v6

    .line 96
    goto :goto_1

    .line 97
    :catch_0
    const-string p7, "SteeringManifestTracker"

    .line 99
    const-string v0, "Retry-After header string doesn\'t contain a parsable long"

    .line 101
    invoke-static {p7, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    iget-object p7, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 107
    invoke-static {p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 110
    move-result-object p7

    .line 111
    if-eqz p7, :cond_4

    .line 113
    iget-object p7, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 115
    invoke-static {p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 118
    move-result-object p7

    .line 119
    iget-wide v6, p7, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 121
    cmp-long p7, v6, v2

    .line 123
    if-eqz p7, :cond_4

    .line 125
    iget-object p7, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 127
    invoke-static {p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->e(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 130
    move-result-object p7

    .line 131
    iget-wide v4, p7, Landroidx/media3/exoplayer/upstream/contentsteering/a;->b:J

    .line 133
    :cond_4
    :goto_1
    cmp-long p7, v4, v2

    .line 135
    if-eqz p7, :cond_5

    .line 137
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 139
    invoke-static {v0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->k(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/common/util/x;

    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 148
    new-instance v3, Landroidx/media3/exoplayer/upstream/contentsteering/g;

    .line 150
    invoke-direct {v3, v2}, Landroidx/media3/exoplayer/upstream/contentsteering/g;-><init>(Landroidx/media3/exoplayer/upstream/contentsteering/e;)V

    .line 153
    invoke-interface {v0, v3, v4, v5}, Landroidx/media3/common/util/x;->m(Ljava/lang/Runnable;J)Z

    .line 156
    :cond_5
    invoke-static {p1, p2, p3, p4, p5}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->c(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;

    .line 159
    move-result-object p1

    .line 160
    iget-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 162
    invoke-static {p2}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->d(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/source/a1$a;

    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    if-nez p7, :cond_6

    .line 171
    const/4 v1, 0x1

    .line 172
    :cond_6
    const/16 p3, 0x8

    .line 174
    invoke-virtual {p2, p1, p3, p6, v1}, Landroidx/media3/exoplayer/source/a1$a;->s(Landroidx/media3/exoplayer/source/c0;ILjava/io/IOException;Z)V

    .line 177
    sget-object p1, Landroidx/media3/exoplayer/upstream/Loader;->k:Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 179
    return-object p1
.end method

.method public f(Landroidx/media3/exoplayer/upstream/p;JJI)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/upstream/p<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
            ">;JJI)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->a(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {p1, p2, p3, p4, p5}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->c(Landroidx/media3/exoplayer/upstream/p;JJ)Landroidx/media3/exoplayer/source/c0;

    .line 13
    move-result-object p1

    .line 14
    iget-object p2, p0, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->a:Landroidx/media3/exoplayer/upstream/contentsteering/e;

    .line 16
    invoke-static {p2}, Landroidx/media3/exoplayer/upstream/contentsteering/e;->d(Landroidx/media3/exoplayer/upstream/contentsteering/e;)Landroidx/media3/exoplayer/source/a1$a;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    const/16 p3, 0x8

    .line 25
    invoke-virtual {p2, p1, p3, p6}, Landroidx/media3/exoplayer/source/a1$a;->v(Landroidx/media3/exoplayer/source/c0;II)V

    .line 28
    return-void
.end method

.method public bridge synthetic h(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/upstream/p;

    .line 3
    invoke-virtual/range {p0 .. p7}, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->e(Landroidx/media3/exoplayer/upstream/p;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic n(Landroidx/media3/exoplayer/upstream/Loader$e;JJI)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/upstream/p;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->f(Landroidx/media3/exoplayer/upstream/p;JJI)V

    .line 6
    return-void
.end method

.method public bridge synthetic q(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/upstream/p;

    .line 3
    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->c(Landroidx/media3/exoplayer/upstream/p;JJZ)V

    .line 6
    return-void
.end method

.method public bridge synthetic w(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/upstream/p;

    .line 3
    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/upstream/contentsteering/e$c;->d(Landroidx/media3/exoplayer/upstream/p;JJ)V

    .line 6
    return-void
.end method
