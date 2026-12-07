.class public final Landroidx/compose/ui/platform/b6;
.super Ljava/lang/Object;
.source "Wrapper.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/Wrapper_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a.\u0010\r\u001a\u00020\u000c*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0002\u0008\nH\u0001\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/ui/node/l0;",
        "container",
        "Landroidx/compose/runtime/a;",
        "a",
        "(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/a;",
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "Landroidx/compose/ui/platform/l1;",
        "composeViewContext",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "Landroidx/compose/runtime/l0;",
        "b",
        "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/l0;",
        "Landroid/view/ViewGroup$LayoutParams;",
        "Landroid/view/ViewGroup$LayoutParams;",
        "DefaultLayoutParams",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/Wrapper_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroid/view/ViewGroup$LayoutParams;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 7
    sput-object v0, Landroidx/compose/ui/platform/b6;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 9
    return-void
.end method

.method public static final a(Landroidx/compose/ui/node/l0;)Landroidx/compose/runtime/a;
    .locals 1
    .param p0    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/node/l0;",
            ")",
            "Landroidx/compose/runtime/a<",
            "Landroidx/compose/ui/node/l0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/node/t2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/a;-><init>(Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method public static final b(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/compose/ui/platform/l1;Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/l0;
    .locals 4
    .param p0    # Landroidx/compose/ui/platform/AbstractComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/platform/l1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/platform/AbstractComposeView;",
            "Landroidx/compose/ui/platform/l1;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/runtime/l0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/b2;->a:Landroidx/compose/ui/platform/b2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/b2;->b()V

    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-lez v0, :cond_2

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    move-result-object v0

    .line 18
    instance-of v2, v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 20
    if-eqz v2, :cond_0

    .line 22
    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v1

    .line 26
    :goto_0
    if-eqz v0, :cond_1

    .line 28
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->V2(Landroidx/compose/ui/platform/l1;)V

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_1
    move-object v0, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 37
    goto :goto_1

    .line 38
    :goto_2
    if-nez v0, :cond_3

    .line 40
    new-instance v0, Landroidx/compose/ui/platform/AndroidComposeView;

    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v0, v2, p1}, Landroidx/compose/ui/platform/AndroidComposeView;-><init>(Landroid/content/Context;Landroidx/compose/ui/platform/l1;)V

    .line 49
    sget-object v2, Landroidx/compose/ui/platform/b6;->a:Landroid/view/ViewGroup$LayoutParams;

    .line 51
    invoke-virtual {p0, v0, v2}, Landroidx/compose/ui/platform/AbstractComposeView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 54
    :cond_3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->V2(Landroidx/compose/ui/platform/l1;)V

    .line 57
    invoke-virtual {p0}, Landroidx/compose/ui/platform/AbstractComposeView;->o()Landroidx/compose/ui/platform/l1;

    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_4

    .line 63
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->A()V

    .line 66
    const/4 p0, 0x1

    .line 67
    invoke-virtual {v0, p0}, Landroidx/compose/ui/platform/AndroidComposeView;->W2(Z)V

    .line 70
    :cond_4
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_5

    .line 76
    sget p0, Landroidx/compose/ui/i0$b;->M:I

    .line 78
    invoke-virtual {v0, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 81
    move-result-object p0

    .line 82
    if-nez p0, :cond_5

    .line 84
    sget p0, Landroidx/compose/ui/i0$b;->M:I

    .line 86
    new-instance v2, Ljava/util/WeakHashMap;

    .line 88
    invoke-direct {v2}, Ljava/util/WeakHashMap;-><init>()V

    .line 91
    invoke-static {v2}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v0, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 98
    :cond_5
    sget p0, Landroidx/compose/ui/i0$b;->N:I

    .line 100
    invoke-virtual {v0, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 103
    move-result-object p0

    .line 104
    instance-of v2, p0, Landroidx/compose/ui/platform/z5;

    .line 106
    if-eqz v2, :cond_6

    .line 108
    move-object v1, p0

    .line 109
    check-cast v1, Landroidx/compose/ui/platform/z5;

    .line 111
    :cond_6
    if-nez v1, :cond_7

    .line 113
    new-instance v1, Landroidx/compose/ui/platform/z5;

    .line 115
    new-instance p0, Landroidx/compose/ui/node/t2;

    .line 117
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/l0;

    .line 120
    move-result-object v2

    .line 121
    invoke-direct {p0, v2}, Landroidx/compose/runtime/a;-><init>(Ljava/lang/Object;)V

    .line 124
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->i()Landroidx/compose/runtime/m0;

    .line 127
    move-result-object v2

    .line 128
    new-instance v3, Landroidx/compose/runtime/p0;

    .line 130
    invoke-direct {v3, v2, p0}, Landroidx/compose/runtime/p0;-><init>(Landroidx/compose/runtime/m0;Landroidx/compose/runtime/h;)V

    .line 133
    invoke-direct {v1, v0, v3}, Landroidx/compose/ui/platform/z5;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/l0;)V

    .line 136
    sget p0, Landroidx/compose/ui/i0$b;->N:I

    .line 138
    invoke-virtual {v0, p0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 141
    :cond_7
    invoke-virtual {v1, p2}, Landroidx/compose/ui/platform/z5;->c(Lkotlin/jvm/functions/Function2;)V

    .line 144
    invoke-virtual {p1}, Landroidx/compose/ui/platform/l1;->i()Landroidx/compose/runtime/m0;

    .line 147
    move-result-object p0

    .line 148
    new-instance p1, Landroidx/compose/ui/platform/b6$a;

    .line 150
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/b6$a;-><init>(Landroidx/compose/runtime/m0;)V

    .line 153
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/AndroidComposeView;->c3(Landroidx/compose/ui/platform/u2$a;)V

    .line 156
    return-object v1
.end method
