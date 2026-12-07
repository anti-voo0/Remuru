.class final Landroidx/constraintlayout/compose/y1$c$b$e;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionDragHandler.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/y1$c$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/input/pointer/f0;",
        "Lo0/g;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/f0;",
        "change",
        "Lo0/g;",
        "dragAmount",
        "",
        "d",
        "(Landroidx/compose/ui/input/pointer/f0;J)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lt0/h;

.field final synthetic c:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/z1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lt0/h;Lkotlinx/coroutines/channels/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt0/h;",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/z1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/y1$c$b$e;->b:Lt0/h;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/y1$c$b$e;->c:Lkotlinx/coroutines/channels/p;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/input/pointer/f0;J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/y1$c$b$e;->b:Lt0/h;

    .line 3
    invoke-static {v0, p1}, Lt0/i;->d(Lt0/h;Landroidx/compose/ui/input/pointer/f0;)V

    .line 6
    iget-object p1, p0, Landroidx/constraintlayout/compose/y1$c$b$e;->c:Lkotlinx/coroutines/channels/p;

    .line 8
    sget-object v0, Landroidx/constraintlayout/compose/z1;->d:Landroidx/constraintlayout/compose/z1$a;

    .line 10
    invoke-virtual {v0, p2, p3}, Landroidx/constraintlayout/compose/z1$a;->a(J)Landroidx/constraintlayout/compose/z1;

    .line 13
    move-result-object p2

    .line 14
    invoke-interface {p1, p2}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 3
    check-cast p2, Lo0/g;

    .line 5
    invoke-virtual {p2}, Lo0/g;->B()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/compose/y1$c$b$e;->d(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
