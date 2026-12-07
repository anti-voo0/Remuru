.class public final Lma/c;
.super Ljava/lang/Object;
.source "ForwardServiceModule_ProvideAcceptorFactory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
    value = {
        "javax.inject.Named"
    }
.end annotation

.annotation build Ldagger/internal/x;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lcom/sand/server/http/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lma/b;

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/server/http/f;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/servers/forward/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lma/b;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "module",
            "contextProvider",
            "factoryProvider",
            "authorizerProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lma/b;",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/server/http/f;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/servers/forward/b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lma/c;->a:Lma/b;

    .line 6
    iput-object p2, p0, Lma/c;->b:Ldagger/internal/t;

    .line 8
    iput-object p3, p0, Lma/c;->c:Ldagger/internal/t;

    .line 10
    iput-object p4, p0, Lma/c;->d:Ldagger/internal/t;

    .line 12
    return-void
.end method

.method public static a(Lma/b;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)Lma/c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "module",
            "contextProvider",
            "factoryProvider",
            "authorizerProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lma/b;",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/server/http/f;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/servers/forward/b;",
            ">;)",
            "Lma/c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lma/c;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lma/c;-><init>(Lma/b;Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lma/b;Landroid/content/Context;Lcom/sand/server/http/f;Lcom/sand/airdroidkid/common/servers/forward/b;)Lcom/sand/server/http/a;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "instance",
            "context",
            "factory",
            "authorizer"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lma/b;->b(Landroid/content/Context;Lcom/sand/server/http/f;Lcom/sand/airdroidkid/common/servers/forward/b;)Lcom/sand/server/http/a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public b()Lcom/sand/server/http/a;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lma/c;->a:Lma/b;

    .line 3
    iget-object v1, p0, Lma/c;->b:Ldagger/internal/t;

    .line 5
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/content/Context;

    .line 11
    iget-object v2, p0, Lma/c;->c:Ldagger/internal/t;

    .line 13
    invoke-interface {v2}, Lwb/c;->get()Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lcom/sand/server/http/f;

    .line 19
    iget-object v3, p0, Lma/c;->d:Ldagger/internal/t;

    .line 21
    invoke-interface {v3}, Lwb/c;->get()Ljava/lang/Object;

    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/sand/airdroidkid/common/servers/forward/b;

    .line 27
    invoke-virtual {v0, v1, v2, v3}, Lma/b;->b(Landroid/content/Context;Lcom/sand/server/http/f;Lcom/sand/airdroidkid/common/servers/forward/b;)Lcom/sand/server/http/a;

    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lma/c;->b()Lcom/sand/server/http/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
