.class public final Lma/e;
.super Ljava/lang/Object;
.source "ForwardServiceModule_ProvideWebSocketClientFactory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation build Ldagger/internal/x;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
        "Lcom/sand/module/network/websocket/i;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lma/b;

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/servers/forward/data/g;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lma/b;Ldagger/internal/t;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "module",
            "handlerProvider",
            "contextProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lma/b;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/servers/forward/data/g;",
            ">;",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lma/e;->a:Lma/b;

    .line 6
    iput-object p2, p0, Lma/e;->b:Ldagger/internal/t;

    .line 8
    iput-object p3, p0, Lma/e;->c:Ldagger/internal/t;

    .line 10
    return-void
.end method

.method public static a(Lma/b;Ldagger/internal/t;Ldagger/internal/t;)Lma/e;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "module",
            "handlerProvider",
            "contextProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lma/b;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/servers/forward/data/g;",
            ">;",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;)",
            "Lma/e;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lma/e;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lma/e;-><init>(Lma/b;Ldagger/internal/t;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lma/b;Lcom/sand/airdroidkid/common/servers/forward/data/g;Landroid/content/Context;)Lcom/sand/module/network/websocket/i;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "instance",
            "handler",
            "context"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lma/b;->d(Lcom/sand/airdroidkid/common/servers/forward/data/g;Landroid/content/Context;)Lcom/sand/module/network/websocket/i;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public b()Lcom/sand/module/network/websocket/i;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lma/e;->a:Lma/b;

    .line 3
    iget-object v1, p0, Lma/e;->b:Ldagger/internal/t;

    .line 5
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/sand/airdroidkid/common/servers/forward/data/g;

    .line 11
    iget-object v2, p0, Lma/e;->c:Ldagger/internal/t;

    .line 13
    invoke-interface {v2}, Lwb/c;->get()Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroid/content/Context;

    .line 19
    invoke-virtual {v0, v1, v2}, Lma/b;->d(Lcom/sand/airdroidkid/common/servers/forward/data/g;Landroid/content/Context;)Lcom/sand/module/network/websocket/i;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lma/e;->b()Lcom/sand/module/network/websocket/i;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
