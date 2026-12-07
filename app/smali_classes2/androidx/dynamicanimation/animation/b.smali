.class public final synthetic Landroidx/dynamicanimation/animation/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/dynamicanimation/animation/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/dynamicanimation/animation/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/dynamicanimation/animation/b;->a:Landroidx/dynamicanimation/animation/c;

    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/b;->a:Landroidx/dynamicanimation/animation/c;

    .line 3
    invoke-static {v0}, Landroidx/dynamicanimation/animation/c;->a(Landroidx/dynamicanimation/animation/c;)V

    .line 6
    return-void
.end method
