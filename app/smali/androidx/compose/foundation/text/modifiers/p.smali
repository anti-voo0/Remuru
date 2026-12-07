.class public final Landroidx/compose/foundation/text/modifiers/p;
.super Ljava/lang/Object;
.source "SelectionController.kt"

# interfaces
.implements Landroidx/compose/runtime/f7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,365:1\n202#2,4:366\n206#2:373\n207#2,3:376\n249#2,14:379\n57#3:370\n61#3:374\n60#4:371\n70#4:375\n23#5:372\n*S KotlinDebug\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n*L\n160#1:366,4\n160#1:373\n160#1:376,3\n160#1:379,14\n160#1:370\n160#1:374\n160#1:371\n160#1:375\n160#1:372\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001eR\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u0017\u0010+\u001a\u00020\'8\u0006\u00a2\u0006\u000c\n\u0004\u0008(\u0010)\u001a\u0004\u0008$\u0010*\u00a8\u0006,"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/p;",
        "Landroidx/compose/runtime/f7;",
        "",
        "selectableId",
        "Landroidx/compose/foundation/text/selection/w3;",
        "selectionRegistrar",
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundSelectionColor",
        "Landroidx/compose/foundation/text/modifiers/t;",
        "params",
        "<init>",
        "(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "j",
        "()V",
        "w",
        "q",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "k",
        "(Landroidx/compose/ui/text/m4;)V",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "i",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "drawScope",
        "d",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "a",
        "J",
        "b",
        "Landroidx/compose/foundation/text/selection/w3;",
        "c",
        "Landroidx/compose/foundation/text/modifiers/t;",
        "Landroidx/compose/foundation/text/selection/t0;",
        "e",
        "Landroidx/compose/foundation/text/selection/t0;",
        "selectable",
        "Landroidx/compose/ui/g0;",
        "f",
        "Landroidx/compose/ui/g0;",
        "()Landroidx/compose/ui/g0;",
        "modifier",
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
        "SMAP\nSelectionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,365:1\n202#2,4:366\n206#2:373\n207#2,3:376\n249#2,14:379\n57#3:370\n61#3:374\n60#4:371\n70#4:375\n23#5:372\n*S KotlinDebug\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n*L\n160#1:366,4\n160#1:373\n160#1:376,3\n160#1:379,14\n160#1:370\n160#1:374\n160#1:371\n160#1:375\n160#1:372\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:J

.field private final b:Landroidx/compose/foundation/text/selection/w3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:J

.field private d:Landroidx/compose/foundation/text/modifiers/t;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/foundation/text/selection/t0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/g0;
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

