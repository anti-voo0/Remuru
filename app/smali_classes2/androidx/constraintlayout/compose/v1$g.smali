.class final Landroidx/constraintlayout/compose/v1$g;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionCarousel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/v1;->b(Landroidx/constraintlayout/compose/i2;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "(Landroidx/compose/runtime/h0;I)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Z

.field final synthetic c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/constraintlayout/compose/a2;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/constraintlayout/compose/e2;

.field final synthetic e:Ljava/lang/String;

.field final synthetic f:I

.field final synthetic g:I


# direct methods
.method constructor <init>(ZLandroidx/compose/runtime/d9;Landroidx/constraintlayout/compose/e2;Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Landroidx/constraintlayout/compose/a2;",
            ">;",
            "Landroidx/constraintlayout/compose/e2;",
            "Ljava/lang/String;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/compose/v1$g;->b:Z

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/v1$g;->c:Landroidx/compose/runtime/d9;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/v1$g;->d:Landroidx/constraintlayout/compose/e2;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/v1$g;->e:Ljava/lang/String;

    .line 9
    iput p5, p0, Landroidx/constraintlayout/compose/v1$g;->f:I

    .line 11
    iput p6, p0, Landroidx/constraintlayout/compose/v1$g;->g:I

    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 17
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->n()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 16
    return-void

    .line 17
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 23
    const-string v0, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)"

    .line 25
    const v1, -0x786c17f5

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_2
    iget-boolean p2, p0, Landroidx/constraintlayout/compose/v1$g;->b:Z

    .line 34
    if-eqz p2, :cond_4

    .line 36
    iget-object p2, p0, Landroidx/constraintlayout/compose/v1$g;->c:Landroidx/compose/runtime/d9;

    .line 38
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Landroidx/constraintlayout/compose/a2;

    .line 44
    invoke-interface {p2}, Landroidx/constraintlayout/compose/a2;->b()Z

    .line 47
    move-result p2

    .line 48
    const/4 v0, 0x0

    .line 49
    if-eqz p2, :cond_3

    .line 51
    const p2, -0x789640d7

    .line 54
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 57
    iget-object p2, p0, Landroidx/constraintlayout/compose/v1$g;->d:Landroidx/constraintlayout/compose/e2;

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    iget-object v2, p0, Landroidx/constraintlayout/compose/v1$g;->e:Ljava/lang/String;

    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    iget v2, p0, Landroidx/constraintlayout/compose/v1$g;->f:I

    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {p2, v1, p1, v0}, Landroidx/constraintlayout/compose/e2;->n(Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 81
    move-result-object p2

    .line 82
    iget-object v1, p0, Landroidx/constraintlayout/compose/v1$g;->c:Landroidx/compose/runtime/d9;

    .line 84
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroidx/constraintlayout/compose/a2;

    .line 90
    iget v2, p0, Landroidx/constraintlayout/compose/v1$g;->g:I

    .line 92
    invoke-interface {v1, v2, p2}, Landroidx/constraintlayout/compose/a2;->c(ILandroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;

    .line 95
    move-result-object p2

    .line 96
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    move-result-object v0

    .line 100
    check-cast p2, Landroidx/compose/runtime/internal/z;

    .line 102
    invoke-virtual {p2, p1, v0}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 108
    goto :goto_1

    .line 109
    :cond_3
    const p2, -0x78933407

    .line 112
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 115
    iget-object p2, p0, Landroidx/constraintlayout/compose/v1$g;->c:Landroidx/compose/runtime/d9;

    .line 117
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 120
    move-result-object p2

    .line 121
    check-cast p2, Landroidx/constraintlayout/compose/a2;

    .line 123
    iget v1, p0, Landroidx/constraintlayout/compose/v1$g;->g:I

    .line 125
    invoke-interface {p2, v1}, Landroidx/constraintlayout/compose/a2;->d(I)Lkotlin/jvm/functions/Function2;

    .line 128
    move-result-object p2

    .line 129
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    move-result-object v0

    .line 133
    check-cast p2, Landroidx/compose/runtime/internal/z;

    .line 135
    invoke-virtual {p2, p1, v0}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 141
    :cond_4
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_5

    .line 147
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 150
    :cond_5
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/v1$g;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
