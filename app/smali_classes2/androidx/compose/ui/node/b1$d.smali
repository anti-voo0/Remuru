.class final Landroidx/compose/ui/node/b1$d;
.super Lkotlin/jvm/internal/Lambda;
.source "MeasurePassDelegate.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/b1;-><init>(Landroidx/compose/ui/node/q0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/b1;


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/b1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/b1$d;->b:Landroidx/compose/ui/node/b1;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/b1$d;->b:Landroidx/compose/ui/node/b1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->u3()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->F2()Landroidx/compose/ui/layout/t2$a;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    move-object v1, v0

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    :goto_1
    iget-object v0, p0, Landroidx/compose/ui/node/b1$d;->b:Landroidx/compose/ui/node/b1;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->C5()Landroidx/compose/ui/node/l0;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroidx/compose/ui/node/p0;->c(Landroidx/compose/ui/node/l0;)Landroidx/compose/ui/node/z1;

    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Landroidx/compose/ui/node/z1;->k0()Landroidx/compose/ui/layout/t2$a;

    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :goto_2
    iget-object v0, p0, Landroidx/compose/ui/node/b1$d;->b:Landroidx/compose/ui/node/b1;

    .line 39
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->S1(Landroidx/compose/ui/node/b1;)Lkotlin/jvm/functions/Function1;

    .line 42
    move-result-object v6

    .line 43
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->R1(Landroidx/compose/ui/node/b1;)Landroidx/compose/ui/graphics/layer/c;

    .line 46
    move-result-object v5

    .line 47
    if-eqz v5, :cond_2

    .line 49
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->u3()Landroidx/compose/ui/node/m1;

    .line 52
    move-result-object v2

    .line 53
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->V1(Landroidx/compose/ui/node/b1;)J

    .line 56
    move-result-wide v3

    .line 57
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->c2(Landroidx/compose/ui/node/b1;)F

    .line 60
    move-result v6

    .line 61
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/ui/layout/t2$a;->L0(Landroidx/compose/ui/layout/t2;JLandroidx/compose/ui/graphics/layer/c;F)V

    .line 64
    return-void

    .line 65
    :cond_2
    if-nez v6, :cond_3

    .line 67
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->u3()Landroidx/compose/ui/node/m1;

    .line 70
    move-result-object v2

    .line 71
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->V1(Landroidx/compose/ui/node/b1;)J

    .line 74
    move-result-wide v3

    .line 75
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->c2(Landroidx/compose/ui/node/b1;)F

    .line 78
    move-result v0

    .line 79
    invoke-virtual {v1, v2, v3, v4, v0}, Landroidx/compose/ui/layout/t2$a;->S(Landroidx/compose/ui/layout/t2;JF)V

    .line 82
    return-void

    .line 83
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/node/b1;->u3()Landroidx/compose/ui/node/m1;

    .line 86
    move-result-object v2

    .line 87
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->V1(Landroidx/compose/ui/node/b1;)J

    .line 90
    move-result-wide v3

    .line 91
    invoke-static {v0}, Landroidx/compose/ui/node/b1;->c2(Landroidx/compose/ui/node/b1;)F

    .line 94
    move-result v5

    .line 95
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/ui/layout/t2$a;->K0(Landroidx/compose/ui/layout/t2;JFLkotlin/jvm/functions/Function1;)V

    .line 98
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/b1$d;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
