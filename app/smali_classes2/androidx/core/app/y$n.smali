.class public Landroidx/core/app/y$n;
.super Ljava/lang/Object;
.source "NotificationCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "n"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/y$n$b;,
        Landroidx/core/app/y$n$a;,
        Landroidx/core/app/y$n$c;
    }
.end annotation


# static fields
.field private static final Y:I = 0x1400


# instance fields
.field A:Z

.field B:Z

.field C:Z

.field D:Ljava/lang/String;

.field E:Landroid/os/Bundle;

.field F:I

.field G:I

.field H:Landroid/app/Notification;

.field I:Landroid/widget/RemoteViews;

.field J:Landroid/widget/RemoteViews;

.field K:Landroid/widget/RemoteViews;

.field L:Ljava/lang/String;

.field M:I

.field N:Ljava/lang/String;

.field O:Landroidx/core/content/b0;

.field P:J

.field Q:I

.field R:I

.field S:Z

.field T:Landroidx/core/app/y$m;

.field U:Landroid/app/Notification;

.field V:Z

.field W:Ljava/lang/Object;

.field public X:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public a:Landroid/content/Context;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation
.end field

.field public b:Ljava/util/ArrayList;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/util/ArrayList;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/app/k0;",
            ">;"
        }
    .end annotation
.end field

.field d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/core/app/y$b;",
            ">;"
        }
    .end annotation
.end field

.field e:Ljava/lang/CharSequence;

.field f:Ljava/lang/CharSequence;

.field g:Landroid/app/PendingIntent;

.field h:Landroid/app/PendingIntent;

.field i:Landroid/widget/RemoteViews;

.field j:Landroidx/core/graphics/drawable/IconCompat;

.field k:Ljava/lang/CharSequence;

.field l:I

.field m:I

.field n:Z

.field o:Z

.field p:Z

.field q:Landroidx/core/app/y$y;

.field r:Ljava/lang/CharSequence;

.field s:Ljava/lang/CharSequence;

