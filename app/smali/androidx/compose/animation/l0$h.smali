.class final Landroidx/compose/animation/l0$h;
.super Lkotlin/jvm/internal/Lambda;
.source "EnterExitTransition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/l0;->f(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/animation/core/n3$b<",
        "Landroidx/compose/animation/i0;",
        ">;",
        "Landroidx/compose/animation/core/z0<",
        "Landroidx/compose/ui/graphics/s5;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/animation/core/n3$b;",
        "Landroidx/compose/animation/i0;",
        "Landroidx/compose/animation/core/z0;",
        "Landroidx/compose/ui/graphics/s5;",
        "d",
        "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# static fields
.field public static final b:Landroidx/compose/animation/l0$h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/l0$h;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    sput-object v0, Landroidx/compose/animation/l0$h;->b:Landroidx/compose/animation/l0$h;

    .line 9
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Landroidx/compose/animation/i0;",
            ">;)",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/graphics/s5;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x7

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1, v1, p1, v0, p1}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/l0$h;->d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
