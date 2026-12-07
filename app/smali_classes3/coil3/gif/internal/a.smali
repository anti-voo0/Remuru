.class public final Lcoil3/gif/internal/a;
.super Lokio/y;
.source "FrameDelayRewritingSource.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcoil3/gif/internal/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcoil3/gif/internal/a;",
        "Lokio/y;",
        "Lokio/c1;",
        "delegate",
        "<init>",
        "(Lokio/c1;)V",
        "Lokio/o;",
        "bytes",
        "",
        "J0",
        "(Lokio/o;)J",
        "Lokio/l;",
        "sink",
        "byteCount",
        "c",
        "(Lokio/l;J)J",
        "",
        "request",
        "(J)Z",
        "D4",
        "b",
        "Lokio/l;",
        "buffer",
        "a",
        "coil-gif_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final c:Lcoil3/gif/internal/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:I = 0x4

.field private static final f:I = 0x2

.field private static final g:I = 0xa


# instance fields
.field private final b:Lokio/l;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcoil3/gif/internal/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcoil3/gif/internal/a;->c:Lcoil3/gif/internal/a$a;

    .line 8
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 10
    const-string v1, "0021F904"

    .line 12
    invoke-virtual {v0, v1}, Lokio/o$a;->i(Ljava/lang/String;)Lokio/o;

    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcoil3/gif/internal/a;->d:Lokio/o;

    .line 18
    return-void
.end method

.method public constructor <init>(Lokio/c1;)V
    .locals 0
    .param p1    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lokio/y;-><init>(Lokio/c1;)V

    .line 4
    new-instance p1, Lokio/l;

    .line 6
    invoke-direct {p1}, Lokio/l;-><init>()V

    .line 9
    iput-object p1, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 11
    return-void
.end method

.method private final J0(Lokio/o;)J
    .locals 10

    .prologue
    .line 1
    const-wide/16 v0, -0x1

    .line 3
    move-wide v2, v0

    .line 4
    :cond_0
    iget-object v4, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 6
    const/4 v5, 0x0

    .line 7
    invoke-virtual {p1, v5}, Lokio/o;->G(I)B

    .line 10
    move-result v5

    .line 11
    const-wide/16 v6, 0x1

    .line 13
    add-long/2addr v6, v2

    .line 14
    const-wide v8, 0x7fffffffffffffffL

    .line 19
    invoke-virtual/range {v4 .. v9}, Lokio/l;->U2(BJJ)J

    .line 22
    move-result-wide v2

    .line 23
    cmp-long v4, v2, v0

    .line 25
    if-eqz v4, :cond_1

    .line 27
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 30
    move-result v4

    .line 31
    int-to-long v4, v4

    .line 32
    invoke-direct {p0, v4, v5}, Lcoil3/gif/internal/a;->request(J)Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 38
    iget-object v4, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 40
    invoke-virtual {v4, v2, v3, p1}, Lokio/l;->Y0(JLokio/o;)Z

    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_0

    .line 46
    :cond_1
    return-wide v2
.end method

.method private final c(Lokio/l;J)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lokio/l;->D4(Lokio/l;J)J

    .line 6
    move-result-wide p1

    .line 7
    const-wide/16 v0, 0x0

    .line 9
    cmp-long p3, p1, v0

    .line 11
    if-gez p3, :cond_0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    return-wide p1
.end method

