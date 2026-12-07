.class public final Landroidx/media3/datasource/cache/a;
.super Ljava/lang/Object;
.source "CacheDataSource.java"

# interfaces
.implements Landroidx/media3/datasource/o;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/datasource/cache/a$c;,
        Landroidx/media3/datasource/cache/a$b;,
        Landroidx/media3/datasource/cache/a$e;,
        Landroidx/media3/datasource/cache/a$d;
    }
.end annotation


# static fields
.field public static final A:I = 0x0

.field public static final B:I = 0x1

.field private static final C:J = 0x19000L

.field public static final w:I = 0x1

.field public static final x:I = 0x2

.field public static final y:I = 0x4

.field private static final z:I = -0x1


# instance fields
.field private final b:Landroidx/media3/datasource/cache/Cache;

.field private final c:Landroidx/media3/datasource/o;

.field private final d:Landroidx/media3/datasource/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final e:Landroidx/media3/datasource/o;

.field private final f:Landroidx/media3/datasource/cache/f;

.field private final g:Landroidx/media3/datasource/cache/a$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final h:Z

.field private final i:Z

.field private final j:Z

.field private k:Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Landroidx/media3/datasource/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:Landroidx/media3/datasource/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:Landroidx/media3/datasource/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:J

.field private p:J

.field private q:J

.field private r:Landroidx/media3/datasource/cache/g;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:Z

.field private t:Z

.field private u:J

.field private v:J


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;)V
    .locals 1
    .param p2    # Landroidx/media3/datasource/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/datasource/cache/a;-><init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;I)V
    .locals 8
    .param p2    # Landroidx/media3/datasource/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 3
    new-instance v3, Landroidx/media3/datasource/FileDataSource;

    invoke-direct {v3}, Landroidx/media3/datasource/FileDataSource;-><init>()V

    new-instance v4, Landroidx/media3/datasource/cache/CacheDataSink;

    const-wide/32 v0, 0x500000

    invoke-direct {v4, p1, v0, v1}, Landroidx/media3/datasource/cache/CacheDataSink;-><init>(Landroidx/media3/datasource/cache/Cache;J)V

    const/4 v7, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v5, p3

    .line 4
    invoke-direct/range {v0 .. v7}, Landroidx/media3/datasource/cache/a;-><init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;ILandroidx/media3/datasource/cache/a$c;Landroidx/media3/datasource/cache/f;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;ILandroidx/media3/datasource/cache/a$c;)V
    .locals 8
    .param p2    # Landroidx/media3/datasource/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/datasource/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/datasource/cache/a$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    move-object v6, p6

    .line 5
    invoke-direct/range {v0 .. v7}, Landroidx/media3/datasource/cache/a;-><init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;ILandroidx/media3/datasource/cache/a$c;Landroidx/media3/datasource/cache/f;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;ILandroidx/media3/datasource/cache/a$c;Landroidx/media3/datasource/cache/f;)V
    .locals 10
    .param p2    # Landroidx/media3/datasource/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/datasource/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/datasource/cache/a$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/datasource/cache/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    const/4 v7, 0x0

    const/16 v8, -0x3e8

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v6, p5

    move-object/from16 v9, p6

    move-object/from16 v5, p7

    .line 6
    invoke-direct/range {v0 .. v9}, Landroidx/media3/datasource/cache/a;-><init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;Landroidx/media3/datasource/cache/f;ILandroidx/media3/common/PriorityTaskManager;ILandroidx/media3/datasource/cache/a$c;)V

    return-void
.end method

