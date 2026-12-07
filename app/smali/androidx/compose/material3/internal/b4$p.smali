.class public final Landroidx/compose/material3/internal/b4$p;
.super Ljava/lang/Object;
.source "TextFieldImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/b4;->w(Landroidx/compose/material3/internal/r2;JJJZLkotlin/jvm/functions/Function7;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/animation/core/n3$b<",
        "Landroidx/compose/material3/internal/r2;",
        ">;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/animation/core/z0<",
        "Ljava/lang/Float;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/b4$p;->a:Landroidx/compose/animation/core/z0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/b4$p;->b:Landroidx/compose/animation/core/z0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Landroidx/compose/material3/internal/r2;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x3aa6c997

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object p3, Landroidx/compose/material3/internal/r2;->Focused:Landroidx/compose/material3/internal/r2;

    .line 21
    sget-object v0, Landroidx/compose/material3/internal/r2;->UnfocusedEmpty:Landroidx/compose/material3/internal/r2;

    .line 23
    invoke-interface {p1, p3, v0}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    iget-object p1, p0, Landroidx/compose/material3/internal/b4$p;->a:Landroidx/compose/animation/core/z0;

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-interface {p1, v0, p3}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result p3

    .line 36
    if-nez p3, :cond_3

    .line 38
    sget-object p3, Landroidx/compose/material3/internal/r2;->UnfocusedNotEmpty:Landroidx/compose/material3/internal/r2;

    .line 40
    invoke-interface {p1, p3, v0}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object p1, p0, Landroidx/compose/material3/internal/b4$p;->a:Landroidx/compose/animation/core/z0;

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/compose/material3/internal/b4$p;->b:Landroidx/compose/animation/core/z0;

    .line 52
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 55
    move-result p3

    .line 56
    if-eqz p3, :cond_4

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 61
    :cond_4
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 64
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/internal/b4$p;->d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
