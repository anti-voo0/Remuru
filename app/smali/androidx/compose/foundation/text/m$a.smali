.class final Landroidx/compose/foundation/text/m$a;
.super Ljava/lang/Object;
.source "AutofillHighlight.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/compose/ui/graphics/h2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/text/m$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/m$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/text/m$a;->a:Landroidx/compose/foundation/text/m$a;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final d()J
    .locals 2

    .prologue
    .line 1
    const v0, 0x4dffeb3b    # 5.3670077E8f

    .line 4
    invoke-static {v0}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 7
    move-result-wide v0

    .line 8
    return-wide v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    const v0, 0x4dffeb3b    # 5.3670077E8f

    .line 4
    invoke-static {v0}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 7
    move-result-wide v0

    .line 8
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method
