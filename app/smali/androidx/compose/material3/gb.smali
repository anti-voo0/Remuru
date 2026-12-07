.class public final synthetic Landroidx/compose/material3/gb;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/gb;->a:Ljava/lang/Long;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/gb;->b:Ljava/lang/Long;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/gb;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/gb;->a:Ljava/lang/Long;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/gb;->b:Ljava/lang/Long;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/gb;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    check-cast p1, Ljava/lang/Long;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-static {v3, v4, v0, v1, v2}, Landroidx/compose/material3/cb;->y(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;)V

    .line 16
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method
