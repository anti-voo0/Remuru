.class final Landroidx/compose/foundation/text/contextmenu/modifier/j$b;
.super Ljava/lang/Object;
.source "TextContextMenuGesturesModifier.kt"

# interfaces
.implements Landroidx/compose/foundation/text/contextmenu/provider/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/contextmenu/modifier/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextContextMenuGesturesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,125:1\n72#2,5:126\n*S KotlinDebug\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n*L\n115#1:126,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/modifier/j$b;",
        "Landroidx/compose/foundation/text/contextmenu/provider/k;",
        "Lo0/g;",
        "localClickOffset",
        "<init>",
        "(Landroidx/compose/foundation/text/contextmenu/modifier/j;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/layout/j0;",
        "destinationCoordinates",
        "H5",
        "(Landroidx/compose/ui/layout/j0;)J",
        "Lo0/j;",
        "Oa",
        "(Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "La0/d;",
        "o",
        "()La0/d;",
        "a",
        "J",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextContextMenuGesturesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,125:1\n72#2,5:126\n*S KotlinDebug\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n*L\n115#1:126,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:J

.field final synthetic b:Landroidx/compose/foundation/text/contextmenu/modifier/j;


# direct methods
.method private constructor <init>(Landroidx/compose/foundation/text/contextmenu/modifier/j;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)V"
        }
    .end annotation

    .prologue
    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;->b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p2, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;->a:J

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/text/contextmenu/modifier/j;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;-><init>(Landroidx/compose/foundation/text/contextmenu/modifier/j;J)V

    return-void
.end method


# virtual methods
.method public H5(Landroidx/compose/ui/layout/j0;)J
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;->b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/j;->rc(Landroidx/compose/foundation/text/contextmenu/modifier/j;)Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-wide v1, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;->a:J

    .line 11
    invoke-interface {p1, v0, v1, v2}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    const-string p1, "Tried to open context menu before the anchor was placed."

    .line 18
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 21
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 23
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 26
    throw p1
.end method

.method public Oa(Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 4
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;->H5(Landroidx/compose/ui/layout/j0;)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/n;->b()J

    .line 13
    move-result-wide v2

    .line 14
    invoke-static {v0, v1, v2, v3}, Lo0/k;->c(JJ)Lo0/j;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public o()La0/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/modifier/j$b;->b:Landroidx/compose/foundation/text/contextmenu/modifier/j;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/n;->d(Landroidx/compose/ui/node/j;)La0/d;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
