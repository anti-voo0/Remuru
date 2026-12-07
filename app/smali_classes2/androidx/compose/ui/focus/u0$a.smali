.class final Landroidx/compose/ui/focus/u0$a;
.super Lkotlin/jvm/internal/Lambda;
.source "FocusRestorer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/focus/u0;-><init>(Landroidx/compose/ui/focus/k0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/focus/i;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/focus/i;",
        "",
        "d",
        "(Landroidx/compose/ui/focus/i;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/focus/u0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/focus/u0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/u0$a;->b:Landroidx/compose/ui/focus/u0;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/focus/i;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/u0$a;->b:Landroidx/compose/ui/focus/u0;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/focus/q0;->e(Landroidx/compose/ui/focus/p0;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/ui/focus/u0$a;->b:Landroidx/compose/ui/focus/u0;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/focus/u0;->gc()Landroidx/compose/ui/focus/k0;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Landroidx/compose/ui/focus/k0;->b:Landroidx/compose/ui/focus/k0$a;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/focus/k0;->b()Landroidx/compose/ui/focus/k0;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 30
    iget-object v0, p0, Landroidx/compose/ui/focus/u0$a;->b:Landroidx/compose/ui/focus/u0;

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/focus/u0;->gc()Landroidx/compose/ui/focus/k0;

    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Landroidx/compose/ui/focus/k0;->a()Landroidx/compose/ui/focus/k0;

    .line 39
    move-result-object v1

    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 46
    invoke-interface {p1}, Landroidx/compose/ui/focus/i;->a()V

    .line 49
    return-void

    .line 50
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/focus/u0$a;->b:Landroidx/compose/ui/focus/u0;

    .line 52
    invoke-virtual {p1}, Landroidx/compose/ui/focus/u0;->gc()Landroidx/compose/ui/focus/k0;

    .line 55
    move-result-object p1

    .line 56
    const/4 v0, 0x0

    .line 57
    const/4 v1, 0x0

    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-static {p1, v1, v2, v0}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 62
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/focus/i;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/focus/u0$a;->d(Landroidx/compose/ui/focus/i;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
