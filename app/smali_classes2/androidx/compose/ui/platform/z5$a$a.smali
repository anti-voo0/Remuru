.class final Landroidx/compose/ui/platform/z5$a$a;
.super Lkotlin/jvm/internal/Lambda;
.source "Wrapper.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/z5$a;->e(Landroidx/compose/ui/platform/l1;)V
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,169:1\n1047#2,6:170\n1047#2,6:176\n*S KotlinDebug\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$2\n*L\n127#1:170,6\n128#1:176,6\n*E\n"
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,169:1\n1047#2,6:170\n1047#2,6:176\n*S KotlinDebug\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$2\n*L\n127#1:170,6\n128#1:176,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/z5;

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
.method constructor <init>(Landroidx/compose/ui/platform/z5;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/z5;",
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
    iput-object p1, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/z5$a$a;->c:Landroidx/compose/ui/platform/l1;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/platform/z5$a$a;->d:Lkotlin/jvm/functions/Function2;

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
        endOffset = 0x1631
        key = -0x66c1ecc8
        startOffset = 0x14a3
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
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_7

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:126)"

    .line 26
    const v1, -0x66c1ecc8

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 35
    invoke-virtual {p2}, Landroidx/compose/ui/platform/z5;->n()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 38
    move-result-object p2

    .line 39
    iget-object v0, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 41
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    iget-object v1, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 47
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 50
    move-result-object v3

    .line 51
    const/4 v4, 0x0

    .line 52
    if-nez v0, :cond_2

    .line 54
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 56
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 59
    move-result-object v0

    .line 60
    if-ne v3, v0, :cond_3

    .line 62
    :cond_2
    new-instance v3, Landroidx/compose/ui/platform/z5$a$a$a;

    .line 64
    invoke-direct {v3, v1, v4}, Landroidx/compose/ui/platform/z5$a$a$a;-><init>(Landroidx/compose/ui/platform/z5;Lkotlin/coroutines/Continuation;)V

    .line 67
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 70
    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 72
    invoke-static {p2, v3, p1, v2}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 75
    iget-object p2, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 77
    invoke-virtual {p2}, Landroidx/compose/ui/platform/z5;->n()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 80
    move-result-object p2

    .line 81
    iget-object v0, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 83
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 86
    move-result v0

    .line 87
    iget-object v1, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 89
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    if-nez v0, :cond_4

    .line 95
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 97
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 100
    move-result-object v0

    .line 101
    if-ne v3, v0, :cond_5

    .line 103
    :cond_4
    new-instance v3, Landroidx/compose/ui/platform/z5$a$a$b;

    .line 105
    invoke-direct {v3, v1, v4}, Landroidx/compose/ui/platform/z5$a$a$b;-><init>(Landroidx/compose/ui/platform/z5;Lkotlin/coroutines/Continuation;)V

    .line 108
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 111
    :cond_5
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 113
    invoke-static {p2, v3, p1, v2}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 116
    iget-object p2, p0, Landroidx/compose/ui/platform/z5$a$a;->c:Landroidx/compose/ui/platform/l1;

    .line 118
    iget-object v0, p0, Landroidx/compose/ui/platform/z5$a$a;->b:Landroidx/compose/ui/platform/z5;

    .line 120
    invoke-virtual {v0}, Landroidx/compose/ui/platform/z5;->n()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 123
    move-result-object v0

    .line 124
    iget-object v1, p0, Landroidx/compose/ui/platform/z5$a$a;->d:Lkotlin/jvm/functions/Function2;

    .line 126
    invoke-virtual {p2, v0, v1, p1, v2}, Landroidx/compose/ui/platform/l1;->a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 129
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_6

    .line 135
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 138
    :cond_6
    return-void

    .line 139
    :cond_7
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 142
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/z5$a$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
