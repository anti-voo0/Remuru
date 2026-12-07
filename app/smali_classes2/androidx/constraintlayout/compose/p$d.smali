.class public final Landroidx/constraintlayout/compose/p$d;
.super Lkotlin/properties/ObservableProperty;
.source "ConstrainScope.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/p;-><init>(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/properties/ObservableProperty<",
        "Landroidx/constraintlayout/compose/n3;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\u0008\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "androidx/constraintlayout/compose/p$d",
        "Lkotlin/properties/ObservableProperty;",
        "Landroidx/constraintlayout/compose/n3;",
        "Lkotlin/reflect/KProperty;",
        "property",
        "oldValue",
        "newValue",
        "",
        "e",
        "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n3;Landroidx/constraintlayout/compose/n3;)V",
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
.method constructor <init>(Landroidx/constraintlayout/compose/p;Landroidx/constraintlayout/compose/n3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/p$d;->b:Landroidx/constraintlayout/compose/p;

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
    check-cast p2, Landroidx/constraintlayout/compose/n3;

    .line 3
    check-cast p3, Landroidx/constraintlayout/compose/n3;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/p$d;->e(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n3;Landroidx/constraintlayout/compose/n3;)V

    .line 8
    return-void
.end method

.method protected e(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n3;Landroidx/constraintlayout/compose/n3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KProperty<",
            "*>;",
            "Landroidx/constraintlayout/compose/n3;",
            "Landroidx/constraintlayout/compose/n3;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/constraintlayout/compose/p$d;->b:Landroidx/constraintlayout/compose/p;

    .line 3
    invoke-virtual {p2}, Landroidx/constraintlayout/compose/p;->r()Landroidx/constraintlayout/core/parser/h;

    .line 6
    move-result-object p2

    .line 7
    invoke-interface {p1}, Lkotlin/reflect/KCallable;->getName()Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p3}, Landroidx/constraintlayout/compose/n3;->d()Ljava/lang/String;

    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p2, p1, p3}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    return-void
.end method
