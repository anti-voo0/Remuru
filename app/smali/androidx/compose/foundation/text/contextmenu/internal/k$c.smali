.class final Landroidx/compose/foundation/text/contextmenu/internal/k$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AndroidTextContextMenuToolbarProvider.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/contextmenu/internal/k;->a(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$showTextContextMenu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2"
    f = "AndroidTextContextMenuToolbarProvider.android.kt"
    i = {}
    l = {
        0xb6
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider$showTextContextMenu$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/contextmenu/internal/k;

.field final synthetic c:Landroidx/compose/foundation/text/contextmenu/provider/k;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/contextmenu/internal/k;",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/internal/k$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->c:Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/v0;Landroidx/compose/foundation/text/contextmenu/internal/k$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->q(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/v0;Landroidx/compose/foundation/text/contextmenu/internal/k$b;)V

    .line 4
    return-void
.end method

.method public static synthetic l(Landroidx/compose/foundation/text/contextmenu/internal/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->z(Landroidx/compose/foundation/text/contextmenu/internal/k;)V

    .line 4
    return-void
.end method

.method private static final q(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/v0;Landroidx/compose/foundation/text/contextmenu/internal/k$b;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/text/contextmenu/internal/m1;->a:Landroidx/compose/foundation/text/contextmenu/internal/m1;

    .line 3
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p1}, Landroidx/compose/foundation/text/contextmenu/internal/m1;->b(Landroid/view/View;Landroidx/compose/foundation/text/contextmenu/internal/v0;)Landroid/view/ActionMode;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->l(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/ActionMode;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-virtual {p2}, Landroidx/compose/foundation/text/contextmenu/internal/k$b;->close()V

    .line 23
    :cond_0
    return-void
.end method

.method private static final z(Landroidx/compose/foundation/text/contextmenu/internal/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->l(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/ActionMode;

    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroid/view/ActionMode;->finish()V

    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->c:Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 7
    invoke-direct {v0, v1, v2, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)V

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->n(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v2, :cond_0

    .line 11
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_2

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto/16 :goto_5

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    new-instance p1, Landroidx/compose/foundation/text/contextmenu/internal/k$b;

    .line 31
    invoke-direct {p1}, Landroidx/compose/foundation/text/contextmenu/internal/k$b;-><init>()V

    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 36
    iget-object v4, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->c:Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 38
    invoke-static {v1, p1, v4}, Landroidx/compose/foundation/text/contextmenu/internal/k;->k(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/k$b;Landroidx/compose/foundation/text/contextmenu/provider/k;)Landroidx/compose/foundation/text/contextmenu/internal/v0;

    .line 41
    move-result-object v1

    .line 42
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 45
    move-result-object v4

    .line 46
    iget-object v5, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 48
    invoke-static {v5}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v5}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 55
    move-result-object v5

    .line 56
    if-eqz v5, :cond_2

    .line 58
    invoke-virtual {v5}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 61
    move-result-object v5

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object v5, v3

    .line 64
    :goto_0
    if-eq v4, v5, :cond_4

    .line 66
    iget-object v4, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 68
    invoke-static {v4}, Landroidx/compose/foundation/text/contextmenu/internal/k;->o(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;

    .line 71
    move-result-object v4

    .line 72
    if-nez v4, :cond_3

    .line 74
    iget-object v4, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 76
    new-instance v5, Landroidx/compose/foundation/text/contextmenu/internal/l;

    .line 78
    invoke-direct {v5, v4, v1, p1}, Landroidx/compose/foundation/text/contextmenu/internal/l;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroidx/compose/foundation/text/contextmenu/internal/v0;Landroidx/compose/foundation/text/contextmenu/internal/k$b;)V

    .line 81
    invoke-static {v4, v5}, Landroidx/compose/foundation/text/contextmenu/internal/k;->s(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Runnable;)V

    .line 84
    move-object v4, v5

    .line 85
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 87
    invoke-static {v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v1, v4}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    iget-object v4, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 97
    sget-object v5, Landroidx/compose/foundation/text/contextmenu/internal/m1;->a:Landroidx/compose/foundation/text/contextmenu/internal/m1;

    .line 99
    invoke-static {v4}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 102
    move-result-object v6

    .line 103
    invoke-virtual {v5, v6, v1}, Landroidx/compose/foundation/text/contextmenu/internal/m1;->b(Landroid/view/View;Landroidx/compose/foundation/text/contextmenu/internal/v0;)Landroid/view/ActionMode;

    .line 106
    move-result-object v1

    .line 107
    if-nez v1, :cond_5

    .line 109
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    return-object p1

    .line 112
    :cond_5
    invoke-static {v4, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->q(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroid/view/ActionMode;)V

    .line 115
    :goto_1
    :try_start_1
    iput v2, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->a:I

    .line 117
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/contextmenu/internal/k$b;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    if-ne p1, v0, :cond_6

    .line 123
    return-object v0

    .line 124
    :cond_6
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 126
    invoke-static {p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->n(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroidx/compose/runtime/snapshots/q0;

    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Landroidx/compose/runtime/snapshots/q0;->f()V

    .line 133
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 136
    move-result-object p1

    .line 137
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 139
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 146
    move-result-object v0

    .line 147
    if-eqz v0, :cond_7

    .line 149
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 152
    move-result-object v0

    .line 153
    goto :goto_3

    .line 154
    :cond_7
    move-object v0, v3

    .line 155
    :goto_3
    if-eq p1, v0, :cond_9

    .line 157
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 159
    invoke-static {p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->m(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;

    .line 162
    move-result-object p1

    .line 163
    if-nez p1, :cond_8

    .line 165
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 167
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/internal/m;

    .line 169
    invoke-direct {v0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/m;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;)V

    .line 172
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->r(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Runnable;)V

    .line 175
    move-object p1, v0

    .line 176
    :cond_8
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 178
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 185
    goto :goto_4

    .line 186
    :cond_9
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 188
    invoke-static {p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->l(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/ActionMode;

    .line 191
    move-result-object p1

    .line 192
    if-eqz p1, :cond_a

    .line 194
    invoke-virtual {p1}, Landroid/view/ActionMode;->finish()V

    .line 197
    :cond_a
    :goto_4
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 199
    invoke-static {p1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->o(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;

    .line 202
    move-result-object p1

    .line 203
    if-eqz p1, :cond_b

    .line 205
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 207
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 214
    :cond_b
    iget-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 216
    invoke-static {p1, v3}, Landroidx/compose/foundation/text/contextmenu/internal/k;->q(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroid/view/ActionMode;)V

    .line 219
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    return-object p1

    .line 222
    :goto_5
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 224
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->n(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroidx/compose/runtime/snapshots/q0;

    .line 227
    move-result-object v0

    .line 228
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->f()V

    .line 231
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 234
    move-result-object v0

    .line 235
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 237
    invoke-static {v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {v1}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 244
    move-result-object v1

    .line 245
    if-eqz v1, :cond_c

    .line 247
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 250
    move-result-object v1

    .line 251
    goto :goto_6

    .line 252
    :cond_c
    move-object v1, v3

    .line 253
    :goto_6
    if-eq v0, v1, :cond_e

    .line 255
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 257
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->m(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;

    .line 260
    move-result-object v0

    .line 261
    if-nez v0, :cond_d

    .line 263
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 265
    new-instance v1, Landroidx/compose/foundation/text/contextmenu/internal/m;

    .line 267
    invoke-direct {v1, v0}, Landroidx/compose/foundation/text/contextmenu/internal/m;-><init>(Landroidx/compose/foundation/text/contextmenu/internal/k;)V

    .line 270
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->r(Landroidx/compose/foundation/text/contextmenu/internal/k;Ljava/lang/Runnable;)V

    .line 273
    move-object v0, v1

    .line 274
    :cond_d
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 276
    invoke-static {v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 279
    move-result-object v1

    .line 280
    invoke-virtual {v1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 283
    goto :goto_7

    .line 284
    :cond_e
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 286
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->l(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/ActionMode;

    .line 289
    move-result-object v0

    .line 290
    if-eqz v0, :cond_f

    .line 292
    invoke-virtual {v0}, Landroid/view/ActionMode;->finish()V

    .line 295
    :cond_f
    :goto_7
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 297
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/internal/k;->o(Landroidx/compose/foundation/text/contextmenu/internal/k;)Ljava/lang/Runnable;

    .line 300
    move-result-object v0

    .line 301
    if-eqz v0, :cond_10

    .line 303
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 305
    invoke-static {v1}, Landroidx/compose/foundation/text/contextmenu/internal/k;->p(Landroidx/compose/foundation/text/contextmenu/internal/k;)Landroid/view/View;

    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 312
    :cond_10
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->b:Landroidx/compose/foundation/text/contextmenu/internal/k;

    .line 314
    invoke-static {v0, v3}, Landroidx/compose/foundation/text/contextmenu/internal/k;->q(Landroidx/compose/foundation/text/contextmenu/internal/k;Landroid/view/ActionMode;)V

    .line 317
    throw p1
.end method

.method public final n(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/contextmenu/internal/k$c;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/contextmenu/internal/k$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
