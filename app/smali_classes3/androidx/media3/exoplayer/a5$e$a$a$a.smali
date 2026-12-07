.class final Landroidx/media3/exoplayer/a5$e$a$a$a;
.super Ljava/lang/Object;
.source "MetadataRetrieverInternal.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/r0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/a5$e$a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/a5$e$a$a;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/a5$e$a$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/a5$e$a$a;Landroidx/media3/exoplayer/a5$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/a5$e$a$a$a;-><init>(Landroidx/media3/exoplayer/a5$e$a$a;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/r0;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 5
    iget-object p1, p1, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/a5$e;->b(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/common/util/x;

    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-interface {p1, v0}, Landroidx/media3/common/util/x;->c(I)Landroidx/media3/common/util/x$a;

    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1}, Landroidx/media3/common/util/x$a;->a()V

    .line 19
    return-void
.end method

.method public h(Landroidx/media3/exoplayer/source/r0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/a5$e$a$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 5
    iget-object v0, v0, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 7
    invoke-static {v0}, Landroidx/media3/exoplayer/a5$e;->e(Landroidx/media3/exoplayer/a5$e;)Landroidx/media3/exoplayer/a5$e$c;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/r0;->p()Landroidx/media3/exoplayer/source/f2;

    .line 14
    move-result-object p1

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/a5$e$a$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 17
    iget-object v1, v1, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 19
    invoke-static {v1}, Landroidx/media3/exoplayer/a5$e$a;->a(Landroidx/media3/exoplayer/a5$e$a;)Landroidx/media3/common/o4;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-interface {v0, p1, v1}, Landroidx/media3/exoplayer/a5$e$c;->a(Landroidx/media3/exoplayer/source/f2;Landroidx/media3/common/o4;)V

    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/a5$e$a$a$a;->a:Landroidx/media3/exoplayer/a5$e$a$a;

    .line 31
    iget-object p1, p1, Landroidx/media3/exoplayer/a5$e$a$a;->d:Landroidx/media3/exoplayer/a5$e$a;

    .line 33
    iget-object p1, p1, Landroidx/media3/exoplayer/a5$e$a;->f:Landroidx/media3/exoplayer/a5$e;

    .line 35
    invoke-virtual {p1}, Landroidx/media3/exoplayer/a5$e;->g()V

    .line 38
    return-void
.end method

.method public bridge synthetic m(Landroidx/media3/exoplayer/source/r1;)V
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
    check-cast p1, Landroidx/media3/exoplayer/source/r0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/a5$e$a$a$a;->a(Landroidx/media3/exoplayer/source/r0;)V

    .line 6
    return-void
.end method
