.class public final Landroidx/media3/exoplayer/y3;
.super Ljava/lang/Object;
.source "MediaExtractorCompat.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/y3$a;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final b:I = 0x0

.field public static final c:I = 0x1

.field public static final d:I = 0x2


# instance fields
.field private final a:Landroidx/media3/exoplayer/b4;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/n;

    invoke-direct {v0}, Landroidx/media3/extractor/n;-><init>()V

    new-instance v1, Landroidx/media3/datasource/w$a;

    invoke-direct {v1, p1}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/y3;-><init>(Landroidx/media3/extractor/x;Landroidx/media3/datasource/o$a;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/extractor/x;Landroidx/media3/datasource/o$a;)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroidx/media3/exoplayer/b4;

    new-instance v1, Landroidx/media3/exoplayer/source/c;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/source/c;-><init>(Landroidx/media3/extractor/x;)V

    invoke-direct {v0, v1, p2}, Landroidx/media3/exoplayer/b4;-><init>(Landroidx/media3/exoplayer/source/e1;Landroidx/media3/datasource/o$a;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/b4;->P(Ljava/lang/String;Ljava/util/Map;)V

    .line 6
    return-void
.end method

.method public B(Landroid/media/metrics/LogSessionId;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->Q(Landroid/media/metrics/LogSessionId;)V

    .line 6
    return-void
.end method

.method public C(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->S(I)V

    .line 6
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()Landroidx/media3/exoplayer/upstream/b;
    .locals 1
    .annotation build Landroidx/annotation/m1;
        otherwise = 0x5
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->k()Landroidx/media3/exoplayer/upstream/b;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->l()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public d()Landroidx/media3/common/DrmInitData;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->m()Landroidx/media3/common/DrmInitData;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e()Landroid/media/metrics/LogSessionId;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->n()Landroid/media/metrics/LogSessionId;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f()Landroid/os/PersistableBundle;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->o()Landroid/os/PersistableBundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()Ljava/util/Map;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/util/UUID;",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->p()Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h(Landroid/media/MediaCodec$CryptoInfo;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->q(Landroid/media/MediaCodec$CryptoInfo;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->r()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->s()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->t()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->u()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->v()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n(I)Landroid/media/MediaFormat;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->w(I)Landroid/media/MediaFormat;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->x()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public p(Ljava/nio/ByteBuffer;I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/b4;->D(Ljava/nio/ByteBuffer;I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b4;->E()V

    .line 6
    return-void
.end method

.method public r(JI)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/b4;->G(JI)V

    .line 6
    return-void
.end method

.method public s(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->H(I)V

    .line 6
    return-void
.end method

.method public t(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;)V
    .locals 1
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/b4;->I(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;)V

    .line 6
    return-void
.end method

.method public u(Landroid/content/res/AssetFileDescriptor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->J(Landroid/content/res/AssetFileDescriptor;)V

    .line 6
    return-void
.end method

.method public v(Landroid/media/MediaDataSource;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->K(Landroid/media/MediaDataSource;)V

    .line 6
    return-void
.end method

.method public w(Landroid/net/Uri;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/b4;->L(Landroid/net/Uri;J)V

    .line 6
    return-void
.end method

.method public x(Ljava/io/FileDescriptor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->M(Ljava/io/FileDescriptor;)V

    .line 6
    return-void
.end method

.method public y(Ljava/io/FileDescriptor;JJ)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/b4;->N(Ljava/io/FileDescriptor;JJ)V

    .line 9
    return-void
.end method

.method public z(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/y3;->a:Landroidx/media3/exoplayer/b4;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/b4;->O(Ljava/lang/String;)V

    .line 6
    return-void
.end method
