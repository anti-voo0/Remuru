.class public Landroidx/work/impl/foreground/b;
.super Ljava/lang/Object;
.source "SystemForegroundDispatcher.java"

# interfaces
.implements Landroidx/work/impl/constraints/f;
.implements Landroidx/work/impl/f;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/foreground/b$b;
    }
.end annotation


# static fields
.field static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;

.field private static final p:Ljava/lang/String;

.field private static final q:Ljava/lang/String;

.field private static final r:Ljava/lang/String;

.field private static final s:Ljava/lang/String;

.field private static final t:Ljava/lang/String;


# instance fields
.field private a:Landroid/content/Context;

.field private b:Landroidx/work/impl/c1;

.field private final c:Landroidx/work/impl/utils/taskexecutor/b;

.field final d:Ljava/lang/Object;

.field e:Landroidx/work/impl/model/p;

.field final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/work/impl/model/p;",
            "Landroidx/work/q;",
            ">;"
        }
    .end annotation
.end field

.field final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/work/impl/model/p;",
            "Landroidx/work/impl/model/x;",
            ">;"
        }
    .end annotation
.end field

.field final h:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/work/impl/model/p;",
            "Lkotlinx/coroutines/m2;",
            ">;"
        }
    .end annotation
.end field

.field final i:Landroidx/work/impl/constraints/i;

.field private j:Landroidx/work/impl/foreground/b$b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "KEY_GENERATION"

    sput-object v0, Landroidx/work/impl/foreground/b;->p:Ljava/lang/String;

    const-string v0, "ACTION_START_FOREGROUND"

    sput-object v0, Landroidx/work/impl/foreground/b;->q:Ljava/lang/String;

    const-string v0, "ACTION_NOTIFY"

    sput-object v0, Landroidx/work/impl/foreground/b;->r:Ljava/lang/String;

    const-string v0, "ACTION_CANCEL_WORK"

    sput-object v0, Landroidx/work/impl/foreground/b;->s:Ljava/lang/String;

    const-string v0, "ACTION_STOP_FOREGROUND"

    sput-object v0, Landroidx/work/impl/foreground/b;->t:Ljava/lang/String;

    const-string v0, "KEY_NOTIFICATION"

    sput-object v0, Landroidx/work/impl/foreground/b;->l:Ljava/lang/String;

    const-string v0, "KEY_NOTIFICATION_ID"

    sput-object v0, Landroidx/work/impl/foreground/b;->m:Ljava/lang/String;

    const-string v0, "KEY_FOREGROUND_SERVICE_TYPE"

    sput-object v0, Landroidx/work/impl/foreground/b;->n:Ljava/lang/String;

    const-string v0, "KEY_WORKSPEC_ID"

    sput-object v0, Landroidx/work/impl/foreground/b;->o:Ljava/lang/String;

    .line 1
    const-string v0, "SystemFgDispatcher"

    .line 3
    invoke-static {v0}, Landroidx/work/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/work/impl/foreground/b;->k:Ljava/lang/String;

    .line 9
    return-void
.end method

