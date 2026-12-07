.class public interface abstract Landroidx/compose/ui/graphics/d4;
.super Ljava/lang/Object;
.source "Path.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/d4$a;,
        Landroidx/compose/ui/graphics/d4$b;,
        Landroidx/compose/ui/graphics/d4$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/compose/ui/graphics/Path\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008f\u0018\u0000 J2\u00020\u0001:\u0002kJJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000b\u0010\u0007J\u001f\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000c\u0010\u0007J/\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\'\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J/\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\'\u00a2\u0006\u0004\u0008\u0018\u0010\u0012J/\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0012J?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ?\u0010 \u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008 \u0010\u001dJ/\u0010\'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J/\u0010+\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&\u00a2\u0006\u0004\u0008+\u0010(J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\'\u00a2\u0006\u0004\u0008,\u0010-J!\u00100\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0008\u0008\u0002\u0010/\u001a\u00020.H&\u00a2\u0006\u0004\u00080\u00101J\u0017\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020!H\'\u00a2\u0006\u0004\u00083\u0010-J!\u00104\u001a\u00020\u00052\u0006\u00102\u001a\u00020!2\u0008\u0008\u0002\u0010/\u001a\u00020.H&\u00a2\u0006\u0004\u00084\u00101J\u0017\u0010\u0003\u001a\u00020\u00052\u0006\u00106\u001a\u000205H\'\u00a2\u0006\u0004\u0008\u0003\u00107J!\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u0002052\u0008\u0008\u0002\u0010/\u001a\u00020.H&\u00a2\u0006\u0004\u00088\u00109J\'\u0010:\u001a\u00020\u00052\u0006\u00102\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008:\u0010;J\'\u0010<\u001a\u00020\u00052\u0006\u00102\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008<\u0010;J!\u0010@\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00002\u0008\u0008\u0002\u0010?\u001a\u00020>H&\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020\u0005H&\u00a2\u0006\u0004\u0008D\u0010CJ\u000f\u0010E\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008E\u0010CJ\u0017\u0010F\u001a\u00020\u00052\u0006\u0010?\u001a\u00020>H&\u00a2\u0006\u0004\u0008F\u0010GJ\u0017\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u000f\u0010L\u001a\u00020!H&\u00a2\u0006\u0004\u0008L\u0010MJ\u0010\u0010O\u001a\u00020NH\u0096\u0002\u00a2\u0006\u0004\u0008O\u0010PJ!\u0010T\u001a\u00020N2\u0006\u0010R\u001a\u00020Q2\u0008\u0008\u0002\u0010S\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008T\u0010UJ\'\u0010Z\u001a\u00020%2\u0006\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020XH&\u00a2\u0006\u0004\u0008Z\u0010[J\u0018\u0010\\\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\\\u0010]J\u0018\u0010^\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008^\u0010]J\u0018\u0010_\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0004\u00a2\u0006\u0004\u0008_\u0010]J\u0018\u0010`\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0004\u00a2\u0006\u0004\u0008`\u0010]J\u0018\u0010a\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0004\u00a2\u0006\u0004\u0008a\u0010]R\u001c\u0010f\u001a\u00020b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0004\u0010c\"\u0004\u0008d\u0010eR\u0014\u0010i\u001a\u00020%8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010hR\u0014\u0010j\u001a\u00020%8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008j\u0010h\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006l\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/d4;",
        "",
        "",
        "x",
        "y",
        "",
        "E",
        "(FF)V",
        "dx",
        "dy",
        "e",
        "I",
        "W",
        "x1",
        "y1",
        "x2",
        "y2",
        "L",
        "(FFFF)V",
        "O",
        "dx1",
        "dy1",
        "dx2",
        "dy2",
        "g",
        "p",
        "x3",
        "y3",
        "T",
        "(FFFFFF)V",
        "dx3",
        "dy3",
        "f",
        "Lo0/j;",
        "rect",
        "startAngleRadians",
        "sweepAngleRadians",
        "",
        "forceMoveTo",
        "Q",
        "(Lo0/j;FFZ)V",
        "startAngleDegrees",
        "sweepAngleDegrees",
        "d",
        "B",
        "(Lo0/j;)V",
        "Landroidx/compose/ui/graphics/d4$c;",
        "direction",
        "t",
        "(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V",
        "oval",
        "D",
        "q",
        "Lo0/l;",
        "roundRect",
        "(Lo0/l;)V",
        "F",
        "(Lo0/l;Landroidx/compose/ui/graphics/d4$c;)V",
        "C",
        "(Lo0/j;FF)V",
        "X",
        "path",
        "Lo0/g;",
        "offset",
        "H",
        "(Landroidx/compose/ui/graphics/d4;J)V",
        "close",
        "()V",
        "reset",
        "rewind",
        "m",
        "(J)V",
        "Landroidx/compose/ui/graphics/v3;",
        "matrix",
        "a",
        "([F)V",
        "getBounds",
        "()Lo0/j;",
        "Landroidx/compose/ui/graphics/j4;",
        "iterator",
        "()Landroidx/compose/ui/graphics/j4;",
        "Landroidx/compose/ui/graphics/j4$a;",
        "conicEvaluation",
        "tolerance",
        "M",
        "(Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;",
        "path1",
        "path2",
        "Landroidx/compose/ui/graphics/m4;",
        "operation",
        "V",
        "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z",
        "b",
        "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;",
        "K",
        "w",
        "r",
        "P",
        "Landroidx/compose/ui/graphics/f4;",
        "()I",
        "N",
        "(I)V",
        "fillType",
        "J",
        "()Z",
        "isConvex",
        "isEmpty",
        "c",
        "ui-graphics"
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
        "SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/compose/ui/graphics/Path\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/graphics/d4$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/d4$a;->a:Landroidx/compose/ui/graphics/d4$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/graphics/d4;->a:Landroidx/compose/ui/graphics/d4$a;

    .line 5
    return-void
