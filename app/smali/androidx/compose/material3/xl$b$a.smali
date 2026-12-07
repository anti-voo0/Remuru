.class public final Landroidx/compose/material3/xl$b$a;
.super Ljava/lang/Object;
.source "WideNavigationRail.android.kt"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/xl$b;->a(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ws;Landroidx/compose/ui/unit/x;)Landroid/window/OnBackAnimationCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/compose/material3/xl$b$a",
        "Landroid/window/OnBackAnimationCallback;",
        "Landroid/window/BackEvent;",
        "backEvent",
        "",
        "onBackStarted",
        "(Landroid/window/BackEvent;)V",
        "onBackProgressed",
        "onBackInvoked",
        "()V",
        "onBackCancelled",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/ws;

.field final synthetic b:Landroidx/compose/ui/unit/x;

.field final synthetic c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/ws;Landroidx/compose/ui/unit/x;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/ws;",
            "Landroidx/compose/ui/unit/x;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/xl$b$a;->a:Landroidx/compose/material3/ws;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/xl$b$a;->b:Landroidx/compose/ui/unit/x;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/xl$b$a;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/xl$b$a;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/xl$b$a;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public onBackCancelled()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/xl$b$a;->e:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    return-void
.end method

.method public onBackInvoked()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/xl$b$a;->d:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    return-void
.end method

.method public onBackProgressed(Landroid/window/BackEvent;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/xl$b$a;->a:Landroidx/compose/material3/ws;

    .line 3
    invoke-virtual {p1}, Landroid/window/BackEvent;->getSwipeEdge()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-nez v1, :cond_0

    .line 11
    move v1, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    iget-object v4, p0, Landroidx/compose/material3/xl$b$a;->b:Landroidx/compose/ui/unit/x;

    .line 16
    sget-object v5, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 18
    if-ne v4, v5, :cond_1

    .line 20
    move v2, v3

    .line 21
    :cond_1
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/ws;->c(ZZ)V

    .line 24
    iget-object v0, p0, Landroidx/compose/material3/xl$b$a;->c:Lkotlin/jvm/functions/Function1;

    .line 26
    sget-object v1, Landroidx/compose/material3/internal/g3;->a:Landroidx/compose/material3/internal/g3;

    .line 28
    invoke-virtual {p1}, Landroid/window/BackEvent;->getProgress()F

    .line 31
    move-result p1

    .line 32
    invoke-virtual {v1, p1}, Landroidx/compose/material3/internal/g3;->a(F)F

    .line 35
    move-result p1

    .line 36
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    return-void
.end method

.method public onBackStarted(Landroid/window/BackEvent;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/xl$b$a;->a:Landroidx/compose/material3/ws;

    .line 3
    invoke-virtual {p1}, Landroid/window/BackEvent;->getSwipeEdge()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-nez v1, :cond_0

    .line 11
    move v1, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    iget-object v4, p0, Landroidx/compose/material3/xl$b$a;->b:Landroidx/compose/ui/unit/x;

    .line 16
    sget-object v5, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 18
    if-ne v4, v5, :cond_1

    .line 20
    move v2, v3

    .line 21
    :cond_1
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/ws;->c(ZZ)V

    .line 24
    iget-object v0, p0, Landroidx/compose/material3/xl$b$a;->c:Lkotlin/jvm/functions/Function1;

    .line 26
    sget-object v1, Landroidx/compose/material3/internal/g3;->a:Landroidx/compose/material3/internal/g3;

    .line 28
    invoke-virtual {p1}, Landroid/window/BackEvent;->getProgress()F

    .line 31
    move-result p1

    .line 32
    invoke-virtual {v1, p1}, Landroidx/compose/material3/internal/g3;->a(F)F

    .line 35
    move-result p1

    .line 36
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    return-void
.end method
