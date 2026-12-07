.class final Landroidx/compose/material3/internal/c1$h;
.super Ljava/lang/Object;
.source "BasicTooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/c1;->w(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/input/key/c;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/o90;

.field final synthetic b:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Z


# direct methods
.method constructor <init>(Landroidx/compose/material3/o90;Landroidx/compose/runtime/e5;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/o90;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/c1$h;->a:Landroidx/compose/material3/o90;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/c1$h;->b:Landroidx/compose/runtime/e5;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/internal/c1$h;->c:Z

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/c1$h;->a:Landroidx/compose/material3/o90;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/o90;->isVisible()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/material3/internal/c1$h;->b:Landroidx/compose/runtime/e5;

    .line 11
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 13
    invoke-interface {v0, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 16
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/material3/internal/c1$h;->c:Z

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 23
    move-result v0

    .line 24
    sget-object v1, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 32
    move-result v1

    .line 33
    if-ne v0, v1, :cond_1

    .line 35
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 38
    move-result p1

    .line 39
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 42
    move-result-wide v0

    .line 43
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/input/key/b;->J3()J

    .line 51
    move-result-wide v2

    .line 52
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_1

    .line 58
    iget-object p1, p0, Landroidx/compose/material3/internal/c1$h;->a:Landroidx/compose/material3/o90;

    .line 60
    invoke-interface {p1}, Landroidx/compose/material3/o90;->isVisible()Z

    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_1

    .line 66
    iget-object p1, p0, Landroidx/compose/material3/internal/c1$h;->b:Landroidx/compose/runtime/e5;

    .line 68
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 70
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 73
    return-object v0

    .line 74
    :cond_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 76
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/key/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/input/key/c;->h()Landroid/view/KeyEvent;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/material3/internal/c1$h;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