.method constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "context"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/work/impl/foreground/b;->a:Landroid/content/Context;

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/work/impl/foreground/b;->d:Ljava/lang/Object;

    .line 4
    invoke-static {p1}, Landroidx/work/impl/c1;->O(Landroid/content/Context;)Landroidx/work/impl/c1;

    move-result-object p1

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 5
    invoke-virtual {p1}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    move-result-object p1

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->c:Landroidx/work/impl/utils/taskexecutor/b;

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 7
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 8
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->h:Ljava/util/Map;

    .line 9
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->g:Ljava/util/Map;

    .line 10
    new-instance p1, Landroidx/work/impl/constraints/i;

    iget-object v0, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    invoke-virtual {v0}, Landroidx/work/impl/c1;->T()Landroidx/work/impl/constraints/trackers/n;

    move-result-object v0

    invoke-direct {p1, v0}, Landroidx/work/impl/constraints/i;-><init>(Landroidx/work/impl/constraints/trackers/n;)V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->i:Landroidx/work/impl/constraints/i;

    .line 11
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    invoke-virtual {p1}, Landroidx/work/impl/c1;->Q()Landroidx/work/impl/t;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/work/impl/t;->e(Landroidx/work/impl/f;)V

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Landroidx/work/impl/c1;Landroidx/work/impl/constraints/i;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/c1;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/work/impl/constraints/i;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "workManagerImpl",
            "tracker"
        }
    .end annotation

    .prologue
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    iput-object p1, p0, Landroidx/work/impl/foreground/b;->a:Landroid/content/Context;

    .line 14
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->d:Ljava/lang/Object;

    .line 15
    iput-object p2, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 16
    invoke-virtual {p2}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    move-result-object p1

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->c:Landroidx/work/impl/utils/taskexecutor/b;

    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 18
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 19
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->h:Ljava/util/Map;

    .line 20
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Landroidx/work/impl/foreground/b;->g:Ljava/util/Map;

    .line 21
    iput-object p3, p0, Landroidx/work/impl/foreground/b;->i:Landroidx/work/impl/constraints/i;

    .line 22
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    invoke-virtual {p1}, Landroidx/work/impl/c1;->Q()Landroidx/work/impl/t;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroidx/work/impl/t;->e(Landroidx/work/impl/f;)V

    return-void
.end method

.method static synthetic a(Landroidx/work/impl/foreground/b;)Landroidx/work/impl/c1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/work/impl/foreground/b;)Landroidx/work/impl/utils/taskexecutor/b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/work/impl/foreground/b;->c:Landroidx/work/impl/utils/taskexecutor/b;

    .line 3
    return-object p0
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "context",
            "workSpecId"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-class v1, Landroidx/work/impl/foreground/SystemForegroundService;

    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    const-string p0, "ACTION_CANCEL_WORK"

    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    new-instance p0, Ljava/lang/StringBuilder;

    .line 15
    const-string v1, "workspec://"

    .line 17
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 34
    const-string p0, "KEY_WORKSPEC_ID"

    .line 36
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    return-object v0
.end method

