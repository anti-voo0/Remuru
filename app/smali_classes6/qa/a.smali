.class public final Lqa/a;
.super Lcom/sand/airdroidkid/common/base/dialog/c;
.source "KidUninstallConfirmDialog.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nKidUninstallConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidUninstallConfirmDialog.kt\ncom/sand/airdroidkids/ui/unbind/KidUninstallConfirmDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,51:1\n257#2,2:52\n*S KotlinDebug\n*F\n+ 1 KidUninstallConfirmDialog.kt\ncom/sand/airdroidkids/ui/unbind/KidUninstallConfirmDialog\n*L\n49#1:52,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0008J\r\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u0008J\r\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000e\u0010\u0008R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lqa/a;",
        "Lcom/sand/airdroidkid/common/base/dialog/c;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "",
        "g",
        "()V",
        "La4/b;",
        "f",
        "()La4/b;",
        "show",
        "J",
        "I",
        "Lga/h0;",
        "k",
        "Lga/h0;",
        "vb",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nKidUninstallConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidUninstallConfirmDialog.kt\ncom/sand/airdroidkids/ui/unbind/KidUninstallConfirmDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,51:1\n257#2,2:52\n*S KotlinDebug\n*F\n+ 1 KidUninstallConfirmDialog.kt\ncom/sand/airdroidkids/ui/unbind/KidUninstallConfirmDialog\n*L\n49#1:52,2\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private k:Lga/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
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
    invoke-direct {p0, p1}, Lcom/sand/airdroidkid/common/base/dialog/c;-><init>(Landroid/content/Context;)V

    .line 9
    invoke-direct {p0}, Lqa/a;->g()V

    .line 12
    return-void
.end method

.method private final g()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lqa/a;->k:Lga/h0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Lga/h0;->f:Landroid/widget/TextView;

    .line 7
    invoke-static {}, Landroid/text/method/ScrollingMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 14
    sget v0, Lcom/sand/airdroidkids/e1$h;->cb:I

    .line 16
    invoke-virtual {p0, v0}, Lcom/sand/airdroidkid/common/base/dialog/c;->y(I)Lcom/sand/airdroidkid/common/base/dialog/c;

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0}, Lcom/sand/airdroidkid/common/ui/base/dialog/a;->a(Z)V

    .line 23
    return-void

    .line 24
    :cond_0
    const-string v0, "vb"

    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 29
    const/4 v0, 0x0

    .line 30
    throw v0
.end method


# virtual methods
.method public final I()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/sand/airdroidkids/e1$r;->Vo:I

    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/sand/airdroidkid/common/base/dialog/c;->setTitle(Ljava/lang/CharSequence;)V

    .line 14
    iget-object v0, p0, Lqa/a;->k:Lga/h0;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    iget-object v0, v0, Lga/h0;->f:Landroid/widget/TextView;

    .line 20
    const-string v1, "tvMessage"

    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    const/16 v1, 0x8

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    return-void

    .line 31
    :cond_0
    const-string v0, "vb"

    .line 33
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 36
    const/4 v0, 0x0

    .line 37
    throw v0
.end method

.method public final J()V
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/StringCompanionObject;->a:Lkotlin/jvm/internal/StringCompanionObject;

    .line 3
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v0

    .line 7
    sget v1, Lcom/sand/airdroidkids/e1$r;->Vg:I

    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "getString(...)"

    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 21
    move-result-object v1

    .line 22
    sget v2, Lcom/sand/airdroidkids/e1$r;->Cd:I

    .line 24
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, Lcom/sand/airdroidkid/common/base/dialog/c;->setTitle(Ljava/lang/CharSequence;)V

    .line 44
    iget-object v0, p0, Lqa/a;->k:Lga/h0;

    .line 46
    if-eqz v0, :cond_0

    .line 48
    iget-object v0, v0, Lga/h0;->f:Landroid/widget/TextView;

    .line 50
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 53
    move-result-object v1

    .line 54
    sget v2, Lcom/sand/airdroidkids/e1$r;->Ug:I

    .line 56
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    return-void

    .line 64
    :cond_0
    const-string v0, "vb"

    .line 66
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 69
    const/4 v0, 0x0

    .line 70
    throw v0
.end method

.method public f()La4/b;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v1, v2}, Lga/h0;->d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lga/h0;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lqa/a;->k:Lga/h0;

    .line 13
    return-object v0
.end method

.method public show()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 5
    invoke-virtual {p0, v0}, Lcom/sand/airdroidkid/common/ui/base/dialog/a;->b(Z)V

    .line 8
    invoke-super {p0}, Lcom/sand/airdroidkid/common/base/dialog/c;->show()V

    .line 11
    return-void
.end method
