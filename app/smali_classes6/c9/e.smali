.class public final Lc9/e;
.super Ljava/lang/Object;
.source "ConfigModule_ProvideBaseUrlsFactory.java"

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
        "Lcom/sand/airdroidkid/common/configs/urls/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lc9/c;

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/configs/urls/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lc9/c;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "module",
            "domainProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc9/c;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/configs/urls/c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lc9/e;->a:Lc9/c;

    .line 6
    iput-object p2, p0, Lc9/e;->b:Ldagger/internal/t;

    .line 8
    return-void
.end method

.method public static a(Lc9/c;Ldagger/internal/t;)Lc9/e;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "module",
            "domainProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc9/c;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkid/common/configs/urls/c;",
            ">;)",
            "Lc9/e;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lc9/e;

    .line 3
    invoke-direct {v0, p0, p1}, Lc9/e;-><init>(Lc9/c;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lc9/c;Lcom/sand/airdroidkid/common/configs/urls/c;)Lcom/sand/airdroidkid/common/configs/urls/a;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "instance",
            "domainProvider"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lc9/c;->b(Lcom/sand/airdroidkid/common/configs/urls/c;)Lcom/sand/airdroidkid/common/configs/urls/a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public b()Lcom/sand/airdroidkid/common/configs/urls/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lc9/e;->a:Lc9/c;

    .line 3
    iget-object v1, p0, Lc9/e;->b:Ldagger/internal/t;

    .line 5
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/sand/airdroidkid/common/configs/urls/c;

    .line 11
    invoke-virtual {v0, v1}, Lc9/c;->b(Lcom/sand/airdroidkid/common/configs/urls/c;)Lcom/sand/airdroidkid/common/configs/urls/a;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lc9/e;->b()Lcom/sand/airdroidkid/common/configs/urls/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
