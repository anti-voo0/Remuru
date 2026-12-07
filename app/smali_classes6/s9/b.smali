.class public final Ls9/b;
.super Ljava/lang/Object;
.source "LocalServiceState_Factory.java"

# interfaces
.implements Ldagger/internal/h;


# annotations
.annotation build Ldagger/internal/e;
.end annotation

.annotation build Ldagger/internal/w;
.end annotation

.annotation build Ldagger/internal/x;
    value = "javax.inject.Singleton"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ldagger/internal/h<",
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
    iput-object p1, p0, Ls9/b;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static a(Ldagger/internal/t;)Ls9/b;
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
            "Ls9/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ls9/b;

    .line 3
    invoke-direct {v0, p0}, Ls9/b;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c()Ls9/a;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ls9/a;

    .line 3
    invoke-direct {v0}, Ls9/a;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Ls9/a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ls9/a;

    .line 3
    invoke-direct {v0}, Ls9/a;-><init>()V

    .line 6
    iget-object v1, p0, Ls9/b;->a:Ldagger/internal/t;

    .line 8
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lorg/greenrobot/eventbus/c;

    .line 14
    iput-object v1, v0, Ls9/a;->k:Lorg/greenrobot/eventbus/c;

    .line 16
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ls9/b;->b()Ls9/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
