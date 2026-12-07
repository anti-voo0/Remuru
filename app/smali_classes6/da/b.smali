.class public final Lda/b;
.super Ljava/lang/Object;
.source "KidLocationEventPolicyResolver_Factory.java"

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
        "Lda/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/repository/m1;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ldagger/internal/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/components/driving/u;",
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
            "kidSosRepoProvider",
            "tripDetectorProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/repository/m1;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/components/driving/u;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lda/b;->a:Ldagger/internal/t;

    .line 6
    iput-object p2, p0, Lda/b;->b:Ldagger/internal/t;

    .line 8
    return-void
.end method

.method public static a(Ldagger/internal/t;Ldagger/internal/t;)Lda/b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "kidSosRepoProvider",
            "tripDetectorProvider"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/repository/m1;",
            ">;",
            "Ldagger/internal/t<",
            "Lcom/sand/airdroidkids/components/driving/u;",
            ">;)",
            "Lda/b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lda/b;

    .line 3
    invoke-direct {v0, p0, p1}, Lda/b;-><init>(Ldagger/internal/t;Ldagger/internal/t;)V

    .line 6
    return-object v0
.end method

.method public static c(Lcom/sand/airdroidkids/repository/m1;Lcom/sand/airdroidkids/components/driving/u;)Lda/a;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "kidSosRepo",
            "tripDetector"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lda/a;

    .line 3
    invoke-direct {v0, p0, p1}, Lda/a;-><init>(Lcom/sand/airdroidkids/repository/m1;Lcom/sand/airdroidkids/components/driving/u;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public b()Lda/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lda/b;->a:Ldagger/internal/t;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/sand/airdroidkids/repository/m1;

    .line 9
    iget-object v1, p0, Lda/b;->b:Ldagger/internal/t;

    .line 11
    invoke-interface {v1}, Lwb/c;->get()Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/sand/airdroidkids/components/driving/u;

    .line 17
    new-instance v2, Lda/a;

    .line 19
    invoke-direct {v2, v0, v1}, Lda/a;-><init>(Lcom/sand/airdroidkids/repository/m1;Lcom/sand/airdroidkids/components/driving/u;)V

    .line 22
    return-object v2
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lda/b;->b()Lda/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
