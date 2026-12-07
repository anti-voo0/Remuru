.class public Landroidx/media3/exoplayer/dash/manifest/c;
.super Ljava/lang/Object;
.source "DashManifest.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/w;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/offline/w<",
        "Landroidx/media3/exoplayer/dash/manifest/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:Z

.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:Landroidx/media3/exoplayer/dash/manifest/o;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final j:Landroidx/media3/exoplayer/dash/manifest/l;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final k:Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final l:Landroidx/media3/exoplayer/dash/manifest/h;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JJJZJJJJLandroidx/media3/exoplayer/dash/manifest/h;Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/dash/manifest/l;Landroid/net/Uri;Ljava/util/List;)V
    .locals 0
    .param p16    # Landroidx/media3/exoplayer/dash/manifest/h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/exoplayer/dash/manifest/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p18    # Landroidx/media3/exoplayer/dash/manifest/l;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p19    # Landroid/net/Uri;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZJJJJ",
            "Landroidx/media3/exoplayer/dash/manifest/h;",
            "Landroidx/media3/exoplayer/dash/manifest/o;",
            "Landroidx/media3/exoplayer/dash/manifest/l;",
            "Landroid/net/Uri;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 6
    iput-wide p3, p0, Landroidx/media3/exoplayer/dash/manifest/c;->b:J

    .line 8
    iput-wide p5, p0, Landroidx/media3/exoplayer/dash/manifest/c;->c:J

    .line 10
    iput-boolean p7, p0, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 12
    iput-wide p8, p0, Landroidx/media3/exoplayer/dash/manifest/c;->e:J

    .line 14
    iput-wide p10, p0, Landroidx/media3/exoplayer/dash/manifest/c;->f:J

    .line 16
    iput-wide p12, p0, Landroidx/media3/exoplayer/dash/manifest/c;->g:J

    .line 18
    iput-wide p14, p0, Landroidx/media3/exoplayer/dash/manifest/c;->h:J

    .line 20
    move-object/from16 p1, p16

    .line 22
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/c;->l:Landroidx/media3/exoplayer/dash/manifest/h;

    .line 24
    move-object/from16 p1, p17

    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/c;->i:Landroidx/media3/exoplayer/dash/manifest/o;

    .line 28
    move-object/from16 p1, p19

    .line 30
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/c;->k:Landroid/net/Uri;

    .line 32
    move-object/from16 p1, p18

    .line 34
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 36
    if-nez p20, :cond_0

    .line 38
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object/from16 p1, p20

    .line 43
    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 45
    return-void
.end method

