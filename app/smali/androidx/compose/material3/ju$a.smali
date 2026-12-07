.class final Landroidx/compose/material3/ju$a;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ju;->p(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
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
.field final synthetic a:Z

.field final synthetic b:Landroidx/compose/material3/xv;

.field final synthetic c:Lkotlinx/coroutines/r0;

.field final synthetic d:Landroidx/compose/ui/focus/s;


# direct methods
.method constructor <init>(ZLandroidx/compose/material3/xv;Lkotlinx/coroutines/r0;Landroidx/compose/ui/focus/s;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/ju$a;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ju$a;->b:Landroidx/compose/material3/xv;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ju$a;->c:Lkotlinx/coroutines/r0;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ju$a;->d:Landroidx/compose/ui/focus/s;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 7

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/ju$a;->a:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/material3/ju$a;->b:Landroidx/compose/material3/xv;

    .line 7
    invoke-static {v0}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 16
    move-result-wide v0

    .line 17
    sget-object v2, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 25
    move-result-wide v2

    .line 26
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 32
    iget-object v1, p0, Landroidx/compose/material3/ju$a;->c:Lkotlinx/coroutines/r0;

    .line 34
    new-instance v4, Landroidx/compose/material3/ju$a$a;

    .line 36
    iget-object p1, p0, Landroidx/compose/material3/ju$a;->b:Landroidx/compose/material3/xv;

    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-direct {v4, p1, v0}, Landroidx/compose/material3/ju$a$a;-><init>(Landroidx/compose/material3/xv;Lkotlin/coroutines/Continuation;)V

    .line 42
    const/4 v5, 0x3

    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 49
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 51
    return-object p1

    .line 52
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/ju$a;->b:Landroidx/compose/material3/xv;

    .line 54
    invoke-static {v0}, Landroidx/compose/material3/nv;->K0(Landroidx/compose/material3/xv;)Z

    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 60
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 63
    move-result-wide v0

    .line 64
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 72
    move-result-wide v2

    .line 73
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_1

    .line 79
    iget-object p1, p0, Landroidx/compose/material3/ju$a;->d:Landroidx/compose/ui/focus/s;

    .line 81
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 89
    move-result v0

    .line 90
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 93
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 95
    return-object p1

    .line 96
    :cond_1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 98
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
    invoke-virtual {p0, p1}, Landroidx/compose/material3/ju$a;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
