.class public Lcom/google/firebase/crashlytics/internal/common/t;
.super Ljava/lang/Object;
.source "CrashlyticsCore.java"


# static fields
.field private static final A:Ljava/lang/String;

.field static final B:Ljava/lang/String;

.field private static final s:Ljava/lang/String;

.field static final t:I = 0x400

.field static final u:I = 0xa

.field static final v:Ljava/lang/String;

.field static final w:Z = true

.field static final x:I = 0x3

.field private static final y:Ljava/lang/String;

.field private static final z:Ljava/lang/String;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/google/firebase/g;

.field private final c:Lcom/google/firebase/crashlytics/internal/common/a0;

.field private final d:Lcom/google/firebase/crashlytics/internal/common/k0;

.field private final e:J

.field private f:Lcom/google/firebase/crashlytics/internal/common/u;

.field private g:Lcom/google/firebase/crashlytics/internal/common/u;

.field private h:Z

.field private i:Lcom/google/firebase/crashlytics/internal/common/r;

.field private final j:Lcom/google/firebase/crashlytics/internal/common/f0;

.field private final k:Lcom/google/firebase/crashlytics/internal/persistence/g;

.field public final l:Lf6/b;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private final m:Lcom/google/firebase/crashlytics/internal/analytics/a;

.field private final n:Ljava/util/concurrent/ExecutorService;

.field private final o:Lcom/google/firebase/crashlytics/internal/common/p;

.field private final p:Lcom/google/firebase/crashlytics/internal/common/o;

.field private final q:Lcom/google/firebase/crashlytics/internal/a;

.field private final r:Lcom/google/firebase/crashlytics/internal/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "initialization_marker"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/t;->A:Ljava/lang/String;

    const-string v0, "crash_marker"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/t;->B:Ljava/lang/String;

    const-string v0, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app\'s build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/t;->s:Ljava/lang/String;

    const-string v0, "com.crashlytics.RequireBuildId"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/t;->v:Ljava/lang/String;

    const-string v0, "com.crashlytics.on-demand.recorded-exceptions"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/t;->y:Ljava/lang/String;

    const-string v0, "com.crashlytics.on-demand.dropped-exceptions"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/common/t;->z:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/google/firebase/g;Lcom/google/firebase/crashlytics/internal/common/f0;Lcom/google/firebase/crashlytics/internal/a;Lcom/google/firebase/crashlytics/internal/common/a0;Lf6/b;Lcom/google/firebase/crashlytics/internal/analytics/a;Lcom/google/firebase/crashlytics/internal/persistence/g;Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/crashlytics/internal/common/o;Lcom/google/firebase/crashlytics/internal/l;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->b:Lcom/google/firebase/g;

    .line 6
    iput-object p4, p0, Lcom/google/firebase/crashlytics/internal/common/t;->c:Lcom/google/firebase/crashlytics/internal/common/a0;

    .line 8
    invoke-virtual {p1}, Lcom/google/firebase/g;->n()Landroid/content/Context;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->a:Landroid/content/Context;

    .line 14
    iput-object p2, p0, Lcom/google/firebase/crashlytics/internal/common/t;->j:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 16
    iput-object p3, p0, Lcom/google/firebase/crashlytics/internal/common/t;->q:Lcom/google/firebase/crashlytics/internal/a;

    .line 18
    iput-object p5, p0, Lcom/google/firebase/crashlytics/internal/common/t;->l:Lf6/b;

    .line 20
    iput-object p6, p0, Lcom/google/firebase/crashlytics/internal/common/t;->m:Lcom/google/firebase/crashlytics/internal/analytics/a;

    .line 22
    iput-object p8, p0, Lcom/google/firebase/crashlytics/internal/common/t;->n:Ljava/util/concurrent/ExecutorService;

    .line 24
    iput-object p7, p0, Lcom/google/firebase/crashlytics/internal/common/t;->k:Lcom/google/firebase/crashlytics/internal/persistence/g;

    .line 26
    new-instance p1, Lcom/google/firebase/crashlytics/internal/common/p;

    .line 28
    invoke-direct {p1, p8}, Lcom/google/firebase/crashlytics/internal/common/p;-><init>(Ljava/util/concurrent/Executor;)V

    .line 31
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->o:Lcom/google/firebase/crashlytics/internal/common/p;

    .line 33
    iput-object p9, p0, Lcom/google/firebase/crashlytics/internal/common/t;->p:Lcom/google/firebase/crashlytics/internal/common/o;

    .line 35
    iput-object p10, p0, Lcom/google/firebase/crashlytics/internal/common/t;->r:Lcom/google/firebase/crashlytics/internal/l;

    .line 37
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 40
    move-result-wide p1

    .line 41
    iput-wide p1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->e:J

    .line 43
    new-instance p1, Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 45
    invoke-direct {p1}, Lcom/google/firebase/crashlytics/internal/common/k0;-><init>()V

    .line 48
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->d:Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 50
    return-void