.end method

.method public static synthetic A(Landroidx/compose/ui/graphics/d4;Lo0/l;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/graphics/d4$c;->CounterClockwise:Landroidx/compose/ui/graphics/d4$c;

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/graphics/d4;->F(Lo0/l;Landroidx/compose/ui/graphics/d4$c;)V

    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: addRoundRect"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static G(Landroidx/compose/ui/graphics/d4;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 4
    return-void
.end method

.method public static synthetic R(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/graphics/d4$c;->CounterClockwise:Landroidx/compose/ui/graphics/d4$c;

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/graphics/d4;->q(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V

    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: addOval"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic S(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/graphics/d4;->b(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static U(Landroidx/compose/ui/graphics/d4;FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->g(FFFF)V

    .line 4
    return-void
.end method

.method public static c(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Landroidx/compose/ui/graphics/y0;

    .line 6
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/ui/graphics/y0;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;F)V

    .line 9
    return-object v0
.end method

.method public static h(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/graphics/d4;->b(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/graphics/d4;->r(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/j4;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/graphics/d4;->iterator()Landroidx/compose/ui/graphics/j4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static k(Landroidx/compose/ui/graphics/d4;FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->L(FFFF)V

    .line 4
    return-void
.end method

.method public static synthetic l(Landroidx/compose/ui/graphics/d4;Lo0/j;FFZ)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->Q(Lo0/j;FFZ)V

    .line 4
    return-void
.end method

.method public static synthetic n(Landroidx/compose/ui/graphics/d4;[F)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method public static synthetic o(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/graphics/d4;->P(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic s(Landroidx/compose/ui/graphics/d4;Lo0/j;Landroidx/compose/ui/graphics/d4$c;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    sget-object p2, Landroidx/compose/ui/graphics/d4$c;->CounterClockwise:Landroidx/compose/ui/graphics/d4$c;

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/graphics/d4;->t(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V

    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: addRect"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic u(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/graphics/d4;->K(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;FILjava/lang/Object;)Landroidx/compose/ui/graphics/j4;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/high16 p2, 0x3e800000    # 0.25f

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/ui/graphics/d4;->M(Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: iterator"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static z(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;JILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_1

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide p2

    .line 16
    :cond_0
    invoke-interface {p0, p1, p2, p3}, Landroidx/compose/ui/graphics/d4;->H(Landroidx/compose/ui/graphics/d4;J)V

    .line 19
    return-void

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 22
    const-string p1, "Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA"

    .line 24
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p0
.end method


# virtual methods
.method public abstract synthetic B(Lo0/j;)V
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Prefer usage of addRect() with a winding direction"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "addRect(rect)"
            imports = {}
        .end subannotation
    .end annotation
.end method

.method public abstract C(Lo0/j;FF)V
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract synthetic D(Lo0/j;)V
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Prefer usage of addOval() with a winding direction"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "addOval(oval)"
            imports = {}
        .end subannotation
    .end annotation
.end method

.method public abstract E(FF)V
.end method

.method public abstract F(Lo0/l;Landroidx/compose/ui/graphics/d4$c;)V
    .param p1    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/d4$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract H(Landroidx/compose/ui/graphics/d4;J)V
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract I(FF)V
.end method

.method public abstract J()Z
.end method

.method public K(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->a()I

    .line 13
    move-result v1

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Landroidx/compose/ui/graphics/v0;

    .line 17
    invoke-virtual {v2, p0, p1, v1}, Landroidx/compose/ui/graphics/v0;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 20
    return-object v0
.end method

.method public abstract L(FFFF)V
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Use quadraticTo() for consistency with cubicTo()"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "quadraticTo(x1, y1, x2, y2)"
            imports = {}
        .end subannotation
    .end annotation
.end method

.method public M(Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j4$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/y0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/ui/graphics/y0;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;F)V

    .line 6
    return-object v0
.end method

.method public abstract N(I)V
.end method

.method public O(FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->L(FFFF)V

    .line 4
    return-void
.end method

.method public P(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->e()I

    .line 13
    move-result v1

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Landroidx/compose/ui/graphics/v0;

    .line 17
    invoke-virtual {v2, p0, p1, v1}, Landroidx/compose/ui/graphics/v0;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 20
    return-object v0
.end method

.method public Q(Lo0/j;FFZ)V
    .locals 1
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const v0, 0x42652ee1

    .line 4
    mul-float/2addr p2, v0

    .line 5
    mul-float/2addr p3, v0

    .line 6
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->d(Lo0/j;FFZ)V

    .line 9
    return-void
.end method

.method public abstract T(FFFFFF)V
.end method

.method public abstract V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract W(FF)V
.end method

.method public abstract X(Lo0/j;FF)V
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public a([F)V
    .locals 0
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public b(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->d()I

    .line 13
    move-result v1

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Landroidx/compose/ui/graphics/v0;

    .line 17
    invoke-virtual {v2, p0, p1, v1}, Landroidx/compose/ui/graphics/v0;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 20
    return-object v0
.end method

.method public abstract close()V
.end method

.method public abstract d(Lo0/j;FFZ)V
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract e(FF)V
.end method

.method public abstract f(FFFFFF)V
.end method

.method public abstract g(FFFF)V
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Use relativeQuadraticTo() for consistency with relativeCubicTo()"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "relativeQuadraticTo(dx1, dy1, dx2, dy2)"
            imports = {}
        .end subannotation
    .end annotation
.end method

.method public abstract getBounds()Lo0/j;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract isEmpty()Z
.end method

.method public iterator()Landroidx/compose/ui/graphics/j4;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x6

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v0, v1, v2}, Landroidx/compose/ui/graphics/z0;->b(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;FILjava/lang/Object;)Landroidx/compose/ui/graphics/j4;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public abstract m(J)V
.end method

.method public p(FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/d4;->g(FFFF)V

    .line 4
    return-void
.end method

.method public abstract q(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/d4$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public r(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 3
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/graphics/m4;->b:Landroidx/compose/ui/graphics/m4$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/m4;->b()I

    .line 13
    move-result v1

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Landroidx/compose/ui/graphics/v0;

    .line 17
    invoke-virtual {v2, p0, p1, v1}, Landroidx/compose/ui/graphics/v0;->V(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z

    .line 20
    return-object v0
.end method

.method public abstract reset()V
.end method

.method public rewind()V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 4
    return-void
.end method

.method public abstract t(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/d4$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public w(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/graphics/d4;->b(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract synthetic x(Lo0/l;)V
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Prefer usage of addRoundRect() with a winding direction"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "addRoundRect(roundRect)"
            imports = {}
        .end subannotation
    .end annotation
.end method

.method public abstract y()I
.end method
