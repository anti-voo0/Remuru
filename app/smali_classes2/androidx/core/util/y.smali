.class public final synthetic Landroidx/core/util/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/util/z;


# instance fields
.field public final synthetic a:Landroidx/core/util/z;


# direct methods
.method public synthetic constructor <init>(Landroidx/core/util/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/util/y;->a:Landroidx/core/util/z;

    .line 6
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/util/y;->a:Landroidx/core/util/z;

    .line 3
    invoke-static {v0, p1}, Landroidx/core/util/z;->a(Landroidx/core/util/z;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method
