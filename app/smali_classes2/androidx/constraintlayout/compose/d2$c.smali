.class public final Landroidx/constraintlayout/compose/d2$c;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/d2;->c(Landroidx/constraintlayout/compose/i2;Ljava/lang/String;Landroidx/compose/animation/core/n;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;IILandroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/constraintlayout/compose/e2;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/e2;",
        "",
        "d",
        "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/constraintlayout/compose/c1;

.field final synthetic d:Landroidx/compose/ui/node/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/node/h2<",
            "Landroidx/constraintlayout/compose/o;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/constraintlayout/compose/e2;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/e5;Landroidx/constraintlayout/compose/c1;Landroidx/compose/ui/node/h2;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/constraintlayout/compose/c1;",
            "Landroidx/compose/ui/node/h2<",
            "Landroidx/constraintlayout/compose/o;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/constraintlayout/compose/e2;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/d2$c;->b:Landroidx/compose/runtime/e5;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/d2$c;->c:Landroidx/constraintlayout/compose/c1;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/d2$c;->d:Landroidx/compose/ui/node/h2;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/d2$c;->e:Lkotlin/jvm/functions/Function3;

    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:390)"

    .line 10
    const v2, 0x3f761fbe

    .line 13
    invoke-static {v2, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$c;->b:Landroidx/compose/runtime/e5;

    .line 18
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    invoke-interface {v0, v1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 23
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$c;->c:Landroidx/constraintlayout/compose/c1;

    .line 25
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/c1;->d()Lkotlin/jvm/functions/Function0;

    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$c;->d:Landroidx/compose/ui/node/h2;

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    sget-object v1, Landroidx/constraintlayout/compose/o;->Unknown:Landroidx/constraintlayout/compose/o;

    .line 39
    if-ne v0, v1, :cond_1

    .line 41
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$c;->d:Landroidx/compose/ui/node/h2;

    .line 43
    sget-object v1, Landroidx/constraintlayout/compose/o;->Content:Landroidx/constraintlayout/compose/o;

    .line 45
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 48
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$c;->e:Lkotlin/jvm/functions/Function3;

    .line 50
    and-int/lit8 p3, p3, 0xe

    .line 52
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    move-result-object p3

    .line 56
    invoke-interface {v0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_2

    .line 65
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 68
    :cond_2
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/constraintlayout/compose/e2;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/d2$c;->d(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
