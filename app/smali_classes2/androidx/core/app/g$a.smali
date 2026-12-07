.class Landroidx/core/app/g$a;
.super Landroidx/core/app/g;
.source "ActivityOptionsCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field private final c:Landroid/app/ActivityOptions;


# direct methods
.method constructor <init>(Landroid/app/ActivityOptions;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 6
    return-void
.end method


# virtual methods
.method public a()Landroid/graphics/Rect;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 3
    invoke-virtual {v0}, Landroid/app/ActivityOptions;->getLaunchBounds()Landroid/graphics/Rect;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 3
    invoke-virtual {v0}, Landroid/app/ActivityOptions;->getLaunchDisplayId()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k(Landroid/app/PendingIntent;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/ActivityOptions;->requestUsageTimeReport(Landroid/app/PendingIntent;)V

    .line 6
    return-void
.end method

.method public l(Landroid/graphics/Rect;)Landroidx/core/app/g;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/core/app/g$a;

    .line 3
    iget-object v1, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 5
    invoke-virtual {v1, p1}, Landroid/app/ActivityOptions;->setLaunchBounds(Landroid/graphics/Rect;)Landroid/app/ActivityOptions;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Landroidx/core/app/g$a;-><init>(Landroid/app/ActivityOptions;)V

    .line 12
    return-object v0
.end method

.method public m(I)Landroidx/core/app/g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 3
    invoke-virtual {v0, p1}, Landroid/app/ActivityOptions;->setLaunchDisplayId(I)Landroid/app/ActivityOptions;

    .line 6
    return-object p0
.end method

.method public n(I)Landroidx/core/app/g;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 9
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/contextmenu/internal/w0;->a(Landroid/app/ActivityOptions;I)Landroid/app/ActivityOptions;

    .line 12
    return-object p0

    .line 13
    :cond_0
    const/16 v1, 0x21

    .line 15
    if-lt v0, v1, :cond_2

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 25
    invoke-static {v0, p1}, Landroidx/core/app/f;->a(Landroid/app/ActivityOptions;Z)V

    .line 28
    :cond_2
    return-object p0
.end method

.method public o(Z)Landroidx/core/app/g;
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Landroidx/core/app/g$a;

    .line 10
    iget-object v1, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 12
    invoke-static {v1, p1}, Landroidx/core/app/e;->a(Landroid/app/ActivityOptions;Z)Landroid/app/ActivityOptions;

    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Landroidx/core/app/g$a;-><init>(Landroid/app/ActivityOptions;)V

    .line 19
    return-object v0
.end method

.method public p()Landroid/os/Bundle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 3
    invoke-virtual {v0}, Landroid/app/ActivityOptions;->toBundle()Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public q(Landroidx/core/app/g;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/core/app/g$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/core/app/g$a;

    .line 7
    iget-object v0, p0, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 9
    iget-object p1, p1, Landroidx/core/app/g$a;->c:Landroid/app/ActivityOptions;

    .line 11
    invoke-virtual {v0, p1}, Landroid/app/ActivityOptions;->update(Landroid/app/ActivityOptions;)V

    .line 14
    :cond_0
    return-void
.end method
