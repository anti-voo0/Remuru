.class final Landroidx/compose/ui/contentcapture/b$g;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidContentCaptureManager.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/contentcapture/b;->E(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/semantics/z;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "index",
        "Landroidx/compose/ui/semantics/z;",
        "child",
        "",
        "d",
        "(ILandroidx/compose/ui/semantics/z;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/s4;

.field final synthetic c:Landroidx/compose/ui/contentcapture/b;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/s4;Landroidx/compose/ui/contentcapture/b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/b$g;->b:Landroidx/compose/ui/platform/s4;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/b$g;->c:Landroidx/compose/ui/contentcapture/b;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(ILandroidx/compose/ui/semantics/z;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b$g;->b:Landroidx/compose/ui/platform/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/s4;->a()Landroidx/collection/b2;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->s()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/collection/s0;->d(I)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/b$g;->c:Landroidx/compose/ui/contentcapture/b;

    .line 19
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/contentcapture/b;->c(Landroidx/compose/ui/contentcapture/b;ILandroidx/compose/ui/semantics/z;)V

    .line 22
    iget-object p1, p0, Landroidx/compose/ui/contentcapture/b$g;->c:Landroidx/compose/ui/contentcapture/b;

    .line 24
    invoke-static {p1}, Landroidx/compose/ui/contentcapture/b;->b(Landroidx/compose/ui/contentcapture/b;)V

    .line 27
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 6
    move-result p1

    .line 7
    check-cast p2, Landroidx/compose/ui/semantics/z;

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/contentcapture/b$g;->d(ILandroidx/compose/ui/semantics/z;)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