.method private constructor <init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/foundation/text/modifiers/p;->a:J

    .line 4
    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 5
    iput-wide p4, p0, Landroidx/compose/foundation/text/modifiers/p;->c:J

    .line 6
    iput-object p6, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 7
    new-instance p4, Landroidx/compose/foundation/text/modifiers/o;

    invoke-direct {p4, p0}, Landroidx/compose/foundation/text/modifiers/o;-><init>(Landroidx/compose/foundation/text/modifiers/p;)V

    .line 8
    invoke-static {p3, p1, p2, p4}, Landroidx/compose/foundation/text/modifiers/q;->a(Landroidx/compose/foundation/text/selection/w3;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    move-result-object p1

    .line 9
    sget-object p2, Landroidx/compose/ui/input/pointer/a0;->a:Landroidx/compose/ui/input/pointer/a0$a;

    invoke-virtual {p2}, Landroidx/compose/ui/input/pointer/a0$a;->d()Landroidx/compose/ui/input/pointer/a0;

    move-result-object p2

    const/4 p3, 0x2

    const/4 p4, 0x0

    const/4 p5, 0x0

    invoke-static {p1, p2, p5, p3, p4}, Landroidx/compose/ui/input/pointer/b0;->b(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/p;->f:Landroidx/compose/ui/g0;

    return-void
.end method

.method public constructor <init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    .prologue
    and-int/lit8 p7, p7, 0x8

    if-eqz p7, :cond_0

    .line 10
    sget-object p6, Landroidx/compose/foundation/text/modifiers/t;->c:Landroidx/compose/foundation/text/modifiers/t$a;

    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/foundation/text/modifiers/t;->a()Landroidx/compose/foundation/text/modifiers/t;

    move-result-object p6

    :cond_0
    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-wide v4, p4

    move-object v6, p6

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/modifiers/p;-><init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;)V

    return-void
.end method

.method public synthetic constructor <init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/foundation/text/modifiers/p;-><init>(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;)V

    return-void
.end method

.method public static a(Landroidx/compose/foundation/text/modifiers/p;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/t;->d()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static b(Landroidx/compose/foundation/text/modifiers/p;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/t;->d()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static c(Landroidx/compose/foundation/text/modifiers/p;)Landroidx/compose/ui/text/m4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/t;->g()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/text/modifiers/p;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/t;->d()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final g(Landroidx/compose/foundation/text/modifiers/p;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/t;->d()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final h(Landroidx/compose/foundation/text/modifiers/p;)Landroidx/compose/ui/text/m4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/modifiers/t;->g()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 16
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 5
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/w3;->f()Landroidx/collection/e1;

    .line 8
    move-result-object v0

    .line 9
    iget-wide v2, v1, Landroidx/compose/foundation/text/modifiers/p;->a:J

    .line 11
    invoke-virtual {v0, v2, v3}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/text/selection/w0;

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 26
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 33
    move-result v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 42
    move-result v2

    .line 43
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_2

    .line 49
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 56
    move-result v0

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 65
    move-result v0

    .line 66
    :goto_1
    if-ne v2, v0, :cond_3

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    iget-object v3, v1, Landroidx/compose/foundation/text/modifiers/p;->e:Landroidx/compose/foundation/text/selection/t0;

    .line 71
    if-eqz v3, :cond_4

    .line 73
    invoke-interface {v3}, Landroidx/compose/foundation/text/selection/t0;->i()I

    .line 76
    move-result v3

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    const/4 v3, 0x0

    .line 79
    :goto_2
    if-le v2, v3, :cond_5

    .line 81
    move v2, v3

    .line 82
    :cond_5
    if-le v0, v3, :cond_6

    .line 84
    move v0, v3

    .line 85
    :cond_6
    iget-object v3, v1, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 87
    invoke-virtual {v3, v2, v0}, Landroidx/compose/foundation/text/modifiers/t;->e(II)Landroidx/compose/ui/graphics/d4;

    .line 90
    move-result-object v5

    .line 91
    if-nez v5, :cond_7

    .line 93
    :goto_3
    return-void

    .line 94
    :cond_7
    iget-object v0, v1, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 96
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/t;->f()Z

    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_8

    .line 102
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 105
    move-result-wide v2

    .line 106
    const/16 v0, 0x20

    .line 108
    shr-long/2addr v2, v0

    .line 109
    long-to-int v0, v2

    .line 110
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 113
    move-result v9

    .line 114
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 117
    move-result-wide v2

    .line 118
    const-wide v6, 0xffffffffL

    .line 123
    and-long/2addr v2, v6

    .line 124
    long-to-int v0, v2

    .line 125
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 128
    move-result v10

    .line 129
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 131
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->b()I

    .line 137
    move-result v11

    .line 138
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 141
    move-result-object v2

    .line 142
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 145
    move-result-wide v14

    .line 146
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 149
    move-result-object v0

    .line 150
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 153
    :try_start_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 156
    move-result-object v6

    .line 157
    const/4 v7, 0x0

    .line 158
    const/4 v8, 0x0

    .line 159
    invoke-interface/range {v6 .. v11}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 162
    iget-wide v6, v1, Landroidx/compose/foundation/text/modifiers/p;->c:J

    .line 164
    const/4 v10, 0x0

    .line 165
    const/4 v11, 0x0

    .line 166
    const/16 v12, 0x3c

    .line 168
    const/4 v13, 0x0

    .line 169
    const/4 v8, 0x0

    .line 170
    const/4 v9, 0x0

    .line 171
    move-object/from16 v4, p1

    .line 173
    invoke-static/range {v4 .. v13}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 176
    invoke-static {v2, v14, v15}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 179
    return-void

    .line 180
    :catchall_0
    move-exception v0

    .line 181
    invoke-static {v2, v14, v15}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 184
    throw v0

    .line 185
    :cond_8
    iget-wide v6, v1, Landroidx/compose/foundation/text/modifiers/p;->c:J

    .line 187
    const/4 v10, 0x0

    .line 188
    const/4 v11, 0x0

    .line 189
    const/4 v8, 0x0

    .line 190
    const/4 v9, 0x0

    .line 191
    const/16 v12, 0x3c

    .line 193
    const/4 v13, 0x0

    .line 194
    move-object/from16 v4, p1

    .line 196
    invoke-static/range {v4 .. v13}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 199
    return-void
.end method

.method public final e()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->f:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public final i(Landroidx/compose/ui/layout/j0;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {v0, p1, v1, v2, v1}, Landroidx/compose/foundation/text/modifiers/t;->c(Landroidx/compose/foundation/text/modifiers/t;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/text/m4;ILjava/lang/Object;)Landroidx/compose/foundation/text/modifiers/t;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 11
    iget-object p1, p0, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 13
    iget-wide v0, p0, Landroidx/compose/foundation/text/modifiers/p;->a:J

    .line 15
    invoke-interface {p1, v0, v1}, Landroidx/compose/foundation/text/selection/w3;->a(J)V

    .line 18
    return-void
.end method

.method public j()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/y;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/text/modifiers/p;->a:J

    .line 7
    new-instance v4, Landroidx/compose/foundation/text/modifiers/m;

    .line 9
    invoke-direct {v4, p0}, Landroidx/compose/foundation/text/modifiers/m;-><init>(Landroidx/compose/foundation/text/modifiers/p;)V

    .line 12
    new-instance v5, Landroidx/compose/foundation/text/modifiers/n;

    .line 14
    invoke-direct {v5, p0}, Landroidx/compose/foundation/text/modifiers/n;-><init>(Landroidx/compose/foundation/text/modifiers/p;)V

    .line 17
    invoke-direct {v1, v2, v3, v4, v5}, Landroidx/compose/foundation/text/selection/y;-><init>(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 20
    invoke-interface {v0, v1}, Landroidx/compose/foundation/text/selection/w3;->h(Landroidx/compose/foundation/text/selection/t0;)Landroidx/compose/foundation/text/selection/t0;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->e:Landroidx/compose/foundation/text/selection/t0;

    .line 26
    return-void
.end method

.method public final k(Landroidx/compose/ui/text/m4;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/modifiers/t;->g()Landroidx/compose/ui/text/m4;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 24
    move-result-object v1

    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 33
    iget-wide v1, p0, Landroidx/compose/foundation/text/modifiers/p;->a:J

    .line 35
    invoke-interface {v0, v1, v2}, Landroidx/compose/foundation/text/selection/w3;->g(J)V

    .line 38
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 40
    const/4 v1, 0x1

    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static {v0, v2, p1, v1, v2}, Landroidx/compose/foundation/text/modifiers/t;->c(Landroidx/compose/foundation/text/modifiers/t;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/text/m4;ILjava/lang/Object;)Landroidx/compose/foundation/text/modifiers/t;

    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/p;->d:Landroidx/compose/foundation/text/modifiers/t;

    .line 48
    return-void
.end method

.method public q()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->e:Landroidx/compose/foundation/text/selection/t0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 7
    invoke-interface {v1, v0}, Landroidx/compose/foundation/text/selection/w3;->b(Landroidx/compose/foundation/text/selection/t0;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->e:Landroidx/compose/foundation/text/selection/t0;

    .line 13
    :cond_0
    return-void
.end method

.method public w()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->e:Landroidx/compose/foundation/text/selection/t0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/p;->b:Landroidx/compose/foundation/text/selection/w3;

    .line 7
    invoke-interface {v1, v0}, Landroidx/compose/foundation/text/selection/w3;->b(Landroidx/compose/foundation/text/selection/t0;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/compose/foundation/text/modifiers/p;->e:Landroidx/compose/foundation/text/selection/t0;

    .line 13
    :cond_0
    return-void
.end method
