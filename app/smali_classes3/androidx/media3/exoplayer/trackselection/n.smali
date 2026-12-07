.class public final synthetic Landroidx/media3/exoplayer/trackselection/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/trackselection/o$i$a;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/trackselection/o$e;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/n;->a:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/trackselection/n;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/trackselection/n;->c:Ljava/lang/String;

    .line 10
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/media3/common/q4;[I)Ljava/util/List;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/n;->a:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/n;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/n;->c:Ljava/lang/String;

    .line 7
    move v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/trackselection/o;->y(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;Ljava/lang/String;ILandroidx/media3/common/q4;[I)Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
