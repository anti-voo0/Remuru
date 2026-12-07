.class public Lcom/google/firebase/messaging/FirebaseMessagingRegistrar;
.super Ljava/lang/Object;
.source "FirebaseMessagingRegistrar.java"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation build Lcom/google/android/gms/common/annotation/KeepForSdk;
.end annotation


# static fields
.field private static final LIBRARY_NAME:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "fire-fcm"

    sput-object v0, Lcom/google/firebase/messaging/FirebaseMessagingRegistrar;->LIBRARY_NAME:Ljava/lang/String;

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

.method public static synthetic a(Lcom/google/firebase/components/a0;Lcom/google/firebase/components/d;)Lcom/google/firebase/messaging/FirebaseMessaging;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 3
    const-class v1, Lcom/google/firebase/g;

    .line 5
    invoke-interface {p1, v1}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/google/firebase/g;

    .line 11
    const-class v2, Lq6/a;

    .line 13
    invoke-interface {p1, v2}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lq6/a;

    .line 19
    const-class v3, Lcom/google/firebase/platforminfo/i;

    .line 21
    invoke-interface {p1, v3}, Lcom/google/firebase/components/d;->d(Ljava/lang/Class;)Lr6/b;

    .line 24
    move-result-object v3

    .line 25
    const-class v4, Lcom/google/firebase/heartbeatinfo/k;

    .line 27
    invoke-interface {p1, v4}, Lcom/google/firebase/components/d;->d(Ljava/lang/Class;)Lr6/b;

    .line 30
    move-result-object v4

    .line 31
    const-class v5, Lcom/google/firebase/installations/k;

    .line 33
    invoke-interface {p1, v5}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lcom/google/firebase/installations/k;

    .line 39
    invoke-interface {p1, p0}, Lcom/google/firebase/components/d;->f(Lcom/google/firebase/components/a0;)Lr6/b;

    .line 42
    move-result-object v6

    .line 43
    const-class p0, Lo6/d;

    .line 45
    invoke-interface {p1, p0}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 48
    move-result-object p0

    .line 49
    move-object v7, p0

    .line 50
    check-cast v7, Lo6/d;

    .line 52
    invoke-direct/range {v0 .. v7}, Lcom/google/firebase/messaging/FirebaseMessaging;-><init>(Lcom/google/firebase/g;Lq6/a;Lr6/b;Lr6/b;Lcom/google/firebase/installations/k;Lr6/b;Lo6/d;)V

    .line 55
    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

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
    new-instance v0, Lcom/google/firebase/components/a0;

    .line 3
    const-class v1, Lj6/d;

    .line 5
    const-class v2, Lcom/google/android/datatransport/m;

    .line 7
    invoke-direct {v0, v1, v2}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 10
    const-class v1, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 12
    invoke-static {v1}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "fire-fcm"

    .line 18
    invoke-virtual {v1, v2}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 21
    const-class v3, Lcom/google/firebase/g;

    .line 23
    invoke-static {v3}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 30
    const-class v3, Lq6/a;

    .line 32
    invoke-static {v3}, Lcom/google/firebase/components/q;->i(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 39
    const-class v3, Lcom/google/firebase/platforminfo/i;

    .line 41
    invoke-static {v3}, Lcom/google/firebase/components/q;->k(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 48
    const-class v3, Lcom/google/firebase/heartbeatinfo/k;

    .line 50
    invoke-static {v3}, Lcom/google/firebase/components/q;->k(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 57
    const-class v3, Lcom/google/firebase/installations/k;

    .line 59
    invoke-static {v3}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 66
    invoke-static {v0}, Lcom/google/firebase/components/q;->j(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/q;

    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 73
    const-class v3, Lo6/d;

    .line 75
    invoke-static {v3}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 82
    new-instance v3, Lcom/google/firebase/messaging/g0;

    .line 84
    invoke-direct {v3, v0}, Lcom/google/firebase/messaging/g0;-><init>(Lcom/google/firebase/components/a0;)V

    .line 87
    invoke-virtual {v1, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 90
    invoke-virtual {v1}, Lcom/google/firebase/components/c$b;->c()Lcom/google/firebase/components/c$b;

    .line 93
    invoke-virtual {v1}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 96
    move-result-object v0

    .line 97
    const-string v1, "24.0.1"

    .line 99
    invoke-static {v2, v1}, Lcom/google/firebase/platforminfo/h;->b(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/components/c;

    .line 102
    move-result-object v1

    .line 103
    filled-new-array {v0, v1}, [Lcom/google/firebase/components/c;

    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 110
    move-result-object v0

    .line 111
    return-object v0
.end method
