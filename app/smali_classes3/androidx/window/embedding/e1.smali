.class public final synthetic Landroidx/window/embedding/e1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/window/extensions/core/util/function/Function;


# instance fields
.field public final synthetic a:Landroidx/window/embedding/h1;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/embedding/h1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/e1;->a:Landroidx/window/embedding/h1;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/e1;->a:Landroidx/window/embedding/h1;

    .line 3
    check-cast p1, Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;

    .line 5
    invoke-static {v0, p1}, Landroidx/window/embedding/h1;->c(Landroidx/window/embedding/h1;Landroidx/window/extensions/embedding/ActivityStackAttributesCalculatorParams;)Landroidx/window/extensions/embedding/ActivityStackAttributes;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
