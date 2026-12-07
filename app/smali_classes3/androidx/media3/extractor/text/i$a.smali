.class Landroidx/media3/extractor/text/i$a;
.super Landroidx/media3/extractor/text/o;
.source "SimpleSubtitleDecoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/extractor/text/i;->z()Landroidx/media3/extractor/text/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic g:Landroidx/media3/extractor/text/i;


# direct methods
.method constructor <init>(Landroidx/media3/extractor/text/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/i$a;->g:Landroidx/media3/extractor/text/i;

    .line 3
    invoke-direct {p0}, Landroidx/media3/extractor/text/o;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/i$a;->g:Landroidx/media3/extractor/text/i;

    .line 3
    invoke-static {v0, p0}, Landroidx/media3/extractor/text/i;->x(Landroidx/media3/extractor/text/i;Landroidx/media3/decoder/e;)V

    .line 6
    return-void
.end method
