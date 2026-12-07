.class public final synthetic Landroidx/compose/ui/text/font/e0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/font/f0;

.field public final synthetic b:Landroidx/compose/ui/text/font/s1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/font/f0;Landroidx/compose/ui/text/font/s1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/font/e0;->a:Landroidx/compose/ui/text/font/f0;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/text/font/e0;->b:Landroidx/compose/ui/text/font/s1;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/e0;->a:Landroidx/compose/ui/text/font/f0;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/font/e0;->b:Landroidx/compose/ui/text/font/s1;

    .line 5
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/text/font/f0;->f(Landroidx/compose/ui/text/font/f0;Landroidx/compose/ui/text/font/s1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/font/v1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
