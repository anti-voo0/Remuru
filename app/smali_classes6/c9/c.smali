.class public final Lc9/c;
.super Ljava/lang/Object;
.source "ConfigModule.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Ldagger/h;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lc9/c;",
        "",
        "Lcom/sand/airdroidkid/common/configs/app/a;",
        "config",
        "<init>",
        "(Lcom/sand/airdroidkid/common/configs/app/a;)V",
        "a",
        "()Lcom/sand/airdroidkid/common/configs/app/a;",
        "Lcom/sand/airdroidkid/common/components/g2;",
        "c",
        "()Lcom/sand/airdroidkid/common/components/g2;",
        "Lcom/sand/airdroidkid/common/configs/urls/c;",
        "domainProvider",
        "Lcom/sand/airdroidkid/common/configs/urls/a;",
        "b",
        "(Lcom/sand/airdroidkid/common/configs/urls/c;)Lcom/sand/airdroidkid/common/configs/urls/a;",
        "Lcom/sand/airdroidkid/common/configs/app/a;",
        "common_release"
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
.field public static final b:I = 0x8


# instance fields
.field private final a:Lcom/sand/airdroidkid/common/configs/app/a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/sand/airdroidkid/common/configs/app/a;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/configs/app/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "config"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lc9/c;->a:Lcom/sand/airdroidkid/common/configs/app/a;

    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lcom/sand/airdroidkid/common/configs/app/a;
    .locals 1
    .annotation runtime Ldagger/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lc9/c;->a:Lcom/sand/airdroidkid/common/configs/app/a;

    .line 3
    return-object v0
.end method

.method public final b(Lcom/sand/airdroidkid/common/configs/urls/c;)Lcom/sand/airdroidkid/common/configs/urls/a;
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/configs/urls/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Ldagger/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "domainProvider"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/sand/airdroidkid/common/configs/urls/a;

    .line 8
    invoke-direct {v0, p1}, Lcom/sand/airdroidkid/common/configs/urls/a;-><init>(Lcom/sand/airdroidkid/common/configs/urls/c;)V

    .line 11
    return-object v0
.end method

.method public final c()Lcom/sand/airdroidkid/common/components/g2;
    .locals 1
    .annotation runtime Ldagger/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .annotation runtime Lwb/f;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/sand/airdroidkid/common/components/g2;->m:Lcom/sand/airdroidkid/common/components/g2;

    .line 3
    return-object v0
.end method
