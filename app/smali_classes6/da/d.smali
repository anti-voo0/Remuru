.class public final Lda/d;
.super Ljava/lang/Object;
.source "StartLocationFusedProviderUseCase_Factory.java"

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
        "Lda/c;",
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


# direct methods
.method private constructor <init>(Ldagger/internal/t;Ldagger/internal/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "contextProvider",
            "locationHelperProvider"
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
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lda/d;->a:Ldagger/internal/t;

    .line 6
    iput-object p2, p0, Lda/d;->b:Ldagger/internal/t;

    .line 8
    return-void
.end method

.method public static a(Ldagger/internal/t;Ldagger/internal/t;)Lda/d;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "contextProvider",
            "locationHelperProvider"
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
            ">;)",
            "Lda/d;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lda/d;

    .line 3
    invoke-direct {v0, p0, p1}, Lda/d;-><init>(Ldagger/internal/t;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;)Lda/c;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "context",
            "locationHelper"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lda/c;

    .line 3
    invoke-direct {v0, p0, p1}, Lda/c;-><init>(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lda/c;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lda/d;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 9
    iget-object v1, p0, Lda/d;->b:Ldagger/internal/t;

    .line 11
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/sand/airdroidkids/base/v0;

    .line 17
    new-instance v2, Lda/c;

    .line 19
    invoke-direct {v2, v0, v1}, Lda/c;-><init>(Landroid/content/Context;Lcom/sand/airdroidkids/base/v0;)V

    .line 22
    return-object v2
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lda/d;->b()Lda/c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
