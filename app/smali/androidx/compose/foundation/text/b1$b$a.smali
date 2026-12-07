.class final Landroidx/compose/foundation/text/b1$b$a;
.super Lkotlin/coroutines/jvm/internal/ContinuationImpl;
.source "BasicTextField.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/b1$b;->a(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1"
    f = "BasicTextField.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x150
    }
    m = "showTextToolbar"
    n = {
        "rect",
        "$this$showTextToolbar_u24lambda_u240"
    }
    s = {
        "L$0",
        "L$3"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field synthetic e:Ljava/lang/Object;

.field final synthetic f:Landroidx/compose/foundation/text/b1$b;

.field g:I


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/b1$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/b1$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/b1$b$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/b1$b$a;->f:Landroidx/compose/foundation/text/b1$b;

    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/b1$b$a;->e:Ljava/lang/Object;

    .line 3
    iget p1, p0, Landroidx/compose/foundation/text/b1$b$a;->g:I

    .line 5
    const/high16 v0, -0x80000000

    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Landroidx/compose/foundation/text/b1$b$a;->g:I

    .line 10
    iget-object p1, p0, Landroidx/compose/foundation/text/b1$b$a;->f:Landroidx/compose/foundation/text/b1$b;

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, v0, p0}, Landroidx/compose/foundation/text/b1$b;->a(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
