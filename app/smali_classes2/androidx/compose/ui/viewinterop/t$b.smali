.class final Landroidx/compose/ui/viewinterop/t$b;
.super Lkotlin/jvm/internal/Lambda;
.source "FocusGroupNode.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/viewinterop/t;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/focus/i;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode$onExit$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n1#2:347\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/focus/i;",
        "",
        "d",
        "(Landroidx/compose/ui/focus/i;)V"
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
        "SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode$onExit$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,346:1\n1#2:347\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/viewinterop/t;


# direct methods
.method constructor <init>(Landroidx/compose/ui/viewinterop/t;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/t$b;->b:Landroidx/compose/ui/viewinterop/t;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/focus/i;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t$b;->b:Landroidx/compose/ui/viewinterop/t;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/viewinterop/r;->c(Landroidx/compose/ui/g0$d;)Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    sget-boolean v1, Landroidx/compose/ui/l;->b:Z

    .line 9
    if-eqz v1, :cond_1

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 17
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_8

    .line 23
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 26
    return-void

    .line 27
    :cond_1
    sget-boolean v1, Landroidx/compose/ui/l;->c:Z

    .line 29
    if-nez v1, :cond_8

    .line 31
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_8

    .line 37
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/t$b;->b:Landroidx/compose/ui/viewinterop/t;

    .line 39
    invoke-static {v1}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 46
    move-result-object v1

    .line 47
    iget-object v2, p0, Landroidx/compose/ui/viewinterop/t$b;->b:Landroidx/compose/ui/viewinterop/t;

    .line 49
    invoke-static {v2}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 52
    move-result-object v2

    .line 53
    instance-of v3, v0, Landroid/view/ViewGroup;

    .line 55
    const-string v4, "host view did not take focus"

    .line 57
    if-nez v3, :cond_3

    .line 59
    invoke-virtual {v2}, Landroid/view/View;->requestFocus()Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_2

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 68
    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p1

    .line 72
    :cond_3
    invoke-static {v1, v2, v0}, Landroidx/compose/ui/viewinterop/r;->b(Landroidx/compose/ui/focus/y;Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 75
    move-result-object v1

    .line 76
    invoke-interface {p1}, Landroidx/compose/ui/focus/i;->c()I

    .line 79
    move-result v3

    .line 80
    invoke-static {v3}, Landroidx/compose/ui/focus/p;->c(I)Ljava/lang/Integer;

    .line 83
    move-result-object v3

    .line 84
    if-eqz v3, :cond_4

    .line 86
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 89
    move-result v3

    .line 90
    goto :goto_0

    .line 91
    :cond_4
    const/16 v3, 0x82

    .line 93
    :goto_0
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 96
    move-result-object v5

    .line 97
    iget-object v6, p0, Landroidx/compose/ui/viewinterop/t$b;->b:Landroidx/compose/ui/viewinterop/t;

    .line 99
    invoke-virtual {v6}, Landroidx/compose/ui/viewinterop/t;->ic()Landroid/view/View;

    .line 102
    move-result-object v7

    .line 103
    if-eqz v7, :cond_5

    .line 105
    move-object v7, v2

    .line 106
    check-cast v7, Landroid/view/ViewGroup;

    .line 108
    invoke-virtual {v6}, Landroidx/compose/ui/viewinterop/t;->ic()Landroid/view/View;

    .line 111
    move-result-object v6

    .line 112
    invoke-virtual {v5, v7, v6, v3}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 115
    move-result-object v5

    .line 116
    goto :goto_1

    .line 117
    :cond_5
    move-object v6, v2

    .line 118
    check-cast v6, Landroid/view/ViewGroup;

    .line 120
    invoke-virtual {v5, v6, v1, v3}, Landroid/view/FocusFinder;->findNextFocusFromRect(Landroid/view/ViewGroup;Landroid/graphics/Rect;I)Landroid/view/View;

    .line 123
    move-result-object v5

    .line 124
    :goto_1
    if-eqz v5, :cond_6

    .line 126
    invoke-static {v0, v5}, Landroidx/compose/ui/viewinterop/r;->a(Landroid/view/View;Landroid/view/View;)Z

    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_6

    .line 132
    invoke-virtual {v5, v3, v1}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 135
    invoke-interface {p1}, Landroidx/compose/ui/focus/i;->a()V

    .line 138
    return-void

    .line 139
    :cond_6
    invoke-virtual {v2}, Landroid/view/View;->requestFocus()Z

    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_7

    .line 145
    goto :goto_2

    .line 146
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 148
    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 151
    throw p1

    .line 152
    :cond_8
    :goto_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/focus/i;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/viewinterop/t$b;->d(Landroidx/compose/ui/focus/i;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