.method private final request(J)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 3
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 6
    move-result-wide v0

    .line 7
    cmp-long v0, v0, p1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ltz v0, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    iget-object v0, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 15
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 18
    move-result-wide v2

    .line 19
    sub-long/2addr p1, v2

    .line 20
    iget-object v0, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 22
    invoke-super {p0, v0, p1, p2}, Lokio/y;->D4(Lokio/l;J)J

    .line 25
    move-result-wide v2

    .line 26
    cmp-long p1, v2, p1

    .line 28
    if-nez p1, :cond_1

    .line 30
    return v1

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return p1
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 10
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p2, p3}, Lcoil3/gif/internal/a;->request(J)Z

    .line 4
    iget-object v0, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 6
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, 0x0

    .line 12
    cmp-long v0, v0, v2

    .line 14
    const-wide/16 v4, -0x1

    .line 16
    if-nez v0, :cond_1

    .line 18
    cmp-long p1, p2, v2

    .line 20
    if-nez p1, :cond_0

    .line 22
    return-wide v2

    .line 23
    :cond_0
    return-wide v4

    .line 24
    :cond_1
    move-wide v0, v2

    .line 25
    :cond_2
    :goto_0
    sget-object v6, Lcoil3/gif/internal/a;->d:Lokio/o;

    .line 27
    invoke-direct {p0, v6}, Lcoil3/gif/internal/a;->J0(Lokio/o;)J

    .line 30
    move-result-wide v6

    .line 31
    cmp-long v8, v6, v4

    .line 33
    if-eqz v8, :cond_4

    .line 35
    const/4 v8, 0x4

    .line 36
    int-to-long v8, v8

    .line 37
    add-long/2addr v6, v8

    .line 38
    invoke-direct {p0, p1, v6, v7}, Lcoil3/gif/internal/a;->c(Lokio/l;J)J

    .line 41
    move-result-wide v6

    .line 42
    add-long/2addr v0, v6

    .line 43
    const-wide/16 v6, 0x5

    .line 45
    invoke-direct {p0, v6, v7}, Lcoil3/gif/internal/a;->request(J)Z

    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_2

    .line 51
    iget-object v6, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 53
    const-wide/16 v7, 0x4

    .line 55
    invoke-virtual {v6, v7, v8}, Lokio/l;->y(J)B

    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_3

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    iget-object v6, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 64
    const-wide/16 v7, 0x2

    .line 66
    invoke-virtual {v6, v7, v8}, Lokio/l;->y(J)B

    .line 69
    move-result v6

    .line 70
    invoke-static {v6}, Lkotlin/UByte;->h(B)B

    .line 73
    and-int/lit16 v6, v6, 0xff

    .line 75
    shl-int/lit8 v6, v6, 0x8

    .line 77
    iget-object v7, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 79
    const-wide/16 v8, 0x1

    .line 81
    invoke-virtual {v7, v8, v9}, Lokio/l;->y(J)B

    .line 84
    move-result v7

    .line 85
    and-int/lit16 v7, v7, 0xff

    .line 87
    or-int/2addr v6, v7

    .line 88
    const/4 v7, 0x2

    .line 89
    if-ge v6, v7, :cond_2

    .line 91
    iget-object v6, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 93
    invoke-virtual {v6, v2, v3}, Lokio/l;->y(J)B

    .line 96
    move-result v6

    .line 97
    invoke-virtual {p1, v6}, Lokio/l;->p0(I)Lokio/l;

    .line 100
    const/16 v6, 0xa

    .line 102
    invoke-virtual {p1, v6}, Lokio/l;->p0(I)Lokio/l;

    .line 105
    const/4 v6, 0x0

    .line 106
    invoke-virtual {p1, v6}, Lokio/l;->p0(I)Lokio/l;

    .line 109
    iget-object v6, p0, Lcoil3/gif/internal/a;->b:Lokio/l;

    .line 111
    const-wide/16 v7, 0x3

    .line 113
    invoke-virtual {v6, v7, v8}, Lokio/l;->skip(J)V

    .line 116
    goto :goto_0

    .line 117
    :cond_4
    cmp-long v6, v0, p2

    .line 119
    if-gez v6, :cond_5

    .line 121
    sub-long/2addr p2, v0

    .line 122
    invoke-direct {p0, p1, p2, p3}, Lcoil3/gif/internal/a;->c(Lokio/l;J)J

    .line 125
    move-result-wide p1

    .line 126
    add-long/2addr v0, p1

    .line 127
    :cond_5
    cmp-long p1, v0, v2

    .line 129
    if-nez p1, :cond_6

    .line 131
    return-wide v4

    .line 132
    :cond_6
    return-wide v0
.end method
