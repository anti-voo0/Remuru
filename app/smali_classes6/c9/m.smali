.class public final Lc9/m;
.super Ljava/lang/Object;
.source "ViewModelFactory_Factory.java"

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
        "Lc9/l;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/lifecycle/g2;",
            ">;",
            "Lwb/c<",
            "Landroidx/lifecycle/g2;",
            ">;>;>;"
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
            "creatorsProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/lifecycle/g2;",
            ">;",
            "Lwb/c<",
            "Landroidx/lifecycle/g2;",
            ">;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lc9/m;->a:Ldagger/internal/t;

    .line 6
    return-void
.end method

.method public static a(Ldagger/internal/t;)Lc9/m;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "creatorsProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/lifecycle/g2;",
            ">;",
            "Lwb/c<",
            "Landroidx/lifecycle/g2;",
            ">;>;>;)",
            "Lc9/m;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lc9/m;

    .line 3
    invoke-direct {v0, p0}, Lc9/m;-><init>(Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Ljava/util/Map;)Lc9/l;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "creators"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/lifecycle/g2;",
            ">;",
            "Lwb/c<",
            "Landroidx/lifecycle/g2;",
            ">;>;)",
            "Lc9/l;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lc9/l;

    .line 3
    invoke-direct {v0, p0}, Lc9/l;-><init>(Ljava/util/Map;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lc9/l;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lc9/m;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    new-instance v1, Lc9/l;

    .line 11
    invoke-direct {v1, v0}, Lc9/l;-><init>(Ljava/util/Map;)V

    .line 14
    return-object v1
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lc9/m;->b()Lc9/l;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