.end method

.method static synthetic a(Lcom/google/firebase/crashlytics/internal/common/t;Lcom/google/firebase/crashlytics/internal/settings/j;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->i(Lcom/google/firebase/crashlytics/internal/settings/j;)Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic b(Lcom/google/firebase/crashlytics/internal/common/t;)Lcom/google/firebase/crashlytics/internal/common/u;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->f:Lcom/google/firebase/crashlytics/internal/common/u;

    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/google/firebase/crashlytics/internal/common/t;)Lcom/google/firebase/crashlytics/internal/common/r;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    return-object p0
.end method

.method private d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->o:Lcom/google/firebase/crashlytics/internal/common/p;

    .line 3
    new-instance v1, Lcom/google/firebase/crashlytics/internal/common/t$d;

    .line 5
    invoke-direct {v1, p0}, Lcom/google/firebase/crashlytics/internal/common/t$d;-><init>(Lcom/google/firebase/crashlytics/internal/common/t;)V

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/common/p;->h(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/c1;->f(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Boolean;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    iput-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->h:Z

    .line 26
    return-void

    .line 27
    :catch_0
    const/4 v0, 0x0

    .line 28
    iput-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->h:Z

    .line 30
    return-void
.end method

.method private i(Lcom/google/firebase/crashlytics/internal/settings/j;)Lcom/google/android/gms/tasks/Task;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/settings/j;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Collection of crash reports disabled in Crashlytics settings."

    .line 3
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/t;->s()V

    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->l:Lf6/b;

    .line 8
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/s;

    .line 10
    invoke-direct {v2, p0}, Lcom/google/firebase/crashlytics/internal/common/s;-><init>(Lcom/google/firebase/crashlytics/internal/common/t;)V

    .line 13
    invoke-interface {v1, v2}, Lf6/b;->a(Lf6/a;)V

    .line 16
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 18
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/r;->W()V

    .line 21
    invoke-interface {p1}, Lcom/google/firebase/crashlytics/internal/settings/j;->a()Lcom/google/firebase/crashlytics/internal/settings/d;

    .line 24
    move-result-object v1

    .line 25
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/settings/d;->b:Lcom/google/firebase/crashlytics/internal/settings/d$a;

    .line 27
    iget-boolean v1, v1, Lcom/google/firebase/crashlytics/internal/settings/d$a;->a:Z

    .line 29
    if-nez v1, :cond_0

    .line 31
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 38
    new-instance p1, Ljava/lang/RuntimeException;

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 43
    invoke-static {p1}, Lcom/google/android/gms/tasks/Tasks;->forException(Ljava/lang/Exception;)Lcom/google/android/gms/tasks/Task;

    .line 46
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/t;->r()V

    .line 50
    return-object p1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 57
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->B(Lcom/google/firebase/crashlytics/internal/settings/j;)Z

    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_1

    .line 63
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 66
    move-result-object v0

    .line 67
    const-string v1, "Previous sessions could not be finalized."

    .line 69
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/g;->m(Ljava/lang/String;)V

    .line 72
    :cond_1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 74
    invoke-interface {p1}, Lcom/google/firebase/crashlytics/internal/settings/j;->b()Lcom/google/android/gms/tasks/Task;

    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->c0(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    .line 81
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/t;->r()V

    .line 85
    return-object p1

    .line 86
    :goto_0
    :try_start_2
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 89
    move-result-object v0

    .line 90
    const-string v1, "Crashlytics encountered a problem during asynchronous initialization."

    .line 92
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    invoke-static {p1}, Lcom/google/android/gms/tasks/Tasks;->forException(Ljava/lang/Exception;)Lcom/google/android/gms/tasks/Task;

    .line 98
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/t;->r()V

    .line 102
    return-object p1

    .line 103
    :goto_1
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/t;->r()V

    .line 106
    throw p1
.end method

.method private k(Lcom/google/firebase/crashlytics/internal/settings/j;)V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/internal/common/t$b;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/google/firebase/crashlytics/internal/common/t$b;-><init>(Lcom/google/firebase/crashlytics/internal/common/t;Lcom/google/firebase/crashlytics/internal/settings/j;)V

    .line 6
    iget-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->n:Ljava/util/concurrent/ExecutorService;

    .line 8
    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 15
    move-result-object v0

    .line 16
    const-string v1, "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously."

    .line 18
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 21
    :try_start_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    const-wide/16 v1, 0x3

    .line 25
    invoke-interface {p1, v1, v2, v0}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    return-void

    .line 29
    :catch_0
    move-exception p1

    .line 30
    goto :goto_0

    .line 31
    :catch_1
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :catch_2
    move-exception p1

    .line 34
    goto :goto_2

    .line 35
    :goto_0
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 38
    move-result-object v0

    .line 39
    const-string v1, "Crashlytics timed out during initialization."

    .line 41
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 44
    goto :goto_3

    .line 45
    :goto_1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 48
    move-result-object v0

    .line 49
    const-string v1, "Crashlytics encountered a problem during initialization."

    .line 51
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    goto :goto_3

    .line 55
    :goto_2
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 58
    move-result-object v0

    .line 59
    const-string v1, "Crashlytics was interrupted during initialization."

    .line 61
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    :goto_3
    return-void
.end method

.method public static m()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "19.0.3"

    .line 3
    return-object v0
.end method

.method static n(Ljava/lang/String;Z)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 4
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 7
    move-result-object p0

    .line 8
    const-string p1, "Configured not to require a build ID."

    .line 10
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/internal/g;->k(Ljava/lang/String;)V

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_1

    .line 20
    return v0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return p0
.end method


# virtual methods
.method public e()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/r;->o()Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/r;->t()Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->h:Z

    .line 3
    return v0
.end method

.method h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->f:Lcom/google/firebase/crashlytics/internal/common/u;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/u;->c()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(Lcom/google/firebase/crashlytics/internal/settings/j;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/settings/j;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->n:Ljava/util/concurrent/ExecutorService;

    .line 3
    new-instance v1, Lcom/google/firebase/crashlytics/internal/common/t$a;

    .line 5
    invoke-direct {v1, p0, p1}, Lcom/google/firebase/crashlytics/internal/common/t$a;-><init>(Lcom/google/firebase/crashlytics/internal/common/t;Lcom/google/firebase/crashlytics/internal/settings/j;)V

    .line 8
    invoke-static {v0, v1}, Lcom/google/firebase/crashlytics/internal/common/c1;->h(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method l()Lcom/google/firebase/crashlytics/internal/common/r;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    return-object v0
.end method

.method public o(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/google/firebase/crashlytics/internal/common/t;->e:J

    .line 7
    sub-long/2addr v0, v2

    .line 8
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 10
    invoke-virtual {v2, v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->g0(JLjava/lang/String;)V

    .line 13
    return-void
.end method

.method public p(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->f0(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 10
    return-void
.end method

.method public q(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    const-string v2, "Recorded on-demand fatal events: "

    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/common/t;->d:Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 14
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/k0;->b()I

    .line 17
    move-result v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 28
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    const-string v2, "Dropped on-demand fatal events: "

    .line 36
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/common/t;->d:Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 41
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/k0;->a()I

    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 55
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 57
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->d:Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 59
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/k0;->b()I

    .line 62
    move-result v1

    .line 63
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 66
    move-result-object v1

    .line 67
    const-string v2, "com.crashlytics.on-demand.recorded-exceptions"

    .line 69
    invoke-virtual {v0, v2, v1}, Lcom/google/firebase/crashlytics/internal/common/r;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 74
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/t;->d:Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 76
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/k0;->a()I

    .line 79
    move-result v1

    .line 80
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 83
    move-result-object v1

    .line 84
    const-string v2, "com.crashlytics.on-demand.dropped-exceptions"

    .line 86
    invoke-virtual {v0, v2, v1}, Lcom/google/firebase/crashlytics/internal/common/r;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 91
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->R(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 98
    return-void
.end method

.method r()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->o:Lcom/google/firebase/crashlytics/internal/common/p;

    .line 3
    new-instance v1, Lcom/google/firebase/crashlytics/internal/common/t$c;

    .line 5
    invoke-direct {v1, p0}, Lcom/google/firebase/crashlytics/internal/common/t$c;-><init>(Lcom/google/firebase/crashlytics/internal/common/t;)V

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/common/p;->h(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    .line 11
    return-void
.end method

.method s()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->o:Lcom/google/firebase/crashlytics/internal/common/p;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/p;->b()V

    .line 6
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->f:Lcom/google/firebase/crashlytics/internal/common/u;

    .line 8
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/u;->a()Z

    .line 11
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Initialization marker file was created."

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/g;->k(Ljava/lang/String;)V

    .line 20
    return-void
.end method

.method public t(Lcom/google/firebase/crashlytics/internal/common/b;Lcom/google/firebase/crashlytics/internal/settings/j;)Z
    .locals 28

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const/4 v12, 0x0

    .line 4
    iget-object v0, v1, Lcom/google/firebase/crashlytics/internal/common/t;->a:Landroid/content/Context;

    .line 6
    const-string v2, "com.crashlytics.RequireBuildId"

    .line 8
    const/4 v13, 0x1

    .line 9
    invoke-static {v0, v2, v13}, Lcom/google/firebase/crashlytics/internal/common/k;->i(Landroid/content/Context;Ljava/lang/String;Z)Z

    .line 12
    move-result v0

    .line 13
    move-object/from16 v5, p1

    .line 15
    iget-object v2, v5, Lcom/google/firebase/crashlytics/internal/common/b;->b:Ljava/lang/String;

    .line 17
    invoke-static {v2, v0}, Lcom/google/firebase/crashlytics/internal/common/t;->n(Ljava/lang/String;Z)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    new-instance v0, Lcom/google/firebase/crashlytics/internal/common/i;

    .line 25
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->j:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 27
    invoke-direct {v0, v2}, Lcom/google/firebase/crashlytics/internal/common/i;-><init>(Lcom/google/firebase/crashlytics/internal/common/f0;)V

    .line 30
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/i;->toString()Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    :try_start_0
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/u;

    .line 36
    const-string v3, "crash_marker"

    .line 38
    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/t;->k:Lcom/google/firebase/crashlytics/internal/persistence/g;

    .line 40
    invoke-direct {v2, v3, v4}, Lcom/google/firebase/crashlytics/internal/common/u;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/internal/persistence/g;)V

    .line 43
    iput-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->g:Lcom/google/firebase/crashlytics/internal/common/u;

    .line 45
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/u;

    .line 47
    const-string v3, "initialization_marker"

    .line 49
    invoke-direct {v2, v3, v4}, Lcom/google/firebase/crashlytics/internal/common/u;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/internal/persistence/g;)V

    .line 52
    iput-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->f:Lcom/google/firebase/crashlytics/internal/common/u;

    .line 54
    new-instance v7, Lcom/google/firebase/crashlytics/internal/metadata/n;

    .line 56
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->o:Lcom/google/firebase/crashlytics/internal/common/p;

    .line 58
    invoke-direct {v7, v0, v4, v2}, Lcom/google/firebase/crashlytics/internal/metadata/n;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/internal/persistence/g;Lcom/google/firebase/crashlytics/internal/common/p;)V

    .line 61
    new-instance v6, Lcom/google/firebase/crashlytics/internal/metadata/e;

    .line 63
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->k:Lcom/google/firebase/crashlytics/internal/persistence/g;

    .line 65
    invoke-direct {v6, v2}, Lcom/google/firebase/crashlytics/internal/metadata/e;-><init>(Lcom/google/firebase/crashlytics/internal/persistence/g;)V

    .line 68
    new-instance v8, Lh6/a;

    .line 70
    new-instance v2, Lh6/c;

    .line 72
    const/16 v3, 0xa

    .line 74
    invoke-direct {v2, v3}, Lh6/c;-><init>(I)V

    .line 77
    new-array v3, v13, [Lh6/d;

    .line 79
    aput-object v2, v3, v12

    .line 81
    const/16 v2, 0x400

    .line 83
    invoke-direct {v8, v2, v3}, Lh6/a;-><init>(I[Lh6/d;)V

    .line 86
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->r:Lcom/google/firebase/crashlytics/internal/l;

    .line 88
    invoke-virtual {v2, v7}, Lcom/google/firebase/crashlytics/internal/l;->b(Lcom/google/firebase/crashlytics/internal/metadata/n;)V

    .line 91
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->a:Landroid/content/Context;

    .line 93
    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/t;->j:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 95
    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/t;->k:Lcom/google/firebase/crashlytics/internal/persistence/g;

    .line 97
    iget-object v10, v1, Lcom/google/firebase/crashlytics/internal/common/t;->d:Lcom/google/firebase/crashlytics/internal/common/k0;

    .line 99
    iget-object v11, v1, Lcom/google/firebase/crashlytics/internal/common/t;->p:Lcom/google/firebase/crashlytics/internal/common/o;

    .line 101
    move-object/from16 v9, p2

    .line 103
    invoke-static/range {v2 .. v11}, Lcom/google/firebase/crashlytics/internal/common/v0;->m(Landroid/content/Context;Lcom/google/firebase/crashlytics/internal/common/f0;Lcom/google/firebase/crashlytics/internal/persistence/g;Lcom/google/firebase/crashlytics/internal/common/b;Lcom/google/firebase/crashlytics/internal/metadata/e;Lcom/google/firebase/crashlytics/internal/metadata/n;Lh6/d;Lcom/google/firebase/crashlytics/internal/settings/j;Lcom/google/firebase/crashlytics/internal/common/k0;Lcom/google/firebase/crashlytics/internal/common/o;)Lcom/google/firebase/crashlytics/internal/common/v0;

    .line 106
    move-result-object v24

    .line 107
    move-object/from16 v22, v7

    .line 109
    new-instance v14, Lcom/google/firebase/crashlytics/internal/common/r;

    .line 111
    iget-object v15, v1, Lcom/google/firebase/crashlytics/internal/common/t;->a:Landroid/content/Context;

    .line 113
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/t;->o:Lcom/google/firebase/crashlytics/internal/common/p;

    .line 115
    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/t;->j:Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 117
    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/t;->c:Lcom/google/firebase/crashlytics/internal/common/a0;

    .line 119
    iget-object v5, v1, Lcom/google/firebase/crashlytics/internal/common/t;->k:Lcom/google/firebase/crashlytics/internal/persistence/g;

    .line 121
    iget-object v7, v1, Lcom/google/firebase/crashlytics/internal/common/t;->g:Lcom/google/firebase/crashlytics/internal/common/u;

    .line 123
    iget-object v8, v1, Lcom/google/firebase/crashlytics/internal/common/t;->q:Lcom/google/firebase/crashlytics/internal/a;

    .line 125
    iget-object v10, v1, Lcom/google/firebase/crashlytics/internal/common/t;->m:Lcom/google/firebase/crashlytics/internal/analytics/a;

    .line 127
    iget-object v11, v1, Lcom/google/firebase/crashlytics/internal/common/t;->p:Lcom/google/firebase/crashlytics/internal/common/o;

    .line 129
    move-object/from16 v21, p1

    .line 131
    move-object/from16 v16, v2

    .line 133
    move-object/from16 v17, v3

    .line 135
    move-object/from16 v18, v4

    .line 137
    move-object/from16 v19, v5

    .line 139
    move-object/from16 v23, v6

    .line 141
    move-object/from16 v20, v7

    .line 143
    move-object/from16 v25, v8

    .line 145
    move-object/from16 v26, v10

    .line 147
    move-object/from16 v27, v11

    .line 149
    invoke-direct/range {v14 .. v27}, Lcom/google/firebase/crashlytics/internal/common/r;-><init>(Landroid/content/Context;Lcom/google/firebase/crashlytics/internal/common/p;Lcom/google/firebase/crashlytics/internal/common/f0;Lcom/google/firebase/crashlytics/internal/common/a0;Lcom/google/firebase/crashlytics/internal/persistence/g;Lcom/google/firebase/crashlytics/internal/common/u;Lcom/google/firebase/crashlytics/internal/common/b;Lcom/google/firebase/crashlytics/internal/metadata/n;Lcom/google/firebase/crashlytics/internal/metadata/e;Lcom/google/firebase/crashlytics/internal/common/v0;Lcom/google/firebase/crashlytics/internal/a;Lcom/google/firebase/crashlytics/internal/analytics/a;Lcom/google/firebase/crashlytics/internal/common/o;)V

    .line 152
    iput-object v14, v1, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 154
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/t;->h()Z

    .line 157
    move-result v2

    .line 158
    invoke-direct {v1}, Lcom/google/firebase/crashlytics/internal/common/t;->d()V

    .line 161
    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 163
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 166
    move-result-object v4

    .line 167
    invoke-virtual {v3, v0, v4, v9}, Lcom/google/firebase/crashlytics/internal/common/r;->z(Ljava/lang/String;Ljava/lang/Thread$UncaughtExceptionHandler;Lcom/google/firebase/crashlytics/internal/settings/j;)V

    .line 170
    if-eqz v2, :cond_0

    .line 172
    iget-object v0, v1, Lcom/google/firebase/crashlytics/internal/common/t;->a:Landroid/content/Context;

    .line 174
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/k;->d(Landroid/content/Context;)Z

    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_0

    .line 180
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 183
    move-result-object v0

    .line 184
    const-string v2, "Crashlytics did not finish previous background initialization. Initializing synchronously."

    .line 186
    invoke-virtual {v0, v2}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 189
    invoke-direct {v1, v9}, Lcom/google/firebase/crashlytics/internal/common/t;->k(Lcom/google/firebase/crashlytics/internal/settings/j;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 192
    return v12

    .line 193
    :catch_0
    move-exception v0

    .line 194
    goto :goto_0

    .line 195
    :cond_0
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 198
    move-result-object v0

    .line 199
    const-string v2, "Successfully configured exception handler."

    .line 201
    invoke-virtual {v0, v2}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 204
    return v13

    .line 205
    :goto_0
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 208
    move-result-object v2

    .line 209
    const-string v3, "Crashlytics was not started due to an exception during initialization"

    .line 211
    invoke-virtual {v2, v3, v0}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 214
    const/4 v0, 0x0

    .line 215
    iput-object v0, v1, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 217
    return v12

    .line 218
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 220
    const-string v2, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app\'s build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin"

    .line 222
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 225
    throw v0
.end method

.method public u()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/r;->X()Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v(Ljava/lang/Boolean;)V
    .locals 1
    .param p1    # Ljava/lang/Boolean;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->c:Lcom/google/firebase/crashlytics/internal/common/a0;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/a0;->h(Ljava/lang/Boolean;)V

    .line 6
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/r;->Y(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public x(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->Z(Ljava/util/Map;)V

    .line 6
    return-void
.end method

.method public y(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/r;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public z(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/t;->i:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/r;->b0(Ljava/lang/String;)V

    .line 6
    return-void
.end method
