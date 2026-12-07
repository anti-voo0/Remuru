.class public final Landroidx/media3/ui/c;
.super Ljava/lang/Object;
.source "CaptionStyleCompat.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/ui/c$a;
    }
.end annotation


# static fields
.field public static final g:I = 0x0

.field public static final h:I = 0x1

.field public static final i:I = 0x2

.field public static final j:I = 0x3

.field public static final k:I = 0x4

.field public static final l:I = 0x1

.field public static final m:Landroidx/media3/ui/c;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Landroid/graphics/Typeface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/ui/c;

    .line 3
    const/4 v5, -0x1

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v1, -0x1

    .line 6
    const/high16 v2, -0x1000000

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct/range {v0 .. v6}, Landroidx/media3/ui/c;-><init>(IIIIILandroid/graphics/Typeface;)V

    .line 13
    sput-object v0, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    .line 15
    return-void
.end method

.method public constructor <init>(IIIIILandroid/graphics/Typeface;)V
    .locals 0
    .param p6    # Landroid/graphics/Typeface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/media3/ui/c;->a:I

    .line 6
    iput p2, p0, Landroidx/media3/ui/c;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/ui/c;->c:I

    .line 10
    iput p4, p0, Landroidx/media3/ui/c;->d:I

    .line 12
    iput p5, p0, Landroidx/media3/ui/c;->e:I

    .line 14
    iput-object p6, p0, Landroidx/media3/ui/c;->f:Landroid/graphics/Typeface;

    .line 16
    return-void
.end method

.method public static a(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)Landroidx/media3/ui/c;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/ui/c;

    .line 3
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasForegroundColor()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget v1, p0, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->foregroundColor:I

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    .line 14
    iget v1, v1, Landroidx/media3/ui/c;->a:I

    .line 16
    :goto_0
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasBackgroundColor()Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 22
    iget v2, p0, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->backgroundColor:I

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    sget-object v2, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    .line 27
    iget v2, v2, Landroidx/media3/ui/c;->b:I

    .line 29
    :goto_1
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasWindowColor()Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 35
    iget v3, p0, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->windowColor:I

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    sget-object v3, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    .line 40
    iget v3, v3, Landroidx/media3/ui/c;->c:I

    .line 42
    :goto_2
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasEdgeType()Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_3

    .line 48
    iget v4, p0, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->edgeType:I

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    sget-object v4, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    .line 53
    iget v4, v4, Landroidx/media3/ui/c;->d:I

    .line 55
    :goto_3
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->hasEdgeColor()Z

    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_4

    .line 61
    iget v5, p0, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->edgeColor:I

    .line 63
    goto :goto_4

    .line 64
    :cond_4
    sget-object v5, Landroidx/media3/ui/c;->m:Landroidx/media3/ui/c;

    .line 66
    iget v5, v5, Landroidx/media3/ui/c;->e:I

    .line 68
    :goto_4
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager$CaptionStyle;->getTypeface()Landroid/graphics/Typeface;

    .line 71
    move-result-object v6

    .line 72
    invoke-direct/range {v0 .. v6}, Landroidx/media3/ui/c;-><init>(IIIIILandroid/graphics/Typeface;)V

    .line 75
    return-object v0
.end method
