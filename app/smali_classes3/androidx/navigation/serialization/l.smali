.class public final synthetic Landroidx/navigation/serialization/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/navigation/serialization/g;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/serialization/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/serialization/l;->a:Landroidx/navigation/serialization/g;

    .line 6
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/l;->a:Landroidx/navigation/serialization/g;

    .line 3
    check-cast p1, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    move-result p1

    .line 9
    check-cast p2, Ljava/lang/String;

    .line 11
    check-cast p3, Landroidx/navigation/g3;

    .line 13
    invoke-static {v0, p1, p2, p3}, Landroidx/navigation/serialization/p;->d(Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
