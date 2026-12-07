.class final Landroidx/constraintlayout/compose/p$a;
.super Lkotlin/properties/ObservableProperty;
.source "ConstrainScope.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/compose/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/properties/ObservableProperty<",
        "Landroidx/constraintlayout/compose/m0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0082\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\u0008\u00030\u00062\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/p$a;",
        "Lkotlin/properties/ObservableProperty;",
        "Landroidx/constraintlayout/compose/m0;",
        "initialValue",
        "<init>",
        "(Landroidx/constraintlayout/compose/p;Landroidx/constraintlayout/compose/m0;)V",
        "Lkotlin/reflect/KProperty;",
        "property",
        "oldValue",
        "newValue",
        "",
        "e",
        "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/m0;Landroidx/constraintlayout/compose/m0;)V",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/p;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/compose/p;Landroidx/constraintlayout/compose/m0;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/m0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/p$a;->b:Landroidx/constraintlayout/compose/p;

    .line 3
    invoke-direct {p0, p2}, Lkotlin/properties/ObservableProperty;-><init>(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic c(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroidx/constraintlayout/compose/m0;

    .line 3
    check-cast p3, Landroidx/constraintlayout/compose/m0;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/p$a;->e(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/m0;Landroidx/constraintlayout/compose/m0;)V

    .line 8
    return-void
.end method

.method protected e(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/m0;Landroidx/constraintlayout/compose/m0;)V
    .locals 1
    .param p1    # Lkotlin/reflect/KProperty;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/constraintlayout/compose/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/constraintlayout/compose/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KProperty<",
            "*>;",
            "Landroidx/constraintlayout/compose/m0;",
            "Landroidx/constraintlayout/compose/m0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/constraintlayout/compose/p$a;->b:Landroidx/constraintlayout/compose/p;

    .line 3
    invoke-virtual {p2}, Landroidx/constraintlayout/compose/p;->r()Landroidx/constraintlayout/core/parser/h;

    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p1}, Lkotlin/reflect/KCallable;->getName()Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    const-string v0, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    check-cast p3, Landroidx/constraintlayout/compose/n0;

    .line 18
    invoke-virtual {p3}, Landroidx/constraintlayout/compose/n0;->a()Landroidx/constraintlayout/core/parser/e;

    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p2, p1, p3}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 25
    return-void
.end method
