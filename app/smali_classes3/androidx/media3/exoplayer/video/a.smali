.class public final Landroidx/media3/exoplayer/video/a;
.super Ljava/lang/Object;
.source "Av1SampleDependencyParser.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final c:I = 0x8

.field private static final d:I = 0x1f4


# instance fields
.field private final a:Ljava/nio/ByteBuffer;

.field private b:Landroidx/media3/container/i$e;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/16 v0, 0x1f4

    .line 6
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 12
    return-void
.end method

.method private a(Landroidx/media3/container/i$d;Z)Z
    .locals 4

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/container/i$d;->a:I

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_4

    .line 7
    const/16 v1, 0xf

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x3

    .line 13
    const/4 v3, 0x0

    .line 14
    if-ne v0, v1, :cond_1

    .line 16
    if-nez p2, :cond_1

    .line 18
    return v3

    .line 19
    :cond_1
    const/4 p2, 0x6

    .line 20
    if-eq v0, p2, :cond_2

    .line 22
    if-ne v0, v1, :cond_3

    .line 24
    :cond_2
    iget-object p2, p0, Landroidx/media3/exoplayer/video/a;->b:Landroidx/media3/container/i$e;

    .line 26
    if-eqz p2, :cond_3

    .line 28
    invoke-static {p2, p1}, Landroidx/media3/container/i$b;->b(Landroidx/media3/container/i$e;Landroidx/media3/container/i$d;)Landroidx/media3/container/i$b;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_3

    .line 34
    invoke-virtual {p1}, Landroidx/media3/container/i$b;->a()Z

    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_3

    .line 40
    return v2

    .line 41
    :cond_3
    return v3

    .line 42
    :cond_4
    :goto_0
    return v2
.end method

.method private b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 10
    return-void
.end method

.method private f(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/container/i$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/container/i$d;

    .line 14
    iget v1, v1, Landroidx/media3/container/i$d;->a:I

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne v1, v2, :cond_0

    .line 19
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroidx/media3/container/i$d;

    .line 25
    invoke-static {v1}, Landroidx/media3/container/i$e;->a(Landroidx/media3/container/i$d;)Landroidx/media3/container/i$e;

    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Landroidx/media3/exoplayer/video/a;->b:Landroidx/media3/container/i$e;

    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return-void
.end method


# virtual methods
.method public c(Ljava/nio/ByteBuffer;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 8
    move-result v1

    .line 9
    add-int/lit16 v2, v0, 0x1f4

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 14
    move-result v2

    .line 15
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 18
    iget-object v2, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 20
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 23
    iget-object v2, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 25
    invoke-virtual {v2, p1}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 28
    iget-object v2, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 30
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 33
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 36
    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 39
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->b:Landroidx/media3/container/i$e;

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/a;->b()V

    .line 7
    return-void
.end method

.method public e(Ljava/nio/ByteBuffer;Z)I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->a:Ljava/nio/ByteBuffer;

    .line 11
    invoke-static {v0}, Landroidx/media3/container/i;->e(Ljava/nio/ByteBuffer;)Ljava/util/List;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/a;->f(Ljava/util/List;)V

    .line 18
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/a;->b()V

    .line 21
    :cond_0
    invoke-static {p1}, Landroidx/media3/container/i;->e(Ljava/nio/ByteBuffer;)Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/a;->f(Ljava/util/List;)V

    .line 28
    check-cast v0, Ljava/util/ArrayList;

    .line 30
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x1

    .line 35
    sub-int/2addr v1, v2

    .line 36
    const/4 v3, 0x0

    .line 37
    :goto_0
    if-ltz v1, :cond_3

    .line 39
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Landroidx/media3/container/i$d;

    .line 45
    invoke-direct {p0, v4, p2}, Landroidx/media3/exoplayer/video/a;->a(Landroidx/media3/container/i$d;Z)Z

    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_3

    .line 51
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Landroidx/media3/container/i$d;

    .line 57
    iget v4, v4, Landroidx/media3/container/i$d;->a:I

    .line 59
    const/4 v5, 0x6

    .line 60
    if-eq v4, v5, :cond_1

    .line 62
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Landroidx/media3/container/i$d;

    .line 68
    iget v4, v4, Landroidx/media3/container/i$d;->a:I

    .line 70
    const/4 v5, 0x3

    .line 71
    if-ne v4, v5, :cond_2

    .line 73
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 75
    :cond_2
    add-int/lit8 v1, v1, -0x1

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    if-gt v3, v2, :cond_6

    .line 80
    add-int/lit8 p2, v1, 0x1

    .line 82
    const/16 v2, 0x8

    .line 84
    if-lt p2, v2, :cond_4

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    if-ltz v1, :cond_5

    .line 89
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Landroidx/media3/container/i$d;

    .line 95
    iget-object p1, p1, Landroidx/media3/container/i$d;->b:Ljava/nio/ByteBuffer;

    .line 97
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 100
    move-result p1

    .line 101
    return p1

    .line 102
    :cond_5
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 105
    move-result p1

    .line 106
    return p1

    .line 107
    :cond_6
    :goto_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 110
    move-result p1

    .line 111
    return p1
.end method
