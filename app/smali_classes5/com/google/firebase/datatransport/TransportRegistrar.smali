.class public Lcom/google/firebase/datatransport/TransportRegistrar;
.super Ljava/lang/Object;
.source "TransportRegistrar.java"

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

    const-string v0, "fire-transport"

    sput-object v0, Lcom/google/firebase/datatransport/TransportRegistrar;->LIBRARY_NAME:Ljava/lang/String;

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

.method public static synthetic a(Lcom/google/firebase/components/d;)Lcom/google/android/datatransport/m;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroid/content/Context;

    .line 3
    invoke-interface {p0, v0}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 9
    invoke-static {p0}, Lcom/google/android/datatransport/runtime/x;->f(Landroid/content/Context;)V

    .line 12
    invoke-static {}, Lcom/google/android/datatransport/runtime/x;->c()Lcom/google/android/datatransport/runtime/x;

    .line 15
    move-result-object p0

    .line 16
    sget-object v0, Lcom/google/android/datatransport/cct/a;->j:Lcom/google/android/datatransport/cct/a;

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/android/datatransport/runtime/x;->g(Lcom/google/android/datatransport/runtime/h;)Lcom/google/android/datatransport/m;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static synthetic b(Lcom/google/firebase/components/d;)Lcom/google/android/datatransport/m;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroid/content/Context;

    .line 3
    invoke-interface {p0, v0}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 9
    invoke-static {p0}, Lcom/google/android/datatransport/runtime/x;->f(Landroid/content/Context;)V

    .line 12
    invoke-static {}, Lcom/google/android/datatransport/runtime/x;->c()Lcom/google/android/datatransport/runtime/x;

    .line 15
    move-result-object p0

    .line 16
    sget-object v0, Lcom/google/android/datatransport/cct/a;->k:Lcom/google/android/datatransport/cct/a;

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/android/datatransport/runtime/x;->g(Lcom/google/android/datatransport/runtime/h;)Lcom/google/android/datatransport/m;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static synthetic c(Lcom/google/firebase/components/d;)Lcom/google/android/datatransport/m;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroid/content/Context;

    .line 3
    invoke-interface {p0, v0}, Lcom/google/firebase/components/d;->get(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/Context;

    .line 9
    invoke-static {p0}, Lcom/google/android/datatransport/runtime/x;->f(Landroid/content/Context;)V

    .line 12
    invoke-static {}, Lcom/google/android/datatransport/runtime/x;->c()Lcom/google/android/datatransport/runtime/x;

    .line 15
    move-result-object p0

    .line 16
    sget-object v0, Lcom/google/android/datatransport/cct/a;->k:Lcom/google/android/datatransport/cct/a;

    .line 18
    invoke-virtual {p0, v0}, Lcom/google/android/datatransport/runtime/x;->g(Lcom/google/android/datatransport/runtime/h;)Lcom/google/android/datatransport/m;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 7
    .annotation build Landroidx/annotation/o0;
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
    const-class v0, Lcom/google/android/datatransport/m;

    .line 3
    invoke-static {v0}, Lcom/google/firebase/components/c;->h(Ljava/lang/Class;)Lcom/google/firebase/components/c$b;

    .line 6
    move-result-object v1

    .line 7
    const-string v2, "fire-transport"

    .line 9
    invoke-virtual {v1, v2}, Lcom/google/firebase/components/c$b;->h(Ljava/lang/String;)Lcom/google/firebase/components/c$b;

    .line 12
    const-class v3, Landroid/content/Context;

    .line 14
    invoke-static {v3}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v1, v4}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 21
    new-instance v4, Lj6/e;

    .line 23
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 26
    invoke-virtual {v1, v4}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 29
    invoke-virtual {v1}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 32
    move-result-object v1

    .line 33
    new-instance v4, Lcom/google/firebase/components/a0;

    .line 35
    const-class v5, Lj6/b;

    .line 37
    invoke-direct {v4, v5, v0}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 40
    invoke-static {v4}, Lcom/google/firebase/components/c;->f(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/c$b;

    .line 43
    move-result-object v4

    .line 44
    invoke-static {v3}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v4, v5}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 51
    new-instance v5, Lj6/f;

    .line 53
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 56
    invoke-virtual {v4, v5}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 59
    invoke-virtual {v4}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 62
    move-result-object v4

    .line 63
    new-instance v5, Lcom/google/firebase/components/a0;

    .line 65
    const-class v6, Lj6/d;

    .line 67
    invoke-direct {v5, v6, v0}, Lcom/google/firebase/components/a0;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 70
    invoke-static {v5}, Lcom/google/firebase/components/c;->f(Lcom/google/firebase/components/a0;)Lcom/google/firebase/components/c$b;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {v3}, Lcom/google/firebase/components/q;->m(Ljava/lang/Class;)Lcom/google/firebase/components/q;

    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->b(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/c$b;

    .line 81
    new-instance v3, Lj6/g;

    .line 83
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 86
    invoke-virtual {v0, v3}, Lcom/google/firebase/components/c$b;->f(Lcom/google/firebase/components/g;)Lcom/google/firebase/components/c$b;

    .line 89
    invoke-virtual {v0}, Lcom/google/firebase/components/c$b;->d()Lcom/google/firebase/components/c;

    .line 92
    move-result-object v0

    .line 93
    const-string v3, "19.0.0"

    .line 95
    invoke-static {v2, v3}, Lcom/google/firebase/platforminfo/h;->b(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/components/c;

    .line 98
    move-result-object v2

    .line 99
    filled-new-array {v1, v4, v0, v2}, [Lcom/google/firebase/components/c;

    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 106
    move-result-object v0

    .line 107
    return-object v0
.end method