.field t:[Ljava/lang/CharSequence;

.field u:I

.field v:I

.field w:Z

.field x:Ljava/lang/String;

.field y:Z

.field z:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 20
    invoke-direct {p0, p1, v0}, Landroidx/core/app/y$n;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/app/Notification;)V
    .locals 5

    .prologue
    .line 21
    invoke-virtual {p2}, Landroid/app/Notification;->getChannelId()Ljava/lang/String;

    move-result-object v0

    .line 22
    invoke-direct {p0, p1, v0}, Landroidx/core/app/y$n;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    iget-object p1, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    if-nez p1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 24
    :cond_0
    invoke-static {p1}, Landroidx/core/app/y$y;->l(Landroid/os/Bundle;)Landroidx/core/app/y$y;

    move-result-object v0

    .line 25
    :goto_0
    iget-object v1, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v2, "android.title"

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v1

    .line 26
    invoke-virtual {p0, v1}, Landroidx/core/app/y$n;->O(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 27
    iget-object v2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v3, "android.text"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->N(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 29
    iget-object v2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v3, "android.infoText"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->L(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 31
    iget-object v2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v3, "android.subText"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->A0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 33
    invoke-virtual {p2}, Landroid/app/Notification;->getSettingsText()Ljava/lang/CharSequence;

    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->o0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 35
    invoke-virtual {v1, v0}, Landroidx/core/app/y$n;->z0(Landroidx/core/app/y$y;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 36
    invoke-virtual {p2}, Landroid/app/Notification;->getGroup()Ljava/lang/String;

    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->Y(Ljava/lang/String;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 38
    invoke-static {p2}, Landroidx/core/app/y;->H(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->a0(Z)Landroidx/core/app/y$n;

    move-result-object v1

    .line 39
    invoke-static {p2}, Landroidx/core/app/y;->t(Landroid/app/Notification;)Landroidx/core/content/b0;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->f0(Landroidx/core/content/b0;)Landroidx/core/app/y$n;

    move-result-object v1

    iget-wide v2, p2, Landroid/app/Notification;->when:J

    .line 40
    invoke-virtual {v1, v2, v3}, Landroidx/core/app/y$n;->H0(J)Landroidx/core/app/y$n;

    move-result-object v1

    .line 41
    iget-object v2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v3, "android.showWhen"

    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    .line 42
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->r0(Z)Landroidx/core/app/y$n;

    move-result-object v1

    .line 43
    iget-object v2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v3, "android.showChronometer"

    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    .line 44
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->E0(Z)Landroidx/core/app/y$n;

    move-result-object v1

    .line 45
    invoke-static {p2}, Landroidx/core/app/y;->e(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->C(Z)Landroidx/core/app/y$n;

    move-result-object v1

    .line 46
    invoke-static {p2}, Landroidx/core/app/y;->w(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->j0(Z)Landroidx/core/app/y$n;

    move-result-object v1

    .line 47
    invoke-static {p2}, Landroidx/core/app/y;->v(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->i0(Z)Landroidx/core/app/y$n;

    move-result-object v1

    .line 48
    invoke-static {p2}, Landroidx/core/app/y;->s(Landroid/app/Notification;)Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->e0(Z)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->largeIcon:Landroid/graphics/Bitmap;

    .line 49
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->b0(Landroid/graphics/Bitmap;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 50
    invoke-virtual {p2}, Landroid/app/Notification;->getBadgeIconType()I

    move-result v2

    .line 51
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->D(I)Landroidx/core/app/y$n;

    move-result-object v1

    .line 52
    iget-object v2, p2, Landroid/app/Notification;->category:Ljava/lang/String;

    .line 53
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->F(Ljava/lang/String;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 54
    invoke-static {p2}, Landroidx/core/app/y;->g(Landroid/app/Notification;)Landroidx/core/app/y$m;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->E(Landroidx/core/app/y$m;)Landroidx/core/app/y$n;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->number:I

    .line 55
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->h0(I)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 56
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->B0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    .line 57
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->M(Landroid/app/PendingIntent;)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 58
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->T(Landroid/app/PendingIntent;)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->fullScreenIntent:Landroid/app/PendingIntent;

    .line 59
    invoke-static {p2}, Landroidx/core/app/y;->q(Landroid/app/Notification;)Z

    move-result v3

    .line 60
    invoke-virtual {v1, v2, v3}, Landroidx/core/app/y$n;->X(Landroid/app/PendingIntent;Z)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget v3, p2, Landroid/app/Notification;->audioStreamType:I

    .line 61
    invoke-virtual {v1, v2, v3}, Landroidx/core/app/y$n;->y0(Landroid/net/Uri;I)Landroidx/core/app/y$n;

    move-result-object v1

    iget-object v2, p2, Landroid/app/Notification;->vibrate:[J

    .line 62
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->F0([J)Landroidx/core/app/y$n;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->ledARGB:I

    iget v3, p2, Landroid/app/Notification;->ledOnMS:I

    iget v4, p2, Landroid/app/Notification;->ledOffMS:I

    .line 63
    invoke-virtual {v1, v2, v3, v4}, Landroidx/core/app/y$n;->d0(III)Landroidx/core/app/y$n;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->defaults:I

    .line 64
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->S(I)Landroidx/core/app/y$n;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->priority:I

    .line 65
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->k0(I)Landroidx/core/app/y$n;

    move-result-object v1

    .line 66
    iget v2, p2, Landroid/app/Notification;->color:I

    .line 67
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->I(I)Landroidx/core/app/y$n;

    move-result-object v1

    .line 68
    iget v2, p2, Landroid/app/Notification;->visibility:I

    .line 69
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->G0(I)Landroidx/core/app/y$n;

    move-result-object v1

    .line 70
    iget-object v2, p2, Landroid/app/Notification;->publicVersion:Landroid/app/Notification;

    .line 71
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->m0(Landroid/app/Notification;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 72
    invoke-virtual {p2}, Landroid/app/Notification;->getSortKey()Ljava/lang/String;

    move-result-object v2

    .line 73
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->w0(Ljava/lang/String;)Landroidx/core/app/y$n;

    move-result-object v1

    .line 74
    invoke-virtual {p2}, Landroid/app/Notification;->getTimeoutAfter()J

    move-result-wide v2

    .line 75
    invoke-virtual {v1, v2, v3}, Landroidx/core/app/y$n;->D0(J)Landroidx/core/app/y$n;

    move-result-object v1

    .line 76
    invoke-virtual {p2}, Landroid/app/Notification;->getShortcutId()Ljava/lang/String;

    move-result-object v2

    .line 77
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->p0(Ljava/lang/String;)Landroidx/core/app/y$n;

    move-result-object v1

    const-string v2, "android.progressMax"

    .line 78
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v2

    const-string v3, "android.progress"

    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v3

    const-string v4, "android.progressIndeterminate"

    .line 79
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    .line 80
    invoke-virtual {v1, v2, v3, v4}, Landroidx/core/app/y$n;->l0(IIZ)Landroidx/core/app/y$n;

    move-result-object v1

    .line 81
    invoke-static {p2}, Landroidx/core/app/y;->d(Landroid/app/Notification;)Z

    move-result v2

    .line 82
    invoke-virtual {v1, v2}, Landroidx/core/app/y$n;->B(Z)Landroidx/core/app/y$n;

    move-result-object v1

    iget v2, p2, Landroid/app/Notification;->icon:I

    iget v3, p2, Landroid/app/Notification;->iconLevel:I

    .line 83
    invoke-virtual {v1, v2, v3}, Landroidx/core/app/y$n;->u0(II)Landroidx/core/app/y$n;

    move-result-object v1

    .line 84
    invoke-static {p2, v0}, Landroidx/core/app/y$n;->u(Landroid/app/Notification;Landroidx/core/app/y$y;)Landroid/os/Bundle;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/core/app/y$n;->c(Landroid/os/Bundle;)Landroidx/core/app/y$n;

    .line 85
    invoke-static {p2}, Landroidx/core/app/y$n$b;->b(Landroid/app/Notification;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    iput-object v0, p0, Landroidx/core/app/y$n;->W:Ljava/lang/Object;

    .line 86
    invoke-static {p2}, Landroidx/core/app/y$n$b;->a(Landroid/app/Notification;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 87
    invoke-static {v0}, Landroidx/core/graphics/drawable/IconCompat;->l(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    iput-object v0, p0, Landroidx/core/app/y$n;->j:Landroidx/core/graphics/drawable/IconCompat;

    .line 88
    :cond_1
    iget-object v0, p2, Landroid/app/Notification;->actions:[Landroid/app/Notification$Action;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    array-length v2, v0

    if-eqz v2, :cond_2

    .line 89
    array-length v2, v0

    move v3, v1

    :goto_1
    if-ge v3, v2, :cond_2

    aget-object v4, v0, v3

    .line 90
    invoke-static {v4}, Landroidx/core/app/y$b$a;->f(Landroid/app/Notification$Action;)Landroidx/core/app/y$b$a;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/core/app/y$b$a;->c()Landroidx/core/app/y$b;

    move-result-object v4

    invoke-virtual {p0, v4}, Landroidx/core/app/y$n;->b(Landroidx/core/app/y$b;)Landroidx/core/app/y$n;

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    .line 91
    :cond_2
    invoke-static {p2}, Landroidx/core/app/y;->r(Landroid/app/Notification;)Ljava/util/List;

    move-result-object v0

    .line 92
    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    .line 93
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v3, v1

    :goto_2
    if-ge v3, v2, :cond_3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    check-cast v4, Landroidx/core/app/y$b;

    .line 94
    invoke-virtual {p0, v4}, Landroidx/core/app/y$n;->e(Landroidx/core/app/y$b;)Landroidx/core/app/y$n;

    goto :goto_2

    .line 95
    :cond_3
    iget-object v0, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v2, "android.people"

    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 96
    array-length v2, v0

    if-eqz v2, :cond_4

    .line 97
    array-length v2, v0

    move v3, v1

    :goto_3
    if-ge v3, v2, :cond_4

    aget-object v4, v0, v3

    .line 98
    invoke-virtual {p0, v4}, Landroidx/core/app/y$n;->g(Ljava/lang/String;)Landroidx/core/app/y$n;

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    .line 99
    :cond_4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v0, v2, :cond_5

    .line 100
    iget-object p2, p2, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    const-string v0, "android.people.list"

    .line 101
    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p2

    if-eqz p2, :cond_5

    .line 102
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    .line 103
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_4
    if-ge v1, v0, :cond_5

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v1, v1, 0x1

    invoke-static {v2}, Landroidx/core/app/x;->a(Ljava/lang/Object;)Landroid/app/Person;

    move-result-object v2

    .line 104
    invoke-static {v2}, Landroidx/core/app/k0$b;->a(Landroid/app/Person;)Landroidx/core/app/k0;

    move-result-object v2

    .line 105
    invoke-virtual {p0, v2}, Landroidx/core/app/y$n;->f(Landroidx/core/app/k0;)Landroidx/core/app/y$n;

    goto :goto_4

    .line 106
    :cond_5
    const-string p2, "android.chronometerCountDown"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 107
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result p2

    .line 108
    invoke-virtual {p0, p2}, Landroidx/core/app/y$n;->H(Z)Landroidx/core/app/y$n;

    .line 109
    :cond_6
    const-string p2, "android.colorized"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 110
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    invoke-virtual {p0, p1}, Landroidx/core/app/y$n;->J(Z)Landroidx/core/app/y$n;

    :cond_7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/core/app/y$n;->b:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/core/app/y$n;->c:Ljava/util/ArrayList;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/core/app/y$n;->n:Z

    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Landroidx/core/app/y$n;->A:Z

    .line 7
    iput v1, p0, Landroidx/core/app/y$n;->F:I

    .line 8
    iput v1, p0, Landroidx/core/app/y$n;->G:I

    .line 9
    iput v1, p0, Landroidx/core/app/y$n;->M:I

    .line 10
    iput v1, p0, Landroidx/core/app/y$n;->Q:I

    .line 11
    iput v1, p0, Landroidx/core/app/y$n;->R:I

    .line 12
    new-instance v2, Landroid/app/Notification;

    invoke-direct {v2}, Landroid/app/Notification;-><init>()V

    iput-object v2, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 13
    iput-object p1, p0, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 14
    iput-object p2, p0, Landroidx/core/app/y$n;->L:Ljava/lang/String;

    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, v2, Landroid/app/Notification;->when:J

    .line 16
    iget-object p1, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    const/4 p2, -0x1

    iput p2, p1, Landroid/app/Notification;->audioStreamType:I

    .line 17
    iput v1, p0, Landroidx/core/app/y$n;->m:I

    .line 18
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/core/app/y$n;->X:Ljava/util/ArrayList;

    .line 19
    iput-boolean v0, p0, Landroidx/core/app/y$n;->S:Z

    return-void
.end method

.method protected static A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x1400

    .line 10
    if-le v0, v1, :cond_1

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 16
    move-result-object p0

    .line 17
    :cond_1
    return-object p0
.end method

.method private I0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->q:Landroidx/core/app/y$y;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/core/app/y$y;->r()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    return v0
.end method

.method private V(IZ)V
    .locals 1

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 5
    iget v0, p2, Landroid/app/Notification;->flags:I

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p2, Landroid/app/Notification;->flags:I

    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p2, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 13
    iget v0, p2, Landroid/app/Notification;->flags:I

    .line 15
    not-int p1, p1

    .line 16
    and-int/2addr p1, v0

    .line 17
    iput p1, p2, Landroid/app/Notification;->flags:I

    .line 19
    return-void
.end method

.method private static u(Landroid/app/Notification;Landroidx/core/app/y$y;)Landroid/os/Bundle;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 9
    iget-object p0, p0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 11
    invoke-direct {v0, p0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 14
    const-string p0, "android.title"

    .line 16
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 19
    const-string p0, "android.text"

    .line 21
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 24
    const-string p0, "android.infoText"

    .line 26
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 29
    const-string p0, "android.subText"

    .line 31
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 34
    const-string p0, "android.intent.extra.CHANNEL_ID"

    .line 36
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 39
    const-string p0, "android.intent.extra.CHANNEL_GROUP_ID"

    .line 41
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 44
    const-string p0, "android.showWhen"

    .line 46
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 49
    const-string p0, "android.progress"

    .line 51
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 54
    const-string p0, "android.progressMax"

    .line 56
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 59
    const-string p0, "android.progressIndeterminate"

    .line 61
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 64
    const-string p0, "android.chronometerCountDown"

    .line 66
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 69
    const-string p0, "android.colorized"

    .line 71
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 74
    const-string p0, "android.people.list"

    .line 76
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 79
    const-string p0, "android.people"

    .line 81
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 84
    const-string p0, "android.support.sortKey"

    .line 86
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 89
    const-string p0, "android.support.groupKey"

    .line 91
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 94
    const-string p0, "android.support.isGroupSummary"

    .line 96
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 99
    const-string p0, "android.support.localOnly"

    .line 101
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 104
    const-string p0, "android.support.actionExtras"

    .line 106
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 109
    const-string p0, "android.car.EXTENSIONS"

    .line 111
    invoke-virtual {v0, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 114
    move-result-object v1

    .line 115
    if-eqz v1, :cond_1

    .line 117
    new-instance v2, Landroid/os/Bundle;

    .line 119
    invoke-direct {v2, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 122
    const-string v1, "invisible_actions"

    .line 124
    invoke-virtual {v2, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 127
    invoke-virtual {v0, p0, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 130
    :cond_1
    if-eqz p1, :cond_2

    .line 132
    invoke-virtual {p1, v0}, Landroidx/core/app/y$y;->g(Landroid/os/Bundle;)V

    .line 135
    :cond_2
    return-object v0
.end method


# virtual methods
.method public A0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/core/app/y$n;->r:Ljava/lang/CharSequence;

    .line 7
    return-object p0
.end method

.method public B(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->S:Z

    .line 3
    return-object p0
.end method

.method public B0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 6
    move-result-object p1

    .line 7
    iput-object p1, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 9
    return-object p0
.end method

.method public C(Z)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-direct {p0, v0, p1}, Landroidx/core/app/y$n;->V(IZ)V

    .line 6
    return-object p0
.end method

.method public C0(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroidx/core/app/y$n;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 6
    move-result-object p1

    .line 7
    iput-object p1, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    .line 9
    iput-object p2, p0, Landroidx/core/app/y$n;->i:Landroid/widget/RemoteViews;

    .line 11
    return-object p0
.end method

.method public D(I)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->M:I

    .line 3
    return-object p0
.end method

.method public D0(J)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/core/app/y$n;->P:J

    .line 3
    return-object p0
.end method

.method public E(Landroidx/core/app/y$m;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->T:Landroidx/core/app/y$m;

    .line 3
    return-object p0
.end method

.method public E0(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->o:Z

    .line 3
    return-object p0
.end method

.method public F(Ljava/lang/String;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->D:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public F0([J)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput-object p1, v0, Landroid/app/Notification;->vibrate:[J

    .line 5
    return-object p0
.end method

.method public G(Ljava/lang/String;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->L:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public G0(I)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->G:I

    .line 3
    return-object p0
.end method

.method public H(Z)Landroidx/core/app/y$n;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x18
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->p:Z

    .line 3
    invoke-virtual {p0}, Landroidx/core/app/y$n;->t()Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "android.chronometerCountDown"

    .line 9
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 12
    return-object p0
.end method

.method public H0(J)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput-wide p1, v0, Landroid/app/Notification;->when:J

    .line 5
    return-object p0
.end method

.method public I(I)Landroidx/core/app/y$n;
    .locals 0
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->F:I

    .line 3
    return-object p0
.end method

.method public J(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->B:Z

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/core/app/y$n;->C:Z

    .line 6
    return-object p0
.end method

.method public K(Landroid/widget/RemoteViews;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput-object p1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 5
    return-object p0
.end method

.method public L(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/core/app/y$n;->k:Ljava/lang/CharSequence;

    .line 7
    return-object p0
.end method

.method public M(Landroid/app/PendingIntent;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->g:Landroid/app/PendingIntent;

    .line 3
    return-object p0
.end method

.method public N(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/core/app/y$n;->f:Ljava/lang/CharSequence;

    .line 7
    return-object p0
.end method

.method public O(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/core/app/y$n;->e:Ljava/lang/CharSequence;

    .line 7
    return-object p0
.end method

.method public P(Landroid/widget/RemoteViews;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->J:Landroid/widget/RemoteViews;

    .line 3
    return-object p0
.end method

.method public Q(Landroid/widget/RemoteViews;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 3
    return-object p0
.end method

.method public R(Landroid/widget/RemoteViews;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->K:Landroid/widget/RemoteViews;

    .line 3
    return-object p0
.end method

.method public S(I)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput p1, v0, Landroid/app/Notification;->defaults:I

    .line 5
    and-int/lit8 p1, p1, 0x4

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget p1, v0, Landroid/app/Notification;->flags:I

    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 13
    iput p1, v0, Landroid/app/Notification;->flags:I

    .line 15
    :cond_0
    return-object p0
.end method

.method public T(Landroid/app/PendingIntent;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput-object p1, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 5
    return-object p0
.end method

.method public U(Landroid/os/Bundle;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 3
    return-object p0
.end method

.method public W(I)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->R:I

    .line 3
    return-object p0
.end method

.method public X(Landroid/app/PendingIntent;Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->h:Landroid/app/PendingIntent;

    .line 3
    const/16 p1, 0x80

    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/core/app/y$n;->V(IZ)V

    .line 8
    return-object p0
.end method

.method public Y(Ljava/lang/String;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->x:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public Z(I)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->Q:I

    .line 3
    return-object p0
.end method

.method public a(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroidx/core/app/y$n;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->b:Ljava/util/ArrayList;

    .line 3
    new-instance v1, Landroidx/core/app/y$b;

    .line 5
    invoke-direct {v1, p1, p2, p3}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    return-object p0
.end method

.method public a0(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->y:Z

    .line 3
    return-object p0
.end method

.method public b(Landroidx/core/app/y$b;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/core/app/y$n;->b:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_0
    return-object p0
.end method

.method public b0(Landroid/graphics/Bitmap;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 7
    invoke-static {v0, p1}, Landroidx/core/app/y;->I(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Landroidx/core/graphics/drawable/IconCompat;->r(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat;

    .line 14
    move-result-object p1

    .line 15
    :goto_0
    iput-object p1, p0, Landroidx/core/app/y$n;->j:Landroidx/core/graphics/drawable/IconCompat;

    .line 17
    return-object p0
.end method

.method public c(Landroid/os/Bundle;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Landroid/os/Bundle;

    .line 9
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 12
    iput-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 18
    :cond_1
    return-object p0
.end method

.method public c0(Landroid/graphics/drawable/Icon;)Landroidx/core/app/y$n;
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Landroidx/core/graphics/drawable/IconCompat;->l(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat;

    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iput-object p1, p0, Landroidx/core/app/y$n;->j:Landroidx/core/graphics/drawable/IconCompat;

    .line 11
    return-object p0
.end method

.method public d(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroidx/core/app/y$n;
    .locals 2
    .annotation build Landroidx/annotation/x0;
        value = 0x15
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    .line 3
    new-instance v1, Landroidx/core/app/y$b;

    .line 5
    invoke-direct {v1, p1, p2, p3}, Landroidx/core/app/y$b;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    .line 8
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    return-object p0
.end method

.method public d0(III)Landroidx/core/app/y$n;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput p1, v0, Landroid/app/Notification;->ledARGB:I

    .line 5
    iput p2, v0, Landroid/app/Notification;->ledOnMS:I

    .line 7
    iput p3, v0, Landroid/app/Notification;->ledOffMS:I

    .line 9
    if-eqz p2, :cond_0

    .line 11
    if-eqz p3, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iget p2, v0, Landroid/app/Notification;->flags:I

    .line 18
    and-int/lit8 p2, p2, -0x2

    .line 20
    or-int/2addr p1, p2

    .line 21
    iput p1, v0, Landroid/app/Notification;->flags:I

    .line 23
    return-object p0
.end method

.method public e(Landroidx/core/app/y$b;)Landroidx/core/app/y$n;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x15
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_0
    return-object p0
.end method

.method public e0(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->A:Z

    .line 3
    return-object p0
.end method

.method public f(Landroidx/core/app/k0;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/core/app/y$n;->c:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_0
    return-object p0
.end method

.method public f0(Landroidx/core/content/b0;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->O:Landroidx/core/content/b0;

    .line 3
    return-object p0
.end method

.method public g(Ljava/lang/String;)Landroidx/core/app/y$n;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/core/app/y$n;->X:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    :cond_0
    return-object p0
.end method

.method public g0()Landroidx/core/app/y$n;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/core/app/y$n;->V:Z

    .line 4
    return-object p0
.end method

.method public h()Landroid/app/Notification;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/app/a0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/app/a0;-><init>(Landroidx/core/app/y$n;)V

    .line 6
    invoke-virtual {v0}, Landroidx/core/app/a0;->c()Landroid/app/Notification;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public h0(I)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->l:I

    .line 3
    return-object p0
.end method

.method public i()Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->b:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    return-object p0
.end method

.method public i0(Z)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0, p1}, Landroidx/core/app/y$n;->V(IZ)V

    .line 5
    return-object p0
.end method

.method public j()Landroidx/core/app/y$n;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 8
    const-string v1, "android.car.EXTENSIONS"

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    new-instance v2, Landroid/os/Bundle;

    .line 18
    invoke-direct {v2, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 21
    const-string v0, "invisible_actions"

    .line 23
    invoke-virtual {v2, v0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 26
    iget-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 31
    :cond_0
    return-object p0
.end method

.method public j0(Z)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-direct {p0, v0, p1}, Landroidx/core/app/y$n;->V(IZ)V

    .line 6
    return-object p0
.end method

.method public k()Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->c:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/core/app/y$n;->X:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 11
    return-object p0
.end method

.method public k0(I)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->m:I

    .line 3
    return-object p0
.end method

.method public l()Landroid/widget/RemoteViews;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->J:Landroid/widget/RemoteViews;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/core/app/y$n;->I0()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/core/app/y$n;->J:Landroid/widget/RemoteViews;

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Landroidx/core/app/a0;

    .line 16
    invoke-direct {v0, p0}, Landroidx/core/app/a0;-><init>(Landroidx/core/app/y$n;)V

    .line 19
    invoke-virtual {v0}, Landroidx/core/app/a0;->c()Landroid/app/Notification;

    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 25
    invoke-static {v1, v0}, Landroidx/core/app/y$n$c;->d(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Landroidx/core/app/y$n$c;->a(Landroid/app/Notification$Builder;)Landroid/widget/RemoteViews;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public l0(IIZ)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/core/app/y$n;->u:I

    .line 3
    iput p2, p0, Landroidx/core/app/y$n;->v:I

    .line 5
    iput-boolean p3, p0, Landroidx/core/app/y$n;->w:Z

    .line 7
    return-object p0
.end method

.method public m()Landroid/widget/RemoteViews;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/core/app/y$n;->I0()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Landroidx/core/app/a0;

    .line 16
    invoke-direct {v0, p0}, Landroidx/core/app/a0;-><init>(Landroidx/core/app/y$n;)V

    .line 19
    invoke-virtual {v0}, Landroidx/core/app/a0;->c()Landroid/app/Notification;

    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 25
    invoke-static {v1, v0}, Landroidx/core/app/y$n$c;->d(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Landroidx/core/app/y$n$c;->b(Landroid/app/Notification$Builder;)Landroid/widget/RemoteViews;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public m0(Landroid/app/Notification;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->H:Landroid/app/Notification;

    .line 3
    return-object p0
.end method

.method public n()Landroid/widget/RemoteViews;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BuilderSetStyle"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->K:Landroid/widget/RemoteViews;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Landroidx/core/app/y$n;->I0()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/core/app/y$n;->K:Landroid/widget/RemoteViews;

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Landroidx/core/app/a0;

    .line 16
    invoke-direct {v0, p0}, Landroidx/core/app/a0;-><init>(Landroidx/core/app/y$n;)V

    .line 19
    invoke-virtual {v0}, Landroidx/core/app/a0;->c()Landroid/app/Notification;

    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 25
    invoke-static {v1, v0}, Landroidx/core/app/y$n$c;->d(Landroid/content/Context;Landroid/app/Notification;)Landroid/app/Notification$Builder;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Landroidx/core/app/y$n$c;->c(Landroid/app/Notification$Builder;)Landroid/widget/RemoteViews;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public n0([Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->t:[Ljava/lang/CharSequence;

    .line 3
    return-object p0
.end method

.method public o(Landroidx/core/app/y$r;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Landroidx/core/app/y$r;->a(Landroidx/core/app/y$n;)Landroidx/core/app/y$n;

    .line 4
    return-object p0
.end method

.method public o0(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/core/app/y$n;->A(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/core/app/y$n;->s:Ljava/lang/CharSequence;

    .line 7
    return-object p0
.end method

.method public p()Landroid/widget/RemoteViews;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->J:Landroid/widget/RemoteViews;

    .line 3
    return-object v0
.end method

.method public p0(Ljava/lang/String;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->N:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public q()Landroidx/core/app/y$m;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->T:Landroidx/core/app/y$m;

    .line 3
    return-object v0
.end method

.method public q0(Landroidx/core/content/pm/j;)Landroidx/core/app/y$n;
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroidx/core/content/pm/j;->k()Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/core/app/y$n;->N:Ljava/lang/String;

    .line 10
    iget-object v0, p0, Landroidx/core/app/y$n;->O:Landroidx/core/content/b0;

    .line 12
    if-nez v0, :cond_2

    .line 14
    invoke-virtual {p1}, Landroidx/core/content/pm/j;->o()Landroidx/core/content/b0;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p1}, Landroidx/core/content/pm/j;->o()Landroidx/core/content/b0;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Landroidx/core/app/y$n;->O:Landroidx/core/content/b0;

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p1}, Landroidx/core/content/pm/j;->k()Ljava/lang/String;

    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_2

    .line 33
    new-instance v0, Landroidx/core/content/b0;

    .line 35
    invoke-virtual {p1}, Landroidx/core/content/pm/j;->k()Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, v1}, Landroidx/core/content/b0;-><init>(Ljava/lang/String;)V

    .line 42
    iput-object v0, p0, Landroidx/core/app/y$n;->O:Landroidx/core/content/b0;

    .line 44
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/core/app/y$n;->e:Ljava/lang/CharSequence;

    .line 46
    if-nez v0, :cond_3

    .line 48
    invoke-virtual {p1}, Landroidx/core/content/pm/j;->w()Ljava/lang/CharSequence;

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p0, p1}, Landroidx/core/app/y$n;->O(Ljava/lang/CharSequence;)Landroidx/core/app/y$n;

    .line 55
    :cond_3
    :goto_1
    return-object p0
.end method

.method public r()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/y$n;->F:I

    .line 3
    return v0
.end method

.method public r0(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->n:Z

    .line 3
    return-object p0
.end method

.method public s()Landroid/widget/RemoteViews;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->I:Landroid/widget/RemoteViews;

    .line 3
    return-object v0
.end method

.method public s0(Z)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/core/app/y$n;->V:Z

    .line 3
    return-object p0
.end method

.method public t()Landroid/os/Bundle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/os/Bundle;

    .line 7
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/core/app/y$n;->E:Landroid/os/Bundle;

    .line 14
    return-object v0
.end method

.method public t0(I)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput p1, v0, Landroid/app/Notification;->icon:I

    .line 5
    return-object p0
.end method

.method public u0(II)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput p1, v0, Landroid/app/Notification;->icon:I

    .line 5
    iput p2, v0, Landroid/app/Notification;->iconLevel:I

    .line 7
    return-object p0
.end method

.method public v()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/y$n;->R:I

    .line 3
    return v0
.end method

.method public v0(Landroidx/core/graphics/drawable/IconCompat;)Landroidx/core/app/y$n;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x17
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/core/graphics/drawable/IconCompat;->K(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Landroidx/core/app/y$n;->W:Ljava/lang/Object;

    .line 9
    return-object p0
.end method

.method public w()Landroid/widget/RemoteViews;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->K:Landroid/widget/RemoteViews;

    .line 3
    return-object v0
.end method

.method public w0(Ljava/lang/String;)Landroidx/core/app/y$n;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/app/y$n;->z:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public x()Landroid/app/Notification;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/app/y$n;->h()Landroid/app/Notification;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public x0(Landroid/net/Uri;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput-object p1, v0, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 5
    const/4 p1, -0x1

    .line 6
    iput p1, v0, Landroid/app/Notification;->audioStreamType:I

    .line 8
    invoke-static {}, Landroidx/core/app/y$n$a;->b()Landroid/media/AudioAttributes$Builder;

    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-static {p1, v0}, Landroidx/core/app/y$n$a;->c(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-static {p1, v0}, Landroidx/core/app/y$n$a;->e(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 24
    invoke-static {p1}, Landroidx/core/app/y$n$a;->a(Landroid/media/AudioAttributes$Builder;)Landroid/media/AudioAttributes;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, v0, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 30
    return-object p0
.end method

.method public y()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/app/y$n;->m:I

    .line 3
    return v0
.end method

.method public y0(Landroid/net/Uri;I)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 3
    iput-object p1, v0, Landroid/app/Notification;->sound:Landroid/net/Uri;

    .line 5
    iput p2, v0, Landroid/app/Notification;->audioStreamType:I

    .line 7
    invoke-static {}, Landroidx/core/app/y$n$a;->b()Landroid/media/AudioAttributes$Builder;

    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x4

    .line 12
    invoke-static {p1, v0}, Landroidx/core/app/y$n$a;->c(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1, p2}, Landroidx/core/app/y$n$a;->d(Landroid/media/AudioAttributes$Builder;I)Landroid/media/AudioAttributes$Builder;

    .line 19
    move-result-object p1

    .line 20
    iget-object p2, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 22
    invoke-static {p1}, Landroidx/core/app/y$n$a;->a(Landroid/media/AudioAttributes$Builder;)Landroid/media/AudioAttributes;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p2, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    .line 28
    return-object p0
.end method

.method public z()J
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/core/app/y$n;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/core/app/y$n;->U:Landroid/app/Notification;

    .line 7
    iget-wide v0, v0, Landroid/app/Notification;->when:J

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 12
    return-wide v0
.end method

.method public z0(Landroidx/core/app/y$y;)Landroidx/core/app/y$n;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/y$n;->q:Landroidx/core/app/y$y;

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    iput-object p1, p0, Landroidx/core/app/y$n;->q:Landroidx/core/app/y$y;

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1, p0}, Landroidx/core/app/y$y;->z(Landroidx/core/app/y$n;)V

    .line 12
    :cond_0
    return-object p0
.end method
