.class public final synthetic Landroidx/navigation/serialization/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Ljava/util/Map;

.field public final synthetic b:Landroidx/navigation/serialization/g;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Map;Landroidx/navigation/serialization/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/serialization/m;->a:Ljava/util/Map;

    .line 6
    iput-object p2, p0, Landroidx/navigation/serialization/m;->b:Landroidx/navigation/serialization/g;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/m;->a:Ljava/util/Map;

    .line 3
    iget-object v1, p0, Landroidx/navigation/serialization/m;->b:Landroidx/navigation/serialization/g;

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p1

    .line 11
    check-cast p2, Ljava/lang/String;

    .line 13
    check-cast p3, Landroidx/navigation/g3;

    .line 15
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/navigation/serialization/p;->a(Ljava/util/Map;Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