.method private constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;Landroidx/media3/datasource/cache/f;ILandroidx/media3/common/PriorityTaskManager;ILandroidx/media3/datasource/cache/a$c;)V
    .locals 0
    .param p2    # Landroidx/media3/datasource/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/datasource/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Landroidx/media3/datasource/cache/f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/common/PriorityTaskManager;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Landroidx/media3/datasource/cache/a$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 9
    iput-object p3, p0, Landroidx/media3/datasource/cache/a;->c:Landroidx/media3/datasource/o;

    if-eqz p5, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    sget-object p5, Landroidx/media3/datasource/cache/f;->a:Landroidx/media3/datasource/cache/f;

    :goto_0
    iput-object p5, p0, Landroidx/media3/datasource/cache/a;->f:Landroidx/media3/datasource/cache/f;

    and-int/lit8 p1, p6, 0x1

    const/4 p3, 0x0

    const/4 p5, 0x1

    if-eqz p1, :cond_1

    move p1, p5

    goto :goto_1

    :cond_1
    move p1, p3

    .line 11
    :goto_1
    iput-boolean p1, p0, Landroidx/media3/datasource/cache/a;->h:Z

    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_2

    move p1, p5

    goto :goto_2

    :cond_2
    move p1, p3

    .line 12
    :goto_2
    iput-boolean p1, p0, Landroidx/media3/datasource/cache/a;->i:Z

    and-int/lit8 p1, p6, 0x4

    if-eqz p1, :cond_3

    move p3, p5

    .line 13
    :cond_3
    iput-boolean p3, p0, Landroidx/media3/datasource/cache/a;->j:Z

    const/4 p1, 0x0

    if-eqz p2, :cond_6

    if-eqz p7, :cond_4

    .line 14
    new-instance p3, Landroidx/media3/datasource/g1;

    invoke-direct {p3, p2, p7, p8}, Landroidx/media3/datasource/g1;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/common/PriorityTaskManager;I)V

    move-object p2, p3

    .line 15
    :cond_4
    iput-object p2, p0, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    if-eqz p4, :cond_5

    .line 16
    new-instance p1, Landroidx/media3/datasource/l1;

    invoke-direct {p1, p2, p4}, Landroidx/media3/datasource/l1;-><init>(Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;)V

    .line 17
    :cond_5
    iput-object p1, p0, Landroidx/media3/datasource/cache/a;->d:Landroidx/media3/datasource/o;

    goto :goto_3

    .line 18
    :cond_6
    sget-object p2, Landroidx/media3/datasource/f1;->b:Landroidx/media3/datasource/f1;

    iput-object p2, p0, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 19
    iput-object p1, p0, Landroidx/media3/datasource/cache/a;->d:Landroidx/media3/datasource/o;

    .line 20
    :goto_3
    iput-object p9, p0, Landroidx/media3/datasource/cache/a;->g:Landroidx/media3/datasource/cache/a$c;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;Landroidx/media3/datasource/cache/f;ILandroidx/media3/common/PriorityTaskManager;ILandroidx/media3/datasource/cache/a$c;Landroidx/media3/datasource/cache/a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p9}, Landroidx/media3/datasource/cache/a;-><init>(Landroidx/media3/datasource/cache/Cache;Landroidx/media3/datasource/o;Landroidx/media3/datasource/o;Landroidx/media3/datasource/n;Landroidx/media3/datasource/cache/f;ILandroidx/media3/common/PriorityTaskManager;ILandroidx/media3/datasource/cache/a$c;)V

    return-void
.end method

.method private A()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 3
    iget-object v1, p0, Landroidx/media3/datasource/cache/a;->c:Landroidx/media3/datasource/o;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private B()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/datasource/cache/a;->A()Z

    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 7
    return v0
.end method

.method private C()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 3
    iget-object v1, p0, Landroidx/media3/datasource/cache/a;->d:Landroidx/media3/datasource/o;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private D()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->g:Landroidx/media3/datasource/cache/a$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-wide v1, p0, Landroidx/media3/datasource/cache/a;->u:J

    .line 7
    const-wide/16 v3, 0x0

    .line 9
    cmp-long v1, v1, v3

    .line 11
    if-lez v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 15
    invoke-interface {v1}, Landroidx/media3/datasource/cache/Cache;->n()J

    .line 18
    move-result-wide v1

    .line 19
    iget-wide v5, p0, Landroidx/media3/datasource/cache/a;->u:J

    .line 21
    invoke-interface {v0, v1, v2, v5, v6}, Landroidx/media3/datasource/cache/a$c;->b(JJ)V

    .line 24
    iput-wide v3, p0, Landroidx/media3/datasource/cache/a;->u:J

    .line 26
    :cond_0
    return-void
