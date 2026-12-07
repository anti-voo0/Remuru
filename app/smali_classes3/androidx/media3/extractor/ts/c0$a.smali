.class final Landroidx/media3/extractor/ts/c0$a;
.super Ljava/lang/Object;
.source "PsExtractor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/ts/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final i:I = 0x40


# instance fields
.field private final a:Landroidx/media3/extractor/ts/m;

.field private final b:Landroidx/media3/common/util/c1;

.field private final c:Landroidx/media3/common/util/r0;

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:I

.field private h:J


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/ts/m;Landroidx/media3/common/util/c1;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/c0$a;->a:Landroidx/media3/extractor/ts/m;

    .line 6
    iput-object p2, p0, Landroidx/media3/extractor/ts/c0$a;->b:Landroidx/media3/common/util/c1;

    .line 8
    new-instance p1, Landroidx/media3/common/util/r0;

    .line 10
    const/16 p2, 0x40

    .line 12
    new-array v0, p2, [B

    .line 14
    invoke-direct {p1, v0, p2}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 17
    iput-object p1, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 19
    return-void
.end method

.method private b()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 8
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/c0$a;->d:Z

    .line 16
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 18
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 21
    move-result v0

    .line 22
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/c0$a;->e:Z

    .line 24
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 26
    const/4 v2, 0x6

    .line 27
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 30
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 32
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 35
    move-result v0

    .line 36
    iput v0, p0, Landroidx/media3/extractor/ts/c0$a;->g:I

    .line 38
    return-void
.end method

.method private c()V
    .locals 10

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/extractor/ts/c0$a;->h:J

    .line 5
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/c0$a;->d:Z

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 11
    const/4 v1, 0x4

    .line 12
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 17
    const/4 v2, 0x3

    .line 18
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 21
    move-result v0

    .line 22
    int-to-long v3, v0

    .line 23
    const/16 v0, 0x1e

    .line 25
    shl-long/2addr v3, v0

    .line 26
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 28
    const/4 v6, 0x1

    .line 29
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 32
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 34
    const/16 v7, 0xf

    .line 36
    invoke-virtual {v5, v7}, Landroidx/media3/common/util/r0;->h(I)I

    .line 39
    move-result v5

    .line 40
    shl-int/2addr v5, v7

    .line 41
    int-to-long v8, v5

    .line 42
    or-long/2addr v3, v8

    .line 43
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 45
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 48
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 50
    invoke-virtual {v5, v7}, Landroidx/media3/common/util/r0;->h(I)I

    .line 53
    move-result v5

    .line 54
    int-to-long v8, v5

    .line 55
    or-long/2addr v3, v8

    .line 56
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 58
    invoke-virtual {v5, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 61
    iget-boolean v5, p0, Landroidx/media3/extractor/ts/c0$a;->f:Z

    .line 63
    if-nez v5, :cond_0

    .line 65
    iget-boolean v5, p0, Landroidx/media3/extractor/ts/c0$a;->e:Z

    .line 67
    if-eqz v5, :cond_0

    .line 69
    iget-object v5, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 71
    invoke-virtual {v5, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 74
    iget-object v1, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 76
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 79
    move-result v1

    .line 80
    int-to-long v1, v1

    .line 81
    shl-long v0, v1, v0

    .line 83
    iget-object v2, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 85
    invoke-virtual {v2, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 88
    iget-object v2, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 90
    invoke-virtual {v2, v7}, Landroidx/media3/common/util/r0;->h(I)I

    .line 93
    move-result v2

    .line 94
    shl-int/2addr v2, v7

    .line 95
    int-to-long v8, v2

    .line 96
    or-long/2addr v0, v8

    .line 97
    iget-object v2, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 99
    invoke-virtual {v2, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 102
    iget-object v2, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 104
    invoke-virtual {v2, v7}, Landroidx/media3/common/util/r0;->h(I)I

    .line 107
    move-result v2

    .line 108
    int-to-long v7, v2

    .line 109
    or-long/2addr v0, v7

    .line 110
    iget-object v2, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 112
    invoke-virtual {v2, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 115
    iget-object v2, p0, Landroidx/media3/extractor/ts/c0$a;->b:Landroidx/media3/common/util/c1;

    .line 117
    invoke-virtual {v2, v0, v1}, Landroidx/media3/common/util/c1;->b(J)J

    .line 120
    iput-boolean v6, p0, Landroidx/media3/extractor/ts/c0$a;->f:Z

    .line 122
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->b:Landroidx/media3/common/util/c1;

    .line 124
    invoke-virtual {v0, v3, v4}, Landroidx/media3/common/util/c1;->b(J)J

    .line 127
    move-result-wide v0

    .line 128
    iput-wide v0, p0, Landroidx/media3/extractor/ts/c0$a;->h:J

    .line 130
    :cond_1
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/s0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 3
    iget-object v0, v0, Landroidx/media3/common/util/r0;->a:[B

    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {p1, v0, v2, v1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 10
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 12
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->q(I)V

    .line 15
    invoke-direct {p0}, Landroidx/media3/extractor/ts/c0$a;->b()V

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 20
    iget-object v0, v0, Landroidx/media3/common/util/r0;->a:[B

    .line 22
    iget v1, p0, Landroidx/media3/extractor/ts/c0$a;->g:I

    .line 24
    invoke-virtual {p1, v0, v2, v1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 27
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->c:Landroidx/media3/common/util/r0;

    .line 29
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->q(I)V

    .line 32
    invoke-direct {p0}, Landroidx/media3/extractor/ts/c0$a;->c()V

    .line 35
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->a:Landroidx/media3/extractor/ts/m;

    .line 37
    iget-wide v3, p0, Landroidx/media3/extractor/ts/c0$a;->h:J

    .line 39
    const/4 v1, 0x4

    .line 40
    invoke-interface {v0, v3, v4, v1}, Landroidx/media3/extractor/ts/m;->d(JI)V

    .line 43
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->a:Landroidx/media3/extractor/ts/m;

    .line 45
    invoke-interface {v0, p1}, Landroidx/media3/extractor/ts/m;->a(Landroidx/media3/common/util/s0;)V

    .line 48
    iget-object p1, p0, Landroidx/media3/extractor/ts/c0$a;->a:Landroidx/media3/extractor/ts/m;

    .line 50
    invoke-interface {p1, v2}, Landroidx/media3/extractor/ts/m;->e(Z)V

    .line 53
    return-void
.end method

.method public d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/c0$a;->f:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/extractor/ts/c0$a;->a:Landroidx/media3/extractor/ts/m;

    .line 6
    invoke-interface {v0}, Landroidx/media3/extractor/ts/m;->b()V

    .line 9
    return-void
.end method
