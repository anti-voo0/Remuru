.class public final synthetic Landroidx/window/embedding/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/window/reflection/Consumer2;


# instance fields
.field public final synthetic a:Landroidx/window/embedding/k;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/embedding/k;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/window/embedding/j;->a:Landroidx/window/embedding/k;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/j;->a:Landroidx/window/embedding/k;

    .line 3
    check-cast p1, Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;

    .line 5
    invoke-static {v0, p1}, Landroidx/window/embedding/k;->a(Landroidx/window/embedding/k;Landroidx/window/extensions/embedding/EmbeddedActivityWindowInfo;)V

    .line 8
    return-void
.end method
