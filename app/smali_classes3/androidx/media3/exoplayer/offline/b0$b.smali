.class public abstract Landroidx/media3/exoplayer/offline/b0$b;
.super Ljava/lang/Object;
.source "SegmentDownloader.java"

# interfaces
.implements Landroidx/media3/exoplayer/offline/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/offline/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40c
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M::",
        "Landroidx/media3/exoplayer/offline/w<",
        "TM;>;>",
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/offline/c0;"
    }
.end annotation


# instance fields
.field protected final a:Landroidx/media3/datasource/cache/a$d;

.field protected b:Landroidx/media3/exoplayer/upstream/p$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "TM;>;"
        }
    .end annotation
.end field

.field protected c:Ljava/util/concurrent/Executor;

.field protected d:J

.field protected e:J

.field protected f:J


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/cache/a$d;Landroidx/media3/exoplayer/upstream/p$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/datasource/cache/a$d;",
            "Landroidx/media3/exoplayer/upstream/p$a<",
            "TM;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->a:Landroidx/media3/datasource/cache/a$d;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/offline/b0$b;->b:Landroidx/media3/exoplayer/upstream/p$a;

    .line 8
    new-instance p1, Landroidx/media3/exoplayer/dash/offline/b;

    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->c:Ljava/util/concurrent/Executor;

    .line 15
    const-wide/16 p1, 0x4e20

    .line 17
    iput-wide p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->d:J

    .line 19
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    iput-wide p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->f:J

    .line 26
    return-void
.end method


# virtual methods
.method public bridge synthetic a(J)Landroidx/media3/exoplayer/offline/c0;
    .locals 0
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
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/offline/b0$b;->i(J)Landroidx/media3/exoplayer/offline/b0$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic c(J)Landroidx/media3/exoplayer/offline/c0;
    .locals 0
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
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/offline/b0$b;->f(J)Landroidx/media3/exoplayer/offline/b0$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(J)Landroidx/media3/exoplayer/offline/c0;
    .locals 0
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
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/offline/b0$b;->h(J)Landroidx/media3/exoplayer/offline/b0$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/offline/c0;
    .locals 0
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
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/offline/b0$b;->g(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/offline/b0$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(J)Landroidx/media3/exoplayer/offline/b0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Landroidx/media3/exoplayer/offline/b0$b<",
            "TM;>;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->f:J

    .line 3
    return-object p0
.end method

.method public g(Ljava/util/concurrent/Executor;)Landroidx/media3/exoplayer/offline/b0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Landroidx/media3/exoplayer/offline/b0$b<",
            "TM;>;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->c:Ljava/util/concurrent/Executor;

    .line 3
    return-object p0
.end method

.method public h(J)Landroidx/media3/exoplayer/offline/b0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Landroidx/media3/exoplayer/offline/b0$b<",
            "TM;>;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->d:J

    .line 3
    return-object p0
.end method

.method public i(J)Landroidx/media3/exoplayer/offline/b0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Landroidx/media3/exoplayer/offline/b0$b<",
            "TM;>;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/offline/b0$b;->e:J

    .line 3
    return-object p0
.end method
