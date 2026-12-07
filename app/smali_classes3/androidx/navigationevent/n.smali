.class public final synthetic Landroidx/navigationevent/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic a:Landroidx/navigationevent/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/n;->a:Landroidx/navigationevent/o;

    .line 6
    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/n;->a:Landroidx/navigationevent/o;

    .line 3
    invoke-virtual {v0}, Landroidx/navigationevent/h;->b()V

    .line 6
    return-void
.end method
