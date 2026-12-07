.class final Landroidx/compose/foundation/layout/w5;
.super Ljava/lang/Object;
.source "Grid.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/v5;
.implements Landroidx/compose/ui/unit/e;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridConfigurationScopeImpl\n+ 2 LongList.kt\nandroidx/collection/LongListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Grid.kt\nandroidx/compose/foundation/layout/GridFlow$Companion\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n908#2:2183\n908#2:2184\n118#3:2185\n118#3:2186\n428#4:2187\n1#5:2188\n*S KotlinDebug\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridConfigurationScopeImpl\n*L\n791#1:2183\n792#1:2184\n793#1:2185\n794#1:2186\n796#1:2187\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u000cJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u000cJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u000cJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u000cJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u000cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008!\u0010\u000cJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u000cJ\u0014\u0010#\u001a\u00020\u0010*\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0014\u0010&\u001a\u00020\u0010*\u00020%H\u0097\u0001\u00a2\u0006\u0004\u0008&\u0010\'J\u0014\u0010)\u001a\u00020(*\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u0008)\u0010*J\u0014\u0010+\u001a\u00020(*\u00020%H\u0097\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u0014\u0010-\u001a\u00020\u0008*\u00020(H\u0097\u0001\u00a2\u0006\u0004\u0008-\u0010.J\u0014\u0010/\u001a\u00020\u0008*\u00020\u0010H\u0097\u0001\u00a2\u0006\u0004\u0008/\u0010$J\u0014\u00100\u001a\u00020\u0008*\u00020%H\u0097\u0001\u00a2\u0006\u0004\u00080\u0010\'J\u0014\u00101\u001a\u00020%*\u00020(H\u0097\u0001\u00a2\u0006\u0004\u00081\u00102J\u0014\u00103\u001a\u00020%*\u00020\u0010H\u0097\u0001\u00a2\u0006\u0004\u00083\u00104J\u0014\u00105\u001a\u00020%*\u00020\u0008H\u0097\u0001\u00a2\u0006\u0004\u00085\u00104J\u0014\u00108\u001a\u000207*\u000206H\u0097\u0001\u00a2\u0006\u0004\u00088\u00109J\u0014\u0010<\u001a\u00020;*\u00020:H\u0097\u0001\u00a2\u0006\u0004\u0008<\u0010=J\u0014\u0010>\u001a\u00020:*\u00020;H\u0097\u0001\u00a2\u0006\u0004\u0008>\u0010=R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010BR\u0017\u0010H\u001a\u00020C8\u0006\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010GR\u0017\u0010K\u001a\u00020C8\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010E\u001a\u0004\u0008J\u0010GR\"\u0010Q\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008L\u0010M\u001a\u0004\u0008N\u0010O\"\u0004\u0008P\u0010\u000cR\"\u0010U\u001a\u00020\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010M\u001a\u0004\u0008S\u0010O\"\u0004\u0008T\u0010\u000cR\"\u0010]\u001a\u00020V8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008W\u0010X\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010\\R\u0014\u0010\u0003\u001a\u00020\u00108\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008^\u0010OR\u0014\u0010`\u001a\u00020\u00108\u0016X\u0097\u0005\u00a2\u0006\u0006\u001a\u0004\u0008_\u0010O\u00a8\u0006a"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/w5;",
        "Landroidx/compose/foundation/layout/v5;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "<init>",
        "(Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/i;",
        "size",
        "",
        "s3",
        "(F)V",
        "Landroidx/compose/foundation/layout/u5;",
        "weight",
        "F9",
        "",
        "percentage",
        "z5",
        "Landroidx/compose/foundation/layout/g6;",
        "b9",
        "(J)V",
        "Z6",
        "a3",
        "J2",
        "Y6",
        "all",
        "g0",
        "row",
        "column",
        "v0",
        "(FF)V",
        "gap",
        "a0",
        "p0",
        "va",
        "(F)F",
        "Landroidx/compose/ui/unit/a0;",
        "s8",
        "(J)F",
        "",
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
        "J",
        "j",
        "()J",
        "Landroidx/collection/f2;",
        "c",
        "Landroidx/collection/f2;",
        "o",
        "()Landroidx/collection/f2;",
        "columnSpecs",
        "d",
        "z",
        "rowSpecs",
        "e",
        "F",
        "i",
        "()F",
        "G",
        "columnGap",
        "f",
        "w",
        "L",
        "rowGap",
        "Landroidx/compose/foundation/layout/x5;",
        "g",
        "I",
        "fb",
        "()I",
        "i7",
        "(I)V",
        "flow",
        "a",
        "s0",
        "fontScale",
        "foundation-layout"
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
        "SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridConfigurationScopeImpl\n+ 2 LongList.kt\nandroidx/collection/LongListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Grid.kt\nandroidx/compose/foundation/layout/GridFlow$Companion\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n908#2:2183\n908#2:2184\n118#3:2185\n118#3:2186\n428#4:2187\n1#5:2188\n*S KotlinDebug\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridConfigurationScopeImpl\n*L\n791#1:2183\n792#1:2184\n793#1:2185\n794#1:2186\n796#1:2187\n*E\n"
    }
