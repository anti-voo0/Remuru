.class Lcom/bumptech/glide/manager/e$a;
.super Landroid/content/BroadcastReceiver;
.source "DefaultConnectivityMonitor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/manager/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/bumptech/glide/manager/e;


# direct methods
.method constructor <init>(Lcom/bumptech/glide/manager/e;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/manager/e$a;->a:Lcom/bumptech/glide/manager/e;

    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p2, p0, Lcom/bumptech/glide/manager/e$a;->a:Lcom/bumptech/glide/manager/e;

    .line 3
    iget-boolean v0, p2, Lcom/bumptech/glide/manager/e;->c:Z

    .line 5
    invoke-virtual {p2, p1}, Lcom/bumptech/glide/manager/e;->a(Landroid/content/Context;)Z

    .line 8
    move-result p1

    .line 9
    iput-boolean p1, p2, Lcom/bumptech/glide/manager/e;->c:Z

    .line 11
    iget-object p1, p0, Lcom/bumptech/glide/manager/e$a;->a:Lcom/bumptech/glide/manager/e;

    .line 13
    iget-boolean p1, p1, Lcom/bumptech/glide/manager/e;->c:Z

    .line 15
    if-eq v0, p1, :cond_1

    .line 17
    const-string p1, "ConnectivityMonitor"

    .line 19
    const/4 p2, 0x3

    .line 20
    invoke-static {p1, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 26
    iget-object p1, p0, Lcom/bumptech/glide/manager/e$a;->a:Lcom/bumptech/glide/manager/e;

    .line 28
    iget-boolean p1, p1, Lcom/bumptech/glide/manager/e;->c:Z

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/bumptech/glide/manager/e$a;->a:Lcom/bumptech/glide/manager/e;

    .line 32
    iget-object p2, p1, Lcom/bumptech/glide/manager/e;->b:Lcom/bumptech/glide/manager/c$a;

    .line 34
    iget-boolean p1, p1, Lcom/bumptech/glide/manager/e;->c:Z

    .line 36
    invoke-interface {p2, p1}, Lcom/bumptech/glide/manager/c$a;->a(Z)V

    .line 39
    :cond_1
    return-void
.end method
