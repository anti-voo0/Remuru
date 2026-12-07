.class public final synthetic Ln0/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/runtime/snapshots/h;


# instance fields
.field public final synthetic a:Ln0/b;


# direct methods
.method public synthetic constructor <init>(Ln0/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ln0/d;->a:Ln0/b;

    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ln0/d;->a:Ln0/b;

    .line 3
    invoke-static {v0}, Ln0/e;->a(Ln0/b;)V

    .line 6
    return-void
.end method
