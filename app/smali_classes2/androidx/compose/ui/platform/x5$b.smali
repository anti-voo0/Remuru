.class public final Landroidx/compose/ui/platform/x5$b;
.super Ljava/lang/Object;
.source "WindowRecomposer.android.kt"

# interfaces
.implements Landroidx/lifecycle/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/x5;->c(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Landroidx/lifecycle/d0;)Landroidx/compose/runtime/w6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/x5$b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/compose/ui/platform/x5$b",
        "Landroidx/lifecycle/j0;",
        "Landroidx/lifecycle/o0;",
        "source",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "k",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/r0;

.field final synthetic b:Landroidx/compose/runtime/u5;

.field final synthetic c:Landroidx/compose/runtime/w6;

.field final synthetic d:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/platform/v2;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/u5;Landroidx/compose/runtime/w6;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/runtime/u5;",
            "Landroidx/compose/runtime/w6;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/platform/v2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/x5$b;->a:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/x5$b;->b:Landroidx/compose/runtime/u5;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/platform/x5$b;->c:Landroidx/compose/runtime/w6;

    .line 7
    iput-object p4, p0, Landroidx/compose/ui/platform/x5$b;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 9

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/x5$b$a;->a:[I

    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 9
    packed-switch p2, :pswitch_data_0

    .line 12
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 14
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 17
    throw p1

    .line 18
    :pswitch_0
    return-void

    .line 19
    :pswitch_1
    iget-object p1, p0, Landroidx/compose/ui/platform/x5$b;->c:Landroidx/compose/runtime/w6;

    .line 21
    invoke-virtual {p1}, Landroidx/compose/runtime/w6;->x0()V

    .line 24
    return-void

    .line 25
    :pswitch_2
    iget-object p1, p0, Landroidx/compose/ui/platform/x5$b;->c:Landroidx/compose/runtime/w6;

    .line 27
    invoke-virtual {p1}, Landroidx/compose/runtime/w6;->X0()V

    .line 30
    return-void

    .line 31
    :pswitch_3
    iget-object p1, p0, Landroidx/compose/ui/platform/x5$b;->b:Landroidx/compose/runtime/u5;

    .line 33
    if-eqz p1, :cond_0

    .line 35
    invoke-virtual {p1}, Landroidx/compose/runtime/u5;->l()V

    .line 38
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/x5$b;->c:Landroidx/compose/runtime/w6;

    .line 40
    invoke-virtual {p1}, Landroidx/compose/runtime/w6;->o1()V

    .line 43
    return-void

    .line 44
    :pswitch_4
    iget-object v0, p0, Landroidx/compose/ui/platform/x5$b;->a:Lkotlinx/coroutines/r0;

    .line 46
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 48
    new-instance v3, Landroidx/compose/ui/platform/x5$b$b;

    .line 50
    iget-object v4, p0, Landroidx/compose/ui/platform/x5$b;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 52
    iget-object v5, p0, Landroidx/compose/ui/platform/x5$b;->c:Landroidx/compose/runtime/w6;

    .line 54
    const/4 v8, 0x0

    .line 55
    move-object v7, p0

    .line 56
    move-object v6, p1

    .line 57
    invoke-direct/range {v3 .. v8}, Landroidx/compose/ui/platform/x5$b$b;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/runtime/w6;Landroidx/lifecycle/o0;Landroidx/compose/ui/platform/x5$b;Lkotlin/coroutines/Continuation;)V

    .line 60
    const/4 v4, 0x1

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 66
    return-void

    .line 9
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
