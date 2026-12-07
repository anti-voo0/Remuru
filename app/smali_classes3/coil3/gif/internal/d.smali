.class public final synthetic Lcoil3/gif/internal/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/graphics/PostProcessor;


# instance fields
.field public final synthetic a:Lcoil3/gif/h;


# direct methods
.method public synthetic constructor <init>(Lcoil3/gif/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/gif/internal/d;->a:Lcoil3/gif/h;

    .line 6
    return-void
.end method


# virtual methods
.method public final onPostProcess(Landroid/graphics/Canvas;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/gif/internal/d;->a:Lcoil3/gif/h;

    .line 3
    invoke-static {v0, p1}, Lcoil3/gif/internal/e;->a(Lcoil3/gif/h;Landroid/graphics/Canvas;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
