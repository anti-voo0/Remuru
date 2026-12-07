.class final Landroidx/compose/ui/viewinterop/o$i;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidView.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/viewinterop/o;->d(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/compose/ui/node/l0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/node/l0;",
        "d",
        "()Landroidx/compose/ui/node/l0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/content/Context;",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/runtime/m0;

.field final synthetic e:Landroidx/compose/runtime/saveable/w;

.field final synthetic f:I

.field final synthetic g:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/saveable/w;ILandroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Landroidx/compose/runtime/m0;",
            "Landroidx/compose/runtime/saveable/w;",
            "I",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/o$i;->b:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/o$i;->c:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/viewinterop/o$i;->d:Landroidx/compose/runtime/m0;

    .line 7
    iput-object p4, p0, Landroidx/compose/ui/viewinterop/o$i;->e:Landroidx/compose/runtime/saveable/w;

    .line 9
    iput p5, p0, Landroidx/compose/ui/viewinterop/o$i;->f:I

    .line 11
    iput-object p6, p0, Landroidx/compose/ui/viewinterop/o$i;->g:Landroid/view/View;

    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 17
    return-void
.end method


# virtual methods
.method public final d()Landroidx/compose/ui/node/l0;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/viewinterop/ViewFactoryHolder;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/o$i;->b:Landroid/content/Context;

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/viewinterop/o$i;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/ui/viewinterop/o$i;->d:Landroidx/compose/runtime/m0;

    .line 9
    iget-object v4, p0, Landroidx/compose/ui/viewinterop/o$i;->e:Landroidx/compose/runtime/saveable/w;

    .line 11
    iget v5, p0, Landroidx/compose/ui/viewinterop/o$i;->f:I

    .line 13
    iget-object v6, p0, Landroidx/compose/ui/viewinterop/o$i;->g:Landroid/view/View;

    .line 15
    const-string v7, "null cannot be cast to non-null type androidx.compose.ui.node.Owner"

    .line 17
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    check-cast v6, Landroidx/compose/ui/node/z1;

    .line 22
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/viewinterop/ViewFactoryHolder;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/saveable/w;ILandroidx/compose/ui/node/z1;)V

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->F()Landroidx/compose/ui/node/l0;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/viewinterop/o$i;->d()Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
