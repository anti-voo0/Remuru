.class public Landroidx/media3/extractor/e0;
.super Ljava/lang/Object;
.source "ForwardingExtractorOutput.java"

# interfaces
.implements Landroidx/media3/extractor/u;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/u;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/e0;->a:Landroidx/media3/extractor/u;

    .line 6
    return-void
.end method


# virtual methods
.method public b(II)Landroidx/media3/extractor/a1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/e0;->a:Landroidx/media3/extractor/u;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/u;->b(II)Landroidx/media3/extractor/a1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/e0;->a:Landroidx/media3/extractor/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/u;->o()V

    .line 6
    return-void
.end method

.method public t(Landroidx/media3/extractor/s0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/e0;->a:Landroidx/media3/extractor/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 6
    return-void
.end method
