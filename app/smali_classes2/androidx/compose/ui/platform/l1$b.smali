.class final Landroidx/compose/ui/platform/l1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "ComposeViewContext.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/l1;->a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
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
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "(Landroidx/compose/runtime/h0;I)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/AndroidComposeView;

.field final synthetic c:Landroidx/compose/ui/platform/l1;

.field final synthetic d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/AndroidComposeView;",
            "Landroidx/compose/ui/platform/l1;",
            "Lkotlin/jvm/functions/Function2<",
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
    iput-object p1, p0, Landroidx/compose/ui/platform/l1$b;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/l1$b;->c:Landroidx/compose/ui/platform/l1;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/platform/l1$b;->d:Lkotlin/jvm/functions/Function2;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4cfc
        key = 0x4e86c15f
        startOffset = 0x4a51
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_4

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.ui.platform.ComposeViewContext.ProvideCompositionLocals.<anonymous> (ComposeViewContext.android.kt:436)"

    .line 27
    const v1, 0x4e86c15f

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-boolean p2, Landroidx/compose/ui/l;->l:Z

    .line 36
    if-eqz p2, :cond_2

    .line 38
    const p2, 0x33a1c282

    .line 41
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 44
    iget-object p2, p0, Landroidx/compose/ui/platform/l1$b;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 46
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 49
    move-result-object p2

    .line 50
    iget-object v0, p0, Landroidx/compose/ui/platform/l1$b;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    iget-object v1, p0, Landroidx/compose/ui/platform/l1$b;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 57
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->F0()Landroidx/compose/ui/platform/s5;

    .line 60
    move-result-object v1

    .line 61
    invoke-static {p2, v0, v1, p1, v2}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt;->t(Landroid/content/Context;Landroid/view/View;Landroidx/compose/ui/platform/s5;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/o0;

    .line 64
    move-result-object p2

    .line 65
    invoke-static {}, Landroidx/compose/ui/f0;->d()Landroidx/compose/runtime/g6;

    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 72
    move-result-object p2

    .line 73
    new-instance v0, Landroidx/compose/ui/platform/l1$b$a;

    .line 75
    iget-object v1, p0, Landroidx/compose/ui/platform/l1$b;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 77
    iget-object v2, p0, Landroidx/compose/ui/platform/l1$b;->c:Landroidx/compose/ui/platform/l1;

    .line 79
    iget-object v4, p0, Landroidx/compose/ui/platform/l1$b;->d:Lkotlin/jvm/functions/Function2;

    .line 81
    invoke-direct {v0, v1, v2, v4}, Landroidx/compose/ui/platform/l1$b$a;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)V

    .line 84
    const/16 v1, 0x36

    .line 86
    const v2, -0x54de2346

    .line 89
    invoke-static {v2, v3, v0, p1, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 92
    move-result-object v0

    .line 93
    sget v1, Landroidx/compose/runtime/h6;->i:I

    .line 95
    or-int/lit8 v1, v1, 0x30

    .line 97
    invoke-static {p2, v0, p1, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 100
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 103
    goto :goto_1

    .line 104
    :cond_2
    const p2, 0x33a80f5b

    .line 107
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 110
    iget-object p2, p0, Landroidx/compose/ui/platform/l1$b;->b:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 112
    iget-object v0, p0, Landroidx/compose/ui/platform/l1$b;->c:Landroidx/compose/ui/platform/l1;

    .line 114
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->u()Landroidx/compose/ui/platform/n0;

    .line 117
    move-result-object v0

    .line 118
    iget-object v1, p0, Landroidx/compose/ui/platform/l1$b;->d:Lkotlin/jvm/functions/Function2;

    .line 120
    invoke-static {p2, v0, v1, p1, v2}, Landroidx/compose/ui/platform/o1;->a(Landroidx/compose/ui/node/z1;Landroidx/compose/ui/platform/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 123
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 126
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_3

    .line 132
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 135
    :cond_3
    return-void

    .line 136
    :cond_4
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 139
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/l1$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
