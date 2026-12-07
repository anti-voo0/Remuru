.class public abstract Landroidx/compose/foundation/layout/n6;
.super Landroidx/compose/ui/g0$d;
.source "WindowInsetsPadding.kt"

# interfaces
.implements Landroidx/compose/ui/node/r2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008!\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0004R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R$\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0013\u001a\u0004\u0008\u0017\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/n6;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/r2;",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/layout/qa;",
        "ancestorConsumedInsets",
        "",
        "pc",
        "(Landroidx/compose/foundation/layout/qa;)V",
        "mc",
        "ic",
        "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;",
        "Pb",
        "Qb",
        "Rb",
        "lc",
        "value",
        "p",
        "Landroidx/compose/foundation/layout/qa;",
        "jc",
        "()Landroidx/compose/foundation/layout/qa;",
        "q",
        "kc",
        "consumedInsets",
        "",
        "v6",
        "()Ljava/lang/Object;",
        "traverseKey",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final r:I = 0x8


# instance fields
.field private p:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/foundation/layout/qa;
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

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    invoke-static {}, Landroidx/compose/foundation/layout/ya;->a()Landroidx/compose/foundation/layout/qa;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 10
    invoke-static {}, Landroidx/compose/foundation/layout/ya;->a()Landroidx/compose/foundation/layout/qa;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/layout/n6;->q:Landroidx/compose/foundation/layout/qa;

    .line 16
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/layout/n6;Landroidx/compose/ui/node/r2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/n6;->oc(Landroidx/compose/foundation/layout/n6;Landroidx/compose/ui/node/r2;)Z

    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public static synthetic hc(Landroidx/compose/foundation/layout/n6;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/n6;->nc(Landroidx/compose/foundation/layout/n6;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final mc()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/l6;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/layout/l6;-><init>(Landroidx/compose/foundation/layout/n6;)V

    .line 6
    const-string v1, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    .line 8
    invoke-static {p0, v1, v0}, Landroidx/compose/ui/node/s2;->g(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    return-void
.end method

.method private static final nc(Landroidx/compose/foundation/layout/n6;Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;
    .locals 1

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/foundation/layout/n6;

    .line 8
    iget-object p0, p0, Landroidx/compose/foundation/layout/n6;->q:Landroidx/compose/foundation/layout/qa;

    .line 10
    invoke-direct {p1, p0}, Landroidx/compose/foundation/layout/n6;->pc(Landroidx/compose/foundation/layout/qa;)V

    .line 13
    sget-object p0, Landroidx/compose/ui/node/r2$a$a;->SkipSubtreeAndContinueTraversal:Landroidx/compose/ui/node/r2$a$a;

    .line 15
    return-object p0
.end method

.method private static final oc(Landroidx/compose/foundation/layout/n6;Landroidx/compose/ui/node/r2;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/foundation/layout/n6;

    .line 8
    iget-object p1, p1, Landroidx/compose/foundation/layout/n6;->q:Landroidx/compose/foundation/layout/qa;

    .line 10
    iput-object p1, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 12
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method private final pc(Landroidx/compose/foundation/layout/qa;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->lc()V

    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/m6;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/layout/m6;-><init>(Landroidx/compose/foundation/layout/n6;)V

    .line 6
    const-string v1, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    .line 8
    invoke-static {p0, v1, v0}, Landroidx/compose/ui/node/s2;->c(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/n6;->lc()V

    .line 14
    return-void
.end method

.method public Qb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 3
    iput-object v0, p0, Landroidx/compose/foundation/layout/n6;->q:Landroidx/compose/foundation/layout/qa;

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/layout/n6;->mc()V

    .line 8
    return-void
.end method

.method public Rb()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/foundation/layout/ya;->a()Landroidx/compose/foundation/layout/qa;

    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 7
    return-void
.end method

.method public abstract ic(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public final jc()Landroidx/compose/foundation/layout/qa;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 3
    return-object v0
.end method

.method public final kc()Landroidx/compose/foundation/layout/qa;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/n6;->q:Landroidx/compose/foundation/layout/qa;

    .line 3
    return-object v0
.end method

.method public lc()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/n6;->p:Landroidx/compose/foundation/layout/qa;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/layout/n6;->ic(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;

    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Landroidx/compose/foundation/layout/n6;->q:Landroidx/compose/foundation/layout/qa;

    .line 9
    invoke-direct {p0}, Landroidx/compose/foundation/layout/n6;->mc()V

    .line 12
    return-void
.end method

.method public v6()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "androidx.compose.foundation.layout.ConsumedInsetsProvider"

    .line 3
    return-object v0
.end method