.method public static f(Landroid/content/Context;Landroidx/work/impl/model/p;Landroidx/work/q;)Landroid/content/Intent;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "id",
            "info"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-class v1, Landroidx/work/impl/foreground/SystemForegroundService;

    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    const-string p0, "ACTION_NOTIFY"

    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    invoke-virtual {p2}, Landroidx/work/q;->c()I

    .line 16
    move-result p0

    .line 17
    const-string v1, "KEY_NOTIFICATION_ID"

    .line 19
    invoke-virtual {v0, v1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 22
    const-string p0, "KEY_FOREGROUND_SERVICE_TYPE"

    .line 24
    invoke-virtual {p2}, Landroidx/work/q;->a()I

    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 31
    const-string p0, "KEY_NOTIFICATION"

    .line 33
    invoke-virtual {p2}, Landroidx/work/q;->b()Landroid/app/Notification;

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {v0, p0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 40
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 43
    move-result-object p0

    .line 44
    const-string p2, "KEY_WORKSPEC_ID"

    .line 46
    invoke-virtual {v0, p2, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 49
    const-string p0, "KEY_GENERATION"

    .line 51
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->e()I

    .line 54
    move-result p1

    .line 55
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 58
    return-object v0
.end method

.method public static g(Landroid/content/Context;Landroidx/work/impl/model/p;Landroidx/work/q;)Landroid/content/Intent;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "id",
            "info"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-class v1, Landroidx/work/impl/foreground/SystemForegroundService;

    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    const-string p0, "ACTION_START_FOREGROUND"

    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->f()Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    const-string v1, "KEY_WORKSPEC_ID"

    .line 19
    invoke-virtual {v0, v1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 22
    const-string p0, "KEY_GENERATION"

    .line 24
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->e()I

    .line 27
    move-result p1

    .line 28
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 31
    invoke-virtual {p2}, Landroidx/work/q;->c()I

    .line 34
    move-result p0

    .line 35
    const-string p1, "KEY_NOTIFICATION_ID"

    .line 37
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 40
    const-string p0, "KEY_FOREGROUND_SERVICE_TYPE"

    .line 42
    invoke-virtual {p2}, Landroidx/work/q;->a()I

    .line 45
    move-result p1

    .line 46
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 49
    const-string p0, "KEY_NOTIFICATION"

    .line 51
    invoke-virtual {p2}, Landroidx/work/q;->b()Landroid/app/Notification;

    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 58
    return-object v0
.end method

.method public static h(Landroid/content/Context;)Landroid/content/Intent;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "context"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 3
    const-class v1, Landroidx/work/impl/foreground/SystemForegroundService;

    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    const-string p0, "ACTION_STOP_FOREGROUND"

    .line 10
    invoke-virtual {v0, p0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    return-object v0
.end method

.method private i(Landroid/content/Intent;)V
    .locals 1
    .param p1    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "intent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    const-string v0, "KEY_WORKSPEC_ID"

    .line 13
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 27
    invoke-static {p1}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Landroidx/work/impl/c1;->h(Ljava/util/UUID;)Landroidx/work/j0;

    .line 34
    :cond_0
    return-void
.end method

.method private j(Landroid/content/Intent;)V
    .locals 6
    .param p1    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "intent"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    const-string v0, "KEY_NOTIFICATION_ID"

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 11
    move-result v0

    .line 12
    const-string v2, "KEY_FOREGROUND_SERVICE_TYPE"

    .line 14
    invoke-virtual {p1, v2, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 17
    move-result v2

    .line 18
    const-string v3, "KEY_WORKSPEC_ID"

    .line 20
    invoke-virtual {p1, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    const-string v4, "KEY_GENERATION"

    .line 26
    invoke-virtual {p1, v4, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 29
    move-result v4

    .line 30
    new-instance v5, Landroidx/work/impl/model/p;

    .line 32
    invoke-direct {v5, v3, v4}, Landroidx/work/impl/model/p;-><init>(Ljava/lang/String;I)V

    .line 35
    const-string v3, "KEY_NOTIFICATION"

    .line 37
    invoke-virtual {p1, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroid/app/Notification;

    .line 43
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    if-eqz p1, :cond_3

    .line 52
    new-instance v3, Landroidx/work/q;

    .line 54
    invoke-direct {v3, v0, p1, v2}, Landroidx/work/q;-><init>(ILandroid/app/Notification;I)V

    .line 57
    iget-object v2, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 59
    invoke-interface {v2, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    iget-object v2, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 64
    iget-object v4, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 66
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Landroidx/work/q;

    .line 72
    if-nez v2, :cond_0

    .line 74
    iput-object v5, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 76
    goto :goto_1

    .line 77
    :cond_0
    iget-object v3, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 79
    invoke-interface {v3, v0, p1}, Landroidx/work/impl/foreground/b$b;->a(ILandroid/app/Notification;)V

    .line 82
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 84
    const/16 v0, 0x1d

    .line 86
    if-lt p1, v0, :cond_2

    .line 88
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 90
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 93
    move-result-object p1

    .line 94
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 97
    move-result-object p1

    .line 98
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_1

    .line 104
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/util/Map$Entry;

    .line 110
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Landroidx/work/q;

    .line 116
    invoke-virtual {v0}, Landroidx/work/q;->a()I

    .line 119
    move-result v0

    .line 120
    or-int/2addr v1, v0

    .line 121
    goto :goto_0

    .line 122
    :cond_1
    new-instance v3, Landroidx/work/q;

    .line 124
    invoke-virtual {v2}, Landroidx/work/q;->c()I

    .line 127
    move-result p1

    .line 128
    invoke-virtual {v2}, Landroidx/work/q;->b()Landroid/app/Notification;

    .line 131
    move-result-object v0

    .line 132
    invoke-direct {v3, p1, v0, v1}, Landroidx/work/q;-><init>(ILandroid/app/Notification;I)V

    .line 135
    goto :goto_1

    .line 136
    :cond_2
    move-object v3, v2

    .line 137
    :goto_1
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 139
    invoke-virtual {v3}, Landroidx/work/q;->c()I

    .line 142
    move-result v0

    .line 143
    invoke-virtual {v3}, Landroidx/work/q;->a()I

    .line 146
    move-result v1

    .line 147
    invoke-virtual {v3}, Landroidx/work/q;->b()Landroid/app/Notification;

    .line 150
    move-result-object v2

    .line 151
    invoke-interface {p1, v0, v1, v2}, Landroidx/work/impl/foreground/b$b;->c(IILandroid/app/Notification;)V

    .line 154
    return-void

    .line 155
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 157
    const-string v0, "Notification passed in the intent was null."

    .line 159
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 162
    throw p1

    .line 163
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 165
    const-string v0, "handleNotify was called on the destroyed dispatcher"

    .line 167
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 170
    throw p1
.end method

.method private k(Landroid/content/Intent;)V
    .locals 2
    .param p1    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "intent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    const-string v0, "KEY_WORKSPEC_ID"

    .line 13
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->c:Landroidx/work/impl/utils/taskexecutor/b;

    .line 19
    new-instance v1, Landroidx/work/impl/foreground/b$a;

    .line 21
    invoke-direct {v1, p0, p1}, Landroidx/work/impl/foreground/b$a;-><init>(Landroidx/work/impl/foreground/b;Ljava/lang/String;)V

    .line 24
    invoke-interface {v0, v1}, Landroidx/work/impl/utils/taskexecutor/b;->b(Ljava/lang/Runnable;)V

    .line 27
    return-void
.end method


# virtual methods
.method public d(Landroidx/work/impl/model/p;Z)V
    .locals 5
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "id",
            "needsReschedule"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/work/impl/foreground/b;->d:Ljava/lang/Object;

    .line 3
    monitor-enter p2

    .line 4
    :try_start_0
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->g:Ljava/util/Map;

    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroidx/work/impl/model/x;

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->h:Ljava/util/Map;

    .line 17
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lkotlinx/coroutines/m2;

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto/16 :goto_3

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 30
    invoke-interface {v0, v1}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 33
    :cond_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iget-object p2, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 36
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Landroidx/work/q;

    .line 42
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 44
    invoke-virtual {p1, v0}, Landroidx/work/impl/model/p;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 50
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 52
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 55
    move-result v0

    .line 56
    if-lez v0, :cond_3

    .line 58
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 60
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Ljava/util/Map$Entry;

    .line 74
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 80
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Ljava/util/Map$Entry;

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroidx/work/impl/model/p;

    .line 93
    iput-object v0, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 95
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 97
    if-eqz v0, :cond_4

    .line 99
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Landroidx/work/q;

    .line 105
    iget-object v1, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 107
    invoke-virtual {v0}, Landroidx/work/q;->c()I

    .line 110
    move-result v2

    .line 111
    invoke-virtual {v0}, Landroidx/work/q;->a()I

    .line 114
    move-result v3

    .line 115
    invoke-virtual {v0}, Landroidx/work/q;->b()Landroid/app/Notification;

    .line 118
    move-result-object v4

    .line 119
    invoke-interface {v1, v2, v3, v4}, Landroidx/work/impl/foreground/b$b;->c(IILandroid/app/Notification;)V

    .line 122
    iget-object v1, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 124
    invoke-virtual {v0}, Landroidx/work/q;->c()I

    .line 127
    move-result v0

    .line 128
    invoke-interface {v1, v0}, Landroidx/work/impl/foreground/b$b;->d(I)V

    .line 131
    goto :goto_2

    .line 132
    :cond_3
    iput-object v1, p0, Landroidx/work/impl/foreground/b;->e:Landroidx/work/impl/model/p;

    .line 134
    :cond_4
    :goto_2
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 136
    if-eqz p2, :cond_5

    .line 138
    if-eqz v0, :cond_5

    .line 140
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {p1}, Landroidx/work/impl/model/p;->toString()Ljava/lang/String;

    .line 147
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-virtual {p2}, Landroidx/work/q;->c()I

    .line 153
    move-result p1

    .line 154
    invoke-interface {v0, p1}, Landroidx/work/impl/foreground/b$b;->d(I)V

    .line 157
    :cond_5
    return-void

    .line 158
    :goto_3
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 159
    throw p1
.end method

.method public e(Landroidx/work/impl/model/x;Landroidx/work/impl/constraints/b;)V
    .locals 1
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/constraints/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workSpec",
            "state"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/work/impl/constraints/b$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p1, Landroidx/work/impl/model/x;->a:Ljava/lang/String;

    .line 7
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 16
    invoke-static {p1}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 19
    move-result-object p1

    .line 20
    check-cast p2, Landroidx/work/impl/constraints/b$b;

    .line 22
    invoke-virtual {p2}, Landroidx/work/impl/constraints/b$b;->d()I

    .line 25
    move-result p2

    .line 26
    invoke-virtual {v0, p1, p2}, Landroidx/work/impl/c1;->c0(Landroidx/work/impl/model/p;I)V

    .line 29
    :cond_0
    return-void
.end method

.method l(Landroid/content/Intent;)V
    .locals 0
    .param p1    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "intent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-interface {p1}, Landroidx/work/impl/foreground/b$b;->stop()V

    .line 15
    :cond_0
    return-void
.end method

.method m()V
    .locals 4
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 4
    iget-object v1, p0, Landroidx/work/impl/foreground/b;->d:Ljava/lang/Object;

    .line 6
    monitor-enter v1

    .line 7
    :try_start_0
    iget-object v2, p0, Landroidx/work/impl/foreground/b;->h:Ljava/util/Map;

    .line 9
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v2

    .line 17
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 23
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lkotlinx/coroutines/m2;

    .line 29
    invoke-interface {v3, v0}, Lkotlinx/coroutines/m2;->d(Ljava/util/concurrent/CancellationException;)V

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 38
    invoke-virtual {v0}, Landroidx/work/impl/c1;->Q()Landroidx/work/impl/t;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p0}, Landroidx/work/impl/t;->n(Landroidx/work/impl/f;)V

    .line 45
    return-void

    .line 46
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw v0
.end method

.method n(Landroid/content/Intent;)V
    .locals 2
    .param p1    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "intent"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ACTION_START_FOREGROUND"

    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-direct {p0, p1}, Landroidx/work/impl/foreground/b;->k(Landroid/content/Intent;)V

    .line 16
    invoke-direct {p0, p1}, Landroidx/work/impl/foreground/b;->j(Landroid/content/Intent;)V

    .line 19
    return-void

    .line 20
    :cond_0
    const-string v1, "ACTION_NOTIFY"

    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    invoke-direct {p0, p1}, Landroidx/work/impl/foreground/b;->j(Landroid/content/Intent;)V

    .line 31
    return-void

    .line 32
    :cond_1
    const-string v1, "ACTION_CANCEL_WORK"

    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 40
    invoke-direct {p0, p1}, Landroidx/work/impl/foreground/b;->i(Landroid/content/Intent;)V

    .line 43
    return-void

    .line 44
    :cond_2
    const-string v1, "ACTION_STOP_FOREGROUND"

    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 52
    invoke-virtual {p0, p1}, Landroidx/work/impl/foreground/b;->l(Landroid/content/Intent;)V

    .line 55
    :cond_3
    return-void
.end method

.method o(II)V
    .locals 3
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "startId",
            "fgsType"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->f:Ljava/util/Map;

    .line 10
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object p1

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/util/Map$Entry;

    .line 30
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/work/q;

    .line 36
    invoke-virtual {v1}, Landroidx/work/q;->a()I

    .line 39
    move-result v1

    .line 40
    if-ne v1, p2, :cond_0

    .line 42
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroidx/work/impl/model/p;

    .line 48
    iget-object v1, p0, Landroidx/work/impl/foreground/b;->b:Landroidx/work/impl/c1;

    .line 50
    const/16 v2, -0x80

    .line 52
    invoke-virtual {v1, v0, v2}, Landroidx/work/impl/c1;->c0(Landroidx/work/impl/model/p;I)V

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object p1, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 58
    if-eqz p1, :cond_2

    .line 60
    invoke-interface {p1}, Landroidx/work/impl/foreground/b$b;->stop()V

    .line 63
    :cond_2
    return-void
.end method

.method p(Landroidx/work/impl/foreground/b$b;)V
    .locals 1
    .param p1    # Landroidx/work/impl/foreground/b$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "callback"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    return-void

    .line 13
    :cond_0
    iput-object p1, p0, Landroidx/work/impl/foreground/b;->j:Landroidx/work/impl/foreground/b$b;

    .line 15
    return-void
.end method
