.class public final Landroidx/compose/foundation/text/input/internal/r0;
.super Landroidx/compose/ui/node/m;
.source "CoreTextFieldSemanticsModifier.kt"

# interfaces
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCoreTextFieldSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextFieldSemanticsModifier.kt\nandroidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n1#2:363\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008<\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ]\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u001f\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00082\u00103\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00088\u00103\u001a\u0004\u00089\u00105\"\u0004\u0008:\u00107R\"\u0010\u000c\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u00103\u001a\u0004\u0008<\u00105\"\u0004\u0008=\u00107R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0004\u0008B\u0010CR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010UR\u0014\u0010W\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u00105\u00a8\u0006X"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/r0;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/text/input/h1;",
        "transformedText",
        "Landroidx/compose/ui/text/input/y0;",
        "value",
        "Landroidx/compose/foundation/text/s5;",
        "state",
        "",
        "readOnly",
        "enabled",
        "isPassword",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "Landroidx/compose/foundation/text/selection/s4;",
        "manager",
        "Landroidx/compose/ui/text/input/u;",
        "imeOptions",
        "Landroidx/compose/ui/focus/k0;",
        "focusRequester",
        "<init>",
        "(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V",
        "",
        "text",
        "",
        "Yc",
        "(Landroidx/compose/foundation/text/s5;Ljava/lang/String;ZZ)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "kd",
        "s",
        "Landroidx/compose/ui/text/input/h1;",
        "Wc",
        "()Landroidx/compose/ui/text/input/h1;",
        "id",
        "(Landroidx/compose/ui/text/input/h1;)V",
        "t",
        "Landroidx/compose/ui/text/input/y0;",
        "Xc",
        "()Landroidx/compose/ui/text/input/y0;",
        "jd",
        "(Landroidx/compose/ui/text/input/y0;)V",
        "u",
        "Landroidx/compose/foundation/text/s5;",
        "Vc",
        "()Landroidx/compose/foundation/text/s5;",
        "hd",
        "(Landroidx/compose/foundation/text/s5;)V",
        "v",
        "Z",
        "Uc",
        "()Z",
        "gd",
        "(Z)V",
        "w",
        "Qc",
        "ad",
        "x",
        "Zc",
        "fd",
        "y",
        "Landroidx/compose/ui/text/input/m0;",
        "Tc",
        "()Landroidx/compose/ui/text/input/m0;",
        "ed",
        "(Landroidx/compose/ui/text/input/m0;)V",
        "z",
        "Landroidx/compose/foundation/text/selection/s4;",
        "Sc",
        "()Landroidx/compose/foundation/text/selection/s4;",
        "dd",
        "(Landroidx/compose/foundation/text/selection/s4;)V",
        "A",
        "Landroidx/compose/ui/text/input/u;",
        "Rc",
        "()Landroidx/compose/ui/text/input/u;",
        "cd",
        "(Landroidx/compose/ui/text/input/u;)V",
        "B",
        "Landroidx/compose/ui/focus/k0;",
        "J1",
        "()Landroidx/compose/ui/focus/k0;",
        "bd",
        "(Landroidx/compose/ui/focus/k0;)V",
        "W5",
        "shouldMergeDescendantSemantics",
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
        "SMAP\nCoreTextFieldSemanticsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreTextFieldSemanticsModifier.kt\nandroidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n1#2:363\n*E\n"
    }
.end annotation


# static fields
.field public static final C:I = 0x8


# instance fields
.field private A:Landroidx/compose/ui/text/input/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/compose/ui/text/input/h1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:Landroidx/compose/ui/text/input/y0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private u:Landroidx/compose/foundation/text/s5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Z

.field private w:Z

.field private x:Z

.field private y:Landroidx/compose/ui/text/input/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private z:Landroidx/compose/foundation/text/selection/s4;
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

