.class public final Landroidx/compose/foundation/lazy/layout/i1;
.super Ljava/lang/Object;
.source "LazyLayoutMeasureScope.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/g1;
.implements Landroidx/compose/ui/layout/h1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ%\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0015*\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0014*\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0014*\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0013\u0010!\u001a\u00020\u0014*\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008!\u0010\u001eJ\u0013\u0010$\u001a\u00020#*\u00020\"H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0013\u0010&\u001a\u00020\"*\u00020#H\u0016\u00a2\u0006\u0004\u0008&\u0010%JM\u00102\u001a\u0002012\u0006\u0010\'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0)2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,\u00a2\u0006\u0002\u0008/H\u0096\u0001\u00a2\u0006\u0004\u00082\u00103Jh\u00106\u001a\u0002012\u0006\u0010\'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0)2\u0019\u00105\u001a\u0015\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020.\u0018\u00010,\u00a2\u0006\u0002\u0008/2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,\u00a2\u0006\u0002\u0008/H\u0096\u0001\u00a2\u0006\u0004\u00086\u00107J\u0014\u00108\u001a\u00020\u001a*\u00020\u0015H\u0097\u0001\u00a2\u0006\u0004\u00088\u0010\u001cJ\u0014\u00109\u001a\u00020\u001a*\u00020\u0014H\u0097\u0001\u00a2\u0006\u0004\u00089\u0010\u0017J\u0014\u0010:\u001a\u00020\t*\u00020\u0015H\u0097\u0001\u00a2\u0006\u0004\u0008:\u0010;J\u0014\u0010<\u001a\u00020\t*\u00020\u0014H\u0097\u0001\u00a2\u0006\u0004\u0008<\u0010=J\u0014\u0010@\u001a\u00020?*\u00020>H\u0097\u0001\u00a2\u0006\u0004\u0008@\u0010AR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010HR \u0010M\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00110\u000b0J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR \u0010O\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b0J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010LR\u0014\u0010S\u001a\u00020P8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010RR\u0014\u0010W\u001a\u00020T8VX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010VR\u0014\u0010Y\u001a\u00020\u001a8\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010XR\u0014\u0010[\u001a\u00020\u001a8\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010X\u00a8\u0006\\"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/i1;",
        "Landroidx/compose/foundation/lazy/layout/g1;",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/foundation/lazy/layout/p0;",
        "itemContentFactory",
        "Landroidx/compose/ui/layout/n3;",
        "subcomposeMeasureScope",
        "<init>",
        "(Landroidx/compose/foundation/lazy/layout/p0;Landroidx/compose/ui/layout/n3;)V",
        "",
        "index",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "Na",
        "(I)Ljava/util/List;",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/t2;",
        "Q1",
        "(IJ)Ljava/util/List;",
        "Landroidx/compose/ui/unit/a0;",
        "Landroidx/compose/ui/unit/i;",
        "H",
        "(J)F",
        "I4",
        "(I)F",
        "",
        "K4",
        "(F)F",
        "I1",
        "(F)J",
        "F1",
        "(I)J",
        "i0",
        "Landroidx/compose/ui/unit/m;",
        "Lo0/n;",
        "E5",
        "(J)J",
        "O0",
        "width",
        "height",
        "",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLines",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "placementBlock",
        "Landroidx/compose/ui/layout/g1;",
        "k9",
        "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/f3;",
        "rulers",
        "Ma",
        "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;",
        "va",
        "s8",
        "f8",
        "(F)I",
        "Ha",
        "(J)I",
        "Landroidx/compose/ui/unit/l;",
        "Lo0/j;",
        "U4",
        "(Landroidx/compose/ui/unit/l;)Lo0/j;",
        "a",
        "Landroidx/compose/foundation/lazy/layout/p0;",
        "b",
        "Landroidx/compose/ui/layout/n3;",
        "Landroidx/compose/foundation/lazy/layout/t0;",
        "c",
        "Landroidx/compose/foundation/lazy/layout/t0;",
        "itemProvider",
        "Landroidx/collection/a2;",
        "d",
        "Landroidx/collection/a2;",
        "placeablesCache",
        "e",
        "measurablesCache",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "",
        "M7",
        "()Z",
        "isLookingAhead",
        "()F",
        "density",
        "s0",
        "fontScale",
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
        "SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/layout/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/layout/n3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/lazy/layout/t0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/e1;",
            ">;>;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/foundation/lazy/layout/p0;Landroidx/compose/ui/layout/n3;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/layout/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i1;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 8
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/p0;->d()Lkotlin/jvm/functions/Function0;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/compose/foundation/lazy/layout/t0;

    .line 18
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i1;->c:Landroidx/compose/foundation/lazy/layout/t0;

    .line 20
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i1;->d:Landroidx/collection/a2;

    .line 26
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i1;->e:Landroidx/collection/a2;

    .line 32
    return-void
.end method


# virtual methods
.method public E5(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->E5(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public F1(I)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public H(J)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public I1(F)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public I4(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public K4(F)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Ma(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;
    .locals 6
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-interface/range {v0 .. v5}, Landroidx/compose/ui/layout/h1;->Ma(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public Na(I)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/e1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->e:Landroidx/collection/a2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->c:Landroidx/compose/foundation/lazy/layout/t0;

    .line 14
    invoke-interface {v0, p1}, Landroidx/compose/foundation/lazy/layout/t0;->g0(I)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i1;->c:Landroidx/compose/foundation/lazy/layout/t0;

    .line 20
    invoke-interface {v1, p1}, Landroidx/compose/foundation/lazy/layout/t0;->i0(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/i1;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 26
    invoke-virtual {v2, p1, v0, v1}, Landroidx/compose/foundation/lazy/layout/p0;->b(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 32
    invoke-interface {v2, v0, v1}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i1;->e:Landroidx/collection/a2;

    .line 38
    invoke-virtual {v1, p1, v0}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 41
    return-object v0
.end method

.method public O0(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->O0(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public Q1(IJ)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Please use compose and measure"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->d:Landroidx/collection/a2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->c:Landroidx/compose/foundation/lazy/layout/t0;

    .line 14
    invoke-interface {v0, p1}, Landroidx/compose/foundation/lazy/layout/t0;->g0(I)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/i1;->c:Landroidx/compose/foundation/lazy/layout/t0;

    .line 20
    invoke-interface {v1, p1}, Landroidx/compose/foundation/lazy/layout/t0;->i0(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/i1;->a:Landroidx/compose/foundation/lazy/layout/p0;

    .line 26
    invoke-virtual {v2, p1, v0, v1}, Landroidx/compose/foundation/lazy/layout/p0;->b(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;

    .line 29
    move-result-object v1

    .line 30
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 32
    invoke-interface {v2, v0, v1}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 39
    move-result v1

    .line 40
    new-instance v5, Ljava/util/ArrayList;

    .line 42
    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    const/4 v2, 0x0

    .line 46
    move v6, v2

    .line 47
    :goto_0
    if-ge v6, v1, :cond_1

    .line 49
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroidx/compose/ui/layout/e1;

    .line 55
    const/4 v7, 0x1

    .line 56
    move-wide v3, p2

    .line 57
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 60
    move-result v6

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/i1;->d:Landroidx/collection/a2;

    .line 64
    invoke-virtual {p2, p1, v5}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 67
    return-object v5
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0(F)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public k9(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;
    .locals 1
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/compose/ui/layout/h1;->k9(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i1;->b:Landroidx/compose/ui/layout/n3;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method
