.class public final Landroidx/compose/material3/internal/q1;
.super Landroidx/compose/ui/g0$d;
.source "ChildParentSemantics.kt"

# interfaces
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\t\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/material3/internal/q1;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/k2;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "properties",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;)V",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Qb",
        "()V",
        "p",
        "Lkotlin/jvm/functions/Function1;",
        "jc",
        "()Lkotlin/jvm/functions/Function1;",
        "lc",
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


# static fields
.field public static final q:I = 0x8


# instance fields
.field private p:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/semantics/k0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/semantics/k0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/q1;->p:Lkotlin/jvm/functions/Function1;

    .line 6
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/node/r2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/internal/q1;->ic(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/node/r2;)Z

    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public static synthetic hc(Landroidx/compose/ui/node/r2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/internal/q1;->kc(Landroidx/compose/ui/node/r2;)Z

    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method private static final ic(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/node/r2;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/material3/internal/c3;

    .line 8
    invoke-virtual {p1, p0}, Landroidx/compose/material3/internal/c3;->hc(Landroidx/compose/ui/semantics/k0;)V

    .line 11
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method private static final kc(Landroidx/compose/ui/node/r2;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p0, Landroidx/compose/material3/internal/c3;

    .line 8
    invoke-virtual {p0}, Landroidx/compose/material3/internal/c3;->ic()V

    .line 11
    const/4 p0, 0x0

    .line 12
    return p0
.end method


# virtual methods
.method public Qb()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/e3;->a:Landroidx/compose/material3/internal/e3;

    .line 3
    new-instance v1, Landroidx/compose/material3/internal/p1;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/node/s2;->c(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

.method public final jc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/semantics/k0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/q1;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final lc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/semantics/k0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/q1;->p:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/e3;->a:Landroidx/compose/material3/internal/e3;

    .line 3
    new-instance v1, Landroidx/compose/material3/internal/o1;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/material3/internal/o1;-><init>(Landroidx/compose/ui/semantics/k0;)V

    .line 8
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/node/s2;->c(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    iget-object v0, p0, Landroidx/compose/material3/internal/q1;->p:Lkotlin/jvm/functions/Function1;

    .line 13
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method
