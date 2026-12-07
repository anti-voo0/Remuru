.class public final synthetic Landroidx/media3/exoplayer/source/l1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/source/e1$a;


# instance fields
.field public final synthetic a:Landroidx/media3/extractor/x;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/extractor/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/l1;->a:Landroidx/media3/extractor/x;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/source/e1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/l1;->a:Landroidx/media3/extractor/x;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/source/k1$b;->j(Landroidx/media3/extractor/x;Landroidx/media3/exoplayer/analytics/j4;)Landroidx/media3/exoplayer/source/e1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
