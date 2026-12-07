.class public final Landroidx/constraintlayout/compose/e$a;
.super Lkotlin/properties/ObservableProperty;
.source "TransitionScope.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/e;->b(Landroidx/constraintlayout/compose/n2;Ljava/lang/String;)Lkotlin/properties/ObservableProperty;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/properties/ObservableProperty<",
        "TE;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\u0008\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/constraintlayout/compose/e$a",
        "Lkotlin/properties/ObservableProperty;",
        "Lkotlin/reflect/KProperty;",
        "property",
        "oldValue",
        "newValue",
        "",
        "e",
        "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n2;Landroidx/constraintlayout/compose/n2;)V",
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
.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Landroidx/constraintlayout/compose/e;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/n2;Ljava/lang/String;Landroidx/constraintlayout/compose/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/compose/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/constraintlayout/compose/e$a;->b:Ljava/lang/String;

    .line 3
    iput-object p3, p0, Landroidx/constraintlayout/compose/e$a;->c:Landroidx/constraintlayout/compose/e;

    .line 5
    invoke-direct {p0, p1}, Lkotlin/properties/ObservableProperty;-><init>(Ljava/lang/Object;)V

    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic c(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroidx/constraintlayout/compose/n2;

    .line 3
    check-cast p3, Landroidx/constraintlayout/compose/n2;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/e$a;->e(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n2;Landroidx/constraintlayout/compose/n2;)V

    .line 8
    return-void
.end method

.method protected e(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/n2;Landroidx/constraintlayout/compose/n2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KProperty<",
            "*>;TE;TE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/constraintlayout/compose/e$a;->b:Ljava/lang/String;

    .line 3
    if-nez p2, :cond_0

    .line 5
    invoke-interface {p1}, Lkotlin/reflect/KCallable;->getName()Ljava/lang/String;

    .line 8
    move-result-object p2

    .line 9
    :cond_0
    if-eqz p3, :cond_1

    .line 11
    iget-object p1, p0, Landroidx/constraintlayout/compose/e$a;->c:Landroidx/constraintlayout/compose/e;

    .line 13
    invoke-static {p1}, Landroidx/constraintlayout/compose/e;->a(Landroidx/constraintlayout/compose/e;)Ljava/util/Map;

    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p3}, Landroidx/constraintlayout/compose/n2;->getName()Ljava/lang/String;

    .line 20
    move-result-object p3

    .line 21
    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    :cond_1
    return-void
.end method
