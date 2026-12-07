.class public final Landroidx/compose/ui/layout/d;
.super Ljava/lang/Object;
.source "Layout.kt"

# interfaces
.implements Landroidx/compose/ui/layout/h;
.implements Landroidx/compose/ui/layout/c;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,420:1\n105#2:421\n105#2:422\n394#3:423\n395#3,2:426\n398#3:429\n57#4,2:424\n60#4:428\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n*L\n398#1:421\n399#1:422\n400#1:423\n400#1:426,2\n400#1:429\n400#1:424,2\n400#1:428\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007Jg\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00080\u000b2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u00a2\u0006\u0002\u0008\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u000e\u00a2\u0006\u0002\u0008\u0011H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0097\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0014\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0097\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u0008*\u00020\u0018H\u0097\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0014\u0010!\u001a\u00020\u0008*\u00020\u001cH\u0097\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u0014\u0010#\u001a\u00020\u0018*\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0014\u0010%\u001a\u00020\u0018*\u00020\u0019H\u0097\u0001\u00a2\u0006\u0004\u0008%\u0010\u001bJ\u0014\u0010&\u001a\u00020\u0018*\u00020\u001cH\u0097\u0001\u00a2\u0006\u0004\u0008&\u0010\u001eJ\u0014\u0010\'\u001a\u00020\u001c*\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008\'\u0010(J\u0014\u0010)\u001a\u00020\u001c*\u00020\u0019H\u0097\u0001\u00a2\u0006\u0004\u0008)\u0010*J\u0014\u0010+\u001a\u00020\u001c*\u00020\u0018H\u0097\u0001\u00a2\u0006\u0004\u0008+\u0010*J\u0014\u0010.\u001a\u00020-*\u00020,H\u0097\u0001\u00a2\u0006\u0004\u0008.\u0010/J\u0014\u00102\u001a\u000201*\u000200H\u0097\u0001\u00a2\u0006\u0004\u00082\u00103J\u0014\u00104\u001a\u000200*\u000201H\u0097\u0001\u00a2\u0006\u0004\u00084\u00103R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108R\u0014\u0010<\u001a\u0002098\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010;R\u0014\u0010?\u001a\u00020=8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010;R\u0014\u0010C\u001a\u00020@8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010BR\u0014\u0010F\u001a\u00020\u00198\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010ER\u0014\u0010H\u001a\u00020\u00198\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010E\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/ui/layout/d;",
        "Landroidx/compose/ui/layout/h;",
        "Landroidx/compose/ui/layout/c;",
        "intrinsicMeasureScope",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "<init>",
        "(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/unit/x;)V",
        "",
        "width",
        "height",
        "",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLines",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/f3;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "rulers",
        "Landroidx/compose/ui/layout/t2$a;",
        "placementBlock",
        "Landroidx/compose/ui/layout/g1;",
        "Ma",
        "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/unit/i;",
        "",
        "va",
        "(F)F",
        "Landroidx/compose/ui/unit/a0;",
        "s8",
        "(J)F",
        "f8",
        "(F)I",
        "Ha",
        "(J)I",
        "I4",
        "(I)F",
        "K4",
        "H",
        "F1",
        "(I)J",
        "I1",
        "(F)J",
        "i0",
        "Landroidx/compose/ui/unit/l;",
        "Lo0/j;",
        "U4",
        "(Landroidx/compose/ui/unit/l;)Lo0/j;",
        "Landroidx/compose/ui/unit/m;",
        "Lo0/n;",
        "E5",
        "(J)J",
        "O0",
        "b",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "Landroidx/compose/ui/unit/c;",
        "Z5",
        "()J",
        "lookaheadConstraints",
        "Landroidx/compose/ui/unit/v;",
        "i3",
        "lookaheadSize",
        "",
        "M7",
        "()Z",
        "isLookingAhead",
        "a",
        "()F",
        "density",
        "s0",
        "fontScale",
        "ui"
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
        "SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,420:1\n105#2:421\n105#2:422\n394#3:423\n395#3,2:426\n398#3:429\n57#4,2:424\n60#4:428\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/ApproachIntrinsicsMeasureScope\n*L\n398#1:421\n399#1:422\n400#1:423\n400#1:426,2\n400#1:429\n400#1:424,2\n400#1:428\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final synthetic a:Landroidx/compose/ui/layout/c;

.field private final b:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/layout/c;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/layout/d;->b:Landroidx/compose/ui/unit/x;

    .line 8
    return-void
.end method


# virtual methods
.method public E5(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public F1(I)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public H(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public Ha(J)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public I1(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public I4(I)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public K4(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->K4(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public M7()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Ma(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;
    .locals 2
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/t2$a;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 p5, 0x0

    .line 2
    if-gez p1, :cond_0

    .line 4
    move p1, p5

    .line 5
    :cond_0
    if-gez p2, :cond_1

    .line 7
    move p2, p5

    .line 8
    :cond_1
    const/high16 v0, -0x1000000

    .line 10
    and-int v1, p1, v0

    .line 12
    if-nez v1, :cond_2

    .line 14
    and-int/2addr v0, p2

    .line 15
    if-nez v0, :cond_2

    .line 17
    const/4 p5, 0x1

    .line 18
    :cond_2
    if-nez p5, :cond_3

    .line 20
    new-instance p5, Ljava/lang/StringBuilder;

    .line 22
    const-string v0, "Size("

    .line 24
    invoke-direct {p5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    const-string v0, " x "

    .line 32
    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    const-string v0, ") is out of range. Each dimension must be between 0 and 16777215."

    .line 40
    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object p5

    .line 47
    invoke-static {p5}, Lu0/a;->i(Ljava/lang/String;)V

    .line 50
    :cond_3
    new-instance p5, Landroidx/compose/ui/layout/d$a;

    .line 52
    invoke-direct {p5, p1, p2, p3, p4}, Landroidx/compose/ui/layout/d$a;-><init>(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)V

    .line 55
    return-object p5
.end method

.method public O0(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public U4(Landroidx/compose/ui/unit/l;)Lo0/j;
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Z5()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/c;->Z5()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f8(F)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->b:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public i0(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i3()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/c;->i3()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s8(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public va(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/d;->a:Landroidx/compose/ui/layout/c;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method
