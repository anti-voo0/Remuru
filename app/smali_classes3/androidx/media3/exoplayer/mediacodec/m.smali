.class public final Landroidx/media3/exoplayer/mediacodec/m;
.super Ljava/lang/Object;
.source "DefaultMediaCodecAdapterFactory.java"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/u$b;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final h:I = 0x0

.field private static final i:I = 0x1

.field private static final j:I = 0x2

.field private static final k:Ljava/lang/String;


# instance fields
.field private final b:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final c:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lcom/google/common/base/s0;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;"
        }
    .end annotation
.end field

.field private e:I

.field private f:Z

.field private g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DMCodecAdapterFactory"

    sput-object v0, Landroidx/media3/exoplayer/mediacodec/m;->k:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->e:I

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->b:Landroid/content/Context;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->c:Lcom/google/common/base/s0;

    .line 5
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->d:Lcom/google/common/base/s0;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0, v0}, Landroidx/media3/exoplayer/mediacodec/m;-><init>(Landroid/content/Context;Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V
    .locals 0
    .param p2    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Lcom/google/common/base/s0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;",
            "Lcom/google/common/base/s0<",
            "Landroid/os/HandlerThread;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/m;->b:Landroid/content/Context;

    const/4 p1, 0x0

    .line 9
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/m;->e:I

    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/m;->f:Z

    .line 11
    iput-object p2, p0, Landroidx/media3/exoplayer/mediacodec/m;->c:Lcom/google/common/base/s0;

    .line 12
    iput-object p3, p0, Landroidx/media3/exoplayer/mediacodec/m;->d:Lcom/google/common/base/s0;

    return-void
.end method

.method private g()Z
    .locals 4

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    const/4 v2, 0x1

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/m;->b:Landroid/content/Context;

    .line 11
    if-eqz v1, :cond_1

    .line 13
    const/16 v3, 0x1c

    .line 15
    if-lt v0, v3, :cond_1

    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "com.amazon.hardware.tv_screen"

    .line 23
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    return v2

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    return v0
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/u;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->e:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/m;->g()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/s0$b;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/s0$b;->a(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/u;

    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    :goto_0
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/u$a;->c:Landroidx/media3/common/m0;

    .line 27
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 29
    invoke-static {v0}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 32
    move-result v0

    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    const-string v2, "Creating an asynchronous MediaCodec adapter for track type "

    .line 37
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-static {v0}, Landroidx/media3/common/util/r1;->W0(I)Ljava/lang/String;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object v1

    .line 51
    const-string v2, "DMCodecAdapterFactory"

    .line 53
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/m;->c:Lcom/google/common/base/s0;

    .line 58
    if-eqz v1, :cond_2

    .line 60
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/m;->d:Lcom/google/common/base/s0;

    .line 62
    if-eqz v2, :cond_2

    .line 64
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/f$b;

    .line 66
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/mediacodec/f$b;-><init>(Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    new-instance v1, Landroidx/media3/exoplayer/mediacodec/f$b;

    .line 72
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/mediacodec/f$b;-><init>(I)V

    .line 75
    move-object v0, v1

    .line 76
    :goto_1
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/m;->f:Z

    .line 78
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/mediacodec/f$b;->f(Z)V

    .line 81
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/m;->g:Z

    .line 83
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/mediacodec/f$b;->g(Z)V

    .line 86
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/f$b;->e(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/f;

    .line 89
    move-result-object p1

    .line 90
    return-object p1
.end method

.method public c(Z)Landroidx/media3/exoplayer/mediacodec/m;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/m;->f:Z

    .line 3
    return-object p0
.end method

.method public d()Landroidx/media3/exoplayer/mediacodec/m;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->e:I

    .line 4
    return-object p0
.end method

.method public e()Landroidx/media3/exoplayer/mediacodec/m;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/m;->e:I

    .line 4
    return-object p0
.end method

.method public f(Z)Landroidx/media3/exoplayer/mediacodec/m;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/m;->g:Z

    .line 3
    return-object p0
.end method
