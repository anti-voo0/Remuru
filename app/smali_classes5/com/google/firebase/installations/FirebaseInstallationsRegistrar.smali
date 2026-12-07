.class public Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;
.super Ljava/lang/Object;
.source "FirebaseInstallationsRegistrar.java"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# static fields
.field private static final LIBRARY_NAME:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "fire-installations"

    sput-object v0, Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;->LIBRARY_NAME:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Lcom/google/firebase/components/d;)Lcom/google/firebase/installations/k;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/installations/j;

    .line 3
    const-class v1, Lcom/google/firebase/g;

    .line 5
    invoke-interface {p0, v1}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/google/firebase/g;

    .line 11
    const-class v2, Lcom/google/firebase/heartbeatinfo/j;

    .line 13
    invoke-interface {p0, v2}, Lcom/google/firebase/components/d;->d(Ljava/lang/Class;)Lr6/b;

    .line 16
    move-result-object v2

    .line 17
    new-instance v3, Lcom/google/firebase/components/a0;

    .line 19
    const-class v4, Le6/a;

    .line 21
    const-class v5, Ljava/util/concurrent/ExecutorService;

    .line 23
    invoke-direct {v3, v4, v5}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 26
    invoke-interface {p0, v3}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/util/concurrent/ExecutorService;

    .line 32
    new-instance v4, Lcom/google/firebase/components/a0;

    .line 34
    const-class v5, Le6/b;

    .line 36
    const-class v6, Ljava/util/concurrent/Executor;

    .line 38
    invoke-direct {v4, v5, v6}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 41
    invoke-interface {p0, v4}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Ljava/util/concurrent/Executor;

    .line 47
    invoke-static {p0}, Lcom/google/firebase/concurrent/y;->h(Ljava/util/concurrent/Executor;)Ljava/util/concurrent/Executor;

    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v0, v1, v2, v3, p0}, Lcom/google/firebase/installations/j;-><init>(Lcom/google/firebase/g;Lr6/b;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/Executor;)V

    .line 54
    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/components/c<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/firebase/installations/k;

    .line 3
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "fire-installations"

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 12
    const-class v2, Lcom/google/firebase/g;

    .line 14
    invoke-static {v2}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 21
    const-class v2, Lcom/google/firebase/heartbeatinfo/j;

    .line 23
    invoke-static {v2}, Lcom/google/firebase/components/q;->k(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 30
    new-instance v2, Lcom/google/firebase/components/a0;

    .line 32
    const-class v3, Le6/a;

    .line 34
    const-class v4, Ljava/util/concurrent/ExecutorService;

    .line 36
    invoke-direct {v2, v3, v4}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 39
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 46
    new-instance v2, Lcom/google/firebase/components/a0;

    .line 48
    const-class v3, Le6/b;

    .line 50
    const-class v4, Ljava/util/concurrent/Executor;

    .line 52
    invoke-direct {v2, v3, v4}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 55
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 62
    new-instance v2, Lcom/google/firebase/installations/l;

    .line 64
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 67
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 70
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {}, Lcom/google/firebase/heartbeatinfo/i;->a()Lcom/google/firebase/components/c;

    .line 77
    move-result-object v2

    .line 78
    const-string v3, "18.0.0"

    .line 80
    invoke-static {v1, v3}, Lcom/google/firebase/platforminfo/h;->b(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/components/c;

    .line 83
    move-result-object v1

    .line 84
    filled-new-array {v0, v2, v1}, [Lcom/google/firebase/components/c;

    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method
