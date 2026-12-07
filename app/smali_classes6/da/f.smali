.class public final Lda/f;
.super Ljava/lang/Object;
.source "UpdateCurrentLocationUseCase_Factory.java"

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
        "Lda/e;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/base/v0;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/freetrial/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "contextProvider",
            "locationHelperProvider",
            "userRoleUseCaseProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/base/v0;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/freetrial/h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lda/f;->a:Ldagger/internal/t;

    .line 6
    iput-object p2, p0, Lda/f;->b:Ldagger/internal/t;

    .line 8
    iput-object p3, p0, Lda/f;->c:Ldagger/internal/t;

    .line 10
    return-void
.end method

.method public static a(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)Lda/f;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "contextProvider",
            "locationHelperProvider",
            "userRoleUseCaseProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Landroid/content/Context;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/base/v0;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/freetrial/h;",
            ">;)",
            "Lda/f;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lda/f;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lda/f;-><init>(Ldagger/internal/t;Ldagger/internal/t;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;Lcom/sand/airdroidkid/common/freetrial/h;)Lda/e;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "locationHelper",
            "userRoleUseCase"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lda/e;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lda/e;-><init>(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;Lcom/sand/airdroidkid/common/freetrial/h;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lda/e;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lda/f;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    iget-object v1, p0, Lda/f;->b:Ldagger/internal/t;

    .line 11
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/sand/airdroidkids/base/v0;

    .line 17
    iget-object v2, p0, Lda/f;->c:Ldagger/internal/t;

    .line 19
    invoke-interface {v2}, Lwb/c;->get()Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/sand/airdroidkid/common/freetrial/h;

    .line 25
    new-instance v3, Lda/e;

    .line 27
    invoke-direct {v3, v0, v1, v2}, Lda/e;-><init>(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;Lcom/sand/airdroidkid/common/freetrial/h;)V

    .line 30
    return-object v3
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lda/f;->b()Lda/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
