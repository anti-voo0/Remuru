.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;
.source "DefaultFileRegion.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;


# static fields
.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final count:J

.field private final f:Ljava/io/File;

.field private file:Ljava/nio/channels/FileChannel;

.field private final position:J

.field private transferred:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/io/File;JJ)V
    .locals 1

    .prologue
    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;-><init>()V

    .line 7
    const-string v0, "file"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/io/File;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->f:Ljava/io/File;

    .line 8
    const-string p1, "position"

    invoke-static {p2, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->position:J

    .line 9
    const-string p1, "count"

    invoke-static {p4, p5, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    return-void
.end method

.method public constructor <init>(Ljava/nio/channels/FileChannel;JJ)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;-><init>()V

    .line 2
    const-string v0, "fileChannel"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/nio/channels/FileChannel;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 3
    const-string p1, "position"

    invoke-static {p2, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->position:J

    .line 4
    const-string p1, "count"

    invoke-static {p4, p5, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->f:Ljava/io/File;

    return-void
.end method

.method static validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;J)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/FileChannel;->size()J

    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    .line 9
    sub-long/2addr v2, p1

    .line 10
    iget-wide v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->position:J

    .line 12
    add-long/2addr v4, v2

    .line 13
    add-long/2addr v4, p1

    .line 14
    cmp-long p1, v4, v0

    .line 16
    if-gtz p1, :cond_0

    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 21
    const-string p2, "Underlying file size "

    .line 23
    const-string v2, " smaller then requested count "

    .line 25
    invoke-static {p2, v0, v1, v2}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    move-result-object p2

    .line 29
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    .line 31
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p0

    .line 38
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p1
.end method


# virtual methods
.method public count()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    .line 3
    return-wide v0
.end method

.method protected deallocate()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 9
    :try_start_0
    invoke-virtual {v0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-void

    .line 13
    :catch_0
    move-exception v0

    .line 14
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 16
    const-string v2, "Failed to close a file."

    .line 18
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    :goto_0
    return-void
.end method

.method public isOpen()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public open()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->isOpen()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 13
    new-instance v0, Ljava/io/RandomAccessFile;

    .line 15
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->f:Ljava/io/File;

    .line 17
    const-string v2, "r"

    .line 19
    invoke-direct {v0, v1, v2}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getChannel()Ljava/nio/channels/FileChannel;

    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 28
    :cond_0
    return-void
.end method

.method public position()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->position:J

    .line 3
    return-wide v0
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;
    .locals 0

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    move-result-object p1

    return-object p1
.end method

.method public transferTo(Ljava/nio/channels/WritableByteChannel;J)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    .line 3
    sub-long v5, v0, p2

    .line 5
    const-wide/16 v0, 0x0

    .line 7
    cmp-long v2, v5, v0

    .line 9
    if-ltz v2, :cond_4

    .line 11
    cmp-long v3, p2, v0

    .line 13
    if-ltz v3, :cond_4

    .line 15
    if-nez v2, :cond_0

    .line 17
    return-wide v0

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->open()V

    .line 27
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->file:Ljava/nio/channels/FileChannel;

    .line 29
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->position:J

    .line 31
    add-long/2addr v3, p2

    .line 32
    move-object v7, p1

    .line 33
    invoke-virtual/range {v2 .. v7}, Ljava/nio/channels/FileChannel;->transferTo(JJLjava/nio/channels/WritableByteChannel;)J

    .line 36
    move-result-wide v2

    .line 37
    cmp-long p1, v2, v0

    .line 39
    if-lez p1, :cond_1

    .line 41
    iget-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->transferred:J

    .line 43
    add-long/2addr p1, v2

    .line 44
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->transferred:J

    .line 46
    return-wide v2

    .line 47
    :cond_1
    if-nez p1, :cond_2

    .line 49
    invoke-static {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;J)V

    .line 52
    :cond_2
    return-wide v2

    .line 53
    :cond_3
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;

    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;-><init>(I)V

    .line 59
    throw p1

    .line 60
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 62
    const-string v0, "position out of range: "

    .line 64
    const-string v1, " (expected: 0 - "

    .line 66
    invoke-static {v0, p2, p3, v1}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    move-result-object p2

    .line 70
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->count:J

    .line 72
    const-wide/16 v2, 0x1

    .line 74
    sub-long/2addr v0, v2

    .line 75
    const/16 p3, 0x29

    .line 77
    invoke-static {p2, v0, v1, p3}, Landroidx/activity/l;->a(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    .line 80
    move-result-object p2

    .line 81
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    throw p1
.end method

.method public transfered()J
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->transferred:J

    .line 3
    return-wide v0
.end method

.method public transferred()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->transferred:J

    .line 3
    return-wide v0
.end method
