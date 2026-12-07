.class public final synthetic Landroidx/compose/runtime/saveable/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    check-cast p1, Ljava/util/Map;

    .line 3
    new-instance v0, Landroidx/compose/runtime/saveable/t;

    .line 5
    invoke-direct {v0, p1}, Landroidx/compose/runtime/saveable/t;-><init>(Ljava/util/Map;)V

    .line 8
    return-object v0
.end method
