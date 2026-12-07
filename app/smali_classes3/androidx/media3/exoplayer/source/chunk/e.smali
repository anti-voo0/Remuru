.class public final synthetic Landroidx/media3/exoplayer/source/chunk/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/source/chunk/d$d;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0;->m(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    return-object p1
.end method
