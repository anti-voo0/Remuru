.class public final Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;
.super Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
.source "Operation.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/compose/runtime/composer/linkbuffer/w;",
        "slots",
        "Le0/e;",
        "rememberManager",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "errorContext",
        "",
        "a",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V",
        "runtime"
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
.field public static final e:Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;

    .line 3
    invoke-direct {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;->e:Landroidx/compose/runtime/composer/linkbuffer/changelist/f$k;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 6

    .prologue
    .line 1
    const/4 v4, 0x7

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;-><init>(IIZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    return-void
.end method


# virtual methods
.method protected a(Landroidx/compose/runtime/composer/linkbuffer/changelist/i;Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/changelist/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/composer/linkbuffer/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "Le0/e;",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/w;->q()I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_1

    .line 7
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/w;->C()Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    invoke-interface {p2}, Landroidx/compose/runtime/h;->o()V

    .line 16
    :cond_0
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/w;->g()V

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return-void
.end method
