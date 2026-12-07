.class final Landroidx/compose/material3/d30$f;
.super Ljava/lang/Object;
.source "Tab.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/d30;->l(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/animation/core/n3$b<",
        "Ljava/lang/Boolean;",
        ">;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/animation/core/z0<",
        "Landroidx/compose/ui/graphics/h2;",
        ">;>;"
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


# static fields
.field public static final a:Landroidx/compose/material3/d30$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/d30$f;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/d30$f;->a:Landroidx/compose/material3/d30$f;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x3f19b444

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:280)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 21
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 23
    invoke-interface {p1, p3, v0}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    const/4 p3, 0x6

    .line 28
    if-eqz p1, :cond_1

    .line 30
    const p1, 0x10398cab

    .line 33
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 36
    sget-object p1, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 38
    invoke-static {p1, p2, p3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const p1, 0x103b614d

    .line 49
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 52
    sget-object p1, Lc0/h1;->FastEffects:Lc0/h1;

    .line 54
    invoke-static {p1, p2, p3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 61
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 64
    move-result p3

    .line 65
    if-eqz p3, :cond_2

    .line 67
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 70
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 73
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/d30$f;->d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
