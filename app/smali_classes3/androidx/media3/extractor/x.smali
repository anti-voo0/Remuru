.class public interface abstract Landroidx/media3/extractor/x;
.super Ljava/lang/Object;
.source "ExtractorsFactory.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final a:Landroidx/media3/extractor/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/w;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/extractor/x;->a:Landroidx/media3/extractor/x;

    .line 8
    return-void
.end method

.method public static synthetic f()[Landroidx/media3/extractor/s;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Landroidx/media3/extractor/s;

    .line 4
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/text/q$a;)Landroidx/media3/extractor/x;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public b(I)Landroidx/media3/extractor/x;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public c(Z)Landroidx/media3/extractor/x;
    .locals 0
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public d(Landroid/net/Uri;Ljava/util/Map;)[Landroidx/media3/extractor/s;
    .locals 0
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
    invoke-interface {p0}, Landroidx/media3/extractor/x;->e()[Landroidx/media3/extractor/s;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract e()[Landroidx/media3/extractor/s;
.end method
