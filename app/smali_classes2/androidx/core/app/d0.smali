.class public final Landroidx/core/app/d0;
.super Ljava/lang/Object;
.source "NotificationManagerCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/app/d0$g;,
        Landroidx/core/app/d0$m;,
        Landroidx/core/app/d0$j;,
        Landroidx/core/app/d0$i;,
        Landroidx/core/app/d0$a;,
        Landroidx/core/app/d0$b;,
        Landroidx/core/app/d0$c;,
        Landroidx/core/app/d0$e;,
        Landroidx/core/app/d0$d;,
        Landroidx/core/app/d0$f;,
        Landroidx/core/app/d0$l;,
        Landroidx/core/app/d0$k;,
        Landroidx/core/app/d0$h;
    }
.end annotation


# static fields
.field public static final A:I = 0x4

.field public static final B:I = 0x5

.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field static final h:I = 0x13

.field private static final i:I = 0x3e8

.field private static final j:I = 0x6

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/Object;

.field private static m:Ljava/lang/String; = null
    .annotation build Landroidx/annotation/b0;
        value = "sEnabledNotificationListenersLock"
    .end annotation
.end field

.field private static n:Ljava/util/Set; = null
    .annotation build Landroidx/annotation/b0;
        value = "sEnabledNotificationListenersLock"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final o:Ljava/lang/Object;

.field private static p:Landroidx/core/app/d0$l; = null
    .annotation build Landroidx/annotation/b0;
        value = "sLock"
    .end annotation
.end field

.field public static final q:I = 0x1

.field public static final r:I = 0x2

.field public static final s:I = 0x3

.field public static final t:I = 0x4

.field public static final u:I = 0x0

.field public static final v:I = -0x3e8

.field public static final w:I = 0x0

.field public static final x:I = 0x1

.field public static final y:I = 0x2

.field public static final z:I = 0x3


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroid/app/NotificationManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "NotifManCompat"

    sput-object v0, Landroidx/core/app/d0;->c:Ljava/lang/String;

    const-string v0, "checkOpNoThrow"

    sput-object v0, Landroidx/core/app/d0;->d:Ljava/lang/String;

    const-string v0, "OP_POST_NOTIFICATION"

    sput-object v0, Landroidx/core/app/d0;->e:Ljava/lang/String;

    const-string v0, "android.support.useSideChannel"

    sput-object v0, Landroidx/core/app/d0;->f:Ljava/lang/String;

    const-string v0, "android.support.BIND_NOTIFICATION_SIDE_CHANNEL"

    sput-object v0, Landroidx/core/app/d0;->g:Ljava/lang/String;

    const-string v0, "enabled_notification_listeners"

    sput-object v0, Landroidx/core/app/d0;->k:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/core/app/d0;->l:Ljava/lang/Object;

    .line 8
    new-instance v0, Ljava/util/HashSet;

    .line 10
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 13
    sput-object v0, Landroidx/core/app/d0;->n:Ljava/util/Set;

    .line 15
    new-instance v0, Ljava/lang/Object;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    sput-object v0, Landroidx/core/app/d0;->o:Ljava/lang/Object;

    .line 22
    return-void
.end method

.method constructor <init>(Landroid/app/NotificationManager;Landroid/content/Context;)V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p2, p0, Landroidx/core/app/d0;->a:Landroid/content/Context;

    .line 6
    iput-object p1, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/core/app/d0;->a:Landroid/content/Context;

    .line 3
    const-string v0, "notification"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/NotificationManager;

    iput-object p1, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    return-void
.end method

