.class public final Lha/d;
.super Ljava/lang/Object;
.source "KidChatPermissionHandleAction.kt"

# interfaces
.implements Lcom/sand/airdroidkid/common/im/d;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lha/d;",
        "Lcom/sand/airdroidkid/common/im/d;",
        "Lcom/sand/airdroidkids/usecase/u;",
        "kidChangeLauncherIconVisibleUseCase",
        "<init>",
        "(Lcom/sand/airdroidkids/usecase/u;)V",
        "Landroid/content/Context;",
        "context",
        "",
        "a",
        "(Landroid/content/Context;)Z",
        "",
        "b",
        "()V",
        "Lcom/sand/airdroidkids/usecase/u;",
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
.field public static final b:I = 0x8


# instance fields
.field private final a:Lcom/sand/airdroidkids/usecase/u;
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

.method public constructor <init>(Lcom/sand/airdroidkids/usecase/u;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkids/usecase/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "kidChangeLauncherIconVisibleUseCase"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lha/d;->a:Lcom/sand/airdroidkids/usecase/u;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)Z
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lha/d;->a:Lcom/sand/airdroidkids/usecase/u;

    .line 8
    invoke-virtual {v0}, Lcom/sand/airdroidkids/usecase/u;->f()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    sget-object v0, Lcom/sand/airdroidkids/components/permission/l;->a:Lcom/sand/airdroidkids/components/permission/l$a;

    .line 16
    invoke-virtual {v0, p1}, Lcom/sand/airdroidkids/components/permission/l$a;->w(Landroid/content/Context;)Z

    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public b()V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lcom/sand/airdroidkids/base/t0;->a:Lcom/sand/airdroidkids/base/t0;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-wide/16 v3, 0x0

    .line 7
    invoke-static {v0, v3, v4, v1, v2}, Lcom/sand/airdroidkids/base/t0;->c(Lcom/sand/airdroidkids/base/t0;JILjava/lang/Object;)V

    .line 10
    return-void
.end method