.end annotation


# instance fields
.field private final synthetic a:Landroidx/compose/ui/unit/e;

.field private final b:J

.field private final c:Landroidx/collection/f2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/collection/f2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:F

.field private f:F

.field private g:I


# direct methods
.method private constructor <init>(Landroidx/compose/ui/unit/e;J)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 4
    iput-wide p2, p0, Landroidx/compose/foundation/layout/w5;->b:J

    .line 5
    new-instance p1, Landroidx/collection/f2;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const/4 v0, 0x0

    invoke-direct {p1, p2, p3, v0}, Landroidx/collection/f2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 6
    iput-object p1, p0, Landroidx/compose/foundation/layout/w5;->c:Landroidx/collection/f2;

    .line 7
    new-instance p1, Landroidx/collection/f2;

    invoke-direct {p1, p2, p3, v0}, Landroidx/collection/f2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    iput-object p1, p0, Landroidx/compose/foundation/layout/w5;->d:Landroidx/collection/f2;

    int-to-float p1, p2

    .line 9
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->e:F

    .line 10
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->f:F

    .line 11
    iput p2, p0, Landroidx/compose/foundation/layout/w5;->g:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/layout/w5;-><init>(Landroidx/compose/ui/unit/e;J)V

    return-void
.end method


# virtual methods
.method public E5(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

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
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->F1(I)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public F9(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/g6;->b:Landroidx/compose/foundation/layout/g6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/g6$a;->b(F)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/layout/w5;->b9(J)V

    .line 10
    return-void
.end method

.method public final G(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->e:F

    .line 3
    return-void
.end method

.method public H(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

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
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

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
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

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
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public J2(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/g6;->b:Landroidx/compose/foundation/layout/g6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/g6$a;->d(F)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/layout/w5;->Y6(J)V

    .line 10
    return-void
.end method

.method public K4(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->K4(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final L(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->f:F

    .line 3
    return-void
.end method

.method public O0(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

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
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->U4(Landroidx/compose/ui/unit/l;)Lo0/j;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public Y6(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->d:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/collection/f2;->b0(J)Z

    .line 6
    return-void
.end method

.method public Z6(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/g6;->b:Landroidx/compose/foundation/layout/g6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/g6$a;->a(F)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/layout/w5;->Y6(J)V

    .line 10
    return-void
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/e;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->e:F

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    const-string v0, "Column gap must be non-negative"

    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1
.end method

.method public a3(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/g6;->b:Landroidx/compose/foundation/layout/g6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/g6$a;->b(F)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/layout/w5;->Y6(J)V

    .line 10
    return-void
.end method

.method public b9(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->c:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/collection/f2;->b0(J)Z

    .line 6
    return-void
.end method

.method public f8(F)I
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public fb()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w5;->g:I

    .line 3
    return v0
.end method

.method public g0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->e:F

    .line 8
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->f:F

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    const-string v0, "Gap must be non-negative"

    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    throw p1
.end method

.method public final i()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w5;->e:F

    .line 3
    return v0
.end method

.method public i0(F)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public i7(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->g:I

    .line 3
    return-void
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/layout/w5;->b:J

    .line 3
    return-wide v0
.end method

.method public final o()Landroidx/collection/f2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->c:Landroidx/collection/f2;

    .line 3
    return-object v0
.end method

.method public p0(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->f:F

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    const-string v0, "Row gap must be non-negative"

    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1
.end method

.method public s0()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s3(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/g6;->b:Landroidx/compose/foundation/layout/g6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/g6$a;->a(F)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/layout/w5;->b9(J)V

    .line 10
    return-void
.end method

.method public s8(J)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public v0(FF)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p1, v0

    .line 4
    if-ltz v1, :cond_1

    .line 6
    cmpl-float v0, p2, v0

    .line 8
    if-ltz v0, :cond_0

    .line 10
    iput p1, p0, Landroidx/compose/foundation/layout/w5;->f:F

    .line 12
    iput p2, p0, Landroidx/compose/foundation/layout/w5;->e:F

    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    const-string p2, "Column gap must be non-negative"

    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p1

    .line 23
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    const-string p2, "Row gap must be non-negative"

    .line 27
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p1
.end method

.method public va(F)F
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->a:Landroidx/compose/ui/unit/e;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final w()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/w5;->f:F

    .line 3
    return v0
.end method

.method public final z()Landroidx/collection/f2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/w5;->d:Landroidx/collection/f2;

    .line 3
    return-object v0
.end method

.method public z5(F)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/g6;->b:Landroidx/compose/foundation/layout/g6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/layout/g6$a;->d(F)J

    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/layout/w5;->b9(J)V

    .line 10
    return-void
.end method
