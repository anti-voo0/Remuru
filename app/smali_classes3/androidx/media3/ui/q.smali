.class public final synthetic Landroidx/media3/ui/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroidx/media3/ui/PlayerControlView$g;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/ui/PlayerControlView$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/ui/q;->a:Landroidx/media3/ui/PlayerControlView$g;

    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/q;->a:Landroidx/media3/ui/PlayerControlView$g;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/ui/PlayerControlView$g;->a(Landroidx/media3/ui/PlayerControlView$g;Landroid/view/View;)V

    .line 6
    return-void
.end method
