.class public final Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;
.super Ljava/lang/Object;
.source "FirebaseSessionsRegistrar.kt"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J=\u0010\u0008\u001a0\u0012,\u0012*\u0012\u000e\u0008\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\u0008\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;",
        "Lcom/google/firebase/components/ComponentRegistrar;",
        "<init>",
        "()V",
        "",
        "Lcom/google/firebase/components/c;",
        "",
        "kotlin.jvm.PlatformType",
        "getComponents",
        "()Ljava/util/List;",
        "Companion",
        "a",
        "com.google.firebase-firebase-sessions"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final LIBRARY_NAME:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final backgroundDispatcher:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lkotlinx/coroutines/m0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final blockingDispatcher:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lkotlinx/coroutines/m0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final firebaseApp:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lcom/google/firebase/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final firebaseInstallationsApi:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lcom/google/firebase/installations/k;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final sessionLifecycleServiceBinder:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lcom/google/firebase/sessions/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final sessionsSettings:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lcom/google/firebase/sessions/settings/f;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final transportFactory:Lcom/google/firebase/components/a0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/components/a0<",
            "Lcom/google/android/datatransport/m;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "fire-sessions"

    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->LIBRARY_NAME:Ljava/lang/String;

    .line 1
    new-instance v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->Companion:Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$a;

    .line 8
    const-class v0, Lcom/google/firebase/g;

    .line 10
    invoke-static {v0}, Lcom/google/firebase/components/a0;->b(Ljava/lang/Class;)Lcom/google/firebase/components/a0;

    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 16
    const-class v0, Lcom/google/firebase/installations/k;

    .line 18
    invoke-static {v0}, Lcom/google/firebase/components/a0;->b(Ljava/lang/Class;)Lcom/google/firebase/components/a0;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lcom/google/firebase/components/a0;

    .line 24
    new-instance v0, Lcom/google/firebase/components/a0;

    .line 26
    const-class v1, Le6/a;

    .line 28
    const-class v2, Lkotlinx/coroutines/m0;

    .line 30
    invoke-direct {v0, v1, v2}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 33
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lcom/google/firebase/components/a0;

    .line 35
    new-instance v0, Lcom/google/firebase/components/a0;

    .line 37
    const-class v1, Le6/b;

    .line 39
    invoke-direct {v0, v1, v2}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 42
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->blockingDispatcher:Lcom/google/firebase/components/a0;

    .line 44
    const-class v0, Lcom/google/android/datatransport/m;

    .line 46
    invoke-static {v0}, Lcom/google/firebase/components/a0;->b(Ljava/lang/Class;)Lcom/google/firebase/components/a0;

    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->transportFactory:Lcom/google/firebase/components/a0;

    .line 52
    const-class v0, Lcom/google/firebase/sessions/settings/f;

    .line 54
    invoke-static {v0}, Lcom/google/firebase/components/a0;->b(Ljava/lang/Class;)Lcom/google/firebase/components/a0;

    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lcom/google/firebase/components/a0;

    .line 60
    const-class v0, Lcom/google/firebase/sessions/k0;

    .line 62
    invoke-static {v0}, Lcom/google/firebase/components/a0;->b(Ljava/lang/Class;)Lcom/google/firebase/components/a0;

    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionLifecycleServiceBinder:Lcom/google/firebase/components/a0;

    .line 68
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

