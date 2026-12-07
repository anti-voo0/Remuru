.class public final Ls9/c;
.super Ljava/lang/Object;
.source "LocalServiceState_MembersInjector.java"

# interfaces
.implements Ldagger/g;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/g<",
        "Ls9/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lorg/greenrobot/eventbus/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "mBusProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lorg/greenrobot/eventbus/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ls9/c;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static b(Ldagger/internal/t;)Ldagger/g;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "mBusProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lorg/greenrobot/eventbus/c;",
            ">;)",
            "Ldagger/g<",
            "Ls9/a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ls9/c;

    .line 3
    invoke-direct {v0, p0}, Ls9/c;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Ls9/a;Lorg/greenrobot/eventbus/c;)V
    .locals 0
    .param p1    # Lorg/greenrobot/eventbus/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Ldagger/internal/k;
        value = "com.sand.airdroidkid.common.servers.managers.local.LocalServiceState.mBus"
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "instance",
            "mBus"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Ls9/a;->k:Lorg/greenrobot/eventbus/c;

    .line 3
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "instance"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ls9/a;

    .line 3
    invoke-virtual {p0, p1}, Ls9/c;->d(Ls9/a;)V

    .line 6
    return-void
.end method

.method public d(Ls9/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "instance"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ls9/c;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lorg/greenrobot/eventbus/c;

    .line 9
    iput-object v0, p1, Ls9/a;->k:Lorg/greenrobot/eventbus/c;

    .line 11
    return-void
.end method
