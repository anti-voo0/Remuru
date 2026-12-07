.class final Landroidx/media3/datasource/cache/t;
.super Landroidx/media3/datasource/cache/g;
.source "SimpleCacheSpan.java"


# static fields
.field static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/util/regex/Pattern;

.field private static final j:Ljava/util/regex/Pattern;

.field private static final k:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, ".exo"

    sput-object v0, Landroidx/media3/datasource/cache/t;->g:Ljava/lang/String;

    const-string v0, ".v3.exo"

    sput-object v0, Landroidx/media3/datasource/cache/t;->h:Ljava/lang/String;

    .line 1
    const-string v0, "^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$"

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/media3/datasource/cache/t;->i:Ljava/util/regex/Pattern;

    .line 11
    const-string v0, "^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$"

    .line 13
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/media3/datasource/cache/t;->j:Ljava/util/regex/Pattern;

    .line 19
    const-string v0, "^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$"

    .line 21
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Landroidx/media3/datasource/cache/t;->k:Ljava/util/regex/Pattern;

    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;JJJLjava/io/File;)V
    .locals 0
    .param p8    # Ljava/io/File;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct/range {p0 .. p8}, Landroidx/media3/datasource/cache/g;-><init>(Ljava/lang/String;JJJLjava/io/File;)V

    .line 4
    return-void
.end method

