.class public final synthetic Landroidx/media3/exoplayer/trackselection/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/trackselection/o$i$a;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/trackselection/o$e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:[I

.field public final synthetic d:Landroid/graphics/Point;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;[ILandroid/graphics/Point;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/j;->a:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/trackselection/j;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/trackselection/j;->c:[I

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/trackselection/j;->d:Landroid/graphics/Point;

    .line 12
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/media3/common/q4;[I)Ljava/util/List;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/j;->a:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/j;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/j;->c:[I

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/trackselection/j;->d:Landroid/graphics/Point;

    .line 9
    move v4, p1

    .line 10
    move-object v5, p2

    .line 11
    move-object v6, p3

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/media3/exoplayer/trackselection/o;->w(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;[ILandroid/graphics/Point;ILandroidx/media3/common/q4;[I)Ljava/util/List;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