.end method

.method private E(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->g:Landroidx/media3/datasource/cache/a$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Landroidx/media3/datasource/cache/a$c;->a(I)V

    .line 8
    :cond_0
    return-void
.end method

.method private F(Landroidx/media3/datasource/v;Z)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    iget-object v3, v0, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 7
    invoke-static {v3}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-boolean v2, v1, Landroidx/media3/datasource/cache/a;->t:Z

    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v2, :cond_0

    .line 15
    move-object v2, v8

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-boolean v2, v1, Landroidx/media3/datasource/cache/a;->h:Z

    .line 19
    if-eqz v2, :cond_1

    .line 21
    :try_start_0
    iget-object v2, v1, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 23
    iget-wide v4, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 25
    iget-wide v6, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 27
    invoke-interface/range {v2 .. v7}, Landroidx/media3/datasource/cache/Cache;->e(Ljava/lang/String;JJ)Landroidx/media3/datasource/cache/g;

    .line 30
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    goto :goto_0

    .line 32
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 39
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 41
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 44
    throw v0

    .line 45
    :cond_1
    iget-object v2, v1, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 47
    iget-wide v4, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 49
    iget-wide v6, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 51
    invoke-interface/range {v2 .. v7}, Landroidx/media3/datasource/cache/Cache;->l(Ljava/lang/String;JJ)Landroidx/media3/datasource/cache/g;

    .line 54
    move-result-object v2

    .line 55
    :goto_0
    if-nez v2, :cond_2

    .line 57
    iget-object v6, v1, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 59
    invoke-virtual {v0}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 62
    move-result-object v7

    .line 63
    iget-wide v9, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 65
    invoke-virtual {v7, v9, v10}, Landroidx/media3/datasource/v$b;->i(J)Landroidx/media3/datasource/v$b;

    .line 68
    iget-wide v9, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 70
    invoke-virtual {v7, v9, v10}, Landroidx/media3/datasource/v$b;->h(J)Landroidx/media3/datasource/v$b;

    .line 73
    invoke-virtual {v7}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 76
    move-result-object v7

    .line 77
    const-wide/16 v15, -0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    iget-boolean v6, v2, Landroidx/media3/datasource/cache/g;->d:Z

    .line 82
    if-eqz v6, :cond_4

    .line 84
    iget-object v6, v2, Landroidx/media3/datasource/cache/g;->e:Ljava/io/File;

    .line 86
    invoke-static {v6}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 89
    move-result-object v6

    .line 90
    iget-wide v9, v2, Landroidx/media3/datasource/cache/g;->b:J

    .line 92
    iget-wide v11, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 94
    sub-long/2addr v11, v9

    .line 95
    iget-wide v13, v2, Landroidx/media3/datasource/cache/g;->c:J

    .line 97
    sub-long/2addr v13, v11

    .line 98
    const-wide/16 v15, -0x1

    .line 100
    iget-wide v4, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 102
    cmp-long v7, v4, v15

    .line 104
    if-eqz v7, :cond_3

    .line 106
    invoke-static {v13, v14, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 109
    move-result-wide v13

    .line 110
    :cond_3
    invoke-virtual {v0}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {v4, v6}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 117
    invoke-virtual {v4, v9, v10}, Landroidx/media3/datasource/v$b;->l(J)Landroidx/media3/datasource/v$b;

    .line 120
    invoke-virtual {v4, v11, v12}, Landroidx/media3/datasource/v$b;->i(J)Landroidx/media3/datasource/v$b;

    .line 123
    invoke-virtual {v4, v13, v14}, Landroidx/media3/datasource/v$b;->h(J)Landroidx/media3/datasource/v$b;

    .line 126
    invoke-virtual {v4}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 129
    move-result-object v7

    .line 130
    iget-object v6, v1, Landroidx/media3/datasource/cache/a;->c:Landroidx/media3/datasource/o;

    .line 132
    goto :goto_2

    .line 133
    :cond_4
    const-wide/16 v15, -0x1

    .line 135
    invoke-virtual {v2}, Landroidx/media3/datasource/cache/g;->c()Z

    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_5

    .line 141
    iget-wide v4, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 143
    goto :goto_1

    .line 144
    :cond_5
    iget-wide v4, v2, Landroidx/media3/datasource/cache/g;->c:J

    .line 146
    iget-wide v6, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 148
    cmp-long v9, v6, v15

    .line 150
    if-eqz v9, :cond_6

    .line 152
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 155
    move-result-wide v4

    .line 156
    :cond_6
    :goto_1
    invoke-virtual {v0}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 159
    move-result-object v6

    .line 160
    iget-wide v9, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 162
    invoke-virtual {v6, v9, v10}, Landroidx/media3/datasource/v$b;->i(J)Landroidx/media3/datasource/v$b;

    .line 165
    invoke-virtual {v6, v4, v5}, Landroidx/media3/datasource/v$b;->h(J)Landroidx/media3/datasource/v$b;

    .line 168
    invoke-virtual {v6}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 171
    move-result-object v7

    .line 172
    iget-object v6, v1, Landroidx/media3/datasource/cache/a;->d:Landroidx/media3/datasource/o;

    .line 174
    if-eqz v6, :cond_7

    .line 176
    goto :goto_2

    .line 177
    :cond_7
    iget-object v6, v1, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 179
    iget-object v4, v1, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 181
    invoke-interface {v4, v2}, Landroidx/media3/datasource/cache/Cache;->o(Landroidx/media3/datasource/cache/g;)V

    .line 184
    move-object v2, v8

    .line 185
    :goto_2
    iget-boolean v4, v1, Landroidx/media3/datasource/cache/a;->t:Z

    .line 187
    if-nez v4, :cond_8

    .line 189
    iget-object v4, v1, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 191
    if-ne v6, v4, :cond_8

    .line 193
    iget-wide v4, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 195
    const-wide/32 v9, 0x19000

    .line 198
    add-long/2addr v4, v9

    .line 199
    goto :goto_3

    .line 200
    :cond_8
    const-wide v4, 0x7fffffffffffffffL

    .line 205
    :goto_3
    iput-wide v4, v1, Landroidx/media3/datasource/cache/a;->v:J

    .line 207
    if-eqz p2, :cond_b

    .line 209
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->z()Z

    .line 212
    move-result v4

    .line 213
    invoke-static {v4}, Lcom/google/common/base/j0;->g0(Z)V

    .line 216
    iget-object v4, v1, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 218
    if-ne v6, v4, :cond_9

    .line 220
    goto :goto_5

    .line 221
    :cond_9
    :try_start_1
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->u()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 224
    goto :goto_4

    .line 225
    :catchall_0
    move-exception v0

    .line 226
    iget-boolean v3, v2, Landroidx/media3/datasource/cache/g;->d:Z

    .line 228
    if-nez v3, :cond_a

    .line 230
    iget-object v3, v1, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 232
    invoke-interface {v3, v2}, Landroidx/media3/datasource/cache/Cache;->o(Landroidx/media3/datasource/cache/g;)V

    .line 235
    :cond_a
    throw v0

    .line 236
    :cond_b
    :goto_4
    if-eqz v2, :cond_c

    .line 238
    iget-boolean v4, v2, Landroidx/media3/datasource/cache/g;->d:Z

    .line 240
    if-nez v4, :cond_c

    .line 242
    iput-object v2, v1, Landroidx/media3/datasource/cache/a;->r:Landroidx/media3/datasource/cache/g;

    .line 244
    :cond_c
    iput-object v6, v1, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 246
    iput-object v7, v1, Landroidx/media3/datasource/cache/a;->m:Landroidx/media3/datasource/v;

    .line 248
    const-wide/16 v4, 0x0

    .line 250
    iput-wide v4, v1, Landroidx/media3/datasource/cache/a;->o:J

    .line 252
    invoke-interface {v6, v7}, Landroidx/media3/datasource/o;->a(Landroidx/media3/datasource/v;)J

    .line 255
    move-result-wide v4

    .line 256
    new-instance v2, Landroidx/media3/datasource/cache/m;

    .line 258
    invoke-direct {v2}, Landroidx/media3/datasource/cache/m;-><init>()V

    .line 261
    iget-wide v9, v7, Landroidx/media3/datasource/v;->h:J

    .line 263
    cmp-long v7, v9, v15

    .line 265
    if-nez v7, :cond_d

    .line 267
    cmp-long v7, v4, v15

    .line 269
    if-eqz v7, :cond_d

    .line 271
    iput-wide v4, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 273
    iget-wide v9, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 275
    add-long/2addr v9, v4

    .line 276
    const-string v4, "exo_len"

    .line 278
    invoke-virtual {v2, v4, v9, v10}, Landroidx/media3/datasource/cache/m;->e(Ljava/lang/String;J)Landroidx/media3/datasource/cache/m;

    .line 281
    :cond_d
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->B()Z

    .line 284
    move-result v4

    .line 285
    if-eqz v4, :cond_f

    .line 287
    invoke-interface {v6}, Landroidx/media3/datasource/o;->getUri()Landroid/net/Uri;

    .line 290
    move-result-object v4

    .line 291
    iput-object v4, v1, Landroidx/media3/datasource/cache/a;->k:Landroid/net/Uri;

    .line 293
    iget-object v0, v0, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 295
    invoke-virtual {v0, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 298
    move-result v0

    .line 299
    if-nez v0, :cond_e

    .line 301
    iget-object v8, v1, Landroidx/media3/datasource/cache/a;->k:Landroid/net/Uri;

    .line 303
    :cond_e
    invoke-static {v2, v8}, Landroidx/media3/datasource/cache/m;->i(Landroidx/media3/datasource/cache/m;Landroid/net/Uri;)Landroidx/media3/datasource/cache/m;

    .line 306
    :cond_f
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->C()Z

    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_10

    .line 312
    iget-object v0, v1, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 314
    invoke-interface {v0, v3, v2}, Landroidx/media3/datasource/cache/Cache;->q(Ljava/lang/String;Landroidx/media3/datasource/cache/m;)V

    .line 317
    :cond_10
    :goto_5
    return-void
.end method

.method private G(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 5
    invoke-direct {p0}, Landroidx/media3/datasource/cache/a;->C()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v0, Landroidx/media3/datasource/cache/m;

    .line 13
    invoke-direct {v0}, Landroidx/media3/datasource/cache/m;-><init>()V

    .line 16
    iget-wide v1, p0, Landroidx/media3/datasource/cache/a;->p:J

    .line 18
    const-string v3, "exo_len"

    .line 20
    invoke-virtual {v0, v3, v1, v2}, Landroidx/media3/datasource/cache/m;->e(Ljava/lang/String;J)Landroidx/media3/datasource/cache/m;

    .line 23
    iget-object v1, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 25
    invoke-interface {v1, p1, v0}, Landroidx/media3/datasource/cache/Cache;->q(Ljava/lang/String;Landroidx/media3/datasource/cache/m;)V

    .line 28
    :cond_0
    return-void
.end method

.method private H(Landroidx/media3/datasource/v;)I
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/datasource/cache/a;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/datasource/cache/a;->s:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/datasource/cache/a;->j:Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 17
    const-wide/16 v2, -0x1

    .line 19
    cmp-long p1, v0, v2

    .line 21
    if-nez p1, :cond_1

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    const/4 p1, -0x1

    .line 26
    return p1
.end method

.method private u()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :try_start_0
    invoke-interface {v0}, Landroidx/media3/datasource/o;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->m:Landroidx/media3/datasource/v;

    .line 12
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 14
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->r:Landroidx/media3/datasource/cache/g;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget-object v2, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 20
    invoke-interface {v2, v0}, Landroidx/media3/datasource/cache/Cache;->o(Landroidx/media3/datasource/cache/g;)V

    .line 23
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->r:Landroidx/media3/datasource/cache/g;

    .line 25
    :cond_1
    :goto_0
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->m:Landroidx/media3/datasource/v;

    .line 29
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 31
    iget-object v2, p0, Landroidx/media3/datasource/cache/a;->r:Landroidx/media3/datasource/cache/g;

    .line 33
    if-eqz v2, :cond_2

    .line 35
    iget-object v3, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 37
    invoke-interface {v3, v2}, Landroidx/media3/datasource/cache/Cache;->o(Landroidx/media3/datasource/cache/g;)V

    .line 40
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->r:Landroidx/media3/datasource/cache/g;

    .line 42
    :cond_2
    throw v0
.end method

.method private static x(Landroidx/media3/datasource/cache/Cache;Ljava/lang/String;Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/media3/datasource/cache/Cache;->b(Ljava/lang/String;)Landroidx/media3/datasource/cache/l;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroidx/media3/datasource/cache/l;->c(Landroidx/media3/datasource/cache/l;)Landroid/net/Uri;

    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 11
    return-object p0

    .line 12
    :cond_0
    return-object p2
.end method

.method private y(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/datasource/cache/a;->A()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    instance-of p1, p1, Landroidx/media3/datasource/cache/Cache$CacheException;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Landroidx/media3/datasource/cache/a;->s:Z

    .line 16
    return-void
.end method

.method private z()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 3
    iget-object v1, p0, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)J
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->f:Landroidx/media3/datasource/cache/f;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/datasource/cache/f;->b(Landroidx/media3/datasource/v;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, Landroidx/media3/datasource/v$b;->g(Ljava/lang/String;)Landroidx/media3/datasource/v$b;

    .line 14
    invoke-virtual {v1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Landroidx/media3/datasource/cache/a;->l:Landroidx/media3/datasource/v;

    .line 20
    iget-object v2, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 22
    iget-object v3, v1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 24
    invoke-static {v2, v0, v3}, Landroidx/media3/datasource/cache/a;->x(Landroidx/media3/datasource/cache/Cache;Ljava/lang/String;Landroid/net/Uri;)Landroid/net/Uri;

    .line 27
    move-result-object v2

    .line 28
    iput-object v2, p0, Landroidx/media3/datasource/cache/a;->k:Landroid/net/Uri;

    .line 30
    iget-wide v2, p1, Landroidx/media3/datasource/v;->g:J

    .line 32
    iput-wide v2, p0, Landroidx/media3/datasource/cache/a;->p:J

    .line 34
    invoke-direct {p0, p1}, Landroidx/media3/datasource/cache/a;->H(Landroidx/media3/datasource/v;)I

    .line 37
    move-result v2

    .line 38
    const/4 v3, -0x1

    .line 39
    const/4 v4, 0x0

    .line 40
    if-eq v2, v3, :cond_0

    .line 42
    const/4 v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v3, v4

    .line 45
    :goto_0
    iput-boolean v3, p0, Landroidx/media3/datasource/cache/a;->t:Z

    .line 47
    if-eqz v3, :cond_1

    .line 49
    invoke-direct {p0, v2}, Landroidx/media3/datasource/cache/a;->E(I)V

    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_4

    .line 55
    :cond_1
    :goto_1
    iget-boolean v2, p0, Landroidx/media3/datasource/cache/a;->t:Z

    .line 57
    const-wide/16 v5, 0x0

    .line 59
    const-wide/16 v7, -0x1

    .line 61
    if-eqz v2, :cond_2

    .line 63
    iput-wide v7, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    iget-object v2, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 68
    invoke-interface {v2, v0}, Landroidx/media3/datasource/cache/Cache;->b(Ljava/lang/String;)Landroidx/media3/datasource/cache/l;

    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Landroidx/media3/datasource/cache/l;->e(Landroidx/media3/datasource/cache/l;)J

    .line 75
    move-result-wide v2

    .line 76
    iput-wide v2, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 78
    cmp-long v0, v2, v7

    .line 80
    if-eqz v0, :cond_4

    .line 82
    iget-wide v9, p1, Landroidx/media3/datasource/v;->g:J

    .line 84
    sub-long/2addr v2, v9

    .line 85
    iput-wide v2, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 87
    cmp-long v0, v2, v5

    .line 89
    if-ltz v0, :cond_3

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    new-instance p1, Landroidx/media3/datasource/DataSourceException;

    .line 94
    const/16 v0, 0x7d8

    .line 96
    invoke-direct {p1, v0}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    .line 99
    throw p1

    .line 100
    :cond_4
    :goto_2
    iget-wide v2, p1, Landroidx/media3/datasource/v;->h:J

    .line 102
    cmp-long v0, v2, v7

    .line 104
    if-eqz v0, :cond_6

    .line 106
    iget-wide v9, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 108
    cmp-long v0, v9, v7

    .line 110
    if-nez v0, :cond_5

    .line 112
    goto :goto_3

    .line 113
    :cond_5
    invoke-static {v9, v10, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 116
    move-result-wide v2

    .line 117
    :goto_3
    iput-wide v2, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 119
    :cond_6
    iget-wide v2, p0, Landroidx/media3/datasource/cache/a;->q:J

    .line 121
    cmp-long v0, v2, v5

    .line 123
    if-gtz v0, :cond_7

    .line 125
    cmp-long v0, v2, v7

    .line 127
    if-nez v0, :cond_8

    .line 129
    :cond_7
    invoke-direct {p0, v1, v4}, Landroidx/media3/datasource/cache/a;->F(Landroidx/media3/datasource/v;Z)V

    .line 132
    :cond_8
    iget-wide v0, p1, Landroidx/media3/datasource/v;->h:J

    .line 134
    cmp-long p1, v0, v7

    .line 136
    if-eqz p1, :cond_9

    .line 138
    return-wide v0

    .line 139
    :cond_9
    iget-wide v0, p0, Landroidx/media3/datasource/cache/a;->q:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    return-wide v0

    .line 142
    :goto_4
    invoke-direct {p0, p1}, Landroidx/media3/datasource/cache/a;->y(Ljava/lang/Throwable;)V

    .line 145
    throw p1
.end method

.method public b()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/datasource/cache/a;->B()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 9
    invoke-interface {v0}, Landroidx/media3/datasource/o;->b()Ljava/util/Map;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 16
    return-object v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/datasource/cache/a;->l:Landroidx/media3/datasource/v;

    .line 4
    iput-object v0, p0, Landroidx/media3/datasource/cache/a;->k:Landroid/net/Uri;

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Landroidx/media3/datasource/cache/a;->p:J

    .line 10
    invoke-direct {p0}, Landroidx/media3/datasource/cache/a;->D()V

    .line 13
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/datasource/cache/a;->u()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    invoke-direct {p0, v0}, Landroidx/media3/datasource/cache/a;->y(Ljava/lang/Throwable;)V

    .line 21
    throw v0
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->k:Landroid/net/Uri;

    .line 3
    return-object v0
.end method

.method public k(Landroidx/media3/datasource/m1;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->c:Landroidx/media3/datasource/o;

    .line 6
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 9
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->e:Landroidx/media3/datasource/o;

    .line 11
    invoke-interface {v0, p1}, Landroidx/media3/datasource/o;->k(Landroidx/media3/datasource/m1;)V

    .line 14
    return-void
.end method

.method public read([BII)I
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p3

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    iget-wide v3, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 11
    const-wide/16 v5, 0x0

    .line 13
    cmp-long v3, v3, v5

    .line 15
    const/4 v4, -0x1

    .line 16
    if-nez v3, :cond_1

    .line 18
    return v4

    .line 19
    :cond_1
    iget-object v3, v1, Landroidx/media3/datasource/cache/a;->l:Landroidx/media3/datasource/v;

    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    iget-object v7, v1, Landroidx/media3/datasource/cache/a;->m:Landroidx/media3/datasource/v;

    .line 26
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    :try_start_0
    iget-wide v8, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 31
    iget-wide v10, v1, Landroidx/media3/datasource/cache/a;->v:J

    .line 33
    cmp-long v8, v8, v10

    .line 35
    if-ltz v8, :cond_2

    .line 37
    const/4 v8, 0x1

    .line 38
    invoke-direct {v1, v3, v8}, Landroidx/media3/datasource/cache/a;->F(Landroidx/media3/datasource/v;Z)V

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :goto_0
    iget-object v8, v1, Landroidx/media3/datasource/cache/a;->n:Landroidx/media3/datasource/o;

    .line 46
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    move-object/from16 v9, p1

    .line 51
    move/from16 v10, p2

    .line 53
    invoke-interface {v8, v9, v10, v0}, Landroidx/media3/common/b0;->read([BII)I

    .line 56
    move-result v8

    .line 57
    const-wide/16 v11, -0x1

    .line 59
    if-eq v8, v4, :cond_4

    .line 61
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->A()Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 67
    iget-wide v2, v1, Landroidx/media3/datasource/cache/a;->u:J

    .line 69
    int-to-long v4, v8

    .line 70
    add-long/2addr v2, v4

    .line 71
    iput-wide v2, v1, Landroidx/media3/datasource/cache/a;->u:J

    .line 73
    :cond_3
    iget-wide v2, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 75
    int-to-long v4, v8

    .line 76
    add-long/2addr v2, v4

    .line 77
    iput-wide v2, v1, Landroidx/media3/datasource/cache/a;->p:J

    .line 79
    iget-wide v2, v1, Landroidx/media3/datasource/cache/a;->o:J

    .line 81
    add-long/2addr v2, v4

    .line 82
    iput-wide v2, v1, Landroidx/media3/datasource/cache/a;->o:J

    .line 84
    iget-wide v2, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 86
    cmp-long v0, v2, v11

    .line 88
    if-eqz v0, :cond_8

    .line 90
    sub-long/2addr v2, v4

    .line 91
    iput-wide v2, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 93
    return v8

    .line 94
    :cond_4
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->B()Z

    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_6

    .line 100
    iget-wide v13, v7, Landroidx/media3/datasource/v;->h:J

    .line 102
    cmp-long v4, v13, v11

    .line 104
    if-eqz v4, :cond_5

    .line 106
    move-wide v15, v5

    .line 107
    iget-wide v5, v1, Landroidx/media3/datasource/cache/a;->o:J

    .line 109
    cmp-long v4, v5, v13

    .line 111
    if-gez v4, :cond_7

    .line 113
    :cond_5
    iget-object v0, v3, Landroidx/media3/datasource/v;->i:Ljava/lang/String;

    .line 115
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    invoke-direct {v1, v0}, Landroidx/media3/datasource/cache/a;->G(Ljava/lang/String;)V

    .line 121
    return v8

    .line 122
    :cond_6
    move-wide v15, v5

    .line 123
    :cond_7
    iget-wide v4, v1, Landroidx/media3/datasource/cache/a;->q:J

    .line 125
    cmp-long v6, v4, v15

    .line 127
    if-gtz v6, :cond_9

    .line 129
    cmp-long v4, v4, v11

    .line 131
    if-nez v4, :cond_8

    .line 133
    goto :goto_1

    .line 134
    :cond_8
    return v8

    .line 135
    :cond_9
    :goto_1
    invoke-direct {v1}, Landroidx/media3/datasource/cache/a;->u()V

    .line 138
    invoke-direct {v1, v3, v2}, Landroidx/media3/datasource/cache/a;->F(Landroidx/media3/datasource/v;Z)V

    .line 141
    invoke-virtual/range {p0 .. p3}, Landroidx/media3/datasource/cache/a;->read([BII)I

    .line 144
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    return v0

    .line 146
    :goto_2
    invoke-direct {v1, v0}, Landroidx/media3/datasource/cache/a;->y(Ljava/lang/Throwable;)V

    .line 149
    throw v0
.end method

.method public v()Landroidx/media3/datasource/cache/Cache;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->b:Landroidx/media3/datasource/cache/Cache;

    .line 3
    return-object v0
.end method

.method public w()Landroidx/media3/datasource/cache/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/cache/a;->f:Landroidx/media3/datasource/cache/f;

    .line 3
    return-object v0
.end method
