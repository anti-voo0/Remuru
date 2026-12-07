.class final Landroidx/media3/exoplayer/source/w;
.super Ljava/lang/Object;
.source "ExternallyLoadedMediaPeriod.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/w$b;
    }
.end annotation


# instance fields
.field private final a:Landroid/net/Uri;

.field private final b:Landroidx/media3/exoplayer/source/v;

.field private final c:Landroidx/media3/exoplayer/source/f2;

.field private final d:[B

.field private final e:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/source/w$b;",
            ">;"
        }
    .end annotation
.end field

.field private h:Lcom/google/common/util/concurrent/t1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/t1<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/net/Uri;Ljava/lang/String;Landroidx/media3/exoplayer/source/v;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w;->a:Landroid/net/Uri;

    .line 6
    new-instance v0, Landroidx/media3/common/m0$b;

    .line 8
    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 11
    invoke-virtual {v0, p2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 17
    move-result-object p2

    .line 18
    iput-object p3, p0, Landroidx/media3/exoplayer/source/w;->b:Landroidx/media3/exoplayer/source/v;

    .line 20
    new-instance p3, Landroidx/media3/exoplayer/source/f2;

    .line 22
    new-instance v0, Landroidx/media3/common/q4;

    .line 24
    filled-new-array {p2}, [Landroidx/media3/common/m0;

    .line 27
    move-result-object p2

    .line 28
    const-string v1, ""

    .line 30
    invoke-direct {v0, v1, p2}, Landroidx/media3/common/q4;-><init>(Ljava/lang/String;[Landroidx/media3/common/m0;)V

    .line 33
    filled-new-array {v0}, [Landroidx/media3/common/q4;

    .line 36
    move-result-object p2

    .line 37
    invoke-direct {p3, p2}, Landroidx/media3/exoplayer/source/f2;-><init>([Landroidx/media3/common/q4;)V

    .line 40
    iput-object p3, p0, Landroidx/media3/exoplayer/source/w;->c:Landroidx/media3/exoplayer/source/f2;

    .line 42
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 45
    move-result-object p1

    .line 46
    sget-object p2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 48
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w;->d:[B

    .line 54
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 56
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 59
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 61
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 63
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 66
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 68
    new-instance p1, Ljava/util/ArrayList;

    .line 70
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 73
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w;->g:Ljava/util/ArrayList;

    .line 75
    return-void
.end method

.method static synthetic b(Landroidx/media3/exoplayer/source/w;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/w;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/source/w;)Ljava/util/concurrent/atomic/AtomicReference;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/w;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    return-object p0
.end method

.method static synthetic m(Landroidx/media3/exoplayer/source/w;)Landroidx/media3/exoplayer/source/f2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/w;->c:Landroidx/media3/exoplayer/source/f2;

    .line 3
    return-object p0
.end method

.method static synthetic n(Landroidx/media3/exoplayer/source/w;)[B
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/source/w;->d:[B

    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/w;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method public c(JLandroidx/media3/exoplayer/o5;)J
    .locals 0

    .prologue
    .line 1
    return-wide p1
.end method

.method public d()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/w;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-wide/high16 v0, -0x8000000000000000L

    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 14
    return-wide v0
.end method

.method public e(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public f(Landroidx/media3/exoplayer/w3;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/w;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 9
    return p1
.end method

.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/w;->e:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-wide/high16 v0, -0x8000000000000000L

    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-wide/16 v0, 0x0

    .line 14
    return-wide v0
.end method

.method public j(J)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/w;->g:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/source/w;->g:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/exoplayer/source/w$b;

    .line 18
    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/w$b;->a()V

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-wide p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    return-wide v0
.end method

.method public o()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/w;->h:Lcom/google/common/util/concurrent/t1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 9
    :cond_0
    return-void
.end method

.method public p()Landroidx/media3/exoplayer/source/f2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/w;->c:Landroidx/media3/exoplayer/source/f2;

    .line 3
    return-object v0
.end method

.method public s([Landroidx/media3/exoplayer/trackselection/v;[Z[Landroidx/media3/exoplayer/source/q1;[ZJ)J
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_3

    .line 5
    aget-object v1, p3, v0

    .line 7
    if-eqz v1, :cond_1

    .line 9
    aget-object v2, p1, v0

    .line 11
    if-eqz v2, :cond_0

    .line 13
    aget-boolean v2, p2, v0

    .line 15
    if-nez v2, :cond_1

    .line 17
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/w;->g:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 22
    const/4 v1, 0x0

    .line 23
    aput-object v1, p3, v0

    .line 25
    :cond_1
    aget-object v1, p3, v0

    .line 27
    if-nez v1, :cond_2

    .line 29
    aget-object v1, p1, v0

    .line 31
    if-eqz v1, :cond_2

    .line 33
    new-instance v1, Landroidx/media3/exoplayer/source/w$b;

    .line 35
    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/w$b;-><init>(Landroidx/media3/exoplayer/source/w;)V

    .line 38
    iget-object v2, p0, Landroidx/media3/exoplayer/source/w;->g:Ljava/util/ArrayList;

    .line 40
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    aput-object v1, p3, v0

    .line 45
    const/4 v1, 0x1

    .line 46
    aput-boolean v1, p4, v0

    .line 48
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    return-wide p5
.end method

.method public u()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public v(Landroidx/media3/exoplayer/source/r0$a;J)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/r0$a;->h(Landroidx/media3/exoplayer/source/r0;)V

    .line 4
    iget-object p1, p0, Landroidx/media3/exoplayer/source/w;->b:Landroidx/media3/exoplayer/source/v;

    .line 6
    new-instance p2, Landroidx/media3/exoplayer/source/v$a;

    .line 8
    iget-object p3, p0, Landroidx/media3/exoplayer/source/w;->a:Landroid/net/Uri;

    .line 10
    invoke-direct {p2, p3}, Landroidx/media3/exoplayer/source/v$a;-><init>(Landroid/net/Uri;)V

    .line 13
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/source/v;->a(Landroidx/media3/exoplayer/source/v$a;)Lcom/google/common/util/concurrent/t1;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/source/w;->h:Lcom/google/common/util/concurrent/t1;

    .line 19
    new-instance p2, Landroidx/media3/exoplayer/source/w$a;

    .line 21
    invoke-direct {p2, p0}, Landroidx/media3/exoplayer/source/w$a;-><init>(Landroidx/media3/exoplayer/source/w;)V

    .line 24
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 27
    move-result-object p3

    .line 28
    invoke-static {p1, p2, p3}, Lcom/google/common/util/concurrent/h1;->c(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/e1;Ljava/util/concurrent/Executor;)V

    .line 31
    return-void
.end method

.method public x(JZ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
