.class public final Landroidx/media3/extractor/heif/b;
.super Ljava/lang/Object;
.source "HeifExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/heif/b$a;
    }
.end annotation


# static fields
.field public static final f:I = 0x1


# instance fields
.field private final d:Landroidx/media3/extractor/s;

.field private final e:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/media3/extractor/heif/b;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 3
    :goto_0
    iput-boolean v0, p0, Landroidx/media3/extractor/heif/b;->e:Z

    if-eqz v0, :cond_1

    .line 4
    new-instance p1, Landroidx/media3/extractor/u0;

    const-string v0, "image/heif"

    const/4 v1, -0x1

    invoke-direct {p1, v1, v1, v0}, Landroidx/media3/extractor/u0;-><init>(IILjava/lang/String;)V

    iput-object p1, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    return-void

    .line 5
    :cond_1
    new-instance p1, Landroidx/media3/extractor/heif/a;

    invoke-direct {p1}, Landroidx/media3/extractor/heif/a;-><init>()V

    iput-object p1, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/s;->a(JJ)V

    .line 6
    return-void
.end method

.method public d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/s;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(Landroidx/media3/extractor/t;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/heif/b;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-static {p1, v0}, Landroidx/media3/extractor/heif/c;->a(Landroidx/media3/extractor/t;Z)Z

    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    .line 13
    invoke-interface {v0, p1}, Landroidx/media3/extractor/s;->e(Landroidx/media3/extractor/t;)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/s;->f(Landroidx/media3/extractor/u;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/heif/b;->d:Landroidx/media3/extractor/s;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s;->release()V

    .line 6
    return-void
.end method
