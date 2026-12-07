.class public final Landroidx/media3/exoplayer/source/preload/c1$b;
.super Ljava/lang/Object;
.source "PreloadMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/s0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/c1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final c:Landroidx/media3/exoplayer/source/s0$a;

.field private final d:Landroid/os/Looper;

.field private final e:Landroidx/media3/exoplayer/v3;

.field private final f:Landroidx/media3/exoplayer/trackselection/e0;

.field private final g:Landroidx/media3/exoplayer/upstream/d;

.field private final h:[Landroidx/media3/exoplayer/i5;

.field private final i:Landroidx/media3/exoplayer/source/preload/c1$d;

.field private j:Landroidx/media3/common/util/k;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/s0$a;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->i:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->f:Landroidx/media3/exoplayer/trackselection/e0;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->g:Landroidx/media3/exoplayer/upstream/d;

    .line 12
    array-length p1, p5

    .line 13
    invoke-static {p5, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, [Landroidx/media3/exoplayer/i5;

    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->h:[Landroidx/media3/exoplayer/i5;

    .line 21
    iput-object p6, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->e:Landroidx/media3/exoplayer/v3;

    .line 23
    iput-object p7, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->d:Landroid/os/Looper;

    .line 25
    sget-object p1, Landroidx/media3/common/util/k;->a:Landroidx/media3/common/util/k;

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->j:Landroidx/media3/common/util/k;

    .line 29
    return-void
.end method


# virtual methods
.method public d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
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
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method

.method public e()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/source/s0$a;->e()[I

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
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
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method

.method public g(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/s0$a;
    .locals 1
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
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->g(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method

.method public bridge synthetic h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/c1$b;->j(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/c1;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/preload/c1;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 5
    invoke-interface {v1, p1}, Landroidx/media3/exoplayer/source/s0$a;->h(Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/s0;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->i:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 11
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->f:Landroidx/media3/exoplayer/trackselection/e0;

    .line 13
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->g:Landroidx/media3/exoplayer/upstream/d;

    .line 15
    iget-object v5, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->h:[Landroidx/media3/exoplayer/i5;

    .line 17
    iget-object v6, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->e:Landroidx/media3/exoplayer/v3;

    .line 19
    iget-object v7, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->d:Landroid/os/Looper;

    .line 21
    iget-object v8, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->j:Landroidx/media3/common/util/k;

    .line 23
    const/4 v9, 0x0

    .line 24
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/preload/c1;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/exoplayer/source/preload/c1$a;)V

    .line 27
    return-object v0
.end method

.method public k(Landroidx/media3/exoplayer/source/s0;)Landroidx/media3/exoplayer/source/preload/c1;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/preload/c1;

    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->i:Landroidx/media3/exoplayer/source/preload/c1$d;

    .line 5
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->f:Landroidx/media3/exoplayer/trackselection/e0;

    .line 7
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->g:Landroidx/media3/exoplayer/upstream/d;

    .line 9
    iget-object v5, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->h:[Landroidx/media3/exoplayer/i5;

    .line 11
    iget-object v6, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->e:Landroidx/media3/exoplayer/v3;

    .line 13
    iget-object v7, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->d:Landroid/os/Looper;

    .line 15
    iget-object v8, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->j:Landroidx/media3/common/util/k;

    .line 17
    const/4 v9, 0x0

    .line 18
    move-object v1, p1

    .line 19
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/preload/c1;-><init>(Landroidx/media3/exoplayer/source/s0;Landroidx/media3/exoplayer/source/preload/c1$d;Landroidx/media3/exoplayer/trackselection/e0;Landroidx/media3/exoplayer/upstream/d;[Landroidx/media3/exoplayer/i5;Landroidx/media3/exoplayer/v3;Landroid/os/Looper;Landroidx/media3/common/util/k;Landroidx/media3/exoplayer/source/preload/c1$a;)V

    .line 22
    return-object v0
.end method

.method public l(Landroidx/media3/common/util/k;)Landroidx/media3/exoplayer/source/preload/c1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->j:Landroidx/media3/common/util/k;

    .line 3
    return-object p0
.end method

.method public m(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/preload/c1$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->g(Landroidx/media3/exoplayer/upstream/f$c;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method

.method public n(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/preload/c1$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->d(Landroidx/media3/exoplayer/drm/t;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method

.method public o(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/preload/c1$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/c1$b;->c:Landroidx/media3/exoplayer/source/s0$a;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/source/s0$a;->f(Landroidx/media3/exoplayer/upstream/m;)Landroidx/media3/exoplayer/source/s0$a;

    .line 6
    return-object p0
.end method