.method public static e(Ljava/io/File;JJLandroidx/media3/datasource/cache/k;)Landroidx/media3/datasource/cache/t;
    .locals 13
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, ".v3.exo"

    .line 9
    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-nez v2, :cond_1

    .line 16
    invoke-static {p0, v0}, Landroidx/media3/datasource/cache/t;->j(Ljava/io/File;Landroidx/media3/datasource/cache/k;)Ljava/io/File;

    .line 19
    move-result-object p0

    .line 20
    if-nez p0, :cond_0

    .line 22
    return-object v3

    .line 23
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    :cond_1
    move-object v12, p0

    .line 28
    sget-object p0, Landroidx/media3/datasource/cache/t;->k:Ljava/util/regex/Pattern;

    .line 30
    invoke-virtual {p0, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 40
    return-object v3

    .line 41
    :cond_2
    const/4 v1, 0x1

    .line 42
    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 52
    move-result v1

    .line 53
    invoke-virtual {v0, v1}, Landroidx/media3/datasource/cache/k;->j(I)Ljava/lang/String;

    .line 56
    move-result-object v5

    .line 57
    if-nez v5, :cond_3

    .line 59
    return-object v3

    .line 60
    :cond_3
    const-wide/16 v0, -0x1

    .line 62
    cmp-long v0, p1, v0

    .line 64
    if-nez v0, :cond_4

    .line 66
    invoke-virtual {v12}, Ljava/io/File;->length()J

    .line 69
    move-result-wide p1

    .line 70
    :cond_4
    move-wide v8, p1

    .line 71
    const-wide/16 p1, 0x0

    .line 73
    cmp-long p1, v8, p1

    .line 75
    if-nez p1, :cond_5

    .line 77
    return-object v3

    .line 78
    :cond_5
    const/4 p1, 0x2

    .line 79
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 89
    move-result-wide v6

    .line 90
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 95
    cmp-long p1, p3, p1

    .line 97
    if-nez p1, :cond_6

    .line 99
    const/4 p1, 0x3

    .line 100
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 110
    move-result-wide p0

    .line 111
    move-wide v10, p0

    .line 112
    goto :goto_0

    .line 113
    :cond_6
    move-wide/from16 v10, p3

    .line 115
    :goto_0
    new-instance v4, Landroidx/media3/datasource/cache/t;

    .line 117
    invoke-direct/range {v4 .. v12}, Landroidx/media3/datasource/cache/g;-><init>(Ljava/lang/String;JJJLjava/io/File;)V

    .line 120
    return-object v4
.end method

.method public static f(Ljava/io/File;JLandroidx/media3/datasource/cache/k;)Landroidx/media3/datasource/cache/t;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v5, p3

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/media3/datasource/cache/t;->e(Ljava/io/File;JJLandroidx/media3/datasource/cache/k;)Landroidx/media3/datasource/cache/t;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static g(Ljava/lang/String;JJ)Landroidx/media3/datasource/cache/t;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/cache/t;

    .line 3
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const/4 v8, 0x0

    .line 9
    move-object v1, p0

    .line 10
    move-wide v2, p1

    .line 11
    move-wide v4, p3

    .line 12
    invoke-direct/range {v0 .. v8}, Landroidx/media3/datasource/cache/g;-><init>(Ljava/lang/String;JJJLjava/io/File;)V

    .line 15
    return-object v0
.end method

.method public static h(Ljava/lang/String;J)Landroidx/media3/datasource/cache/t;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/cache/t;

    .line 3
    const-wide/16 v4, -0x1

    .line 5
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    const/4 v8, 0x0

    .line 11
    move-object v1, p0

    .line 12
    move-wide v2, p1

    .line 13
    invoke-direct/range {v0 .. v8}, Landroidx/media3/datasource/cache/g;-><init>(Ljava/lang/String;JJJLjava/io/File;)V

    .line 16
    return-object v0
.end method

.method public static i(Ljava/io/File;IJJ)Ljava/io/File;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/io/File;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    const-string p1, "."

    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    const-string p1, ".v3.exo"

    .line 24
    invoke-static {v1, p4, p5, p1}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 31
    return-object v0
.end method

.method private static j(Ljava/io/File;Landroidx/media3/datasource/cache/k;)Ljava/io/File;
    .locals 11
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/media3/datasource/cache/t;->j:Ljava/util/regex/Pattern;

    .line 7
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v2, :cond_0

    .line 19
    invoke-virtual {v1, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {v0}, Landroidx/media3/common/util/r1;->P2(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object v1, Landroidx/media3/datasource/cache/t;->i:Ljava/util/regex/Pattern;

    .line 33
    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 43
    invoke-virtual {v1, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move-object v0, v4

    .line 52
    :goto_0
    if-nez v0, :cond_2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-virtual {p1, v0}, Landroidx/media3/datasource/cache/k;->e(Ljava/lang/String;)I

    .line 65
    move-result v6

    .line 66
    const/4 p1, 0x2

    .line 67
    invoke-virtual {v1, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 77
    move-result-wide v7

    .line 78
    const/4 p1, 0x3

    .line 79
    invoke-virtual {v1, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 89
    move-result-wide v9

    .line 90
    invoke-static/range {v5 .. v10}, Landroidx/media3/datasource/cache/t;->i(Ljava/io/File;IJJ)Ljava/io/File;

    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p0, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 97
    move-result p0

    .line 98
    if-nez p0, :cond_3

    .line 100
    :goto_1
    return-object v4

    .line 101
    :cond_3
    return-object p1
.end method


# virtual methods
.method public d(Ljava/io/File;J)Landroidx/media3/datasource/cache/t;
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/datasource/cache/g;->d:Z

    .line 3
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 6
    new-instance v1, Landroidx/media3/datasource/cache/t;

    .line 8
    iget-object v2, p0, Landroidx/media3/datasource/cache/g;->a:Ljava/lang/String;

    .line 10
    iget-wide v3, p0, Landroidx/media3/datasource/cache/g;->b:J

    .line 12
    iget-wide v5, p0, Landroidx/media3/datasource/cache/g;->c:J

    .line 14
    move-object v9, p1

    .line 15
    move-wide v7, p2

    .line 16
    invoke-direct/range {v1 .. v9}, Landroidx/media3/datasource/cache/g;-><init>(Ljava/lang/String;JJJLjava/io/File;)V

    .line 19
    return-object v1
.end method
