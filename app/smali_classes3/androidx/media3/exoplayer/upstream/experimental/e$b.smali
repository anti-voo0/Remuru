.class public final Landroidx/media3/exoplayer/upstream/experimental/e$b;
.super Ljava/lang/Object;
.source "ExperimentalBandwidthMeter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/experimental/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/upstream/u;

.field private d:Landroidx/media3/exoplayer/upstream/experimental/a;

.field private e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->a:Landroid/content/Context;

    .line 10
    new-instance p1, Landroidx/media3/exoplayer/upstream/experimental/h;

    .line 12
    const/16 v0, 0x14

    .line 14
    const/high16 v1, 0x3f000000    # 0.5f

    .line 16
    invoke-direct {p1, v0, v1}, Landroidx/media3/exoplayer/upstream/experimental/h;-><init>(IF)V

    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->c:Landroidx/media3/exoplayer/upstream/u;

    .line 21
    new-instance p1, Landroidx/media3/exoplayer/upstream/experimental/m$b;

    .line 23
    invoke-direct {p1}, Landroidx/media3/exoplayer/upstream/experimental/m$b;-><init>()V

    .line 26
    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/experimental/m$b;->e()Landroidx/media3/exoplayer/upstream/experimental/m;

    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->d:Landroidx/media3/exoplayer/upstream/experimental/a;

    .line 32
    const/4 p1, 0x1

    .line 33
    iput-boolean p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->e:Z

    .line 35
    new-instance p1, Ljava/util/HashMap;

    .line 37
    const/16 v0, 0x8

    .line 39
    invoke-direct {p1, v0}, Ljava/util/HashMap;-><init>(I)V

    .line 42
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 44
    const/4 v0, 0x0

    .line 45
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object v0

    .line 49
    const-wide/32 v1, 0xf4240

    .line 52
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    const/4 v0, 0x2

    .line 60
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    move-result-object v0

    .line 64
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    const/4 v0, 0x3

    .line 77
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    const/4 v0, 0x4

    .line 85
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    const/4 v0, 0x5

    .line 93
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    const/16 v0, 0xa

    .line 102
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    const/16 v0, 0x9

    .line 111
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    const/4 v0, 0x7

    .line 119
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/exoplayer/upstream/experimental/e;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/upstream/experimental/e;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->a:Landroid/content/Context;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->c:Landroidx/media3/exoplayer/upstream/u;

    .line 9
    iget-object v4, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->d:Landroidx/media3/exoplayer/upstream/experimental/a;

    .line 11
    iget-boolean v5, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->e:Z

    .line 13
    const/4 v6, 0x0

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/upstream/experimental/e;-><init>(Landroid/content/Context;Ljava/util/Map;Landroidx/media3/exoplayer/upstream/u;Landroidx/media3/exoplayer/upstream/experimental/a;ZLandroidx/media3/exoplayer/upstream/experimental/e$a;)V

    .line 17
    return-object v0
.end method

.method public b(Landroidx/media3/exoplayer/upstream/experimental/a;)Landroidx/media3/exoplayer/upstream/experimental/e$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->d:Landroidx/media3/exoplayer/upstream/experimental/a;

    .line 3
    return-object p0
.end method

.method public c(IJ)Landroidx/media3/exoplayer/upstream/experimental/e$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    move-result-object p2

    .line 11
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-object p0
.end method

.method public d(J)Landroidx/media3/exoplayer/upstream/experimental/e$b;
    .locals 4
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Integer;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 28
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    move-result-object v3

    .line 32
    invoke-interface {v2, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object p0
.end method

.method public e(Ljava/lang/String;)Landroidx/media3/exoplayer/upstream/experimental/e$b;
    .locals 5
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/base/c;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/Integer;

    .line 27
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 30
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result v2

    .line 34
    invoke-static {p1, v2}, Landroidx/media3/exoplayer/upstream/experimental/e;->k(Ljava/lang/String;I)J

    .line 37
    move-result-wide v2

    .line 38
    iget-object v4, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->b:Ljava/util/Map;

    .line 40
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v4, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object p0
.end method

.method public f(Z)Landroidx/media3/exoplayer/upstream/experimental/e$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->e:Z

    .line 3
    return-object p0
.end method

.method public g(Landroidx/media3/exoplayer/upstream/u;)Landroidx/media3/exoplayer/upstream/experimental/e$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/experimental/e$b;->c:Landroidx/media3/exoplayer/upstream/u;

    .line 3
    return-object p0
.end method
