.class public final Landroidx/media3/extractor/y0;
.super Ljava/lang/Object;
.source "StartOffsetExtractorOutput.java"

# interfaces
.implements Landroidx/media3/extractor/u;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private final a:J

.field private final b:Landroidx/media3/extractor/u;


# direct methods
.method public constructor <init>(JLandroidx/media3/extractor/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/extractor/y0;->a:J

    .line 6
    iput-object p3, p0, Landroidx/media3/extractor/y0;->b:Landroidx/media3/extractor/u;

    .line 8
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/y0;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/extractor/y0;->a:J

    .line 3
    return-wide v0
.end method


# virtual methods
.method public b(II)Landroidx/media3/extractor/a1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/y0;->b:Landroidx/media3/extractor/u;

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
    iget-object v0, p0, Landroidx/media3/extractor/y0;->b:Landroidx/media3/extractor/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/u;->o()V

    .line 6
    return-void
.end method

.method public t(Landroidx/media3/extractor/s0;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/y0;->b:Landroidx/media3/extractor/u;

    .line 3
    new-instance v1, Landroidx/media3/extractor/y0$a;

    .line 5
    invoke-direct {v1, p0, p1, p1}, Landroidx/media3/extractor/y0$a;-><init>(Landroidx/media3/extractor/y0;Landroidx/media3/extractor/s0;Landroidx/media3/extractor/s0;)V

    .line 8
    invoke-interface {v0, v1}, Landroidx/media3/extractor/u;->t(Landroidx/media3/extractor/s0;)V

    .line 11
    return-void
.end method
