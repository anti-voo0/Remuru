.class public final synthetic Landroidx/media3/exoplayer/source/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Ljava/lang/Class;

.field public final synthetic b:Landroidx/media3/datasource/o$a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Landroidx/media3/datasource/o$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/p;->a:Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/p;->b:Landroidx/media3/datasource/o$a;

    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/p;->a:Ljava/lang/Class;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/p;->b:Landroidx/media3/datasource/o$a;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/o;->l(Ljava/lang/Class;Landroidx/media3/datasource/o$a;)Landroidx/media3/exoplayer/source/s0$a;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
