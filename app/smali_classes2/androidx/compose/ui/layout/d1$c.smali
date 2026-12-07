.class final Landroidx/compose/ui/layout/d1$c;
.super Lkotlin/jvm/internal/Lambda;
.source "LookaheadScope.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/d1;->a(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/node/l0;",
        "Landroidx/compose/ui/layout/c1;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/node/l0;",
        "Landroidx/compose/ui/layout/c1;",
        "scope",
        "",
        "d",
        "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/c1;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# static fields
.field public static final b:Landroidx/compose/ui/layout/d1$c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/d1$c;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    sput-object v0, Landroidx/compose/ui/layout/d1$c;->b:Landroidx/compose/ui/layout/d1$c;

    .line 9
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/c1;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/d1$c$a;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/layout/d1$c$a;-><init>(Landroidx/compose/ui/node/l0;)V

    .line 6
    invoke-virtual {p2, v0}, Landroidx/compose/ui/layout/c1;->b(Lkotlin/jvm/functions/Function0;)V

    .line 9
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/node/l0;

    .line 3
    check-cast p2, Landroidx/compose/ui/layout/c1;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/d1$c;->d(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/c1;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p1
.end method
