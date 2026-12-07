.class public final synthetic Landroidx/media3/common/audio/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# instance fields
.field public final synthetic a:Landroidx/media3/common/audio/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/audio/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/audio/e;->a:Landroidx/media3/common/audio/h;

    .line 6
    return-void
.end method


# virtual methods
.method public final onAudioFocusChange(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/audio/e;->a:Landroidx/media3/common/audio/h;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/audio/h;->a(Landroidx/media3/common/audio/h;I)V

    .line 6
    return-void
.end method