.method public static synthetic a(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/z;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$4(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/z;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/k0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$5(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/k0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/settings/f;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$3(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/settings/f;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/e0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$2(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/e0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$1(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/l;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->getComponents$lambda$0(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/l;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getComponents$lambda$0(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/l;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/sessions/l;

    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 5
    invoke-interface {p0, v1}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "container[firebaseApp]"

    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    check-cast v1, Lcom/google/firebase/g;

    .line 16
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lcom/google/firebase/components/a0;

    .line 18
    invoke-interface {p0, v2}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    const-string v3, "container[sessionsSettings]"

    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    check-cast v2, Lcom/google/firebase/sessions/settings/f;

    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lcom/google/firebase/components/a0;

    .line 31
    invoke-interface {p0, v3}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    const-string v4, "container[backgroundDispatcher]"

    .line 37
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    check-cast v3, Lkotlin/coroutines/CoroutineContext;

    .line 42
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionLifecycleServiceBinder:Lcom/google/firebase/components/a0;

    .line 44
    invoke-interface {p0, v4}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 47
    move-result-object p0

    .line 48
    const-string v4, "container[sessionLifecycleServiceBinder]"

    .line 50
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    check-cast p0, Lcom/google/firebase/sessions/k0;

    .line 55
    invoke-direct {v0, v1, v2, v3, p0}, Lcom/google/firebase/sessions/l;-><init>(Lcom/google/firebase/g;Lcom/google/firebase/sessions/settings/f;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/sessions/k0;)V

    .line 58
    return-object v0
.end method

.method private static final getComponents$lambda$1(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/g0;
    .locals 3

    .prologue
    .line 1
    new-instance p0, Lcom/google/firebase/sessions/g0;

    .line 3
    sget-object v0, Lcom/google/firebase/sessions/o0;->a:Lcom/google/firebase/sessions/o0;

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x2

    .line 7
    invoke-direct {p0, v0, v1, v2, v1}, Lcom/google/firebase/sessions/g0;-><init>(Lcom/google/firebase/sessions/n0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    return-object p0
.end method

.method private static final getComponents$lambda$2(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/e0;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/sessions/f0;

    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 5
    invoke-interface {p0, v1}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "container[firebaseApp]"

    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    check-cast v1, Lcom/google/firebase/g;

    .line 16
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lcom/google/firebase/components/a0;

    .line 18
    invoke-interface {p0, v2}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    const-string v3, "container[firebaseInstallationsApi]"

    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    check-cast v2, Lcom/google/firebase/installations/k;

    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lcom/google/firebase/components/a0;

    .line 31
    invoke-interface {p0, v3}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    const-string v4, "container[sessionsSettings]"

    .line 37
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    check-cast v3, Lcom/google/firebase/sessions/settings/f;

    .line 42
    new-instance v4, Lcom/google/firebase/sessions/h;

    .line 44
    sget-object v5, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->transportFactory:Lcom/google/firebase/components/a0;

    .line 46
    invoke-interface {p0, v5}, Lcom/google/firebase/components/d;->f(Lcom/google/firebase/components/a0;)Lr6/b;

    .line 49
    move-result-object v5

    .line 50
    const-string v6, "container.getProvider(transportFactory)"

    .line 52
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    invoke-direct {v4, v5}, Lcom/google/firebase/sessions/h;-><init>(Lr6/b;)V

    .line 58
    sget-object v5, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lcom/google/firebase/components/a0;

    .line 60
    invoke-interface {p0, v5}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 63
    move-result-object p0

    .line 64
    const-string v5, "container[backgroundDispatcher]"

    .line 66
    invoke-static {p0, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    move-object v5, p0

    .line 70
    check-cast v5, Lkotlin/coroutines/CoroutineContext;

    .line 72
    invoke-direct/range {v0 .. v5}, Lcom/google/firebase/sessions/f0;-><init>(Lcom/google/firebase/g;Lcom/google/firebase/installations/k;Lcom/google/firebase/sessions/settings/f;Lcom/google/firebase/sessions/i;Lkotlin/coroutines/CoroutineContext;)V

    .line 75
    return-object v0
.end method

.method private static final getComponents$lambda$3(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/settings/f;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/sessions/settings/f;

    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 5
    invoke-interface {p0, v1}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "container[firebaseApp]"

    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    check-cast v1, Lcom/google/firebase/g;

    .line 16
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->blockingDispatcher:Lcom/google/firebase/components/a0;

    .line 18
    invoke-interface {p0, v2}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    const-string v3, "container[blockingDispatcher]"

    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    check-cast v2, Lkotlin/coroutines/CoroutineContext;

    .line 29
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lcom/google/firebase/components/a0;

    .line 31
    invoke-interface {p0, v3}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    const-string v4, "container[backgroundDispatcher]"

    .line 37
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    check-cast v3, Lkotlin/coroutines/CoroutineContext;

    .line 42
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lcom/google/firebase/components/a0;

    .line 44
    invoke-interface {p0, v4}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 47
    move-result-object p0

    .line 48
    const-string v4, "container[firebaseInstallationsApi]"

    .line 50
    invoke-static {p0, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    check-cast p0, Lcom/google/firebase/installations/k;

    .line 55
    invoke-direct {v0, v1, v2, v3, p0}, Lcom/google/firebase/sessions/settings/f;-><init>(Lcom/google/firebase/g;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/k;)V

    .line 58
    return-object v0
.end method

.method private static final getComponents$lambda$4(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/z;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/sessions/a0;

    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 5
    invoke-interface {p0, v1}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/google/firebase/g;

    .line 11
    invoke-virtual {v1}, Lcom/google/firebase/g;->n()Landroid/content/Context;

    .line 14
    move-result-object v1

    .line 15
    const-string v2, "container[firebaseApp].applicationContext"

    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lcom/google/firebase/components/a0;

    .line 22
    invoke-interface {p0, v2}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 25
    move-result-object p0

    .line 26
    const-string v2, "container[backgroundDispatcher]"

    .line 28
    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    check-cast p0, Lkotlin/coroutines/CoroutineContext;

    .line 33
    invoke-direct {v0, v1, p0}, Lcom/google/firebase/sessions/a0;-><init>(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V

    .line 36
    return-object v0
.end method

.method private static final getComponents$lambda$5(Lcom/google/firebase/components/d;)Lcom/google/firebase/sessions/k0;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/sessions/l0;

    .line 3
    sget-object v1, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 5
    invoke-interface {p0, v1}, Lcom/google/firebase/components/d;->i(Lcom/google/firebase/components/a0;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    const-string v1, "container[firebaseApp]"

    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    check-cast p0, Lcom/google/firebase/g;

    .line 16
    invoke-direct {v0, p0}, Lcom/google/firebase/sessions/l0;-><init>(Lcom/google/firebase/g;)V

    .line 19
    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/components/c<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/google/firebase/sessions/l;

    .line 3
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "fire-sessions"

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 12
    sget-object v2, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseApp:Lcom/google/firebase/components/a0;

    .line 14
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 21
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionsSettings:Lcom/google/firebase/components/a0;

    .line 23
    invoke-static {v3}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v0, v4}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 30
    sget-object v4, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->backgroundDispatcher:Lcom/google/firebase/components/a0;

    .line 32
    invoke-static {v4}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 39
    sget-object v5, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->sessionLifecycleServiceBinder:Lcom/google/firebase/components/a0;

    .line 41
    invoke-static {v5}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 44
    move-result-object v5

    .line 45
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 48
    new-instance v5, Lcom/google/firebase/sessions/n;

    .line 50
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 53
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 56
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->e()Lcom/google/firebase/components/c$b;

    .line 59
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 62
    move-result-object v6

    .line 63
    const-class v0, Lcom/google/firebase/sessions/g0;

    .line 65
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 68
    move-result-object v0

    .line 69
    const-string v5, "session-generator"

    .line 71
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 74
    new-instance v5, Lcom/google/firebase/sessions/o;

    .line 76
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 79
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 82
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 85
    move-result-object v7

    .line 86
    const-class v0, Lcom/google/firebase/sessions/e0;

    .line 88
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 91
    move-result-object v0

    .line 92
    const-string v5, "session-publisher"

    .line 94
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 97
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v0, v5}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 104
    sget-object v5, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->firebaseInstallationsApi:Lcom/google/firebase/components/a0;

    .line 106
    invoke-static {v5}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 109
    move-result-object v8

    .line 110
    invoke-virtual {v0, v8}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 113
    invoke-static {v3}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 120
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->transportFactory:Lcom/google/firebase/components/a0;

    .line 122
    invoke-static {v3}, Lcom/google/firebase/components/q;->n(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 129
    invoke-static {v4}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 136
    new-instance v3, Lcom/google/firebase/sessions/p;

    .line 138
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 141
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 144
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 147
    move-result-object v8

    .line 148
    const-class v0, Lcom/google/firebase/sessions/settings/f;

    .line 150
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 153
    move-result-object v0

    .line 154
    const-string v3, "sessions-settings"

    .line 156
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 159
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 166
    sget-object v3, Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;->blockingDispatcher:Lcom/google/firebase/components/a0;

    .line 168
    invoke-static {v3}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 175
    invoke-static {v4}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 178
    move-result-object v3

    .line 179
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 182
    invoke-static {v5}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 185
    move-result-object v3

    .line 186
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 189
    new-instance v3, Lcom/google/firebase/sessions/q;

    .line 191
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 194
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 197
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 200
    move-result-object v9

    .line 201
    const-class v0, Lcom/google/firebase/sessions/z;

    .line 203
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 206
    move-result-object v0

    .line 207
    const-string v3, "sessions-datastore"

    .line 209
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 212
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 215
    move-result-object v3

    .line 216
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 219
    invoke-static {v4}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 222
    move-result-object v3

    .line 223
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 226
    new-instance v3, Lcom/google/firebase/sessions/r;

    .line 228
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 231
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 234
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 237
    move-result-object v10

    .line 238
    const-class v0, Lcom/google/firebase/sessions/k0;

    .line 240
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 243
    move-result-object v0

    .line 244
    const-string v3, "sessions-service-binder"

    .line 246
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 249
    invoke-static {v2}, Lcom/google/firebase/components/q;->l(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 256
    new-instance v2, Lcom/google/firebase/sessions/s;

    .line 258
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 261
    invoke-virtual {v0, v2}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 264
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 267
    move-result-object v11

    .line 268
    const-string v0, "2.0.3"

    .line 270
    invoke-static {v1, v0}, Lcom/google/firebase/platforminfo/h;->b(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/components/c;

    .line 273
    move-result-object v12

    .line 274
    filled-new-array/range {v6 .. v12}, [Lcom/google/firebase/components/c;

    .line 277
    move-result-object v0

    .line 278
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 281
    move-result-object v0

    .line 282
    return-object v0
.end method