.method private I(Landroidx/core/app/d0$m;)V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/core/app/d0;->o:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Landroidx/core/app/d0;->p:Landroidx/core/app/d0$l;

    .line 6
    if-nez v1, :cond_0

    .line 8
    new-instance v1, Landroidx/core/app/d0$l;

    .line 10
    iget-object v2, p0, Landroidx/core/app/d0;->a:Landroid/content/Context;

    .line 12
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v1, v2}, Landroidx/core/app/d0$l;-><init>(Landroid/content/Context;)V

    .line 19
    sput-object v1, Landroidx/core/app/d0;->p:Landroidx/core/app/d0$l;

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    sget-object v1, Landroidx/core/app/d0;->p:Landroidx/core/app/d0$l;

    .line 26
    invoke-virtual {v1, p1}, Landroidx/core/app/d0$l;->h(Landroidx/core/app/d0$m;)V

    .line 29
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1
.end method

.method private static J(Landroid/app/Notification;)Z
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroid/app/Notification;->extras:Landroid/os/Bundle;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    const-string v0, "android.support.useSideChannel"

    .line 7
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static q(Landroid/content/Context;)Landroidx/core/app/d0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/core/app/d0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/core/app/d0;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method public static t(Landroid/content/Context;)Ljava/util/Set;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "enabled_notification_listeners"

    .line 7
    invoke-static {p0, v0}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    sget-object v0, Landroidx/core/app/d0;->l:Ljava/lang/Object;

    .line 13
    monitor-enter v0

    .line 14
    if-eqz p0, :cond_2

    .line 16
    :try_start_0
    sget-object v1, Landroidx/core/app/d0;->m:Ljava/lang/String;

    .line 18
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_2

    .line 24
    const-string v1, ":"

    .line 26
    const/4 v2, -0x1

    .line 27
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 30
    move-result-object v1

    .line 31
    new-instance v2, Ljava/util/HashSet;

    .line 33
    array-length v3, v1

    .line 34
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(I)V

    .line 37
    array-length v3, v1

    .line 38
    const/4 v4, 0x0

    .line 39
    :goto_0
    if-ge v4, v3, :cond_1

    .line 41
    aget-object v5, v1, v4

    .line 43
    invoke-static {v5}, Landroid/content/ComponentName;->unflattenFromString(Ljava/lang/String;)Landroid/content/ComponentName;

    .line 46
    move-result-object v5

    .line 47
    if-eqz v5, :cond_0

    .line 49
    invoke-virtual {v5}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {v2, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception p0

    .line 58
    goto :goto_2

    .line 59
    :cond_0
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    sput-object v2, Landroidx/core/app/d0;->n:Ljava/util/Set;

    .line 64
    sput-object p0, Landroidx/core/app/d0;->m:Ljava/lang/String;

    .line 66
    :cond_2
    sget-object p0, Landroidx/core/app/d0;->n:Ljava/util/Set;

    .line 68
    monitor-exit v0

    .line 69
    return-object p0

    .line 70
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    throw p0
.end method


# virtual methods
.method public A(Ljava/lang/String;)Landroidx/core/app/w;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/core/app/d0;->z(Ljava/lang/String;)Landroid/app/NotificationChannelGroup;

    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_1

    .line 13
    new-instance v0, Landroidx/core/app/w;

    .line 15
    invoke-direct {v0, p1}, Landroidx/core/app/w;-><init>(Landroid/app/NotificationChannelGroup;)V

    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/core/app/d0;->z(Ljava/lang/String;)Landroid/app/NotificationChannelGroup;

    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    new-instance v0, Landroidx/core/app/w;

    .line 27
    iget-object v1, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 29
    invoke-virtual {v1}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 32
    move-result-object v1

    .line 33
    invoke-direct {v0, p1, v1}, Landroidx/core/app/w;-><init>(Landroid/app/NotificationChannelGroup;Ljava/util/List;)V

    .line 36
    return-object v0

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public B()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannelGroup;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannelGroups()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public C()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/core/app/w;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    iget-object v1, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 5
    invoke-virtual {v1}, Landroid/app/NotificationManager;->getNotificationChannelGroups()Ljava/util/List;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_3

    .line 15
    const/16 v2, 0x1c

    .line 17
    if-lt v0, v2, :cond_0

    .line 19
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 24
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 27
    move-result-object v0

    .line 28
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    .line 30
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 33
    move-result v4

    .line 34
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    move-result-object v1

    .line 41
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Landroid/app/NotificationChannelGroup;

    .line 53
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    if-lt v5, v2, :cond_1

    .line 57
    new-instance v5, Landroidx/core/app/w;

    .line 59
    invoke-direct {v5, v4}, Landroidx/core/app/w;-><init>(Landroid/app/NotificationChannelGroup;)V

    .line 62
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    new-instance v5, Landroidx/core/app/w;

    .line 68
    invoke-direct {v5, v4, v0}, Landroidx/core/app/w;-><init>(Landroid/app/NotificationChannelGroup;Ljava/util/List;)V

    .line 71
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    return-object v3

    .line 76
    :cond_3
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 78
    return-object v0
.end method

.method public D()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public E()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/core/app/v;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v2

    .line 19
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    move-result-object v0

    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Landroid/app/NotificationChannel;

    .line 38
    new-instance v3, Landroidx/core/app/v;

    .line 40
    invoke-direct {v3, v2}, Landroidx/core/app/v;-><init>(Landroid/app/NotificationChannel;)V

    .line 43
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return-object v1

    .line 48
    :cond_1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 50
    return-object v0
.end method

.method public F(ILandroid/app/Notification;)V
    .locals 1
    .annotation build Landroidx/annotation/b1;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, Landroidx/core/app/d0;->G(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 5
    return-void
.end method

.method public G(Ljava/lang/String;ILandroid/app/Notification;)V
    .locals 2
    .annotation build Landroidx/annotation/b1;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .prologue
    .line 1
    invoke-static {p3}, Landroidx/core/app/d0;->J(Landroid/app/Notification;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Landroidx/core/app/d0$j;

    .line 9
    iget-object v1, p0, Landroidx/core/app/d0;->a:Landroid/content/Context;

    .line 11
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1, p2, p1, p3}, Landroidx/core/app/d0$j;-><init>(Ljava/lang/String;ILjava/lang/String;Landroid/app/Notification;)V

    .line 18
    invoke-direct {p0, v0}, Landroidx/core/app/d0;->I(Landroidx/core/app/d0$m;)V

    .line 21
    iget-object p3, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 23
    invoke-virtual {p3, p1, p2}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 29
    invoke-virtual {v0, p1, p2, p3}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 32
    return-void
.end method

.method public H(Ljava/util/List;)V
    .locals 5
    .annotation build Landroidx/annotation/b1;
        value = "android.permission.POST_NOTIFICATIONS"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/app/d0$i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroidx/core/app/d0$i;

    .line 14
    iget-object v3, v2, Landroidx/core/app/d0$i;->a:Ljava/lang/String;

    .line 16
    iget v4, v2, Landroidx/core/app/d0$i;->b:I

    .line 18
    iget-object v2, v2, Landroidx/core/app/d0$i;->c:Landroid/app/Notification;

    .line 20
    invoke-virtual {p0, v3, v4, v2}, Landroidx/core/app/d0;->G(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()Z
    .locals 3

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    const/16 v1, 0x22

    .line 11
    if-ge v0, v1, :cond_2

    .line 13
    iget-object v0, p0, Landroidx/core/app/d0;->a:Landroid/content/Context;

    .line 15
    const-string v1, "android.permission.USE_FULL_SCREEN_INTENT"

    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    return v2

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    return v0

    .line 26
    :cond_2
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 28
    invoke-static {v0}, Landroidx/core/app/d0$f;->a(Landroid/app/NotificationManager;)Z

    .line 31
    move-result v0

    .line 32
    return v0
.end method

.method public c(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/core/app/d0;->d(Ljava/lang/String;I)V

    .line 5
    return-void
.end method

.method public d(Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 6
    return-void
.end method

.method public e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->cancelAll()V

    .line 6
    return-void
.end method

.method public f(Landroid/app/NotificationChannel;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 6
    return-void
.end method

.method public g(Landroidx/core/app/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/core/app/v;->m()Landroid/app/NotificationChannel;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/core/app/d0;->f(Landroid/app/NotificationChannel;)V

    .line 8
    return-void
.end method

.method public h(Landroid/app/NotificationChannelGroup;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->createNotificationChannelGroup(Landroid/app/NotificationChannelGroup;)V

    .line 6
    return-void
.end method

.method public i(Landroidx/core/app/w;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/core/app/w;->f()Landroid/app/NotificationChannelGroup;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/core/app/d0;->h(Landroid/app/NotificationChannelGroup;)V

    .line 8
    return-void
.end method

.method public j(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannelGroup;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->createNotificationChannelGroups(Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public k(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/app/w;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/core/app/w;

    .line 32
    invoke-virtual {v1}, Landroidx/core/app/w;->f()Landroid/app/NotificationChannelGroup;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p1, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 42
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->createNotificationChannelGroups(Ljava/util/List;)V

    .line 45
    :cond_1
    return-void
.end method

.method public l(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannel;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->createNotificationChannels(Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public m(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/core/app/v;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/core/app/v;

    .line 32
    invoke-virtual {v1}, Landroidx/core/app/v;->m()Landroid/app/NotificationChannel;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p1, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 42
    invoke-virtual {p1, v0}, Landroid/app/NotificationManager;->createNotificationChannels(Ljava/util/List;)V

    .line 45
    :cond_1
    return-void
.end method

.method public n(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public o(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->deleteNotificationChannelGroup(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public p(Ljava/util/Collection;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannels()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroid/app/NotificationChannel;

    .line 23
    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    .line 26
    move-result-object v2

    .line 27
    invoke-interface {p1, v2}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    const/16 v3, 0x1e

    .line 38
    if-lt v2, v3, :cond_1

    .line 40
    invoke-static {v1}, Landroidx/core/app/d0$e;->b(Landroid/app/NotificationChannel;)Ljava/lang/String;

    .line 43
    move-result-object v2

    .line 44
    invoke-interface {p1, v2}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v2, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 53
    invoke-virtual {v1}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v2, v1}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    return-void
.end method

.method public r()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/service/notification/StatusBarNotification;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-static {v0}, Landroidx/core/app/d0$a;->a(Landroid/app/NotificationManager;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getCurrentInterruptionFilter()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getImportance()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v(Ljava/lang/String;)Landroid/app/NotificationChannel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 9
    invoke-static {v0, p1, p2}, Landroidx/core/app/d0$e;->a(Landroid/app/NotificationManager;Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object p2, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 16
    invoke-virtual {p2, p1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public x(Ljava/lang/String;)Landroidx/core/app/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    new-instance v0, Landroidx/core/app/v;

    .line 11
    invoke-direct {v0, p1}, Landroidx/core/app/v;-><init>(Landroid/app/NotificationChannel;)V

    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return-object p1
.end method

.method public y(Ljava/lang/String;Ljava/lang/String;)Landroidx/core/app/v;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/core/app/d0;->w(Ljava/lang/String;Ljava/lang/String;)Landroid/app/NotificationChannel;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    new-instance p2, Landroidx/core/app/v;

    .line 9
    invoke-direct {p2, p1}, Landroidx/core/app/v;-><init>(Landroid/app/NotificationChannel;)V

    .line 12
    return-object p2

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return-object p1
.end method

.method public z(Ljava/lang/String;)Landroid/app/NotificationChannelGroup;
    .locals 3

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 9
    invoke-static {v0, p1}, Landroidx/core/app/d0$d;->a(Landroid/app/NotificationManager;Ljava/lang/String;)Landroid/app/NotificationChannelGroup;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/core/app/d0;->b:Landroid/app/NotificationManager;

    .line 16
    invoke-virtual {v0}, Landroid/app/NotificationManager;->getNotificationChannelGroups()Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v0

    .line 24
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroid/app/NotificationChannelGroup;

    .line 36
    invoke-virtual {v1}, Landroid/app/NotificationChannelGroup;->getId()Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 46
    return-object v1

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method
