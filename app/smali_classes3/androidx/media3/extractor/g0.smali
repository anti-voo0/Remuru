.class public Landroidx/media3/extractor/g0;
.super Ljava/lang/Object;
.source "ForwardingSeekMap.java"

# interfaces
.implements Landroidx/media3/extractor/s0;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/s0;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/s0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/g0;->a:Landroidx/media3/extractor/s0;

    .line 6
    return-void
.end method


# virtual methods
.method public b(J)Landroidx/media3/extractor/s0$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/g0;->a:Landroidx/media3/extractor/s0;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/s0;->b(J)Landroidx/media3/extractor/s0$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/g0;->a:Landroidx/media3/extractor/s0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s0;->d()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/g0;->a:Landroidx/media3/extractor/s0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s0;->g()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/g0;->a:Landroidx/media3/extractor/s0;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/s0;->k()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
