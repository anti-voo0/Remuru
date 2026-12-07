.class final Landroidx/compose/ui/draganddrop/f$c;
.super Lkotlin/jvm/internal/Lambda;
.source "DragAndDropNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draganddrop/f;->j9(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/draganddrop/i;",
        "Lo0/g;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/draganddrop/i;",
        "Lo0/g;",
        "it",
        "",
        "d",
        "(Landroidx/compose/ui/draganddrop/i;J)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/draganddrop/l;

.field final synthetic c:J

.field final synthetic d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/draganddrop/l;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/f$c;->b:Landroidx/compose/ui/draganddrop/l;

    .line 3
    iput-wide p2, p0, Landroidx/compose/ui/draganddrop/f$c;->c:J

    .line 5
    iput-object p4, p0, Landroidx/compose/ui/draganddrop/f$c;->d:Lkotlin/jvm/functions/Function1;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/draganddrop/i;J)V
    .locals 2

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/ui/draganddrop/f$c;->b:Landroidx/compose/ui/draganddrop/l;

    .line 3
    iget-wide v0, p0, Landroidx/compose/ui/draganddrop/f$c;->c:J

    .line 5
    iget-object p3, p0, Landroidx/compose/ui/draganddrop/f$c;->d:Lkotlin/jvm/functions/Function1;

    .line 7
    invoke-interface {p1, p2, v0, v1, p3}, Landroidx/compose/ui/draganddrop/i;->a(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)Z

    .line 10
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/draganddrop/i;

    .line 3
    check-cast p2, Lo0/g;

    .line 5
    invoke-virtual {p2}, Lo0/g;->B()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, p1, v0, v1}, Landroidx/compose/ui/draganddrop/f$c;->d(Landroidx/compose/ui/draganddrop/i;J)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
