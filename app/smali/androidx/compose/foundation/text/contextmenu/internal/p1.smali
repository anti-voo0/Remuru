.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/p1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/MenuItem$OnMenuItemClickListener;


# instance fields
.field public final synthetic a:Landroid/app/RemoteAction;


# direct methods
.method public synthetic constructor <init>(Landroid/app/RemoteAction;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/p1;->a:Landroid/app/RemoteAction;

    .line 6
    return-void
.end method


# virtual methods
.method public final onMenuItemClick(Landroid/view/MenuItem;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/p1;->a:Landroid/app/RemoteAction;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/q1;->a(Landroid/app/RemoteAction;Landroid/view/MenuItem;)Z

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
