.class public Landroidx/media3/exoplayer/upstream/l;
.super Ljava/lang/Object;
.source "DefaultLoadErrorHandlingPolicy.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/m;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final d:I = 0x3

.field public static final e:I = 0x6

.field public static final f:J = 0xea60L

.field public static final g:J = 0xea60L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final h:J = 0x493e0L

.field private static final i:I = -0x1


# instance fields
.field private final c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, -0x1

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/upstream/l;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/media3/exoplayer/upstream/l;->c:I

    return-void
.end method

.method private e(Ljava/lang/Throwable;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 3
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/upstream/l;->g(Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method private g(Ljava/lang/Throwable;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/common/ParserException;

    .line 3
    if-nez v0, :cond_1

    .line 5
    instance-of v0, p1, Ljava/io/FileNotFoundException;

    .line 7
    if-nez v0, :cond_1

    .line 9
    instance-of v0, p1, Landroidx/media3/datasource/HttpDataSource$CleartextNotPermittedException;

    .line 11
    if-nez v0, :cond_1

    .line 13
    instance-of v0, p1, Landroidx/media3/exoplayer/upstream/Loader$UnexpectedLoaderException;

    .line 15
    if-nez v0, :cond_1

    .line 17
    instance-of v0, p1, Landroidx/media3/datasource/DataSourceException;

    .line 19
    if-eqz v0, :cond_0

    .line 21
    check-cast p1, Landroidx/media3/datasource/DataSourceException;

    .line 23
    iget p1, p1, Landroidx/media3/datasource/DataSourceException;->a:I

    .line 25
    const/16 v0, 0x7d8

    .line 27
    if-ne p1, v0, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1

    .line 32
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 33
    return p1
.end method


# virtual methods
.method public b(Landroidx/media3/exoplayer/upstream/m$a;Landroidx/media3/exoplayer/upstream/m$d;)Landroidx/media3/exoplayer/upstream/m$b;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object p2, p2, Landroidx/media3/exoplayer/upstream/m$d;->c:Ljava/io/IOException;

    .line 3
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/upstream/l;->f(Ljava/io/IOException;)Z

    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 10
    return-object v0

    .line 11
    :cond_0
    const/4 p2, 0x1

    .line 12
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/upstream/m$a;->a(I)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    new-instance p1, Landroidx/media3/exoplayer/upstream/m$b;

    .line 20
    const-wide/32 v0, 0x493e0

    .line 23
    invoke-direct {p1, p2, v0, v1}, Landroidx/media3/exoplayer/upstream/m$b;-><init>(IJ)V

    .line 26
    return-object p1

    .line 27
    :cond_1
    const/4 p2, 0x2

    .line 28
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/upstream/m$a;->a(I)Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 34
    new-instance p1, Landroidx/media3/exoplayer/upstream/m$b;

    .line 36
    const-wide/32 v0, 0xea60

    .line 39
    invoke-direct {p1, p2, v0, v1}, Landroidx/media3/exoplayer/upstream/m$b;-><init>(IJ)V

    .line 42
    return-object p1

    .line 43
    :cond_2
    return-object v0
.end method

.method public c(Landroidx/media3/exoplayer/upstream/m$d;)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/upstream/m$d;->c:Ljava/io/IOException;

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/upstream/l;->e(Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    return-wide v0

    .line 15
    :cond_0
    iget p1, p1, Landroidx/media3/exoplayer/upstream/m$d;->d:I

    .line 17
    add-int/lit8 p1, p1, -0x1

    .line 19
    mul-int/lit16 p1, p1, 0x3e8

    .line 21
    const/16 v0, 0x1388

    .line 23
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 26
    move-result p1

    .line 27
    int-to-long v0, p1

    .line 28
    return-wide v0
.end method

.method public d(I)I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/upstream/l;->c:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    const/4 v0, 0x7

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    const/4 p1, 0x6

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x3

    .line 12
    return p1

    .line 13
    :cond_1
    return v0
.end method

.method protected f(Ljava/io/IOException;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 9
    iget p1, p1, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->h:I

    .line 11
    const/16 v0, 0x193

    .line 13
    if-eq p1, v0, :cond_2

    .line 15
    const/16 v0, 0x194

    .line 17
    if-eq p1, v0, :cond_2

    .line 19
    const/16 v0, 0x19a

    .line 21
    if-eq p1, v0, :cond_2

    .line 23
    const/16 v0, 0x1a0

    .line 25
    if-eq p1, v0, :cond_2

    .line 27
    const/16 v0, 0x1f4

    .line 29
    if-eq p1, v0, :cond_2

    .line 31
    const/16 v0, 0x1f7

    .line 33
    if-ne p1, v0, :cond_1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return v1

    .line 37
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 38
    return p1
.end method
