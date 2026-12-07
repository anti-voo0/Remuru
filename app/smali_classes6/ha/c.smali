.class public final Lha/c;
.super Ljava/lang/Object;
.source "KidChatFeatureExpiredAction.kt"

# interfaces
.implements Lcom/sand/airdroidkid/common/im/c;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lha/c;",
        "Lcom/sand/airdroidkid/common/im/c;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "",
        "a",
        "(Landroid/content/Context;)V",
        "Landroid/app/Activity;",
        "activity",
        "b",
        "(Landroid/app/Activity;)V",
        "Lcom/sand/airdroidkid/common/base/dialog/b;",
        "Lcom/sand/airdroidkid/common/base/dialog/b;",
        "expireHintDialog",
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
.field private a:Lcom/sand/airdroidkid/common/base/dialog/b;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic c(Lha/c;Lcom/sand/airdroidkid/common/base/dialog/b;Landroid/content/DialogInterface;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lha/c;->d(Lha/c;Lcom/sand/airdroidkid/common/base/dialog/b;Landroid/content/DialogInterface;I)V

    .line 4
    return-void
.end method

.method private static final d(Lha/c;Lcom/sand/airdroidkid/common/base/dialog/b;Landroid/content/DialogInterface;I)V
    .locals 0

    .prologue
    .line 1
    const/4 p2, 0x0

    .line 2
    iput-object p2, p0, Lha/c;->a:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 4
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 7
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)V
    .locals 2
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
    iget-object v0, p0, Lha/c;->a:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 8
    if-nez v0, :cond_0

    .line 10
    new-instance v0, Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 12
    invoke-direct {v0, p1}, Lcom/sand/airdroidkid/common/base/dialog/b;-><init>(Landroid/content/Context;)V

    .line 15
    sget p1, Lcom/sand/airdroidkids/e1$h;->G5:I

    .line 17
    invoke-virtual {v0, p1}, Lcom/sand/airdroidkid/common/base/dialog/b;->p0(I)Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 20
    sget p1, Lcom/sand/airdroidkids/e1$r;->D2:I

    .line 22
    invoke-virtual {v0, p1}, Lcom/sand/airdroidkid/common/base/dialog/b;->setTitle(I)V

    .line 25
    sget p1, Lcom/sand/airdroidkids/e1$r;->H2:I

    .line 27
    invoke-virtual {v0, p1}, Lcom/sand/airdroidkid/common/base/dialog/b;->K(I)Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 30
    sget p1, Lcom/sand/airdroidkids/e1$r;->n0:I

    .line 32
    new-instance v1, Lha/b;

    .line 34
    invoke-direct {v1, p0, v0}, Lha/b;-><init>(Lha/c;Lcom/sand/airdroidkid/common/base/dialog/b;)V

    .line 37
    invoke-virtual {v0, p1, v1}, Lcom/sand/airdroidkid/common/base/dialog/b;->c0(ILandroid/content/DialogInterface$OnClickListener;)Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 40
    const/4 p1, 0x0

    .line 41
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 44
    iput-object v0, p0, Lha/c;->a:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 46
    :cond_0
    iget-object p1, p0, Lha/c;->a:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 48
    if-eqz p1, :cond_1

    .line 50
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 53
    :cond_1
    return-void
.end method

.method public b(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "activity"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 12
    iget-object p1, p0, Lha/c;->a:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 14
    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    iput-object p1, p0, Lha/c;->a:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 22
    return-void
.end method
