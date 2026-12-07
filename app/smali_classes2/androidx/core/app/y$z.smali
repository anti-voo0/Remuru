.class public final Landroidx/core/app/y$z;
.super Ljava/lang/Object;
.source "NotificationCompat.java"

# interfaces
.implements Landroidx/core/app/y$r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "z"
.end annotation


# static fields
.field private static final f:Ljava/lang/String;

.field static final g:Ljava/lang/String;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field private static final h:Ljava/lang/String;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field static final i:Ljava/lang/String;

.field static final j:Ljava/lang/String;

.field static final k:Ljava/lang/String;

.field static final l:Ljava/lang/String;

.field private static final m:I = 0x1


# instance fields
.field private a:I

.field private b:Ljava/lang/String;

.field private c:Landroid/app/PendingIntent;

.field private d:Landroid/app/PendingIntent;

.field private e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "TvExtender"

    sput-object v0, Landroidx/core/app/y$z;->f:Ljava/lang/String;

    const-string v0, "android.tv.EXTENSIONS"

    sput-object v0, Landroidx/core/app/y$z;->g:Ljava/lang/String;

    const-string v0, "flags"

    sput-object v0, Landroidx/core/app/y$z;->h:Ljava/lang/String;

    const-string v0, "content_intent"

    sput-object v0, Landroidx/core/app/y$z;->i:Ljava/lang/String;

    const-string v0, "delete_intent"

    sput-object v0, Landroidx/core/app/y$z;->j:Ljava/lang/String;

    const-string v0, "channel_id"

    sput-object v0, Landroidx/core/app/y$z;->k:Ljava/lang/String;

    const-string v0, "suppressShowOverApps"

    sput-object v0, Landroidx/core/app/y$z;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, Landroidx/core/app/y$z;->a:I

    return-void
.end method

.method public constructor <init>(Landroid/app/Notification;)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object p1, p1, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 5
    :cond_0
    const-string v0, "android.tv.EXTENSIONS"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_1

    .line 6
    const-string v0, "flags"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Landroidx/core/app/y$z;->a:I

    .line 7
    const-string v0, "channel_id"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/core/app/y$z;->b:Ljava/lang/String;

    .line 8
    const-string v0, "suppressShowOverApps"

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/core/app/y$z;->e:Z

    .line 9
    const-string v0, "content_intent"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/app/PendingIntent;

    iput-object v0, p0, Landroidx/core/app/y$z;->c:Landroid/app/PendingIntent;

    .line 10
    const-string v0, "delete_intent"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/app/PendingIntent;

    iput-object p1, p0, Landroidx/core/app/y$z;->d:Landroid/app/PendingIntent;

    :cond_1
    return-void
.end method


# virtual methods
.method public a(Landroidx/core/app/y$n;)Landroidx/core/app/y$n;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 6
    const-string v1, "flags"

    .line 8
    iget v2, p0, Landroidx/core/app/y$z;->a:I

    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 13
    const-string v1, "channel_id"

    .line 15
    iget-object v2, p0, Landroidx/core/app/y$z;->b:Ljava/lang/String;

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    const-string v1, "suppressShowOverApps"

    .line 22
    iget-boolean v2, p0, Landroidx/core/app/y$z;->e:Z

    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 27
    iget-object v1, p0, Landroidx/core/app/y$z;->c:Landroid/app/PendingIntent;

    .line 29
    if-eqz v1, :cond_0

    .line 31
    const-string v2, "content_intent"

    .line 33
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 36
    :cond_0
    iget-object v1, p0, Landroidx/core/app/y$z;->d:Landroid/app/PendingIntent;

    .line 38
    if-eqz v1, :cond_1

    .line 40
    const-string v2, "delete_intent"

    .line 42
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 45
    :cond_1
    invoke-virtual {p1}, Landroidx/core/app/y$n;->t()Landroid/os/Bundle;

    .line 48
    move-result-object v1

    .line 49
    const-string v2, "android.tv.EXTENSIONS"

    .line 51
    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 54
    return-object p1
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$z;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public c()Landroid/app/PendingIntent;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$z;->c:Landroid/app/PendingIntent;

    .line 3
    return-object v0
.end method

.method public d()Landroid/app/PendingIntent;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$z;->d:Landroid/app/PendingIntent;

    .line 3
    return-object v0
.end method

.method public e()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/y$z;->a:I

    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/y$z;->e:Z

    .line 3
    return v0
.end method

.method public g(Ljava/lang/String;)Landroidx/core/app/y$z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$z;->b:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public h(Landroid/app/PendingIntent;)Landroidx/core/app/y$z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$z;->c:Landroid/app/PendingIntent;

    .line 3
    return-object p0
.end method

.method public i(Landroid/app/PendingIntent;)Landroidx/core/app/y$z;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$z;->d:Landroid/app/PendingIntent;

    .line 3
    return-object p0
.end method

.method public j(Z)Landroidx/core/app/y$z;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$z;->e:Z

    .line 3
    return-object p0
.end method
