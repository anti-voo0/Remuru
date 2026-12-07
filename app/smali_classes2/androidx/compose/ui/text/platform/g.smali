.class public final synthetic Landroidx/compose/ui/text/platform/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/platform/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/platform/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/text/platform/g;->a:Landroidx/compose/ui/text/platform/h;

    .line 6
    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/platform/g;->a:Landroidx/compose/ui/text/platform/h;

    .line 3
    check-cast p1, Landroidx/compose/ui/text/font/y;

    .line 5
    check-cast p2, Landroidx/compose/ui/text/font/v0;

    .line 7
    check-cast p3, Landroidx/compose/ui/text/font/q0;

    .line 9
    check-cast p4, Landroidx/compose/ui/text/font/r0;

    .line 11
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/compose/ui/text/platform/h;->c(Landroidx/compose/ui/text/platform/h;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;)Landroid/graphics/Typeface;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
