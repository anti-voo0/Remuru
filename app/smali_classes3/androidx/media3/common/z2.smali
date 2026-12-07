.class public final synthetic Landroidx/media3/common/z2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:Landroidx/media3/common/g4;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/g4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/z2;->a:Landroidx/media3/common/g4;

    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/z2;->a:Landroidx/media3/common/g4;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/g4;->h3(Landroidx/media3/common/g4;Ljava/lang/Runnable;)V

    .line 6
    return-void
.end method
