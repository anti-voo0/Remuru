.class public Landroidx/media3/extractor/f0;
.super Ljava/lang/Object;
.source "ForwardingExtractorsFactory.java"

# interfaces
.implements Landroidx/media3/extractor/x;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final b:Landroidx/media3/extractor/x;


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/f0;->b:Landroidx/media3/extractor/x;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/x;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/f0;->b:Landroidx/media3/extractor/x;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/x;->a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/x;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(I)Landroidx/media3/extractor/x;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/f0;->b:Landroidx/media3/extractor/x;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/x;->b(I)Landroidx/media3/extractor/x;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Z)Landroidx/media3/extractor/x;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/f0;->b:Landroidx/media3/extractor/x;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/extractor/x;->c(Z)Landroidx/media3/extractor/x;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Landroid/net/Uri;Ljava/util/Map;)[Landroidx/media3/extractor/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)[",
            "Landroidx/media3/extractor/s;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/f0;->b:Landroidx/media3/extractor/x;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/extractor/x;->d(Landroid/net/Uri;Ljava/util/Map;)[Landroidx/media3/extractor/s;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e()[Landroidx/media3/extractor/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/f0;->b:Landroidx/media3/extractor/x;

    .line 3
    invoke-interface {v0}, Landroidx/media3/extractor/x;->e()[Landroidx/media3/extractor/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
