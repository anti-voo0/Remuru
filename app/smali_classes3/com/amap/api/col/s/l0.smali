.class public final Lcom/amap/api/col/s/l0;
.super Ljava/lang/Object;
.source "AuthConfigManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/amap/api/col/s/l0$b;,
        Lcom/amap/api/col/s/l0$e;,
        Lcom/amap/api/col/s/l0$g;,
        Lcom/amap/api/col/s/l0$f;,
        Lcom/amap/api/col/s/l0$d;,
        Lcom/amap/api/col/s/l0$c;
    }
.end annotation


# static fields
.field private static A:Ljava/util/concurrent/ConcurrentHashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static B:Ljava/util/ArrayList; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/col/s/y1$a;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile C:Z = false

.field private static D:Ljava/util/Queue; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lcom/amap/api/col/s/y1$c;",
            ">;"
        }
    .end annotation
.end field

.field public static a:I = -0x1

.field public static b:Ljava/lang/String; = null

.field private static c:Ljava/lang/String; = null

.field private static d:Ljava/lang/String; = null

.field private static e:Ljava/lang/String; = null

.field private static f:Ljava/lang/String; = null

.field public static g:Landroid/content/Context; = null

.field private static volatile h:Z = true

.field private static i:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Lcom/amap/api/col/s/l0$f;",
            ">;"
        }
    .end annotation
.end field

.field private static j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static k:Ljava/lang/String;

.field private static l:J

.field public static volatile m:Z

.field private static volatile n:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile o:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private static volatile p:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/amap/api/col/s/l0$e;",
            ">;"
        }
    .end annotation
.end field

.field private static q:Z

.field public static r:I

.field public static s:Z

.field public static t:Z

.field private static u:I

.field public static v:Z

.field public static w:Z

.field private static x:I

.field public static y:Z

.field private static z:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, ""

    sput-object v0, Lcom/amap/api/col/s/l0;->b:Ljava/lang/String;

    const-string v0, "6"

    sput-object v0, Lcom/amap/api/col/s/l0;->c:Ljava/lang/String;

    const-string v0, "4"

    sput-object v0, Lcom/amap/api/col/s/l0;->d:Ljava/lang/String;

    const-string v0, "9"

    sput-object v0, Lcom/amap/api/col/s/l0;->e:Ljava/lang/String;

    const-string v0, "8"

    sput-object v0, Lcom/amap/api/col/s/l0;->f:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/Vector;

    .line 3
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 6
    sput-object v0, Lcom/amap/api/col/s/l0;->i:Ljava/util/Vector;

    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 13
    sput-object v0, Lcom/amap/api/col/s/l0;->j:Ljava/util/Map;

    .line 15
    const/4 v0, 0x0

    .line 16
    sput-object v0, Lcom/amap/api/col/s/l0;->k:Ljava/lang/String;

    .line 18
    const-wide/16 v0, 0x0

    .line 20
    sput-wide v0, Lcom/amap/api/col/s/l0;->l:J

    .line 22
    const/4 v0, 0x0

    .line 23
    sput-boolean v0, Lcom/amap/api/col/s/l0;->m:Z

    .line 25
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 27
    const/16 v2, 0x8

    .line 29
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 32
    sput-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 34
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 36
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 39
    sput-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 43
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 46
    sput-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 48
    sput-boolean v0, Lcom/amap/api/col/s/l0;->q:Z

    .line 50
    const/16 v1, 0x1388

    .line 52
    sput v1, Lcom/amap/api/col/s/l0;->r:I

    .line 54
    const/4 v1, 0x1

    .line 55
    sput-boolean v1, Lcom/amap/api/col/s/l0;->s:Z

    .line 57
    sput-boolean v0, Lcom/amap/api/col/s/l0;->t:Z

    .line 59
    const/4 v2, 0x3

    .line 60
    sput v2, Lcom/amap/api/col/s/l0;->u:I

    .line 62
    sput-boolean v1, Lcom/amap/api/col/s/l0;->v:Z

    .line 64
    sput-boolean v0, Lcom/amap/api/col/s/l0;->w:Z

    .line 66
    sput v2, Lcom/amap/api/col/s/l0;->x:I

    .line 68
    sput-boolean v0, Lcom/amap/api/col/s/l0;->y:Z

    .line 70
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 72
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 75
    sput-object v0, Lcom/amap/api/col/s/l0;->z:Ljava/util/concurrent/ConcurrentHashMap;

    .line 77
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 79
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 82
    sput-object v0, Lcom/amap/api/col/s/l0;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 84
    new-instance v0, Ljava/util/ArrayList;

    .line 86
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 89
    sput-object v0, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 91
    new-instance v0, Ljava/util/LinkedList;

    .line 93
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 96
    sput-object v0, Lcom/amap/api/col/s/l0;->D:Ljava/util/Queue;

    .line 98
    return-void
.end method

