.class public final synthetic Landroidx/media3/datasource/r;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroidx/media3/datasource/s;

.field public final synthetic b:Landroid/net/Uri;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/datasource/s;Landroid/net/Uri;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/datasource/r;->a:Landroidx/media3/datasource/s;

    .line 6
    iput-object p2, p0, Landroidx/media3/datasource/r;->b:Landroid/net/Uri;

    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/r;->a:Landroidx/media3/datasource/s;

    .line 3
    iget-object v1, p0, Landroidx/media3/datasource/r;->b:Landroid/net/Uri;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/datasource/s;->g(Landroidx/media3/datasource/s;Landroid/net/Uri;)Landroid/graphics/Bitmap;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
