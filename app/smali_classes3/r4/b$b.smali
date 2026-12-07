.class public final Lr4/b$b;
.super Ljava/lang/Object;
.source "MediaDataSourceFetcher.kt"

# interfaces
.implements Lokio/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0015\u00a8\u0006\u0019"
    }
    d2 = {
        "Lr4/b$b;",
        "Lokio/c1;",
        "Landroid/media/MediaDataSource;",
        "mediaDataSource",
        "<init>",
        "(Landroid/media/MediaDataSource;)V",
        "Lokio/l;",
        "sink",
        "",
        "byteCount",
        "D4",
        "(Lokio/l;J)J",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "",
        "close",
        "()V",
        "a",
        "Landroid/media/MediaDataSource;",
        "b",
        "J",
        "size",
        "c",
        "position",
        "coil-video_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroid/media/MediaDataSource;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:J

.field private c:J


# direct methods
.method public constructor <init>(Landroid/media/MediaDataSource;)V
    .locals 2
    .param p1    # Landroid/media/MediaDataSource;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lr4/b$b;->a:Landroid/media/MediaDataSource;

    .line 6
    invoke-virtual {p1}, Landroid/media/MediaDataSource;->getSize()J

    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Lr4/b$b;->b:J

    .line 12
    return-void
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 6
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-wide v0, p0, Lr4/b$b;->c:J

    .line 3
    iget-wide v2, p0, Lr4/b$b;->b:J

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-ltz v4, :cond_0

    .line 9
    const-wide/16 p1, -0x1

    .line 11
    return-wide p1

    .line 12
    :cond_0
    sub-long/2addr v2, v0

    .line 13
    invoke-static {p2, p3, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 16
    move-result-wide p2

    .line 17
    long-to-int v5, p2

    .line 18
    new-array v3, v5, [B

    .line 20
    iget-object v0, p0, Lr4/b$b;->a:Landroid/media/MediaDataSource;

    .line 22
    iget-wide v1, p0, Lr4/b$b;->c:J

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaDataSource;->readAt(J[BII)I

    .line 28
    move-result p2

    .line 29
    iget-wide v0, p0, Lr4/b$b;->c:J

    .line 31
    int-to-long v4, p2

    .line 32
    add-long/2addr v0, v4

    .line 33
    iput-wide v0, p0, Lr4/b$b;->c:J

    .line 35
    const/4 p3, 0x0

    .line 36
    invoke-virtual {p1, v3, p3, p2}, Lokio/l;->o0([BII)Lokio/l;

    .line 39
    return-wide v4
.end method

.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/f1;->f:Lokio/f1;

    .line 3
    return-object v0
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lr4/b$b;->a:Landroid/media/MediaDataSource;

    .line 3
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 6
    return-void
.end method
