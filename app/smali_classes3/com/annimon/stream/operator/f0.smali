.class public Lcom/annimon/stream/operator/f0;
.super Lcom/annimon/stream/iterator/g$b;
.source "IntLimit.java"


# instance fields
.field private final a:Lcom/annimon/stream/iterator/g$b;

.field private final b:J

.field private c:J


# direct methods
.method public constructor <init>(Lcom/annimon/stream/iterator/g$b;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/annimon/stream/operator/f0;->a:Lcom/annimon/stream/iterator/g$b;

    .line 6
    iput-wide p2, p0, Lcom/annimon/stream/operator/f0;->b:J

    .line 8
    const-wide/16 p1, 0x0

    .line 10
    iput-wide p1, p0, Lcom/annimon/stream/operator/f0;->c:J

    .line 12
    return-void
.end method


# virtual methods
.method public b()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/annimon/stream/operator/f0;->c:J

    .line 3
    const-wide/16 v2, 0x1

    .line 5
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, Lcom/annimon/stream/operator/f0;->c:J

    .line 8
    iget-object v0, p0, Lcom/annimon/stream/operator/f0;->a:Lcom/annimon/stream/iterator/g$b;

    .line 10
    invoke-virtual {v0}, Lcom/annimon/stream/iterator/g$b;->b()I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public hasNext()Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/annimon/stream/operator/f0;->c:J

    .line 3
    iget-wide v2, p0, Lcom/annimon/stream/operator/f0;->b:J

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-gez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/annimon/stream/operator/f0;->a:Lcom/annimon/stream/iterator/g$b;

    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method
