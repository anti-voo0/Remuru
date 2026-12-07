.class public final synthetic Landroidx/media3/common/audio/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/common/audio/i$c;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/audio/i$c;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/audio/j;->a:Landroidx/media3/common/audio/i$c;

    .line 6
    iput p2, p0, Landroidx/media3/common/audio/j;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/j;->a:Landroidx/media3/common/audio/i$c;

    .line 3
    iget v1, p0, Landroidx/media3/common/audio/j;->b:I

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/common/audio/i$c;->a(Landroidx/media3/common/audio/i$c;I)V

    .line 8
    return-void
.end method
