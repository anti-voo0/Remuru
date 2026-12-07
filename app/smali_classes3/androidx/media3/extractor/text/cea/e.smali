.class abstract Landroidx/media3/extractor/text/cea/e;
.super Ljava/lang/Object;
.source "CeaDecoder.java"

# interfaces
.implements Landroidx/media3/extractor/text/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/cea/e$b;,
        Landroidx/media3/extractor/text/cea/e$c;
    }
.end annotation


# static fields
.field private static final h:I = 0xa

.field private static final i:I = 0x2


# instance fields
.field private final a:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/extractor/text/cea/e$b;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/extractor/text/o;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/extractor/text/cea/e$b;",
            ">;"
        }
    .end annotation
.end field

.field private d:Landroidx/media3/extractor/text/cea/e$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:J

.field private f:J

.field private g:J


# direct methods
.method public constructor <init>()V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayDeque;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 11
    const/4 v0, 0x0

    .line 12
    move v1, v0

    .line 13
    :goto_0
    const/16 v2, 0xa

    .line 15
    if-ge v1, v2, :cond_0

    .line 17
    iget-object v2, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 19
    new-instance v3, Landroidx/media3/extractor/text/cea/e$b;

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct {v3, v4}, Landroidx/media3/extractor/text/cea/e$b;-><init>(Landroidx/media3/extractor/text/cea/e$a;)V

    .line 25
    invoke-virtual {v2, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v1, Ljava/util/ArrayDeque;

    .line 33
    invoke-direct {v1}, Ljava/util/ArrayDeque;-><init>()V

    .line 36
    iput-object v1, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 38
    :goto_1
    const/4 v1, 0x2

    .line 39
    if-ge v0, v1, :cond_1

    .line 41
    iget-object v1, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 43
    new-instance v2, Landroidx/media3/extractor/text/cea/e$c;

    .line 45
    new-instance v3, Landroidx/media3/extractor/text/cea/d;

    .line 47
    invoke-direct {v3, p0}, Landroidx/media3/extractor/text/cea/d;-><init>(Landroidx/media3/extractor/text/cea/e;)V

    .line 50
    invoke-direct {v2, v3}, Landroidx/media3/extractor/text/cea/e$c;-><init>(Landroidx/media3/decoder/e$a;)V

    .line 53
    invoke-virtual {v1, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    new-instance v0, Ljava/util/ArrayDeque;

    .line 61
    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    .line 64
    iput-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 66
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 71
    iput-wide v0, p0, Landroidx/media3/extractor/text/cea/e;->g:J

    .line 73
    return-void
.end method

.method private o(Landroidx/media3/extractor/text/cea/e$b;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 4
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/text/cea/e;->j()Landroidx/media3/extractor/text/o;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/extractor/text/n;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/extractor/text/cea/e;->n(Landroidx/media3/extractor/text/n;)V

    .line 6
    return-void
.end method

.method public final c(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/text/cea/e;->g:J

    .line 3
    return-void
.end method

.method public bridge synthetic d()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/extractor/text/cea/e;->i()Landroidx/media3/extractor/text/n;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/extractor/text/cea/e;->e:J

    .line 3
    return-void
.end method

.method public flush()V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/extractor/text/cea/e;->f:J

    .line 5
    iput-wide v0, p0, Landroidx/media3/extractor/text/cea/e;->e:J

    .line 7
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/media3/extractor/text/cea/e$b;

    .line 23
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    invoke-direct {p0, v0}, Landroidx/media3/extractor/text/cea/e;->o(Landroidx/media3/extractor/text/cea/e$b;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->d:Landroidx/media3/extractor/text/cea/e$b;

    .line 32
    if-eqz v0, :cond_1

    .line 34
    invoke-direct {p0, v0}, Landroidx/media3/extractor/text/cea/e;->o(Landroidx/media3/extractor/text/cea/e$b;)V

    .line 37
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Landroidx/media3/extractor/text/cea/e;->d:Landroidx/media3/extractor/text/cea/e$b;

    .line 40
    :cond_1
    return-void
.end method

.method protected abstract g()Landroidx/media3/extractor/text/j;
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method protected abstract h(Landroidx/media3/extractor/text/n;)V
.end method

.method public i()Landroidx/media3/extractor/text/n;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/text/SubtitleDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->d:Landroidx/media3/extractor/text/cea/e$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    const/4 v0, 0x0

    .line 20
    return-object v0

    .line 21
    :cond_1
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Landroidx/media3/extractor/text/cea/e$b;

    .line 29
    iput-object v0, p0, Landroidx/media3/extractor/text/cea/e;->d:Landroidx/media3/extractor/text/cea/e$b;

    .line 31
    return-object v0
.end method

.method public j()Landroidx/media3/extractor/text/o;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/text/SubtitleDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_3

    .line 18
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/media3/extractor/text/cea/e$b;

    .line 26
    invoke-static {v0}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    iget-wide v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 31
    iget-wide v2, p0, Landroidx/media3/extractor/text/cea/e;->e:J

    .line 33
    cmp-long v0, v0, v2

    .line 35
    if-gtz v0, :cond_3

    .line 37
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroidx/media3/extractor/text/cea/e$b;

    .line 45
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 51
    iget-object v1, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 53
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Landroidx/media3/extractor/text/o;

    .line 59
    const/4 v2, 0x4

    .line 60
    invoke-virtual {v1, v2}, Landroidx/media3/decoder/a;->e(I)V

    .line 63
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 66
    iget-object v2, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 68
    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 71
    return-object v1

    .line 72
    :cond_1
    invoke-virtual {p0, v0}, Landroidx/media3/extractor/text/cea/e;->h(Landroidx/media3/extractor/text/n;)V

    .line 75
    invoke-virtual {p0}, Landroidx/media3/extractor/text/cea/e;->m()Z

    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_2

    .line 81
    invoke-virtual {p0}, Landroidx/media3/extractor/text/cea/e;->g()Landroidx/media3/extractor/text/j;

    .line 84
    move-result-object v5

    .line 85
    iget-object v1, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 87
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 90
    move-result-object v1

    .line 91
    move-object v2, v1

    .line 92
    check-cast v2, Landroidx/media3/extractor/text/o;

    .line 94
    iget-wide v3, v0, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 96
    const-wide v6, 0x7fffffffffffffffL

    .line 101
    invoke-virtual/range {v2 .. v7}, Landroidx/media3/extractor/text/o;->q(JLandroidx/media3/extractor/text/j;J)V

    .line 104
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 107
    iget-object v1, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 109
    invoke-virtual {v1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 112
    return-object v2

    .line 113
    :cond_2
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 116
    iget-object v1, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 118
    invoke-virtual {v1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 121
    goto :goto_0

    .line 122
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 123
    return-object v0
.end method

.method protected final k()Landroidx/media3/extractor/text/o;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/media3/extractor/text/o;

    .line 9
    return-object v0
.end method

.method protected final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/text/cea/e;->e:J

    .line 3
    return-wide v0
.end method

.method protected abstract m()Z
.end method

.method public n(Landroidx/media3/extractor/text/n;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/extractor/text/SubtitleDecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->d:Landroidx/media3/extractor/text/cea/e$b;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 11
    check-cast p1, Landroidx/media3/extractor/text/cea/e$b;

    .line 13
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 19
    iget-wide v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 21
    const-wide/high16 v2, -0x8000000000000000L

    .line 23
    cmp-long v2, v0, v2

    .line 25
    if-eqz v2, :cond_1

    .line 27
    iget-wide v2, p0, Landroidx/media3/extractor/text/cea/e;->g:J

    .line 29
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    cmp-long v4, v2, v4

    .line 36
    if-eqz v4, :cond_1

    .line 38
    cmp-long v0, v0, v2

    .line 40
    if-gez v0, :cond_1

    .line 42
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 45
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->a:Ljava/util/ArrayDeque;

    .line 47
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget-wide v0, p0, Landroidx/media3/extractor/text/cea/e;->f:J

    .line 53
    const-wide/16 v2, 0x1

    .line 55
    add-long/2addr v2, v0

    .line 56
    iput-wide v2, p0, Landroidx/media3/extractor/text/cea/e;->f:J

    .line 58
    invoke-static {p1, v0, v1}, Landroidx/media3/extractor/text/cea/e$b;->v(Landroidx/media3/extractor/text/cea/e$b;J)J

    .line 61
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->c:Ljava/util/ArrayDeque;

    .line 63
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 66
    :goto_1
    const/4 p1, 0x0

    .line 67
    iput-object p1, p0, Landroidx/media3/extractor/text/cea/e;->d:Landroidx/media3/extractor/text/cea/e$b;

    .line 69
    return-void
.end method

.method protected p(Landroidx/media3/extractor/text/o;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/extractor/text/o;->f()V

    .line 4
    iget-object v0, p0, Landroidx/media3/extractor/text/cea/e;->b:Ljava/util/ArrayDeque;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 9
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
