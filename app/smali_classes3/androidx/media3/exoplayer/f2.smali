.class public final synthetic Landroidx/media3/exoplayer/f2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/g$a;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/v2;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/v2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/f2;->a:Landroidx/media3/exoplayer/v2;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/f2;->a:Landroidx/media3/exoplayer/v2;

    .line 3
    check-cast p1, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    move-result p1

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/v2;->x3(Landroidx/media3/exoplayer/v2;II)V

    .line 18
    return-void
.end method