.method public constructor <init>(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->s:Landroidx/compose/ui/text/input/h1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/r0;->x:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/input/internal/r0;->y:Landroidx/compose/ui/text/input/m0;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/r0;->B:Landroidx/compose/ui/focus/k0;

    .line 24
    new-instance p1, Landroidx/compose/foundation/text/input/internal/i0;

    .line 26
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/i0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 29
    invoke-virtual {p8, p1}, Landroidx/compose/foundation/text/selection/s4;->Z0(Lkotlin/jvm/functions/Function0;)V

    .line 32
    return-void
.end method

.method public static synthetic Ac(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/r0;->Pc(Landroidx/compose/foundation/text/input/internal/r0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic Bc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/r0;->Nc(Landroidx/compose/foundation/text/input/internal/r0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic Cc(Landroidx/compose/foundation/text/input/internal/r0;Ljava/util/List;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/r0;->Ic(Landroidx/compose/foundation/text/input/internal/r0;Ljava/util/List;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static Dc(Landroidx/compose/foundation/text/input/internal/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final Ec(Landroidx/compose/foundation/text/input/internal/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final Fc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/autofill/b0;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/s5;->P(Z)V

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/s5;->J(Z)V

    .line 12
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 14
    invoke-interface {p1}, Landroidx/compose/ui/autofill/b0;->c()Ljava/lang/CharSequence;

    .line 17
    move-result-object p1

    .line 18
    const-string v2, "null cannot be cast to non-null type kotlin.String"

    .line 20
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    check-cast p1, Ljava/lang/String;

    .line 25
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 27
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 29
    invoke-direct {p0, v0, p1, v2, v3}, Landroidx/compose/foundation/text/input/internal/r0;->Yc(Landroidx/compose/foundation/text/s5;Ljava/lang/String;ZZ)V

    .line 32
    return v1
.end method

.method private static final Gc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->I()Lkotlinx/coroutines/m2;

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private static final Hc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->G0()Lkotlinx/coroutines/m2;

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method private static final Ic(Landroidx/compose/foundation/text/input/internal/r0;Ljava/util/List;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->n()Landroidx/compose/foundation/text/r8;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    invoke-virtual {p0}, Landroidx/compose/foundation/text/r8;->i()Landroidx/compose/ui/text/m4;

    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    const/4 p0, 0x1

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method private static final Jc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/text/f;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 9
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 11
    invoke-direct {p0, v0, p1, v1, v2}, Landroidx/compose/foundation/text/input/internal/r0;->Yc(Landroidx/compose/foundation/text/s5;Ljava/lang/String;ZZ)V

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private static final Kc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)Z
    .locals 8

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 5
    if-nez v1, :cond_2

    .line 7
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 9
    if-nez v1, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 14
    invoke-virtual {v1}, Landroidx/compose/foundation/text/s5;->j()Landroidx/compose/ui/text/input/g1;

    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    sget-object v2, Landroidx/compose/foundation/text/y6;->a:Landroidx/compose/foundation/text/y6$a;

    .line 22
    new-instance v3, Landroidx/compose/ui/text/input/p;

    .line 24
    invoke-direct {v3}, Landroidx/compose/ui/text/input/p;-><init>()V

    .line 27
    new-instance v4, Landroidx/compose/ui/text/input/b;

    .line 29
    invoke-direct {v4, p2, v0}, Landroidx/compose/ui/text/input/b;-><init>(Landroidx/compose/ui/text/f;I)V

    .line 32
    const/4 p2, 0x2

    .line 33
    new-array p2, p2, [Landroidx/compose/ui/text/input/j;

    .line 35
    aput-object v3, p2, p1

    .line 37
    aput-object v4, p2, v0

    .line 39
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    move-result-object p1

    .line 43
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 45
    invoke-virtual {p2}, Landroidx/compose/foundation/text/s5;->s()Landroidx/compose/ui/text/input/m;

    .line 48
    move-result-object p2

    .line 49
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 51
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->r()Lkotlin/jvm/functions/Function1;

    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v2, p1, p2, p0, v1}, Landroidx/compose/foundation/text/y6$a;->k(Ljava/util/List;Landroidx/compose/ui/text/input/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/input/g1;)V

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 61
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 64
    move-result-object p1

    .line 65
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 67
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 70
    move-result-wide v1

    .line 71
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 74
    move-result v1

    .line 75
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 77
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 80
    move-result-wide v2

    .line 81
    const-wide v4, 0xffffffffL

    .line 86
    and-long/2addr v2, v4

    .line 87
    long-to-int v2, v2

    .line 88
    invoke-static {p1, v1, v2, p2}, Lkotlin/text/StringsKt;->d5(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 95
    move-result-object v2

    .line 96
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 98
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 101
    move-result-wide v3

    .line 102
    const/16 p1, 0x20

    .line 104
    shr-long/2addr v3, p1

    .line 105
    long-to-int p1, v3

    .line 106
    invoke-virtual {p2}, Landroidx/compose/ui/text/f;->length()I

    .line 109
    move-result p2

    .line 110
    add-int/2addr p2, p1

    .line 111
    invoke-static {p2, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 114
    move-result-wide v3

    .line 115
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 117
    invoke-virtual {p0}, Landroidx/compose/foundation/text/s5;->r()Lkotlin/jvm/functions/Function1;

    .line 120
    move-result-object p0

    .line 121
    new-instance v1, Landroidx/compose/ui/text/input/y0;

    .line 123
    const/4 v6, 0x4

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v5, 0x0

    .line 126
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 129
    invoke-interface {p0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    :goto_0
    return v0

    .line 133
    :cond_2
    :goto_1
    return p1
.end method

.method private static final Lc(Landroidx/compose/foundation/text/input/internal/r0;IIZ)Z
    .locals 8

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->y:Landroidx/compose/ui/text/input/m0;

    .line 6
    invoke-interface {v0, p1}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 9
    move-result p1

    .line 10
    :goto_0
    if-eqz p3, :cond_1

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->y:Landroidx/compose/ui/text/input/m0;

    .line 15
    invoke-interface {v0, p2}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 18
    move-result p2

    .line 19
    :goto_1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 21
    const/4 v1, 0x0

    .line 22
    if-nez v0, :cond_2

    .line 24
    return v1

    .line 25
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 30
    move-result-wide v2

    .line 31
    invoke-static {v2, v3}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 34
    move-result v0

    .line 35
    if-ne p1, v0, :cond_3

    .line 37
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 42
    move-result-wide v2

    .line 43
    const-wide v4, 0xffffffffL

    .line 48
    and-long/2addr v2, v4

    .line 49
    long-to-int v0, v2

    .line 50
    if-ne p2, v0, :cond_3

    .line 52
    return v1

    .line 53
    :cond_3
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 56
    move-result v0

    .line 57
    if-ltz v0, :cond_6

    .line 59
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 62
    move-result v0

    .line 63
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 65
    invoke-virtual {v2}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2}, Landroidx/compose/ui/text/f;->length()I

    .line 72
    move-result v2

    .line 73
    if-gt v0, v2, :cond_6

    .line 75
    const/4 v0, 0x1

    .line 76
    if-nez p3, :cond_5

    .line 78
    if-ne p1, p2, :cond_4

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-static {p3, v1, v0, v2}, Landroidx/compose/foundation/text/selection/s4;->N(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)V

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    :goto_2
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 90
    invoke-virtual {p3}, Landroidx/compose/foundation/text/selection/s4;->O()V

    .line 93
    :goto_3
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 95
    invoke-virtual {p3}, Landroidx/compose/foundation/text/s5;->r()Lkotlin/jvm/functions/Function1;

    .line 98
    move-result-object p3

    .line 99
    new-instance v1, Landroidx/compose/ui/text/input/y0;

    .line 101
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 103
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 106
    move-result-object v2

    .line 107
    invoke-static {p1, p2}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 110
    move-result-wide v3

    .line 111
    const/4 v6, 0x4

    .line 112
    const/4 v7, 0x0

    .line 113
    const/4 v5, 0x0

    .line 114
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/input/y0;-><init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 117
    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    return v0

    .line 121
    :cond_6
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 123
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->O()V

    .line 126
    return v1
.end method

.method private static final Mc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/s5;->p()Lkotlin/jvm/functions/Function1;

    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 9
    invoke-virtual {p0}, Landroidx/compose/ui/text/input/u;->k()I

    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Landroidx/compose/ui/text/input/t;->j(I)Landroidx/compose/ui/text/input/t;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method private static final Nc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->B:Landroidx/compose/ui/focus/k0;

    .line 5
    iget-boolean p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 7
    const/4 v2, 0x1

    .line 8
    xor-int/2addr p0, v2

    .line 9
    invoke-static {v0, v1, p0}, Landroidx/compose/foundation/text/f4;->h0(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;Z)V

    .line 12
    return v2
.end method

.method private static final Oc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 3

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {p0, v1, v2, v0}, Landroidx/compose/foundation/text/selection/s4;->N(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)V

    .line 9
    return v2
.end method

.method private static final Pc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 3

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {p0, v1, v2, v0}, Landroidx/compose/foundation/text/selection/s4;->D(Landroidx/compose/foundation/text/selection/s4;ZILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 9
    return v2
.end method

.method private final Yc(Landroidx/compose/foundation/text/s5;Ljava/lang/String;ZZ)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p3, :cond_2

    .line 4
    if-nez p4, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->j()Landroidx/compose/ui/text/input/g1;

    .line 10
    move-result-object p3

    .line 11
    if-eqz p3, :cond_1

    .line 13
    sget-object p4, Landroidx/compose/foundation/text/y6;->a:Landroidx/compose/foundation/text/y6$a;

    .line 15
    new-instance v1, Landroidx/compose/ui/text/input/g;

    .line 17
    invoke-direct {v1}, Landroidx/compose/ui/text/input/g;-><init>()V

    .line 20
    new-instance v2, Landroidx/compose/ui/text/input/b;

    .line 22
    invoke-direct {v2, p2, v0}, Landroidx/compose/ui/text/input/b;-><init>(Ljava/lang/String;I)V

    .line 25
    const/4 p2, 0x2

    .line 26
    new-array p2, p2, [Landroidx/compose/ui/text/input/j;

    .line 28
    const/4 v3, 0x0

    .line 29
    aput-object v1, p2, v3

    .line 31
    aput-object v2, p2, v0

    .line 33
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->s()Landroidx/compose/ui/text/input/m;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->r()Lkotlin/jvm/functions/Function1;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p4, p2, v0, p1, p3}, Landroidx/compose/foundation/text/y6$a;->k(Ljava/util/List;Landroidx/compose/ui/text/input/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/input/g1;)V

    .line 48
    return-void

    .line 49
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->r()Lkotlin/jvm/functions/Function1;

    .line 52
    move-result-object p1

    .line 53
    new-instance v0, Landroidx/compose/ui/text/input/y0;

    .line 55
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 58
    move-result p3

    .line 59
    invoke-static {p3, p3}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 62
    move-result-wide v2

    .line 63
    const/4 v5, 0x4

    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v4, 0x0

    .line 66
    move-object v1, p2

    .line 67
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/input/y0;-><init>(Ljava/lang/String;JLandroidx/compose/ui/text/t4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 70
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    :cond_2
    :goto_0
    return-void
.end method

.method private static final ld(Landroidx/compose/foundation/text/input/internal/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic rc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/r0;->Oc(Landroidx/compose/foundation/text/input/internal/r0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic sc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/r0;->Kc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic tc(Landroidx/compose/foundation/text/input/internal/r0;IIZ)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/r0;->Lc(Landroidx/compose/foundation/text/input/internal/r0;IIZ)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic uc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/text/f;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/r0;->Jc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/text/f;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic vc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/autofill/b0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/input/internal/r0;->Fc(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/autofill/b0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic wc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/r0;->Mc(Landroidx/compose/foundation/text/input/internal/r0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static xc(Landroidx/compose/foundation/text/input/internal/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->t(Landroidx/compose/ui/node/j;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic yc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/r0;->Gc(Landroidx/compose/foundation/text/input/internal/r0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic zc(Landroidx/compose/foundation/text/input/internal/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/r0;->Hc(Landroidx/compose/foundation/text/input/internal/r0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method


# virtual methods
.method public final J1()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->B:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public final Qc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 3
    return v0
.end method

.method public final Rc()Landroidx/compose/ui/text/input/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 3
    return-object v0
.end method

.method public final Sc()Landroidx/compose/foundation/text/selection/s4;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    return-object v0
.end method

.method public final Tc()Landroidx/compose/ui/text/input/m0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->y:Landroidx/compose/ui/text/input/m0;

    .line 3
    return-object v0
.end method

.method public final Uc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 3
    return v0
.end method

.method public final Vc()Landroidx/compose/foundation/text/s5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    return-object v0
.end method

.method public W5()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final Wc()Landroidx/compose/ui/text/input/h1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->s:Landroidx/compose/ui/text/input/h1;

    .line 3
    return-object v0
.end method

.method public final Xc()Landroidx/compose/ui/text/input/y0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 3
    return-object v0
.end method

.method public final Zc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->x:Z

    .line 3
    return v0
.end method

.method public final ad(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 3
    return-void
.end method

.method public final bd(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->B:Landroidx/compose/ui/focus/k0;

    .line 3
    return-void
.end method

.method public final cd(Landroidx/compose/ui/text/input/u;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 3
    return-void
.end method

.method public final dd(Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    return-void
.end method

.method public final ed(Landroidx/compose/ui/text/input/m0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->y:Landroidx/compose/ui/text/input/m0;

    .line 3
    return-void
.end method

.method public final fd(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->x:Z

    .line 3
    return-void
.end method

.method public final gd(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 3
    return-void
.end method

.method public final hd(Landroidx/compose/foundation/text/s5;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 3
    return-void
.end method

.method public final id(Landroidx/compose/ui/text/input/h1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->s:Landroidx/compose/ui/text/input/h1;

    .line 3
    return-void
.end method

.method public final jd(Landroidx/compose/ui/text/input/y0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 3
    return-void
.end method

.method public final kd(Landroidx/compose/ui/text/input/h1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;ZZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/focus/k0;)V
    .locals 10
    .param p1    # Landroidx/compose/ui/text/input/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/input/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/input/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/text/input/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move v0, p5

    .line 2
    move-object/from16 v1, p8

    .line 4
    move-object/from16 v2, p9

    .line 6
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v3, :cond_0

    .line 12
    iget-boolean v6, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 14
    if-nez v6, :cond_0

    .line 16
    move v6, v5

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v6, v4

    .line 19
    :goto_0
    iget-boolean v7, p0, Landroidx/compose/foundation/text/input/internal/r0;->x:Z

    .line 21
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 23
    iget-object v9, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 25
    if-eqz v0, :cond_1

    .line 27
    if-nez p4, :cond_1

    .line 29
    move v4, v5

    .line 30
    :cond_1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->s:Landroidx/compose/ui/text/input/h1;

    .line 32
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 34
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/r0;->u:Landroidx/compose/foundation/text/s5;

    .line 36
    iput-boolean p4, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 38
    iput-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 40
    move-object/from16 p1, p7

    .line 42
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->y:Landroidx/compose/ui/text/input/m0;

    .line 44
    iput-object v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->z:Landroidx/compose/foundation/text/selection/s4;

    .line 46
    iput-object v2, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 48
    move-object/from16 p1, p10

    .line 50
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->B:Landroidx/compose/ui/focus/k0;

    .line 52
    if-ne v0, v3, :cond_2

    .line 54
    if-ne v4, v6, :cond_2

    .line 56
    invoke-static {v2, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_2

    .line 62
    move/from16 p1, p6

    .line 64
    if-ne p1, v7, :cond_2

    .line 66
    invoke-virtual {p2}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 69
    move-result-wide p1

    .line 70
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_3

    .line 76
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 83
    :cond_3
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_4

    .line 89
    new-instance p1, Landroidx/compose/foundation/text/input/internal/e0;

    .line 91
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/e0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 94
    invoke-virtual {v1, p1}, Landroidx/compose/foundation/text/selection/s4;->Z0(Lkotlin/jvm/functions/Function0;)V

    .line 97
    :cond_4
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 9
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->M1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 10
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->s:Landroidx/compose/ui/text/input/h1;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/h1;->b()Landroidx/compose/ui/text/f;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->H1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/text/f;)V

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 24
    move-result-wide v0

    .line 25
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/semantics/h0;->h2(Landroidx/compose/ui/semantics/k0;J)V

    .line 28
    sget-object v0, Landroidx/compose/ui/autofill/x;->a:Landroidx/compose/ui/autofill/x$a;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/x$a;->d()Landroidx/compose/ui/autofill/x;

    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->C1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/x;)V

    .line 37
    sget-object v0, Landroidx/compose/ui/autofill/b0;->a:Landroidx/compose/ui/autofill/b0$a;

    .line 39
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 41
    invoke-virtual {v1}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 44
    move-result-object v1

    .line 45
    invoke-static {v0, v1}, Landroidx/compose/ui/autofill/c0;->e(Landroidx/compose/ui/autofill/b0$a;Ljava/lang/CharSequence;)Landroidx/compose/ui/autofill/b0;

    .line 48
    move-result-object v0

    .line 49
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->I1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/b0;)V

    .line 52
    new-instance v0, Landroidx/compose/foundation/text/input/internal/j0;

    .line 54
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/j0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 57
    const/4 v1, 0x0

    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-static {p1, v1, v0, v2, v1}, Landroidx/compose/ui/semantics/h0;->Y0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 62
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/u;->l()I

    .line 67
    move-result v0

    .line 68
    sget-object v3, Landroidx/compose/ui/text/input/b0;->b:Landroidx/compose/ui/text/input/b0$a;

    .line 70
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->c()I

    .line 76
    move-result v4

    .line 77
    if-ne v0, v4, :cond_0

    .line 79
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 81
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->p()Landroidx/compose/ui/autofill/z;

    .line 84
    move-result-object v0

    .line 85
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 88
    goto :goto_1

    .line 89
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->f()I

    .line 95
    move-result v4

    .line 96
    if-ne v0, v4, :cond_1

    .line 98
    goto :goto_0

    .line 99
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->e()I

    .line 105
    move-result v4

    .line 106
    if-ne v0, v4, :cond_2

    .line 108
    :goto_0
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 110
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->t()Landroidx/compose/ui/autofill/z;

    .line 113
    move-result-object v0

    .line 114
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    invoke-static {}, Landroidx/compose/ui/text/input/b0;->g()I

    .line 124
    move-result v3

    .line 125
    if-ne v0, v3, :cond_3

    .line 127
    sget-object v0, Landroidx/compose/ui/autofill/z;->a:Landroidx/compose/ui/autofill/z$a;

    .line 129
    invoke-virtual {v0}, Landroidx/compose/ui/autofill/z$a;->C()Landroidx/compose/ui/autofill/z;

    .line 132
    move-result-object v0

    .line 133
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->E1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/autofill/z;)V

    .line 136
    :cond_3
    :goto_1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 138
    if-nez v0, :cond_4

    .line 140
    invoke-static {p1}, Landroidx/compose/ui/semantics/h0;->n(Landroidx/compose/ui/semantics/k0;)V

    .line 143
    :cond_4
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->x:Z

    .line 145
    if-eqz v0, :cond_5

    .line 147
    invoke-static {p1}, Landroidx/compose/ui/semantics/h0;->l1(Landroidx/compose/ui/semantics/k0;)V

    .line 150
    :cond_5
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 152
    if-eqz v0, :cond_6

    .line 154
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 156
    if-nez v0, :cond_6

    .line 158
    move v0, v2

    .line 159
    goto :goto_2

    .line 160
    :cond_6
    const/4 v0, 0x0

    .line 161
    :goto_2
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->G1(Landroidx/compose/ui/semantics/k0;Z)V

    .line 164
    new-instance v3, Landroidx/compose/foundation/text/input/internal/l0;

    .line 166
    invoke-direct {v3, p0}, Landroidx/compose/foundation/text/input/internal/l0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 169
    invoke-static {p1, v1, v3, v2, v1}, Landroidx/compose/ui/semantics/h0;->r0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 172
    if-eqz v0, :cond_7

    .line 174
    new-instance v0, Landroidx/compose/foundation/text/input/internal/m0;

    .line 176
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/m0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 179
    invoke-static {p1, v1, v0, v2, v1}, Landroidx/compose/ui/semantics/h0;->f2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 182
    new-instance v0, Landroidx/compose/foundation/text/input/internal/n0;

    .line 184
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/input/internal/n0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;Landroidx/compose/ui/semantics/k0;)V

    .line 187
    invoke-static {p1, v1, v0, v2, v1}, Landroidx/compose/ui/semantics/h0;->G0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 190
    :cond_7
    new-instance v0, Landroidx/compose/foundation/text/input/internal/o0;

    .line 192
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/o0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 195
    invoke-static {p1, v1, v0, v2, v1}, Landroidx/compose/ui/semantics/h0;->X1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V

    .line 198
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/r0;->A:Landroidx/compose/ui/text/input/u;

    .line 200
    invoke-virtual {v0}, Landroidx/compose/ui/text/input/u;->k()I

    .line 203
    move-result v4

    .line 204
    new-instance v6, Landroidx/compose/foundation/text/input/internal/p0;

    .line 206
    invoke-direct {v6, p0}, Landroidx/compose/foundation/text/input/internal/p0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 209
    const/4 v7, 0x2

    .line 210
    const/4 v8, 0x0

    .line 211
    const/4 v5, 0x0

    .line 212
    move-object v3, p1

    .line 213
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/semantics/h0;->a1(Landroidx/compose/ui/semantics/k0;ILjava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 216
    new-instance p1, Landroidx/compose/foundation/text/input/internal/q0;

    .line 218
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/q0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 221
    invoke-static {v3, v1, p1, v2, v1}, Landroidx/compose/ui/semantics/h0;->W0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 224
    new-instance p1, Landroidx/compose/foundation/text/input/internal/f0;

    .line 226
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/f0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 229
    invoke-static {v3, v1, p1, v2, v1}, Landroidx/compose/ui/semantics/h0;->c1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 232
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->t:Landroidx/compose/ui/text/input/y0;

    .line 234
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 237
    move-result-wide v4

    .line 238
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 241
    move-result p1

    .line 242
    if-nez p1, :cond_8

    .line 244
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->x:Z

    .line 246
    if-nez p1, :cond_8

    .line 248
    new-instance p1, Landroidx/compose/foundation/text/input/internal/g0;

    .line 250
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/g0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 253
    invoke-static {v3, v1, p1, v2, v1}, Landroidx/compose/ui/semantics/h0;->j(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 256
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 258
    if-eqz p1, :cond_8

    .line 260
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 262
    if-nez p1, :cond_8

    .line 264
    new-instance p1, Landroidx/compose/foundation/text/input/internal/h0;

    .line 266
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/h0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 269
    invoke-static {v3, v1, p1, v2, v1}, Landroidx/compose/ui/semantics/h0;->l(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 272
    :cond_8
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->w:Z

    .line 274
    if-eqz p1, :cond_9

    .line 276
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/r0;->v:Z

    .line 278
    if-nez p1, :cond_9

    .line 280
    new-instance p1, Landroidx/compose/foundation/text/input/internal/k0;

    .line 282
    invoke-direct {p1, p0}, Landroidx/compose/foundation/text/input/internal/k0;-><init>(Landroidx/compose/foundation/text/input/internal/r0;)V

    .line 285
    invoke-static {v3, v1, p1, v2, v1}, Landroidx/compose/ui/semantics/h0;->n1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 288
    :cond_9
    return-void
.end method
