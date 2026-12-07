.class final Landroidx/constraintlayout/compose/p$b;
.super Lkotlin/properties/ObservableProperty;
.source "ConstrainScope.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/compose/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/properties/ObservableProperty<",
        "Landroidx/compose/ui/unit/i;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u0008\u0082\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J.\u0010\r\u001a\u00020\u000c2\n\u0010\t\u001a\u0006\u0012\u0002\u0008\u00030\u00082\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/p$b;",
        "Lkotlin/properties/ObservableProperty;",
        "Landroidx/compose/ui/unit/i;",
        "initialValue",
        "",
        "nameOverride",
        "<init>",
        "(Landroidx/constraintlayout/compose/p;FLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lkotlin/reflect/KProperty;",
        "property",
        "oldValue",
        "newValue",
        "",
        "e",
        "(Lkotlin/reflect/KProperty;FF)V",
        "b",
        "Ljava/lang/String;",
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
.field private final b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field final synthetic c:Landroidx/constraintlayout/compose/p;


# direct methods
.method private constructor <init>(Landroidx/constraintlayout/compose/p;FLjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 3
    iput-object p1, p0, Landroidx/constraintlayout/compose/p$b;->c:Landroidx/constraintlayout/compose/p;

    .line 4
    invoke-static {p2}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    move-result-object p1

    invoke-direct {p0, p1}, Lkotlin/properties/ObservableProperty;-><init>(Ljava/lang/Object;)V

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/p$b;->b:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/constraintlayout/compose/p;FLjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/p$b;-><init>(Landroidx/constraintlayout/compose/p;FLjava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/constraintlayout/compose/p;FLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/p$b;-><init>(Landroidx/constraintlayout/compose/p;FLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic c(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroidx/compose/ui/unit/i;

    .line 3
    invoke-virtual {p2}, Landroidx/compose/ui/unit/i;->u()F

    .line 6
    move-result p2

    .line 7
    check-cast p3, Landroidx/compose/ui/unit/i;

    .line 9
    invoke-virtual {p3}, Landroidx/compose/ui/unit/i;->u()F

    .line 12
    move-result p3

    .line 13
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/p$b;->e(Lkotlin/reflect/KProperty;FF)V

    .line 16
    return-void
.end method

.method protected e(Lkotlin/reflect/KProperty;FF)V
    .locals 1
    .param p1    # Lkotlin/reflect/KProperty;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KProperty<",
            "*>;FF)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result p2

    .line 5
    if-nez p2, :cond_1

    .line 7
    iget-object p2, p0, Landroidx/constraintlayout/compose/p$b;->c:Landroidx/constraintlayout/compose/p;

    .line 9
    invoke-virtual {p2}, Landroidx/constraintlayout/compose/p;->r()Landroidx/constraintlayout/core/parser/h;

    .line 12
    move-result-object p2

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/compose/p$b;->b:Ljava/lang/String;

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-interface {p1}, Lkotlin/reflect/KCallable;->getName()Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    :cond_0
    invoke-virtual {p2, v0, p3}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 24
    :cond_1
    return-void
.end method
