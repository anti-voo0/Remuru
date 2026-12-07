.class public final Lma/b;
.super Ljava/lang/Object;
.source "ForwardServiceModule.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Ldagger/h;
    subcomponents = {
        Lma/a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lma/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0008H\u0017\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00188\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0019\u001a\u0004\u0008\u0016\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Lma/b;",
        "",
        "Lcom/sand/airdroidkid/common/CommonApp;",
        "app",
        "<init>",
        "(Lcom/sand/airdroidkid/common/CommonApp;)V",
        "Lcom/sand/airdroidkid/common/servers/forward/data/g;",
        "handler",
        "Landroid/content/Context;",
        "context",
        "Lcom/sand/module/network/websocket/i;",
        "d",
        "(Lcom/sand/airdroidkid/common/servers/forward/data/g;Landroid/content/Context;)Lcom/sand/module/network/websocket/i;",
        "Lcom/sand/server/http/f;",
        "c",
        "(Landroid/content/Context;)Lcom/sand/server/http/f;",
        "factory",
        "Lcom/sand/airdroidkid/common/servers/forward/b;",
        "authorizer",
        "Lcom/sand/server/http/a;",
        "b",
        "(Landroid/content/Context;Lcom/sand/server/http/f;Lcom/sand/airdroidkid/common/servers/forward/b;)Lcom/sand/server/http/a;",
        "a",
        "Lcom/sand/airdroidkid/common/CommonApp;",
        "Lorg/apache/log4j/Logger;",
        "Lorg/apache/log4j/Logger;",
        "()Lorg/apache/log4j/Logger;",
        "logger",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:Lma/b$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:I = 0x8

.field public static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Lcom/sand/airdroidkid/common/CommonApp;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lorg/apache/log4j/Logger;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "1"

    sput-object v0, Lma/b;->e:Ljava/lang/String;

    const-string v0, "0"

    sput-object v0, Lma/b;->f:Ljava/lang/String;

    .line 1
    new-instance v0, Lma/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lma/b;->c:Lma/b$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/sand/airdroidkid/common/CommonApp;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/CommonApp;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "app"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lma/b;->a:Lcom/sand/airdroidkid/common/CommonApp;

    .line 11
    sget-object p1, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 13
    const-string v0, "ForwardServiceModule"

    .line 15
    invoke-virtual {p1, v0}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lma/b;->b:Lorg/apache/log4j/Logger;

    .line 21
    return-void
.end method


# virtual methods
.method public final a()Lorg/apache/log4j/Logger;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lma/b;->b:Lorg/apache/log4j/Logger;

    .line 3
    return-object v0
.end method

.method public b(Landroid/content/Context;Lcom/sand/server/http/f;Lcom/sand/airdroidkid/common/servers/forward/b;)Lcom/sand/server/http/a;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/sand/server/http/f;
        .annotation build Lqd/l;
        .end annotation

        .annotation runtime Lwb/b;
            value = "forward"
        .end annotation
    .end param
    .param p3    # Lcom/sand/airdroidkid/common/servers/forward/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Ldagger/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "factory"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "authorizer"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Lcom/sand/airdroidkid/common/servers/forward/stream/d;

    .line 18
    invoke-direct {v0}, Lcom/sand/server/http/b;-><init>()V

    .line 21
    invoke-virtual {v0, p1}, Lcom/sand/server/http/b;->v(Landroid/content/Context;)V

    .line 24
    invoke-virtual {v0, p2}, Lcom/sand/server/http/b;->S0(Lib/d;)V

    .line 27
    invoke-virtual {v0, p3}, Lcom/sand/server/http/b;->v0(Ljb/a;)V

    .line 30
    return-object v0
.end method

.method public c(Landroid/content/Context;)Lcom/sand/server/http/f;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Ldagger/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .annotation runtime Lwb/b;
        value = "forward"
    .end annotation

    .annotation runtime Lwb/f;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/sand/airdroidkids/servers/forward/data/processing/a;

    .line 8
    invoke-direct {v0, p1}, Lcom/sand/airdroidkids/servers/forward/data/processing/a;-><init>(Landroid/content/Context;)V

    .line 11
    return-object v0
.end method

.method public final d(Lcom/sand/airdroidkid/common/servers/forward/data/g;Landroid/content/Context;)Lcom/sand/module/network/websocket/i;
    .locals 13
    .param p1    # Lcom/sand/airdroidkid/common/servers/forward/data/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Ldagger/i;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "handler"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "context"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Lcom/sand/common/UrlBuilder;

    .line 13
    sget-object v1, Lcom/sand/airdroidkid/common/components/g;->m:Lcom/sand/airdroidkid/common/components/g;

    .line 15
    invoke-virtual {v1}, Lcom/sand/airdroidkid/common/components/g;->w()Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    const-string v3, "/phone"

    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v0, v2}, Lcom/sand/common/UrlBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    invoke-virtual {v1}, Lcom/sand/airdroidkid/common/components/g;->x()Ljava/lang/String;

    .line 31
    move-result-object v2

    .line 32
    const-string v3, "id"

    .line 34
    invoke-virtual {v0, v3, v2}, Lcom/sand/common/UrlBuilder;->add(Ljava/lang/String;Ljava/lang/String;)Lcom/sand/common/UrlBuilder;

    .line 37
    invoke-virtual {v1}, Lcom/sand/airdroidkid/common/components/g;->u()Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    const-string v2, "token"

    .line 43
    invoke-virtual {v0, v2, v1}, Lcom/sand/common/UrlBuilder;->add(Ljava/lang/String;Ljava/lang/String;)Lcom/sand/common/UrlBuilder;

    .line 46
    sget-object v1, Lcom/sand/airdroidkid/common/components/g2;->m:Lcom/sand/airdroidkid/common/components/g2;

    .line 48
    invoke-virtual {v1}, Lcom/sand/airdroidkid/common/components/g2;->Q()Z

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 54
    const-string v2, "1"

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const-string v2, "0"

    .line 59
    :goto_0
    const-string v3, "heartbeat"

    .line 61
    invoke-virtual {v0, v3, v2}, Lcom/sand/common/UrlBuilder;->add(Ljava/lang/String;Ljava/lang/String;)Lcom/sand/common/UrlBuilder;

    .line 64
    invoke-virtual {v0}, Lcom/sand/common/UrlBuilder;->build()Ljava/lang/String;

    .line 67
    move-result-object v0

    .line 68
    new-instance v2, Lcom/sand/airdroidkid/common/base/k2;

    .line 70
    invoke-direct {v2, p2}, Lcom/sand/airdroidkid/common/base/k2;-><init>(Landroid/content/Context;)V

    .line 73
    sget-object v3, Lcom/sand/airdroidkid/common/d;->a:Lcom/sand/airdroidkid/common/d$a;

    .line 75
    invoke-virtual {v3, p2}, Lcom/sand/airdroidkid/common/d$a;->c(Landroid/content/Context;)Ljava/lang/Integer;

    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 82
    move-result v4

    .line 83
    invoke-virtual {v2}, Lcom/sand/airdroidkid/common/base/k2;->s()Ljava/lang/String;

    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v3, p2}, Lcom/sand/airdroidkid/common/d$a;->a(Landroid/content/Context;)I

    .line 90
    move-result v3

    .line 91
    invoke-static {v0, v4, v2, v3}, Lcom/sand/common/Network;->makeWsString(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v1}, Lcom/sand/airdroidkid/common/components/g2;->I()Z

    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_1

    .line 101
    invoke-static {v0}, Lcom/sand/common/Network;->enableDebug(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    move-result-object v0

    .line 105
    :cond_1
    iget-object v1, p0, Lma/b;->b:Lorg/apache/log4j/Logger;

    .line 107
    new-instance v2, Ljava/lang/StringBuilder;

    .line 109
    const-string v3, "dataforward url: "

    .line 111
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 124
    new-instance v3, Lcom/sand/module/network/websocket/i;

    .line 126
    invoke-static {v0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 129
    move-result-object v4

    .line 130
    const-string v0, "create(...)"

    .line 132
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    const/16 v11, 0x78

    .line 137
    const/4 v12, 0x0

    .line 138
    const/4 v7, 0x0

    .line 139
    const/4 v8, 0x0

    .line 140
    const/4 v9, 0x0

    .line 141
    const/4 v10, 0x0

    .line 142
    move-object v5, p1

    .line 143
    move-object v6, p2

    .line 144
    invoke-direct/range {v3 .. v12}, Lcom/sand/module/network/websocket/i;-><init>(Ljava/net/URI;Lcom/sand/module/network/websocket/l;Landroid/content/Context;Lbb/a;Lya/c;Lcom/sand/module/network/websocket/f;Lcom/sand/module/network/websocket/b;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 147
    return-object v3
.end method
