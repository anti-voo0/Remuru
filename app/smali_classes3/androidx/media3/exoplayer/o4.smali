.class public final synthetic Landroidx/media3/exoplayer/o4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/v4$a;

.field public final synthetic b:Landroid/util/Pair;

.field public final synthetic c:Ljava/lang/Exception;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/o4;->a:Landroidx/media3/exoplayer/v4$a;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/o4;->b:Landroid/util/Pair;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/o4;->c:Ljava/lang/Exception;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/o4;->a:Landroidx/media3/exoplayer/v4$a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/o4;->b:Landroid/util/Pair;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/o4;->c:Ljava/lang/Exception;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/v4$a;->D(Landroidx/media3/exoplayer/v4$a;Landroid/util/Pair;Ljava/lang/Exception;)V

    .line 10
    return-void
.end method
