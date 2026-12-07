.class public final Landroidx/constraintlayout/compose/v1$j;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionCarousel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/v1;->m(Landroidx/constraintlayout/compose/w1;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function4<",
        "Ljava/lang/Integer;",
        "Landroidx/compose/runtime/d9<",
        "+",
        "Landroidx/constraintlayout/compose/e2$b;",
        ">;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0006\u001a\u000c\u0012\u0008\u0012\u00060\u0004R\u00020\u00050\u0003H\u000b\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "T",
        "",
        "index",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/constraintlayout/compose/e2$b;",
        "Landroidx/constraintlayout/compose/e2;",
        "properties",
        "",
        "d",
        "(ILandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "TT;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/e2$b;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function4;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-TT;-",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/e2$b;",
            ">;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/util/List<",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/v1$j;->b:Lkotlin/jvm/functions/Function4;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/v1$j;->c:Ljava/util/List;

    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 6
    move-result p1

    .line 7
    check-cast p2, Landroidx/compose/runtime/d9;

    .line 9
    check-cast p3, Landroidx/compose/runtime/h0;

    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 16
    move-result p4

    .line 17
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/constraintlayout/compose/v1$j;->d(ILandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1
.end method

.method public final d(ILandroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)V
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/e2$b;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr v0, p4

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v0, p4

    .line 17
    :goto_1
    and-int/lit8 p4, p4, 0x30

    .line 19
    if-nez p4, :cond_3

    .line 21
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 24
    move-result p4

    .line 25
    if-eqz p4, :cond_2

    .line 27
    const/16 p4, 0x20

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    const/16 p4, 0x10

    .line 32
    :goto_2
    or-int/2addr v0, p4

    .line 33
    :cond_3
    and-int/lit16 p4, v0, 0x93

    .line 35
    const/16 v1, 0x92

    .line 37
    if-ne p4, v1, :cond_5

    .line 39
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->n()Z

    .line 42
    move-result p4

    .line 43
    if-nez p4, :cond_4

    .line 45
    goto :goto_3

    .line 46
    :cond_4
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 49
    return-void

    .line 50
    :cond_5
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 53
    move-result p4

    .line 54
    if-eqz p4, :cond_6

    .line 56
    const/4 p4, -0x1

    .line 57
    const-string v1, "androidx.constraintlayout.compose.itemsWithProperties.<anonymous> (MotionCarousel.kt:302)"

    .line 59
    const v2, 0x4dbc1840    # 3.9446323E8f

    .line 62
    invoke-static {v2, v0, p4, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 65
    :cond_6
    iget-object p4, p0, Landroidx/constraintlayout/compose/v1$j;->b:Lkotlin/jvm/functions/Function4;

    .line 67
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$j;->c:Ljava/util/List;

    .line 69
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object p1

    .line 73
    and-int/lit8 v0, v0, 0x70

    .line 75
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    move-result-object v0

    .line 79
    invoke-interface {p4, p1, p2, p3, v0}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_7

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 91
    :cond_7
    return-void
.end method
