.class public final synthetic Landroidx/core/content/a0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/core/util/z;


# instance fields
.field public final synthetic a:Ljava/lang/Class;

.field public final synthetic b:Landroidx/core/util/z;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Landroidx/core/util/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/content/a0;->a:Ljava/lang/Class;

    .line 6
    iput-object p2, p0, Landroidx/core/content/a0;->b:Landroidx/core/util/z;

    .line 8
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/content/a0;->a:Ljava/lang/Class;

    .line 3
    iget-object v1, p0, Landroidx/core/content/a0;->b:Landroidx/core/util/z;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/core/content/l$d;->e(Ljava/lang/Class;Landroidx/core/util/z;Ljava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
