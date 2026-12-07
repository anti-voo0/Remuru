.class public final Lokio/t0;
.super Ljava/lang/Object;
.source "PeekSource.kt"

# interfaces
.implements Lokio/c1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPeekSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekSource.kt\nokio/PeekSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\rR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Lokio/t0;",
        "Lokio/c1;",
        "Lokio/n;",
        "upstream",
        "<init>",
        "(Lokio/n;)V",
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
        "Lokio/n;",
        "b",
        "Lokio/l;",
        "buffer",
        "Lokio/x0;",
        "c",
        "Lokio/x0;",
        "expectedSegment",
        "",
        "d",
        "expectedPos",
        "",
        "e",
        "Z",
        "closed",
        "f",
        "J",
        "pos",
        "okio"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPeekSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekSource.kt\nokio/PeekSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lokio/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lokio/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Lokio/x0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:I

.field private e:Z

.field private f:J


# direct methods
.method public constructor <init>(Lokio/n;)V
    .locals 1
    .param p1    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "upstream"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lokio/t0;->a:Lokio/n;

    .line 11
    invoke-interface {p1}, Lokio/n;->getBuffer()Lokio/l;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lokio/t0;->b:Lokio/l;

    .line 17
    iget-object p1, p1, Lokio/l;->a:Lokio/x0;

    .line 19
    iput-object p1, p0, Lokio/t0;->c:Lokio/x0;

    .line 21
    if-eqz p1, :cond_0

    .line 23
    iget p1, p1, Lokio/x0;->b:I

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, -0x1

    .line 27
    :goto_0
    iput p1, p0, Lokio/t0;->d:I

    .line 29
    return-void
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 8
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v2, p2, v0

    .line 10
    if-ltz v2, :cond_6

    .line 12
    iget-boolean v3, p0, Lokio/t0;->e:Z

    .line 14
    if-nez v3, :cond_5

    .line 16
    iget-object v3, p0, Lokio/t0;->c:Lokio/x0;

    .line 18
    if-eqz v3, :cond_1

    .line 20
    iget-object v4, p0, Lokio/t0;->b:Lokio/l;

    .line 22
    iget-object v4, v4, Lokio/l;->a:Lokio/x0;

    .line 24
    if-ne v3, v4, :cond_0

    .line 26
    iget v3, p0, Lokio/t0;->d:I

    .line 28
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    iget v4, v4, Lokio/x0;->b:I

    .line 33
    if-ne v3, v4, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    const-string p2, "Peek source is invalid because upstream source was used"

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1

    .line 44
    :cond_1
    :goto_0
    if-nez v2, :cond_2

    .line 46
    return-wide v0

    .line 47
    :cond_2
    iget-object v0, p0, Lokio/t0;->a:Lokio/n;

    .line 49
    iget-wide v1, p0, Lokio/t0;->f:J

    .line 51
    const-wide/16 v3, 0x1

    .line 53
    add-long/2addr v1, v3

    .line 54
    invoke-interface {v0, v1, v2}, Lokio/n;->request(J)Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_3

    .line 60
    const-wide/16 p1, -0x1

    .line 62
    return-wide p1

    .line 63
    :cond_3
    iget-object v0, p0, Lokio/t0;->c:Lokio/x0;

    .line 65
    if-nez v0, :cond_4

    .line 67
    iget-object v0, p0, Lokio/t0;->b:Lokio/l;

    .line 69
    iget-object v0, v0, Lokio/l;->a:Lokio/x0;

    .line 71
    if-eqz v0, :cond_4

    .line 73
    iput-object v0, p0, Lokio/t0;->c:Lokio/x0;

    .line 75
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 78
    iget v0, v0, Lokio/x0;->b:I

    .line 80
    iput v0, p0, Lokio/t0;->d:I

    .line 82
    :cond_4
    iget-object v0, p0, Lokio/t0;->b:Lokio/l;

    .line 84
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 87
    move-result-wide v0

    .line 88
    iget-wide v2, p0, Lokio/t0;->f:J

    .line 90
    sub-long/2addr v0, v2

    .line 91
    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 94
    move-result-wide v6

    .line 95
    iget-object v2, p0, Lokio/t0;->b:Lokio/l;

    .line 97
    iget-wide v4, p0, Lokio/t0;->f:J

    .line 99
    move-object v3, p1

    .line 100
    invoke-virtual/range {v2 .. v7}, Lokio/l;->o(Lokio/l;JJ)Lokio/l;

    .line 103
    iget-wide p1, p0, Lokio/t0;->f:J

    .line 105
    add-long/2addr p1, v6

    .line 106
    iput-wide p1, p0, Lokio/t0;->f:J

    .line 108
    return-wide v6

    .line 109
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 111
    const-string p2, "closed"

    .line 113
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    throw p1

    .line 117
    :cond_6
    const-string p1, "byteCount < 0: "

    .line 119
    invoke-static {p1, p2, p3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 122
    move-result-object p1

    .line 123
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 125
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    move-result-object p1

    .line 129
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    throw p2
.end method

.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/t0;->a:Lokio/n;

    .line 3
    invoke-interface {v0}, Lokio/c1;->I()Lokio/f1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lokio/t0;->e:Z

    .line 4
    return-void
.end method
