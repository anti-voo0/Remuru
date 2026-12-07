.class public final Landroidx/compose/foundation/n5;
.super Ljava/lang/Object;
.source "PlatformMagnifier.android.kt"

# interfaces
.implements Landroidx/compose/foundation/m5;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1c
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/n5$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00068\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/compose/foundation/n5;",
        "Landroidx/compose/foundation/m5;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "view",
        "",
        "useTextDefault",
        "Landroidx/compose/ui/unit/m;",
        "size",
        "Landroidx/compose/ui/unit/i;",
        "cornerRadius",
        "elevation",
        "clippingEnabled",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "initialZoom",
        "Landroidx/compose/foundation/n5$a;",
        "c",
        "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/n5$a;",
        "Z",
        "b",
        "()Z",
        "canUpdateZoom",
        "a",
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


# static fields
.field public static final b:Landroidx/compose/foundation/n5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Z

.field public static final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/n5;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/n5;->b:Landroidx/compose/foundation/n5;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/l5;
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p9}, Landroidx/compose/foundation/n5;->c(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/n5$a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/n5;->c:Z

    .line 3
    return v0
.end method

.method public c(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/n5$a;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance p2, Landroidx/compose/foundation/n5$a;

    .line 3
    new-instance p3, Landroid/widget/Magnifier;

    .line 5
    invoke-direct {p3, p1}, Landroid/widget/Magnifier;-><init>(Landroid/view/View;)V

    .line 8
    invoke-direct {p2, p3}, Landroidx/compose/foundation/n5$a;-><init>(Landroid/widget/Magnifier;)V

    .line 11
    return-object p2
.end method
