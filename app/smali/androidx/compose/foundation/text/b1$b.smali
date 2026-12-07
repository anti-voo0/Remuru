.class public final Landroidx/compose/foundation/text/b1$b;
.super Ljava/lang/Object;
.source "BasicTextField.kt"

# interfaces
.implements Landroidx/compose/foundation/text/input/internal/selection/q0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/b1;->D(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/o;Landroidx/compose/foundation/m6;ZLandroidx/compose/runtime/h0;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,1038:1\n1906#2,7:1039\n1906#2,7:1046\n1906#2,7:1053\n1906#2,7:1060\n1906#2,7:1067\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n340#1:1039,7\n346#1:1046,7\n352#1:1053,7\n358#1:1060,7\n362#1:1067,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/compose/foundation/text/b1$b",
        "Landroidx/compose/foundation/text/input/internal/selection/q0;",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "selectionState",
        "Lo0/j;",
        "rect",
        "",
        "a",
        "(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "b",
        "()V",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,1038:1\n1906#2,7:1039\n1906#2,7:1046\n1906#2,7:1053\n1906#2,7:1060\n1906#2,7:1067\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n340#1:1039,7\n346#1:1046,7\n352#1:1053,7\n358#1:1060,7\n362#1:1067,7\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/platform/b5;

.field final synthetic b:Lkotlinx/coroutines/r0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/b5;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/b1$b;->a:Landroidx/compose/ui/platform/b5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/b1$b;->b:Lkotlinx/coroutines/r0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Lo0/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/text/b1$b$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/text/b1$b$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/text/b1$b$a;->g:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/text/b1$b$a;->g:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/text/b1$b$a;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/text/b1$b$a;-><init>(Landroidx/compose/foundation/text/b1$b;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/text/b1$b$a;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/text/b1$b$a;->g:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/compose/foundation/text/b1$b$a;->d:Ljava/lang/Object;

    .line 38
    check-cast p1, Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 40
    iget-object p2, v0, Landroidx/compose/foundation/text/b1$b$a;->c:Ljava/lang/Object;

    .line 42
    check-cast p2, Lkotlinx/coroutines/r0;

    .line 44
    iget-object v1, v0, Landroidx/compose/foundation/text/b1$b$a;->b:Ljava/lang/Object;

    .line 46
    check-cast v1, Landroidx/compose/ui/platform/b5;

    .line 48
    iget-object v0, v0, Landroidx/compose/foundation/text/b1$b$a;->a:Ljava/lang/Object;

    .line 50
    check-cast v0, Lo0/j;

    .line 52
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    move-object v7, v1

    .line 56
    move-object v1, v0

    .line 57
    move-object v0, v7

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    throw p1

    .line 67
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 70
    iget-object p3, p0, Landroidx/compose/foundation/text/b1$b;->a:Landroidx/compose/ui/platform/b5;

    .line 72
    iget-object v2, p0, Landroidx/compose/foundation/text/b1$b;->b:Lkotlinx/coroutines/r0;

    .line 74
    iput-object p2, v0, Landroidx/compose/foundation/text/b1$b$a;->a:Ljava/lang/Object;

    .line 76
    iput-object p3, v0, Landroidx/compose/foundation/text/b1$b$a;->b:Ljava/lang/Object;

    .line 78
    iput-object v2, v0, Landroidx/compose/foundation/text/b1$b$a;->c:Ljava/lang/Object;

    .line 80
    iput-object p1, v0, Landroidx/compose/foundation/text/b1$b$a;->d:Ljava/lang/Object;

    .line 82
    iput v3, v0, Landroidx/compose/foundation/text/b1$b$a;->g:I

    .line 84
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->t1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    if-ne v0, v1, :cond_3

    .line 90
    return-object v1

    .line 91
    :cond_3
    move-object v1, p2

    .line 92
    move-object v0, p3

    .line 93
    move-object p2, v2

    .line 94
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D()Z

    .line 97
    move-result p3

    .line 98
    sget-object v2, Landroidx/compose/foundation/text/input/internal/selection/r0;->None:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 100
    const/4 v3, 0x0

    .line 101
    if-nez p3, :cond_4

    .line 103
    move-object p3, v3

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    new-instance p3, Landroidx/compose/foundation/text/b1$b$e;

    .line 107
    invoke-direct {p3, p1, v2, p2, p1}, Landroidx/compose/foundation/text/b1$b$e;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 110
    :goto_2
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->F()Z

    .line 113
    move-result v4

    .line 114
    if-nez v4, :cond_5

    .line 116
    move-object v4, v3

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    new-instance v4, Landroidx/compose/foundation/text/b1$b$f;

    .line 120
    invoke-direct {v4, p1, v2, p2, p1}, Landroidx/compose/foundation/text/b1$b$f;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 123
    :goto_3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->E()Z

    .line 126
    move-result v5

    .line 127
    if-nez v5, :cond_6

    .line 129
    move-object v5, v3

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    new-instance v5, Landroidx/compose/foundation/text/b1$b$g;

    .line 133
    invoke-direct {v5, p1, v2, p2, p1}, Landroidx/compose/foundation/text/b1$b$g;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 136
    :goto_4
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->G()Z

    .line 139
    move-result p2

    .line 140
    sget-object v6, Landroidx/compose/foundation/text/input/internal/selection/r0;->Selection:Landroidx/compose/foundation/text/input/internal/selection/r0;

    .line 142
    if-nez p2, :cond_7

    .line 144
    move-object p2, v3

    .line 145
    goto :goto_5

    .line 146
    :cond_7
    new-instance p2, Landroidx/compose/foundation/text/b1$b$h;

    .line 148
    invoke-direct {p2, p1, v6, p1}, Landroidx/compose/foundation/text/b1$b$h;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 151
    :goto_5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->C()Z

    .line 154
    move-result v6

    .line 155
    if-nez v6, :cond_8

    .line 157
    :goto_6
    move-object v2, p3

    .line 158
    move-object v6, v3

    .line 159
    move-object v3, v4

    .line 160
    move-object v4, v5

    .line 161
    move-object v5, p2

    .line 162
    goto :goto_7

    .line 163
    :cond_8
    new-instance v3, Landroidx/compose/foundation/text/b1$b$i;

    .line 165
    invoke-direct {v3, p1, v2, p1}, Landroidx/compose/foundation/text/b1$b$i;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/selection/r0;Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 168
    goto :goto_6

    .line 169
    :goto_7
    invoke-interface/range {v0 .. v6}, Landroidx/compose/ui/platform/b5;->d(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 172
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    return-object p1
.end method

.method public b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/b1$b;->a:Landroidx/compose/ui/platform/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->getStatus()Landroidx/compose/ui/platform/d5;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/ui/platform/d5;->Shown:Landroidx/compose/ui/platform/d5;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/compose/foundation/text/b1$b;->a:Landroidx/compose/ui/platform/b5;

    .line 13
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->c()V

    .line 16
    :cond_0
    return-void
.end method
