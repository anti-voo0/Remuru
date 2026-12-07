.class public final Landroidx/compose/ui/layout/z0;
.super Ljava/lang/Object;
.source "LookaheadLayoutCoordinates.kt"

# interfaces
.implements Landroidx/compose/ui/layout/j0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLookaheadLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,201:1\n1#2:202\n30#3:203\n80#4:204\n53#4,3:215\n53#4,3:220\n53#4,3:225\n57#5,4:205\n57#5,4:209\n159#6:213\n159#6:218\n159#6:223\n30#7:214\n30#7:219\n30#7:224\n*S KotlinDebug\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n*L\n35#1:203\n35#1:204\n116#1:215,3\n135#1:220,3\n155#1:225,3\n42#1:205,4\n50#1:209,4\n116#1:213\n135#1:218\n155#1:223\n116#1:214\n135#1:219\n155#1:224\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0008\u000e\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0096\u0002\u00a2\u0006\u0004\u0008&\u0010\'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+R\u0014\u0010.\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010-R\u0011\u00101\u001a\u00020/8F\u00a2\u0006\u0006\u001a\u0004\u0008(\u00100R\u0014\u00104\u001a\u0002028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u0010-R\u001a\u00108\u001a\u0008\u0012\u0004\u0012\u00020#058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u0016\u0010;\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00089\u0010:R\u0016\u0010=\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010:R\u0014\u0010@\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010?R\u0014\u0010B\u001a\u00020\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010?\u00a8\u0006C"
    }
    d2 = {
        "Landroidx/compose/ui/layout/z0;",
        "Landroidx/compose/ui/layout/j0;",
        "Landroidx/compose/ui/node/v0;",
        "lookaheadDelegate",
        "<init>",
        "(Landroidx/compose/ui/node/v0;)V",
        "Lo0/g;",
        "relativeToScreen",
        "o",
        "(J)J",
        "relativeToLocal",
        "G",
        "relativeToWindow",
        "C0",
        "b0",
        "j0",
        "sourceCoordinates",
        "relativeToSource",
        "w0",
        "(Landroidx/compose/ui/layout/j0;J)J",
        "",
        "includeMotionFrameOfReference",
        "S",
        "(Landroidx/compose/ui/layout/j0;JZ)J",
        "clipBounds",
        "Lo0/j;",
        "c0",
        "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;",
        "Landroidx/compose/ui/graphics/v3;",
        "matrix",
        "",
        "E0",
        "(Landroidx/compose/ui/layout/j0;[F)V",
        "Q0",
        "([F)V",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "",
        "L",
        "(Landroidx/compose/ui/layout/a;)I",
        "a",
        "Landroidx/compose/ui/node/v0;",
        "c",
        "()Landroidx/compose/ui/node/v0;",
        "d",
        "()J",
        "lookaheadOffset",
        "Landroidx/compose/ui/node/m1;",
        "()Landroidx/compose/ui/node/m1;",
        "coordinator",
        "Landroidx/compose/ui/unit/v;",
        "b",
        "size",
        "",
        "a1",
        "()Ljava/util/Set;",
        "providedAlignmentLines",
        "h0",
        "()Landroidx/compose/ui/layout/j0;",
        "parentLayoutCoordinates",
        "x0",
        "parentCoordinates",
        "z",
        "()Z",
        "isAttached",
        "P",
        "introducesMotionFrameOfReference",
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
        "SMAP\nLookaheadLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,201:1\n1#2:202\n30#3:203\n80#4:204\n53#4,3:215\n53#4,3:220\n53#4,3:225\n57#5,4:205\n57#5,4:209\n159#6:213\n159#6:218\n159#6:223\n30#7:214\n30#7:219\n30#7:224\n*S KotlinDebug\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n*L\n35#1:203\n35#1:204\n116#1:215,3\n135#1:220,3\n155#1:225,3\n42#1:205,4\n50#1:209,4\n116#1:213\n135#1:218\n155#1:223\n116#1:214\n135#1:219\n155#1:224\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I


# instance fields
.field private final a:Landroidx/compose/ui/node/v0;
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

.method public constructor <init>(Landroidx/compose/ui/node/v0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 6
    return-void
.end method

.method private final d()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/layout/a1;->a(Landroidx/compose/ui/node/v0;)Landroidx/compose/ui/node/v0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->X()Landroidx/compose/ui/layout/j0;

    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Lo0/g;->c()J

    .line 19
    move-result-wide v2

    .line 20
    const/4 v4, 0x1

    .line 21
    invoke-virtual {p0, v1, v2, v3, v4}, Landroidx/compose/ui/layout/z0;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 24
    move-result-wide v1

    .line 25
    iget-object v3, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 27
    invoke-virtual {v3}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {}, Lo0/g;->c()J

    .line 38
    move-result-wide v4

    .line 39
    invoke-virtual {v3, v0, v4, v5}, Landroidx/compose/ui/node/m1;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 42
    move-result-wide v3

    .line 43
    invoke-static {v1, v2, v3, v4}, Lo0/g;->v(JJ)J

    .line 46
    move-result-wide v0

    .line 47
    return-wide v0
.end method


# virtual methods
.method public C0(J)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->C0(J)J

    .line 10
    move-result-wide p1

    .line 11
    invoke-direct {p0}, Landroidx/compose/ui/layout/z0;->d()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {p1, p2, v0, v1}, Lo0/g;->w(JJ)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1
.end method

.method public E0(Landroidx/compose/ui/layout/j0;[F)V
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->E0(Landroidx/compose/ui/layout/j0;[F)V

    .line 10
    return-void
.end method

.method public G(J)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Landroidx/compose/ui/layout/z0;->d()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lo0/g;->w(JJ)J

    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->G(J)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1
.end method

.method public L(Landroidx/compose/ui/layout/a;)I
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/u0;->L(Landroidx/compose/ui/layout/a;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public P()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->M0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Q0([F)V
    .locals 1
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/m1;->Q0([F)V

    .line 10
    return-void
.end method

.method public S(Landroidx/compose/ui/layout/j0;JZ)J
    .locals 9
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/layout/z0;

    .line 3
    const-wide v1, 0xffffffffL

    .line 8
    const/16 v3, 0x20

    .line 10
    if-eqz v0, :cond_1

    .line 12
    check-cast p1, Landroidx/compose/ui/layout/z0;

    .line 14
    iget-object p1, p1, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->p7()V

    .line 23
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4}, Landroidx/compose/ui/node/m1;->g5(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    xor-int/lit8 p4, p4, 0x1

    .line 45
    invoke-virtual {p1, v0, p4}, Landroidx/compose/ui/node/v0;->y4(Landroidx/compose/ui/node/v0;Z)J

    .line 48
    move-result-wide v4

    .line 49
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 52
    move-result-wide p1

    .line 53
    invoke-static {v4, v5, p1, p2}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 56
    move-result-wide p1

    .line 57
    iget-object p3, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 59
    invoke-virtual {p3, v0, p4}, Landroidx/compose/ui/node/v0;->y4(Landroidx/compose/ui/node/v0;Z)J

    .line 62
    move-result-wide p3

    .line 63
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 66
    move-result-wide p1

    .line 67
    shr-long p3, p1, v3

    .line 69
    long-to-int p3, p3

    .line 70
    int-to-float p3, p3

    .line 71
    and-long/2addr p1, v1

    .line 72
    long-to-int p1, p1

    .line 73
    int-to-float p1, p1

    .line 74
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 77
    move-result p2

    .line 78
    int-to-long p2, p2

    .line 79
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 82
    move-result p1

    .line 83
    int-to-long v4, p1

    .line 84
    shl-long p1, p2, v3

    .line 86
    and-long p3, v4, v1

    .line 88
    or-long/2addr p1, p3

    .line 89
    return-wide p1

    .line 90
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/layout/a1;->a(Landroidx/compose/ui/node/v0;)Landroidx/compose/ui/node/v0;

    .line 93
    move-result-object v0

    .line 94
    xor-int/lit8 v4, p4, 0x1

    .line 96
    invoke-virtual {p1, v0, v4}, Landroidx/compose/ui/node/v0;->y4(Landroidx/compose/ui/node/v0;Z)J

    .line 99
    move-result-wide v5

    .line 100
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->L2()J

    .line 103
    move-result-wide v7

    .line 104
    invoke-static {v5, v6, v7, v8}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 107
    move-result-wide v5

    .line 108
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 111
    move-result-wide p1

    .line 112
    invoke-static {v5, v6, p1, p2}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 115
    move-result-wide p1

    .line 116
    iget-object p3, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 118
    invoke-static {p3}, Landroidx/compose/ui/layout/a1;->a(Landroidx/compose/ui/node/v0;)Landroidx/compose/ui/node/v0;

    .line 121
    move-result-object p3

    .line 122
    iget-object v5, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 124
    invoke-virtual {v5, p3, v4}, Landroidx/compose/ui/node/v0;->y4(Landroidx/compose/ui/node/v0;Z)J

    .line 127
    move-result-wide v4

    .line 128
    invoke-virtual {p3}, Landroidx/compose/ui/node/v0;->L2()J

    .line 131
    move-result-wide v6

    .line 132
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 135
    move-result-wide v4

    .line 136
    invoke-static {p1, p2, v4, v5}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 139
    move-result-wide p1

    .line 140
    shr-long v4, p1, v3

    .line 142
    long-to-int v4, v4

    .line 143
    int-to-float v4, v4

    .line 144
    and-long/2addr p1, v1

    .line 145
    long-to-int p1, p1

    .line 146
    int-to-float p1, p1

    .line 147
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 150
    move-result p2

    .line 151
    int-to-long v4, p2

    .line 152
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 155
    move-result p1

    .line 156
    int-to-long p1, p1

    .line 157
    shl-long v3, v4, v3

    .line 159
    and-long/2addr p1, v1

    .line 160
    or-long/2addr p1, v3

    .line 161
    invoke-virtual {p3}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 164
    move-result-object p3

    .line 165
    invoke-virtual {p3}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 168
    move-result-object p3

    .line 169
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 172
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 183
    invoke-virtual {p3, v0, p1, p2, p4}, Landroidx/compose/ui/node/m1;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 186
    move-result-wide p1

    .line 187
    return-wide p1

    .line 188
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 190
    invoke-static {v0}, Landroidx/compose/ui/layout/a1;->a(Landroidx/compose/ui/node/v0;)Landroidx/compose/ui/node/v0;

    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->n4()Landroidx/compose/ui/layout/z0;

    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {p0, v4, p2, p3, p4}, Landroidx/compose/ui/layout/z0;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 201
    move-result-wide p2

    .line 202
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->L2()J

    .line 205
    move-result-wide v4

    .line 206
    shr-long v6, v4, v3

    .line 208
    long-to-int v6, v6

    .line 209
    int-to-float v6, v6

    .line 210
    and-long/2addr v4, v1

    .line 211
    long-to-int v4, v4

    .line 212
    int-to-float v4, v4

    .line 213
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 216
    move-result v5

    .line 217
    int-to-long v5, v5

    .line 218
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 221
    move-result v4

    .line 222
    int-to-long v7, v4

    .line 223
    shl-long v3, v5, v3

    .line 225
    and-long/2addr v1, v7

    .line 226
    or-long/2addr v1, v3

    .line 227
    invoke-static {p2, p3, v1, v2}, Lo0/g;->v(JJ)J

    .line 230
    move-result-wide p2

    .line 231
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->x0()Landroidx/compose/ui/layout/j0;

    .line 238
    move-result-object v1

    .line 239
    if-nez v1, :cond_2

    .line 241
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->X()Landroidx/compose/ui/layout/j0;

    .line 248
    move-result-object v1

    .line 249
    :cond_2
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 251
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 254
    invoke-static {}, Lo0/g;->c()J

    .line 257
    move-result-wide v2

    .line 258
    invoke-interface {v1, p1, v2, v3, p4}, Landroidx/compose/ui/layout/j0;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 261
    move-result-wide v0

    .line 262
    invoke-static {p2, p3, v0, v1}, Lo0/g;->w(JJ)J

    .line 265
    move-result-wide p1

    .line 266
    return-wide p1
.end method

.method public final a()Landroidx/compose/ui/node/m1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a1()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/compose/ui/layout/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->a1()Ljava/util/Set;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b()J
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 10
    move-result v0

    .line 11
    int-to-long v1, v1

    .line 12
    const/16 v3, 0x20

    .line 14
    shl-long/2addr v1, v3

    .line 15
    int-to-long v3, v0

    .line 16
    const-wide v5, 0xffffffffL

    .line 21
    and-long/2addr v3, v5

    .line 22
    or-long v0, v1, v3

    .line 24
    return-wide v0
.end method

.method public b0(J)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Landroidx/compose/ui/layout/z0;->d()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lo0/g;->w(JJ)J

    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->b0(J)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1
.end method

.method public final c()Landroidx/compose/ui/node/v0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    return-object v0
.end method

.method public c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public h0()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/z0;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->X()Landroidx/compose/ui/layout/j0;

    .line 41
    move-result-object v0

    .line 42
    return-object v0

    .line 43
    :cond_1
    const/4 v0, 0x0

    .line 44
    return-object v0
.end method

.method public j0(J)J
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0}, Landroidx/compose/ui/layout/z0;->d()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-static {p1, p2, v1, v2}, Lo0/g;->w(JJ)J

    .line 14
    move-result-wide p1

    .line 15
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->j0(J)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1
.end method

.method public o(J)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/node/m1;->o(J)J

    .line 10
    move-result-wide p1

    .line 11
    invoke-direct {p0}, Landroidx/compose/ui/layout/z0;->d()J

    .line 14
    move-result-wide v0

    .line 15
    invoke-static {p1, p2, v0, v1}, Lo0/g;->w(JJ)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1
.end method

.method public w0(Landroidx/compose/ui/layout/j0;J)J
    .locals 1
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/compose/ui/layout/z0;->S(Landroidx/compose/ui/layout/j0;JZ)J

    .line 5
    move-result-wide p1

    .line 6
    return-wide p1
.end method

.method public x0()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/z0;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 9
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->y6()Landroidx/compose/ui/node/m1;

    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->g6()Landroidx/compose/ui/node/v0;

    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->X()Landroidx/compose/ui/layout/j0;

    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    return-object v0
.end method

.method public z()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z0;->a:Landroidx/compose/ui/node/v0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/node/v0;->l4()Landroidx/compose/ui/node/m1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->z()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method