.method private static c(Ljava/util/List;Ljava/util/LinkedList;)Ljava/util/ArrayList;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;",
            "Ljava/util/LinkedList<",
            "Landroidx/media3/common/StreamKey;",
            ">;)",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/media3/common/StreamKey;

    .line 7
    iget v1, v0, Landroidx/media3/common/StreamKey;->a:I

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 14
    :cond_0
    iget v3, v0, Landroidx/media3/common/StreamKey;->b:I

    .line 16
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 22
    iget-object v5, v4, Landroidx/media3/exoplayer/dash/manifest/a;->c:Ljava/util/List;

    .line 24
    new-instance v10, Ljava/util/ArrayList;

    .line 26
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 29
    :cond_1
    iget v0, v0, Landroidx/media3/common/StreamKey;->c:I

    .line 31
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/media3/exoplayer/dash/manifest/j;

    .line 37
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    invoke-virtual {p1}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/media3/common/StreamKey;

    .line 46
    iget v6, v0, Landroidx/media3/common/StreamKey;->a:I

    .line 48
    if-ne v6, v1, :cond_2

    .line 50
    iget v6, v0, Landroidx/media3/common/StreamKey;->b:I

    .line 52
    if-eq v6, v3, :cond_1

    .line 54
    :cond_2
    new-instance v6, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 56
    iget-wide v7, v4, Landroidx/media3/exoplayer/dash/manifest/a;->a:J

    .line 58
    iget v9, v4, Landroidx/media3/exoplayer/dash/manifest/a;->b:I

    .line 60
    iget-object v11, v4, Landroidx/media3/exoplayer/dash/manifest/a;->d:Ljava/util/List;

    .line 62
    iget-object v12, v4, Landroidx/media3/exoplayer/dash/manifest/a;->e:Ljava/util/List;

    .line 64
    iget-object v13, v4, Landroidx/media3/exoplayer/dash/manifest/a;->f:Ljava/util/List;

    .line 66
    invoke-direct/range {v6 .. v13}, Landroidx/media3/exoplayer/dash/manifest/a;-><init>(JILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 69
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    iget v3, v0, Landroidx/media3/common/StreamKey;->a:I

    .line 74
    if-eq v3, v1, :cond_0

    .line 76
    invoke-virtual {p1, v0}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    .line 79
    return-object v2
.end method


# virtual methods
.method public bridge synthetic a(Ljava/util/List;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/dash/manifest/c;->b(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/c;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final b(Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/c;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/StreamKey;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/manifest/c;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/util/LinkedList;

    .line 5
    move-object/from16 v2, p1

    .line 7
    invoke-direct {v1, v2}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    .line 10
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 13
    new-instance v2, Landroidx/media3/common/StreamKey;

    .line 15
    const/4 v3, -0x1

    .line 16
    invoke-direct {v2, v3, v3, v3}, Landroidx/media3/common/StreamKey;-><init>(III)V

    .line 19
    invoke-virtual {v1, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    const-wide/16 v3, 0x0

    .line 29
    const/4 v5, 0x0

    .line 30
    :goto_0
    iget-object v6, v0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 32
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 35
    move-result v6

    .line 36
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    if-ge v5, v6, :cond_2

    .line 43
    invoke-virtual {v1}, Ljava/util/LinkedList;->peek()Ljava/lang/Object;

    .line 46
    move-result-object v6

    .line 47
    check-cast v6, Landroidx/media3/common/StreamKey;

    .line 49
    iget v6, v6, Landroidx/media3/common/StreamKey;->a:I

    .line 51
    if-eq v6, v5, :cond_0

    .line 53
    invoke-virtual {v0, v5}, Landroidx/media3/exoplayer/dash/manifest/c;->f(I)J

    .line 56
    move-result-wide v9

    .line 57
    cmp-long v6, v9, v7

    .line 59
    if-eqz v6, :cond_1

    .line 61
    add-long/2addr v3, v9

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    invoke-virtual {v0, v5}, Landroidx/media3/exoplayer/dash/manifest/c;->d(I)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 66
    move-result-object v6

    .line 67
    iget-object v7, v6, Landroidx/media3/exoplayer/dash/manifest/g;->c:Ljava/util/List;

    .line 69
    invoke-static {v7, v1}, Landroidx/media3/exoplayer/dash/manifest/c;->c(Ljava/util/List;Ljava/util/LinkedList;)Ljava/util/ArrayList;

    .line 72
    move-result-object v12

    .line 73
    new-instance v8, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 75
    iget-object v9, v6, Landroidx/media3/exoplayer/dash/manifest/g;->a:Ljava/lang/String;

    .line 77
    iget-wide v10, v6, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 79
    sub-long/2addr v10, v3

    .line 80
    iget-object v13, v6, Landroidx/media3/exoplayer/dash/manifest/g;->d:Ljava/util/List;

    .line 82
    const/4 v14, 0x0

    .line 83
    invoke-direct/range {v8 .. v14}, Landroidx/media3/exoplayer/dash/manifest/g;-><init>(Ljava/lang/String;JLjava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/e;)V

    .line 86
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    :cond_1
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    iget-wide v5, v0, Landroidx/media3/exoplayer/dash/manifest/c;->b:J

    .line 94
    cmp-long v1, v5, v7

    .line 96
    if-eqz v1, :cond_3

    .line 98
    sub-long v7, v5, v3

    .line 100
    :cond_3
    new-instance v4, Landroidx/media3/exoplayer/dash/manifest/c;

    .line 102
    iget-wide v5, v0, Landroidx/media3/exoplayer/dash/manifest/c;->a:J

    .line 104
    iget-wide v9, v0, Landroidx/media3/exoplayer/dash/manifest/c;->c:J

    .line 106
    iget-boolean v11, v0, Landroidx/media3/exoplayer/dash/manifest/c;->d:Z

    .line 108
    iget-wide v12, v0, Landroidx/media3/exoplayer/dash/manifest/c;->e:J

    .line 110
    iget-wide v14, v0, Landroidx/media3/exoplayer/dash/manifest/c;->f:J

    .line 112
    move-object/from16 v24, v2

    .line 114
    iget-wide v1, v0, Landroidx/media3/exoplayer/dash/manifest/c;->g:J

    .line 116
    move-wide/from16 v16, v1

    .line 118
    iget-wide v1, v0, Landroidx/media3/exoplayer/dash/manifest/c;->h:J

    .line 120
    iget-object v3, v0, Landroidx/media3/exoplayer/dash/manifest/c;->l:Landroidx/media3/exoplayer/dash/manifest/h;

    .line 122
    move-wide/from16 v18, v1

    .line 124
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/manifest/c;->i:Landroidx/media3/exoplayer/dash/manifest/o;

    .line 126
    iget-object v2, v0, Landroidx/media3/exoplayer/dash/manifest/c;->j:Landroidx/media3/exoplayer/dash/manifest/l;

    .line 128
    move-object/from16 v21, v1

    .line 130
    iget-object v1, v0, Landroidx/media3/exoplayer/dash/manifest/c;->k:Landroid/net/Uri;

    .line 132
    move-object/from16 v23, v1

    .line 134
    move-object/from16 v22, v2

    .line 136
    move-object/from16 v20, v3

    .line 138
    invoke-direct/range {v4 .. v24}, Landroidx/media3/exoplayer/dash/manifest/c;-><init>(JJJZJJJJLandroidx/media3/exoplayer/dash/manifest/h;Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/dash/manifest/l;Landroid/net/Uri;Ljava/util/List;)V

    .line 141
    return-object v4
.end method

.method public final d(I)Landroidx/media3/exoplayer/dash/manifest/g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 9
    return-object p1
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final f(I)J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 11
    iget-wide v0, p0, Landroidx/media3/exoplayer/dash/manifest/c;->b:J

    .line 13
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    cmp-long v4, v0, v2

    .line 20
    if-nez v4, :cond_0

    .line 22
    return-wide v2

    .line 23
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 25
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 31
    iget-wide v2, p1, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 33
    :goto_0
    sub-long/2addr v0, v2

    .line 34
    return-wide v0

    .line 35
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 37
    add-int/lit8 v1, p1, 0x1

    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 45
    iget-wide v0, v0, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 47
    iget-object v2, p0, Landroidx/media3/exoplayer/dash/manifest/c;->m:Ljava/util/List;

    .line 49
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 55
    iget-wide v2, p1, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 57
    goto :goto_0
.end method

.method public final g(I)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/dash/manifest/c;->f(I)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
