.class Landroidx/media/MediaBrowserServiceCompat$n$a;
.super Ljava/lang/Object;
.source "MediaBrowserServiceCompat.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media/MediaBrowserServiceCompat$n;->b(Ljava/lang/String;IILandroid/os/Bundle;Landroidx/media/MediaBrowserServiceCompat$o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media/MediaBrowserServiceCompat$o;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:I

.field final synthetic d:I

.field final synthetic e:Landroid/os/Bundle;

.field final synthetic f:Landroidx/media/MediaBrowserServiceCompat$n;


# direct methods
.method constructor <init>(Landroidx/media/MediaBrowserServiceCompat$n;Landroidx/media/MediaBrowserServiceCompat$o;Ljava/lang/String;IILandroid/os/Bundle;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 3
    iput-object p2, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->a:Landroidx/media/MediaBrowserServiceCompat$o;

    .line 5
    iput-object p3, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->b:Ljava/lang/String;

    .line 7
    iput p4, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->c:I

    .line 9
    iput p5, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->d:I

    .line 11
    iput-object p6, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->e:Landroid/os/Bundle;

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->a:Landroidx/media/MediaBrowserServiceCompat$o;

    .line 3
    invoke-interface {v0}, Landroidx/media/MediaBrowserServiceCompat$o;->asBinder()Landroid/os/IBinder;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 9
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 11
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat;->b:Landroidx/collection/a;

    .line 13
    invoke-virtual {v1, v0}, Landroidx/collection/a;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    new-instance v2, Landroidx/media/MediaBrowserServiceCompat$f;

    .line 18
    iget-object v1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 20
    iget-object v3, v1, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 22
    iget-object v4, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->b:Ljava/lang/String;

    .line 24
    iget v5, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->c:I

    .line 26
    iget v6, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->d:I

    .line 28
    iget-object v7, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->e:Landroid/os/Bundle;

    .line 30
    iget-object v8, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->a:Landroidx/media/MediaBrowserServiceCompat$o;

    .line 32
    invoke-direct/range {v2 .. v8}, Landroidx/media/MediaBrowserServiceCompat$f;-><init>(Landroidx/media/MediaBrowserServiceCompat;Ljava/lang/String;IILandroid/os/Bundle;Landroidx/media/MediaBrowserServiceCompat$o;)V

    .line 35
    iget-object v1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 37
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 39
    iput-object v2, v1, Landroidx/media/MediaBrowserServiceCompat;->c:Landroidx/media/MediaBrowserServiceCompat$f;

    .line 41
    iget-object v3, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->b:Ljava/lang/String;

    .line 43
    iget v4, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->d:I

    .line 45
    iget-object v5, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->e:Landroid/os/Bundle;

    .line 47
    invoke-virtual {v1, v3, v4, v5}, Landroidx/media/MediaBrowserServiceCompat;->l(Ljava/lang/String;ILandroid/os/Bundle;)Landroidx/media/MediaBrowserServiceCompat$e;

    .line 50
    move-result-object v1

    .line 51
    iput-object v1, v2, Landroidx/media/MediaBrowserServiceCompat$f;->h:Landroidx/media/MediaBrowserServiceCompat$e;

    .line 53
    iget-object v3, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 55
    iget-object v3, v3, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 57
    const/4 v4, 0x0

    .line 58
    iput-object v4, v3, Landroidx/media/MediaBrowserServiceCompat;->c:Landroidx/media/MediaBrowserServiceCompat$f;

    .line 60
    if-nez v1, :cond_0

    .line 62
    :try_start_0
    iget-object v0, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->a:Landroidx/media/MediaBrowserServiceCompat$o;

    .line 64
    invoke-interface {v0}, Landroidx/media/MediaBrowserServiceCompat$o;->b()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 67
    return-void

    .line 68
    :cond_0
    :try_start_1
    iget-object v1, v3, Landroidx/media/MediaBrowserServiceCompat;->b:Landroidx/collection/a;

    .line 70
    invoke-virtual {v1, v0, v2}, Landroidx/collection/o3;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-interface {v0, v2, v1}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    .line 77
    iget-object v1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 79
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 81
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat;->e:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 83
    if-eqz v1, :cond_1

    .line 85
    iget-object v1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->a:Landroidx/media/MediaBrowserServiceCompat$o;

    .line 87
    iget-object v3, v2, Landroidx/media/MediaBrowserServiceCompat$f;->h:Landroidx/media/MediaBrowserServiceCompat$e;

    .line 89
    invoke-virtual {v3}, Landroidx/media/MediaBrowserServiceCompat$e;->b()Ljava/lang/String;

    .line 92
    move-result-object v3

    .line 93
    iget-object v4, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 95
    iget-object v4, v4, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 97
    iget-object v4, v4, Landroidx/media/MediaBrowserServiceCompat;->e:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 99
    iget-object v2, v2, Landroidx/media/MediaBrowserServiceCompat$f;->h:Landroidx/media/MediaBrowserServiceCompat$e;

    .line 101
    invoke-virtual {v2}, Landroidx/media/MediaBrowserServiceCompat$e;->a()Landroid/os/Bundle;

    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v1, v3, v4, v2}, Landroidx/media/MediaBrowserServiceCompat$o;->c(Ljava/lang/String;Landroid/support/v4/media/session/MediaSessionCompat$Token;Landroid/os/Bundle;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0

    .line 108
    return-void

    .line 109
    :catch_0
    iget-object v1, p0, Landroidx/media/MediaBrowserServiceCompat$n$a;->f:Landroidx/media/MediaBrowserServiceCompat$n;

    .line 111
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat$n;->a:Landroidx/media/MediaBrowserServiceCompat;

    .line 113
    iget-object v1, v1, Landroidx/media/MediaBrowserServiceCompat;->b:Landroidx/collection/a;

    .line 115
    invoke-virtual {v1, v0}, Landroidx/collection/a;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    :catch_1
    :cond_1
    return-void
.end method
