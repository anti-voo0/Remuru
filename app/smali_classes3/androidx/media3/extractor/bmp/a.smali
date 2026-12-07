.class public final Landroidx/media3/extractor/bmp/a;
.super Ljava/lang/Object;
.source "BmpExtractor.java"

# interfaces
.implements Landroidx/media3/extractor/s;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final e:I = 0x2

.field private static final f:I = 0x424d


# instance fields
.field private final d:Landroidx/media3/extractor/u0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/extractor/u0;

    .line 6
    const/4 v1, 0x2

    .line 7
    const-string v2, "image/bmp"

    .line 9
    const/16 v3, 0x424d

    .line 11
    invoke-direct {v0, v3, v1, v2}, Landroidx/media3/extractor/u0;-><init>(IILjava/lang/String;)V

    .line 14
    iput-object v0, p0, Landroidx/media3/extractor/bmp/a;->d:Landroidx/media3/extractor/u0;

    .line 16
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/bmp/a;->d:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/extractor/u0;->a(JJ)V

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
    iget-object v0, p0, Landroidx/media3/extractor/bmp/a;->d:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/extractor/u0;->d(Landroidx/media3/extractor/t;Landroidx/media3/extractor/q0;)I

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
    iget-object v0, p0, Landroidx/media3/extractor/bmp/a;->d:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/extractor/u0;->e(Landroidx/media3/extractor/t;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public f(Landroidx/media3/extractor/u;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/bmp/a;->d:Landroidx/media3/extractor/u0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/extractor/u0;->f(Landroidx/media3/extractor/u;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
