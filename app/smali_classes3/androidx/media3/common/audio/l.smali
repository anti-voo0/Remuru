.class public final synthetic Landroidx/media3/common/audio/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroidx/media3/common/util/p;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroidx/media3/common/util/p;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/audio/l;->a:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/audio/l;->b:Landroidx/media3/common/util/p;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/l;->a:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/audio/l;->b:Landroidx/media3/common/util/p;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/common/audio/m;->a(Landroid/content/Context;Landroidx/media3/common/util/p;)V

    .line 8
    return-void
.end method
