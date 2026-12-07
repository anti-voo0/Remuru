.class public final synthetic Landroidx/navigation/serialization/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/j;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/Map;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/j;ILjava/util/Map;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/serialization/o;->a:Lkotlinx/serialization/j;

    .line 6
    iput p2, p0, Landroidx/navigation/serialization/o;->b:I

    .line 8
    iput-object p3, p0, Landroidx/navigation/serialization/o;->c:Ljava/util/Map;

    .line 10
    iput-object p4, p0, Landroidx/navigation/serialization/o;->d:Ljava/lang/String;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/o;->a:Lkotlinx/serialization/j;

    .line 3
    iget v1, p0, Landroidx/navigation/serialization/o;->b:I

    .line 5
    iget-object v2, p0, Landroidx/navigation/serialization/o;->c:Ljava/util/Map;

    .line 7
    iget-object v3, p0, Landroidx/navigation/serialization/o;->d:Ljava/lang/String;

    .line 9
    check-cast p1, Landroidx/navigation/l0;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/navigation/serialization/p;->c(Lkotlinx/serialization/j;ILjava/util/Map;Ljava/lang/String;Landroidx/navigation/l0;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
