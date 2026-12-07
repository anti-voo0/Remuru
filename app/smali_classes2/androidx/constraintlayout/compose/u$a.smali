.class public final Landroidx/constraintlayout/compose/u$a;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/u;->c(Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/g0;ILandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$1\n+ 2 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n*L\n1#1,166:1\n800#2:167\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/e2;",
        "",
        "d",
        "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V",
        "androidx/constraintlayout/compose/d2$a"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$1\n+ 2 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n*L\n1#1,166:1\n800#2:167\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/runtime/e5;

.field final synthetic c:Landroidx/constraintlayout/compose/c1;

.field final synthetic d:Landroidx/compose/ui/node/h2;

.field final synthetic e:Lkotlin/jvm/functions/Function2;

.field final synthetic f:I


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/e5;Landroidx/constraintlayout/compose/c1;Landroidx/compose/ui/node/h2;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/u$a;->b:Landroidx/compose/runtime/e5;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/u$a;->c:Landroidx/constraintlayout/compose/c1;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/u$a;->d:Landroidx/compose/ui/node/h2;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/u$a;->e:Lkotlin/jvm/functions/Function2;

    .line 9
    iput p5, p0, Landroidx/constraintlayout/compose/u$a;->f:I

    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    return-void
.end method


# virtual methods
.method public final d(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V
    .locals 2
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const-string p1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:154)"

    .line 9
    const v0, 0x10f52c75

    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-static {v0, p3, v1, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/compose/u$a;->b:Landroidx/compose/runtime/e5;

    .line 18
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    invoke-interface {p1, p3}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 23
    iget-object p1, p0, Landroidx/constraintlayout/compose/u$a;->c:Landroidx/constraintlayout/compose/c1;

    .line 25
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/c1;->d()Lkotlin/jvm/functions/Function0;

    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_1

    .line 31
    iget-object p1, p0, Landroidx/constraintlayout/compose/u$a;->d:Landroidx/compose/ui/node/h2;

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/node/h2;->a()Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    sget-object p3, Landroidx/constraintlayout/compose/o;->Unknown:Landroidx/constraintlayout/compose/o;

    .line 39
    if-ne p1, p3, :cond_1

    .line 41
    iget-object p1, p0, Landroidx/constraintlayout/compose/u$a;->d:Landroidx/compose/ui/node/h2;

    .line 43
    sget-object p3, Landroidx/constraintlayout/compose/o;->Content:Landroidx/constraintlayout/compose/o;

    .line 45
    invoke-virtual {p1, p3}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 48
    :cond_1
    const p1, -0x7bb9e70a

    .line 51
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 54
    iget-object p1, p0, Landroidx/constraintlayout/compose/u$a;->e:Lkotlin/jvm/functions/Function2;

    .line 56
    iget p3, p0, Landroidx/constraintlayout/compose/u$a;->f:I

    .line 58
    shr-int/lit8 p3, p3, 0xf

    .line 60
    and-int/lit8 p3, p3, 0xe

    .line 62
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    move-result-object p3

    .line 66
    invoke-interface {p1, p2, p3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 78
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 81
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/u$a;->d(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
