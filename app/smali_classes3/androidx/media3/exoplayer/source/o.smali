.class public final Landroidx/media3/exoplayer/source/o;
.super Ljava/lang/Object;
.source "DefaultMediaSourceFactory.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/b1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/o$b;,
        Landroidx/media3/exoplayer/source/o$c;,
        Landroidx/media3/exoplayer/source/o$a;
    }
.end annotation


# static fields
.field private static final s:Ljava/lang/String;


# instance fields
.field private final c:Landroidx/media3/exoplayer/source/o$b;

.field private d:Landroidx/media3/datasource/o$a;

.field private e:Landroidx/media3/extractor/text/q$a;

.field private f:Landroidx/media3/exoplayer/source/s0$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:Landroidx/media3/exoplayer/source/v;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private h:Landroidx/media3/exoplayer/source/ads/a$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Landroidx/media3/common/c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroidx/media3/exoplayer/upstream/m;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:J

.field private l:J

.field private m:J

.field private n:F

.field private o:F

.field private p:Z

.field private q:Z

.field private r:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DMediaSourceFactory"

    sput-object v0, Landroidx/media3/exoplayer/source/o;->s:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/w$a;

    invoke-direct {v0, p1}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/o;-><init>(Landroidx/media3/datasource/o$a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/extractor/x;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/datasource/w$a;

    invoke-direct {v0, p1}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0, p2}, Landroidx/media3/exoplayer/source/o;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 3
    new-instance v0, Landroidx/media3/extractor/n;

    invoke-direct {v0}, Landroidx/media3/extractor/n;-><init>()V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/o;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 4
    new-instance v0, Landroidx/media3/extractor/text/g;

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/source/o;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;Landroidx/media3/extractor/text/q$a;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;Landroidx/media3/extractor/text/q$a;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->d:Landroidx/media3/datasource/o$a;

    .line 9
    iput-object p3, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/extractor/text/q$a;

    .line 10
    new-instance v0, Landroidx/media3/exoplayer/source/o$b;

    invoke-direct {v0, p2, p3}, Landroidx/media3/exoplayer/source/o$b;-><init>(Landroidx/media3/extractor/x;Landroidx/media3/extractor/text/q$a;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->o(Landroidx/media3/datasource/o$a;)V

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->k:J

    .line 13
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->l:J

    .line 14
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->m:J

    const p1, -0x800001

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/source/o;->n:F

    .line 16
    iput p1, p0, Landroidx/media3/exoplayer/source/o;->o:F

    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/o;->p:Z

    return-void
.end method

.method public static synthetic j(Landroidx/media3/exoplayer/source/o;Landroidx/media3/common/m0;)[Landroidx/media3/extractor/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/extractor/text/q$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/text/q$a;->a(Landroidx/media3/common/m0;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Landroidx/media3/extractor/text/m;

    .line 11
    iget-object p0, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/extractor/text/q$a;

    .line 13
    invoke-interface {p0, p1}, Landroidx/media3/extractor/text/q$a;->c(Landroidx/media3/common/m0;)Landroidx/media3/extractor/text/q;

    .line 16
    move-result-object p0

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {v0, p0, p1}, Landroidx/media3/extractor/text/m;-><init>(Landroidx/media3/extractor/text/q;Landroidx/media3/common/m0;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/o$c;

    .line 24
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/o$c;-><init>(Landroidx/media3/common/m0;)V

    .line 27
    :goto_0
    const/4 p0, 0x1

    .line 28
    new-array p0, p0, [Landroidx/media3/extractor/s;

    .line 30
    const/4 p1, 0x0

    .line 31
    aput-object v0, p0, p1

    .line 33
    return-object p0
.end method

.method static synthetic k(Ljava/lang/Class;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/source/o;->r(Ljava/lang/Class;)Landroidx/media3/exoplayer/source/s0$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic l(Ljava/lang/Class;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/o;->s(Ljava/lang/Class;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/s0$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static p(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Z)Landroidx/media3/exoplayer/source/s0;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 3
    iget-wide v1, v0, Landroidx/media3/common/z0$d;->b:J

    .line 5
    const-wide/16 v3, 0x0

    .line 7
    cmp-long v1, v1, v3

    .line 9
    if-nez v1, :cond_0

    .line 11
    iget-wide v1, v0, Landroidx/media3/common/z0$d;->d:J

    .line 13
    const-wide/high16 v3, -0x8000000000000000L

    .line 15
    cmp-long v1, v1, v3

    .line 17
    if-nez v1, :cond_0

    .line 19
    iget-boolean v0, v0, Landroidx/media3/common/z0$d;->f:Z

    .line 21
    if-nez v0, :cond_0

    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 26
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;-><init>(Landroidx/media3/exoplayer/source/s0;)V

    .line 29
    iget-object p1, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 31
    iget-wide v1, p1, Landroidx/media3/common/z0$d;->b:J

    .line 33
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->r(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 36
    iget-object p1, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 38
    iget-wide v1, p1, Landroidx/media3/common/z0$d;->d:J

    .line 40
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->o(J)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 43
    iget-object p1, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 45
    iget-boolean p1, p1, Landroidx/media3/common/z0$d;->g:Z

    .line 47
    xor-int/lit8 p1, p1, 0x1

    .line 49
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->m(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 52
    iget-object p1, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 54
    iget-boolean p1, p1, Landroidx/media3/common/z0$d;->e:Z

    .line 56
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->j(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 59
    iget-object p1, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 61
    iget-boolean p1, p1, Landroidx/media3/common/z0$d;->f:Z

    .line 63
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->p(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 66
    iget-object p0, p0, Landroidx/media3/common/z0;->f:Landroidx/media3/common/z0$d;

    .line 68
    iget-boolean p0, p0, Landroidx/media3/common/z0$d;->h:Z

    .line 70
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->k(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 73
    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->l(Z)Landroidx/media3/exoplayer/source/ClippingMediaSource$b;

    .line 76
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/ClippingMediaSource$b;->i()Landroidx/media3/exoplayer/source/ClippingMediaSource;

    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method private q(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/s0;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 8
    iget-object v0, v0, Landroidx/media3/common/z0$h;->d:Landroidx/media3/common/z0$b;

    .line 10
    if-nez v0, :cond_0

    .line 12
    return-object p2

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/o;->h:Landroidx/media3/exoplayer/source/ads/a$b;

    .line 15
    iget-object v8, p0, Landroidx/media3/exoplayer/source/o;->i:Landroidx/media3/common/c;

    .line 17
    const-string v2, "DMediaSourceFactory"

    .line 19
    if-eqz v1, :cond_1

    .line 21
    if-nez v8, :cond_2

    .line 23
    :cond_1
    move-object v3, p2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/ads/a$b;->a(Landroidx/media3/common/z0$b;)Landroidx/media3/exoplayer/source/ads/a;

    .line 28
    move-result-object v7

    .line 29
    if-nez v7, :cond_3

    .line 31
    const-string p1, "Playing media without ads, as no AdsLoader was provided."

    .line 33
    invoke-static {v2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    return-object p2

    .line 37
    :cond_3
    new-instance v2, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 39
    new-instance v4, Landroidx/media3/datasource/v;

    .line 41
    iget-object v1, v0, Landroidx/media3/common/z0$b;->a:Landroid/net/Uri;

    .line 43
    invoke-direct {v4, v1}, Landroidx/media3/datasource/v;-><init>(Landroid/net/Uri;)V

    .line 46
    iget-object v1, v0, Landroidx/media3/common/z0$b;->b:Ljava/lang/Object;

    .line 48
    if-eqz v1, :cond_4

    .line 50
    :goto_0
    move-object v5, v1

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    iget-object v1, p1, Landroidx/media3/common/z0;->a:Ljava/lang/String;

    .line 54
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 56
    iget-object p1, p1, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 58
    iget-object v0, v0, Landroidx/media3/common/z0$b;->a:Landroid/net/Uri;

    .line 60
    invoke-static {v1, p1, v0}, Lcom/google/common/collect/k6;->O(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 63
    move-result-object v1

    .line 64
    goto :goto_0

    .line 65
    :goto_1
    const/4 v9, 0x1

    .line 66
    const/4 v10, 0x0

    .line 67
    move-object v6, p0

    .line 68
    move-object v3, p2

    .line 69
    invoke-direct/range {v2 .. v10}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/datasource/v;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/source/ads/a;Landroidx/media3/common/c;ZZ)V

    .line 72
    return-object v2

    .line 73
    :goto_2
    const-string p1, "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider."

    .line 75
    invoke-static {v2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    return-object v3
.end method

.method private static r(Ljava/lang/Class;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/media3/exoplayer/source/s0$a;",
            ">;)",
            "Landroidx/media3/exoplayer/source/s0$a;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 5
    move-result-object p0

    .line 6
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroidx/media3/exoplayer/source/s0$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-object p0

    .line 13
    :catch_0
    move-exception p0

    .line 14
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 19
    throw v0
.end method

.method private static s(Ljava/lang/Class;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/media3/exoplayer/source/s0$a;",
            ">;",
            "Landroidx/media3/datasource/o$a;",
            ")",
            "Landroidx/media3/exoplayer/source/s0$a;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-class v0, Landroidx/media3/datasource/o$a;

    .line 3
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 10
    move-result-object p0

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/media3/exoplayer/source/s0$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 28
    throw p1
.end method


# virtual methods
.method public A(J)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->m:J

    .line 3
    return-object p0
.end method

.method public B(F)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/source/o;->o:F

    .line 3
    return-object p0
.end method

.method public C(J)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->l:J

    .line 3
    return-object p0
.end method

.method public D(F)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/source/o;->n:F

    .line 3
    return-object p0
.end method

.method public E(J)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/source/o;->k:J

    .line 3
    return-object p0
.end method

.method public F(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."

    .line 3
    invoke-static {p1, v0}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Landroidx/media3/exoplayer/upstream/m;

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/source/o;->j:Landroidx/media3/exoplayer/upstream/m;

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->t(Landroidx/media3/exoplayer/upstream/m;)V

    .line 16
    return-object p0
.end method

.method public G(Z)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/o;->q:Z

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 5
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->f(Landroidx/media3/exoplayer/source/o$b;Z)V

    .line 8
    return-object p0
.end method

.method public H(Landroidx/media3/exoplayer/source/ads/a$b;Landroidx/media3/common/c;)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->h:Landroidx/media3/exoplayer/source/ads/a$b;

    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    iput-object p2, p0, Landroidx/media3/exoplayer/source/o;->i:Landroidx/media3/common/c;

    .line 11
    return-object p0
.end method

.method public I(Landroidx/media3/exoplayer/source/s0$a;)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/s0$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    return-object p0
.end method

.method public J(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/extractor/text/q$a;

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->w(Landroidx/media3/extractor/text/q$a;)V

    .line 11
    return-object p0
.end method

.method public bridge synthetic a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/o;->J(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/exoplayer/source/o;

    .line 4
    return-object p0
.end method

.method public b(I)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->n(I)V

    .line 6
    return-object p0
.end method

.method public bridge synthetic c(Z)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/o;->n(Z)Landroidx/media3/exoplayer/source/o;

    .line 4
    return-object p0
.end method

.method public bridge synthetic d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/o;->x(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/o;

    .line 4
    return-object p0
.end method

.method public e()[I
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/o$b;->j()[I

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/o;->F(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/o;

    .line 4
    return-object p0
.end method

.method public bridge synthetic g(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/o;->v(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/o;

    .line 4
    return-object p0
.end method

.method public h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;
    .locals 10
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 8
    iget-object v0, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 10
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    const-string v1, "ssai"

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->f:Landroidx/media3/exoplayer/source/s0$a;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_0
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 36
    iget-object v0, v0, Landroidx/media3/common/z0$h;->b:Ljava/lang/String;

    .line 38
    const-string v1, "application/x-image-uri"

    .line 40
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 46
    new-instance v0, Landroidx/media3/exoplayer/source/x$b;

    .line 48
    iget-object v1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 50
    iget-wide v1, v1, Landroidx/media3/common/z0$h;->j:J

    .line 52
    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 55
    move-result-wide v1

    .line 56
    iget-object v3, p0, Landroidx/media3/exoplayer/source/o;->g:Landroidx/media3/exoplayer/source/v;

    .line 58
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/x$b;-><init>(JLandroidx/media3/exoplayer/source/v;)V

    .line 64
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/x$b;->j(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/x;

    .line 67
    move-result-object p1

    .line 68
    return-object p1

    .line 69
    :cond_1
    iget-object v0, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 71
    iget-object v1, v0, Landroidx/media3/common/z0$h;->a:Landroid/net/Uri;

    .line 73
    iget-object v0, v0, Landroidx/media3/common/z0$h;->b:Ljava/lang/String;

    .line 75
    invoke-static {v1, v0}, Landroidx/media3/common/util/r1;->i1(Landroid/net/Uri;Ljava/lang/String;)I

    .line 78
    move-result v0

    .line 79
    iget-object v1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 81
    iget-wide v1, v1, Landroidx/media3/common/z0$h;->j:J

    .line 83
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 88
    cmp-long v1, v1, v3

    .line 90
    const/4 v2, 0x1

    .line 91
    if-eqz v1, :cond_2

    .line 93
    iget-object v1, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 95
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/source/o$b;->s(I)V

    .line 98
    iget-object v1, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 100
    invoke-static {v1, v2}, Landroidx/media3/exoplayer/source/o$b;->g(Landroidx/media3/exoplayer/source/o$b;I)V

    .line 103
    :cond_2
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 105
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/source/o$b;->i(I)Landroidx/media3/exoplayer/source/s0$a;

    .line 108
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    iget-object v1, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 111
    invoke-virtual {v1}, Landroidx/media3/common/z0$g;->a()Landroidx/media3/common/z0$g$a;

    .line 114
    move-result-object v1

    .line 115
    iget-object v5, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 117
    iget-wide v5, v5, Landroidx/media3/common/z0$g;->a:J

    .line 119
    cmp-long v5, v5, v3

    .line 121
    if-nez v5, :cond_3

    .line 123
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/o;->k:J

    .line 125
    invoke-virtual {v1, v5, v6}, Landroidx/media3/common/z0$g$a;->k(J)Landroidx/media3/common/z0$g$a;

    .line 128
    :cond_3
    iget-object v5, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 130
    iget v5, v5, Landroidx/media3/common/z0$g;->d:F

    .line 132
    const v6, -0x800001

    .line 135
    cmpl-float v5, v5, v6

    .line 137
    if-nez v5, :cond_4

    .line 139
    iget v5, p0, Landroidx/media3/exoplayer/source/o;->n:F

    .line 141
    invoke-virtual {v1, v5}, Landroidx/media3/common/z0$g$a;->j(F)Landroidx/media3/common/z0$g$a;

    .line 144
    :cond_4
    iget-object v5, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 146
    iget v5, v5, Landroidx/media3/common/z0$g;->e:F

    .line 148
    cmpl-float v5, v5, v6

    .line 150
    if-nez v5, :cond_5

    .line 152
    iget v5, p0, Landroidx/media3/exoplayer/source/o;->o:F

    .line 154
    invoke-virtual {v1, v5}, Landroidx/media3/common/z0$g$a;->h(F)Landroidx/media3/common/z0$g$a;

    .line 157
    :cond_5
    iget-object v5, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 159
    iget-wide v5, v5, Landroidx/media3/common/z0$g;->b:J

    .line 161
    cmp-long v5, v5, v3

    .line 163
    if-nez v5, :cond_6

    .line 165
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/o;->l:J

    .line 167
    invoke-virtual {v1, v5, v6}, Landroidx/media3/common/z0$g$a;->i(J)Landroidx/media3/common/z0$g$a;

    .line 170
    :cond_6
    iget-object v5, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 172
    iget-wide v5, v5, Landroidx/media3/common/z0$g;->c:J

    .line 174
    cmp-long v5, v5, v3

    .line 176
    if-nez v5, :cond_7

    .line 178
    iget-wide v5, p0, Landroidx/media3/exoplayer/source/o;->m:J

    .line 180
    invoke-virtual {v1, v5, v6}, Landroidx/media3/common/z0$g$a;->g(J)Landroidx/media3/common/z0$g$a;

    .line 183
    :cond_7
    invoke-virtual {v1}, Landroidx/media3/common/z0$g$a;->f()Landroidx/media3/common/z0$g;

    .line 186
    move-result-object v1

    .line 187
    iget-object v5, p1, Landroidx/media3/common/z0;->d:Landroidx/media3/common/z0$g;

    .line 189
    invoke-virtual {v1, v5}, Landroidx/media3/common/z0$g;->equals(Ljava/lang/Object;)Z

    .line 192
    move-result v5

    .line 193
    if-nez v5, :cond_8

    .line 195
    invoke-virtual {p1}, Landroidx/media3/common/z0;->a()Landroidx/media3/common/z0$c;

    .line 198
    move-result-object p1

    .line 199
    invoke-virtual {p1, v1}, Landroidx/media3/common/z0$c;->y(Landroidx/media3/common/z0$g;)Landroidx/media3/common/z0$c;

    .line 202
    invoke-virtual {p1}, Landroidx/media3/common/z0$c;->a()Landroidx/media3/common/z0;

    .line 205
    move-result-object p1

    .line 206
    :cond_8
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 209
    move-result-object v0

    .line 210
    iget-object v1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 212
    iget-object v1, v1, Landroidx/media3/common/z0$h;->g:Lcom/google/common/collect/k6;

    .line 214
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 217
    move-result v5

    .line 218
    if-nez v5, :cond_e

    .line 220
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 223
    move-result v5

    .line 224
    add-int/2addr v5, v2

    .line 225
    new-array v2, v5, [Landroidx/media3/exoplayer/source/s0;

    .line 227
    const/4 v5, 0x0

    .line 228
    aput-object v0, v2, v5

    .line 230
    move v0, v5

    .line 231
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 234
    move-result v6

    .line 235
    if-ge v0, v6, :cond_d

    .line 237
    iget-boolean v6, p0, Landroidx/media3/exoplayer/source/o;->p:Z

    .line 239
    if-eqz v6, :cond_b

    .line 241
    new-instance v6, Landroidx/media3/common/m0$b;

    .line 243
    invoke-direct {v6}, Landroidx/media3/common/m0$b;-><init>()V

    .line 246
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 249
    move-result-object v7

    .line 250
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 252
    iget-object v7, v7, Landroidx/media3/common/z0$k;->b:Ljava/lang/String;

    .line 254
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 257
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 260
    move-result-object v7

    .line 261
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 263
    iget-object v7, v7, Landroidx/media3/common/z0$k;->c:Ljava/lang/String;

    .line 265
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 268
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 271
    move-result-object v7

    .line 272
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 274
    iget v7, v7, Landroidx/media3/common/z0$k;->d:I

    .line 276
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 279
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 282
    move-result-object v7

    .line 283
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 285
    iget v7, v7, Landroidx/media3/common/z0$k;->e:I

    .line 287
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 290
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 293
    move-result-object v7

    .line 294
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 296
    iget-object v7, v7, Landroidx/media3/common/z0$k;->f:Ljava/lang/String;

    .line 298
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0$b;->m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 301
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 304
    move-result-object v7

    .line 305
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 307
    iget-object v7, v7, Landroidx/media3/common/z0$k;->g:Ljava/lang/String;

    .line 309
    invoke-virtual {v6, v7}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 312
    invoke-virtual {v6}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 315
    move-result-object v6

    .line 316
    new-instance v7, Landroidx/media3/exoplayer/source/n;

    .line 318
    invoke-direct {v7, p0, v6}, Landroidx/media3/exoplayer/source/n;-><init>(Landroidx/media3/exoplayer/source/o;Landroidx/media3/common/m0;)V

    .line 321
    new-instance v8, Landroidx/media3/exoplayer/source/k1$b;

    .line 323
    iget-object v9, p0, Landroidx/media3/exoplayer/source/o;->d:Landroidx/media3/datasource/o$a;

    .line 325
    invoke-direct {v8, v9, v7}, Landroidx/media3/exoplayer/source/k1$b;-><init>(Landroidx/media3/datasource/o$a;Landroidx/media3/extractor/x;)V

    .line 328
    iget-object v7, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/extractor/text/q$a;

    .line 330
    invoke-interface {v7, v6}, Landroidx/media3/extractor/text/q$a;->a(Landroidx/media3/common/m0;)Z

    .line 333
    move-result v7

    .line 334
    if-eqz v7, :cond_9

    .line 336
    invoke-virtual {v6}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 339
    move-result-object v7

    .line 340
    const-string v9, "application/x-media3-cues"

    .line 342
    invoke-virtual {v7, v9}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 345
    iget-object v9, v6, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 347
    invoke-virtual {v7, v9}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 350
    iget-object v9, p0, Landroidx/media3/exoplayer/source/o;->e:Landroidx/media3/extractor/text/q$a;

    .line 352
    invoke-interface {v9, v6}, Landroidx/media3/extractor/text/q$a;->b(Landroidx/media3/common/m0;)I

    .line 355
    move-result v6

    .line 356
    invoke-virtual {v7, v6}, Landroidx/media3/common/m0$b;->Z(I)Landroidx/media3/common/m0$b;

    .line 359
    invoke-virtual {v7}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 362
    move-result-object v6

    .line 363
    :cond_9
    invoke-virtual {v8, v5, v6}, Landroidx/media3/exoplayer/source/k1$b;->m(ILandroidx/media3/common/m0;)Landroidx/media3/exoplayer/source/k1$b;

    .line 366
    iget-boolean v6, p0, Landroidx/media3/exoplayer/source/o;->q:Z

    .line 368
    invoke-virtual {v8, v6}, Landroidx/media3/exoplayer/source/k1$b;->r(Z)Landroidx/media3/exoplayer/source/k1$b;

    .line 371
    iget-object v6, p0, Landroidx/media3/exoplayer/source/o;->j:Landroidx/media3/exoplayer/upstream/m;

    .line 373
    if-eqz v6, :cond_a

    .line 375
    invoke-virtual {v8, v6}, Landroidx/media3/exoplayer/source/k1$b;->q(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/k1$b;

    .line 378
    :cond_a
    add-int/lit8 v6, v0, 0x1

    .line 380
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 383
    move-result-object v7

    .line 384
    check-cast v7, Landroidx/media3/common/z0$k;

    .line 386
    iget-object v7, v7, Landroidx/media3/common/z0$k;->a:Landroid/net/Uri;

    .line 388
    invoke-virtual {v7}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 391
    move-result-object v7

    .line 392
    invoke-static {v7}, Landroidx/media3/common/z0;->e(Ljava/lang/String;)Landroidx/media3/common/z0;

    .line 395
    move-result-object v7

    .line 396
    invoke-virtual {v8, v7}, Landroidx/media3/exoplayer/source/k1$b;->l(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/k1;

    .line 399
    move-result-object v7

    .line 400
    aput-object v7, v2, v6

    .line 402
    goto :goto_1

    .line 403
    :cond_b
    new-instance v6, Landroidx/media3/exoplayer/source/w1$b;

    .line 405
    iget-object v7, p0, Landroidx/media3/exoplayer/source/o;->d:Landroidx/media3/datasource/o$a;

    .line 407
    invoke-direct {v6, v7}, Landroidx/media3/exoplayer/source/w1$b;-><init>(Landroidx/media3/datasource/o$a;)V

    .line 410
    iget-object v7, p0, Landroidx/media3/exoplayer/source/o;->j:Landroidx/media3/exoplayer/upstream/m;

    .line 412
    if-eqz v7, :cond_c

    .line 414
    invoke-virtual {v6, v7}, Landroidx/media3/exoplayer/source/w1$b;->d(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/w1$b;

    .line 417
    :cond_c
    add-int/lit8 v7, v0, 0x1

    .line 419
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 422
    move-result-object v8

    .line 423
    check-cast v8, Landroidx/media3/common/z0$k;

    .line 425
    invoke-virtual {v6, v8, v3, v4}, Landroidx/media3/exoplayer/source/w1$b;->b(Landroidx/media3/common/z0$k;J)Landroidx/media3/exoplayer/source/w1;

    .line 428
    move-result-object v6

    .line 429
    aput-object v6, v2, v7

    .line 431
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 433
    goto/16 :goto_0

    .line 435
    :cond_d
    new-instance v0, Landroidx/media3/exoplayer/source/MergingMediaSource;

    .line 437
    invoke-direct {v0, v5, v5, v2}, Landroidx/media3/exoplayer/source/MergingMediaSource;-><init>(ZZ[Landroidx/media3/exoplayer/source/s0;)V

    .line 440
    :cond_e
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/o;->r:Z

    .line 442
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/source/o;->p(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;Z)Landroidx/media3/exoplayer/source/s0;

    .line 445
    move-result-object v0

    .line 446
    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/o;->q(Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/s0;

    .line 449
    move-result-object p1

    .line 450
    return-object p1

    .line 451
    :catch_0
    move-exception p1

    .line 452
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 454
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 457
    throw v0
.end method

.method public i(Lcom/google/common/base/s0;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/base/s0<",
            "Landroidx/media3/exoplayer/util/c;",
            ">;)",
            "Landroidx/media3/exoplayer/source/s0$a;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->p(Lcom/google/common/base/s0;)V

    .line 6
    return-object p0
.end method

.method public m()Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/source/o;->h:Landroidx/media3/exoplayer/source/ads/a$b;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/source/o;->i:Landroidx/media3/common/c;

    .line 6
    return-object p0
.end method

.method public n(Z)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/o;->p:Z

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->v(Z)V

    .line 8
    return-object p0
.end method

.method public o(I)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->n(I)V

    .line 6
    return-object p0
.end method

.method public t(Landroidx/media3/common/c;)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .param p1    # Landroidx/media3/common/c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->i:Landroidx/media3/common/c;

    .line 3
    return-object p0
.end method

.method public u(Landroidx/media3/exoplayer/source/ads/a$b;)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/ads/a$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->h:Landroidx/media3/exoplayer/source/ads/a$b;

    .line 3
    return-object p0
.end method

.method public v(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->m(Landroidx/media3/exoplayer/upstream/f$c;)V

    .line 9
    return-object p0
.end method

.method public w(Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/o;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->d:Landroidx/media3/datasource/o$a;

    .line 3
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->o(Landroidx/media3/datasource/o$a;)V

    .line 8
    return-object p0
.end method

.method public x(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/o;
    .locals 2
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/o;->c:Landroidx/media3/exoplayer/source/o$b;

    .line 3
    const-string v1, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    .line 5
    invoke-static {p1, v1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    check-cast p1, Landroidx/media3/exoplayer/drm/t;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/source/o$b;->q(Landroidx/media3/exoplayer/drm/t;)V

    .line 13
    return-object p0
.end method

.method public y(Z)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/o;->r:Z

    .line 3
    return-object p0
.end method

.method public z(Landroidx/media3/exoplayer/source/v;)Landroidx/media3/exoplayer/source/o;
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/v;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/o;->g:Landroidx/media3/exoplayer/source/v;

    .line 3
    return-object p0
.end method
