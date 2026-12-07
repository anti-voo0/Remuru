.class final Landroidx/media3/extractor/mp4/b$l;
.super Ljava/lang/Object;
.source "BoxParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "l"
.end annotation


# instance fields
.field private final a:Landroidx/media3/extractor/mp4/b$d;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/mp4/b$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/mp4/b$l;->a:Landroidx/media3/extractor/mp4/b$d;

    .line 6
    return-void
.end method

.method static synthetic a(Landroidx/media3/extractor/mp4/b$l;)Landroidx/media3/extractor/mp4/b$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/extractor/mp4/b$l;->a:Landroidx/media3/extractor/mp4/b$d;

    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b$l;->a:Landroidx/media3/extractor/mp4/b$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b$d;->a(Landroidx/media3/extractor/mp4/b$d;)Landroidx/media3/extractor/mp4/b$g;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b$g;->b(Landroidx/media3/extractor/mp4/b$g;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/extractor/mp4/b$l;->a:Landroidx/media3/extractor/mp4/b$d;

    .line 17
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b$d;->a(Landroidx/media3/extractor/mp4/b$d;)Landroidx/media3/extractor/mp4/b$g;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b$g;->c(Landroidx/media3/extractor/mp4/b$g;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
.end method