.method public static declared-synchronized A(Ljava/lang/String;Z)V
    .locals 2

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-static {p0, p1, v1, v1, v1}, Lcom/amap/api/col/s/l0;->l(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p0

    .line 11
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw p0
.end method

.method public static B()Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {v0}, Lcom/amap/api/col/s/o0;->T(Landroid/content/Context;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    return v1

    .line 18
    :cond_1
    sget-object v2, Lcom/amap/api/col/s/l0;->j:Ljava/util/Map;

    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Integer;

    .line 30
    if-nez v0, :cond_2

    .line 32
    return v1

    .line 33
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v0

    .line 37
    const/4 v2, 0x2

    .line 38
    if-lt v0, v2, :cond_3

    .line 40
    const/4 v0, 0x1

    .line 41
    return v0

    .line 42
    :cond_3
    return v1
.end method

.method public static declared-synchronized C(Ljava/lang/String;)J
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    if-nez v1, :cond_0

    .line 8
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    const/16 v2, 0x8

    .line 12
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 15
    sput-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    sget-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    sget-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/Long;

    .line 36
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 39
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    monitor-exit v0

    .line 41
    return-wide v1

    .line 42
    :goto_1
    :try_start_1
    const-string v1, "at"

    .line 44
    const-string v2, "glcut"

    .line 46
    invoke-static {p0, v1, v2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    :cond_1
    monitor-exit v0

    .line 50
    const-wide/16 v0, 0x0

    .line 52
    return-wide v0

    .line 53
    :catchall_1
    move-exception p0

    .line 54
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 55
    throw p0
.end method

.method public static D()V
    .locals 6

    .prologue
    .line 1
    :try_start_0
    const-string v0, "IPV6_CONFIG_NAME"

    .line 3
    const-string v1, "open_common"

    .line 5
    sget-object v2, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 7
    invoke-static {v2, v0, v1}, Lcom/amap/api/col/s/l0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;

    .line 10
    move-result-object v2

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    move-result-wide v3

    .line 15
    const-string v5, "yyyyMMdd"

    .line 17
    invoke-static {v3, v4, v5}, Lcom/amap/api/col/s/u0;->c(JLjava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v3

    .line 21
    invoke-static {v2}, Lcom/amap/api/col/s/l0$f;->b(Lcom/amap/api/col/s/l0$f;)Ljava/lang/String;

    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_0

    .line 31
    invoke-virtual {v2, v3}, Lcom/amap/api/col/s/l0$f;->c(Ljava/lang/String;)V

    .line 34
    invoke-static {v2}, Lcom/amap/api/col/s/l0$f;->f(Lcom/amap/api/col/s/l0$f;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 37
    move-result-object v3

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 42
    :cond_0
    invoke-static {v2}, Lcom/amap/api/col/s/l0$f;->f(Lcom/amap/api/col/s/l0$f;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 49
    sget-object v3, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 51
    invoke-static {v3, v0, v1, v2}, Lcom/amap/api/col/s/l0;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/amap/api/col/s/l0$f;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    :catchall_0
    return-void
.end method

.method private static E(Landroid/content/Context;)V
    .locals 4

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "a13"

    .line 6
    const-string v1, "open_common"

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-static {p0, v1, v0, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 12
    move-result v0

    .line 13
    sput-boolean v0, Lcom/amap/api/col/s/l0;->s:Z

    .line 15
    const-string v0, "a6"

    .line 17
    invoke-static {p0, v1, v0, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 20
    move-result v0

    .line 21
    sput-boolean v0, Lcom/amap/api/col/s/l0;->v:Z

    .line 23
    const-string v0, "a7"

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-static {p0, v1, v0, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 29
    move-result v0

    .line 30
    sput-boolean v0, Lcom/amap/api/col/s/l0;->t:Z

    .line 32
    const-string v0, "a8"

    .line 34
    const/16 v3, 0x1388

    .line 36
    invoke-static {p0, v1, v0, v3}, Lcom/amap/api/col/s/k1;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I

    .line 39
    move-result v0

    .line 40
    sput v0, Lcom/amap/api/col/s/l0;->r:I

    .line 42
    const-string v0, "a9"

    .line 44
    const/4 v3, 0x3

    .line 45
    invoke-static {p0, v1, v0, v3}, Lcom/amap/api/col/s/k1;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I

    .line 48
    move-result v0

    .line 49
    sput v0, Lcom/amap/api/col/s/l0;->u:I

    .line 51
    const-string v0, "a10"

    .line 53
    invoke-static {p0, v1, v0, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 56
    move-result v0

    .line 57
    sput-boolean v0, Lcom/amap/api/col/s/l0;->w:Z

    .line 59
    const-string v0, "a11"

    .line 61
    invoke-static {p0, v1, v0, v3}, Lcom/amap/api/col/s/k1;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I

    .line 64
    move-result v0

    .line 65
    sput v0, Lcom/amap/api/col/s/l0;->x:I

    .line 67
    const-string v0, "a12"

    .line 69
    invoke-static {p0, v1, v0, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 72
    move-result p0

    .line 73
    sput-boolean p0, Lcom/amap/api/col/s/l0;->y:Z

    .line 75
    return-void
.end method

.method public static F(Lcom/amap/api/col/s/y1$c;)V
    .locals 2

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    sget-boolean v0, Lcom/amap/api/col/s/l0;->y:Z

    .line 6
    if-nez v0, :cond_1

    .line 8
    :goto_0
    return-void

    .line 9
    :cond_1
    sget-object v0, Lcom/amap/api/col/s/l0;->D:Ljava/util/Queue;

    .line 11
    monitor-enter v0

    .line 12
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->D:Ljava/util/Queue;

    .line 14
    invoke-interface {v1, p0}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 17
    monitor-exit v0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
.end method

.method public static G()V
    .locals 4

    .prologue
    .line 1
    const-string v0, "open_common"

    .line 3
    sget-boolean v1, Lcom/amap/api/col/s/l0;->m:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 10
    if-nez v1, :cond_1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 v2, 0x1

    .line 14
    sput-boolean v2, Lcom/amap/api/col/s/l0;->m:Z

    .line 16
    sget-object v2, Lcom/amap/api/col/s/q0$a;->a:Lcom/amap/api/col/s/q0;

    .line 18
    invoke-virtual {v2, v1}, Lcom/amap/api/col/s/q0;->c(Landroid/content/Context;)V

    .line 21
    invoke-static {v1}, Lcom/amap/api/col/s/l0;->w(Landroid/content/Context;)V

    .line 24
    invoke-static {v1}, Lcom/amap/api/col/s/l0;->E(Landroid/content/Context;)V

    .line 27
    const-string v2, "ucf"

    .line 29
    sget-boolean v3, Lcom/amap/api/col/s/l0$g;->a:Z

    .line 31
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 34
    move-result v2

    .line 35
    sput-boolean v2, Lcom/amap/api/col/s/l0$g;->a:Z

    .line 37
    const-string v2, "fsv2"

    .line 39
    sget-boolean v3, Lcom/amap/api/col/s/l0$g;->b:Z

    .line 41
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 44
    move-result v2

    .line 45
    sput-boolean v2, Lcom/amap/api/col/s/l0$g;->b:Z

    .line 47
    const-string v2, "usc"

    .line 49
    sget-boolean v3, Lcom/amap/api/col/s/l0$g;->c:Z

    .line 51
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 54
    move-result v2

    .line 55
    sput-boolean v2, Lcom/amap/api/col/s/l0$g;->c:Z

    .line 57
    const-string v2, "umv"

    .line 59
    sget v3, Lcom/amap/api/col/s/l0$g;->d:I

    .line 61
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/k1;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I

    .line 64
    move-result v2

    .line 65
    sput v2, Lcom/amap/api/col/s/l0$g;->d:I

    .line 67
    const-string v2, "ust"

    .line 69
    sget-boolean v3, Lcom/amap/api/col/s/l0$g;->e:Z

    .line 71
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 74
    move-result v2

    .line 75
    sput-boolean v2, Lcom/amap/api/col/s/l0$g;->e:Z

    .line 77
    const-string v2, "ustv"

    .line 79
    sget v3, Lcom/amap/api/col/s/l0$g;->f:I

    .line 81
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/k1;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I

    .line 84
    move-result v0

    .line 85
    sput v0, Lcom/amap/api/col/s/l0$g;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    :catchall_0
    :goto_0
    return-void
.end method

.method private static H(Landroid/content/Context;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "open_common"

    .line 3
    :try_start_0
    sget-boolean v1, Lcom/amap/api/col/s/l0;->q:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v1, "a4"

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {p0, v0, v1, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 14
    move-result v1

    .line 15
    sput-boolean v1, Lcom/amap/api/col/s/e1;->e:Z

    .line 17
    const-string v1, "a5"

    .line 19
    invoke-static {p0, v0, v1, v2}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 22
    move-result p0

    .line 23
    sput-boolean p0, Lcom/amap/api/col/s/e1;->f:Z

    .line 25
    sput-boolean v2, Lcom/amap/api/col/s/l0;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    :catchall_0
    :goto_0
    return-void
.end method

.method public static I(Ljava/lang/String;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    sget-boolean v1, Lcom/amap/api/col/s/l0;->s:Z

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 14
    return v2

    .line 15
    :cond_1
    sget-object v1, Lcom/amap/api/col/s/l0;->z:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_4

    .line 23
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 25
    if-nez v1, :cond_2

    .line 27
    return v0

    .line 28
    :cond_2
    const-string v3, "a14"

    .line 30
    invoke-static {p0, v3}, Lcom/amap/api/col/s/l0;->v(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    const-string v3, "open_common"

    .line 36
    invoke-static {v1, p0, v3}, Lcom/amap/api/col/s/l0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;

    .line 39
    move-result-object p0

    .line 40
    if-nez p0, :cond_3

    .line 42
    return v0

    .line 43
    :cond_3
    invoke-virtual {p0}, Lcom/amap/api/col/s/l0$f;->a()I

    .line 46
    move-result p0

    .line 47
    sget v1, Lcom/amap/api/col/s/l0;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    if-ge p0, v1, :cond_4

    .line 51
    return v0

    .line 52
    :cond_4
    return v2

    .line 53
    :catchall_0
    return v0
.end method

.method public static J()Lcom/amap/api/col/s/y1$a;
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Lcom/amap/api/col/s/l0;->C:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    sget-object v0, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-boolean v2, Lcom/amap/api/col/s/l0;->C:Z

    .line 12
    if-eqz v2, :cond_1

    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    sget-object v2, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 20
    invoke-static {v2}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 23
    sget-object v2, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 28
    move-result v2

    .line 29
    if-lez v2, :cond_2

    .line 31
    sget-object v1, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/amap/api/col/s/y1$a;

    .line 40
    invoke-virtual {v1}, Lcom/amap/api/col/s/y1$a;->a()Lcom/amap/api/col/s/y1$a;

    .line 43
    move-result-object v1

    .line 44
    const/4 v2, 0x1

    .line 45
    sput-boolean v2, Lcom/amap/api/col/s/l0;->C:Z

    .line 47
    monitor-exit v0

    .line 48
    return-object v1

    .line 49
    :cond_2
    monitor-exit v0

    .line 50
    return-object v1

    .line 51
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw v1
.end method

.method public static K(Ljava/lang/String;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    sget-boolean v1, Lcom/amap/api/col/s/l0;->w:Z

    .line 11
    if-nez v1, :cond_1

    .line 13
    return v0

    .line 14
    :cond_1
    sget-object v1, Lcom/amap/api/col/s/l0;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_4

    .line 22
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 24
    const/4 v2, 0x1

    .line 25
    if-nez v1, :cond_2

    .line 27
    return v2

    .line 28
    :cond_2
    const-string v3, "a15"

    .line 30
    invoke-static {p0, v3}, Lcom/amap/api/col/s/l0;->v(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    const-string v3, "open_common"

    .line 36
    invoke-static {v1, p0, v3}, Lcom/amap/api/col/s/l0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;

    .line 39
    move-result-object p0

    .line 40
    if-nez p0, :cond_3

    .line 42
    return v2

    .line 43
    :cond_3
    invoke-virtual {p0}, Lcom/amap/api/col/s/l0$f;->a()I

    .line 46
    move-result p0

    .line 47
    sget v1, Lcom/amap/api/col/s/l0;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    if-ge p0, v1, :cond_4

    .line 51
    return v2

    .line 52
    :catchall_0
    :cond_4
    return v0
.end method

.method public static L()Lcom/amap/api/col/s/y1$c;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/l0;->D:Ljava/util/Queue;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->D:Ljava/util/Queue;

    .line 6
    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/amap/api/col/s/y1$c;

    .line 12
    if-eqz v1, :cond_0

    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    monitor-exit v0

    .line 20
    return-object v1

    .line 21
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1
.end method

.method static synthetic M()Ljava/util/concurrent/ConcurrentHashMap;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    return-object v0
.end method

.method public static a(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/amap/api/col/s/t0;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/amap/api/col/s/l0$c;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Lcom/amap/api/col/s/l0;->u(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static declared-synchronized b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;
    .locals 6

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v1, :cond_1

    .line 12
    move v1, v3

    .line 13
    :goto_0
    sget-object v4, Lcom/amap/api/col/s/l0;->i:Ljava/util/Vector;

    .line 15
    invoke-virtual {v4}, Ljava/util/Vector;->size()I

    .line 18
    move-result v4

    .line 19
    if-ge v1, v4, :cond_1

    .line 21
    sget-object v4, Lcom/amap/api/col/s/l0;->i:Ljava/util/Vector;

    .line 23
    invoke-virtual {v4, v1}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Lcom/amap/api/col/s/l0$f;

    .line 29
    if-eqz v4, :cond_0

    .line 31
    invoke-static {v4}, Lcom/amap/api/col/s/l0$f;->g(Lcom/amap/api/col/s/l0$f;)Ljava/lang/String;

    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    if-eqz v5, :cond_0

    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object v4, v2

    .line 48
    :goto_1
    if-eqz v4, :cond_2

    .line 50
    monitor-exit v0

    .line 51
    return-object v4

    .line 52
    :cond_2
    if-nez p0, :cond_3

    .line 54
    monitor-exit v0

    .line 55
    return-object v2

    .line 56
    :cond_3
    :try_start_1
    const-string v1, ""

    .line 58
    invoke-static {p0, p2, p1, v1}, Lcom/amap/api/col/s/k1;->o(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object p0

    .line 62
    invoke-static {p0}, Lcom/amap/api/col/s/l0$f;->d(Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;

    .line 65
    move-result-object p0

    .line 66
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 69
    move-result-wide v1

    .line 70
    const-string p2, "yyyyMMdd"

    .line 72
    invoke-static {v1, v2, p2}, Lcom/amap/api/col/s/u0;->c(JLjava/lang/String;)Ljava/lang/String;

    .line 75
    move-result-object p2

    .line 76
    if-nez p0, :cond_4

    .line 78
    new-instance p0, Lcom/amap/api/col/s/l0$f;

    .line 80
    invoke-direct {p0, p1, p2, v3}, Lcom/amap/api/col/s/l0$f;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 83
    :cond_4
    invoke-static {p0}, Lcom/amap/api/col/s/l0$f;->b(Lcom/amap/api/col/s/l0$f;)Ljava/lang/String;

    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_5

    .line 93
    invoke-virtual {p0, p2}, Lcom/amap/api/col/s/l0$f;->c(Ljava/lang/String;)V

    .line 96
    invoke-static {p0}, Lcom/amap/api/col/s/l0$f;->f(Lcom/amap/api/col/s/l0$f;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 103
    :cond_5
    sget-object p1, Lcom/amap/api/col/s/l0;->i:Ljava/util/Vector;

    .line 105
    invoke-virtual {p1, p0}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    monitor-exit v0

    .line 109
    return-object p0

    .line 110
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    throw p0
.end method

.method public static c(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    move-result-object p0

    .line 7
    sput-object p0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 9
    :cond_0
    return-void
.end method

.method private static d(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "amap_sdk_auth_fail"

    .line 3
    const-string v1, "1"

    .line 5
    const-string v2, "amap_sdk_auth_fail_type"

    .line 7
    invoke-static {v0, v1, v2, p2}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p1}, Lcom/amap/api/col/s/t0;->d()Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "amap_sdk_name"

    .line 17
    invoke-virtual {p2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    const-string v0, "amap_sdk_version"

    .line 22
    invoke-virtual {p1}, Lcom/amap/api/col/s/t0;->f()Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p2, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    new-instance p1, Lorg/json/JSONObject;

    .line 31
    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 34
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_0
    new-instance p2, Lcom/amap/api/col/s/i2;

    .line 47
    const-string v0, "core"

    .line 49
    const-string v1, "2.0"

    .line 51
    const-string v2, "O001"

    .line 53
    invoke-direct {p2, p0, v0, v1, v2}, Lcom/amap/api/col/s/i2;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    invoke-virtual {p2, p1}, Lcom/amap/api/col/s/i2;->a(Ljava/lang/String;)V

    .line 59
    invoke-static {p2, p0}, Lcom/amap/api/col/s/j2;->d(Lcom/amap/api/col/s/i2;Landroid/content/Context;)V
    :try_end_0
    .catch Lcom/amap/api/col/s/bh; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    :catch_0
    :goto_0
    return-void
.end method

.method public static declared-synchronized e(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Lcom/amap/api/col/s/l0$b;)V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    if-eqz p0, :cond_7

    .line 6
    if-nez p1, :cond_0

    .line 8
    goto/16 :goto_2

    .line 10
    :cond_0
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 12
    if-nez v1, :cond_1

    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    move-result-object p0

    .line 18
    sput-object p0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/amap/api/col/s/t0;->d()Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    if-eqz v1, :cond_2

    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :cond_2
    :try_start_1
    invoke-static {p1}, Lcom/amap/api/col/s/l0;->i(Lcom/amap/api/col/s/t0;)V

    .line 38
    sget-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 40
    const/16 v2, 0x8

    .line 42
    if-nez v1, :cond_3

    .line 44
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 46
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 49
    sput-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 51
    :cond_3
    sget-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 53
    if-nez v1, :cond_4

    .line 55
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 57
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 60
    sput-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 62
    :cond_4
    sget-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 64
    if-nez v1, :cond_5

    .line 66
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 68
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 71
    sput-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 73
    :cond_5
    sget-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 75
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_6

    .line 81
    new-instance v1, Lcom/amap/api/col/s/l0$e;

    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-direct {v1, v2}, Lcom/amap/api/col/s/l0$e;-><init>(B)V

    .line 87
    iput-object p1, v1, Lcom/amap/api/col/s/l0$e;->a:Lcom/amap/api/col/s/t0;

    .line 89
    iput-object p2, v1, Lcom/amap/api/col/s/l0$e;->b:Ljava/lang/String;

    .line 91
    iput-object p3, v1, Lcom/amap/api/col/s/l0$e;->c:Lcom/amap/api/col/s/l0$b;

    .line 93
    sget-object p1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 95
    invoke-virtual {p1, p0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    sget-object p1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 100
    const-string p2, "open_common"

    .line 102
    invoke-static {p1, p2, p0}, Lcom/amap/api/col/s/k1;->n(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)J

    .line 105
    move-result-wide p1

    .line 106
    sget-object p3, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 108
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p3, p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    sget-object p0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 117
    invoke-static {p0}, Lcom/amap/api/col/s/l0;->H(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    :cond_6
    monitor-exit v0

    .line 121
    return-void

    .line 122
    :goto_1
    :try_start_2
    const-string p1, "at"

    .line 124
    const-string p2, "rglc"

    .line 126
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 129
    monitor-exit v0

    .line 130
    return-void

    .line 131
    :catchall_1
    move-exception p0

    .line 132
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 133
    throw p0

    .line 134
    :cond_7
    :goto_2
    monitor-exit v0

    .line 135
    return-void
.end method

.method private static f(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Lcom/amap/api/col/s/l0$c;Lorg/json/JSONObject;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    .line 1
    const-string v4, "ustv"

    const-string v5, "ust"

    const-string v6, "umv"

    const-string v7, "usc"

    const-string v8, "fsv2"

    const-string v9, "ucf"

    const-string v10, "off"

    new-instance v11, Lcom/amap/api/col/s/l0$c$a;

    .line 2
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    const/4 v12, 0x0

    .line 3
    iput-boolean v12, v11, Lcom/amap/api/col/s/l0$c$a;->a:Z

    .line 4
    iput-boolean v12, v11, Lcom/amap/api/col/s/l0$c$a;->b:Z

    .line 5
    iput-object v11, v2, Lcom/amap/api/col/s/l0$c;->g:Lcom/amap/api/col/s/l0$c$a;

    .line 6
    :try_start_0
    const-string v0, ";"

    move-object/from16 v13, p2

    invoke-virtual {v13, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    array-length v13, v0

    if-lez v13, :cond_1

    .line 8
    array-length v13, v0

    move v14, v12

    :goto_0
    if-ge v14, v13, :cond_1

    aget-object v15, v0, v14

    .line 9
    invoke-virtual {v3, v15}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_0

    .line 10
    iget-object v12, v2, Lcom/amap/api/col/s/l0$c;->f:Lorg/json/JSONObject;

    move-object/from16 p2, v0

    invoke-virtual {v3, v15}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v12, v15, v0}, Lorg/json/JSONObject;->putOpt(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    move-object/from16 p2, v0

    :goto_1
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p2

    const/4 v12, 0x0

    goto :goto_0

    .line 11
    :goto_2
    const-string v12, "at"

    const-string v13, "co"

    invoke-static {v0, v12, v13}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    :cond_1
    const-string v0, "16H"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v12

    const-string v13, "able"

    const-string v14, "AuthConfigManager"

    if-eqz v12, :cond_2

    .line 13
    :try_start_1
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 14
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v12, 0x0

    invoke-static {v0, v12}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v0

    invoke-static {v2, v0}, Lcom/amap/api/col/s/l0$c;->a(Lcom/amap/api/col/s/l0$c;Z)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    .line 15
    const-string v12, "load 16H"

    invoke-static {v0, v14, v12}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    :cond_2
    :goto_3
    const-string v0, "11K"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_3

    .line 17
    :try_start_2
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 18
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/4 v15, 0x0

    .line 19
    invoke-static {v12, v15}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v12

    iput-boolean v12, v11, Lcom/amap/api/col/s/l0$c$a;->a:Z

    .line 20
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_3

    .line 21
    invoke-virtual {v0, v10}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, v11, Lcom/amap/api/col/s/l0$c$a;->c:Lorg/json/JSONObject;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    .line 22
    const-string v10, "load 11K"

    invoke-static {v0, v14, v10}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    :cond_3
    :goto_4
    const-string v0, "145"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_4

    .line 24
    :try_start_3
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, v2, Lcom/amap/api/col/s/l0$c;->a:Lorg/json/JSONObject;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_5

    :catchall_3
    move-exception v0

    .line 25
    const-string v10, "load 145"

    invoke-static {v0, v14, v10}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    :cond_4
    :goto_5
    const-string v0, "14D"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_5

    .line 27
    :try_start_4
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, v2, Lcom/amap/api/col/s/l0$c;->b:Lorg/json/JSONObject;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception v0

    .line 28
    const-string v10, "load 14D"

    invoke-static {v0, v14, v10}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    :cond_5
    :goto_6
    const-string v0, "151"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_7

    .line 30
    :try_start_5
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 31
    new-instance v10, Lcom/amap/api/col/s/l0$c$b;

    .line 32
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    if-eqz v0, :cond_6

    .line 33
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v12, 0x0

    invoke-static {v0, v12}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v0

    .line 34
    iput-boolean v0, v10, Lcom/amap/api/col/s/l0$c$b;->a:Z

    goto :goto_7

    :catchall_5
    move-exception v0

    goto :goto_8

    .line 35
    :cond_6
    :goto_7
    iput-object v10, v2, Lcom/amap/api/col/s/l0$c;->h:Lcom/amap/api/col/s/l0$c$b;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto :goto_9

    .line 36
    :goto_8
    const-string v2, "load 151"

    invoke-static {v0, v14, v2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    :cond_7
    :goto_9
    const-string v0, "17S"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v2

    const-string v10, "open_common"

    if-eqz v2, :cond_a

    .line 38
    :try_start_6
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_8

    .line 39
    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v12, 0x0

    invoke-static {v2, v12}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v2

    .line 40
    sget-boolean v11, Lcom/amap/api/col/s/l0;->h:Z

    if-eq v2, v11, :cond_8

    .line 41
    sput-boolean v2, Lcom/amap/api/col/s/l0;->h:Z

    if-eqz v1, :cond_8

    .line 42
    invoke-static {v1, v10}, Lcom/amap/api/col/s/k1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v11

    .line 43
    const-string v12, "a2"

    invoke-static {v11, v12, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 44
    invoke-static {v11}, Lcom/amap/api/col/s/k1;->e(Landroid/content/SharedPreferences$Editor;)V

    goto :goto_c

    :catchall_6
    move-exception v0

    move-object/from16 v17, v4

    :goto_a
    move-object/from16 v18, v5

    :goto_b
    move-object/from16 v19, v6

    goto/16 :goto_e

    :cond_8
    :goto_c
    if-eqz v0, :cond_a

    .line 45
    const-string v2, "static_enable"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v11, 0x1

    invoke-static {v2, v11}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v2

    .line 46
    const-string v12, "static_ip_direct_enable"

    invoke-virtual {v0, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/4 v15, 0x0

    invoke-static {v12, v15}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v12

    .line 47
    const-string v13, "static_timeout"

    const/4 v15, 0x5

    invoke-virtual {v0, v13, v15}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v13

    mul-int/lit16 v13, v13, 0x3e8

    .line 48
    const-string v15, "static_retry"

    const/4 v11, 0x3

    invoke-virtual {v0, v15, v11}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v15

    .line 49
    const-string v11, "bgp_enable"

    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    move-object/from16 v17, v4

    const/4 v4, 0x1

    :try_start_7
    invoke-static {v11, v4}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v4

    .line 50
    const-string v11, "bgp_ip_direct_enable"

    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_9

    move-object/from16 v18, v5

    const/4 v5, 0x0

    :try_start_8
    invoke-static {v11, v5}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v11

    .line 51
    const-string v5, "bgp_retry"
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    move-object/from16 v19, v6

    const/4 v6, 0x3

    :try_start_9
    invoke-virtual {v0, v5, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    .line 52
    const-string v6, "perf_data_upload_enable"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v6, 0x0

    invoke-static {v0, v6}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v0

    .line 53
    sget-boolean v6, Lcom/amap/api/col/s/l0;->s:Z

    if-ne v2, v6, :cond_9

    sget-boolean v6, Lcom/amap/api/col/s/l0;->t:Z

    if-ne v12, v6, :cond_9

    sget v6, Lcom/amap/api/col/s/l0;->r:I

    if-ne v13, v6, :cond_9

    sget v6, Lcom/amap/api/col/s/l0;->u:I

    if-ne v15, v6, :cond_9

    sget-boolean v6, Lcom/amap/api/col/s/l0;->v:Z

    if-ne v4, v6, :cond_9

    sget-boolean v6, Lcom/amap/api/col/s/l0;->w:Z

    if-ne v11, v6, :cond_9

    sget v6, Lcom/amap/api/col/s/l0;->x:I

    if-ne v5, v6, :cond_9

    sget-boolean v6, Lcom/amap/api/col/s/l0;->y:Z

    if-eq v0, v6, :cond_b

    goto :goto_d

    :catchall_7
    move-exception v0

    goto :goto_e

    .line 54
    :cond_9
    :goto_d
    sput-boolean v2, Lcom/amap/api/col/s/l0;->s:Z

    .line 55
    sput-boolean v12, Lcom/amap/api/col/s/l0;->t:Z

    .line 56
    sput v13, Lcom/amap/api/col/s/l0;->r:I

    .line 57
    sput v15, Lcom/amap/api/col/s/l0;->u:I

    .line 58
    sput-boolean v4, Lcom/amap/api/col/s/l0;->v:Z

    .line 59
    sput-boolean v11, Lcom/amap/api/col/s/l0;->w:Z

    .line 60
    sput v5, Lcom/amap/api/col/s/l0;->x:I

    .line 61
    sput-boolean v0, Lcom/amap/api/col/s/l0;->y:Z

    if-eqz v1, :cond_b

    .line 62
    invoke-static {v1, v10}, Lcom/amap/api/col/s/k1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    .line 63
    const-string v1, "a13"

    invoke-static {v6, v1, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 64
    const-string v1, "a6"

    invoke-static {v6, v1, v4}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 65
    const-string v1, "a7"

    invoke-static {v6, v1, v12}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 66
    const-string v1, "a8"

    invoke-static {v6, v1, v13}, Lcom/amap/api/col/s/k1;->g(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;I)V

    .line 67
    const-string v1, "a9"

    invoke-static {v6, v1, v15}, Lcom/amap/api/col/s/k1;->g(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;I)V

    .line 68
    const-string v1, "a10"

    invoke-static {v6, v1, v11}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 69
    const-string v1, "a11"

    invoke-static {v6, v1, v5}, Lcom/amap/api/col/s/k1;->g(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;I)V

    .line 70
    const-string v1, "a12"

    invoke-static {v6, v1, v0}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 71
    invoke-static {v6}, Lcom/amap/api/col/s/k1;->e(Landroid/content/SharedPreferences$Editor;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    goto :goto_f

    :catchall_8
    move-exception v0

    goto/16 :goto_b

    :catchall_9
    move-exception v0

    goto/16 :goto_a

    .line 72
    :goto_e
    const-string v1, "load 17S"

    invoke-static {v0, v14, v1}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_f

    :cond_a
    move-object/from16 v17, v4

    move-object/from16 v18, v5

    move-object/from16 v19, v6

    .line 73
    :cond_b
    :goto_f
    const-string v0, "15K"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_e

    .line 74
    :try_start_a
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 75
    invoke-virtual {v0, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-boolean v2, Lcom/amap/api/col/s/l0$g;->a:Z

    invoke-static {v1, v2}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v1

    .line 76
    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-boolean v4, Lcom/amap/api/col/s/l0$g;->b:Z

    invoke-static {v2, v4}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v2

    .line 77
    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    sget-boolean v5, Lcom/amap/api/col/s/l0$g;->c:Z

    invoke-static {v4, v5}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v4

    .line 78
    sget v5, Lcom/amap/api/col/s/l0$g;->d:I

    move-object/from16 v6, v19

    invoke-virtual {v0, v6, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    move-object/from16 v11, v18

    .line 79
    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    sget-boolean v13, Lcom/amap/api/col/s/l0$g;->e:Z

    invoke-static {v12, v13}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v12

    .line 80
    sget v13, Lcom/amap/api/col/s/l0$g;->f:I

    move-object/from16 v15, v17

    invoke-virtual {v0, v15, v13}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0

    .line 81
    sget-boolean v13, Lcom/amap/api/col/s/l0$g;->a:Z

    if-ne v1, v13, :cond_c

    sget-boolean v13, Lcom/amap/api/col/s/l0$g;->b:Z

    if-ne v2, v13, :cond_c

    sget-boolean v13, Lcom/amap/api/col/s/l0$g;->c:Z

    if-ne v4, v13, :cond_c

    sget v13, Lcom/amap/api/col/s/l0$g;->d:I

    if-ne v5, v13, :cond_c

    move/from16 p2, v1

    sget-boolean v1, Lcom/amap/api/col/s/l0$g;->e:Z

    if-ne v12, v1, :cond_d

    if-eq v0, v13, :cond_e

    goto :goto_10

    :catchall_a
    move-exception v0

    move-object/from16 v1, p0

    goto :goto_11

    :cond_c
    move/from16 p2, v1

    .line 82
    :cond_d
    :goto_10
    sput-boolean p2, Lcom/amap/api/col/s/l0$g;->a:Z

    .line 83
    sput-boolean v2, Lcom/amap/api/col/s/l0$g;->b:Z

    .line 84
    sput-boolean v4, Lcom/amap/api/col/s/l0$g;->c:Z

    .line 85
    sput v5, Lcom/amap/api/col/s/l0$g;->d:I

    .line 86
    sput-boolean v12, Lcom/amap/api/col/s/l0$g;->e:Z

    .line 87
    sput v0, Lcom/amap/api/col/s/l0$g;->f:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_a

    move-object/from16 v1, p0

    .line 88
    :try_start_b
    invoke-static {v1, v10}, Lcom/amap/api/col/s/k1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 89
    sget-boolean v2, Lcom/amap/api/col/s/l0$g;->a:Z

    invoke-static {v0, v9, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 90
    sget-boolean v2, Lcom/amap/api/col/s/l0$g;->b:Z

    invoke-static {v0, v8, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 91
    sget-boolean v2, Lcom/amap/api/col/s/l0$g;->c:Z

    invoke-static {v0, v7, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 92
    sget v2, Lcom/amap/api/col/s/l0$g;->d:I

    invoke-static {v0, v6, v2}, Lcom/amap/api/col/s/k1;->g(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;I)V

    .line 93
    sget-boolean v2, Lcom/amap/api/col/s/l0$g;->e:Z

    invoke-static {v0, v11, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 94
    sget v2, Lcom/amap/api/col/s/l0$g;->f:I

    invoke-static {v0, v15, v2}, Lcom/amap/api/col/s/k1;->g(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;I)V

    .line 95
    invoke-static {v0}, Lcom/amap/api/col/s/k1;->e(Landroid/content/SharedPreferences$Editor;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_b

    goto :goto_12

    :cond_e
    move-object/from16 v1, p0

    goto :goto_12

    .line 96
    :goto_11
    const-string v2, "load 15K"

    invoke-static {v0, v14, v2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    :catchall_b
    :goto_12
    const-string v0, "183"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_f

    .line 98
    :try_start_c
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    move-object/from16 v2, p1

    .line 99
    invoke-static {v2, v0}, Lcom/amap/api/col/s/x1;->c(Lcom/amap/api/col/s/t0;Lorg/json/JSONObject;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_c

    goto :goto_13

    :catchall_c
    move-exception v0

    .line 100
    const-string v2, "load 183"

    invoke-static {v0, v14, v2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    :cond_f
    :goto_13
    const-string v0, "17I"

    invoke-static {v3, v0}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_10

    .line 102
    :try_start_d
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 103
    const-string v2, "na"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v12, 0x0

    invoke-static {v2, v12}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v2

    .line 104
    const-string v3, "aa"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v12}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    move-result v0

    .line 105
    sput-boolean v2, Lcom/amap/api/col/s/e1;->e:Z

    .line 106
    sput-boolean v0, Lcom/amap/api/col/s/e1;->f:Z

    .line 107
    invoke-static {v1, v10}, Lcom/amap/api/col/s/k1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 108
    const-string v3, "a4"

    invoke-static {v1, v3, v2}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 109
    const-string v2, "a5"

    invoke-static {v1, v2, v0}, Lcom/amap/api/col/s/k1;->j(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Z)V

    .line 110
    invoke-static {v1}, Lcom/amap/api/col/s/k1;->e(Landroid/content/SharedPreferences$Editor;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    goto :goto_14

    :catchall_d
    move-exception v0

    .line 111
    const-string v1, "load 17I"

    invoke-static {v0, v14, v1}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    :goto_14
    return-void
.end method

.method private static g(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/l0;->d(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;)V

    .line 8
    return-void
.end method

.method private static h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/amap/api/col/s/l0$f;)V
    .locals 1

    .prologue
    .line 1
    if-eqz p3, :cond_3

    .line 3
    invoke-static {p3}, Lcom/amap/api/col/s/l0$f;->g(Lcom/amap/api/col/s/l0$f;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p3}, Lcom/amap/api/col/s/l0$f;->e()Ljava/lang/String;

    .line 17
    move-result-object p3

    .line 18
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    if-nez p0, :cond_2

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    invoke-static {p0, p2}, Lcom/amap/api/col/s/k1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0, p1, p3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 35
    invoke-static {p0}, Lcom/amap/api/col/s/k1;->e(Landroid/content/SharedPreferences$Editor;)V

    .line 38
    :cond_3
    :goto_0
    return-void
.end method

.method private static i(Lcom/amap/api/col/s/t0;)V
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_3

    .line 3
    :try_start_0
    invoke-virtual {p0}, Lcom/amap/api/col/s/t0;->d()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/amap/api/col/s/t0;->f()Ljava/lang/String;

    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-virtual {p0}, Lcom/amap/api/col/s/t0;->e()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-virtual {p0}, Lcom/amap/api/col/s/t0;->d()Ljava/lang/String;

    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0, v0}, Lcom/amap/api/col/s/e1;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    :catchall_0
    :cond_3
    :goto_0
    return-void
.end method

.method public static j(Lcom/amap/api/col/s/y1$c;)V
    .locals 5

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto/16 :goto_0

    .line 9
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    const-string v1, "serverip"

    .line 16
    iget-object v2, p0, Lcom/amap/api/col/s/y1$c;->c:Ljava/lang/String;

    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    const-string v1, "hostname"

    .line 23
    iget-object v2, p0, Lcom/amap/api/col/s/y1$c;->e:Ljava/lang/String;

    .line 25
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    const-string v1, "path"

    .line 30
    iget-object v2, p0, Lcom/amap/api/col/s/y1$c;->d:Ljava/lang/String;

    .line 32
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    const-string v1, "csid"

    .line 37
    iget-object v2, p0, Lcom/amap/api/col/s/y1$c;->a:Ljava/lang/String;

    .line 39
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    iget-object v1, p0, Lcom/amap/api/col/s/y1$c;->b:Lcom/amap/api/col/s/b2$b;

    .line 44
    invoke-virtual {v1}, Lcom/amap/api/col/s/b2$b;->a()I

    .line 47
    move-result v1

    .line 48
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    const-string v2, "degrade"

    .line 54
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    iget v1, p0, Lcom/amap/api/col/s/y1$c;->m:I

    .line 59
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 62
    move-result-object v1

    .line 63
    const-string v2, "errorcode"

    .line 65
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    iget v1, p0, Lcom/amap/api/col/s/y1$c;->n:I

    .line 70
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    const-string v2, "errorsubcode"

    .line 76
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    iget-wide v1, p0, Lcom/amap/api/col/s/y1$c;->h:J

    .line 81
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 84
    move-result-object v1

    .line 85
    const-string v2, "connecttime"

    .line 87
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    iget-wide v1, p0, Lcom/amap/api/col/s/y1$c;->i:J

    .line 92
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 95
    move-result-object v1

    .line 96
    const-string v2, "writetime"

    .line 98
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    iget-wide v1, p0, Lcom/amap/api/col/s/y1$c;->j:J

    .line 103
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 106
    move-result-object v1

    .line 107
    const-string v2, "readtime"

    .line 109
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    iget-object v1, p0, Lcom/amap/api/col/s/y1$c;->l:Ljava/lang/String;

    .line 114
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    move-result-object v1

    .line 118
    const-string v2, "datasize"

    .line 120
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    iget-wide v1, p0, Lcom/amap/api/col/s/y1$c;->f:J

    .line 125
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 128
    move-result-object p0

    .line 129
    const-string v1, "totaltime"

    .line 131
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    new-instance p0, Lorg/json/JSONObject;

    .line 136
    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 139
    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 142
    move-result-object p0

    .line 143
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    move-result-object v0

    .line 147
    const-string v1, "--\u57cb\u70b9--"

    .line 149
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_1

    .line 158
    goto :goto_0

    .line 159
    :cond_1
    :try_start_0
    new-instance v0, Lcom/amap/api/col/s/i2;

    .line 161
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 163
    const-string v2, "core"

    .line 165
    const-string v3, "2.0"

    .line 167
    const-string v4, "O008"

    .line 169
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/amap/api/col/s/i2;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    invoke-virtual {v0, p0}, Lcom/amap/api/col/s/i2;->a(Ljava/lang/String;)V

    .line 175
    sget-object p0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 177
    invoke-static {v0, p0}, Lcom/amap/api/col/s/j2;->d(Lcom/amap/api/col/s/i2;Landroid/content/Context;)V
    :try_end_0
    .catch Lcom/amap/api/col/s/bh; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    :catch_0
    :cond_2
    :goto_0
    return-void
.end method

.method private static k(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/amap/api/col/s/l0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    move-result-wide v1

    .line 11
    const-string v3, "yyyyMMdd"

    .line 13
    invoke-static {v1, v2, v3}, Lcom/amap/api/col/s/u0;->c(JLjava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0}, Lcom/amap/api/col/s/l0$f;->b(Lcom/amap/api/col/s/l0$f;)Ljava/lang/String;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 27
    invoke-virtual {v0, v1}, Lcom/amap/api/col/s/l0$f;->c(Ljava/lang/String;)V

    .line 30
    invoke-static {v0}, Lcom/amap/api/col/s/l0$f;->f(Lcom/amap/api/col/s/l0$f;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 38
    :cond_0
    invoke-static {v0}, Lcom/amap/api/col/s/l0$f;->f(Lcom/amap/api/col/s/l0$f;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 45
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 47
    invoke-static {v1, p0, p1, v0}, Lcom/amap/api/col/s/l0;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/amap/api/col/s/l0$f;)V

    .line 50
    return-void
.end method

.method public static declared-synchronized l(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :cond_0
    :try_start_1
    sget-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 14
    if-nez v1, :cond_1

    .line 16
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 18
    const/16 v2, 0x8

    .line 20
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 23
    sput-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    sget-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 33
    move-result-wide v2

    .line 34
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, p0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    sget-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    if-nez v1, :cond_2

    .line 45
    monitor-exit v0

    .line 46
    return-void

    .line 47
    :cond_2
    :try_start_2
    sget-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 49
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 52
    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    if-nez v1, :cond_3

    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :cond_3
    :try_start_3
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    move-result v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 61
    if-eqz v1, :cond_4

    .line 63
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :cond_4
    if-eqz p1, :cond_5

    .line 67
    const/4 p1, 0x1

    .line 68
    :try_start_4
    invoke-static {p1, p0}, Lcom/amap/api/col/s/x1;->j(ZLjava/lang/String;)V

    .line 71
    :cond_5
    invoke-static {}, Lcom/amap/api/col/s/i1;->n()Ljava/util/concurrent/ExecutorService;

    .line 74
    move-result-object p1

    .line 75
    new-instance v1, Lcom/amap/api/col/s/l0$a;

    .line 77
    invoke-direct {v1, p0, p2, p3, p4}, Lcom/amap/api/col/s/l0$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    invoke-interface {p1, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 83
    monitor-exit v0

    .line 84
    return-void

    .line 85
    :goto_1
    :try_start_5
    const-string p1, "at"

    .line 87
    const-string p2, "lca"

    .line 89
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 92
    monitor-exit v0

    .line 93
    return-void

    .line 94
    :catchall_1
    move-exception p0

    .line 95
    :try_start_6
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 96
    throw p0
.end method

.method public static m(Ljava/lang/String;ZZZ)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_7

    .line 7
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto/16 :goto_4

    .line 13
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 15
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 18
    const-string v1, "url"

    .line 20
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    const-string p0, "downLevel"

    .line 25
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    sget-object p0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 34
    invoke-static {p0}, Lcom/amap/api/col/s/o0;->R(Landroid/content/Context;)I

    .line 37
    move-result p0

    .line 38
    const-string v1, "1"

    .line 40
    const-string v2, "0"

    .line 42
    if-nez p0, :cond_1

    .line 44
    move-object p0, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object p0, v1

    .line 47
    :goto_0
    const-string v3, "ant"

    .line 49
    invoke-virtual {v0, v3, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    const-string p0, "type"

    .line 54
    if-eqz p3, :cond_3

    .line 56
    if-eqz p1, :cond_2

    .line 58
    sget-object p1, Lcom/amap/api/col/s/l0;->e:Ljava/lang/String;

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    sget-object p1, Lcom/amap/api/col/s/l0;->f:Ljava/lang/String;

    .line 63
    :goto_1
    invoke-virtual {v0, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    goto :goto_3

    .line 67
    :cond_3
    if-eqz p1, :cond_4

    .line 69
    sget-object p1, Lcom/amap/api/col/s/l0;->c:Ljava/lang/String;

    .line 71
    goto :goto_2

    .line 72
    :cond_4
    sget-object p1, Lcom/amap/api/col/s/l0;->d:Ljava/lang/String;

    .line 74
    :goto_2
    invoke-virtual {v0, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    :goto_3
    if-eqz p2, :cond_5

    .line 79
    move-object v1, v2

    .line 80
    :cond_5
    const-string p0, "status"

    .line 82
    invoke-virtual {v0, p0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    new-instance p0, Lorg/json/JSONObject;

    .line 87
    invoke-direct {p0, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 90
    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 100
    goto :goto_4

    .line 101
    :cond_6
    :try_start_0
    new-instance p1, Lcom/amap/api/col/s/i2;

    .line 103
    sget-object p2, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 105
    const-string p3, "core"

    .line 107
    const-string v0, "2.0"

    .line 109
    const-string v1, "O002"

    .line 111
    invoke-direct {p1, p2, p3, v0, v1}, Lcom/amap/api/col/s/i2;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    invoke-virtual {p1, p0}, Lcom/amap/api/col/s/i2;->a(Ljava/lang/String;)V

    .line 117
    sget-object p0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 119
    invoke-static {p1, p0}, Lcom/amap/api/col/s/j2;->d(Lcom/amap/api/col/s/i2;Landroid/content/Context;)V
    :try_end_0
    .catch Lcom/amap/api/col/s/bh; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    :catch_0
    :cond_7
    :goto_4
    return-void
.end method

.method public static n(ZLcom/amap/api/col/s/y1$a;)V
    .locals 4

    .prologue
    .line 1
    sget-boolean v0, Lcom/amap/api/col/s/l0;->C:Z

    .line 3
    if-eqz v0, :cond_5

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto/16 :goto_3

    .line 9
    :cond_0
    sget-object v0, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 11
    monitor-enter v0

    .line 12
    if-eqz p0, :cond_3

    .line 14
    :try_start_0
    sget-object p0, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object p0

    .line 20
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_3

    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/amap/api/col/s/y1$a;

    .line 32
    iget-object v2, v1, Lcom/amap/api/col/s/y1$a;->b:Ljava/lang/String;

    .line 34
    iget-object v3, p1, Lcom/amap/api/col/s/y1$a;->b:Ljava/lang/String;

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 42
    iget-object v2, v1, Lcom/amap/api/col/s/y1$a;->e:Ljava/lang/String;

    .line 44
    iget-object v3, p1, Lcom/amap/api/col/s/y1$a;->e:Ljava/lang/String;

    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 52
    iget v2, v1, Lcom/amap/api/col/s/y1$a;->f:I

    .line 54
    iget v3, p1, Lcom/amap/api/col/s/y1$a;->f:I

    .line 56
    if-ne v2, v3, :cond_1

    .line 58
    iget-object v2, v1, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 60
    iget-object v3, p1, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 62
    if-ne v2, v3, :cond_2

    .line 64
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception p0

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    iget-object v2, v1, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 72
    iget-object v1, v1, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 74
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 77
    move-result v1

    .line 78
    iget-object v3, p1, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 80
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 83
    move-result v3

    .line 84
    sub-int/2addr v1, v3

    .line 85
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    const/4 p0, 0x0

    .line 90
    sput-boolean p0, Lcom/amap/api/col/s/l0;->C:Z

    .line 92
    sget-object p1, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 94
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 97
    move-result v1

    .line 98
    :goto_1
    if-ge p0, v1, :cond_4

    .line 100
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 103
    move-result-object v2

    .line 104
    add-int/lit8 p0, p0, 0x1

    .line 106
    check-cast v2, Lcom/amap/api/col/s/y1$a;

    .line 108
    iget-object v3, v2, Lcom/amap/api/col/s/y1$a;->e:Ljava/lang/String;

    .line 110
    iget-object v2, v2, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 112
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    monitor-exit v0

    .line 117
    return-void

    .line 118
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    throw p0

    .line 120
    :cond_5
    :goto_3
    return-void
.end method

.method public static o(ZLjava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    const-string v0, "--markHostNameFailed---hostname="

    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    sget-boolean v0, Lcom/amap/api/col/s/l0;->s:Z

    .line 12
    if-nez v0, :cond_0

    .line 14
    if-nez p0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-boolean v0, Lcom/amap/api/col/s/l0;->w:Z

    .line 19
    if-nez v0, :cond_1

    .line 21
    if-eqz p0, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const-string v0, "open_common"

    .line 33
    if-nez p0, :cond_4

    .line 35
    :try_start_1
    sget-object p0, Lcom/amap/api/col/s/l0;->z:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_3

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    sget-object p0, Lcom/amap/api/col/s/l0;->z:Ljava/util/concurrent/ConcurrentHashMap;

    .line 46
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 48
    invoke-virtual {p0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    const-string p0, "a14"

    .line 53
    invoke-static {p1, p0}, Lcom/amap/api/col/s/l0;->v(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0, v0}, Lcom/amap/api/col/s/l0;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    return-void

    .line 61
    :cond_4
    sget-object p0, Lcom/amap/api/col/s/l0;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 63
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    move-result-object p0

    .line 67
    if-eqz p0, :cond_5

    .line 69
    goto :goto_0

    .line 70
    :cond_5
    sget-object p0, Lcom/amap/api/col/s/l0;->A:Ljava/util/concurrent/ConcurrentHashMap;

    .line 72
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 74
    invoke-virtual {p0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    const-string p0, "a15"

    .line 79
    invoke-static {p1, p0}, Lcom/amap/api/col/s/l0;->v(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0, v0}, Lcom/amap/api/col/s/l0;->k(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    :catchall_0
    :goto_0
    return-void
.end method

.method public static p()Z
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_a

    .line 7
    if-eqz v0, :cond_1

    .line 9
    :try_start_0
    invoke-static {v0}, Lcom/amap/api/col/s/o0;->T(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    sget-object v3, Lcom/amap/api/col/s/l0;->k:Ljava/lang/String;

    .line 15
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 21
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 27
    sget-object v3, Lcom/amap/api/col/s/l0;->k:Ljava/lang/String;

    .line 29
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 38
    move-result-wide v3

    .line 39
    sget-wide v5, Lcom/amap/api/col/s/l0;->l:J

    .line 41
    sub-long/2addr v3, v5

    .line 42
    const-wide/32 v5, 0xea60

    .line 45
    cmp-long v3, v3, v5

    .line 47
    if-gez v3, :cond_0

    .line 49
    goto/16 :goto_4

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    goto/16 :goto_3

    .line 54
    :cond_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_2

    .line 60
    sput-object v0, Lcom/amap/api/col/s/l0;->k:Ljava/lang/String;

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 66
    move-result-wide v3

    .line 67
    sget-wide v5, Lcom/amap/api/col/s/l0;->l:J

    .line 69
    sub-long/2addr v3, v5

    .line 70
    const-wide/16 v5, 0x2710

    .line 72
    cmp-long v0, v3, v5

    .line 74
    if-gez v0, :cond_2

    .line 76
    goto/16 :goto_4

    .line 78
    :cond_2
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 81
    move-result-wide v3

    .line 82
    sput-wide v3, Lcom/amap/api/col/s/l0;->l:J

    .line 84
    sget-object v0, Lcom/amap/api/col/s/l0;->j:Ljava/util/Map;

    .line 86
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 89
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 100
    move-result v3

    .line 101
    move v4, v2

    .line 102
    :cond_3
    :goto_1
    if-ge v4, v3, :cond_8

    .line 104
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 107
    move-result-object v5

    .line 108
    add-int/lit8 v4, v4, 0x1

    .line 110
    check-cast v5, Ljava/net/NetworkInterface;

    .line 112
    invoke-virtual {v5}, Ljava/net/NetworkInterface;->getInterfaceAddresses()Ljava/util/List;

    .line 115
    move-result-object v6

    .line 116
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 119
    move-result v6

    .line 120
    if-nez v6, :cond_3

    .line 122
    invoke-virtual {v5}, Ljava/net/NetworkInterface;->getDisplayName()Ljava/lang/String;

    .line 125
    move-result-object v6

    .line 126
    invoke-virtual {v5}, Ljava/net/NetworkInterface;->getInterfaceAddresses()Ljava/util/List;

    .line 129
    move-result-object v5

    .line 130
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 133
    move-result-object v5

    .line 134
    move v7, v2

    .line 135
    :cond_4
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    move-result v8

    .line 139
    if-eqz v8, :cond_6

    .line 141
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    move-result-object v8

    .line 145
    check-cast v8, Ljava/net/InterfaceAddress;

    .line 147
    invoke-virtual {v8}, Ljava/net/InterfaceAddress;->getAddress()Ljava/net/InetAddress;

    .line 150
    move-result-object v8

    .line 151
    instance-of v9, v8, Ljava/net/Inet6Address;

    .line 153
    if-eqz v9, :cond_5

    .line 155
    check-cast v8, Ljava/net/Inet6Address;

    .line 157
    invoke-static {v8}, Lcom/amap/api/col/s/l0;->t(Ljava/net/InetAddress;)Z

    .line 160
    move-result v8

    .line 161
    if-nez v8, :cond_4

    .line 163
    or-int/lit8 v7, v7, 0x2

    .line 165
    goto :goto_2

    .line 166
    :cond_5
    instance-of v9, v8, Ljava/net/Inet4Address;

    .line 168
    if-eqz v9, :cond_4

    .line 170
    check-cast v8, Ljava/net/Inet4Address;

    .line 172
    invoke-static {v8}, Lcom/amap/api/col/s/l0;->t(Ljava/net/InetAddress;)Z

    .line 175
    move-result v9

    .line 176
    if-nez v9, :cond_4

    .line 178
    invoke-virtual {v8}, Ljava/net/Inet4Address;->getHostAddress()Ljava/lang/String;

    .line 181
    move-result-object v8

    .line 182
    const-string v9, "FMTkyLjE2OC40My4"

    .line 184
    invoke-static {v9}, Lcom/amap/api/col/s/u0;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    move-result-object v9

    .line 188
    invoke-virtual {v8, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 191
    move-result v8

    .line 192
    if-nez v8, :cond_4

    .line 194
    or-int/lit8 v7, v7, 0x1

    .line 196
    goto :goto_2

    .line 197
    :cond_6
    if-eqz v7, :cond_3

    .line 199
    if-eqz v6, :cond_7

    .line 201
    const-string v5, "wlan"

    .line 203
    invoke-virtual {v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 206
    move-result v5

    .line 207
    if-eqz v5, :cond_7

    .line 209
    sget-object v5, Lcom/amap/api/col/s/l0;->j:Ljava/util/Map;

    .line 211
    const-string v6, "WIFI"

    .line 213
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    move-result-object v7

    .line 217
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    goto :goto_1

    .line 221
    :cond_7
    if-eqz v6, :cond_3

    .line 223
    const-string v5, "rmnet"

    .line 225
    invoke-virtual {v6, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_3

    .line 231
    sget-object v5, Lcom/amap/api/col/s/l0;->j:Ljava/util/Map;

    .line 233
    const-string v6, "MOBILE"

    .line 235
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    move-result-object v7

    .line 239
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 242
    goto/16 :goto_1

    .line 244
    :goto_3
    const-string v3, "at"

    .line 246
    const-string v4, "ipstack"

    .line 248
    invoke-static {v0, v3, v4}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 251
    :cond_8
    :goto_4
    invoke-static {}, Lcom/amap/api/col/s/l0;->B()Z

    .line 254
    move-result v0

    .line 255
    if-nez v0, :cond_9

    .line 257
    return v2

    .line 258
    :cond_9
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 260
    if-eqz v0, :cond_a

    .line 262
    invoke-static {v0}, Lcom/amap/api/col/s/o0;->T(Landroid/content/Context;)Ljava/lang/String;

    .line 265
    move-result-object v0

    .line 266
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 269
    move-result v3

    .line 270
    if-nez v3, :cond_a

    .line 272
    sget-object v3, Lcom/amap/api/col/s/l0;->j:Ljava/util/Map;

    .line 274
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 277
    move-result-object v0

    .line 278
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    move-result-object v0

    .line 282
    check-cast v0, Ljava/lang/Integer;

    .line 284
    if-eqz v0, :cond_a

    .line 286
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 289
    move-result v0

    .line 290
    const/4 v3, 0x2

    .line 291
    if-ne v0, v3, :cond_a

    .line 293
    return v1

    .line 294
    :cond_a
    sget-boolean v0, Lcom/amap/api/col/s/l0;->h:Z

    .line 296
    if-nez v0, :cond_b

    .line 298
    return v2

    .line 299
    :cond_b
    sget-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 301
    const-string v3, "IPV6_CONFIG_NAME"

    .line 303
    const-string v4, "open_common"

    .line 305
    invoke-static {v0, v3, v4}, Lcom/amap/api/col/s/l0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$f;

    .line 308
    move-result-object v0

    .line 309
    if-nez v0, :cond_c

    .line 311
    return v2

    .line 312
    :cond_c
    invoke-virtual {v0}, Lcom/amap/api/col/s/l0$f;->a()I

    .line 315
    move-result v0

    .line 316
    const/4 v3, 0x5

    .line 317
    if-ge v0, v3, :cond_d

    .line 319
    return v1

    .line 320
    :cond_d
    return v2
.end method

.method public static declared-synchronized q(Ljava/lang/String;)Z
    .locals 5

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    if-eqz v2, :cond_0

    .line 11
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :cond_0
    :try_start_1
    sget-object v2, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    if-nez v2, :cond_1

    .line 17
    monitor-exit v0

    .line 18
    return v1

    .line 19
    :cond_1
    :try_start_2
    sget-object v2, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 21
    if-nez v2, :cond_2

    .line 23
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 25
    const/16 v3, 0x8

    .line 27
    invoke-direct {v2, v3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 30
    sput-object v2, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    sget-object v2, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    invoke-virtual {v2, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_3

    .line 43
    sget-object v2, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 45
    invoke-virtual {v2, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 48
    move-result v2

    .line 49
    if-nez v2, :cond_3

    .line 51
    sget-object v2, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 53
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 56
    move-result-wide v3

    .line 57
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v2, p0, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    monitor-exit v0

    .line 65
    const/4 p0, 0x1

    .line 66
    return p0

    .line 67
    :goto_1
    :try_start_3
    const-string v2, "at"

    .line 69
    const-string v3, "cslct"

    .line 71
    invoke-static {p0, v2, v3}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 74
    :cond_3
    monitor-exit v0

    .line 75
    return v1

    .line 76
    :catchall_1
    move-exception p0

    .line 77
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 78
    throw p0
.end method

.method public static declared-synchronized r(Ljava/lang/String;J)Z
    .locals 4

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    if-eqz v2, :cond_0

    .line 11
    monitor-exit v0

    .line 12
    return v1

    .line 13
    :cond_0
    :try_start_1
    invoke-static {p0}, Lcom/amap/api/col/s/l0;->C(Ljava/lang/String;)J

    .line 16
    move-result-wide v2

    .line 17
    cmp-long p1, p1, v2

    .line 19
    if-lez p1, :cond_2

    .line 21
    sget-object p1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    if-eqz p1, :cond_1

    .line 25
    sget-object p1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 27
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    sget-object p1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    invoke-virtual {p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Ljava/lang/Long;

    .line 41
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 44
    move-result-wide p0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const-wide/16 p0, 0x0

    .line 48
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 51
    move-result-wide v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    sub-long/2addr v2, p0

    .line 53
    const-wide/16 p0, 0x7530

    .line 55
    cmp-long p0, v2, p0

    .line 57
    if-lez p0, :cond_2

    .line 59
    const/4 v1, 0x1

    .line 60
    :catchall_0
    :cond_2
    monitor-exit v0

    .line 61
    return v1
.end method

.method public static s(Ljava/lang/String;Z)Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    const-string v0, "/"

    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    array-length v0, p0

    .line 19
    const/4 v1, 0x1

    .line 20
    sub-int/2addr v0, v1

    .line 21
    aget-object p0, p0, v0

    .line 23
    const/4 v0, 0x4

    .line 24
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 27
    move-result p0

    .line 28
    rem-int/lit8 p0, p0, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-ne p0, v1, :cond_1

    .line 32
    return v1

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return p0

    .line 35
    :catchall_0
    :goto_0
    return p1
.end method

.method private static t(Ljava/net/InetAddress;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLinkLocalAddress()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-virtual {p0}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method private static u(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amap/api/col/s/l0$c;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/amap/api/col/s/t0;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/amap/api/col/s/l0$c;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v7, "result"

    .line 3
    const-string v8, "ver"

    .line 5
    const-string v9, "infocode"

    .line 7
    const-string v10, "info"

    .line 9
    const-string v11, "status"

    .line 11
    const-string v12, "lc"

    .line 13
    const-string v13, "lct"

    .line 15
    const-string v14, "at"

    .line 17
    new-instance v15, Lcom/amap/api/col/s/l0$c;

    .line 19
    invoke-direct {v15}, Lcom/amap/api/col/s/l0$c;-><init>()V

    .line 22
    new-instance v0, Lorg/json/JSONObject;

    .line 24
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 27
    iput-object v0, v15, Lcom/amap/api/col/s/l0$c;->f:Lorg/json/JSONObject;

    .line 29
    if-eqz p0, :cond_0

    .line 31
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 37
    :cond_0
    invoke-static {}, Lcom/amap/api/col/s/l0;->G()V

    .line 40
    const/4 v1, 0x0

    .line 41
    const/16 v16, 0x0

    .line 43
    :try_start_0
    invoke-static/range {p1 .. p1}, Lcom/amap/api/col/s/l0;->i(Lcom/amap/api/col/s/t0;)V

    .line 46
    new-instance v0, Lcom/amap/api/col/s/v1;

    .line 48
    invoke-direct {v0}, Lcom/amap/api/col/s/v1;-><init>()V

    .line 51
    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    move-result v17
    :try_end_0
    .catch Lcom/amap/api/col/s/bh; {:try_start_0 .. :try_end_0} :catch_c
    .catch Ljavax/crypto/IllegalBlockSizeException; {:try_start_0 .. :try_end_0} :catch_b
    .catchall {:try_start_0 .. :try_end_0} :catchall_a

    .line 55
    if-nez v17, :cond_1

    .line 57
    :try_start_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_1
    .catch Lcom/amap/api/col/s/bh; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    move-object/from16 v2, p2

    .line 64
    :try_start_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    const-string v3, ";15K;16H;17I;17S;183"

    .line 69
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    move-result-object v0
    :try_end_2
    .catch Lcom/amap/api/col/s/bh; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 76
    move-object v3, v0

    .line 77
    goto :goto_2

    .line 78
    :catch_0
    move-exception v0

    .line 79
    :goto_0
    move-object/from16 v1, p0

    .line 81
    move-object/from16 v4, p1

    .line 83
    move-object/from16 v18, v7

    .line 85
    move-object/from16 v17, v8

    .line 87
    goto/16 :goto_d

    .line 89
    :catchall_0
    move-object/from16 v2, p2

    .line 91
    goto :goto_1

    .line 92
    :catch_1
    move-exception v0

    .line 93
    move-object/from16 v2, p2

    .line 95
    goto :goto_0

    .line 96
    :catchall_1
    :goto_1
    move-object/from16 v1, p0

    .line 98
    move-object/from16 v4, p1

    .line 100
    move-object/from16 v18, v7

    .line 102
    move-object/from16 v17, v8

    .line 104
    goto/16 :goto_9

    .line 106
    :cond_1
    move-object/from16 v2, p2

    .line 108
    move-object v3, v2

    .line 109
    :goto_2
    :try_start_3
    invoke-static/range {p0 .. p0}, Lcom/amap/api/col/s/l0;->H(Landroid/content/Context;)V

    .line 112
    new-instance v0, Lcom/amap/api/col/s/l0$d;
    :try_end_3
    .catch Lcom/amap/api/col/s/bh; {:try_start_3 .. :try_end_3} :catch_8
    .catchall {:try_start_3 .. :try_end_3} :catchall_8

    .line 114
    move-object/from16 v2, p1

    .line 116
    move-object/from16 v4, p3

    .line 118
    move-object/from16 v5, p4

    .line 120
    move-object/from16 v6, p5

    .line 122
    move-object/from16 v18, v7

    .line 124
    move v7, v1

    .line 125
    move-object/from16 v1, p0

    .line 127
    :try_start_4
    invoke-direct/range {v0 .. v6}, Lcom/amap/api/col/s/l0$d;-><init>(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Lcom/amap/api/col/s/bh; {:try_start_4 .. :try_end_4} :catch_7
    .catchall {:try_start_4 .. :try_end_4} :catchall_7

    .line 130
    move-object v4, v2

    .line 131
    :try_start_5
    invoke-static {v0}, Lcom/amap/api/col/s/v1;->d(Lcom/amap/api/col/s/b2;)Lcom/amap/api/col/s/c2;

    .line 134
    move-result-object v2
    :try_end_5
    .catch Lcom/amap/api/col/s/bh; {:try_start_5 .. :try_end_5} :catch_6
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 135
    if-eqz v17, :cond_2

    .line 137
    goto/16 :goto_17

    .line 139
    :cond_2
    :try_start_6
    iget-object v5, v2, Lcom/amap/api/col/s/c2;->a:[B
    :try_end_6
    .catch Lcom/amap/api/col/s/bh; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljavax/crypto/IllegalBlockSizeException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 141
    :try_start_7
    iget-object v0, v2, Lcom/amap/api/col/s/c2;->b:Ljava/util/Map;

    .line 143
    if-eqz v0, :cond_3

    .line 145
    invoke-interface {v0, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 148
    move-result v6

    .line 149
    if-eqz v6, :cond_3

    .line 151
    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ljava/util/List;

    .line 157
    if-eqz v0, :cond_3

    .line 159
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 162
    move-result v6

    .line 163
    if-lez v6, :cond_3

    .line 165
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Ljava/lang/String;

    .line 171
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_3

    .line 177
    invoke-static {v0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 180
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 181
    move-object/from16 v17, v8

    .line 183
    :try_start_8
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 186
    move-result-wide v7

    .line 187
    iput-wide v7, v15, Lcom/amap/api/col/s/l0$c;->e:J

    .line 189
    if-eqz v4, :cond_4

    .line 191
    const-wide/16 v20, 0x0

    .line 193
    cmp-long v0, v7, v20

    .line 195
    if-eqz v0, :cond_4

    .line 197
    invoke-virtual {v4}, Lcom/amap/api/col/s/t0;->d()Ljava/lang/String;

    .line 200
    move-result-object v0

    .line 201
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 204
    move-result v6

    .line 205
    if-nez v6, :cond_4

    .line 207
    iget-wide v6, v15, Lcom/amap/api/col/s/l0$c;->e:J

    .line 209
    invoke-static {v0, v6, v7}, Lcom/amap/api/col/s/l0;->z(Ljava/lang/String;J)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 212
    goto :goto_4

    .line 213
    :catchall_2
    move-exception v0

    .line 214
    goto :goto_3

    .line 215
    :catchall_3
    move-exception v0

    .line 216
    move-object/from16 v17, v8

    .line 218
    goto :goto_3

    .line 219
    :cond_3
    move-object/from16 v17, v8

    .line 221
    goto :goto_4

    .line 222
    :goto_3
    :try_start_9
    invoke-static {v0, v14, v13}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 225
    :cond_4
    :goto_4
    const/16 v0, 0x10

    .line 227
    new-array v6, v0, [B

    .line 229
    array-length v7, v5

    .line 230
    sub-int/2addr v7, v0

    .line 231
    new-array v7, v7, [B

    .line 233
    const/4 v8, 0x0

    .line 234
    invoke-static {v5, v8, v6, v8, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 237
    array-length v13, v5

    .line 238
    sub-int/2addr v13, v0

    .line 239
    invoke-static {v5, v0, v7, v8, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 242
    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    .line 244
    const-string v8, "EQUVT"

    .line 246
    invoke-static {v8}, Lcom/amap/api/col/s/u0;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 249
    move-result-object v8

    .line 250
    invoke-direct {v0, v6, v8}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 253
    const-string v6, "CQUVTL0NCQy9QS0NTNVBhZGRpbmc"

    .line 255
    invoke-static {v6}, Lcom/amap/api/col/s/u0;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    move-result-object v6

    .line 259
    invoke-static {v6}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 262
    move-result-object v6

    .line 263
    new-instance v8, Ljavax/crypto/spec/IvParameterSpec;

    .line 265
    invoke-static {}, Lcom/amap/api/col/s/u0;->v()[B

    .line 268
    move-result-object v13

    .line 269
    invoke-direct {v8, v13}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    .line 272
    const/4 v13, 0x2

    .line 273
    invoke-virtual {v6, v13, v0, v8}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 276
    invoke-virtual {v6, v7}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 279
    move-result-object v0

    .line 280
    invoke-static {v0}, Lcom/amap/api/col/s/u0;->g([B)Ljava/lang/String;

    .line 283
    move-result-object v16
    :try_end_9
    .catch Lcom/amap/api/col/s/bh; {:try_start_9 .. :try_end_9} :catch_3
    .catch Ljavax/crypto/IllegalBlockSizeException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 284
    :goto_5
    move-object v7, v3

    .line 285
    goto/16 :goto_11

    .line 287
    :catchall_4
    move-exception v0

    .line 288
    goto/16 :goto_e

    .line 290
    :catch_2
    move-exception v0

    .line 291
    goto/16 :goto_f

    .line 293
    :catch_3
    move-exception v0

    .line 294
    goto/16 :goto_10

    .line 296
    :catchall_5
    move-exception v0

    .line 297
    move-object/from16 v17, v8

    .line 299
    move-object/from16 v5, v16

    .line 301
    goto/16 :goto_e

    .line 303
    :catch_4
    move-exception v0

    .line 304
    move-object/from16 v17, v8

    .line 306
    move-object/from16 v5, v16

    .line 308
    goto/16 :goto_f

    .line 310
    :catch_5
    move-exception v0

    .line 311
    move-object/from16 v17, v8

    .line 313
    move-object/from16 v5, v16

    .line 315
    goto/16 :goto_10

    .line 317
    :catchall_6
    :goto_6
    move-object/from16 v17, v8

    .line 319
    goto :goto_8

    .line 320
    :catch_6
    move-exception v0

    .line 321
    :goto_7
    move-object/from16 v17, v8

    .line 323
    move-object v2, v3

    .line 324
    goto :goto_d

    .line 325
    :catchall_7
    move-object v4, v2

    .line 326
    goto :goto_6

    .line 327
    :catch_7
    move-exception v0

    .line 328
    move-object v4, v2

    .line 329
    goto :goto_7

    .line 330
    :catchall_8
    move-object/from16 v1, p0

    .line 332
    move-object/from16 v4, p1

    .line 334
    move-object/from16 v18, v7

    .line 336
    goto :goto_6

    .line 337
    :catch_8
    move-exception v0

    .line 338
    move-object/from16 v1, p0

    .line 340
    move-object/from16 v4, p1

    .line 342
    move-object/from16 v18, v7

    .line 344
    goto :goto_7

    .line 345
    :goto_8
    move-object v2, v3

    .line 346
    :goto_9
    :try_start_a
    new-instance v0, Lcom/amap/api/col/s/bh;

    .line 348
    const-string v3, "\u672a\u77e5\u7684\u9519\u8bef"

    .line 350
    invoke-direct {v0, v3}, Lcom/amap/api/col/s/bh;-><init>(Ljava/lang/String;)V

    .line 353
    throw v0

    .line 354
    :catchall_9
    move-exception v0

    .line 355
    :goto_a
    move-object v3, v2

    .line 356
    move-object/from16 v2, v16

    .line 358
    move-object v5, v2

    .line 359
    goto :goto_e

    .line 360
    :catch_9
    move-exception v0

    .line 361
    :goto_b
    move-object v3, v2

    .line 362
    move-object/from16 v2, v16

    .line 364
    move-object v5, v2

    .line 365
    goto :goto_f

    .line 366
    :catch_a
    move-exception v0

    .line 367
    :goto_c
    move-object v3, v2

    .line 368
    move-object/from16 v2, v16

    .line 370
    move-object v5, v2

    .line 371
    goto :goto_10

    .line 372
    :goto_d
    throw v0
    :try_end_a
    .catch Lcom/amap/api/col/s/bh; {:try_start_a .. :try_end_a} :catch_a
    .catch Ljavax/crypto/IllegalBlockSizeException; {:try_start_a .. :try_end_a} :catch_9
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    .line 373
    :catchall_a
    move-exception v0

    .line 374
    move-object/from16 v1, p0

    .line 376
    move-object/from16 v4, p1

    .line 378
    move-object/from16 v2, p2

    .line 380
    move-object/from16 v18, v7

    .line 382
    move-object/from16 v17, v8

    .line 384
    goto :goto_a

    .line 385
    :catch_b
    move-exception v0

    .line 386
    move-object/from16 v1, p0

    .line 388
    move-object/from16 v4, p1

    .line 390
    move-object/from16 v2, p2

    .line 392
    move-object/from16 v18, v7

    .line 394
    move-object/from16 v17, v8

    .line 396
    goto :goto_b

    .line 397
    :catch_c
    move-exception v0

    .line 398
    move-object/from16 v1, p0

    .line 400
    move-object/from16 v4, p1

    .line 402
    move-object/from16 v2, p2

    .line 404
    move-object/from16 v18, v7

    .line 406
    move-object/from16 v17, v8

    .line 408
    goto :goto_c

    .line 409
    :goto_e
    invoke-static {v0, v14, v12}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 412
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 415
    move-result-object v0

    .line 416
    invoke-static {v1, v4, v0}, Lcom/amap/api/col/s/l0;->d(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;)V

    .line 419
    goto/16 :goto_5

    .line 421
    :goto_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 424
    move-result-object v0

    .line 425
    invoke-static {v1, v4, v0}, Lcom/amap/api/col/s/l0;->d(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;)V

    .line 428
    goto/16 :goto_5

    .line 430
    :goto_10
    invoke-virtual {v0}, Lcom/amap/api/col/s/bh;->a()Ljava/lang/String;

    .line 433
    move-result-object v6

    .line 434
    iput-object v6, v15, Lcom/amap/api/col/s/l0$c;->c:Ljava/lang/String;

    .line 436
    invoke-virtual {v0}, Lcom/amap/api/col/s/bh;->a()Ljava/lang/String;

    .line 439
    move-result-object v6

    .line 440
    invoke-static {v1, v4, v6}, Lcom/amap/api/col/s/l0;->d(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;)V

    .line 443
    const-string v6, "/v3/iasdkauth"

    .line 445
    invoke-static {v4, v6, v0}, Lcom/amap/api/col/s/i1;->h(Lcom/amap/api/col/s/t0;Ljava/lang/String;Lcom/amap/api/col/s/bh;)V

    .line 448
    goto/16 :goto_5

    .line 450
    :goto_11
    if-nez v5, :cond_5

    .line 452
    goto/16 :goto_17

    .line 454
    :cond_5
    invoke-static/range {v16 .. v16}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 457
    move-result v0

    .line 458
    if-eqz v0, :cond_6

    .line 460
    invoke-static {v5}, Lcom/amap/api/col/s/u0;->g([B)Ljava/lang/String;

    .line 463
    move-result-object v16

    .line 464
    :cond_6
    move-object/from16 v0, v16

    .line 466
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 469
    move-result v3

    .line 470
    if-eqz v3, :cond_7

    .line 472
    const-string v3, "result is null"

    .line 474
    invoke-static {v1, v4, v3}, Lcom/amap/api/col/s/l0;->d(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;)V

    .line 477
    :cond_7
    :try_start_b
    new-instance v8, Lorg/json/JSONObject;

    .line 479
    invoke-direct {v8, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 482
    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 485
    move-result v0

    .line 486
    if-eqz v0, :cond_10

    .line 488
    invoke-virtual {v8, v11}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 491
    move-result v0

    .line 492
    const/4 v3, 0x1

    .line 493
    if-ne v0, v3, :cond_a

    .line 495
    sput v3, Lcom/amap/api/col/s/l0;->a:I

    .line 497
    :cond_8
    move-object v9, v1

    .line 498
    move-object v1, v4

    .line 499
    :cond_9
    move-object/from16 v2, v17

    .line 501
    goto :goto_12

    .line 502
    :catchall_b
    move-exception v0

    .line 503
    goto/16 :goto_16

    .line 505
    :cond_a
    if-nez v0, :cond_8

    .line 507
    const-string v0, "authcsid"

    .line 509
    const-string v3, "authgsid"

    .line 511
    if-eqz v2, :cond_b

    .line 513
    iget-object v0, v2, Lcom/amap/api/col/s/c2;->c:Ljava/lang/String;

    .line 515
    iget-object v3, v2, Lcom/amap/api/col/s/c2;->d:Ljava/lang/String;

    .line 517
    :cond_b
    move-object v5, v0

    .line 518
    invoke-static {v1, v5, v3, v8}, Lcom/amap/api/col/s/u0;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 521
    const/16 v19, 0x0

    .line 523
    sput v19, Lcom/amap/api/col/s/l0;->a:I

    .line 525
    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 528
    move-result v0

    .line 529
    if-eqz v0, :cond_c

    .line 531
    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 534
    move-result-object v0

    .line 535
    sput-object v0, Lcom/amap/api/col/s/l0;->b:Ljava/lang/String;

    .line 537
    :cond_c
    const-string v0, ""

    .line 539
    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 542
    move-result v2

    .line 543
    if-eqz v2, :cond_d

    .line 545
    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 548
    move-result-object v0

    .line 549
    :cond_d
    move-object v6, v0

    .line 550
    const-string v2, "/v3/iasdkauth"

    .line 552
    move-object v4, v3

    .line 553
    sget-object v3, Lcom/amap/api/col/s/l0;->b:Ljava/lang/String;

    .line 555
    move-object v9, v1

    .line 556
    move-object/from16 v1, p1

    .line 558
    invoke-static/range {v1 .. v6}, Lcom/amap/api/col/s/i1;->j(Lcom/amap/api/col/s/t0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 561
    sget v0, Lcom/amap/api/col/s/l0;->a:I

    .line 563
    if-nez v0, :cond_9

    .line 565
    sget-object v0, Lcom/amap/api/col/s/l0;->b:Ljava/lang/String;

    .line 567
    iput-object v0, v15, Lcom/amap/api/col/s/l0$c;->c:Ljava/lang/String;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_b

    .line 569
    goto :goto_17

    .line 570
    :goto_12
    :try_start_c
    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 573
    move-result v0

    .line 574
    if-eqz v0, :cond_e

    .line 576
    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 579
    move-result v0

    .line 580
    iput v0, v15, Lcom/amap/api/col/s/l0$c;->d:I
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_c

    .line 582
    goto :goto_13

    .line 583
    :catchall_c
    move-exception v0

    .line 584
    goto :goto_14

    .line 585
    :cond_e
    :goto_13
    move-object/from16 v2, v18

    .line 587
    goto :goto_15

    .line 588
    :goto_14
    :try_start_d
    invoke-static {v0, v14, v12}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 591
    goto :goto_13

    .line 592
    :goto_15
    invoke-static {v8, v2}, Lcom/amap/api/col/s/u0;->n(Lorg/json/JSONObject;Ljava/lang/String;)Z

    .line 595
    move-result v0

    .line 596
    if-eqz v0, :cond_10

    .line 598
    invoke-virtual {v8, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 601
    move-result-object v0

    .line 602
    invoke-static {v9, v1, v7, v15, v0}, Lcom/amap/api/col/s/l0;->f(Landroid/content/Context;Lcom/amap/api/col/s/t0;Ljava/lang/String;Lcom/amap/api/col/s/l0$c;Lorg/json/JSONObject;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_b

    .line 605
    :try_start_e
    const-string v1, "15K"

    .line 607
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 610
    move-result-object v0

    .line 611
    const-string v1, "isTargetAble"

    .line 613
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 616
    move-result-object v1

    .line 617
    const/4 v7, 0x0

    .line 618
    invoke-static {v1, v7}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    .line 621
    move-result v1

    .line 622
    const-string v2, "able"

    .line 624
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 627
    move-result-object v0

    .line 628
    invoke-static {v0, v7}, Lcom/amap/api/col/s/l0;->s(Ljava/lang/String;Z)Z

    .line 631
    move-result v0

    .line 632
    if-nez v0, :cond_f

    .line 634
    sget-object v0, Lcom/amap/api/col/s/q0$a;->a:Lcom/amap/api/col/s/q0;

    .line 636
    invoke-static {v9}, Lcom/amap/api/col/s/q0;->f(Landroid/content/Context;)V

    .line 639
    goto :goto_17

    .line 640
    :cond_f
    sget-object v0, Lcom/amap/api/col/s/q0$a;->a:Lcom/amap/api/col/s/q0;

    .line 642
    invoke-virtual {v0, v9, v1}, Lcom/amap/api/col/s/q0;->d(Landroid/content/Context;Z)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_d

    .line 645
    goto :goto_17

    .line 646
    :goto_16
    invoke-static {v0, v14, v12}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 649
    :catchall_d
    :cond_10
    :goto_17
    return-object v15
.end method

.method private static v(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/amap/api/col/s/s0;->b([B)Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    const-string v0, "_"

    .line 11
    invoke-static {p1, v0, p0}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static w(Landroid/content/Context;)V
    .locals 3

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "a2"

    .line 6
    const/4 v1, 0x1

    .line 7
    const-string v2, "open_common"

    .line 9
    invoke-static {p0, v2, v0, v1}, Lcom/amap/api/col/s/k1;->k(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 12
    move-result p0

    .line 13
    sput-boolean p0, Lcom/amap/api/col/s/l0;->h:Z

    .line 15
    return-void
.end method

.method public static x(Lcom/amap/api/col/s/y1$c;)V
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    :try_start_0
    sget-object v3, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v3

    .line 12
    if-ge v1, v3, :cond_2

    .line 14
    sget-object v3, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Lcom/amap/api/col/s/y1$a;

    .line 22
    iget-object v4, p0, Lcom/amap/api/col/s/y1$c;->c:Ljava/lang/String;

    .line 24
    iget-object v5, v3, Lcom/amap/api/col/s/y1$a;->b:Ljava/lang/String;

    .line 26
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 32
    iget-object v4, p0, Lcom/amap/api/col/s/y1$c;->d:Ljava/lang/String;

    .line 34
    iget-object v5, v3, Lcom/amap/api/col/s/y1$a;->e:Ljava/lang/String;

    .line 36
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 42
    iget v4, p0, Lcom/amap/api/col/s/y1$c;->m:I

    .line 44
    iget v5, v3, Lcom/amap/api/col/s/y1$a;->f:I

    .line 46
    if-ne v4, v5, :cond_1

    .line 48
    const/4 v2, 0x1

    .line 49
    if-ne v5, v2, :cond_0

    .line 51
    iget-object v4, v3, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 53
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 56
    move-result v4

    .line 57
    int-to-long v4, v4

    .line 58
    iget-wide v6, v3, Lcom/amap/api/col/s/y1$a;->i:J

    .line 60
    mul-long/2addr v4, v6

    .line 61
    iget-wide v6, p0, Lcom/amap/api/col/s/y1$c;->f:J

    .line 63
    add-long/2addr v4, v6

    .line 64
    iget-object v6, v3, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 66
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 69
    move-result v6

    .line 70
    add-int/2addr v6, v2

    .line 71
    int-to-long v6, v6

    .line 72
    div-long/2addr v4, v6

    .line 73
    iput-wide v4, v3, Lcom/amap/api/col/s/y1$a;->i:J

    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    goto :goto_2

    .line 78
    :cond_0
    :goto_1
    iget-object v3, v3, Lcom/amap/api/col/s/y1$a;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 80
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 83
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    if-nez v2, :cond_3

    .line 88
    sget-object v1, Lcom/amap/api/col/s/l0;->B:Ljava/util/ArrayList;

    .line 90
    new-instance v2, Lcom/amap/api/col/s/y1$a;

    .line 92
    invoke-direct {v2, p0}, Lcom/amap/api/col/s/y1$a;-><init>(Lcom/amap/api/col/s/y1$c;)V

    .line 95
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 98
    :cond_3
    monitor-exit v0

    .line 99
    return-void

    .line 100
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 101
    throw p0
.end method

.method public static declared-synchronized y(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-nez v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    sget-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    sget-object v1, Lcom/amap/api/col/s/l0;->o:Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    throw p0
.end method

.method private static declared-synchronized z(Ljava/lang/String;J)V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/l0;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    if-eqz v1, :cond_3

    .line 8
    sget-object v1, Lcom/amap/api/col/s/l0;->p:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    invoke-virtual {v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    if-nez v1, :cond_1

    .line 21
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    const/16 v2, 0x8

    .line 25
    invoke-direct {v1, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 28
    sput-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_0
    sget-object v1, Lcom/amap/api/col/s/l0;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, p0, v2}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    sget-object v1, Lcom/amap/api/col/s/l0;->g:Landroid/content/Context;

    .line 44
    if-eqz v1, :cond_2

    .line 46
    const-string v2, "open_common"

    .line 48
    invoke-static {v1, v2}, Lcom/amap/api/col/s/k1;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1, p0, p1, p2}, Lcom/amap/api/col/s/k1;->h(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;J)V

    .line 55
    invoke-static {v1}, Lcom/amap/api/col/s/k1;->e(Landroid/content/SharedPreferences$Editor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    :cond_2
    monitor-exit v0

    .line 59
    return-void

    .line 60
    :cond_3
    :goto_1
    monitor-exit v0

    .line 61
    return-void

    .line 62
    :goto_2
    :try_start_1
    const-string p1, "at"

    .line 64
    const-string p2, "ucut"

    .line 66
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/f1;->e(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 69
    monitor-exit v0

    .line 70
    return-void

    .line 71
    :catchall_1
    move-exception p0

    .line 72
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 73
    throw p0
.end method
