.class final Landroidx/compose/animation/p$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedVisibility.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/p;->a(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/k1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "Landroidx/compose/ui/unit/c;",
        "Landroidx/compose/ui/layout/g1;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,877:1\n30#2:878\n80#3:879\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n*L\n777#1:878\n777#1:879\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "d",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,877:1\n30#2:878\n80#3:879\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1\n*L\n777#1:878\n777#1:879\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/k1;


# direct methods
.method constructor <init>(Landroidx/compose/animation/k1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/p$a;->b:Landroidx/compose/animation/k1;

    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 9

    .prologue
    .line 1
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    iget-object p3, p0, Landroidx/compose/animation/p$a;->b:Landroidx/compose/animation/k1;

    .line 7
    invoke-interface {p1}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 10
    move-result p4

    .line 11
    if-eqz p4, :cond_0

    .line 13
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 16
    move-result p4

    .line 17
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 20
    move-result v0

    .line 21
    int-to-long v1, p4

    .line 22
    const/16 p4, 0x20

    .line 24
    shl-long/2addr v1, p4

    .line 25
    int-to-long v3, v0

    .line 26
    const-wide v5, 0xffffffffL

    .line 31
    and-long/2addr v3, v5

    .line 32
    or-long v0, v1, v3

    .line 34
    invoke-interface {p3, v0, v1}, Landroidx/compose/animation/k1;->a(J)V

    .line 37
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 40
    move-result v3

    .line 41
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 44
    move-result v4

    .line 45
    new-instance v6, Landroidx/compose/animation/p$a$a;

    .line 47
    invoke-direct {v6, p2}, Landroidx/compose/animation/p$a$a;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 50
    const/4 v8, 0x0

    .line 51
    const/4 v5, 0x0

    .line 52
    const/4 v7, 0x4

    .line 53
    move-object v2, p1

    .line 54
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 57
    move-result-object p1

    .line 58
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/h1;

    .line 3
    check-cast p2, Landroidx/compose/ui/layout/e1;

    .line 5
    check-cast p3, Landroidx/compose/ui/unit/c;

    .line 7
    invoke-virtual {p3}, Landroidx/compose/ui/unit/c;->x()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0, p1, p2, v0, v1}, Landroidx/compose/animation/p$a;->d(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
