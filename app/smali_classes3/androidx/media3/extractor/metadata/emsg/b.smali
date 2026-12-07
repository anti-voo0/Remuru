.class public final Landroidx/media3/extractor/metadata/emsg/b;
.super Landroidx/media3/extractor/metadata/d;
.source "EventMessageDecoder.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected b(Landroidx/media3/extractor/metadata/b;Ljava/nio/ByteBuffer;)Landroidx/media3/common/g1;
    .locals 2

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/common/g1;

    .line 3
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 5
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->array()[B

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 12
    move-result p2

    .line 13
    invoke-direct {v0, v1, p2}, Landroidx/media3/common/util/s0;-><init>([BI)V

    .line 16
    invoke-virtual {p0, v0}, Landroidx/media3/extractor/metadata/emsg/b;->c(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/emsg/a;

    .line 19
    move-result-object p2

    .line 20
    const/4 v0, 0x1

    .line 21
    new-array v0, v0, [Landroidx/media3/common/g1$a;

    .line 23
    const/4 v1, 0x0

    .line 24
    aput-object p2, v0, v1

    .line 26
    invoke-direct {p1, v0}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 29
    return-object p1
.end method

.method public c(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/metadata/emsg/a;
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 5
    move-result-object v2

    .line 6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->N()J

    .line 19
    move-result-wide v4

    .line 20
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->N()J

    .line 23
    move-result-wide v6

    .line 24
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->g()I

    .line 31
    move-result v1

    .line 32
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->j()I

    .line 35
    move-result p1

    .line 36
    invoke-static {v0, v1, p1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 39
    move-result-object v8

    .line 40
    new-instance v1, Landroidx/media3/extractor/metadata/emsg/a;

    .line 42
    invoke-direct/range {v1 .. v8}, Landroidx/media3/extractor/metadata/emsg/a;-><init>(Ljava/lang/String;Ljava/lang/String;JJ[B)V

    .line 45
    return-object v1
.end method
